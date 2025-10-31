package com.tangazoletu.spotcashPortalEngine.service;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tangazoletu.spotcashPortalEngine.dto.CreateFileRequest;
import com.tangazoletu.spotcashPortalEngine.dto.EdmsResponseData;
import com.tangazoletu.spotcashPortalEngine.dto.FileData;
import com.tangazoletu.spotcashPortalEngine.dto.UploadedFileDetails;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;

@Slf4j
@Service
public class DmsService {

    @Value("${edms.base_url}")
    private String edmsBaseUrl;

    @Value("${edms.username}")
    private String authUsername;

    @Value("${edms.password}")
    private String authPassword;

    @Value("${edms.org}")
    private String authOrg;

    @Autowired
    SharedFunctions sharedFunctions;

    @Autowired
    RestTemplate restTemplate;

    ObjectMapper objectMapper = new ObjectMapper().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    public String uploadFiles(CreateFileRequest request){
        EdmsResponseData response = null;
        String downLoadUrl = "";
        try {
            String token = sharedFunctions.authenticateEdmsRequests(authUsername, authPassword, authOrg);

            HttpHeaders headers = new HttpHeaders();
            headers.set("ULINZI", "Bearer " + token);
            headers.setContentType(MediaType.MULTIPART_FORM_DATA);

            String url = edmsBaseUrl + "documents/upload";

            MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
            body.add("orgId", request.getOrgId());

            for (MultipartFile file : request.getFiles()) {
                UploadedFileDetails fileDetails = sharedFunctions.getFileDetails(file);
                ByteArrayResource resource = new ByteArrayResource(file.getBytes()) {
                    @Override
                    public String getFilename() {
                        return fileDetails != null ? fileDetails.getFileName() : file.getOriginalFilename();
                    }
                };
                body.add("files", resource);
            }

            HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);

            ResponseEntity<String> res = restTemplate.exchange(url, HttpMethod.POST, requestEntity, String.class);
            if(res.getStatusCode().is2xxSuccessful()){
                response = objectMapper.readValue(res.getBody(), EdmsResponseData.class);
                if(response.getReturnCode().equalsIgnoreCase("00")){
                    FileData[] fileData = response.getData();
                    BigDecimal docId = fileData[0].getId();
                    downLoadUrl = edmsBaseUrl.concat("documents/download/"+docId);
                }
            }
            log.info("DMS Create file response. {}", response);

        } catch (Exception ex) {
            log.info("Error creating document \n ", ex);
            ex.printStackTrace();
        }
        return downLoadUrl;
    }

    public ResponseEntity<String> updateDmsFiles(CreateFileRequest request,String id){
        ResponseEntity<String> response = null;
        RestTemplate restTemplate = new RestTemplate();

        try {

            String token = sharedFunctions.authenticateEdmsRequests(authUsername, authPassword, authOrg);

            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", "Bearer " + token);
            headers.setContentType(MediaType.MULTIPART_FORM_DATA);

            String URL = edmsBaseUrl + "documents/update/"+id;

            MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();

            // Convert MultipartFile to ByteArrayResource for each file
            for (MultipartFile file : request.getFiles()) {
                ByteArrayResource resource = new ByteArrayResource(file.getBytes()) {
                    @Override
                    public String getFilename() {
                        return file.getOriginalFilename();
                    }
                };
                body.add("file", resource);
            }

            HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);

            response = restTemplate.exchange(URL, HttpMethod.POST, requestEntity, String.class);

            return response;


        } catch (Exception ex) {
            log.error("Error updating edm document ", ex);
        }

        return response;
    }

    public ResponseEntity<String> deleteDmsFile(String id){
        ResponseEntity<String> response = null;
        RestTemplate restTemplate = new RestTemplate();

        try {

            String token = sharedFunctions.authenticateEdmsRequests(authUsername,authPassword,authOrg);
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", "Bearer " + token);
            headers.setContentType(MediaType.APPLICATION_JSON);

            String URL = edmsBaseUrl + "/documents/delete/" + id;

            HttpEntity<String> entity = new HttpEntity<>(headers);

            response = restTemplate.exchange(URL, HttpMethod.DELETE,entity,String.class);

            log.info("This is the delete documents response : {}", response);

            return  response;

        } catch (Exception ex) {
            log.error("Error deleting documents. \n ", ex);
        }
        return response;
    }

    public ResponseEntity<?> fetchDmsDocumentsById(String id){
        ResponseEntity<?> response = null;

        RestTemplate restTemplate = new RestTemplate();

        try{
            String token = sharedFunctions.authenticateEdmsRequests(authUsername,authPassword,authOrg);

            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", "Bearer " + token);
            headers.setContentType(MediaType.APPLICATION_JSON);

            String URL = edmsBaseUrl + "/documents/read/" + id;

            HttpEntity<String> entity = new HttpEntity<>(headers);


            response = restTemplate.exchange(URL, HttpMethod.GET,entity,String.class);

            log.info("This is the fetch documents response : {}", response);

            return  response;

        }catch (Exception ex){
            log.info("Error fetching documents: \n ", ex);
        }

        return response;
    }

}

