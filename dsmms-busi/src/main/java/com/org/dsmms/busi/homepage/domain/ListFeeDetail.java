package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 费用明细详细对象 list_fee_detail
 * 
 * @author Captain
 * @date 2023-09-21
 */
public class ListFeeDetail extends BaseEntity
{
    /** 记录主键 */
    private Long listFeeDetailId;

    /** 就诊流水号 */
    private String admissionNo;

    /** 参保人编码 */
    private String patientId;

    /** 患者就诊唯一标识 */
    private String visitSn;

    /** 病案号 */
    private String medicalRecordNo;

    /** 住院号 */
    private String inpatientNo;

    /** 医嘱流水号 */
    private String orderSn;

    /** 医嘱类别 */
    private String orderType;

    /** 交易类别代码 */
    private String transactionTypeCode;

    /** 交易类别名称 */
    private String transactionTypeName;

    /** 结算日期 */
    private Date billdate;

    /** 交易流水号（就诊流水号） */
    private String pid;

    /** 产品类型（0：药品，1：项目） */
    private String ptype;

    /** 费用类型名称 */
    private String feetype;

    /** 服务日期 */
    private Date itemDate;

    /** 医嘱序号，该条费用关联的医嘱Y_ID，无关联的不填 */
    private String yzxh;

    /** 费用序号 */
    private String xh;

    /** 1 是病组结算的费用， 0非病组结算费用（代收） */
    private String bzjs;

    /** 社保三大目录统一编码 */
    private String threeCategoriesItemCode;

    /** 社保三大目录名称 */
    private String threeCategoriesItemName;

    /** 三大目录类别 */
    private String threeCategoriesItemType;

    /** 医疗机构三大目录编码 */
    private String threeCategoriesHospitalCode;

    /** 医疗机构三大目录名称 */
    private String threeCategoriesHospitalName;

    /** 术语类型 */
    private String terminologyType;

    /** 术语编码 */
    private String terminologyCode;

    /** 术语名称 */
    private String terminologyName;

    /** 医保费用分类 */
    private String medicalInsuranceType;

    /** 项目ID */
    private String itemId;

    /** 项目名称 */
    private String itemName;

    /** 项目类型ID（如A、B） */
    private String itemTypeId;

    /** 项目类型名称（如：手术费、西药费、检查费···） */
    private String itemTypeName;

    /** 规格：有值的项目必传，没值的项目传空字符串 */
    private String gg;

    /** 单价 */
    private BigDecimal price;

    /** 数量 */
    private Integer numbers;

    /** 单位 ：有值的项目必传，没值的项目传空字符串 */
    private String dw;

    /** 药品剂量单位 药品项目必填 */
    private String doseUnit;

    /** 剂型 药品项目必填 */
    private String dosageForm;

    /** 总费用 */
    private BigDecimal costs;

    /** 自费费用 */
    private BigDecimal itemOwnpayAmt;

    /** 超限自费金额 */
    private BigDecimal itemOwnpayUltralimitAmt;

    /** 甲类费用 */
    private BigDecimal itemClaaAmt;

    /** 乙类费用 */
    private BigDecimal itemClabAmt;

    /** 其他费用 */
    private BigDecimal itemOthAmt;

    /** 单病种代码 */
    private String sindiseCodeCode;

    /** 单病种代码名称 */
    private String sindiseCodeName;

    /** 日间手术代码 */
    private String daysrgCodeCode;

    /** 日间手术代码名称 */
    private String daysrgCodeName;

    /** 医生编码 */
    private String physicianId;

    /** 医生名称 */
    private String physicianName;

    /** 开单科室名称 */
    private String kdksmc;

    /** 开单科室代码 */
    private String kdksdm;

    /** 执行科室代码 */
    private String ksdm;

    /** 执行科室名称 */
    private String ksmc;

    /** 院内费用项目名称: 仅当无法提供XMMC字段且提供费用分类映射字典时返回 */
    private String ynxmmc;

    /** 退费序号,  与被退费记录的UNIQ_FIELD关联, 非退费记录不填 */
    private String tfxh;

    /** 医保费用代码 */
    private String ybdm;

