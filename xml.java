@Component
public class CreditPmtRoutes extends RouteBuilder {
    @Override
    public void configure() {
        from("direct:creditPmtAmtPost")
            .removeHeaders("CamelHttp*")
            .setHeader(Exchange.HTTP_METHOD, constant("POST"))
            .setHeader(Exchange.CONTENT_TYPE, constant("application/json"))
            .marshal().json(JsonLibrary.Jackson)
            .to("http://{{app.clients.service-card-info-cre.host}}"
                + "{{app.clients.service-card-info-cre.resource.creditPmtAmtPost}}?bridgeEndpoint=true")
            .unmarshal().json(JsonLibrary.Jackson, ResponseCredi­tEcs.class);
    }
}


@Service
public class CashWithdrawalService {

    private final ProducerTemplate producerTemplate;
    private final CashwithdrawalMapper cashwithdrawalMapper;

    // ...constructor...

    public CashWithdrawalResponse process(RequestCreditPmtAmtPost req) {

        // 1) Llamada REST: esto ejecuta la ruta de arriba
        ResponseCreditEcs response = producerTemplate.requestBody(
                "direct:creditPmtAmtPost",
                new RequestCreditEcs(new CreditOperationReq(req)),   // tu envoltura de siempre
                ResponseCreditEcs.class);

        // 2) Tu lógica de negocio, igual que la tienes hoy
        ResponseCreditPmtAmtPost result = response.operationResponse().responsecreditPmtAmtPost();

        if (ConstantNumbers.INTEGER_ZERO.equals(result.responseCode())) {
            return cashwithdrawalMapper.mapSuccessResponse(result);
        }
        return cashwithdrawalMapper.mapBadResponse(Constants.CODE_22, result);
    }
}
