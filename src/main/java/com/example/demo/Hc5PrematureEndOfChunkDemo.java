package com.example.demo;

import org.apache.hc.client5.http.auth.AuthScope;
import org.apache.hc.client5.http.auth.UsernamePasswordCredentials;
import org.apache.hc.client5.http.classic.HttpClient;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.config.ConnectionConfig;
import org.apache.hc.client5.http.impl.auth.BasicCredentialsProvider;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClientBuilder;
import org.apache.hc.client5.http.impl.io.PoolingHttpClientConnectionManager;
import org.apache.hc.client5.http.impl.io.PoolingHttpClientConnectionManagerBuilder;
import org.apache.hc.client5.http.routing.RoutingSupport;
import org.apache.hc.core5.http.ClassicHttpResponse;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.concurrent.TimeUnit;

/**
 * Demo application to reproduce:
 *
 * Caused by: org.apache.hc.core5.http.ConnectionClosedException: Premature end of chunk coded message body: closing chunk expected
 *
 */
@SpringBootApplication
public class Hc5PrematureEndOfChunkDemo implements CommandLineRunner {

    Logger l = LoggerFactory.getLogger(Hc5PrematureEndOfChunkDemo.class);

	public static void main(String[] args) {
		SpringApplication.run(Hc5PrematureEndOfChunkDemo.class, args);
	}

    @Value("${url}")
    private String url;

    @Value("${username:#{null}}")
    private String username;

    @Value("${password:#{null}}")
    private char[] password;

    @Override
    public void run(String... args) throws Exception {
        l.info("Hello World from Hc5DemoApplication");
        getNyugtaRossz(); // ConnectionClosedException: Premature end of chunk coded message body: closing chunk expected
        //getNyugtaJo();
    }

    private void getNyugtaRossz() throws Exception {
        try (ClassicHttpResponse r = doHttpCallRossz()) {
            l.info("response: >>" + EntityUtils.toString(r.getEntity()) + "<<");
        }
    }

    private ClassicHttpResponse doHttpCallRossz() throws Exception {
        try (CloseableHttpClient httpClient = createHttpClientWithBasicAuthAndTimeout(username, password, 5000, 5000)) {
            HttpGet request = new HttpGet(url);
            return httpClient.executeOpen(RoutingSupport.determineHost(request), request, null);
        }
    }

    private void getNyugtaJo() throws Exception {
        try (
                CloseableHttpClient httpClient = createHttpClientWithBasicAuthAndTimeout(username, password, 5000, 5000);
                ClassicHttpResponse r = doHttpCallJo(httpClient);
        ) {
            l.info("response: >>" + EntityUtils.toString(r.getEntity()) + "<<");
        }
    }

    private ClassicHttpResponse doHttpCallJo(HttpClient httpClient) throws Exception {
        HttpGet request = new HttpGet(url);
        return httpClient.executeOpen(RoutingSupport.determineHost(request), request, null);
    }




    public CloseableHttpClient createHttpClientWithBasicAuthAndTimeout(String username, char[] password, int connectTimeout, int socketTimeout) {

        ConnectionConfig.Builder connectionConfigBuilder = ConnectionConfig.custom();
        if(connectTimeout > 0) {
            connectionConfigBuilder.setConnectTimeout(connectTimeout, TimeUnit.MILLISECONDS);
        }
        if(socketTimeout > 0) {
            connectionConfigBuilder.setSocketTimeout(socketTimeout, TimeUnit.MILLISECONDS);
        }

        ConnectionConfig connectionConfig = connectionConfigBuilder
                .build();

        PoolingHttpClientConnectionManager poolingHttpClientConnectionManager = PoolingHttpClientConnectionManagerBuilder.create()
                //.setTlsSocketStrategy(ClientTlsStrategyBuilder.create().setSslContext(SSLContext.getDefault()).buildClassic())
                //.setTlsSocketStrategy(ClientTlsStrategyBuilder.create().setSslContext(mySslContext).buildClassic())
                .useSystemProperties()
                .setDefaultConnectionConfig(connectionConfig)
                .build();

        HttpClientBuilder httpClientBuilder = HttpClientBuilder.create();
        httpClientBuilder.setConnectionManager(poolingHttpClientConnectionManager);

        if(username != null && password != null) {
            BasicCredentialsProvider credentialsProvider = new BasicCredentialsProvider();
            credentialsProvider.setCredentials(
                    new AuthScope(null, -1),
                    new UsernamePasswordCredentials(username, password)
            );
            httpClientBuilder.setDefaultCredentialsProvider(credentialsProvider);
        }

        CloseableHttpClient httpClient = httpClientBuilder.build();

        return  httpClient;
    }

}

