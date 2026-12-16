Long cardNumber = tarCashIn.stdsCtaNum() != null
        ? Long.valueOf(StringUtils.leftPad(
                tarCashIn.stdsCtaNum(), 16, '0'))
        : null;
 
BigDecimal amount = tarCashIn.stdnTranImp() != null
        ? tarCashIn.stdnTranImp()
                .setScale(2, RoundingMode.HALF_EVEN)
                .movePointRight(2)
        : null;
 
Integer capacityPercentage = tarCashIn.stdiDispIndCapac();
 
String posEntryMode = null;
 
Integer productIdentifier = tarCashIn.stdiSolNumProd();
 
String signatureValue = StringUtils.leftPad(
        tarCashIn.intsOprnTxtConfirma(), 2, ' ');
 
String accessMediumIdentifier = StringUtils.leftPad(
        tarCashIn.trjsDispCveMedEntrega(), 10, ' ');
 
String itemDescription = StringUtils.leftPad(
        tarCashIn.tdsSolDescDato(), 16, ' ');
 
BigDecimal currentBalanceAmount =
        tarCashIn.trjsTranImptransac() != null
        ? new BigDecimal(StringUtils.leftPad(
                tarCashIn.trjsTranImptransac(), 12, '0'))
        : null;
 
BigDecimal additionalCardAmount =
        tarCashIn.trjsTranImpAdicional() != null
        ? new BigDecimal(StringUtils.leftPad(
                tarCashIn.trjsTranImpAdicional(), 12, '0'))
        : null;
 
String accessConsentType = StringUtils.leftPad(
        tarCashIn.stdsDispTipoMed(), 4, ' ');
 
String requestNumber = StringUtils.leftPad(
        tarCashIn.aghsGarnumSol(), 4, ' ');
 
Integer countryCode = tarCashIn.stdiTranCvePais();
 
Integer currencyCode = tarCashIn.stdiOprnCveMonedaMe();
 
Long requestDate = tarCashIn.stdiTranFecSol() != null
        ? Long.valueOf(tarCashIn.stdiTranFecSol())
        : null;
 
Integer authorizationType = tarCashIn.stdiOprnTipoAutoriza();
 
String referenceNumber = StringUtils.leftPad(
        tarCashIn.intsOprnNumRef(), 8, ' ');
 
Integer tagFieldLength = tarCashIn.stdiSolLngCampo();
 
String partnerSender = StringUtils.leftPad(
        tarCashIn.stdsTranTxtEmisor(), 64, ' ');
 
String referenceId = StringUtils.leftPad(
        tarCashIn.stdsTknNumSeries(), 8, ' ');
 
String dispositionIdentifier = StringUtils.leftPad(
        tarCashIn.stdsispDesc(), 6, ' ');
 
Integer inputType = tarCashIn.stdiDispTipoCapt();
 
String softFlag = StringUtils.leftPad(
        tarCashIn.stdsDispValVerSoft(), 4, ' ');
 
String version = StringUtils.leftPad(
        tarCashIn.stdsCtaCodVerVal(), 6, ' ');
 
Integer formFieldMinLength = tarCashIn.stdiCtoMinLngRefn();
 
String signatureDetail = StringUtils.leftPad(
        tarCashIn.intsctoTipoFirma(), 32, ' ');
 
String paymentDescription = StringUtils.leftPad(
        tarCashIn.cresTranDescTipo(), 1, ' ');
 
Integer formFieldLength = tarCashIn.stdiCtoMaxLnRefn();
 
Long sequenceNumber = tarCashIn.crelTranNumSec();
 
String agentIdentifier = StringUtils.leftPad(
        tarCashIn.stdiCteCvePresen(), 1, '0');
PayCashLoadReq payload = new PayCashLoadReq(
        cardNumber,
        amount,
        capacityPercentage,
        posEntryMode,
        productIdentifier,
        signatureValue,
        accessMediumIdentifier,
        itemDescription,
        currentBalanceAmount,
        additionalCardAmount,
        accessConsentType,
        requestNumber,
        countryCode,
        currencyCode,
        requestDate,
        authorizationType,
        referenceNumber,
        tagFieldLength,
        partnerSender,
        referenceId,
        dispositionIdentifier,
        inputType,
        softFlag,
        version,
        formFieldMinLength,
        signatureDetail,
        paymentDescription,
        formFieldLength,
        sequenceNumber,
        agentIdentifier);
 