    /** 交易类别名称 */
    private String standardTransactionTypeName;

    /** 收费项目类型名称 */
    private String standardItemTypeName;

    /** 收费项目单位 */
    private String standardItemUnit;

    /** 医嘱类别 */
    private String standardOrderType;

    /** 交易类别名称 */
    private String jsonTransactionTypeName;

    /** 收费项目类型名称 */
    private String jsonItemTypeName;

    /** 收费项目单位 */
    private String jsonItemUnit;

    /** 医嘱类别 */
    private String jsonOrderType;

    /** 外部标识字段 */
    private String yyId;

    public void setListFeeDetailId(Long listFeeDetailId) 
    {
        this.listFeeDetailId = listFeeDetailId;
    }

    public Long getListFeeDetailId() 
    {
        return listFeeDetailId;
    }
    public void setAdmissionNo(String admissionNo) 
    {
        this.admissionNo = admissionNo;
    }

    public String getAdmissionNo() 
    {
        return admissionNo;
    }
    public void setPatientId(String patientId) 
    {
        this.patientId = patientId;
    }

    public String getPatientId() 
    {
        return patientId;
    }
    public void setVisitSn(String visitSn) 
    {
        this.visitSn = visitSn;
    }

    public String getVisitSn() 
    {
        return visitSn;
    }
    public void setMedicalRecordNo(String medicalRecordNo) 
    {
        this.medicalRecordNo = medicalRecordNo;
    }

    public String getMedicalRecordNo() 
    {
        return medicalRecordNo;
    }
    public void setInpatientNo(String inpatientNo) 
    {
        this.inpatientNo = inpatientNo;
    }

    public String getInpatientNo() 
    {
        return inpatientNo;
    }
    public void setOrderSn(String orderSn) 
    {
        this.orderSn = orderSn;
    }

    public String getOrderSn() 
    {
        return orderSn;
    }
    public void setOrderType(String orderType) 
    {
        this.orderType = orderType;
    }

    public String getOrderType() 
    {
        return orderType;
    }
    public void setTransactionTypeCode(String transactionTypeCode) 
    {
        this.transactionTypeCode = transactionTypeCode;
    }

    public String getTransactionTypeCode() 
    {
        return transactionTypeCode;
    }
    public void setTransactionTypeName(String transactionTypeName) 
    {
        this.transactionTypeName = transactionTypeName;
    }

    public String getTransactionTypeName() 
    {
        return transactionTypeName;
    }
    public void setBilldate(Date billdate) 
    {
        this.billdate = billdate;
    }

    public Date getBilldate() 
    {
        return billdate;
    }
    public void setPid(String pid) 
    {
        this.pid = pid;
    }

    public String getPid() 
    {
        return pid;
    }
    public void setPtype(String ptype) 
    {
        this.ptype = ptype;
    }

    public String getPtype() 
    {
        return ptype;
    }
    public void setFeetype(String feetype) 
    {
        this.feetype = feetype;
    }

    public String getFeetype() 
    {
        return feetype;
    }
    public void setItemDate(Date itemDate) 
    {
        this.itemDate = itemDate;
    }

    public Date getItemDate() 
    {
        return itemDate;
    }
    public void setYzxh(String yzxh) 
    {
        this.yzxh = yzxh;
    }

    public String getYzxh() 
    {
        return yzxh;
    }
    public void setXh(String xh) 
    {
        this.xh = xh;
    }

    public String getXh() 
    {
        return xh;
    }
    public void setBzjs(String bzjs) 
    {
        this.bzjs = bzjs;
    }

    public String getBzjs() 
    {
        return bzjs;
    }
    public void setThreeCategoriesItemCode(String threeCategoriesItemCode) 
    {
        this.threeCategoriesItemCode = threeCategoriesItemCode;
    }

    public String getThreeCategoriesItemCode() 
    {
        return threeCategoriesItemCode;
    }
    public void setThreeCategoriesItemName(String threeCategoriesItemName) 
    {
        this.threeCategoriesItemName = threeCategoriesItemName;
    }

