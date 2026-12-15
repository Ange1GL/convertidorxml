package com.banamex.pymt.dispatcher.models.tarpago;
 
import java.math.BigDecimal;
 
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
 
import lombok.Data;
 
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "TAR_Disp_In")
@XmlType(propOrder = {
    "stdiSolNumProd",
    "stdiSolLngCampo",
    "stdiDispNumSuc",
    "stdiDispNumCaja",
    "stdiDispTipoCapt",
    "stdiDispIndCapac",
    "stdiCteCvePresen",
    "stdiOprnTipoAutoriza",
    "stdiOprnCveMonedaMe",
    "stdiOprnCveDormant",
    "stdiTranCvePais",
    "stdiCtoMinLngRefn",
    "stdiCtoMaxLnRefn",
    "trjiSolnumProducto",
    "stdiOpeId",
    "stdiTranNumId",
    "stdiTranFecSol",
    "crelTranNumSec",
    "tdsSolDescDato",
    "stdsDispValVerSoft",
    "stdsDispTipoMed",
    "stdsispDesc",
    "stdnTranImp",
    "stdsTranTxtEmisor",
    "stdsTranTipoMov",
    "stdsCtaNum",
    "stdsCtanumPinEnc",
    "stdsCtaCodVerVal",
    "aghsGarnumSol",
    "intsOprnNumRef",
    "intsOprnTxtConfirma",
    "intsctoTipoFirma",
    "cresTranDescTipo",
    "trjsSolTipoMensaje",
    "trjsSolDescInfCtrl",
    "trjsDispCveMedEntrega",
    "trjsDispIdTerminal",
    "trjsDispDescTerminal",
    "trjsDispCtaFecVencimiento",
    "trjsCtaCveCvv",
    "trjsTranImptransac",
    "trjsTranCodCondicPos",
    "trjsTranNumReferencia",
    "trjsTranImpAdicional",
    "trjsTranCodIndicaServ",
    "stdsTknNumSeries"
})
@Data
public class TarCashXmlIn {
 
    @XmlElement(name = "STDI_SOL_NUMPROD")
    private Integer stdiSolNumProd;
 
    @XmlElement(name = "STDI_SOL_LNGCAMPO")
    private Integer stdiSolLngCampo;
 
    @XmlElement(name = "STDI_DISP_NUMSUC")
    private Integer stdiDispNumSuc;
 
    @XmlElement(name = "STDI_DISP_NUMCAJA")
    private Integer stdiDispNumCaja;
 
    @XmlElement(name = "STDI_DISP_TIPOCAPT")
    private Integer stdiDispTipoCapt;
 
    @XmlElement(name = "STDI_DISP_INDCAPAC")
    private Integer stdiDispIndCapac;
 
    @XmlElement(name = "STDI_CTE_CVEPRESEN")
    private String stdiCteCvePresen;
 
    @XmlElement(name = "STDI_OPRN_TIPOAUTORIZ")
    private Integer stdiOprnTipoAutoriza;
 
    @XmlElement(name = "STDI_OPRN_CVEMONEDAME")
    private Integer stdiOprnCveMonedaMe;
 
    @XmlElement(name = "STDI_OPRN_CVEDORMANT")
    private Integer stdiOprnCveDormant;
 
    @XmlElement(name = "STDI_TRAN_CVEPAIS")
    private Integer stdiTranCvePais;
 
    @XmlElement(name = "STDI_CTO_MINLNGREFN")
    private Integer stdiCtoMinLngRefn;
 
    @XmlElement(name = "STDI_CTO_MAXLNGREFN")
    private Integer stdiCtoMaxLnRefn;
 
    @XmlElement(name = "TRJI_SOL_NUMPRODUCTO")
    private Integer trjiSolnumProducto;
 
    @XmlElement(name = "STDL_OPE_ID")
    private Integer stdiOpeId;
 
    @XmlElement(name = "STDL_TRAN_NUMID")
    private String stdiTranNumId;
 
    @XmlElement(name = "STDL_TRAN_FECSOL")
    private String stdiTranFecSol;
 
    @XmlElement(name = "CREL_TRAN_NUMSEC")
    private Long crelTranNumSec;
 
    @XmlElement(name = "STDS_SOL_DESCDATO")
    private String tdsSolDescDato;
 
    @XmlElement(name = "STDS_DISP_VALVERSOFT")
    private String stdsDispValVerSoft;
 
    @XmlElement(name = "STDS_DISP_TIPOMED")
    private String stdsDispTipoMed;
 
    @XmlElement(name = "STDS_DISP_DESC")
    private String stdsispDesc;
 
    @XmlElement(name = "STDN_TRAN_IMP")
    private BigDecimal stdnTranImp;
 
    @XmlElement(name = "STDS_TRAN_TXTEMISOR")
    private String stdsTranTxtEmisor;
 
    @XmlElement(name = "STDS_TRAN_TIPOMOV")
    private String stdsTranTipoMov;
 
    @XmlElement(name = "STDN_CTA_NUM")
    private String stdsCtaNum;
 
    @XmlElement(name = "STDS_CTA_NUMPINENC")
    private String stdsCtanumPinEnc;
 
    @XmlElement(name = "STDS_CTA_CODVERVAL")
    private String stdsCtaCodVerVal;
 
    @XmlElement(name = "AGHS_GAR_NUMSOL")
    private String aghsGarnumSol;
 
    @XmlElement(name = "INTS_OPRN_NUMREF")
    private String intsOprnNumRef;
 
    @XmlElement(name = "INTS_OPRN_TXTCONFIRMA")
    private String intsOprnTxtConfirma;
 
    @XmlElement(name = "INTS_CTO_TIPOFIRMA")
    private String intsctoTipoFirma;
 
    @XmlElement(name = "CRES_TRAN_DESCTIPO")
    private String cresTranDescTipo;
 
    @XmlElement(name = "TRJS_SOL_TIPOMENSAJE")
    private String trjsSolTipoMensaje;
 
    @XmlElement(name = "TRJS_SOL_DESCINFCTRL")
    private String trjsSolDescInfCtrl;
 
    @XmlElement(name = "TRJS_DISP_CVEMEDENTREGA")
    private String trjsDispCveMedEntrega;
 
    @XmlElement(name = "TRJS_DISP_IDTERMINAL")
    private String trjsDispIdTerminal;
 
    @XmlElement(name = "TRJS_DISP_DESCTERMINAL")
    private String trjsDispDescTerminal;
 
    @XmlElement(name = "TRJS_CTA_FECVENCIMIENTO")
    private String trjsDispCtaFecVencimiento;
 
    @XmlElement(name = "TRJS_CTA_CVECVV")
    private String trjsCtaCveCvv;
 
    @XmlElement(name = "TRJS_TRAN_IMPTRANSAC")
    private String trjsTranImptransac;
 
    @XmlElement(name = "TRJS_TRAN_CODCONDICPOS")
    private String trjsTranCodCondicPos;
 
    @XmlElement(name = "TRJS_TRAN_NUMREFERENCIA")
    private String trjsTranNumReferencia;
 
    @XmlElement(name = "TRJS_TRAN_IMPADICIONAL")
    private String trjsTranImpAdicional;
 
    @XmlElement(name = "TRJS_TRAN_CODINDICASERV")
    private String trjsTranCodIndicaServ;
 
    @XmlElement(name = "STDS_TKN_NUMSERIE")
    private String stdsTknNumSeries;
}
 
