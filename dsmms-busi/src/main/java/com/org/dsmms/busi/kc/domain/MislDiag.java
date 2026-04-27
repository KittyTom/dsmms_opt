package com.org.dsmms.busi.kc.domain;

import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 参保人员住院诊断信息对象 misl_diag
 *
 * @author Captain
 * @date 2022-11-08
 */
public class MislDiag extends BaseEntity {
    /**
     * 记录主键
     */
    private Long mislDiagId;

    /**
     * 记录就诊记录号，住院流水号，唯一
     */
    @Excel(name = "记录就诊记录号，住院流水号，唯一")
    private String aaz217;

    /**
     * 记录诊断类型
     */
    @Excel(name = "记录诊断类型")
    private Long diagKind;

    /**
     * 记录诊断编码
     */
    @Excel(name = "记录诊断编码")
    private String diagCode;

    /**
     * 记录诊断名称
     */
    @Excel(name = "记录诊断名称")
    private String diagName;

    /**
     * 记录入院病情
     */
    @Excel(name = "记录入院病情")
    private Long rybq;

    /**
     * 记录顺序号
     */
    @Excel(name = "记录顺序号")
    private Long diagNo;

    /**
     * 记录结算清单中的主键
     */
    @Excel(name = "记录结算清单中的主键")
    private Long mislId;

    /**
     * 记录有效状态,系统内自用接口可以没有
     */
    @Excel(name = "记录有效状态,系统内自用接口可以没有")
    private Long aae100;

    public void setMislDiagId(Long mislDiagId) {
        this.mislDiagId = mislDiagId;
    }

    public Long getMislDiagId() {
        return mislDiagId;
    }

    public void setAaz217(String aaz217) {
        this.aaz217 = aaz217;
    }

    public String getAaz217() {
        return aaz217;
    }

    public void setDiagKind(Long diagKind) {
        this.diagKind = diagKind;
    }

    public Long getDiagKind() {
        return diagKind;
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

    public void setRybq(Long rybq) {
        this.rybq = rybq;
    }

    public Long getRybq() {
        return rybq;
    }

    public void setDiagNo(Long diagNo) {
        this.diagNo = diagNo;
    }

    public Long getDiagNo() {
        return diagNo;
    }

    public void setMislId(Long mislId) {
        this.mislId = mislId;
    }

    public Long getMislId() {
        return mislId;
    }

    public void setAae100(Long aae100) {
        this.aae100 = aae100;
    }

    public Long getAae100() {
        return aae100;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("mislDiagId", getMislDiagId())
                .append("aaz217", getAaz217())
                .append("diagKind", getDiagKind())
                .append("diagCode", getDiagCode())
                .append("diagName", getDiagName())
                .append("rybq", getRybq())
                .append("diagNo", getDiagNo())
                .append("mislId", getMislId())
                .append("aae100", getAae100())
                .append("statusCd", getStatusCd())
                .append("createDate", getCreateDate())
                .append("statusDate", getStatusDate())
                .append("updateDate", getUpdateDate())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .append("REMARK", getRemark())
                .toString();
    }
}
