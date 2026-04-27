package com.org.dsmms.busi.homepage.po;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author 不知名小卒
 * @create 2024-01-08 17:03
 * @Describe 获取模拟入组部分的PO
 */
@Data
public class SimulatedPo {
    //主键
    private Long medicalHomePageId;
    //清单流水号
    private String admissionNo;
    //科室编码
    private String deptCode;
    //科室名称
    private String deptName;
    //医生编码
    private String doctorCode;
    //医生名称
    private String doctorName;
    //类型
    private String diagTypeDIP;
    //类型名称
    private String diagTypeNameDIP;
    //类型
    private String diagTypeDRG;
    //类型名称
    private String diagTypeNameDRG;
    //入组结果
    private String dipDiseCode;
    //入组名称
    private String dipDiseName;
    //入组结果
    private String drgDiseCode;
    //入组名称
    private String drgDiseName;

}
