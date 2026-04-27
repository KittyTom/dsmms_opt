package com.org.dsmms.busi.homepage.vo.exc;

import com.org.dsmms.busi.common.vo.exc.SettleDictExc;
import com.org.dsmms.busi.dip.domain.HomePageDipLotInfo;
import com.org.dsmms.busi.dip.vo.HomePageDipLotInfoExc;
import com.org.dsmms.busi.drg.domain.HomePageDrgLotInfo;
import com.org.dsmms.busi.drg.vo.HomePageDrgLotInfoExc;
import com.org.dsmms.busi.homepage.domain.*;
import com.org.dsmms.busi.model.homepage.vo.HomePageDiagExtdVo;
import com.org.dsmms.busi.model.homepage.vo.ListFeeVo;
import com.org.dsmms.busi.model.homepage.vo.ListOperationVo;
import com.org.dsmms.busi.settl.domain.MedicalFeedback;
import com.org.dsmms.busi.settl.domain.PatientInfo;
import com.org.dsmms.busi.settl.domain.VisitInfo;
import com.org.dsmms.busi.settl.vo.PayByFoundVo;
import com.org.dsmms.busi.settl.vo.exc.ListOperationVoExc1;
import com.org.dsmms.busi.settl.vo.exc.MedicalFeedbackExc;
import com.org.dsmms.busi.settl.vo.exc.PatientInfoExc;
import com.org.dsmms.busi.settl.vo.exc.VisitInfoExc;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author 不知名小卒
 * @create 2022-12-21 14:47
 * @Describe
 */
@Data
@ApiModel("结算清单详情对象")
public class SettlementListDetailVoExc extends MedicalHomePage {
    /**
     * 数据状态名称
     */
    private String statusCdName;

    /**
     * 创建的工号/医生名称
     */
    private String createStaffName;
    /**
     * 修改的工号/医生名称
     */
    private String updateStaffName;


    // 收费明细
    private List<ListFeeVoExc> listFees;
    //基金明细
    private List<PayByFoundVo> payByFoundVos;

    private List<ListOperationVoExc1> listOperations;
    //dip结果
    private HomePageDipLotInfo homePageDipLotInfo;

    private HomePageDrgLotInfoExc homePageDrgLotInfo;
    //质控结果
    private VerifBatchExc verifBatch;
    //质控详细结果
    private List<VerifBatchDetailExc> verifBatchDetails;

    // 病案首页诊断扩展信息
    private List<HomePageDiagExtdVoExc> homePageDiagExtdVos;
    //记录患者基本信息
    private PatientInfoExc patientInfo;
    //记录就诊信息
    private VisitInfoExc visitInfo;
    //结算方式对象
    private SettleDictExc settleDict;
    //iCU对象
    private List<MdedrecordsIcuExc> mdedrecordsIcus;
    //病案首页新生儿信息
    private MdedrecordsBabyInfoExc mdedrecordsBabyInfo;
    //病案首页颅脑昏迷时间表
    private MdedrecordsBrainInjuryExc mdedrecordsBrainInjury;
    //护理天数
    private MdedrecordsNursingDayExc mdedrecordsNursingDay;
    //离院信息
    private MdedrecordsDischargeExc mdedrecordsDischarge;
    //呼吸机使用
    private MdedrecordsVentExc mdedrecordsVent;
    //医保反馈数据
    private MedicalFeedbackExc medicalFeedback;
    //血液对象
    private MdedrecordsBooldExc mdedrecordsBoold;
    //审核信息
    private VerifAuditBatch verifAuditBatch;
    //审核详情信息
    private List<VerifAuditBatchDetail> verifAuditBatchDetails;
    //费用比
    @ApiModelProperty(name = "费用比")
    private double feeRatio;
    //实际住院日
    @ApiModelProperty(name = "实际住院日")
    private Integer actualDay;

    @ApiModelProperty("DIP统筹基金收入")
    private BigDecimal dipPoolOfIncome;

    @ApiModelProperty("DIP统筹基金收入变化")
    private BigDecimal poolOfIncomeChange;

    @ApiModelProperty("原统筹支付费用")
    private BigDecimal oldPoolOfIncome;
    @ApiModelProperty("门（急）诊诊断（西医诊断）")
    private String diagnosisNameXY;
    @ApiModelProperty("疾病代码")
    private String diagnosisCodeXY;
    @ApiModelProperty("门（急）诊诊断（中医诊断）")
    private String diagnosisNameZY;
    @ApiModelProperty("疾病代码")
    private String diagnosisCodeZY;

}