    public String getThreeCategoriesItemName() 
    {
        return threeCategoriesItemName;
    }
    public void setThreeCategoriesItemType(String threeCategoriesItemType) 
    {
        this.threeCategoriesItemType = threeCategoriesItemType;
    }

    public String getThreeCategoriesItemType() 
    {
        return threeCategoriesItemType;
    }
    public void setThreeCategoriesHospitalCode(String threeCategoriesHospitalCode) 
    {
        this.threeCategoriesHospitalCode = threeCategoriesHospitalCode;
    }

    public String getThreeCategoriesHospitalCode() 
    {
        return threeCategoriesHospitalCode;
    }
    public void setThreeCategoriesHospitalName(String threeCategoriesHospitalName) 
    {
        this.threeCategoriesHospitalName = threeCategoriesHospitalName;
    }

    public String getThreeCategoriesHospitalName() 
    {
        return threeCategoriesHospitalName;
    }
    public void setTerminologyType(String terminologyType) 
    {
        this.terminologyType = terminologyType;
    }

    public String getTerminologyType() 
    {
        return terminologyType;
    }
    public void setTerminologyCode(String terminologyCode) 
    {
        this.terminologyCode = terminologyCode;
    }

    public String getTerminologyCode() 
    {
        return terminologyCode;
    }
    public void setTerminologyName(String terminologyName) 
    {
        this.terminologyName = terminologyName;
    }

    public String getTerminologyName() 
    {
        return terminologyName;
    }
    public void setMedicalInsuranceType(String medicalInsuranceType) 
    {
        this.medicalInsuranceType = medicalInsuranceType;
    }

    public String getMedicalInsuranceType() 
    {
        return medicalInsuranceType;
    }
    public void setItemId(String itemId) 
    {
        this.itemId = itemId;
    }

    public String getItemId() 
    {
        return itemId;
    }
    public void setItemName(String itemName) 
    {
        this.itemName = itemName;
    }

    public String getItemName() 
    {
        return itemName;
    }
    public void setItemTypeId(String itemTypeId) 
    {
        this.itemTypeId = itemTypeId;
    }

    public String getItemTypeId() 
    {
        return itemTypeId;
    }
    public void setItemTypeName(String itemTypeName) 
    {
        this.itemTypeName = itemTypeName;
    }

    public String getItemTypeName() 
    {
        return itemTypeName;
    }
    public void setGg(String gg) 
    {
        this.gg = gg;
    }

    public String getGg() 
    {
        return gg;
    }
    public void setPrice(BigDecimal price) 
    {
        this.price = price;
    }

    public BigDecimal getPrice() 
    {
        return price;
    }
    public void setNumbers(Integer numbers) 
    {
        this.numbers = numbers;
    }

    public Integer getNumbers() 
    {
        return numbers;
    }
    public void setDw(String dw) 
    {
        this.dw = dw;
    }

    public String getDw() 
    {
        return dw;
    }
    public void setDoseUnit(String doseUnit) 
    {
        this.doseUnit = doseUnit;
    }

    public String getDoseUnit() 
    {
        return doseUnit;
    }
    public void setDosageForm(String dosageForm) 
    {
        this.dosageForm = dosageForm;
    }

    public String getDosageForm() 
    {
        return dosageForm;
    }
    public void setCosts(BigDecimal costs) 
    {
        this.costs = costs;
    }

    public BigDecimal getCosts() 
    {
        return costs;
    }
    public void setItemOwnpayAmt(BigDecimal itemOwnpayAmt) 
    {
        this.itemOwnpayAmt = itemOwnpayAmt;
    }

    public BigDecimal getItemOwnpayAmt() 
    {
        return itemOwnpayAmt;
    }
    public void setItemOwnpayUltralimitAmt(BigDecimal itemOwnpayUltralimitAmt) 
    {
        this.itemOwnpayUltralimitAmt = itemOwnpayUltralimitAmt;
    }

    public BigDecimal getItemOwnpayUltralimitAmt() 
    {
        return itemOwnpayUltralimitAmt;
    }
    public void setItemClaaAmt(BigDecimal itemClaaAmt) 
    {
        this.itemClaaAmt = itemClaaAmt;
    }

