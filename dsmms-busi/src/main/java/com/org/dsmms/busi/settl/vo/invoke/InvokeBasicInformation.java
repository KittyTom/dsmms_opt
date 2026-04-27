package com.org.dsmms.busi.settl.vo.invoke;

import com.org.dsmms.busi.homepage.domain.MedicalHomePage;
import com.org.dsmms.busi.model.homepage.vo.MedicalHomePageVo;
import com.org.dsmms.busi.settl.domain.MdedrecordsInfo;
import com.org.dsmms.busi.settl.domain.PatientInfo;
import lombok.Data;

/**
 * @author 不知名小卒
 * @create 2023-09-22 16:42
 * @Describe
 */
@Data
public class InvokeBasicInformation {
    //病例主单
    private MedicalHomePage medicalHomePage;
    //病例基础信息
    private PatientInfo patientInfo;
    // 病案信息
    private MdedrecordsInfo mdedrecordsInfo;
    // 历史数据处理标志 1000 直接删除； 2000 保存历史表
    private String hisFlag;
}
