package com.org.dsmms.busi.kc.domain;

import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 血液信息对象 misl_blood_info
 *
 * @author Captain
 * @date 2022-11-08
 */
public class MislBloodInfo extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 记录主键
     */
    private Long mislBloodId;

    /**
     * 记录结算清单中的主键
     */
    @Excel(name = "记录结算清单中的主键")
    private Long mislId;

    /**
     * 记录品种编码
     */
    @Excel(name = "记录品种编码")
    private String breedCode;

    /**
     * 记录品种名称
     */
    @Excel(name = "记录品种名称")
    private String breedName;

    /**
     * 记录血量
     */
    @Excel(name = "记录血量")
    private String bloodTotal;

    /**
     * 记录单位编码
     */
    @Excel(name = "记录单位编码")
    private String unitCode;

    /**
     * 记录单位名称
     */
    @Excel(name = "记录单位名称")
    private String unitName;

    /**
     * 记录顺序号
     */
    @Excel(name = "记录顺序号")
    private Long bloodNo;

    /**
     * 记录有效状态,系统内自用接口可以没有
     */
    @Excel(name = "记录有效状态,系统内自用接口可以没有")
    private Long aae100;

    public void setMislBloodId(Long mislBloodId) {
        this.mislBloodId = mislBloodId;
    }

    public Long getMislBloodId() {
        return mislBloodId;
    }

    public void setMislId(Long mislId) {
        this.mislId = mislId;
    }

    public Long getMislId() {
        return mislId;
    }

    public void setBreedCode(String breedCode) {
        this.breedCode = breedCode;
    }

    public String getBreedCode() {
        return breedCode;
    }

    public void setBreedName(String breedName) {
        this.breedName = breedName;
    }

    public String getBreedName() {
        return breedName;
    }

    public void setBloodTotal(String bloodTotal) {
        this.bloodTotal = bloodTotal;
    }

    public String getBloodTotal() {
        return bloodTotal;
    }

    public void setUnitCode(String unitCode) {
        this.unitCode = unitCode;
    }

    public String getUnitCode() {
        return unitCode;
    }

    public void setUnitName(String unitName) {
        this.unitName = unitName;
    }

    public String getUnitName() {
        return unitName;
    }

    public void setBloodNo(Long bloodNo) {
        this.bloodNo = bloodNo;
    }

    public Long getBloodNo() {
        return bloodNo;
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
                .append("mislBloodId", getMislBloodId())
                .append("mislId", getMislId())
                .append("breedCode", getBreedCode())
                .append("breedName", getBreedName())
                .append("bloodTotal", getBloodTotal())
                .append("unitCode", getUnitCode())
                .append("unitName", getUnitName())
                .append("bloodNo", getBloodNo())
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
