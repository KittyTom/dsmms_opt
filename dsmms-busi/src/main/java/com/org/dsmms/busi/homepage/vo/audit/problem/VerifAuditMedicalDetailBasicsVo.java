package com.org.dsmms.busi.homepage.vo.audit.problem;

import com.org.dsmms.busi.common.domain.SettleDict;
import com.org.dsmms.busi.dip.domain.HomePageDipLotInfo;
import com.org.dsmms.busi.drg.domain.HomePageDrgLotInfo;
import com.org.dsmms.busi.homepage.domain.*;
import com.org.dsmms.busi.model.homepage.vo.HomePageDiagExtdVo;
import com.org.dsmms.busi.model.homepage.vo.ListFeeVo;
import com.org.dsmms.busi.settl.domain.MedicalFeedback;
import com.org.dsmms.busi.settl.domain.PatientInfo;
import com.org.dsmms.busi.settl.domain.VisitInfo;
import com.org.dsmms.busi.settl.vo.PayByFoundVo;
import com.org.dsmms.busi.settl.vo.exc.ListOperationVoExc1;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author 不知名小卒
 * @create 2023-06-19 13:45
 * @Describe 审核用结算清单基础
 */
@Data
@ApiModel("审核用结算清单基础")
public class VerifAuditMedicalDetailBasicsVo extends MedicalHomePage {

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
    private List<ListFeeVo> listFees;
    //基金明细
    private List<PayByFoundVo> payByFoundVos;
    // 手术列表
    private List<ListOperationVoExc1> listOperations;
    // 病案首页诊断扩展信息
    private List<HomePageDiagExtdVo> homePageDiagExtdVos;
    //记录患者基本信息
    private PatientInfo patientInfo;
    //记录标准rw和结算rw
    private SettleDict settleDict;
    //记录就诊信息
    private VisitInfo visitInfo;
    //iCU对象
    private List<MdedrecordsIcu> mdedrecordsIcus;
    //病案首页新生儿信息
    private MdedrecordsBabyInfo mdedrecordsBabyInfo;
    //病案首页颅脑昏迷时间表
    private MdedrecordsBrainInjury mdedrecordsBrainInjury;
    //护理天数
    private MdedrecordsNursingDay mdedrecordsNursingDay;
    //离院信息
    private MdedrecordsDischarge mdedrecordsDischarge;
    //呼吸机使用
    private MdedrecordsVent mdedrecordsVent;
    //医保反馈数据
    private MedicalFeedback medicalFeedback;
    //血液对象
    private MdedrecordsBoold mdedrecordsBoold;
    @ApiModelProperty("门（急）诊诊断（西医诊断）")
    private String diagnosisNameXY;
    @ApiModelProperty("疾病代码")
    private String diagnosisCodeXY;
    @ApiModelProperty("门（急）诊诊断（中医诊断）")
    private String diagnosisNameZY;
    @ApiModelProperty("疾病代码")
    private String diagnosisCodeZY;
}
