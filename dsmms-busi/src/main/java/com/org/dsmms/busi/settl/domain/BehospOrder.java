package com.org.dsmms.busi.settl.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 住院医嘱记录对象 behosp_order
 *
 * @author Captain
 * @date 2022-11-06
 */
public class BehospOrder extends BaseEntity {

    /**
     * 数据行唯一记录
     */
    private Long behospOrderId;

    /**
     * 患者ID
     */
    @Excel(name = "患者ID")
    private String patientId;

    /**
     * 单次就诊唯一标识号(与b02_1强关联)
     */
    @Excel(name = "单次就诊唯一标识号(与b02_1强关联)")
    private String visitSn;

    /**
     * 病案号
     */
    @Excel(name = "病案号")
    private String medicalRecordNo;

    /**
     * 住院号
     */
    @Excel(name = "住院号")
    private String inpatientNo;

    /**
     * 住院次数
     */
    @Excel(name = "住院次数")
    private String hospitalizationTimes;

    /**
     * 医嘱流水号
     */
    @Excel(name = "医嘱流水号")
    private String orderSn;

    /**
     * 医技申请单号
     */
    @Excel(name = "医技申请单号")
    private String requestNo;

    /**
     * 医嘱下达时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "医嘱下达时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date orderGivenTime;

    /**
     * 医嘱确认时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "医嘱确认时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date orderConfirmTime;

    /**
     * 医嘱下达科室代码
     */
    @Excel(name = "医嘱下达科室代码")
    private String orderDeptCode;

    /**
     * 医嘱下达科室名称
     */
    @Excel(name = "医嘱下达科室名称")
    private String orderDeptName;

    /**
     * 医嘱开单医生代码
     */
    @Excel(name = "医嘱开单医生代码")
    private String orderDoctorNo;

    /**
     * 职称名称
     */
    @Excel(name = "职称名称")
    private String technicalTitle;

    /**
     * 职务名称
     */
    @Excel(name = "职务名称")
    private String jobTitle;

    /**
     * 住院科室代码
     */
    @Excel(name = "住院科室代码")
    private String visitDeptCode;

    /**
     * 住院科室名称
     */
    @Excel(name = "住院科室名称")
    private String visitDeptName;

    /**
     * 医嘱开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "医嘱开始时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date orderStartDatetime;

    /**
     * 医嘱停止时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "医嘱停止时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date orderEndDatetime;

    /**
     * 医嘱执行科室代码
     */
    @Excel(name = "医嘱执行科室代码")
    private String executiveDeptCode;

    /**
     * 医嘱执行科室名称
     */
    @Excel(name = "医嘱执行科室名称")
    private String executiveDeptName;

    /**
     * 医嘱类别
     */
    @Excel(name = "医嘱类别")
    private String orderType;

    /**
     * 医嘱分类代码
     */
    @Excel(name = "医嘱分类代码")
    private String orderClassCode;

    /**
     * 医嘱分类名称
     */
    @Excel(name = "医嘱分类名称")
    private String orderClassName;

    /**
     * 医嘱项目代码
     */
    @Excel(name = "医嘱项目代码")
    private String orderItemCode;

    /**
     * 医嘱项目名称
     */
    @Excel(name = "医嘱项目名称")
    private String orderItemName;

    /**
     * 医嘱组号
     */
    @Excel(name = "医嘱组号")
    private String orderGroupNo;

    /**
     * 单次剂量
     */
    @Excel(name = "单次剂量")
    private String DOSE;

    /**
     * 单次剂量单位
     */
    @Excel(name = "单次剂量单位")
    private String doseUnit;

    /**
     * 药品剂型
     */
    @Excel(name = "药品剂型")
    private String FORM;

    /**
     * 规格
     */
    @Excel(name = "规格")
    private String SPEC;

    /**
     * 使用频率代码
     */
    @Excel(name = "使用频率代码")
    private String frequencyCode;

    /**
     * 使用频率
     */
    @Excel(name = "使用频率")
    private String frequencyName;