    public BigDecimal getItemClaaAmt() 
    {
        return itemClaaAmt;
    }
    public void setItemClabAmt(BigDecimal itemClabAmt) 
    {
        this.itemClabAmt = itemClabAmt;
    }

    public BigDecimal getItemClabAmt() 
    {
        return itemClabAmt;
    }
    public void setItemOthAmt(BigDecimal itemOthAmt) 
    {
        this.itemOthAmt = itemOthAmt;
    }

    public BigDecimal getItemOthAmt() 
    {
        return itemOthAmt;
    }
    public void setSindiseCodeCode(String sindiseCodeCode) 
    {
        this.sindiseCodeCode = sindiseCodeCode;
    }

    public String getSindiseCodeCode() 
    {
        return sindiseCodeCode;
    }
    public void setSindiseCodeName(String sindiseCodeName) 
    {
        this.sindiseCodeName = sindiseCodeName;
    }

    public String getSindiseCodeName() 
    {
        return sindiseCodeName;
    }
    public void setDaysrgCodeCode(String daysrgCodeCode) 
    {
        this.daysrgCodeCode = daysrgCodeCode;
    }

    public String getDaysrgCodeCode() 
    {
        return daysrgCodeCode;
    }
    public void setDaysrgCodeName(String daysrgCodeName) 
    {
        this.daysrgCodeName = daysrgCodeName;
    }

    public String getDaysrgCodeName() 
    {
        return daysrgCodeName;
    }
    public void setPhysicianId(String physicianId) 
    {
        this.physicianId = physicianId;
    }

    public String getPhysicianId() 
    {
        return physicianId;
    }
    public void setPhysicianName(String physicianName) 
    {
        this.physicianName = physicianName;
    }

    public String getPhysicianName() 
    {
        return physicianName;
    }
    public void setKdksmc(String kdksmc) 
    {
        this.kdksmc = kdksmc;
    }

    public String getKdksmc() 
    {
        return kdksmc;
    }
    public void setKdksdm(String kdksdm) 
    {
        this.kdksdm = kdksdm;
    }

    public String getKdksdm() 
    {
        return kdksdm;
    }
    public void setKsdm(String ksdm) 
    {
        this.ksdm = ksdm;
    }

    public String getKsdm() 
    {
        return ksdm;
    }
    public void setKsmc(String ksmc) 
    {
        this.ksmc = ksmc;
    }

    public String getKsmc() 
    {
        return ksmc;
    }
    public void setYnxmmc(String ynxmmc) 
    {
        this.ynxmmc = ynxmmc;
    }

    public String getYnxmmc() 
    {
        return ynxmmc;
    }
    public void setTfxh(String tfxh) 
    {
        this.tfxh = tfxh;
    }

    public String getTfxh() 
    {
        return tfxh;
    }
    public void setYbdm(String ybdm) 
    {
        this.ybdm = ybdm;
    }

    public String getYbdm() 
    {
        return ybdm;
    }
    public void setStandardTransactionTypeName(String standardTransactionTypeName) 
    {
        this.standardTransactionTypeName = standardTransactionTypeName;
    }

    public String getStandardTransactionTypeName() 
    {
        return standardTransactionTypeName;
    }
    public void setStandardItemTypeName(String standardItemTypeName) 
    {
        this.standardItemTypeName = standardItemTypeName;
    }

    public String getStandardItemTypeName() 
    {
        return standardItemTypeName;
    }
    public void setStandardItemUnit(String standardItemUnit) 
    {
        this.standardItemUnit = standardItemUnit;
    }

    public String getStandardItemUnit() 
    {
        return standardItemUnit;
    }
    public void setStandardOrderType(String standardOrderType) 
    {
        this.standardOrderType = standardOrderType;
    }

    public String getStandardOrderType() 
    {
        return standardOrderType;
    }
    public void setJsonTransactionTypeName(String jsonTransactionTypeName) 
    {
        this.jsonTransactionTypeName = jsonTransactionTypeName;
    }

    public String getJsonTransactionTypeName() 
    {
        return jsonTransactionTypeName;
    }
    public void setJsonItemTypeName(String jsonItemTypeName) 
    {
        this.jsonItemTypeName = jsonItemTypeName;
    }

