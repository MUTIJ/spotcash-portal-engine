package com.tangazoletu.spotcashPortalEngine.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tangazoletu.spotcashPortalEngine.dto.ApiResponse;
import com.tangazoletu.spotcashPortalEngine.dto.ClientAppConfigsRequest;
import com.tangazoletu.spotcashPortalEngine.entity.*;
import com.tangazoletu.spotcashPortalEngine.enums.ApiResponseCode;
import com.tangazoletu.spotcashPortalEngine.repo.CrudService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDateTime;
import java.util.*;

@Service
@Slf4j
@AllArgsConstructor
public class ProcessCaseService {

    private final SharedFunctions sharedFunctions;
    private final CrudService crudService;

    private final ObjectMapper mapper = new ObjectMapper();

    public ApiResponse processOtpConfig(JSONObject request, SpUser apiUser, HttpServletRequest servletRequest, HttpServletResponse servletResponse) throws JsonProcessingException {
        String notification = "";

        if (request.has("action") && String.valueOf(request.get("action")).equalsIgnoreCase("delete")) {
            // update column InTRASH to YES
            String cell = request.getString("cell");
            String stringQuery = "UPDATE CLIENT_SERVICES_OTP_CONFIG SET INTRASH = 'YES' WHERE ID = '"+cell+"'";
            crudService.executeNativeQuery(stringQuery, Collections.emptyMap());
            notification = "Successfully deleted OTP Config";

            sharedFunctions.auditAction("DELETE", "Deleted OTP CONFIG of ID "+ cell, servletRequest.getRemoteAddr(), cell, apiUser.getId() );

        } else {

            String ussd_service_id = request.getString("ussd_service_id");
            String client_id =request.getString("client_id");
            String ussd =request.getString("ussd");
            String whatsapp =request.getString("whatsapp");
            String cell = request.getString("cell");

            if (request.has("cell") && !request.getString("cell").isEmpty()) {
                //update the product details

                String updateQuery = "UPDATE CLIENT_SERVICES_OTP_CONFIG SET CLIENT_ID ='"+client_id+"',USSD_SERVICE_ID ='"+ussd_service_id+"',USSD_CHANNEL ='"+ussd+"',WHATSAPP_CHANNEL='"+whatsapp+"' WHERE ID = '"+cell+"'";
                crudService.executeNativeQuery(updateQuery, Collections.emptyMap());
                notification = "Successfully updated OTP Config";

                sharedFunctions.auditAction("UPDATE", "Updated OTP CONFIG of ID "+ cell, servletRequest.getRemoteAddr(), cell, apiUser.getId() );
            } else {
                //insert a new product

                String updateQuery = "INSERT INTO CLIENT_SERVICES_OTP_CONFIG (ID,CLIENT_ID,USSD_CHANNEL,WHATSAPP_CHANNEL) VALUES(OTP_CONFIG_SEQ.nextval,"+client_id+",'"+ussd+"','"+whatsapp+"')";
                crudService.executeNativeQuery(updateQuery, Collections.emptyMap());

                notification = "Successfully saved OTP Config";

            }
        }

        return ApiResponse.builder()
                .responseMessage(notification)
                .responseCode(ApiResponseCode.SUCCESS)
                .build();

    }


