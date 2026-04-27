package com.org.dsmms.busi.homepage.vo.req;

import lombok.Data;

import java.util.Date;

/**
 * @author 不知名小卒
 * @create 2022-12-18 10:31
 * @Describe
 */
@Data
public class SettlementListCompre {
    //清单号
    private String admissionNo;
    //病案号
    private String medicalRecordId;
    //重点追踪
    private String focusOnTrack;
    //出院科室
    private String deptId;
    //主诊医师
    private String doctorName;
    //主诊医师编码
    private String doctorCode;
    //编码员编号
    private String staffCode;
    //编码员
    private String createStaff;
    //结算时间
    private String billDate;
    //dip入组编码
    private String dipCode;
    private String yyId;

    private PageInfo pageInfo;

}
