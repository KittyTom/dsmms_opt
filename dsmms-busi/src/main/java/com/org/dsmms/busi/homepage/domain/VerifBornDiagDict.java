package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 质控新生儿诊断字典对象 verif_born_diag_dict
 *
 * @author Captain
 * @date 2022-11-24
 */
public class VerifBornDiagDict extends BaseEntity {
    /**
     * 记录主键
     */
    private Long verifBornDiagDictId;

    /**
     * 主诊断
     */
    private String bornDiag;

    /**
     * 主诊断编码
     */
    private String bornDiagCode;

    /**
     * 主诊断名称
     */
    private String bornDiagName;

    /**
     * 目录ID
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

    public void setVerifBornDiagDictId(Long verifBornDiagDictId) {
        this.verifBornDiagDictId = verifBornDiagDictId;
    }

    public Long getVerifBornDiagDictId() {
        return verifBornDiagDictId;
    }

    public void setBornDiag(String bornDiag) {
        this.bornDiag = bornDiag;
    }

    public String getBornDiag() {
        return bornDiag;
    }

    public void setBornDiagCode(String bornDiagCode) {
        this.bornDiagCode = bornDiagCode;
    }

    public String getBornDiagCode() {
        return bornDiagCode;
    }

    public void setBornDiagName(String bornDiagName) {
        this.bornDiagName = bornDiagName;
    }

    public String getBornDiagName() {
        return bornDiagName;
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
                .append("verifBornDiagDictId", getVerifBornDiagDictId())
                .append("dataVersion", getDataVersion())
                .append("dataYear", getDataYear())
                .append("bornDiag", getBornDiag())
                .append("bornDiagCode", getBornDiagCode())
                .append("bornDiagName", getBornDiagName())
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
