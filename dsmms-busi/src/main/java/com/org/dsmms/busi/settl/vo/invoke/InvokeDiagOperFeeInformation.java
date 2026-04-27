package com.org.dsmms.busi.settl.vo.invoke;

import com.org.dsmms.busi.homepage.domain.HomepageDiagnosisExtend;
import com.org.dsmms.busi.homepage.domain.ListFee;
import com.org.dsmms.busi.homepage.domain.ListOperation;
import lombok.Data;

import java.util.List;

/**
 * @author 不知名小卒
 * @create 2023-09-22 16:49
 * @Describe
 */
@Data
public class InvokeDiagOperFeeInformation {
    //病例主单id
    private Long medicalHomepageId;
    //清单流水号
    private String admissionNo;
    //病例Id
    private Long patientInfoId;
    //病案号
    private String medicalRecordId;
    //诊断信息
    private List<HomepageDiagnosisExtend> homepageDiagnosis;
    //手术信息
    private List<ListOperation> listOperation;
    //费用信息
    private List<ListFeeVo> listFee;
    // 历史数据处理标志 1000 直接删除； 2000 保存历史表
    private String hisFlag;
}
