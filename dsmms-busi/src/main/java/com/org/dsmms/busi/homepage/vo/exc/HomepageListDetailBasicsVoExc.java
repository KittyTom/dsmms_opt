package com.org.dsmms.busi.homepage.vo.exc;

import com.org.dsmms.busi.common.domain.SettleDict;
import com.org.dsmms.busi.common.vo.exc.SettleDictExc;
import com.org.dsmms.busi.dip.domain.HomePageDipLotHis;
import com.org.dsmms.busi.dip.domain.HomePageDipLotInfo;
import com.org.dsmms.busi.dip.vo.HomePageDipLotHisExc;
import com.org.dsmms.busi.dip.vo.HomePageDipLotInfoExc;
import com.org.dsmms.busi.drg.domain.HomePageDrgLotInfo;
import com.org.dsmms.busi.drg.vo.HomePageDrgLotInfoExc;
import com.org.dsmms.busi.homepage.domain.*;
import com.org.dsmms.busi.model.homepage.vo.HomePageDiagExtdVo;
import com.org.dsmms.busi.model.homepage.vo.ListFeeVo;
import com.org.dsmms.busi.settl.domain.MdedrecordsPatient;
import com.org.dsmms.busi.settl.domain.MedicalFeedback;
import com.org.dsmms.busi.settl.domain.PatientInfo;
import com.org.dsmms.busi.settl.domain.VisitInfo;
import com.org.dsmms.busi.settl.vo.PayByFoundVo;
import com.org.dsmms.busi.settl.vo.exc.ListOperationVoExc1;
import com.org.dsmms.busi.settl.vo.exc.MedicalFeedbackExc;
import com.org.dsmms.busi.settl.vo.exc.PatientInfoExc;
import com.org.dsmms.busi.settl.vo.exc.VisitInfoExc;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author 不知名小卒
 * @create 2023-03-17 15:55
 * @Describe
 */
@Data
public class HomepageListDetailBasicsVoExc extends MedicalHomePage {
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

    //门急诊诊断名称
    private String diagnosisName;
    //门急诊诊断代码
    private String diagnosisCode;
    // 收费明细
    private List<ListFeeVoExc> listFees;
    //基金明细
    private List<PayByFoundVo> payByFoundVos;

    private List<ListOperationVoExc1> listOperations;
    // 病案首页诊断扩展信息
    private List<HomePageDiagExtdVoExc> homePageDiagExtdVos;
    //入院诊断说明部分
    private HomepageDiagnosisExc homepageDiagnosis;
    //记录患者基本信息
    private PatientInfoExc patientInfo;
    //记录就诊信息
    private VisitInfoExc visitInfo;
    //医生信息部分
    private List<MedrecordDoctorInfoExc> medrecordDoctorInfo;
    //质控信息部分
    private MedrecordQualityExc medrecordQuality;
    //住院信息
    private MedrecordInhospInfoExc medrecordInhospInfo;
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
    //病案首页病人对象
    private MdedrecordsPatient mdedrecordsPatient;
}
