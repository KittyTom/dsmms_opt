package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 质控主诊断字典对象 verif_major_diag_dict
 *
 * @author Captain
 * @date 2022-11-24
 */
public class VerifMajorDiagDict extends BaseEntity {

    /**
     * 记录主键
     */
    private Long verifMajorDiagDictId;

    /**
     * 主诊断
     */
    private String majorDiag;

    /**
     * 主诊断编码
     */
    private String majorDiagCode;

    /**
     * 主诊断名称
     */
    private String majorDiagName;

    /**
     * 目录id
     */
    private Long cataId;

    /**
     * 目录编码
     */
    private String cataCode;

    /**
     * 显示顺序
     */
    private Long showSort;
    /**
     * 数据版本
     */
    private String dataVersion;

    /**
     * 年度
     */
    private String dataYear;

    public String getDataVersion() {
        return dataVersion;
    }

    public void setDataVersion(String dataVersion) {
        this.dataVersion = dataVersion;
    }

    public String getDataYear() {
        return dataYear;
    }

    public void setDataYear(String dataYear) {
        this.dataYear = dataYear;
    }

    public void setVerifMajorDiagDictId(Long verifMajorDiagDictId) {
        this.verifMajorDiagDictId = verifMajorDiagDictId;
    }

    public Long getVerifMajorDiagDictId() {
        return verifMajorDiagDictId;
    }

    public void setMajorDiag(String majorDiag) {
        this.majorDiag = majorDiag;
    }

    public String getMajorDiag() {
        return majorDiag;
    }

    public void setMajorDiagCode(String majorDiagCode) {
        this.majorDiagCode = majorDiagCode;
    }

    public String getMajorDiagCode() {
        return majorDiagCode;
    }

    public void setMajorDiagName(String majorDiagName) {
        this.majorDiagName = majorDiagName;
    }

    public String getMajorDiagName() {
        return majorDiagName;
    }

    public void setCataId(Long cataId) {
        this.cataId = cataId;
    }

    public Long getCataId() {
        return cataId;
    }

    public void setCataCode(String cataCode) {
        this.cataCode = cataCode;
    }

    public String getCataCode() {
        return cataCode;
    }

    public void setShowSort(Long showSort) {
        this.showSort = showSort;
    }

    public Long getShowSort() {
        return showSort;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("verifMajorDiagDictId", getVerifMajorDiagDictId())
                .append("dataVersion", getDataVersion())
                .append("dataYear", getDataYear())
                .append("majorDiag", getMajorDiag())
                .append("majorDiagCode", getMajorDiagCode())
                .append("majorDiagName", getMajorDiagName())
                .append("cataId", getCataId())
                .append("cataCode", getCataCode())
                .append("showSort", getShowSort())
                .append("statusCd", getStatusCd())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .append("createDate", getCreateDate())
                .append("statusDate", getStatusDate())
                .append("updateDate", getUpdateDate())
                .append("REMARK", getRemark())
                .toString();
    }
}