    public ApiResponse processChannelSubscription(JSONObject request, SpUser apiUser, HttpServletRequest servletRequest, HttpServletResponse servletResponse) throws JsonProcessingException {

        ApiResponse apiResponse = ApiResponse.builder().responseCode(ApiResponseCode.FAIL)
                .responseMessage("Failed to process request").build();

        String notification = "";

        String ids = request.getString("primarykey");
        List<String> idList = Arrays.asList(ids.split(","));

        if (!idList.isEmpty()){

            String query = "SELECT ID,CLIENT_ID FROM SP_CUSTOMERS WHERE INTRASH='NO' AND ID IN (:ids)";
            HashMap<String, Object> idMap =  new HashMap<String, Object>(){{put("ids", idList);}};
            List<Object[]> spCustomers = crudService.fetchWithNativeQuery(query, idMap, 0, crudService.DEFAULT_PAGE_SIZE);

            for (Object[] spCustomer: spCustomers) {

                BigDecimal custId = spCustomer[0] != null ? (BigDecimal) spCustomer[0] : null;
                BigDecimal clientId = spCustomer[1] != null ? (BigDecimal) spCustomer[1] : null;

                String custConfigQuery = "SELECT USE_MEMBER_CHANNELS FROM SP_CLIENTS_APP_CONFIGURATIONS WHERE CLIENT_ID='" +clientId+ "'";

                List<BigDecimal> custConfigQueryFetch = crudService.fetchWithNativeQuery(custConfigQuery, Collections.emptyMap(), 0, 1);
                BigDecimal useMemberChannel = !custConfigQueryFetch.isEmpty() ? custConfigQueryFetch.get(0) : BigDecimal.ZERO;

                if (useMemberChannel.equals(new BigDecimal("1"))){

                    String channel = request.getString("confirm_status");

                    String deleteQuery = "DELETE FROM CUSTOMER_CHANNEL_SUBSCRIPTIONS WHERE CUSTOMER_ID = '"+custId+"' AND ACCESSCHANNEL_ID='" +channel +"'";
                    crudService.executeNativeQuery(deleteQuery, Collections.emptyMap());

                    String insertQuery = "Insert into CUSTOMER_CHANNEL_SUBSCRIPTIONS (ID,CUSTOMER_ID, ACCESSCHANNEL_ID,STATUS) values (SP_CUST_CHANNEL_SUB_SEQ.nextval, "+custId+",'"+channel+"','1')";
                    crudService.executeNativeQuery(insertQuery, Collections.emptyMap());

                    notification = "Member subscription successfully updated.";

                } else {
                    notification = "Client not subscribed to service";
                }


            }

            return ApiResponse.builder()
                    .responseMessage(notification)
                    .responseCode(ApiResponseCode.SUCCESS)
                    .build();
        }

        return apiResponse;

    }

    public ApiResponse processSmsReset(JSONObject request, SpUser apiUser, HttpServletRequest servletRequest, HttpServletResponse servletResponse) throws JsonProcessingException {

        ApiResponse apiResponse = ApiResponse.builder().responseCode(ApiResponseCode.FAIL)
                .responseMessage("Failed to process request").build();

        String notification = "";

        String ids = request.getString("primarykey");
        List<String> idList = Arrays.asList(ids.split(","));

        if (!idList.isEmpty()){

            for (String idItem : idList){

                SpMessages spMessage = crudService.findEntity(new BigDecimal(idItem), SpMessages.class);

                if (spMessage.getStatus().equals(new BigInteger("0"))){

                    spMessage.setStatus(new BigInteger("1"));
                    crudService.saveOrUpdate(spMessage);

                    SpTransDiag transDiag = new SpTransDiag();
                    transDiag.setTrxId(spMessage.getTrxId());
                    transDiag.setAction("Resolving Pending Sms");
                    transDiag.setStatus("CONFIRMED");
                    transDiag.setTimeInitiated(new Date());
                    transDiag.setTimeCompleted(new Date());
                    transDiag.setInitiatedBy(new BigInteger("0"));
                    transDiag.setDescription(request.getString("comments"));
                    transDiag.setReason("Sms failed to be sent");

                    crudService.save(transDiag);

                }

            }

            return ApiResponse.builder()
                    .responseMessage(notification)
                    .responseCode(ApiResponseCode.SUCCESS)
                    .build();
        } else {
            return apiResponse;
        }


    }

    public ApiResponse processValueAdClient(JSONObject request, SpUser apiUser, HttpServletRequest servletRequest, HttpServletResponse servletResponse) throws JsonProcessingException {

        return null;
    }

