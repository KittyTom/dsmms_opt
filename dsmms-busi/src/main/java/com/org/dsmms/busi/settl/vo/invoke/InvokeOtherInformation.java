package com.org.dsmms.busi.settl.vo.invoke;

import com.org.dsmms.busi.homepage.domain.*;
import lombok.Data;

import java.util.List;

/**
 * @author 不知名小卒
 * @create 2023-09-22 16:43
 * @Describe
 */
@Data
public class InvokeOtherInformation {
    //病例主单id
    private Long medicalHomepageId;
    //清单流水号
    private String admissionNo;
    //病例Id
    private Long patientInfoId;
    //病案号
    private String medicalRecordId;
    //新生儿信息
    private MdedrecordsBabyInfo mdedrecordsBabyInfo;
    //ICU重症信息
    private List<MdedrecordsIcu> mdedrecordsIcu;
    //血液信息
    private MdedrecordsBoold mdedrecordsBoold;
    //病案首页颅脑损伤患者昏迷时间对象
    private MdedrecordsBrainInjury mdedrecordsBrainInjury;
    //离院信息
    private MdedrecordsDischarge mdedrecordsDischarge;
    //病案首页护理天数信息对象
    private MdedrecordsNursingDay mdedrecordsNursingDay;
    //病案首页呼吸机使用时间对象
    private MdedrecordsVent mdedrecordsVent;
    //病案首页住院相关信息对象
    private MedrecordInhospInfo medrecordInhospInfo;
    //病案首页医生信息对象
    private List<MedrecordDoctorInfo> medrecordDoctorInfo;
    //病案首页质控信息对象
    private MedrecordQuality medrecordQuality;
    // 历史数据处理标志 1000 直接删除； 2000 保存历史表
    private String hisFlag;
}
