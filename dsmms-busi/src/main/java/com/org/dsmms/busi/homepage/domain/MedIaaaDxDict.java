package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 医保疾病诊断编码对象 med_iaaa_dx_dict
 *
 * @author Captain
 * @date 2022-12-06
 */
public class MedIaaaDxDict extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 记录主键
     */
    private Long medIaaaDxDictId;

    /**
     * 数据版本
     */
    private String dataVersion;

    /**
     * 年度
     */
    private String dataYear;

    /**
     * 诊断代码
     */
    private String diagCode;

    /**
     * 诊断名称
     */
    private String diagName;

    /**
     * 编码分类名称1000，正常；2000灰码
     */
    private String codeType;

    /**
     * 诊断目录编码
     */
    private String diagCtlg;

    /**
     * 诊断目录名称
     */
    private String diagCtlgName;

    public void setMedIaaaDxDictId(Long medIaaaDxDictId) {
        this.medIaaaDxDictId = medIaaaDxDictId;
    }

    public Long getMedIaaaDxDictId() {
        return medIaaaDxDictId;
    }

    public void setDataVersion(String dataVersion) {
        this.dataVersion = dataVersion;
    }

    public String getDataVersion() {
        return dataVersion;
    }

    public void setDataYear(String dataYear) {
        this.dataYear = dataYear;
    }

    public String getDataYear() {
        return dataYear;
    }

    public void setDiagCode(String diagCode) {
        this.diagCode = diagCode;
    }

    public String getDiagCode() {
        return diagCode;
    }

    public void setDiagName(String diagName) {
        this.diagName = diagName;
    }

    public String getDiagName() {
        return diagName;
    }

    public void setCodeType(String codeType) {
        this.codeType = codeType;
    }

    public String getCodeType() {
        return codeType;
    }

    public void setDiagCtlg(String diagCtlg) {
        this.diagCtlg = diagCtlg;
    }

    public String getDiagCtlg() {
        return diagCtlg;
    }

    public void setDiagCtlgName(String diagCtlgName) {
        this.diagCtlgName = diagCtlgName;
    }

    public String getDiagCtlgName() {
        return diagCtlgName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("medIaaaDxDictId" , getMedIaaaDxDictId())
                .append("dataVersion" , getDataVersion())
                .append("dataYear" , getDataYear())
                .append("diagCode" , getDiagCode())
                .append("diagName" , getDiagName())
                .append("codeType" , getCodeType())
                .append("diagCtlg" , getDiagCtlg())
                .append("diagCtlgName" , getDiagCtlgName())
                .append("statusCd" , getStatusCd())
                .append("createStaff" , getCreateStaff())
                .append("updateStaff" , getUpdateStaff())
                .append("createDate" , getCreateDate())
                .append("statusDate" , getStatusDate())
                .append("updateDate" , getUpdateDate())
                .toString();
    }
}
