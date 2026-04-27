package com.org.dsmms.busi.attr.domain;

import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值对象 attr_value_source
 *
 * @author Captain
 * @date 2022-11-07
 */
public class AttrValueSource extends BaseEntity {
    /**
     * 属性值取值方式标识
     */
    private Long attrValueSourceId;

    /**
     * 记录属性的主键
     */
    @Excel(name = "记录属性的主键")
    private Long attrId;

    /**
     * 获取值的服务地址，调用的方法名
     */
    @Excel(name = "获取值的服务地址，调用的方法名")
    private String serviceUrl;

    /**
     * js回调方法名
     */
    @Excel(name = "js回调方法名")
    private String cbMethod;

    /**
     * 服务类型：1 : HTTP、2 : WS、3 : SOCKET、0 表达打开页面
     */
    @Excel(name = "服务类型：1 : HTTP、2 : WS、3 : SOCKET、0 表达打开页面")
    private String serviceType;

    /**
     * 调用接口或打开页面时需要传入的参数，以JSON方式表达，动态参数用#paramName#格式表达
     */
    @Excel(name = "调用接口或打开页面时需要传入的参数，以JSON方式表达，动态参数用#paramName#格式表达")
    private String serviceParam;

    /**
     * 动态获取数据触发按钮上展现的文字信息
     */
    @Excel(name = "动态获取数据触发按钮上展现的文字信息")
    private String btnName;

    /**
     * 规格标识：可空，为空时不限制规格，仅通过属性规格决定查询逻辑
     */
    @Excel(name = "规格标识：可空，为空时不限制规格，仅通过属性规格决定查询逻辑")
    private Long applySpecId;

    /**
     * 规格类型:可空，为空时不限制规格，仅通过属性规格决定查询逻辑
     */
    @Excel(name = "规格类型:可空，为空时不限制规格，仅通过属性规格决定查询逻辑")
    private String applySpecType;

    public void setAttrValueSourceId(Long attrValueSourceId) {
        this.attrValueSourceId = attrValueSourceId;
    }

    public Long getAttrValueSourceId() {
        return attrValueSourceId;
    }

    public void setAttrId(Long attrId) {
        this.attrId = attrId;
    }

    public Long getAttrId() {
        return attrId;
    }

    public void setServiceUrl(String serviceUrl) {
        this.serviceUrl = serviceUrl;
    }

    public String getServiceUrl() {
        return serviceUrl;
    }

    public void setCbMethod(String cbMethod) {
        this.cbMethod = cbMethod;
    }

    public String getCbMethod() {
        return cbMethod;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceParam(String serviceParam) {
        this.serviceParam = serviceParam;
    }

    public String getServiceParam() {
        return serviceParam;
    }

    public void setBtnName(String btnName) {
        this.btnName = btnName;
    }

    public String getBtnName() {
        return btnName;
    }

    public void setApplySpecId(Long applySpecId) {
        this.applySpecId = applySpecId;
    }

    public Long getApplySpecId() {
        return applySpecId;
    }

    public void setApplySpecType(String applySpecType) {
        this.applySpecType = applySpecType;
    }

    public String getApplySpecType() {
        return applySpecType;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("attrValueSourceId" , getAttrValueSourceId())
                .append("attrId" , getAttrId())
                .append("serviceUrl" , getServiceUrl())
                .append("cbMethod" , getCbMethod())
                .append("serviceType" , getServiceType())
                .append("statusCd" , getStatusCd())
                .append("statusDate" , getStatusDate())
                .append("serviceParam" , getServiceParam())
                .append("btnName" , getBtnName())
                .append("applySpecId" , getApplySpecId())
                .append("applySpecType" , getApplySpecType())
                .toString();
    }
}
