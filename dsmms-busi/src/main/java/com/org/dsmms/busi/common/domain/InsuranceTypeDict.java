package com.org.dsmms.busi.common.domain;

import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 险种类型付费方式对象 insurance_type_dict
 *
 * @author Captain
 * @date 2022-11-20
 */
public class InsuranceTypeDict extends BaseEntity {
    /**
     * 记录主键
     */
    private Long insuranceTypeDictId;

    /**
     * 保险类型编码
     */
    @Excel(name = "*险种/付款类型代码")
    private String insuranceTypeCode;

    /**
     * 保险类型名称
     */
    @Excel(name = "*险种/付款类型名称")
    private String insuranceTypeName;

    /**
     * 排序
     */
    private Long insuranceSort;

    /**
     * 归属范围1
     */
    private String rangeSt;

    /**
     * 归属范围1名称
     */
    @Excel(name = "*归属于1")
    private String rangeStName;

    /**
     * 归属范围2
     */
    private String rangeNd;

    /**
     * 归属范围2名称
     */
    @Excel(name = "*归属于2")
    private String rangeNdName;

    /**
     * 归属范围3
     */
    private String rangeRd;

    /**
     * 归属范围3名称
     */
    @Excel(name = "*归属于3")
    private String rangeRdName;

    /**
     * 归属范围4
     */
    private String rangeTh;

    /**
     * 归属范围4名称
     */
    private String rangeThName;

    /**
     * 归属范围5
     */
    private String rangeFth;

    /**
     * 归属范围5名称
     */
    private String rangeFthName;

    public void setInsuranceTypeDictId(Long insuranceTypeDictId) {
        this.insuranceTypeDictId = insuranceTypeDictId;
    }

    public Long getInsuranceTypeDictId() {
        return insuranceTypeDictId;
    }

    public void setInsuranceTypeCode(String insuranceTypeCode) {
        this.insuranceTypeCode = insuranceTypeCode;
    }

    public String getInsuranceTypeCode() {
        return insuranceTypeCode;
    }

    public void setInsuranceTypeName(String insuranceTypeName) {
        this.insuranceTypeName = insuranceTypeName;
    }

    public String getInsuranceTypeName() {
        return insuranceTypeName;
    }

    public void setInsuranceSort(Long insuranceSort) {
        this.insuranceSort = insuranceSort;
    }

    public Long getInsuranceSort() {
        return insuranceSort;
    }

    public void setRangeSt(String rangeSt) {
        this.rangeSt = rangeSt;
    }

    public String getRangeSt() {
        return rangeSt;
    }

    public void setRangeStName(String rangeStName) {
        this.rangeStName = rangeStName;
    }

    public String getRangeStName() {
        return rangeStName;
    }

    public void setRangeNd(String rangeNd) {
        this.rangeNd = rangeNd;
    }

    public String getRangeNd() {
        return rangeNd;
    }

    public void setRangeNdName(String rangeNdName) {
        this.rangeNdName = rangeNdName;
    }

    public String getRangeNdName() {
        return rangeNdName;
    }

    public void setRangeRd(String rangeRd) {
        this.rangeRd = rangeRd;
    }

    public String getRangeRd() {
        return rangeRd;
    }

    public void setRangeRdName(String rangeRdName) {
        this.rangeRdName = rangeRdName;
    }

    public String getRangeRdName() {
        return rangeRdName;
    }

    public void setRangeTh(String rangeTh) {
        this.rangeTh = rangeTh;
    }

    public String getRangeTh() {
        return rangeTh;
    }

    public void setRangeThName(String rangeThName) {
        this.rangeThName = rangeThName;
    }

    public String getRangeThName() {
        return rangeThName;
    }

    public void setRangeFth(String rangeFth) {
        this.rangeFth = rangeFth;
    }

    public String getRangeFth() {
        return rangeFth;
    }

    public void setRangeFthName(String rangeFthName) {
        this.rangeFthName = rangeFthName;
    }

    public String getRangeFthName() {
        return rangeFthName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("insuranceTypeDictId", getInsuranceTypeDictId())
                .append("insuranceTypeCode", getInsuranceTypeCode())
                .append("insuranceTypeName", getInsuranceTypeName())
                .append("insuranceSort", getInsuranceSort())
                .append("rangeSt", getRangeSt())
                .append("rangeStName", getRangeStName())
                .append("rangeNd", getRangeNd())
                .append("rangeNdName", getRangeNdName())
                .append("rangeRd", getRangeRd())
                .append("rangeRdName", getRangeRdName())
                .append("rangeTh", getRangeTh())
                .append("rangeThName", getRangeThName())
                .append("rangeFth", getRangeFth())
                .append("rangeFthName", getRangeFthName())
                .append("statusCd", getStatusCd())
                .append("createStaff", getCreateStaff())
                .append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate())
                .append("updateStaff", getUpdateStaff())
                .append("REMARK", getRemark())
                .toString();
    }
}