    /**
     * 给药途径
     */
    @Excel(name = "给药途径")
    private String administrationRoute;

    /**
     * 液体配置
     */
    @Excel(name = "液体配置")
    private String liquidConfiguration;

    /**
     * 注射方式
     */
    @Excel(name = "注射方式")
    private String injectionType;

    /**
     * 用药顺序
     */
    @Excel(name = "用药顺序")
    private String drugOrder;

    /**
     * 用药配伍
     */
    @Excel(name = "用药配伍")
    private String drugCompatibility;

    /**
     * 输液时长
     */
    @Excel(name = "输液时长")
    private String infusionDuration;

    /**
     * 医嘱项目数量
     */
    @Excel(name = "医嘱项目数量")
    private String numOfOrder;

    /**
     * 医嘱项目数量单位
     */
    @Excel(name = "医嘱项目数量单位")
    private String numOfOrderUnit;

    /**
     * 草药备注
     */
    @Excel(name = "草药备注")
    private String herbalNote;

    /**
     * 医嘱备注
     */
    @Excel(name = "医嘱备注")
    private String orderNote;

    /**
     * 是否药品
     */
    @Excel(name = "是否药品")
    private String drugFlag;

    /**
     * 生产厂家
     */
    @Excel(name = "生产厂家")
    private String MANUFAC;

    /**
     * 药品商品名
     */
    @Excel(name = "药品商品名")
    private String tradeName;

    /**
     * 扩展字段1
     */
    @Excel(name = "扩展字段1")
    private String extendData1;

    /**
     * 扩展字段2
     */
    @Excel(name = "扩展字段2")
    private String extendData2;

    /**
     * 医嘱下达科室名称
     */
    @Excel(name = "医嘱下达科室名称")
    private String standardOrderDeptName;

    /**
     * 职称名称
     */
    @Excel(name = "职称名称")
    private String standardTechnicalTitle;

    /**
     * 职务名称
     */
    @Excel(name = "职务名称")
    private String standardJobTitle;

    /**
     * 住院科室名称
     */
    @Excel(name = "住院科室名称")
    private String standardVisitDeptName;

    /**
     * 医嘱执行科室名称
     */
    @Excel(name = "医嘱执行科室名称")
    private String standardExecutiveDeptName;

    /**
     * 医嘱类别
     */
    @Excel(name = "医嘱类别")
    private String standardOrderType;

    /**
     * 医嘱分类名称
     */
    @Excel(name = "医嘱分类名称")
    private String standardOrderClassName;

    /**
     * 医嘱_药品商品名
     */
    @Excel(name = "医嘱_药品商品名")
    private String standardOrderTradeName;

    /**
     * 医嘱_药品通用名
     */
    @Excel(name = "医嘱_药品通用名")
    private String standardOrderGenericName;

    /**
     * 医嘱_活性成分
     */
    @Excel(name = "医嘱_活性成分")
    private String standardOrderActiveIngredient;

    /**
     * 单次剂量单位
     */
    @Excel(name = "单次剂量单位")
    private String standardDoseUnit;

    /**
     * 药品剂型
     */
    @Excel(name = "药品剂型")
    private String standardForm;

    /**
     * 规格
     */
    @Excel(name = "规格")
    private String standardSpec;

    /**
     * 使用频率
     */
    @Excel(name = "使用频率")
    private String standardFrequencyName;

    /**
     * 给药途径
     */
    @Excel(name = "给药途径")
    private String standardAdministrationRoute;

    /**
     * 注射方式
     */
    @Excel(name = "注射方式")
    private String standardInjectionType;

    /**
     * 医嘱项目数量单位
     */
    @Excel(name = "医嘱项目数量单位")
    private String standardNumOfOrderUnit;

    /**
     * 生产厂家
     */
    @Excel(name = "生产厂家")
    private String standardManufac;

    /**
     * 药品商品名
     */
    @Excel(name = "药品商品名")
    private String standardTradeName;

