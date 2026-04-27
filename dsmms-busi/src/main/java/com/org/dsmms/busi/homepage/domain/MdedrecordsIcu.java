package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 病案首页重症信息对象 mdedrecords_icu
 *
 * @author Captain
 * @date 2023-01-08
 */
@ApiModel("病案首页重症信息对象")
public class MdedrecordsIcu extends BaseEntity {
    /**
     * 记录主键
     */
    @ApiModelProperty(name = " ")
    private Long mdedrecordsIcuId;

    /**
     * 病案首页基本信息表主键
     */
    @ApiModelProperty(name = "病案首页基本信息表主键 ")
    private Long mdedrecordsInfoId;

    /**
     * 清单基本信息表主键
     */
    @ApiModelProperty(name = " 清单基本信息表主键")
    private Long medicalHomePageId;

    /**
     * 就诊流水号
     */
    @ApiModelProperty(name = "  就诊流水号")
    private String admissionNo;

    /**
     * 记录就诊记录号，住院流水号
     */
    @ApiModelProperty(name = "  记录就诊记录号，住院流水号")
    private String AAZ217;

    /**
     * 重症病房类型
     */
    @ApiModelProperty(name = " 重症病房类型")
    private String icuType;

    /**
     * 记录重症监护进入时间
     */
    @ApiModelProperty(name = " 记录重症监护进入时间")
    private Date icuJrsj;

    /**
     * 记录重症监控退出时间
     */
    @ApiModelProperty(name = " 记录重症监控退出时间")
    private Date icuZcsj;

    /**
     * 记录重症监护室时间合计(小时+分钟)
     */
    @ApiModelProperty(name = " 记录重症监护室时间合计(小时+分钟)")
    private Long icuHjxs;
    /**
     * 合计小时
     */
    @ApiModelProperty(name = " 合计小时")
    private Long icuHjHour;

    /**
     * 合计分钟
     */
    @ApiModelProperty(name = " 合计分钟")
    private Long icuHjMinu;
    /**
     * 记录顺序号
     */
    @ApiModelProperty(name = " 记录顺序号")
    private String icuSort;

    /**
     * 记录结算清单中的主键
     */
    @ApiModelProperty(name = "记录结算清单中的主键 ")
    private Long mislId;

    public void setMdedrecordsIcuId(Long mdedrecordsIcuId) {
        this.mdedrecordsIcuId = mdedrecordsIcuId;
    }

    public Long getMdedrecordsIcuId() {
        return mdedrecordsIcuId;
    }

    public void setMdedrecordsInfoId(Long mdedrecordsInfoId) {
        this.mdedrecordsInfoId = mdedrecordsInfoId;
    }

    public Long getMdedrecordsInfoId() {
        return mdedrecordsInfoId;
    }

    public void setMedicalHomePageId(Long medicalHomePageId) {
        this.medicalHomePageId = medicalHomePageId;
    }

    public Long getMedicalHomePageId() {
        return medicalHomePageId;
    }

    public void setAdmissionNo(String admissionNo) {
        this.admissionNo = admissionNo;
    }

    public String getAdmissionNo() {
        return admissionNo;
    }

    public void setAAZ217(String AAZ217) {
        this.AAZ217 = AAZ217;
    }

    public String getAAZ217() {
        return AAZ217;
    }

    public void setIcuType(String icuType) {
        this.icuType = icuType;
    }

    public String getIcuType() {
        return icuType;
    }

    public void setIcuJrsj(Date icuJrsj) {
        this.icuJrsj = icuJrsj;
    }

    public Date getIcuJrsj() {
        return icuJrsj;
    }

    public void setIcuZcsj(Date icuZcsj) {
        this.icuZcsj = icuZcsj;
    }

    public Date getIcuZcsj() {
        return icuZcsj;
    }

    public void setIcuHjxs(Long icuHjxs) {
        this.icuHjxs = icuHjxs;
    }

    public Long getIcuHjxs() {
        return icuHjxs;
    }

    public void setIcuHjHour(Long icuHjHour) {
        this.icuHjHour = icuHjHour;
    }

    public Long getIcuHjHour() {
        return icuHjHour;
    }

    public void setIcuHjMinu(Long icuHjMinu) {
        this.icuHjMinu = icuHjMinu;
    }

    public Long getIcuHjMinu() {
        return icuHjMinu;
    }

    public void setIcuSort(String icuSort) {
        this.icuSort = icuSort;
    }

    public String getIcuSort() {
        return icuSort;
    }

    public void setMislId(Long mislId) {
        this.mislId = mislId;
    }

    public Long getMislId() {
        return mislId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
        .append("mdedrecordsIcuId", getMdedrecordsIcuId()).append("mdedrecordsInfoId", getMdedrecordsInfoId())
        .append("medicalHomePageId", getMedicalHomePageId()).append("admissionNo", getAdmissionNo())
        .append("AAZ217", getAAZ217()).append("icuType", getIcuType()).append("icuJrsj", getIcuJrsj())
        .append("icuZcsj", getIcuZcsj()).append("icuHjxs", getIcuHjxs()).append("icuHjHour", getIcuHjHour())
        .append("icuHjMinu", getIcuHjMinu()).append("icuSort", getIcuSort())
        .append("mislId", getMislId()).append("statusCd", getStatusCd())
        .append("createDate", getCreateDate()).append("statusDate", getStatusDate())
        .append("updateDate", getUpdateDate()).append("createStaff", getCreateStaff())
        .append("updateStaff", getUpdateStaff()).append("remark", getRemark()).toString();
    }
}
