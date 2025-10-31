package com.tangazoletu.spotcashPortalEngine.config;

import org.apache.http.client.config.RequestConfig;
import org.apache.http.conn.ssl.NoopHostnameVerifier;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.conn.ssl.TrustSelfSignedStrategy;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.ssl.TrustStrategy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;
import javax.net.ssl.SSLContext;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;

@Configuration
public class RestTemplateConfiguration {

    private static final Logger LOG = LoggerFactory.getLogger(RestTemplateConfiguration.class);

    @Autowired
    private Environment environment;

    @Value("${http.connection.timeout:1}")
    private int httpConnectionTimeout;

    @Value("${http.request.timeout:1}")
    private int httpRequestTimeout;

    @Value("${http.socket.timeout:1}")
    private int httpSocketTimeout;

    @Value("${http.connection.request.timeout:1}")
    private int httpConnectionRequestTimeout;


    @Bean
    public RestTemplate restTemplate() throws NoSuchAlgorithmException,  KeyStoreException, KeyManagementException {
        try {
            TrustStrategy acceptingTrustStrategy = new TrustSelfSignedStrategy();
            SSLContext sslContext = org.apache.http.ssl.SSLContexts.custom().loadTrustMaterial(null, acceptingTrustStrategy).build();
            SSLConnectionSocketFactory csf = new SSLConnectionSocketFactory(sslContext, NoopHostnameVerifier.INSTANCE);

            RequestConfig requestConfig = RequestConfig
                    .custom()
                    .setConnectionRequestTimeout(httpConnectionTimeout)
                    .setSocketTimeout(httpSocketTimeout)
                    .setConnectTimeout(httpConnectionTimeout)
                    .build();
            CloseableHttpClient httpClient = HttpClientBuilder.create()
                    .setDefaultRequestConfig(requestConfig)
                    .setSSLSocketFactory(csf)
                    .build();

            ClientHttpRequestFactory requestFactory = new HttpComponentsClientHttpRequestFactory(httpClient);
            return new RestTemplateBuilder()
                    .requestFactory(() -> requestFactory)
                    .build();
        } catch (Exception e) {
            LOG.error("Failed to successfully configure Connection. {}", e.getMessage(), e);
            throw e;
        }
    }
}
