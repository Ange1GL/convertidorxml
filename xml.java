public static ResponseCreditPmtAmtPost build() {
        return ResponseCreditPmtAmtPost.builder()
            .responseMessageId(22)
            .responseVersionNumber(15)
            .responseTerminalId("MX")
            .responseUserId("92020968")
            .responseDateTime(10092026120908L)
            .responseCode(0)
            .responseMoreInd("N")
            // responseFiller1 -> no viene en el XML, queda null
            .responseReturnCode("0")
            .responseConfNbr("YYYYYY")
            .responseAuthCode("291651")
            .responseReferenceNo(2628294337008705L)
            .responseBypassDpdChk("Y")
            .responseExitResponseCode(0)
            .responseOaoc24ResponseCode(0)
            .responseOaoc24ReasonCode(0)
            // responseOaoc24ReturnMsg -> <.../> = null
            .responseCurrBalAppp(0.0)
            // responseCurrBalApppSign -> <.../> = null
            .responseTotalAmtDueAppp(0.0)
            // responseTotalAmtDueApppSign -> <.../> = null
            .responseOtb(0.0)
            // responseOtbSign -> <.../> = null
            .responsePymtCrdtFlag("C")
            .responsePrimCard("0005499490549542496")
            .resResultDesc("17D65A209863E8CE")
            .resCodeValidation("0010")
            .build();
    }