    public String getJsonItemTypeName() 
    {
        return jsonItemTypeName;
    }
    public void setJsonItemUnit(String jsonItemUnit) 
    {
        this.jsonItemUnit = jsonItemUnit;
    }

    public String getJsonItemUnit() 
    {
        return jsonItemUnit;
    }
    public void setJsonOrderType(String jsonOrderType) 
    {
        this.jsonOrderType = jsonOrderType;
    }

    public String getJsonOrderType() 
    {
        return jsonOrderType;
    }
    public void setYyId(String yyId) 
    {
        this.yyId = yyId;
    }

    public String getYyId() 
    {
        return yyId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("listFeeDetailId", getListFeeDetailId()).append("admissionNo", getAdmissionNo())
            .append("patientId", getPatientId()).append("visitSn", getVisitSn())
            .append("medicalRecordNo", getMedicalRecordNo()).append("inpatientNo", getInpatientNo())
            .append("orderSn", getOrderSn()).append("orderType", getOrderType())
            .append("transactionTypeCode", getTransactionTypeCode()).append("transactionTypeName", getTransactionTypeName())
            .append("billdate", getBilldate()).append("pid", getPid())
            .append("ptype", getPtype()).append("feetype", getFeetype())
            .append("itemDate", getItemDate()).append("yzxh", getYzxh())
            .append("xh", getXh()).append("bzjs", getBzjs()).append("threeCategoriesItemCode", getThreeCategoriesItemCode())
            .append("threeCategoriesItemName", getThreeCategoriesItemName()).append("threeCategoriesItemType", getThreeCategoriesItemType())
            .append("threeCategoriesHospitalCode", getThreeCategoriesHospitalCode()).append("threeCategoriesHospitalName", getThreeCategoriesHospitalName())
            .append("terminologyType", getTerminologyType()).append("terminologyCode", getTerminologyCode())
            .append("terminologyName", getTerminologyName()).append("medicalInsuranceType", getMedicalInsuranceType())
            .append("itemId", getItemId()).append("itemName", getItemName()).append("itemTypeId", getItemTypeId()).append("itemTypeName", getItemTypeName())
            .append("gg", getGg()).append("price", getPrice()).append("numbers", getNumbers()).append("dw", getDw()).append("doseUnit", getDoseUnit())
            .append("dosageForm", getDosageForm()).append("costs", getCosts()).append("itemOwnpayAmt", getItemOwnpayAmt())
            .append("itemOwnpayUltralimitAmt", getItemOwnpayUltralimitAmt()).append("itemClaaAmt", getItemClaaAmt()).append("itemClabAmt", getItemClabAmt())
            .append("itemOthAmt", getItemOthAmt()).append("sindiseCodeCode", getSindiseCodeCode()).append("sindiseCodeName", getSindiseCodeName()).append("daysrgCodeCode", getDaysrgCodeCode())
            .append("daysrgCodeName", getDaysrgCodeName()).append("physicianId", getPhysicianId())
            .append("physicianName", getPhysicianName()).append("kdksmc", getKdksmc()).append("kdksdm", getKdksdm())
            .append("ksdm", getKsdm()).append("ksmc", getKsmc())
            .append("ynxmmc", getYnxmmc()).append("tfxh", getTfxh())
            .append("ybdm", getYbdm()).append("standardTransactionTypeName", getStandardTransactionTypeName())
            .append("standardItemTypeName", getStandardItemTypeName()).append("standardItemUnit", getStandardItemUnit()).append("standardOrderType", getStandardOrderType())
            .append("jsonTransactionTypeName", getJsonTransactionTypeName()).append("jsonItemTypeName", getJsonItemTypeName())
            .append("jsonItemUnit", getJsonItemUnit()).append("jsonOrderType", getJsonOrderType())
            .append("yyId", getYyId()).append("statusCd", getStatusCd())
            .append("createDate", getCreateDate()).append("updateDate", getUpdateDate())
            .append("createStaff", getCreateStaff()).append("updateStaff", getUpdateStaff()).toString();
    }
}