    /**
     * 医嘱下达科室名称
     */
    @Excel(name = "医嘱下达科室名称")
    private String jsonOrderDeptName;

    /**
     * 职称名称
     */
    @Excel(name = "职称名称")
    private String jsonTechnicalTitle;

    /**
     * 职务名称
     */
    @Excel(name = "职务名称")
    private String jsonJobTitle;

    /**
     * 住院科室名称
     */
    @Excel(name = "住院科室名称")
    private String jsonVisitDeptName;

    /**
     * 医嘱执行科室名称
     */
    @Excel(name = "医嘱执行科室名称")
    private String jsonExecutiveDeptName;

    /**
     * 医嘱类别
     */
    @Excel(name = "医嘱类别")
    private String jsonOrderType;

    /**
     * 医嘱分类名称
     */
    @Excel(name = "医嘱分类名称")
    private String jsonOrderClassName;

    /**
     * 医嘱_药品商品名
     */
    @Excel(name = "医嘱_药品商品名")
    private String jsonOrderTradeName;

    /**
     * 医嘱_药品通用名
     */
    @Excel(name = "医嘱_药品通用名")
    private String jsonOrderGenericName;

    /**
     * 医嘱_活性成分
     */
    @Excel(name = "医嘱_活性成分")
    private String jsonOrderActiveIngredient;

    /**
     * 单次剂量单位
     */
    @Excel(name = "单次剂量单位")
    private String jsonDoseUnit;

    /**
     * 药品剂型
     */
    @Excel(name = "药品剂型")
    private String jsonForm;

    /**
     * 规格
     */
    @Excel(name = "规格")
    private String jsonSpec;

    /**
     * 使用频率
     */
    @Excel(name = "使用频率")
    private String jsonFrequencyName;

    /**
     * 给药途径
     */
    @Excel(name = "给药途径")
    private String jsonAdministrationRoute;

    /**
     * 注射方式
     */
    @Excel(name = "注射方式")
    private String jsonInjectionType;

    /**
     * 医嘱项目数量单位
     */
    @Excel(name = "医嘱项目数量单位")
    private String jsonNumOfOrderUnit;

    /**
     * 生产厂家
     */
    @Excel(name = "生产厂家")
    private String jsonManufac;

    /**
     * 药品商品名
     */
    @Excel(name = "药品商品名")
    private String jsonTradeName;

    /**
     * 数据唯一标识
     */
    @Excel(name = "数据唯一标识")
    private String yyId;


    public void setBehospOrderId(Long behospOrderId) {
        this.behospOrderId = behospOrderId;
    }

