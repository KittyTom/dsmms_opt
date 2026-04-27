package com.org.dsmms.busi.dip.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * DIP分组案例数据对象 dip_source_data
 *
 * @author Captain
 * @date 2022-11-11
 */
public class DipSourceData extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long dipSourceDataId;

    /**
     * 序号
     */
    @Excel(name = "setl_list_sn")
    private String serialNo;

    /**
     * 姓名
     */
    @Excel(name = "姓名")
    private String patientName;

    /**
     * 性别
     */
    @Excel(name = "性别")
    private String patientGender;

    /**
     * 年龄
     */
    @Excel(name = "年龄")
    private Long patientAge;

    /**
     * 不足一周岁年龄
     */
    @Excel(name = "不足一周岁年龄")
    private String newbornAge;

    /**
     * 新生儿当前体重（G）
     */
    @Excel(name = "新生儿出生体重")
    private String newbornCurrentWeight;

    /**
     * 主要诊断编码
     */
    @Excel(name = "主要诊断编码")
    private String mainDiagCode;

    /**
     * 主要诊断名称
     */
    @Excel(name = "主要诊断名称")
    private String mainDiagName;

    /**
     * 其他诊断编码1
     */
    @Excel(name = "其他诊断编码1")
    private String diagCode1;

    /**
     * 诊断名称1
     */
    @Excel(name = "诊断名称1")
    private String diagName1;

    /**
     * 其他诊断编码2
     */
    @Excel(name = "其他诊断编码2")
    private String diagCode2;

    /**
     * 诊断名称2
     */
    @Excel(name = "诊断名称2")
    private String diagName2;

    /**
     * 其他诊断编码3
     */
    @Excel(name = "其他诊断编码3")
    private String diagCode3;

    /**
     * 诊断名称3
     */
    @Excel(name = "诊断名称3")
    private String diagName3;

    /**
     * 其他诊断编码4
     */
    @Excel(name = "其他诊断编码4")
    private String diagCode4;

    /**
     * 诊断名称4
     */
    @Excel(name = "诊断名称4")
    private String diagName4;

    /**
     * 其他诊断编码5
     */
    @Excel(name = "其他诊断编码5")
    private String diagCode5;

    /**
     * 诊断名称5
     */
    @Excel(name = "诊断名称5")
    private String diagName5;

    /**
     * 其他诊断编码6
     */
    @Excel(name = "其他诊断编码6")
    private String diagCode6;

    /**
     * 诊断名称6
     */
    @Excel(name = "诊断名称6")
    private String diagName6;

    /**
     * 其他诊断编码7
     */
    @Excel(name = "其他诊断编码7")
    private String diagCode7;

    /**
     * 诊断名称7
     */
    @Excel(name = "诊断名称7")
    private String diagName7;

    /**
     * 其他诊断编码8
     */
    @Excel(name = "其他诊断编码8")
    private String diagCode8;

    /**
     * 诊断名称8
     */
    @Excel(name = "诊断名称8")
    private String diagName8;

    /**
     * 其他诊断编码9
     */
    @Excel(name = "其他诊断编码9")
    private String diagCode9;

    /**
     * 诊断名称9
     */
    @Excel(name = "诊断名称9")
    private String diagName9;

    /**
     * 其他诊断编码10
     */
    @Excel(name = "其他诊断编码10")
    private String diagCode10;

    /**
     * 诊断名称10
     */
    @Excel(name = "诊断名称10")
    private String diagName10;

    /**
     * 其他诊断编码11
     */
    @Excel(name = "其他诊断编码11")
    private String diagCode11;

    /**
     * 诊断名称11
     */
    @Excel(name = "诊断名称11")
    private String diagName11;

    /**
     * 其他诊断编码12
     */
    @Excel(name = "其他诊断编码12")
    private String diagCode12;

    /**
     * 诊断名称12
     */
    @Excel(name = "诊断名称12")
    private String diagName12;

    /**
     * 其他诊断编码13
     */
    @Excel(name = "其他诊断编码13")
    private String diagCode13;

    /**
     * 诊断名称13
     */
    @Excel(name = "诊断名称13")
    private String diagName13;

    /**
     * 其他诊断编码14
     */
    @Excel(name = "其他诊断编码14")
    private String diagCode14;

    /**
     * 诊断名称14
     */
    @Excel(name = "诊断名称14")
    private String diagName14;

    /**
     * 其他诊断编码15
     */
    @Excel(name = "其他诊断编码15")
    private String diagCode15;

    /**
     * 诊断名称15
     */
    @Excel(name = "诊断名称15")
    private String diagName15;

    /**
     * 手术及操作编码1
     */
    @Excel(name = "手术及操作编码1 ")
    private String operCode1;

    /**
     * 手术及操作名称1
     */
    @Excel(name = "手术及操作名称1")
    private String operName1;

    /**
     * 手术及操作编码2
     */
    @Excel(name = "手术及操作编码2")
    private String operCode2;

    /**
     * 手术及操作名称2
     */
    @Excel(name = "手术及操作名称2")
    private String operName2;

    /**
     * 手术及操作编码3
     */
    @Excel(name = "手术及操作编码3")
    private String operCode3;

    /**
     * 手术及操作名称3
     */
    @Excel(name = "手术及操作名称3")
    private String operName3;

    /**
     * 手术及操作编码4
     */
    @Excel(name = "手术及操作编码4")
    private String operCode4;

    /**
     * 手术及操作名称4
     */
    @Excel(name = "手术及操作名称4")
    private String operName4;

    /**
     * 手术及操作编码5
     */
    @Excel(name = "手术及操作编码5")
    private String operCode5;

    /**
     * 手术及操作名称5
     */
    @Excel(name = "手术及操作名称5")
    private String operName5;

    /**
     * 手术及操作编码6
     */
    @Excel(name = "手术及操作编码6")
    private String operCode6;

    /**
     * 手术及操作名称6
     */
    @Excel(name = "手术及操作名称6")
    private String operName6;

    /**
     * 手术及操作编码7
     */
    @Excel(name = "手术及操作编码7")
    private String operCode7;

    /**
     * 手术及操作名称7
     */
    @Excel(name = "手术及操作名称7")
    private String operName7;

    /**
     * 手术及操作编码8
     */
    @Excel(name = "手术及操作编码8")
    private String operCode8;

    /**
     * 手术及操作名称8
     */
    @Excel(name = "手术及操作名称8")
    private String operName8;

    /**
     * 手术及操作编码9
     */
    @Excel(name = "手术及操作编码9")
    private String operCode9;

    /**
     * 手术及操作名称9
     */
    @Excel(name = "手术及操作名称9")
    private String operName9;

    /**
     * 手术及操作编码10
     */
    @Excel(name = "手术及操作编码10")
    private String operCode10;

    /**
     * 手术及操作名称10
     */
    @Excel(name = "手术及操作名称10")
    private String operName10;

    /**
     * 手术及操作编码11
     */
    @Excel(name = "手术及操作编码11")
    private String operCode11;

    /**
     * 手术及操作名称11
     */
    @Excel(name = "手术及操作名称11")
    private String operName11;

    /**
     * 手术及操作编码12
     */
    @Excel(name = "手术及操作编码12")
    private String operCode12;

    /**
     * 手术及操作名称12
     */
    @Excel(name = "手术及操作名称12")
    private String operName12;

    /**
     * 手术及操作编码13
     */
    @Excel(name = "手术及操作编码13")
    private String operCode13;

    /**
     * 手术及操作名称13
     */
    @Excel(name = "手术及操作名称13")
    private String operName13;

    public void setDipSourceDataId(Long dipSourceDataId) {
        this.dipSourceDataId = dipSourceDataId;
    }

    public Long getDipSourceDataId() {
        return dipSourceDataId;
    }

    public void setSerialNo(String serialNo) {
        this.serialNo = serialNo;
    }

    public String getSerialNo() {
        return serialNo;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientGender(String patientGender) {
        this.patientGender = patientGender;
    }

    public String getPatientGender() {
        return patientGender;
    }

    public void setPatientAge(Long patientAge) {
        this.patientAge = patientAge;
    }

    public Long getPatientAge() {
        return patientAge;
    }

    public void setNewbornAge(String newbornAge) {
        this.newbornAge = newbornAge;
    }

    public String getNewbornAge() {
        return newbornAge;
    }

    public void setNewbornCurrentWeight(String newbornCurrentWeight) {
        this.newbornCurrentWeight = newbornCurrentWeight;
    }

    public String getNewbornCurrentWeight() {
        return newbornCurrentWeight;
    }

    public void setMainDiagCode(String mainDiagCode) {
        this.mainDiagCode = mainDiagCode;
    }

    public String getMainDiagCode() {
        return mainDiagCode;
    }

    public void setMainDiagName(String mainDiagName) {
        this.mainDiagName = mainDiagName;
    }

    public String getMainDiagName() {
        return mainDiagName;
    }

    public void setDiagCode1(String diagCode1) {
        this.diagCode1 = diagCode1;
    }

    public String getDiagCode1() {
        return diagCode1;
    }

    public void setDiagName1(String diagName1) {
        this.diagName1 = diagName1;
    }

    public String getDiagName1() {
        return diagName1;
    }

    public void setDiagCode2(String diagCode2) {
        this.diagCode2 = diagCode2;
    }

    public String getDiagCode2() {
        return diagCode2;
    }

    public void setDiagName2(String diagName2) {
        this.diagName2 = diagName2;
    }

    public String getDiagName2() {
        return diagName2;
    }

    public void setDiagCode3(String diagCode3) {
        this.diagCode3 = diagCode3;
    }

    public String getDiagCode3() {
        return diagCode3;
    }

    public void setDiagName3(String diagName3) {
        this.diagName3 = diagName3;
    }

    public String getDiagName3() {
        return diagName3;
    }

    public void setDiagCode4(String diagCode4) {
        this.diagCode4 = diagCode4;
    }

    public String getDiagCode4() {
        return diagCode4;
    }

    public void setDiagName4(String diagName4) {
        this.diagName4 = diagName4;
    }

    public String getDiagName4() {
        return diagName4;
    }

    public void setDiagCode5(String diagCode5) {
        this.diagCode5 = diagCode5;
    }

    public String getDiagCode5() {
        return diagCode5;
    }

    public void setDiagName5(String diagName5) {
        this.diagName5 = diagName5;
    }

    public String getDiagName5() {
        return diagName5;
    }

    public void setDiagCode6(String diagCode6) {
        this.diagCode6 = diagCode6;
    }

    public String getDiagCode6() {
        return diagCode6;
    }

    public void setDiagName6(String diagName6) {
        this.diagName6 = diagName6;
    }

    public String getDiagName6() {
        return diagName6;
    }

    public void setDiagCode7(String diagCode7) {
        this.diagCode7 = diagCode7;
    }

    public String getDiagCode7() {
        return diagCode7;
    }

    public void setDiagName7(String diagName7) {
        this.diagName7 = diagName7;
    }

    public String getDiagName7() {
        return diagName7;
    }

    public void setDiagCode8(String diagCode8) {
        this.diagCode8 = diagCode8;
    }

    public String getDiagCode8() {
        return diagCode8;
    }

    public void setDiagName8(String diagName8) {
        this.diagName8 = diagName8;
    }

    public String getDiagName8() {
        return diagName8;
    }

    public void setDiagCode9(String diagCode9) {
        this.diagCode9 = diagCode9;
    }

    public String getDiagCode9() {
        return diagCode9;
    }

    public void setDiagName9(String diagName9) {
        this.diagName9 = diagName9;
    }

    public String getDiagName9() {
        return diagName9;
    }

    public void setDiagCode10(String diagCode10) {
        this.diagCode10 = diagCode10;
    }

    public String getDiagCode10() {
        return diagCode10;
    }

    public void setDiagName10(String diagName10) {
        this.diagName10 = diagName10;
    }

    public String getDiagName10() {
        return diagName10;
    }

    public void setDiagCode11(String diagCode11) {
        this.diagCode11 = diagCode11;
    }

    public String getDiagCode11() {
        return diagCode11;
    }

    public void setDiagName11(String diagName11) {
        this.diagName11 = diagName11;
    }

    public String getDiagName11() {
        return diagName11;
    }

    public void setDiagCode12(String diagCode12) {
        this.diagCode12 = diagCode12;
    }

    public String getDiagCode12() {
        return diagCode12;
    }

    public void setDiagName12(String diagName12) {
        this.diagName12 = diagName12;
    }

    public String getDiagName12() {
        return diagName12;
    }

    public void setDiagCode13(String diagCode13) {
        this.diagCode13 = diagCode13;
    }

    public String getDiagCode13() {
        return diagCode13;
    }

    public void setDiagName13(String diagName13) {
        this.diagName13 = diagName13;
    }

    public String getDiagName13() {
        return diagName13;
    }

    public void setDiagCode14(String diagCode14) {
        this.diagCode14 = diagCode14;
    }

    public String getDiagCode14() {
        return diagCode14;
    }

    public void setDiagName14(String diagName14) {
        this.diagName14 = diagName14;
    }

    public String getDiagName14() {
        return diagName14;
    }

    public void setDiagCode15(String diagCode15) {
        this.diagCode15 = diagCode15;
    }

    public String getDiagCode15() {
        return diagCode15;
    }

    public void setDiagName15(String diagName15) {
        this.diagName15 = diagName15;
    }

    public String getDiagName15() {
        return diagName15;
    }

    public void setOperCode1(String operCode1) {
        this.operCode1 = operCode1;
    }

    public String getOperCode1() {
        return operCode1;
    }

    public void setOperName1(String operName1) {
        this.operName1 = operName1;
    }

    public String getOperName1() {
        return operName1;
    }

    public void setOperCode2(String operCode2) {
        this.operCode2 = operCode2;
    }

    public String getOperCode2() {
        return operCode2;
    }

    public void setOperName2(String operName2) {
        this.operName2 = operName2;
    }

    public String getOperName2() {
        return operName2;
    }

    public void setOperCode3(String operCode3) {
        this.operCode3 = operCode3;
    }

    public String getOperCode3() {
        return operCode3;
    }

    public void setOperName3(String operName3) {
        this.operName3 = operName3;
    }

    public String getOperName3() {
        return operName3;
    }

    public void setOperCode4(String operCode4) {
        this.operCode4 = operCode4;
    }

    public String getOperCode4() {
        return operCode4;
    }

    public void setOperName4(String operName4) {
        this.operName4 = operName4;
    }

    public String getOperName4() {
        return operName4;
    }

    public void setOperCode5(String operCode5) {
        this.operCode5 = operCode5;
    }

    public String getOperCode5() {
        return operCode5;
    }

    public void setOperName5(String operName5) {
        this.operName5 = operName5;
    }

    public String getOperName5() {
        return operName5;
    }

    public void setOperCode6(String operCode6) {
        this.operCode6 = operCode6;
    }

    public String getOperCode6() {
        return operCode6;
    }

    public void setOperName6(String operName6) {
        this.operName6 = operName6;
    }

    public String getOperName6() {
        return operName6;
    }

    public void setOperCode7(String operCode7) {
        this.operCode7 = operCode7;
    }

    public String getOperCode7() {
        return operCode7;
    }

    public void setOperName7(String operName7) {
        this.operName7 = operName7;
    }

    public String getOperName7() {
        return operName7;
    }

    public void setOperCode8(String operCode8) {
        this.operCode8 = operCode8;
    }

    public String getOperCode8() {
        return operCode8;
    }

    public void setOperName8(String operName8) {
        this.operName8 = operName8;
    }

    public String getOperName8() {
        return operName8;
    }

    public void setOperCode9(String operCode9) {
        this.operCode9 = operCode9;
    }

    public String getOperCode9() {
        return operCode9;
    }

    public void setOperName9(String operName9) {
        this.operName9 = operName9;
    }

    public String getOperName9() {
        return operName9;
    }

    public void setOperCode10(String operCode10) {
        this.operCode10 = operCode10;
    }

    public String getOperCode10() {
        return operCode10;
    }

    public void setOperName10(String operName10) {
        this.operName10 = operName10;
    }

    public String getOperName10() {
        return operName10;
    }

    public void setOperCode11(String operCode11) {
        this.operCode11 = operCode11;
    }

    public String getOperCode11() {
        return operCode11;
    }

    public void setOperName11(String operName11) {
        this.operName11 = operName11;
    }

    public String getOperName11() {
        return operName11;
    }

    public void setOperCode12(String operCode12) {
        this.operCode12 = operCode12;
    }

    public String getOperCode12() {
        return operCode12;
    }

    public void setOperName12(String operName12) {
        this.operName12 = operName12;
    }

    public String getOperName12() {
        return operName12;
    }

    public void setOperCode13(String operCode13) {
        this.operCode13 = operCode13;
    }

    public String getOperCode13() {
        return operCode13;
    }

    public void setOperName13(String operName13) {
        this.operName13 = operName13;
    }

    public String getOperName13() {
        return operName13;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("dipSourceDataId", getDipSourceDataId())
                .append("serialNo", getSerialNo())
                .append("patientName", getPatientName())
                .append("patientGender", getPatientGender())
                .append("patientAge", getPatientAge())
                .append("newbornAge", getNewbornAge())
                .append("newbornCurrentWeight", getNewbornCurrentWeight())
                .append("mainDiagCode", getMainDiagCode())
                .append("mainDiagName", getMainDiagName())
                .append("diagCode1", getDiagCode1())
                .append("diagName1", getDiagName1())
                .append("diagCode2", getDiagCode2())
                .append("diagName2", getDiagName2())
                .append("diagCode3", getDiagCode3())
                .append("diagName3", getDiagName3())
                .append("diagCode4", getDiagCode4())
                .append("diagName4", getDiagName4())
                .append("diagCode5", getDiagCode5())
                .append("diagName5", getDiagName5())
                .append("diagCode6", getDiagCode6())
                .append("diagName6", getDiagName6())
                .append("diagCode7", getDiagCode7())
                .append("diagName7", getDiagName7())
                .append("diagCode8", getDiagCode8())
                .append("diagName8", getDiagName8())
                .append("diagCode9", getDiagCode9())
                .append("diagName9", getDiagName9())
                .append("diagCode10", getDiagCode10())
                .append("diagName10", getDiagName10())
                .append("diagCode11", getDiagCode11())
                .append("diagName11", getDiagName11())
                .append("diagCode12", getDiagCode12())
                .append("diagName12", getDiagName12())
                .append("diagCode13", getDiagCode13())
                .append("diagName13", getDiagName13())
                .append("diagCode14", getDiagCode14())
                .append("diagName14", getDiagName14())
                .append("diagCode15", getDiagCode15())
                .append("diagName15", getDiagName15())
                .append("operCode1", getOperCode1())
                .append("operName1", getOperName1())
                .append("operCode2", getOperCode2())
                .append("operName2", getOperName2())
                .append("operCode3", getOperCode3())
                .append("operName3", getOperName3())
                .append("operCode4", getOperCode4())
                .append("operName4", getOperName4())
                .append("operCode5", getOperCode5())
                .append("operName5", getOperName5())
                .append("operCode6", getOperCode6())
                .append("operName6", getOperName6())
                .append("operCode7", getOperCode7())
                .append("operName7", getOperName7())
                .append("operCode8", getOperCode8())
                .append("operName8", getOperName8())
                .append("operCode9", getOperCode9())
                .append("operName9", getOperName9())
                .append("operCode10", getOperCode10())
                .append("operName10", getOperName10())
                .append("operCode11", getOperCode11())
                .append("operName11", getOperName11())
                .append("operCode12", getOperCode12())
                .append("operName12", getOperName12())
                .append("operCode13", getOperCode13())
                .append("operName13", getOperName13())
                .append("statusCd", getStatusCd())
                .append("updateDate", getUpdateDate())
                .append("createDate", getCreateDate())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}
