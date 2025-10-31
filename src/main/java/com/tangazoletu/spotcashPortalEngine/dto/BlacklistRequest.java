package com.tangazoletu.spotcashPortalEngine.dto;

import org.springframework.web.multipart.MultipartFile;

public class BlacklistRequest {

        private MultipartFile file;
        private String clientId;

        public MultipartFile getFile() {
            return file;
        }

        public void setFile(MultipartFile file) {
            this.file = file;
        }

        public String getClientId() {
            return clientId;
        }

        public void setClientId(String clientId) {
            this.clientId = clientId;
        }


}

