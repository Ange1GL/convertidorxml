@Configuration
public class CamelCardInfoSslConfig {

    @Bean(name = "cardInfoSslParams")
    public SSLContextParameters cardInfoSslParams(
            @Value("${app.clients.service-card-info-cre.ssl.key-store}") String keyStorePath,
            @Value("${app.clients.service-card-info-cre.ssl.key-store-password}") String password) {

        // Certificado de cliente .pfx
        KeyStoreParameters ks = new KeyStoreParameters();
        ks.setResource(keyStorePath);
        ks.setPassword(password);
        ks.setType("PKCS12");

        KeyManagersParameters km = new KeyManagersParameters();
        km.setKeyStore(ks);
        km.setKeyPassword(password);

        // Igual que tu Feign: confía en cualquier servidor (inseguro)
        TrustManagersParameters tm = new TrustManagersParameters();
        tm.setTrustManager(new X509TrustManager() {
            public void checkClientTrusted(X509Certificate[] chain, String authType) { }
            public void checkServerTrusted(X509Certificate[] chain, String authType) { }
            public X509Certificate[] getAcceptedIssuers() { return new X509Certificate[0]; }
        });

        SSLContextParameters params = new SSLContextParameters();
        params.setKeyManagers(km);
        params.setTrustManagers(tm);
        return params;
    }

    // Igual que tu Feign: no valida el hostname
    @Bean(name = "noopHostnameVerifier")
    public HostnameVerifier noopHostnameVerifier() {
        return (hostname, session) -> true;
    }
}



@Component
public class CardInfoCreRoutes extends RouteBuilder {

    @Override
    public void configure() {

        from("direct:creditPmtAmtPost")
            .routeId("creditPmtAmtPost")
            .log("Request -> ${body}")
            .removeHeaders("CamelHttp*")
            .setHeader(Exchange.HTTP_METHOD, constant("POST"))
            .setHeader(Exchange.CONTENT_TYPE, constant("application/json"))
            .marshal().json(JsonLibrary.Jackson)                       // objeto -> JSON
            .to("{{app.clients.service-card-info-cre.url}}"
                + "{{app.clients.service-card-info-cre.resource.creditPmtAmtPost}}"
                + "?bridgeEndpoint=true"
                + "&sslContextParameters=#cardInfoSslParams"
                + "&x509HostnameVerifier=#noopHostnameVerifier")
            .unmarshal().json(JsonLibrary.Jackson, ResponseCreditEcs.class)  // JSON -> objeto
            .log("Response <- ${body}");
    }
}