    public ApiResponse processScoreCards(JSONObject request, SpUser apiUser, HttpServletRequest servletRequest, HttpServletResponse servletResponse) throws JsonProcessingException {

        log.info("Received SCORE CARDS request ::::::::::::::::::::::: {}", mapper.writeValueAsString(request));

        String notification = "";

        if (request.has("action") && String.valueOf(request.get("action")).equalsIgnoreCase("delete")) {
            // update column InTRASH to YES

            String stringQuery = "UPDATE SP_SCORE_CARDS SET INTRASH = 'YES' WHERE ID = :id";
            crudService.executeHibernateQuery(stringQuery, new HashMap<String, Object>() {{
                put("id", request.getString("cell"));
            }});
            notification = "Successfully deleted loan product";
        } else {

            if (request.has("cell") && !request.getString("cell").isEmpty()) {
                //update the product details

                notification = "Successfully updated loan product";
            } else {
                //insert a new product
                notification = "Successfully saved loan product";
            }
        }


        return ApiResponse.builder()
                .responseMessage(notification)
                .responseCode(ApiResponseCode.SUCCESS)
                .build();
    }

    public ApiResponse processLoanProducts(JSONObject request, SpUser apiUser, HttpServletRequest servletRequest, HttpServletResponse servletResponse) {

        try {

            String notification = "";

            if (request.has("action") && String.valueOf(request.get("action")).equalsIgnoreCase("delete")) {
                // update column InTRASH to YES

                String stringQuery = "UPDATE SP_LOAN_PRODUCTS SET INTRASH = 'YES' WHERE ID = :id";
                crudService.executeHibernateQuery(stringQuery, new HashMap<String, Object>() {{
                    put("id", request.getString("cell"));
                }});
                notification = "Successfully deleted loan product";
            }
            else {
                SpLoanProducts loanProduct = new SpLoanProducts();

                Map<String, Object> params = new HashMap<>();
                loanProduct.setProductName(request.getString("product_name"));
                loanProduct.setMinAmount(new BigInteger(request.getString("minimum_amount")));
                loanProduct.setMaxAmount(new BigInteger(request.getString("maximum_amount")));
                loanProduct.setMinPeriod(new BigInteger(request.getString("minimum_period")));
                loanProduct.setMaxPeriod(new BigInteger(request.getString("maximum_period")));
                loanProduct.setDisbursement(request.getString("disbursement"));
                loanProduct.setApprovalType(request.getString("approvalType"));
                loanProduct.setProcessingFee(new BigInteger(request.getString("processing_fee")));
                if(!ObjectUtils.isEmpty(request.getString("default_penalty_rate"))){
                    loanProduct.setDefaultPenaltyRate(new BigDecimal(request.getString("default_penalty_rate")));
                }
                loanProduct.setInterestRate(new BigDecimal(request.getString("interest_rate")));
                loanProduct.setProductStatus(request.getString("productStatus"));
                loanProduct.setClientId(new BigInteger(request.getString("client_id")));
                loanProduct.setNoOfGuarantors(new BigInteger(request.getString("no_of_guarantors")));
                loanProduct.setProductCode(request.getString("loan_code"));
                loanProduct.setApprovalLifetime(new BigInteger(request.getString("approval_lifetime")));
                loanProduct.setGuaranteePercentage(new BigInteger(request.getString("guarantee_percentage")));
                loanProduct.setSelfGuarantorship(new BigInteger(request.getString("self_guarantorship")));
                loanProduct.setSpComputeLimit(new BigInteger(request.getString("sp_compute_limit")));
                loanProduct.setAutoReject(new BigInteger(request.getString("auto_reject")));
                loanProduct.setCheckPendingLoans(new BigInteger(request.getString("check_pending_loans")));
                loanProduct.setWhitelistProduct(new BigInteger(request.getString("whitelist_product")));
                loanProduct.setNumbersWhitelist(request.getString("numbers_whitelist"));
                loanProduct.setLoanTopup(new BigInteger(request.getString("loan_topup")));
                loanProduct.setCancelPendingLoans(new BigInteger(request.getString("cancel_pending_loans")));
                loanProduct.setStandaloneScoring(new BigInteger(request.getString("standalone_scoring")));
                loanProduct.setScoreUrl(request.getString("scoring_url"));
                loanProduct.setCheckGuarantorMembership(new BigInteger(request.getString("check_guarantor_membership")));
                loanProduct.setValidateGuarantorAmount(new BigInteger(request.getString("validate_guarantor_amount")));
                loanProduct.setComputeLoanAmount(new BigInteger(request.getString("compute_loan_amount")));
                loanProduct.setCheckCbsAppraisal(new BigInteger(request.getString("check_cbs_appraisal")));
                loanProduct.setLoanRefinance(new BigInteger(request.getString("loan_refinance")));
                loanProduct.setLoanValidation(new BigInteger(request.getString("loan_validation")));
                loanProduct.setLoanType(request.getString("loan_type"));

                if (request.has("cell") && !request.getString("cell").isEmpty()) {
                    loanProduct.setId(new BigDecimal(request.getString("cell")));
                    SpLoanProducts savedProduct = crudService.findEntity(new BigDecimal(request.getString("cell")), SpLoanProducts.class);
                    loanProduct.setDateCreated(savedProduct.getDateCreated());
                    loanProduct.setIntrash(savedProduct.getIntrash());
                    //update the product details
                    crudService.saveOrUpdate(loanProduct);
                    notification = "Successfully updated loan product";
                    log.info("UPDATED LOAN PRODUCT {}", mapper.writeValueAsString(loanProduct));
                }
                else {
                    //insert a new product
                    loanProduct.setDateCreated(new Date());
                    loanProduct.setIntrash("NO");
                    crudService.save(loanProduct);
                    notification = "Successfully saved loan product";
                    log.info("Saved LOAN PRODUCT {}", mapper.writeValueAsString(loanProduct));
                }
            }

            return ApiResponse.builder()
                    .responseCode(ApiResponseCode.SUCCESS)
                    .responseMessage(notification)
                    .build();

        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

    }

    public ApiResponse processDemoCustomers(JSONObject request, SpUser apiUser, HttpServletRequest servletRequest, HttpServletResponse servletResponse) throws JsonProcessingException {

        return null;
    }

    public ApiResponse processBulkVoucher(JSONObject request, SpUser apiUser, HttpServletRequest servletRequest, HttpServletResponse servletResponse) throws JsonProcessingException {

        return null;
    }

    public ApiResponse processTxnReset(JSONObject request, SpUser apiUser, HttpServletRequest servletRequest, HttpServletResponse servletResponse) throws JsonProcessingException {

        ApiResponse apiResponse = ApiResponse.builder().responseCode(ApiResponseCode.FAIL)
                .responseMessage("Failed to process request").build();

        String notification = "";

        String ids = request.getString("primarykey");
        List<String> idList = Arrays.asList(ids.split(","));

        if (!idList.isEmpty()){

            String query = "SELECT ID,TRX_ID,ACTION FROM SP_TRANS_DIAG WHERE STATUS='AUTHORISED'AND ID IN (:trxIds)";
            HashMap<String, Object> idMap =  new HashMap<String, Object>(){{put("trxIds", idList);}};
            List<Object[]> transDiags = crudService.fetchWithNativeQuery(query, idMap, 0, crudService.DEFAULT_PAGE_SIZE);

            for (Object[] transDiag: transDiags){

                BigDecimal diagId = transDiag[0] != null ? (BigDecimal) transDiag[0] : null;
                String diagTrxId = transDiag[1] != null ? (String) transDiag[1] : "";
                String diagAction = transDiag[2] != null ? (String) transDiag[2] : "";

                String trxStatusQuery = "select ID, TRX_STATUS from SP_TRANS_TEMP_TABLE where TRX_ID = :trx_id";
                HashMap<String, Object> trxStatusQueryValue =  new HashMap<String, Object>(){{put("trx_id", diagTrxId);}};
                List<Object[]> tempTransaction = crudService.fetchWithNativeQuery(trxStatusQuery, trxStatusQueryValue, 0, 1);

                Object[] obj = tempTransaction.get(0);

                if (Objects.equals(request.getString("confirm_status"), "confirm")){

                    if (obj != null){
                        BigInteger tempTrxId = obj[0] != null ? (BigInteger) obj[0] : null;
                        SpTransTempTable spTransTempTable = crudService.findEntity( tempTrxId, SpTransTempTable.class);

                        spTransTempTable.setRespCode("00");
                        spTransTempTable.setDescription("Processed Successfully");
                        spTransTempTable.setTransactionHash(null);
                        spTransTempTable.setTimeCompleted(null);
                        spTransTempTable.setTrackStatus(new BigInteger("0"));
                        spTransTempTable.setRespCode("00");

                        if (spTransTempTable.getTrxStatus().equals(new BigInteger("3"))){
                            spTransTempTable.setIntermediateStatus(new BigInteger("5"));
                            spTransTempTable.setTrxStatus(new BigInteger("2"));
                        } else {
                            spTransTempTable.setIntermediateStatus(new BigInteger("0"));
                            spTransTempTable.setTrxStatus(new BigInteger("2"));
                        }

                        crudService.saveOrUpdate(spTransTempTable);
                    } else {
                        String tempTableQuery = "select ID from SP_TRANS_TABLE where TRX_ID = :$trx_id";
                        HashMap<String, Object> tempTableQueryValue =  new HashMap<String, Object>(){{put("trx_id", diagTrxId);}};
                        List<Object[]> tempList = crudService.fetchWithNativeQuery(tempTableQuery, tempTableQueryValue, 0, 1);

                        Object[] objTempTable = tempList.get(0);
                        BigInteger tempTrxId = objTempTable[0] != null ? (BigInteger) objTempTable[0] : null;

                        SpTransTable spTransTable = crudService.findEntity(tempTrxId, SpTransTable.class);
                        SpTransTempTable spTransTempTable = sharedFunctions.transTableToTransTempTable(spTransTable);

                        spTransTempTable.setDescription("Processed Successfully");
                        spTransTempTable.setTransactionHash(null);
                        spTransTempTable.setTimeCompleted(null);
                        spTransTempTable.setTrackStatus(new BigInteger("0"));
                        spTransTempTable.setRespCode("00");

                        if (spTransTempTable.getTrxStatus().equals(new BigInteger("3"))){
                            spTransTempTable.setIntermediateStatus(new BigInteger("5"));
                            spTransTempTable.setTrxStatus(new BigInteger("2"));
                        } else {
                            spTransTempTable.setIntermediateStatus(new BigInteger("0"));
                            spTransTempTable.setTrxStatus(new BigInteger("2"));
                        }

                        crudService.remove(spTransTable);
                        crudService.saveOrUpdate(spTransTempTable);

                    }

                    String diagUpdate = "UPDATE SP_TRANS_DIAG SET STATUS='CONFIRMED',TIME_COMPLETED=SYSTIMESTAMP,COMPLETED_BY="+ apiUser.getId()+",COMPLETION_NOTES='"+request.getString("comment")+"' WHERE ID=':id'";
                    HashMap<String, Object> diagMap =  new HashMap<String, Object>(){{put("id", diagId);}};
                    crudService.executeHibernateQuery(diagUpdate, diagMap);

                } else {

                    String updateQuery = "";

                    if (obj != null){
                        updateQuery = "UPDATE SP_TRANS_TEMP_TABLE SET TRX_STATUS='4' WHERE TRX_ID=':trx_id'";
                    } else {
                        updateQuery = "UPDATE SP_TRANS_TABLE SET TRX_STATUS='4' WHERE TRX_ID=':trx_id'";
                    }

                    crudService.executeHibernateQuery(updateQuery, trxStatusQueryValue);

                    String diagUpdate = "UPDATE SP_TRANS_DIAG SET STATUS='REJECTED',TIME_COMPLETED=SYSTIMESTAMP,COMPLETED_BY="+ apiUser.getId()+",COMPLETION_NOTES='"+request.getString("comment")+"' WHERE ID=':id'";
                    HashMap<String, Object> diagMap =  new HashMap<String, Object>(){{put("id", diagId);}};
                    crudService.executeHibernateQuery(diagUpdate, diagMap);

                }

            }


            return ApiResponse.builder()
                    .responseMessage(notification)
                    .responseCode(ApiResponseCode.SUCCESS)
                    .build();


        } else {
            return apiResponse;
        }

    }

    public ApiResponse processCompleteTrxToFloat(JSONObject request, SpUser apiUser, HttpServletRequest servletRequest, HttpServletResponse servletResponse) throws JsonProcessingException {

        String notification = "";

        String ids = request.getString("primarykey");
        List<String> idList = Arrays.asList(ids.split(","));

        String sourceIP = servletRequest.getRemoteAddr();

        if (!idList.isEmpty()){

            String query = "SELECT ID,CLIENT_ID, TRX_ID,msisdn,CUSTOMER_NAME, AMOUNT,SERVICE_ID,TIME_INITIATED,REF_ID FROM SP_TRANSACTIONS WHERE ID IN (:trxIds)";
            HashMap<String, Object> idMap =  new HashMap<String, Object>(){{put("trxIds", idList);}};
            List<Object[]> spTransactions = crudService.fetchWithNativeQuery(query, idMap, 0, crudService.DEFAULT_PAGE_SIZE);

            for (Object[] spTransaction: spTransactions){

                BigInteger id = spTransaction[0] != null ? (BigInteger) spTransaction[0] : null;
                BigInteger clientId = spTransaction[1] != null ? (BigInteger) spTransaction[1] : null;
                String trxId = spTransaction[2] != null ? (String) spTransaction[2] : "";
                String customerName = spTransaction[3] != null ? (String) spTransaction[3] : "";
                String msisdn = spTransaction[4] != null ? (String) spTransaction[4] : "";
                BigDecimal amount = spTransaction[5] != null ? (BigDecimal) spTransaction[5] : null;
                BigInteger serviceId = spTransaction[6] != null ? (BigInteger) spTransaction[6] : null;
                Date timeInitiated = spTransaction[7] != null ? (Date) spTransaction[7] : null;
                String refId = spTransaction[8] != null ? (String) spTransaction[8] : "";

                if (serviceId != null){
                    if (serviceId.equals(new BigInteger("5"))
                            || serviceId.equals(new BigInteger("6"))
                            || serviceId.equals(new BigInteger("7"))
                            || serviceId.equals(new BigInteger("600"))
                            || serviceId.equals(new BigInteger("601"))
                            || serviceId.equals(new BigInteger("602"))
                            || serviceId.equals(new BigInteger("23"))
                    ){
                        SpTransDiag transDiag = new SpTransDiag();
                        transDiag.setTrxId(trxId);
                        transDiag.setAction("Complete To Float");
                        transDiag.setStatus("AUTHORISED");
                        transDiag.setTimeInitiated(timeInitiated);
                        transDiag.setTimeCompleted(new Date());
                        transDiag.setInitiatedBy(new BigInteger("0"));
                        transDiag.setDescription(request.getString("description"));
                        transDiag.setReason("Failed");

                        crudService.save(transDiag);

                        notification = "Transaction(s) Completion initiated successfully";

                        String auditDescription = String.format("Successfully Initiated Reset of ("+ trxId+")  SpotCash transaction:");

                        sharedFunctions.auditAction("RESET TRANSACTION", auditDescription,
                                sourceIP, trxId, apiUser.getId());

                    } else {
                        notification = "Transaction(s) is not a C2B.";
                    }

                } else {
                    notification = "Transaction(s) Initiation failed.";
                }

            }

        } else {
            notification = "Transaction(s) Initiation failed.";
        }

        return ApiResponse.builder()
                .responseMessage(notification)
                .responseCode(ApiResponseCode.SUCCESS)
                .build();
    }

    public ApiResponse processResetTxn(JSONObject request, SpUser apiUser, HttpServletRequest servletRequest, HttpServletResponse servletResponse) throws JsonProcessingException {

        ApiResponse apiResponse = ApiResponse.builder().responseCode(ApiResponseCode.FAIL)
                .responseMessage("Failed to process request").build();

        String notification = "";

        String ids = request.getString("primarykey");
        List<String> idList = Arrays.asList(ids.split(","));

        String sourceIP = servletRequest.getRemoteAddr();

        if (!idList.isEmpty()){

            String query = "SELECT TRX_ID,SERVICE_ID,TIME_INITIATED FROM SP_TRANSACTIONS WHERE ID IN (:trxIds)";
            HashMap<String, Object> idMap =  new HashMap<String, Object>(){{put("trxIds", idList);}};
            List<Object[]> spTransactions = crudService.fetchWithNativeQuery(query, idMap, 0, crudService.DEFAULT_PAGE_SIZE);

            for (Object[] spTransaction: spTransactions){

                String trxId = spTransaction[0] != null ? (String) spTransaction[0] : "";
                BigDecimal serviceId = spTransaction[1] != null ? (BigDecimal) spTransaction[1] : null;
                Date timeInitiated = spTransaction[2] != null ? (Date) spTransaction[2] : null;


                if (serviceId != null){
                    if (!serviceId.equals(new BigDecimal("1")) && !serviceId.equals(new BigDecimal("3")) && !serviceId.equals(new BigDecimal("21"))){
                        notification = "Transaction(s) is not a B2C.";
                    } else {
                        String updateQuery = "UPDATE SP_TRANS_TEMP_TABLE SET TRX_STATUS='5' WHERE ID=:trxId";
                        crudService.executeHibernateQuery(updateQuery,new HashMap<String, Object>() {{
                            put("trxId",trxId);
                        }});

                        updateQuery = "UPDATE SP_TEMP_TABLE SET TRX_STATUS='5' WHERE ID=:trxId";
                        crudService.executeHibernateQuery(updateQuery,new HashMap<String, Object>() {{
                            put("trxId",trxId);
                        }});

                        SpTransDiag transDiag = new SpTransDiag();
                        transDiag.setTrxId(trxId);
                        transDiag.setAction("Reset Transaction");
                        transDiag.setStatus("AUTHORISED");
                        transDiag.setTimeInitiated(timeInitiated);
                        transDiag.setTimeCompleted(new Date());
                        transDiag.setInitiatedBy(new BigInteger("0"));
                        transDiag.setDescription(request.getString("description"));
                        transDiag.setReason("Failed");

                        crudService.save(transDiag);

                        notification = "Transaction(s) Completion initiated successfully";

                        String auditDescription = String.format("Successfully Initiated Reset of ("+ trxId+")  SpotCash transaction:");

                        sharedFunctions.auditAction("RESET TRANSACTION", auditDescription,
                                sourceIP, trxId, apiUser.getId());

                    }

                } else {
                    notification = "Transaction(s) Initiation failed.";
                }

            }

        } else {
            notification = "Transaction(s) Initiation failed.";
        }

        return ApiResponse.builder()
                .responseMessage(notification)
                .responseCode(ApiResponseCode.SUCCESS)
                .build();
    }

}