    public Long getBehospOrderId() {
        return behospOrderId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setVisitSn(String visitSn) {
        this.visitSn = visitSn;
    }

    public String getVisitSn() {
        return visitSn;
    }

    public void setMedicalRecordNo(String medicalRecordNo) {
        this.medicalRecordNo = medicalRecordNo;
    }

    public String getMedicalRecordNo() {
        return medicalRecordNo;
    }

    public void setInpatientNo(String inpatientNo) {
        this.inpatientNo = inpatientNo;
    }

    public String getInpatientNo() {
        return inpatientNo;
    }

    public void setHospitalizationTimes(String hospitalizationTimes) {
        this.hospitalizationTimes = hospitalizationTimes;
    }

    public String getHospitalizationTimes() {
        return hospitalizationTimes;
    }

    public void setOrderSn(String orderSn) {
        this.orderSn = orderSn;
    }

    public String getOrderSn() {
        return orderSn;
    }

    public void setRequestNo(String requestNo) {
        this.requestNo = requestNo;
    }

    public String getRequestNo() {
        return requestNo;
    }

    public void setOrderGivenTime(Date orderGivenTime) {
        this.orderGivenTime = orderGivenTime;
    }

    public Date getOrderGivenTime() {
        return orderGivenTime;
    }

    public void setOrderConfirmTime(Date orderConfirmTime) {
        this.orderConfirmTime = orderConfirmTime;
    }

    public Date getOrderConfirmTime() {
        return orderConfirmTime;
    }

    public void setOrderDeptCode(String orderDeptCode) {
        this.orderDeptCode = orderDeptCode;
    }

    public String getOrderDeptCode() {
        return orderDeptCode;
    }

    public void setOrderDeptName(String orderDeptName) {
        this.orderDeptName = orderDeptName;
    }

    public String getOrderDeptName() {
        return orderDeptName;
    }

    public void setOrderDoctorNo(String orderDoctorNo) {
        this.orderDoctorNo = orderDoctorNo;
    }

    public String getOrderDoctorNo() {
        return orderDoctorNo;
    }

    public void setTechnicalTitle(String technicalTitle) {
        this.technicalTitle = technicalTitle;
    }

    public String getTechnicalTitle() {
        return technicalTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setVisitDeptCode(String visitDeptCode) {
        this.visitDeptCode = visitDeptCode;
    }

    public String getVisitDeptCode() {
        return visitDeptCode;
    }

    public void setVisitDeptName(String visitDeptName) {
        this.visitDeptName = visitDeptName;
    }

    public String getVisitDeptName() {
        return visitDeptName;
    }

    public void setOrderStartDatetime(Date orderStartDatetime) {
        this.orderStartDatetime = orderStartDatetime;
    }

    public Date getOrderStartDatetime() {
        return orderStartDatetime;
    }

    public void setOrderEndDatetime(Date orderEndDatetime) {
        this.orderEndDatetime = orderEndDatetime;
    }

    public Date getOrderEndDatetime() {
        return orderEndDatetime;
    }

    public void setExecutiveDeptCode(String executiveDeptCode) {
        this.executiveDeptCode = executiveDeptCode;
    }

    public String getExecutiveDeptCode() {
        return executiveDeptCode;
    }

    public void setExecutiveDeptName(String executiveDeptName) {
        this.executiveDeptName = executiveDeptName;
    }

    public String getExecutiveDeptName() {
        return executiveDeptName;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    public String getOrderType() {
        return orderType;
    }

    public void setOrderClassCode(String orderClassCode) {
        this.orderClassCode = orderClassCode;
    }

    public String getOrderClassCode() {
        return orderClassCode;
    }

    public void setOrderClassName(String orderClassName) {
        this.orderClassName = orderClassName;
    }

    public String getOrderClassName() {
        return orderClassName;
    }

    public void setOrderItemCode(String orderItemCode) {
        this.orderItemCode = orderItemCode;
    }

    public String getOrderItemCode() {
        return orderItemCode;
    }

    public void setOrderItemName(String orderItemName) {
        this.orderItemName = orderItemName;
    }

    public String getOrderItemName() {
        return orderItemName;
    }

    public void setOrderGroupNo(String orderGroupNo) {
        this.orderGroupNo = orderGroupNo;
    }

    public String getOrderGroupNo() {
        return orderGroupNo;
    }

    public void setDOSE(String DOSE) {
        this.DOSE = DOSE;
    }

    public String getDOSE() {
        return DOSE;
    }

    public void setDoseUnit(String doseUnit) {
        this.doseUnit = doseUnit;
    }

    public String getDoseUnit() {
        return doseUnit;
    }

    public void setFORM(String FORM) {
        this.FORM = FORM;
    }

    public String getFORM() {
        return FORM;
    }

    public void setSPEC(String SPEC) {
        this.SPEC = SPEC;
    }

    public String getSPEC() {
        return SPEC;
    }

    public void setFrequencyCode(String frequencyCode) {
        this.frequencyCode = frequencyCode;
    }

    public String getFrequencyCode() {
        return frequencyCode;
    }

    public void setFrequencyName(String frequencyName) {
        this.frequencyName = frequencyName;
    }

    public String getFrequencyName() {
        return frequencyName;
    }

    public void setAdministrationRoute(String administrationRoute) {
        this.administrationRoute = administrationRoute;
    }

    public String getAdministrationRoute() {
        return administrationRoute;
    }

    public void setLiquidConfiguration(String liquidConfiguration) {
        this.liquidConfiguration = liquidConfiguration;
    }

    public String getLiquidConfiguration() {
        return liquidConfiguration;
    }

    public void setInjectionType(String injectionType) {
        this.injectionType = injectionType;
    }

    public String getInjectionType() {
        return injectionType;
    }

    public void setDrugOrder(String drugOrder) {
        this.drugOrder = drugOrder;
    }

    public String getDrugOrder() {
        return drugOrder;
    }

    public void setDrugCompatibility(String drugCompatibility) {
        this.drugCompatibility = drugCompatibility;
    }

    public String getDrugCompatibility() {
        return drugCompatibility;
    }

    public void setInfusionDuration(String infusionDuration) {
        this.infusionDuration = infusionDuration;
    }

    public String getInfusionDuration() {
        return infusionDuration;
    }

    public void setNumOfOrder(String numOfOrder) {
        this.numOfOrder = numOfOrder;
    }

    public String getNumOfOrder() {
        return numOfOrder;
    }

    public void setNumOfOrderUnit(String numOfOrderUnit) {
        this.numOfOrderUnit = numOfOrderUnit;
    }

    public String getNumOfOrderUnit() {
        return numOfOrderUnit;
    }

    public void setHerbalNote(String herbalNote) {
        this.herbalNote = herbalNote;
    }

    public String getHerbalNote() {
        return herbalNote;
    }

    public void setOrderNote(String orderNote) {
        this.orderNote = orderNote;
    }

    public String getOrderNote() {
        return orderNote;
    }

    public void setDrugFlag(String drugFlag) {
        this.drugFlag = drugFlag;
    }

    public String getDrugFlag() {
        return drugFlag;
    }

    public void setMANUFAC(String MANUFAC) {
        this.MANUFAC = MANUFAC;
    }

    public String getMANUFAC() {
        return MANUFAC;
    }

    public void setTradeName(String tradeName) {
        this.tradeName = tradeName;
    }

    public String getTradeName() {
        return tradeName;
    }

    public void setExtendData1(String extendData1) {
        this.extendData1 = extendData1;
    }

    public String getExtendData1() {
        return extendData1;
    }

    public void setExtendData2(String extendData2) {
        this.extendData2 = extendData2;
    }

    public String getExtendData2() {
        return extendData2;
    }

    public void setStandardOrderDeptName(String standardOrderDeptName) {
        this.standardOrderDeptName = standardOrderDeptName;
    }

    public String getStandardOrderDeptName() {
        return standardOrderDeptName;
    }

    public void setStandardTechnicalTitle(String standardTechnicalTitle) {
        this.standardTechnicalTitle = standardTechnicalTitle;
    }

    public String getStandardTechnicalTitle() {
        return standardTechnicalTitle;
    }

    public void setStandardJobTitle(String standardJobTitle) {
        this.standardJobTitle = standardJobTitle;
    }

    public String getStandardJobTitle() {
        return standardJobTitle;
    }

    public void setStandardVisitDeptName(String standardVisitDeptName) {
        this.standardVisitDeptName = standardVisitDeptName;
    }

    public String getStandardVisitDeptName() {
        return standardVisitDeptName;
    }

    public void setStandardExecutiveDeptName(String standardExecutiveDeptName) {
        this.standardExecutiveDeptName = standardExecutiveDeptName;
    }

    public String getStandardExecutiveDeptName() {
        return standardExecutiveDeptName;
    }

    public void setStandardOrderType(String standardOrderType) {
        this.standardOrderType = standardOrderType;
    }

    public String getStandardOrderType() {
        return standardOrderType;
    }

    public void setStandardOrderClassName(String standardOrderClassName) {
        this.standardOrderClassName = standardOrderClassName;
    }

    public String getStandardOrderClassName() {
        return standardOrderClassName;
    }

    public void setStandardOrderTradeName(String standardOrderTradeName) {
        this.standardOrderTradeName = standardOrderTradeName;
    }

    public String getStandardOrderTradeName() {
        return standardOrderTradeName;
    }

    public void setStandardOrderGenericName(String standardOrderGenericName) {
        this.standardOrderGenericName = standardOrderGenericName;
    }

    public String getStandardOrderGenericName() {
        return standardOrderGenericName;
    }

    public void setStandardOrderActiveIngredient(String standardOrderActiveIngredient) {
        this.standardOrderActiveIngredient = standardOrderActiveIngredient;
    }

    public String getStandardOrderActiveIngredient() {
        return standardOrderActiveIngredient;
    }

    public void setStandardDoseUnit(String standardDoseUnit) {
        this.standardDoseUnit = standardDoseUnit;
    }

    public String getStandardDoseUnit() {
        return standardDoseUnit;
    }

    public void setStandardForm(String standardForm) {
        this.standardForm = standardForm;
    }

    public String getStandardForm() {
        return standardForm;
    }

    public void setStandardSpec(String standardSpec) {
        this.standardSpec = standardSpec;
    }

    public String getStandardSpec() {
        return standardSpec;
    }

    public void setStandardFrequencyName(String standardFrequencyName) {
        this.standardFrequencyName = standardFrequencyName;
    }

    public String getStandardFrequencyName() {
        return standardFrequencyName;
    }

    public void setStandardAdministrationRoute(String standardAdministrationRoute) {
        this.standardAdministrationRoute = standardAdministrationRoute;
    }

    public String getStandardAdministrationRoute() {
        return standardAdministrationRoute;
    }

    public void setStandardInjectionType(String standardInjectionType) {
        this.standardInjectionType = standardInjectionType;
    }

    public String getStandardInjectionType() {
        return standardInjectionType;
    }

    public void setStandardNumOfOrderUnit(String standardNumOfOrderUnit) {
        this.standardNumOfOrderUnit = standardNumOfOrderUnit;
    }

    public String getStandardNumOfOrderUnit() {
        return standardNumOfOrderUnit;
    }

    public void setStandardManufac(String standardManufac) {
        this.standardManufac = standardManufac;
    }

    public String getStandardManufac() {
        return standardManufac;
    }

    public void setStandardTradeName(String standardTradeName) {
        this.standardTradeName = standardTradeName;
    }

    public String getStandardTradeName() {
        return standardTradeName;
    }

    public void setJsonOrderDeptName(String jsonOrderDeptName) {
        this.jsonOrderDeptName = jsonOrderDeptName;
    }

    public String getJsonOrderDeptName() {
        return jsonOrderDeptName;
    }

    public void setJsonTechnicalTitle(String jsonTechnicalTitle) {
        this.jsonTechnicalTitle = jsonTechnicalTitle;
    }

    public String getJsonTechnicalTitle() {
        return jsonTechnicalTitle;
    }

    public void setJsonJobTitle(String jsonJobTitle) {
        this.jsonJobTitle = jsonJobTitle;
    }

    public String getJsonJobTitle() {
        return jsonJobTitle;
    }

    public void setJsonVisitDeptName(String jsonVisitDeptName) {
        this.jsonVisitDeptName = jsonVisitDeptName;
    }

    public String getJsonVisitDeptName() {
        return jsonVisitDeptName;
    }

    public void setJsonExecutiveDeptName(String jsonExecutiveDeptName) {
        this.jsonExecutiveDeptName = jsonExecutiveDeptName;
    }

    public String getJsonExecutiveDeptName() {
        return jsonExecutiveDeptName;
    }

    public void setJsonOrderType(String jsonOrderType) {
        this.jsonOrderType = jsonOrderType;
    }

    public String getJsonOrderType() {
        return jsonOrderType;
    }

    public void setJsonOrderClassName(String jsonOrderClassName) {
        this.jsonOrderClassName = jsonOrderClassName;
    }

    public String getJsonOrderClassName() {
        return jsonOrderClassName;
    }

    public void setJsonOrderTradeName(String jsonOrderTradeName) {
        this.jsonOrderTradeName = jsonOrderTradeName;
    }

    public String getJsonOrderTradeName() {
        return jsonOrderTradeName;
    }

    public void setJsonOrderGenericName(String jsonOrderGenericName) {
        this.jsonOrderGenericName = jsonOrderGenericName;
    }

    public String getJsonOrderGenericName() {
        return jsonOrderGenericName;
    }

    public void setJsonOrderActiveIngredient(String jsonOrderActiveIngredient) {
        this.jsonOrderActiveIngredient = jsonOrderActiveIngredient;
    }

    public String getJsonOrderActiveIngredient() {
        return jsonOrderActiveIngredient;
    }

    public void setJsonDoseUnit(String jsonDoseUnit) {
        this.jsonDoseUnit = jsonDoseUnit;
    }

    public String getJsonDoseUnit() {
        return jsonDoseUnit;
    }

    public void setJsonForm(String jsonForm) {
        this.jsonForm = jsonForm;
    }

    public String getJsonForm() {
        return jsonForm;
    }

    public void setJsonSpec(String jsonSpec) {
        this.jsonSpec = jsonSpec;
    }

    public String getJsonSpec() {
        return jsonSpec;
    }

    public void setJsonFrequencyName(String jsonFrequencyName) {
        this.jsonFrequencyName = jsonFrequencyName;
    }

    public String getJsonFrequencyName() {
        return jsonFrequencyName;
    }

    public void setJsonAdministrationRoute(String jsonAdministrationRoute) {
        this.jsonAdministrationRoute = jsonAdministrationRoute;
    }

    public String getJsonAdministrationRoute() {
        return jsonAdministrationRoute;
    }

    public void setJsonInjectionType(String jsonInjectionType) {
        this.jsonInjectionType = jsonInjectionType;
    }

    public String getJsonInjectionType() {
        return jsonInjectionType;
    }

    public void setJsonNumOfOrderUnit(String jsonNumOfOrderUnit) {
        this.jsonNumOfOrderUnit = jsonNumOfOrderUnit;
    }

    public String getJsonNumOfOrderUnit() {
        return jsonNumOfOrderUnit;
    }

    public void setJsonManufac(String jsonManufac) {
        this.jsonManufac = jsonManufac;
    }

    public String getJsonManufac() {
        return jsonManufac;
    }

    public void setJsonTradeName(String jsonTradeName) {
        this.jsonTradeName = jsonTradeName;
    }

    public String getJsonTradeName() {
        return jsonTradeName;
    }

    public void setYyId(String yyId) {
        this.yyId = yyId;
    }

    public String getYyId() {
        return yyId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("behospOrderId", getBehospOrderId())
                .append("patientId", getPatientId())
                .append("visitSn", getVisitSn())
                .append("medicalRecordNo", getMedicalRecordNo())
                .append("inpatientNo", getInpatientNo())
                .append("hospitalizationTimes", getHospitalizationTimes())
                .append("orderSn", getOrderSn())
                .append("requestNo", getRequestNo())
                .append("orderGivenTime", getOrderGivenTime())
                .append("orderConfirmTime", getOrderConfirmTime())
                .append("orderDeptCode", getOrderDeptCode())
                .append("orderDeptName", getOrderDeptName())
                .append("orderDoctorNo", getOrderDoctorNo())
                .append("technicalTitle", getTechnicalTitle())
                .append("jobTitle", getJobTitle())
                .append("visitDeptCode", getVisitDeptCode())
                .append("visitDeptName", getVisitDeptName())
                .append("orderStartDatetime", getOrderStartDatetime())
                .append("orderEndDatetime", getOrderEndDatetime())
                .append("executiveDeptCode", getExecutiveDeptCode())
                .append("executiveDeptName", getExecutiveDeptName())
                .append("orderType", getOrderType())
                .append("orderClassCode", getOrderClassCode())
                .append("orderClassName", getOrderClassName())
                .append("orderItemCode", getOrderItemCode())
                .append("orderItemName", getOrderItemName())
                .append("orderGroupNo", getOrderGroupNo())
                .append("DOSE", getDOSE())
                .append("doseUnit", getDoseUnit())
                .append("FORM", getFORM())
                .append("SPEC", getSPEC())
                .append("frequencyCode", getFrequencyCode())
                .append("frequencyName", getFrequencyName())
                .append("administrationRoute", getAdministrationRoute())
                .append("liquidConfiguration", getLiquidConfiguration())
                .append("injectionType", getInjectionType())
                .append("drugOrder", getDrugOrder())
                .append("drugCompatibility", getDrugCompatibility())
                .append("infusionDuration", getInfusionDuration())
                .append("numOfOrder", getNumOfOrder())
                .append("numOfOrderUnit", getNumOfOrderUnit())
                .append("herbalNote", getHerbalNote())
                .append("orderNote", getOrderNote())
                .append("drugFlag", getDrugFlag())
                .append("MANUFAC", getMANUFAC())
                .append("tradeName", getTradeName())
                .append("extendData1", getExtendData1())
                .append("extendData2", getExtendData2())
                .append("statusCd", getStatusCd())
                .append("standardOrderDeptName", getStandardOrderDeptName())
                .append("standardTechnicalTitle", getStandardTechnicalTitle())
                .append("standardJobTitle", getStandardJobTitle())
                .append("standardVisitDeptName", getStandardVisitDeptName())
                .append("standardExecutiveDeptName", getStandardExecutiveDeptName())
                .append("standardOrderType", getStandardOrderType())
                .append("standardOrderClassName", getStandardOrderClassName())
                .append("standardOrderTradeName", getStandardOrderTradeName())
                .append("standardOrderGenericName", getStandardOrderGenericName())
                .append("standardOrderActiveIngredient", getStandardOrderActiveIngredient())
                .append("standardDoseUnit", getStandardDoseUnit())
                .append("standardForm", getStandardForm())
                .append("standardSpec", getStandardSpec())
                .append("standardFrequencyName", getStandardFrequencyName())
                .append("standardAdministrationRoute", getStandardAdministrationRoute())
                .append("standardInjectionType", getStandardInjectionType())
                .append("standardNumOfOrderUnit", getStandardNumOfOrderUnit())
                .append("standardManufac", getStandardManufac())
                .append("standardTradeName", getStandardTradeName())
                .append("jsonOrderDeptName", getJsonOrderDeptName())
                .append("jsonTechnicalTitle", getJsonTechnicalTitle())
                .append("jsonJobTitle", getJsonJobTitle())
                .append("jsonVisitDeptName", getJsonVisitDeptName())
                .append("jsonExecutiveDeptName", getJsonExecutiveDeptName())
                .append("jsonOrderType", getJsonOrderType())
                .append("jsonOrderClassName", getJsonOrderClassName())
                .append("jsonOrderTradeName", getJsonOrderTradeName())
                .append("jsonOrderGenericName", getJsonOrderGenericName())
                .append("jsonOrderActiveIngredient", getJsonOrderActiveIngredient())
                .append("jsonDoseUnit", getJsonDoseUnit())
                .append("jsonForm", getJsonForm())
                .append("jsonSpec", getJsonSpec())
                .append("jsonFrequencyName", getJsonFrequencyName())
                .append("jsonAdministrationRoute", getJsonAdministrationRoute())
                .append("jsonInjectionType", getJsonInjectionType())
                .append("jsonNumOfOrderUnit", getJsonNumOfOrderUnit())
                .append("jsonManufac", getJsonManufac())
                .append("jsonTradeName", getJsonTradeName())
                .append("yyId", getYyId())
                .append("updateTime", getUpdateTime())
                .append("createTime", getCreateTime())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}
