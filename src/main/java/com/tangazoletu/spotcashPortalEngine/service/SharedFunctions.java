package com.tangazoletu.spotcashPortalEngine.service;

import com.tangazoletu.spotcashPortalEngine.config.rabbit.RabbitMQSender;
import com.tangazoletu.spotcashPortalEngine.dto.EdmsAuthRequest;
import com.tangazoletu.spotcashPortalEngine.dto.EdmsAuthResponse;
import com.tangazoletu.spotcashPortalEngine.dto.UploadedFileDetails;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.tangazoletu.spotcashPortalEngine.entity.SpTransTable;
import com.tangazoletu.spotcashPortalEngine.entity.SpTransTempTable;
import com.tangazoletu.spotcashPortalEngine.entity.SpTrxidSeq;
import com.tangazoletu.spotcashPortalEngine.repo.CrudService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.json.JSONObject;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.apache.poi.ss.usermodel.Cell;
import org.json.JSONException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.client.RestTemplate;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.servlet.http.HttpServletRequest;
import javax.validation.constraints.NotEmpty;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.*;
import java.sql.Clob;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class SharedFunctions {
    private final CrudService crudService;
    @Value("${ussd.switch.url}")
    private String ussdSwitchUrl;
    //@Value("${queue-publisher.url}") private String depositQueuePublisherUrl;
    @Value("${edms.base_url}") private String edmsBaseUrl;
    private final RabbitMQSender rabbitMQSender;

    private final RestTemplate restTemplate;

    public String getValue(String column, String table, String whereColumn, String whereValue, String additionalConditions) {
        String query = "SELECT " + column + " FROM " + table + " WHERE " + whereColumn + " = :value " + additionalConditions;
        List<String> result = crudService.fetchWithNativeQuery(query, new HashMap<String, Object>() {{
            put("value", whereValue);
        }}, 0, 1);
        return result.isEmpty() ? null : result.get(0);
    }

    public String getGlobalParamValue(@NotEmpty String parameter) {
        try{
            String query = "SELECT VALUE FROM SP_GLOBALPARAMS WHERE PARAMETER = :parameter";
            List<String> result = crudService.fetchWithNativeQuery(query, new HashMap<String, Object>() {{
                put("parameter", parameter);}}, 0, 1);
            return !ObjectUtils.isEmpty(result)
                    ? !ObjectUtils.isEmpty(result.get(0)) ? result.get(0) : ""
                    : "";
        }
        catch (Exception e){e.printStackTrace(); return "";}
    }

    public BigDecimal getBigDecimalValue(String column, String table, String whereColumn, String whereValue, String additionalConditions) {
        String query = "SELECT " + column + " FROM " + table + " WHERE " + whereColumn + " = :value " + additionalConditions;
        List<BigDecimal> result = crudService.fetchWithNativeQuery(query, new HashMap<String, Object>() {{
            put("value", whereValue);
        }}, 0, 1);
        return result.isEmpty() ? null : result.get(0);
    }

    public String hashSha256(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(input.getBytes());
            StringBuilder hexString = new StringBuilder(2 * hash.length);
            for (byte b : hash) {
                hexString.append(String.format("%02x", b));
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public String hashMD5(String rawPassword) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            md.update(String.valueOf(rawPassword).getBytes());
            byte[] byteData = md.digest();
            //convert the byte to hex format method 1
            StringBuilder sb = new StringBuilder();
            for (byte byteDatum : byteData) {
                sb.append(Integer.toString((byteDatum & 0xff) + 0x100, 16).substring(1));
            }

            return sb.toString();
        } catch (NoSuchAlgorithmException ex) {
            log.info("ERROR CREATING HASHED PASSWORD :: " + ex);
            throw new IllegalStateException("ERROR CREATING HASHED PASSWORD :: " + ex);
        }
    }


    public void auditPinReset(BigInteger clientId, BigInteger userId, BigDecimal memberClientId, String msisdn, String spCustId) {
        try {

            String query = "INSERT INTO SP_PIN_RESET_LOGS(ID, CLIENT_ID, USER_ID, MEMBER_CLIENT_ID, MSISDN, SP_CUST_ID, ACTION_TIME) " +
                    "VALUES (PIN_RESET_LOGS_SEQ.nextval, :clientId, :userId, :memberClientId, :msisdn, :spCustId, SYSTIMESTAMP)";

            Map<String, Object> params = new HashMap<>();
            params.put("clientId", !ObjectUtils.isEmpty(clientId) ? BigDecimal.valueOf(clientId.longValue()) : clientId);
            params.put("userId", !ObjectUtils.isEmpty(userId) ? BigDecimal.valueOf(userId.longValue()) : userId);
            params.put("memberClientId", memberClientId);
            params.put("msisdn", msisdn);
            params.put("spCustId", spCustId);

            crudService.executeNativeQuery(query, params);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void auditAction(String activity, String description, String sourceIp, String postdata, String getdata, String trxId, BigInteger userId) {
        try {
            String query = "INSERT INTO SP_AUDIT_TRAIL(ID, USER_ID, TYPE, DESCRIPTION, HOST_IP, TRX_ID) " +
                    "VALUES (SP_AUDIT_TRAIL_SEQ.nextval, :userId, :activity, :description, :sourceIp, :trxId)";

            Map<String, Object> params = new HashMap<>();
            params.put("userId", userId);
            params.put("activity", activity);
            params.put("description", description);
            params.put("sourceIp", sourceIp);
            params.put("trxId", trxId);

            crudService.executeNativeQuery(query, params);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void auditAction(String activity, String description, String sourceIp, String trxId, BigInteger userId) {
        try {
            String query = "INSERT INTO SP_AUDIT_TRAIL(ID, USER_ID, TYPE, DESCRIPTION, HOST_IP, TRX_ID) " +
                    "VALUES (SP_AUDIT_TRAIL_SEQ.nextval, :userId, :activity, :description, :sourceIp, :trxId)";

            Map<String, Object> params = new HashMap<>();
            params.put("userId", userId);
            params.put("activity", activity);
            params.put("description", description);
            params.put("sourceIp", sourceIp);
            params.put("trxId", trxId);

            crudService.executeNativeQuery(query, params);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getClientIpAddr(HttpServletRequest request) {
        if (null != request) {
            String ip = request.getHeader("X-Forwarded-For");
            if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
                ip = request.getHeader("Proxy-Client-IP");
            }
            if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
                ip = request.getHeader("WL-Proxy-Client-IP");
            }
            if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
                ip = request.getHeader("HTTP_CLIENT_IP");
            }
            if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
                ip = request.getHeader("HTTP_X_FORWARDED_FOR");
            }
            if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
                ip = request.getRemoteAddr();
            }
            return ip;
        }
        return null;
    }

    public static String generateRandomString(int length) {
        String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String DIGITS = "0123456789";
        String ALL_CHARACTERS = UPPERCASE  + DIGITS;
        SecureRandom random = new SecureRandom();
        StringBuilder stringBuilder = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(ALL_CHARACTERS.length());
            stringBuilder.append(ALL_CHARACTERS.charAt(index));
        }

        return stringBuilder.toString();
    }

    public String validateLksCbsAccount(String clientId, String accountNumber) {
        String response = "valid";

        // Get LKS validation value from configuration

         // Prepare request data
            String requestData = "{\"accountNumber\": \"" + accountNumber + "\", \"clientId\": \"" + clientId + "\"}";

            // Set headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            // Prepare HTTP request entity
            HttpEntity<String> requestEntity = new HttpEntity<>(requestData, headers);

            // Construct URL
            String url = ussdSwitchUrl + "/verifyaccount";

            // Create RestTemplate instance
            RestTemplate restTemplate = new RestTemplate();

            // Send HTTP request
            ResponseEntity<String> responseEntity = restTemplate.exchange(url, HttpMethod.POST, requestEntity, String.class);

            // Process HTTP response
            if (responseEntity.getStatusCode() == HttpStatus.OK) {
                String responseBody = responseEntity.getBody();
                // Process response body
                // Assuming response body contains a JSON like: {"responseCode": "00", "errorString": ""}
                // You may need to adjust this based on the actual response structure
                log.info("data received from ussd switch{}", responseBody);
                if (responseBody != null) {
                    JSONObject jsonObject = new JSONObject(responseBody);
                    if(jsonObject.has("responseCode") && (jsonObject.get("responseCode").equals("00") || jsonObject.get("responseCode").equals("000")))
                        return "valid";
                }
            } else {
                response = "invalid";
            }


        return response;
    }

    public  String generateNextMerchantCode(String currentCode) {
        StringBuilder nextCode = new StringBuilder();
        int carry = 1;

        for (int i = currentCode.length() - 1; i >= 0; i--) {
            char charAtPos = currentCode.charAt(i);
            int charValue = charAtPos - 'A'; // Convert character to 0-based value

            charValue += carry;
            carry = 0;

            if (charValue >= 26) {
                charValue -= 26;
                carry = 1;
            }

            nextCode.insert(0, (char) (charValue + 'A'));
        }

        if (carry == 1) {
            nextCode.insert(0, 'A');
        }

        return nextCode.toString();
    }

    // Function to replace placeholders in the template message
    String replacePlaceholders(String template, String[] placeholders, String[] replacements) {
        for (int i = 0; i < placeholders.length; i++) {
            template = template.replace(placeholders[i], replacements[i]);
        }
        return template;
    }

    public void sendMerchantCodeToCbs(String client_id, String phoneNumber, String accountNumber, String cbsAccountNo, String lksAccountName) {
        try {
            // Get client config
            String query = "SELECT PUSH_LKS_DETAILS_2_CBS FROM SP_CLIENTS WHERE CLIENT_ID = :clientId";
            Map<String, Object> params = new HashMap<>();
            params.put("clientId", client_id);
            List<BigDecimal> resultMsg = crudService.fetchWithNativeQuery(query, params, 0, 1);
            int clientConfig = 0;
            if (!ObjectUtils.isEmpty(resultMsg)) {
                clientConfig = resultMsg.get(0).intValue();
                log.info("Client config for passing merchant code to CBS: {} for client {}", clientConfig, client_id);
                if (clientConfig == 1) {
                    Map<String, Object> message = new HashMap<>();
                    message.put("merchantCode", accountNumber);
                    message.put("clientId", client_id);
                    message.put("cbsAccountNo", cbsAccountNo);
                    message.put("msisdn", phoneNumber);
                    message.put("merchantName", lksAccountName);

                    Map<String, Object> callback = new HashMap<>();
                    callback.put("callback", new Gson().toJson(message));


                    rabbitMQSender.send("DEPOSIT_SERVICE_XML", "DEPOSIT_SERVICE_XML", new Gson().toJson(callback));
                }
            }
        } catch (Exception e) {
            log.error("Error passing merchant code to CBS: {}", e.getMessage(), e);
            e.printStackTrace();
        }
    }
    public  String getCellStringValue(Cell cell) {
        if (cell == null) {
            return "";
        }

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                return String.valueOf((long) cell.getNumericCellValue());
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            default:
                return "";
        }
    }
    // Utility methods for validation
    public BigInteger validateAndConvertToBigInteger(String value, String fieldName) {
        try {
            return new BigInteger(value);
        } catch (NumberFormatException e) {
            System.err.println("Invalid number format for field " + fieldName + ": " + value);
            throw e;
        }
    }

    public int validateAndConvertToInteger(String value, String fieldName) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            System.err.println("Invalid number format for field " + fieldName + ": " + value);
            throw e;
        }
    }
    public BigDecimal getNextSequenceId(@NotEmpty String sequenceName) {
        String query = String.format("SELECT %s.nextval FROM DUAL", sequenceName) ;
        List<BigDecimal> result = crudService.fetchWithNativeQuery(query);
        return result.isEmpty() ? null : result.get(0);
    }




    public String randomPassword(int length) {
        String chars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!@#$%^&*()_-=+;:,.?";

        // Convert the string to a list of characters
        List<Character> charList = new ArrayList<>();
        for (char c : chars.toCharArray()) charList.add(c);

        // Shuffle the list of characters
        Collections.shuffle(charList, new Random());

        // Generate the password
        StringBuilder password = new StringBuilder(length);
        for (int i = 0; i < length; i++) password.append(charList.get(i));

        return password.toString();
    }

    public String getSpotCashPortalBaseUrl(){
        String baseUrl = getValue("VALUE", "SP_GLOBALPARAMS", "PARAMETER",
                "SPOTCASH_PORTAL_BASE_URL", ""
        );
        return baseUrl != null ? baseUrl : "";
    }

    public UploadedFileDetails getFileDetails(@NotNull MultipartFile file){
        try{
            String[] fileNameDetails = !ObjectUtils.isEmpty(file.getOriginalFilename())
                    ? file.getOriginalFilename().split("__:__") : new String[0];

            String originalFilename = fileNameDetails.length > 0 ? fileNameDetails[0] : "";
            String fileType = fileNameDetails.length > 1 ? fileNameDetails[1] : "";
            String mimeType = !originalFilename.isEmpty() ? URLConnection.guessContentTypeFromName(originalFilename) : "";
            String contentType = file.getContentType() != null ? file.getContentType() : "";

            return UploadedFileDetails.builder()
                    .fileName(originalFilename)
                    .fileType(fileType)
                    .mimeType(contentType)
                    .fileSize(file.getSize())
                    .base64String(Base64.getEncoder().encodeToString(file.getBytes()))
                    .build();
        }
        catch (Exception e){
            log.info("FAILED TO GET FILE DETAILS. ERROR: {}", e.getMessage());
            e.printStackTrace();
            return null;
        }
    }


    public boolean isInArray(String value, String[] array) {
        for (String item : array) {
            if (item.equals(value)) {
                return true;
            }
        }
        return false;
    }

    public String clobToString(Clob clob) {
        String response = "";
        StringBuilder sb = new StringBuilder();
        try(Reader reader = clob.getCharacterStream();
            BufferedReader br = new BufferedReader(reader)){
            String line;
            while (null != (line = br.readLine())) {
                sb.append(line);
            }
            response = sb.toString();
        } catch(Exception e) {
            e.printStackTrace();
        }
        return response;
    }
    public String getCurrentTransactionSequence(){
        List<String> result = crudService.fetchWithHibernateQuery("select currTxnId from SpTrxidSeq where rownum = 1", Collections.emptyMap());
        if(!result.isEmpty()){
            return  result.get(0);
        }
        return "";
    }
    public String getNewTransactionID(){
        String maxTrxId = "SP99ZZZ99";
        String currentTrxId = getCurrentTransactionSequence().trim();
        String newTrxId = "";

        String part1 = currentTrxId.substring(0, 2);
        String part2 = currentTrxId.substring(2, 4);
        String part3 = currentTrxId.substring(4, 7);
        String part4 = currentTrxId.substring(7);

        if (maxTrxId.equals(currentTrxId)) {
            return "-1";
        } else {
            if (Integer.parseInt(part4) < 99) {
                int newPart4 = Integer.parseInt(part4) + 1;
                part4 = newPart4 < 10 ? "0" + newPart4 : String.valueOf(newPart4);
            } else {
                part4 = "00"; // Reset part 4 to 00
                if (part3.compareTo("ZZZ") < 0) {
                    part3 = incrementPart3(part3);
                } else {
                    part3 = "AAA"; // Reset part 3 to AAA
                    if (Integer.parseInt(part2) < 99) {
                        int newPart2 = Integer.parseInt(part2) + 1;
                        part2 = newPart2 < 10 ? "0" + newPart2 : String.valueOf(newPart2);
                    }
                }
            }
        }

        newTrxId = part1 + part2 + part3 + part4;

        crudService.executeHibernateQuery("update SpTrxidSeq set currTxnId = '"+newTrxId+"'", Collections.emptyMap());

        return newTrxId;
    }
    public String incrementPart3(String sequence){
        // Increment the last character of the sequence
        char[] chars = sequence.toCharArray();
        // Increment the last character
        if (chars[2] < 'Z') {
            chars[2]++;
        } else {
            chars[2] = 'A';
            // Increment the middle character
            if (chars[1] < 'Z') {
                chars[1]++;
            } else {
                chars[1] = 'A';
                // Increment the first character
                if (chars[0] < 'Z') {
                    chars[0]++;
                }
            }
        }
        // Convert the character array back to a string
        sequence = new String(chars);

        return  sequence;
    }
    public String authenticateEdmsRequests(String authUsername,String authPassword,String authOrg) throws JSONException {

        RestTemplate restTemplate = new RestTemplate();
        String token = null;

        EdmsAuthRequest authRequest = new EdmsAuthRequest();
        authRequest.setEmail(authUsername);
        authRequest.setPassword(authPassword);
        authRequest.setOrgName(authOrg);

        try {

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<EdmsAuthRequest> requestEntity = new HttpEntity<>(authRequest, headers);

            String URL = edmsBaseUrl + "authenticate";

            ResponseEntity<EdmsAuthResponse> responseEntity = restTemplate.postForEntity(URL, requestEntity, EdmsAuthResponse.class);

            EdmsAuthResponse edmsAuthResponse = responseEntity.getBody();

            token = edmsAuthResponse.getData();

            return token;

        } catch (Exception ex) {
            log.error("Error generating token \n ", ex);
        }
        return  token;
    }
    public String encryptData(String data) {
        String iv = "fedcba9876543210"; // Same as in PHP
        String key = "0123456789abcdef"; // Same as in PHP

        String OPENSSL_CIPHER_NAME = "AES/CBC/PKCS5Padding"; // Equivalent of aes-128-cbc in OpenSSL
        int CIPHER_KEY_LEN = 16; // 128 bits

        try {
            // Ensure the key is exactly 16 bytes long
            if (key.length() < CIPHER_KEY_LEN) {
                key = String.format("%-16s", key).replace(' ', '0'); // 0 pad to length 16
            } else if (key.length() > CIPHER_KEY_LEN) {
                key = key.substring(0, CIPHER_KEY_LEN); // Truncate to 16 bytes
            }

            // Initialize Cipher
            Cipher cipher = Cipher.getInstance(OPENSSL_CIPHER_NAME);
            SecretKeySpec secretKey = new SecretKeySpec(key.getBytes("UTF-8"), "AES");
            IvParameterSpec ivSpec = new IvParameterSpec(iv.getBytes("UTF-8"));
            cipher.init(Cipher.ENCRYPT_MODE, secretKey, ivSpec);

            // Encrypt the data
            byte[] encryptedData = cipher.doFinal(data.getBytes("UTF-8"));

            // Encode to Base64
            String encodedEncryptedData = Base64.getEncoder().encodeToString(encryptedData);
            // The IV encoding is not returned as it is static in this example

            return encodedEncryptedData;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
    public String generateRandomPassword(int length) {
        String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
        String DIGITS = "0123456789";
        String SPECIAL_CHARACTERS = "!@#$%^&*()-_=+[]{}|;:',.<>?/";
        String ALL_CHARACTERS = UPPERCASE + LOWERCASE + DIGITS + SPECIAL_CHARACTERS;
        SecureRandom random = new SecureRandom();
        StringBuilder password = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(ALL_CHARACTERS.length());
            password.append(ALL_CHARACTERS.charAt(index));
        }

        return password.toString();
    }

    public String encodeToBase64(String data) {
        try {
            // Get the Base64 encoder
            Base64.Encoder encoder = Base64.getEncoder();
            // Convert the input string to bytes
            byte[] dataBytes = data.getBytes();
            // Perform the encoding
            String encodedString = encoder.encodeToString(dataBytes);
            // Return the encoded string
            return encodedString;
        }
        catch (Exception e){
            e.printStackTrace();
            log.info("Error Occured when encoding {}",e.getMessage());
            return null;
        }
    }

    public String shortenUrl(String longUrl) {
        String shortUrl = longUrl;
        try {
            String query = "SELECT VALUE FROM SP_GLOBALPARAMS WHERE PARAMETER = :value";
            List<String> result = crudService.fetchWithNativeQuery(query, new HashMap<String, Object>() {{
                put("value", "URL_SHORTENING_BASE_URL");
            }}, 0, 1);
            String baseUrl = result.isEmpty() ? null : result.get(0);
            log.info("Url Shortening Base Url {}",baseUrl);
            HashMap<String,String> urlShorteningRequestMap = new HashMap<>();
            urlShorteningRequestMap.put("longUrl",longUrl);
            Gson gson = new Gson();
            String json = gson.toJson(urlShorteningRequestMap);

            HttpHeaders headers = new HttpHeaders();
            //headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
            headers.set("X-Requested-With", "XMLHttpRequest");
            headers.set("Content-Type", "application/json");
            HttpEntity<Object> requestHeaders = new HttpEntity(json, headers);


            // make an HTTP POST request with headers
            log.info("Making request ---> url: {}", baseUrl);
            log.info("Making request ---> headers: {}", headers);
            log.info("Making request ---> body: {}", new ObjectMapper().writeValueAsString(urlShorteningRequestMap));
            RestTemplate restTemplate = new RestTemplate();
            ResponseEntity<String> response = restTemplate.postForEntity(baseUrl, requestHeaders, String.class);
            log.info("Request response ---> {}", response.toString());
            if(response.getStatusCode().is2xxSuccessful()){
                JSONObject responseBody = new JSONObject(response.getBody());
                log.info("responseBody :: " + responseBody);
                if(responseBody.get("responseCode").equals("00")){
                    shortUrl = responseBody.get("shortUrl").toString();
                }
            }
        }
        catch (Exception e){
            e.printStackTrace();
            log.info("Error Occured when shortening the url");
        }
        return  shortUrl;
    }
    public boolean isEndDateValid(String startDate, String endDate){
        Boolean isEndDateValid = false;
        try {
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
            Date startDateObj = formatter.parse(startDate);
            Date endDateObj = formatter.parse(endDate);

            if (startDateObj.compareTo(endDateObj) < 0) {
                isEndDateValid = true;
            }
        }
        catch (Exception e){
            log.error("Error occurred validating end date {}",e.getLocalizedMessage());
            e.printStackTrace();
        }
        return isEndDateValid;
    }

    public boolean isDateAfterOriginal(String drawDate, String originalDate){
        Boolean isDateValid = false;
        try {
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
            SimpleDateFormat originalDateformatter = new SimpleDateFormat("dd-MMM-yy");
            Date drawDateObj = formatter.parse(drawDate);
            Date originalDateObj = originalDateformatter.parse(originalDate);
            Date convertedOriginalDate = formatter.parse(formatter.format(originalDateObj));

            if (drawDateObj.compareTo(convertedOriginalDate) > 0 || drawDateObj.compareTo(convertedOriginalDate) == 0 ) {
                isDateValid = true;
            }
        }
        catch (Exception e){
            log.error("Error occurred validating end date {}",e.getLocalizedMessage());
            e.printStackTrace();
        }
        return isDateValid;
    }

    public boolean isDateBeforeOriginal(String drawDate, String originalDate){
        Boolean isDateValid = false;
        try {
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
            SimpleDateFormat originalDateformatter = new SimpleDateFormat("dd-MMM-yy");
            Date drawDateObj = formatter.parse(drawDate);
            Date originalDateObj = originalDateformatter.parse(originalDate);
            Date convertedOriginalDate = formatter.parse(formatter.format(originalDateObj));

            if (drawDateObj.compareTo(convertedOriginalDate) < 0 || drawDateObj.compareTo(convertedOriginalDate) == 0 ) {
                isDateValid = true;
            }
        }
        catch (Exception e){
            log.error("Error occurred validating end date {}",e.getLocalizedMessage());
            e.printStackTrace();
        }
        return isDateValid;
    }
    public  String executeShellCommand(String command) {
        StringBuilder output = new StringBuilder();

        try {
            // Execute the command
            Process process = Runtime.getRuntime().exec(command);

            // Read the output of the command
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                output.append(line).append("\n");
            }

            // Wait for the command to finish and get the exit code
            int exitCode = process.waitFor();
            if (exitCode != 0) {
                throw new IOException("Command failed with exit code: " + exitCode);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return output.toString();
    }
    // Helper method to check if the service ID corresponds to a reverse deposit service
    public boolean isReverseDepositService(String serviceId) {
        List<String> reverseDepositServiceIds = Arrays.asList("5", "6", "7", "18", "23", "600", "601", "602");
        return reverseDepositServiceIds.contains(serviceId);
    }
    public SpTransTempTable transTableToTransTempTable(SpTransTable spTransTable){
        return new SpTransTempTable(
                new BigInteger(String.valueOf(spTransTable.getId())),
                spTransTable.getTrxId(),
                spTransTable.getOriginalTxnId(),
                spTransTable.getClientId(),
                spTransTable.getServiceId(),
                spTransTable.getMsisdn(),
                spTransTable.getSourceMsisdn(),
                spTransTable.getAmount(),
                spTransTable.getSpotcashCommission(),
                spTransTable.getThirdpartyCharge(),
                spTransTable.getAmntColOne(),
                spTransTable.getAmntColTwo(),
                spTransTable.getTrxStatus(),
                spTransTable.getRespCode(),
                spTransTable.getDescription(),
                spTransTable.getRefId(),
                spTransTable.getCustomerName(),
                spTransTable.getThirdpartyInfo(),
                spTransTable.getAccountNumber(),
                spTransTable.getToAccount(),
                spTransTable.getRequestTime(),
                spTransTable.getRequestRespTime(),
                spTransTable.getTimeInitiated(),
                spTransTable.getTimeCompleted(),
                spTransTable.getAccesschannelId(),
                spTransTable.getThirdpartySid(),
                spTransTable.getBridgeIp(),
                spTransTable.getOtherFields(),
                spTransTable.getFailCount(),
                spTransTable.getIntermediateStatus(),
                spTransTable.getTransactionHash(),
                spTransTable.getProcessorFailCount().intValue(),
                spTransTable.getSyncStatus(),
                spTransTable.getConversationId(),
                spTransTable.getAgentId(),
                spTransTable.getAgentStoreId(),
                new BigDecimal(spTransTable.getCustBal()),
                spTransTable.getReverse(),
                spTransTable.getValidateTransaction(),
                spTransTable.getReverseCount(),
                spTransTable.getTrackStatus(),
                spTransTable.getLastReverseTime(),
                spTransTable.getSaccoCommission(),
                spTransTable.getRetryUtility(),
                spTransTable.getRetryUtilityCount(),
                spTransTable.getLastRetryUtilityTime(),
                spTransTable.getPaymentReference(),
                spTransTable.getRetryMpesaDeposit(),
                spTransTable.getRetryMpesaDepositCount(),
                spTransTable.getLastRetryMpesaDepositTime(),
                spTransTable.getReverseStatus(),
                spTransTable.getApproveReversal(),
                spTransTable.getProcessingFee(),
                spTransTable.getExtraData(),
                spTransTable.getValidateCount(),
                spTransTable.getLastValidateTime(),
                spTransTable.getFosaToBankRetryCount(),
                spTransTable.getLastFosaToBankRetryTime(),
                spTransTable.getFosaToBankReference(),
                spTransTable.getFosaToBankQueryStatus(),
                spTransTable.getSourceIp(),
                spTransTable.getUniqueMpesaReceipt(),
                spTransTable.getStoDuration(),
                spTransTable.getStoFrequency(),
                spTransTable.getStoType(),
                spTransTable.getRepaymentPeriod(),
                spTransTable.getEloanCode(),
                spTransTable.getGuarantorVerified(),
                spTransTable.getNoOfGuarantors(),
                spTransTable.getCbsResponseTime(),
                spTransTable.getLoanProductName(),
                spTransTable.getRepaymentFrequency(),
                spTransTable.getIdType(),
                spTransTable.getIdNumber(),
                spTransTable.getMpesaRegisteredName(),
                spTransTable.getLoanAmount(),
                spTransTable.getAccountType(),
                spTransTable.getLoanAppraisalStatus()
        );
    }

    String randomAlphaNumericString(int length){
        final String ALPHANUM = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        try{
            Random random = new Random();
            StringBuilder sb = new StringBuilder(length);
            for (int i = 0; i < length; i++) {
                int index = random.nextInt(ALPHANUM.length());
                sb.append(ALPHANUM.charAt(index));
            }
            return sb.toString();
        }
        catch(Exception e){log.error("Failed to create a random alpha numeric string. error: {}", e.getMessage() ); e.printStackTrace();}

        return "";
    }
    // Method to ping the host and check the status
    public String getStatus(String hostUrl) {
        try {
            // Make a GET request to the client's host URL to check its status.
            String url = hostUrl + "/authenticate";
            restTemplate.getForObject(url, String.class);
            return "up";  // If response is 2xx (success), return "up"
        } catch (HttpClientErrorException e) {
            // Check if the response status is in the 400 range
            if (e.getStatusCode().is4xxClientError()) {
                log.info("Received 4xx error, but service is considered up: " + e.getStatusCode());
                return "up";
            } else {
                log.error("Service is down due to error: {} ", e.getMessage());
                return "down";
            }
        } catch (Exception e) {
            e.printStackTrace();
            log.error("An unexpected error occurred: ", e);
            return "down";
        }
    }
    public String getMsisdnError(String msisdn) {
        return "Invalid MSISDN format: " + msisdn;
    }
    public String getPhoneNumberError(String phoneNumber) {
        return "Invalid Phone Number format: " + phoneNumber;
    }

    public String getTillError() {
        return "Missing Till Number for TILL disbursement";
    }
    public String getFosaError() {
        return "Missing Account Number for FOSA disbursement";
    }
    public String getPaybillError() {
        return "Missing Paybill Number or Account Number for PAYBILL disbursement";
    }



}
