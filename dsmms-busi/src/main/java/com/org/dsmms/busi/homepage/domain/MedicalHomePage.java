package com.org.dsmms.busi.homepage.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.org.dsmms.busi.dip.domain.HomePageDipLotInfo;
import com.org.dsmms.busi.drg.domain.HomePageDrgLotInfo;
import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 病案首页加结算主单信息对象 medical_home_page
 *
 * @author Captain
 * @date 2023-01-05
 */
@ApiModel("病案首页加结算主单信息对象")
public class MedicalHomePage extends BaseEntity {
    /**
     * 记录主键
     */
    private Long medicalHomePageId;

    /**
     * 数据状态
     */
    @ApiModelProperty("数据状态")
    private Integer statusCd;

    /**
     * 就诊流水号
     */
    @ApiModelProperty("就诊流水号")
    private String admissionNo;

    /**
     * 病案号（建病人主索引，一个患者一个）
     */
    @ApiModelProperty("病案号（建病人主索引，一个患者一个）")
    private String medicalRecordId;

    /**
     * 住院号
     */
    @ApiModelProperty("住院号")
    private String hospitalizedNo;

    /**
     * 医院编号
     */
    @ApiModelProperty("医院编号")
    private String hospitalId;

    /**
     * 医院名称
     */
    @ApiModelProperty("医院名称")
    private String hospitalName;

    /**
     * 医院级别（1、2、3）
     */
    @ApiModelProperty("医院级别（1、2、3）")
    private String hospitalLevel;

    /**
     * 出入院状态（0：在院 1：出院）
     */
    @ApiModelProperty("出入院状态（0：在院 1：出院）")
    private String isDischarge;

    /**
     * 参保人编码
     */
    @ApiModelProperty("参保人编码")
    private String patientId;

    /**
     * 参保人身份证号
     */
    @ApiModelProperty("参保人身份证号")
    private String patientIdno;

    /**
     * 参保人名称
     */
    @ApiModelProperty("参保人名称")
    private String patientName;

    /**
     * 性别（0：女，1：男,2：其他）
     */
    @ApiModelProperty("性别（0：女，1：男,2：其他）")
    private String patientGender;

    /**
     * 出生日期
     */
    @ApiModelProperty("出生日期")
    private Date patientBirthday;

    /**
     * 患者身份（医保身份名称：0自费，1医保）
     */
    @ApiModelProperty("患者身份（医保身份名称：0自费，1医保）")
    private String patienIdentity;

    /**
     * 血型(首位代码)
     */
    @ApiModelProperty("血型(首位代码)")
    private String bloodTypeS;

    /**
     * 血型(末位代码)
     */
    @ApiModelProperty("血型(末位代码)")
    private String bloodTypeE;

    /**
     * 身高（CM）
     */
    @ApiModelProperty("身高（CM）")
    private Long HEIGHT;

    /**
     * 体重（KG）
     */
    @ApiModelProperty("体重（KG）")
    private Long WEIGHT;

    /**
     * 婚姻史
     */
    @ApiModelProperty("婚姻史")
    private String MARRIAGE;

    /**
     * 新生儿出生日期
     */
    @ApiModelProperty("新生儿出生日期")
    private Date newbornDate;

    /**
     * 新生儿出生体重（G）
     */
    @ApiModelProperty("新生儿出生体重（G）")
    private Long newbornWeight;

    /**
     * 新生儿当前体重（G）
     */
    @ApiModelProperty("新生儿当前体重（G）")
    private Long newbornCurrentWeight;

    /**
     * 是否药物过敏
     */
    @ApiModelProperty("是否药物过敏")
    private String isDrugAllergy;

    /**
     * 过敏药物编码
     */
    @ApiModelProperty("过敏药物编码")
    private String allergyDrugCode;

    /**
     * 过敏药物名称
     */
    @ApiModelProperty("过敏药物名称")
    private String allergyDrugName;

    /**
     * 是否怀孕
     */
    @ApiModelProperty("是否怀孕")
    private String patientPregnant;

    /**
     * 是否哺乳期
     */
    @ApiModelProperty("是否哺乳期")
    private String patientLactating;

    /**
     * 就诊时间
     */
    @ApiModelProperty("就诊时间")
    private Date firstDate;

    /**
     * 门诊慢特病诊断科别编码
     */
    @ApiModelProperty("门诊慢特病诊断科别编码")
    private String opspDiagCatyCode;

    /**
     * 门诊慢特病诊断科别名称
     */
    @ApiModelProperty("门诊慢特病诊断科别名称")
    private String opspDiagCatyName;

    /**
     * 门诊慢特病就诊日期
     */
    @ApiModelProperty("门诊慢特病就诊日期")
    private Date opspMdtrtTime;

    /**
     * 入院床位号
     */
    @ApiModelProperty("入院床位号")
    private String inBedNo;

    /**
     * 出院床位号
     */
    @ApiModelProperty("出院床位号")
    private String outBedNo;

    /**
     * 入院科室编码
     */
    @ApiModelProperty("入院科室编码")
    private String imdeptCode;

    /**
     * 入院科室名称
     */
    @ApiModelProperty("入院科室名称")
    private String imdeptName;

    /**
     * 转科科室编码
     */
    @ApiModelProperty("转科科室编码")
    private String transferdeptCode;

    /**
     * 转科科室名称
     */
    @ApiModelProperty("转科科室名称")
    private String transferdeptName;

    /**
     * 出院科室编码
     */
    @ApiModelProperty("出院科室编码")
    private String deptCode;

    /**
     * 出院科室名称
     */
    @ApiModelProperty("出院科室名称")
    private String deptName;

    /**
     * 主诊组编码
     */
    @ApiModelProperty("主诊组编码")
    private String doctorGroupCode;

    /**
     * 主诊组名称
     */
    @ApiModelProperty("主诊组名称")
    private String doctorGroupName;

    /**
     * 责任医生编码（经治医生）
     */
    @ApiModelProperty("责任医生编码（经治医生）")
    private String doctorCode;

    /**
     * 责任医生名称
     */
    @ApiModelProperty("责任医生名称")
    private String doctorName;

    /**
     * 责任护士代码
     */
    @ApiModelProperty("责任护士代码")
    private String respNursCode;

    /**
     * 责任护士姓名
     */
    @ApiModelProperty("责任护士姓名")
    private String respNursName;

    /**
     * 住院时长
     */
    @ApiModelProperty("住院时长")
    private Integer hospitalTime;

    /**
     * 离院方式
     */
    @ApiModelProperty("离院方式")
    private String leaveHospitalType;

    /**
     * 已上传时间
     */
    @ApiModelProperty("已上传时间")
    private Date isUploadDate;

    /**
     * 入院诊断编码
     */
    @ApiModelProperty("入院诊断编码")
    private String admissionDiseaseId;

    /**
     * 入院诊断名称
     */
    @ApiModelProperty("入院诊断名称")
    private String admissionDiseaseName;

    /**
     * 入院时间
     */
    @ApiModelProperty("入院时间")
    private Date admissionDate;

    /**
     * 出院诊断编码（在院为主要诊断）
     */
    @ApiModelProperty("出院诊断编码（在院为主要诊断）")
    private String dischargeDiseaseId;

    /**
     * 出院诊断名称（在院为主要诊断）
     */
    @ApiModelProperty("出院诊断名称（在院为主要诊断）")
    private String dischargeDiseaseName;

    /**
     * 出院原因
     */
    @ApiModelProperty("出院原因")
    private String dischargeReason;

    /**
     * 出院时间
     */
    @ApiModelProperty("出院时间")
    private Date dischargeDate;

    /**
     * 特殊病例标识（具体值）
     */
    @ApiModelProperty("特殊病例标识（具体值）")
    private String TSBLBS;

    /**
     * 入院诊断方位（具体值）
     */
    @ApiModelProperty("入院诊断方位（具体值）")
    private String diagnosePosition1;

    /**
     * 出院诊断方位（具体值）
     */
    @ApiModelProperty("出院诊断方位（具体值）")
    private String diagnosePosition2;

    /**
     * 是否有病理检查
     */
    @ApiModelProperty("是否有病理检查")
    private String isPathologicalExamination;

    /**
     * 病理号
     */
    @ApiModelProperty("病理号")
    private String pathologyCode;

    /**
     * 是否院内感染（0否，1是）
     */
    @ApiModelProperty("是否院内感染（0否，1是）")
    private String isHospitalInfected;

    /**
     * 院内感染诊断编码
     */
    @ApiModelProperty("院内感染诊断编码")
    private String hospitalInfectedCode;

    /**
     * 是否特病慢病单据标志
     */
    @ApiModelProperty("是否特病慢病单据标志")
    private Integer diseaseType;

    /**
     * 慢病特病代码
     */
    @ApiModelProperty("慢病特病代码")
    private String specialDiseaseCode;

    /**
     * 出院转归（1-治愈/2-好转/3-未治愈/4-死亡/5-其它）在院病例为5
     */
    @ApiModelProperty("出院转归（1-治愈/2-好转/3-未治愈/4-死亡/5-其它）在院病例为5")
    private String dischargeOutcome;

    /**
     * 就医方式编码
     */
    @ApiModelProperty("就医方式编码")
    private String claimTypeId;

    /**
     * 就医方式名称
     */
    @ApiModelProperty("就医方式名称")
    private String claimTypeName;

    /**
     * 是否异地就医（0：否，1：是）
     */
    @ApiModelProperty("是否异地就医（0：否，1：是）")
    private Integer unusualFlag;

    /**
     * 是否转入院
     */
    @ApiModelProperty("是否转入院")
    private Integer inPatientTransferFlag;

    /**
     * 费用发生医院编码
     */
    @ApiModelProperty(" 费用发生医院编码")
    private String hospitalFeeId;

    /**
     * 费用发生医院名称
     */
    @ApiModelProperty("费用发生医院名称")
    private String hospitalFeeName;

    /**
     * 转外医院名称
     */
    @ApiModelProperty("转外医院名称")
    private String hospitalOutName;

    /**
     * 统筹区编码（参保地）
     */
    @ApiModelProperty("统筹区编码（参保地）")
    private String areaId;

    /**
     * 统筹区名称
     */
    @ApiModelProperty("统筹区名称")
    private String areaName;

    /**
     * 基金类型编码（200：职工，202：居民，999其他）
     */
    @ApiModelProperty("基金类型编码（200：职工，202：居民，999其他）")
    private String fundTypeId;

    /**
     * 基金类型名称
     */
    @ApiModelProperty("基金类型名称")
    private String fundTypeName;

    /**
     * 参保类型编码
     */
    @ApiModelProperty("参保类型编码")
    private String benefitTypeId;

    /**
     * 参保类型名称（如基本医疗保险|居民医疗保险|农民工当期住院）
     */
    @ApiModelProperty("参保类型名称（如基本医疗保险|居民医疗保险|农民工当期住院）")
    private String benefitTypeName;

    /**
     * 人员类别编码
     */
    @ApiModelProperty("人员类别编码")
    private String benefitGroupId;

    /**
     * 人员类别名称（如 城镇居民| 学生儿童|大学生| 在职 | 在职-灵活就业 |退休-灵活就业 |灵活就业 |退休| 离休 ）
     */
    @ApiModelProperty("人员类别名称（如 城镇居民| 学生儿童|大学生| 在职 | 在职-灵活就业 |退休-灵活就业 |灵活就业 |退休| 离休 ）")
    private String benefitGroupName;

    /**
     * 结算日期
     */
    @ApiModelProperty("结算日期")
    private Date billDate;

    private String billYearStr;

    private String billMouthStr;
    /**
     * 结算开始日期
     */
    @ApiModelProperty("结算开始日期")
    private Date setlBegndAte;

    /**
     * 结算结束日期
     */
    @ApiModelProperty(" 结算结束日期")
    private Date setlEndDate;

    /**
     * 单据号（可传医保端的住院流水号）
     */
    @ApiModelProperty("单据号（可传医保端的住院流水号）")
    private String billNo;

    /**
     * 票据代码
     */
    @ApiModelProperty("票据代码")
    private String billCode;

    /**
     * 医保审核医保中心代码,就医地统筹区（医保报销统筹区，999999：其他）
     */
    @ApiModelProperty("医保审核医保中心代码,就医地统筹区（医保报销统筹区，999999：其他）")
    private String bmiCode;

    /**
     * 医保审核医保中心名称,就医地统筹区
     */
    @ApiModelProperty("医保审核医保中心名称,就医地统筹区")
    private String bmiName;

    /**
     * 单据总金额(申报值)
     */
    @ApiModelProperty("单据总金额(申报值)")
    private BigDecimal totalAmount;

    /**
     * 项目付费对应的统筹基金额度
     */
    @ApiModelProperty("项目付费对应的统筹基金额度")
    private BigDecimal TCZF;

    /**
     * 交易流水号
     */
    @ApiModelProperty("交易流水号")
    private String tradeNo;

    /**
     * 规定病种名称
     */
    @ApiModelProperty("规定病种名称")
    private String specifiedDiseases;

    /**
     * 报销金额
     */
    @ApiModelProperty(" 报销金额")
    private BigDecimal wipedMoney;

    /**
     * 现金支付金额
     */
    @ApiModelProperty("现金支付金额")
    private BigDecimal cashPay;

    /**
     * 住院医疗类型
     */
    @ApiModelProperty("住院医疗类型")
    private String iptMedType;

    /**
     * 治疗类别
     */
    @ApiModelProperty("治疗类别")
    private String trtType;

    /**
     * 诊断代码计数
     */
    @ApiModelProperty("诊断代码计数")
    private Long diagCodeCnt;

    /**
     * 手术操作代码计数
     */
    @ApiModelProperty("手术操作代码计数")
    private Long oprnOprtCodeCnt;

    /**
     * 按床日标志
     */
    @ApiModelProperty("按床日标志")
    private String LONGTERM;

    /**
     * 状态分类
     */
    @ApiModelProperty("状态分类")
    private String stasType;

    /**
     * 医保机构经办人代码
     */
    @ApiModelProperty("医保机构经办人代码")
    private String hsorgOpterCode;

    /**
     * 医保机构经办人
     */
    @ApiModelProperty("医保机构经办人")
    private String hsorgOpterName;

    /**
     * 医保机构
     */
    @ApiModelProperty("医保机构")
    private String hsorgName;

    /**
     * 医保机构代码
     */
    @ApiModelProperty("医保机构代码")
    private String hsorgCode;

    /**
     * 审核内容
     */
    @ApiModelProperty("审核内容")
    private String chkCont;

    /**
     * 确认上传标记
     */
    @ApiModelProperty("确认上传标记")
    private String isUpload;

    /**
     * 作废标记
     */
    @ApiModelProperty("作废标记")
    private String isValid;

    /**
     * 作废操作人
     */
    @ApiModelProperty("作废操作人")
    private String OPERATOR;

    /**
     * 作废操作时间
     */
    @ApiModelProperty("作废操作时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date operatingDate;

    /**
     * 外部标识字段
     */
    @ApiModelProperty("外部标识字段")
    private String yyId;
    //是否本地医保
    @JsonIgnore
    private String isLocalMedical;
    //质控问题类型
    @JsonIgnore
    private String verifProblemType;
    //质控问题类型
    @JsonIgnore
    private String[] verifProblemTypeCodes;
    //dip结果
    @JsonIgnore
    private HomePageDipLotInfo homePageDipLotInfoSQL;
    //drg结果
    @JsonIgnore
    private HomePageDrgLotInfo homePageDrgLotInfoSQL;
    //质控结果
    @JsonIgnore
    private VerifBatch verifBatchSQL;
    //编码质控结果
    @JsonIgnore
    private VerifCodeBatch verifCodeBatchSQL;
    //审核结果
    private Integer homepageReview;
    //审核质控结果
    @JsonIgnore
    private VerifAuditBatch verifAuditBatchSQL;
    @JsonIgnore
    private List<MedicalHomePageAttr> medicalHomePageAttrs;
    //收入增益/亏损状态
    @JsonIgnore
    private String change;

    public void setMedicalHomePageId(Long medicalHomePageId) {
        this.medicalHomePageId = medicalHomePageId;
    }

    public Long getMedicalHomePageId() {
        return medicalHomePageId;
    }

    public void setStatusCd(Integer statusCd) {
        this.statusCd = statusCd;
    }

    public Integer getStatusCd() {
        return this.statusCd;
    }

    public void setAdmissionNo(String admissionNo) {
        this.admissionNo = admissionNo;
    }

    public String getAdmissionNo() {
        return admissionNo;
    }

    public void setMedicalRecordId(String medicalRecordId) {
        this.medicalRecordId = medicalRecordId;
    }

    public String getMedicalRecordId() {
        return medicalRecordId;
    }

    public void setHospitalizedNo(String hospitalizedNo) {
        this.hospitalizedNo = hospitalizedNo;
    }

    public String getHospitalizedNo() {
        return hospitalizedNo;
    }

    public void setHospitalId(String hospitalId) {
        this.hospitalId = hospitalId;
    }

    public String getHospitalId() {
        return hospitalId;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalLevel(String hospitalLevel) {
        this.hospitalLevel = hospitalLevel;
    }

    public String getHospitalLevel() {
        return hospitalLevel;
    }

    public void setIsDischarge(String isDischarge) {
        this.isDischarge = isDischarge;
    }

    public String getIsDischarge() {
        return isDischarge;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setPatientIdno(String patientIdno) {
        this.patientIdno = patientIdno;
    }

    public String getPatientIdno() {
        return patientIdno;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientGender(String patientGender) {
        this.patientGender = patientGender;
    }

    public String getPatientGender() {
        return patientGender;
    }

    public void setPatientBirthday(Date patientBirthday) {
        this.patientBirthday = patientBirthday;
    }

    public Date getPatientBirthday() {
        return patientBirthday;
    }

    public void setPatienIdentity(String patienIdentity) {
        this.patienIdentity = patienIdentity;
    }

    public String getPatienIdentity() {
        return patienIdentity;
    }

    public void setBloodTypeS(String bloodTypeS) {
        this.bloodTypeS = bloodTypeS;
    }

    public String getBloodTypeS() {
        return bloodTypeS;
    }

    public void setBloodTypeE(String bloodTypeE) {
        this.bloodTypeE = bloodTypeE;
    }

    public String getBloodTypeE() {
        return bloodTypeE;
    }

    public void setHEIGHT(Long HEIGHT) {
        this.HEIGHT = HEIGHT;
    }

    public Long getHEIGHT() {
        return HEIGHT;
    }

    public void setWEIGHT(Long WEIGHT) {
        this.WEIGHT = WEIGHT;
    }

    public Long getWEIGHT() {
        return WEIGHT;
    }

    public Integer getHomepageReview() {
        return homepageReview;
    }

    public void setHomepageReview(Integer homepageReview) {
        this.homepageReview = homepageReview;
    }

    public void setMARRIAGE(String MARRIAGE) {
        this.MARRIAGE = MARRIAGE;
    }

    public String getMARRIAGE() {
        return MARRIAGE;
    }

    public void setNewbornDate(Date newbornDate) {
        this.newbornDate = newbornDate;
    }

    public Date getNewbornDate() {
        return newbornDate;
    }

    public void setNewbornWeight(Long newbornWeight) {
        this.newbornWeight = newbornWeight;
    }

    public Long getNewbornWeight() {
        return newbornWeight;
    }

    public void setNewbornCurrentWeight(Long newbornCurrentWeight) {
        this.newbornCurrentWeight = newbornCurrentWeight;
    }

    public Long getNewbornCurrentWeight() {
        return newbornCurrentWeight;
    }

    public void setIsDrugAllergy(String isDrugAllergy) {
        this.isDrugAllergy = isDrugAllergy;
    }

    public String getIsDrugAllergy() {
        return isDrugAllergy;
    }

    public void setAllergyDrugCode(String allergyDrugCode) {
        this.allergyDrugCode = allergyDrugCode;
    }

    public String getAllergyDrugCode() {
        return allergyDrugCode;
    }

    public void setAllergyDrugName(String allergyDrugName) {
        this.allergyDrugName = allergyDrugName;
    }

    public String getAllergyDrugName() {
        return allergyDrugName;
    }

    public void setPatientPregnant(String patientPregnant) {
        this.patientPregnant = patientPregnant;
    }

    public String getPatientPregnant() {
        return patientPregnant;
    }

    public void setPatientLactating(String patientLactating) {
        this.patientLactating = patientLactating;
    }

    public String getPatientLactating() {
        return patientLactating;
    }

    public void setFirstDate(Date firstDate) {
        this.firstDate = firstDate;
    }

    public Date getFirstDate() {
        return firstDate;
    }

    public void setOpspDiagCatyCode(String opspDiagCatyCode) {
        this.opspDiagCatyCode = opspDiagCatyCode;
    }

    public String getOpspDiagCatyCode() {
        return opspDiagCatyCode;
    }

    public void setOpspDiagCatyName(String opspDiagCatyName) {
        this.opspDiagCatyName = opspDiagCatyName;
    }

    public String getOpspDiagCatyName() {
        return opspDiagCatyName;
    }

    public void setOpspMdtrtTime(Date opspMdtrtTime) {
        this.opspMdtrtTime = opspMdtrtTime;
    }

    public Date getOpspMdtrtTime() {
        return opspMdtrtTime;
    }

    public void setInBedNo(String inBedNo) {
        this.inBedNo = inBedNo;
    }

    public String getInBedNo() {
        return inBedNo;
    }

    public void setOutBedNo(String outBedNo) {
        this.outBedNo = outBedNo;
    }

    public String getOutBedNo() {
        return outBedNo;
    }

    public void setImdeptCode(String imdeptCode) {
        this.imdeptCode = imdeptCode;
    }

    public String getImdeptCode() {
        return imdeptCode;
    }

    public void setImdeptName(String imdeptName) {
        this.imdeptName = imdeptName;
    }

    public String getImdeptName() {
        return imdeptName;
    }

    public void setTransferdeptCode(String transferdeptCode) {
        this.transferdeptCode = transferdeptCode;
    }

    public String getTransferdeptCode() {
        return transferdeptCode;
    }

    public void setTransferdeptName(String transferdeptName) {
        this.transferdeptName = transferdeptName;
    }

    public String getTransferdeptName() {
        return transferdeptName;
    }

    public void setDeptCode(String deptCode) {
        this.deptCode = deptCode;
    }

    public String getDeptCode() {
        return deptCode;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDoctorGroupCode(String doctorGroupCode) {
        this.doctorGroupCode = doctorGroupCode;
    }

    public String getDoctorGroupCode() {
        return doctorGroupCode;
    }

    public void setDoctorGroupName(String doctorGroupName) {
        this.doctorGroupName = doctorGroupName;
    }

    public String getDoctorGroupName() {
        return doctorGroupName;
    }

    public void setDoctorCode(String doctorCode) {
        this.doctorCode = doctorCode;
    }

    public String getDoctorCode() {
        return doctorCode;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setRespNursCode(String respNursCode) {
        this.respNursCode = respNursCode;
    }

    public String getRespNursCode() {
        return respNursCode;
    }

    public void setRespNursName(String respNursName) {
        this.respNursName = respNursName;
    }

    public String getRespNursName() {
        return respNursName;
    }

    public Integer getHospitalTime() {
        return hospitalTime;
    }

    public void setHospitalTime(Integer hospitalTime) {
        this.hospitalTime = hospitalTime;
    }

    public void setLeaveHospitalType(String leaveHospitalType) {
        this.leaveHospitalType = leaveHospitalType;
    }

    public String getLeaveHospitalType() {
        return leaveHospitalType;
    }

    public void setIsUploadDate(Date isUploadDate) {
        this.isUploadDate = isUploadDate;
    }

    public Date getIsUploadDate() {
        return isUploadDate;
    }

    public void setAdmissionDiseaseId(String admissionDiseaseId) {
        this.admissionDiseaseId = admissionDiseaseId;
    }

    public String getAdmissionDiseaseId() {
        return admissionDiseaseId;
    }

    public void setAdmissionDiseaseName(String admissionDiseaseName) {
        this.admissionDiseaseName = admissionDiseaseName;
    }

    public String getAdmissionDiseaseName() {
        return admissionDiseaseName;
    }

    public void setAdmissionDate(Date admissionDate) {
        this.admissionDate = admissionDate;
    }

    public Date getAdmissionDate() {
        return admissionDate;
    }

    public void setDischargeDiseaseId(String dischargeDiseaseId) {
        this.dischargeDiseaseId = dischargeDiseaseId;
    }

    public String getDischargeDiseaseId() {
        return dischargeDiseaseId;
    }

    public void setDischargeDiseaseName(String dischargeDiseaseName) {
        this.dischargeDiseaseName = dischargeDiseaseName;
    }

    public String getDischargeDiseaseName() {
        return dischargeDiseaseName;
    }

    public void setDischargeReason(String dischargeReason) {
        this.dischargeReason = dischargeReason;
    }

    public String getDischargeReason() {
        return dischargeReason;
    }

    public void setDischargeDate(Date dischargeDate) {
        this.dischargeDate = dischargeDate;
    }

    public Date getDischargeDate() {
        return dischargeDate;
    }

    public void setTSBLBS(String TSBLBS) {
        this.TSBLBS = TSBLBS;
    }

    public String getTSBLBS() {
        return TSBLBS;
    }

    public void setDiagnosePosition1(String diagnosePosition1) {
        this.diagnosePosition1 = diagnosePosition1;
    }

    public String getDiagnosePosition1() {
        return diagnosePosition1;
    }

    public void setDiagnosePosition2(String diagnosePosition2) {
        this.diagnosePosition2 = diagnosePosition2;
    }

    public String getDiagnosePosition2() {
        return diagnosePosition2;
    }

    public void setIsPathologicalExamination(String isPathologicalExamination) {
        this.isPathologicalExamination = isPathologicalExamination;
    }

    public String getIsPathologicalExamination() {
        return isPathologicalExamination;
    }

    public void setPathologyCode(String pathologyCode) {
        this.pathologyCode = pathologyCode;
    }

    public String getPathologyCode() {
        return pathologyCode;
    }

    public void setIsHospitalInfected(String isHospitalInfected) {
        this.isHospitalInfected = isHospitalInfected;
    }

    public String getIsHospitalInfected() {
        return isHospitalInfected;
    }

    public void setHospitalInfectedCode(String hospitalInfectedCode) {
        this.hospitalInfectedCode = hospitalInfectedCode;
    }

    public String getHospitalInfectedCode() {
        return hospitalInfectedCode;
    }

    public Integer getDiseaseType() {
        return diseaseType;
    }

    public void setDiseaseType(Integer diseaseType) {
        this.diseaseType = diseaseType;
    }

    public void setSpecialDiseaseCode(String specialDiseaseCode) {
        this.specialDiseaseCode = specialDiseaseCode;
    }

    public String getSpecialDiseaseCode() {
        return specialDiseaseCode;
    }

    public void setDischargeOutcome(String dischargeOutcome) {
        this.dischargeOutcome = dischargeOutcome;
    }

    public String getDischargeOutcome() {
        return dischargeOutcome;
    }

    public void setClaimTypeId(String claimTypeId) {
        this.claimTypeId = claimTypeId;
    }

    public String getClaimTypeId() {
        return claimTypeId;
    }

    public void setClaimTypeName(String claimTypeName) {
        this.claimTypeName = claimTypeName;
    }

    public String getClaimTypeName() {
        return claimTypeName;
    }

    public Integer getUnusualFlag() {
        return unusualFlag;
    }

    public void setUnusualFlag(Integer unusualFlag) {
        this.unusualFlag = unusualFlag;
    }

    public Integer getInPatientTransferFlag() {
        return inPatientTransferFlag;
    }

    public void setInPatientTransferFlag(Integer inPatientTransferFlag) {
        this.inPatientTransferFlag = inPatientTransferFlag;
    }

    public void setHospitalFeeId(String hospitalFeeId) {
        this.hospitalFeeId = hospitalFeeId;
    }

    public String getHospitalFeeId() {
        return hospitalFeeId;
    }

    public void setHospitalFeeName(String hospitalFeeName) {
        this.hospitalFeeName = hospitalFeeName;
    }

    public String getHospitalFeeName() {
        return hospitalFeeName;
    }

    public void setHospitalOutName(String hospitalOutName) {
        this.hospitalOutName = hospitalOutName;
    }

    public String getHospitalOutName() {
        return hospitalOutName;
    }

    public void setAreaId(String areaId) {
        this.areaId = areaId;
    }

    public String getAreaId() {
        return areaId;
    }

    public void setAreaName(String areaName) {
        this.areaName = areaName;
    }

    public String getAreaName() {
        return areaName;
    }

    public void setFundTypeId(String fundTypeId) {
        this.fundTypeId = fundTypeId;
    }

    public String getFundTypeId() {
        return fundTypeId;
    }

    public void setFundTypeName(String fundTypeName) {
        this.fundTypeName = fundTypeName;
    }

    public String getFundTypeName() {
        return fundTypeName;
    }

    public void setBenefitTypeId(String benefitTypeId) {
        this.benefitTypeId = benefitTypeId;
    }

    public String getBenefitTypeId() {
        return benefitTypeId;
    }

    public void setBenefitTypeName(String benefitTypeName) {
        this.benefitTypeName = benefitTypeName;
    }

    public String getBenefitTypeName() {
        return benefitTypeName;
    }

    public void setBenefitGroupId(String benefitGroupId) {
        this.benefitGroupId = benefitGroupId;
    }

    public String getBenefitGroupId() {
        return benefitGroupId;
    }

    public void setBenefitGroupName(String benefitGroupName) {
        this.benefitGroupName = benefitGroupName;
    }

    public String getBenefitGroupName() {
        return benefitGroupName;
    }

    public void setBillDate(Date billDate) {
        this.billDate = billDate;
    }

    public Date getBillDate() {
        return billDate;
    }

    public void setSetlBegndAte(Date setlBegndAte) {
        this.setlBegndAte = setlBegndAte;
    }

    public Date getSetlBegndAte() {
        return setlBegndAte;
    }

    public void setSetlEndDate(Date setlEndDate) {
        this.setlEndDate = setlEndDate;
    }

    public Date getSetlEndDate() {
        return setlEndDate;
    }

    public void setBillNo(String billNo) {
        this.billNo = billNo;
    }

    public String getBillNo() {
        return billNo;
    }

    public void setBillCode(String billCode) {
        this.billCode = billCode;
    }

    public String getBillCode() {
        return billCode;
    }

    public void setBmiCode(String bmiCode) {
        this.bmiCode = bmiCode;
    }

    public String getBmiCode() {
        return bmiCode;
    }

    public void setBmiName(String bmiName) {
        this.bmiName = bmiName;
    }

    public String getBmiName() {
        return bmiName;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTCZF(BigDecimal TCZF) {
        this.TCZF = TCZF;
    }

    public BigDecimal getTCZF() {
        return TCZF;
    }

    public void setTradeNo(String tradeNo) {
        this.tradeNo = tradeNo;
    }

    public String getTradeNo() {
        return tradeNo;
    }

    public void setSpecifiedDiseases(String specifiedDiseases) {
        this.specifiedDiseases = specifiedDiseases;
    }

    public String getSpecifiedDiseases() {
        return specifiedDiseases;
    }

    public void setWipedMoney(BigDecimal wipedMoney) {
        this.wipedMoney = wipedMoney;
    }

    public BigDecimal getWipedMoney() {
        return wipedMoney;
    }

    public void setCashPay(BigDecimal cashPay) {
        this.cashPay = cashPay;
    }

    public BigDecimal getCashPay() {
        return cashPay;
    }

    public void setIptMedType(String iptMedType) {
        this.iptMedType = iptMedType;
    }

    public String getIptMedType() {
        return iptMedType;
    }

    public void setTrtType(String trtType) {
        this.trtType = trtType;
    }

    public String getTrtType() {
        return trtType;
    }

    public void setDiagCodeCnt(Long diagCodeCnt) {
        this.diagCodeCnt = diagCodeCnt;
    }

    public Long getDiagCodeCnt() {
        return diagCodeCnt;
    }

    public void setOprnOprtCodeCnt(Long oprnOprtCodeCnt) {
        this.oprnOprtCodeCnt = oprnOprtCodeCnt;
    }

    public Long getOprnOprtCodeCnt() {
        return oprnOprtCodeCnt;
    }

    public void setLONGTERM(String LONGTERM) {
        this.LONGTERM = LONGTERM;
    }

    public String getLONGTERM() {
        return LONGTERM;
    }

    public void setStasType(String stasType) {
        this.stasType = stasType;
    }

    public String getStasType() {
        return stasType;
    }

    public void setHsorgOpterCode(String hsorgOpterCode) {
        this.hsorgOpterCode = hsorgOpterCode;
    }

    public String getHsorgOpterCode() {
        return hsorgOpterCode;
    }

    public void setHsorgOpterName(String hsorgOpterName) {
        this.hsorgOpterName = hsorgOpterName;
    }

    public String getHsorgOpterName() {
        return hsorgOpterName;
    }

    public void setHsorgName(String hsorgName) {
        this.hsorgName = hsorgName;
    }

    public String getHsorgName() {
        return hsorgName;
    }


    public void setHsorgCode(String hsorgCode) {
        this.hsorgCode = hsorgCode;
    }

    public String getHsorgCode() {
        return hsorgCode;
    }

    public void setChkCont(String chkCont) {
        this.chkCont = chkCont;
    }

    public String getChkCont() {
        return chkCont;
    }

    public void setIsUpload(String isUpload) {
        this.isUpload = isUpload;
    }

    public String getIsUpload() {
        return isUpload;
    }

    public void setIsValid(String isValid) {
        this.isValid = isValid;
    }

    public String getIsValid() {
        return isValid;
    }

    public void setOPERATOR(String OPERATOR) {
        this.OPERATOR = OPERATOR;
    }

    public String getOPERATOR() {
        return OPERATOR;
    }

    public void setOperatingDate(Date operatingDate) {
        this.operatingDate = operatingDate;
    }

    public Date getOperatingDate() {
        return operatingDate;
    }

    public void setYyId(String yyId) {
        this.yyId = yyId;
    }

    public String getYyId() {
        return yyId;
    }

    public String getBillYearStr() {
        return billYearStr;
    }

    public void setBillYearStr(String billYearStr) {
        this.billYearStr = billYearStr;
    }

    public String getChange() {
        return change;
    }

    public void setChange(String change) {
        this.change = change;
    }

    public String getBillMouthStr() {
        return billMouthStr;
    }

    public void setBillMouthStr(String billMouthStr) {
        this.billMouthStr = billMouthStr;
    }

    public HomePageDipLotInfo getHomePageDipLotInfoSQL() {
        return homePageDipLotInfoSQL;
    }

    public void setHomePageDipLotInfoSQL(HomePageDipLotInfo homePageDipLotInfoSQL) {
        this.homePageDipLotInfoSQL = homePageDipLotInfoSQL;
    }

    public HomePageDrgLotInfo getHomePageDrgLotInfoSQL() {
        return homePageDrgLotInfoSQL;
    }

    public void setHomePageDrgLotInfoSQL(HomePageDrgLotInfo homePageDrgLotInfoSQL) {
        this.homePageDrgLotInfoSQL = homePageDrgLotInfoSQL;
    }

    public VerifBatch getVerifBatchSQL() {
        return verifBatchSQL;
    }

    public void setVerifBatchSQL(VerifBatch verifBatchSQL) {
        this.verifBatchSQL = verifBatchSQL;
    }

    public VerifCodeBatch getVerifCodeBatchSQL() {
        return verifCodeBatchSQL;
    }

    public void setVerifCodeBatchSQL(VerifCodeBatch verifCodeBatchSQL) {
        this.verifCodeBatchSQL = verifCodeBatchSQL;
    }

    public String getIsLocalMedical() {
        return isLocalMedical;
    }

    public void setIsLocalMedical(String isLocalMedical) {
        this.isLocalMedical = isLocalMedical;
    }

    public String getVerifProblemType() {
        return verifProblemType;
    }

    public String[] getVerifProblemTypeCodes() {
        return verifProblemTypeCodes;
    }

    public void setVerifProblemTypeCodes(String[] verifProblemTypeCodes) {
        this.verifProblemTypeCodes = verifProblemTypeCodes;
    }

    public VerifAuditBatch getVerifAuditBatchSQL() {
        return verifAuditBatchSQL;
    }

    public void setVerifAuditBatchSQL(VerifAuditBatch verifAuditBatchSQL) {
        this.verifAuditBatchSQL = verifAuditBatchSQL;
    }

    public void setVerifProblemType(String verifProblemType) {
        this.verifProblemType = verifProblemType;
    }

    public List<MedicalHomePageAttr> getMedicalHomePageAttrs() {
        return medicalHomePageAttrs;
    }

    public void setMedicalHomePageAttrs(List<MedicalHomePageAttr> medicalHomePageAttrs) {
        this.medicalHomePageAttrs = medicalHomePageAttrs;
    }

    @Override
    public String toString() {
        return "MedicalHomePage{" +
                "medicalHomePageId=" + medicalHomePageId +
                ", statusCd=" + statusCd +
                ", admissionNo='" + admissionNo + '\'' +
                ", medicalRecordId='" + medicalRecordId + '\'' +
                ", hospitalizedNo='" + hospitalizedNo + '\'' +
                ", hospitalId='" + hospitalId + '\'' +
                ", hospitalName='" + hospitalName + '\'' +
                ", hospitalLevel='" + hospitalLevel + '\'' +
                ", isDischarge='" + isDischarge + '\'' +
                ", patientId='" + patientId + '\'' +
                ", patientIdno='" + patientIdno + '\'' +
                ", patientName='" + patientName + '\'' +
                ", patientGender='" + patientGender + '\'' +
                ", patientBirthday=" + patientBirthday +
                ", patienIdentity='" + patienIdentity + '\'' +
                ", bloodTypeS='" + bloodTypeS + '\'' +
                ", bloodTypeE='" + bloodTypeE + '\'' +
                ", HEIGHT=" + HEIGHT +
                ", WEIGHT=" + WEIGHT +
                ", MARRIAGE='" + MARRIAGE + '\'' +
                ", newbornDate=" + newbornDate +
                ", newbornWeight=" + newbornWeight +
                ", newbornCurrentWeight=" + newbornCurrentWeight +
                ", isDrugAllergy='" + isDrugAllergy + '\'' +
                ", allergyDrugCode='" + allergyDrugCode + '\'' +
                ", allergyDrugName='" + allergyDrugName + '\'' +
                ", patientPregnant='" + patientPregnant + '\'' +
                ", patientLactating='" + patientLactating + '\'' +
                ", firstDate=" + firstDate +
                ", opspDiagCatyCode='" + opspDiagCatyCode + '\'' +
                ", opspDiagCatyName='" + opspDiagCatyName + '\'' +
                ", opspMdtrtTime=" + opspMdtrtTime +
                ", inBedNo='" + inBedNo + '\'' +
                ", outBedNo='" + outBedNo + '\'' +
                ", imdeptCode='" + imdeptCode + '\'' +
                ", imdeptName='" + imdeptName + '\'' +
                ", transferdeptCode='" + transferdeptCode + '\'' +
                ", transferdeptName='" + transferdeptName + '\'' +
                ", deptCode='" + deptCode + '\'' +
                ", deptName='" + deptName + '\'' +
                ", doctorGroupCode='" + doctorGroupCode + '\'' +
                ", doctorGroupName='" + doctorGroupName + '\'' +
                ", doctorCode='" + doctorCode + '\'' +
                ", doctorName='" + doctorName + '\'' +
                ", respNursCode='" + respNursCode + '\'' +
                ", respNursName='" + respNursName + '\'' +
                ", hospitalTime='" + hospitalTime + '\'' +
                ", leaveHospitalType='" + leaveHospitalType + '\'' +
                ", isUploadDate=" + isUploadDate +
                ", admissionDiseaseId='" + admissionDiseaseId + '\'' +
                ", admissionDiseaseName='" + admissionDiseaseName + '\'' +
                ", admissionDate=" + admissionDate +
                ", dischargeDiseaseId='" + dischargeDiseaseId + '\'' +
                ", dischargeDiseaseName='" + dischargeDiseaseName + '\'' +
                ", dischargeReason='" + dischargeReason + '\'' +
                ", dischargeDate=" + dischargeDate +
                ", TSBLBS='" + TSBLBS + '\'' +
                ", diagnosePosition1='" + diagnosePosition1 + '\'' +
                ", diagnosePosition2='" + diagnosePosition2 + '\'' +
                ", isPathologicalExamination='" + isPathologicalExamination + '\'' +
                ", pathologyCode='" + pathologyCode + '\'' +
                ", isHospitalInfected='" + isHospitalInfected + '\'' +
                ", hospitalInfectedCode='" + hospitalInfectedCode + '\'' +
                ", diseaseType='" + diseaseType + '\'' +
                ", specialDiseaseCode='" + specialDiseaseCode + '\'' +
                ", dischargeOutcome='" + dischargeOutcome + '\'' +
                ", claimTypeId='" + claimTypeId + '\'' +
                ", claimTypeName='" + claimTypeName + '\'' +
                ", unusualFlag='" + unusualFlag + '\'' +
                ", inPatientTransferFlag='" + inPatientTransferFlag + '\'' +
                ", hospitalFeeId='" + hospitalFeeId + '\'' +
                ", hospitalFeeName='" + hospitalFeeName + '\'' +
                ", hospitalOutName='" + hospitalOutName + '\'' +
                ", areaId='" + areaId + '\'' +
                ", areaName='" + areaName + '\'' +
                ", fundTypeId='" + fundTypeId + '\'' +
                ", fundTypeName='" + fundTypeName + '\'' +
                ", benefitTypeId='" + benefitTypeId + '\'' +
                ", benefitTypeName='" + benefitTypeName + '\'' +
                ", benefitGroupId='" + benefitGroupId + '\'' +
                ", benefitGroupName='" + benefitGroupName + '\'' +
                ", billDate=" + billDate +
                ", billYearStr='" + billYearStr + '\'' +
                ", billMouthStr='" + billMouthStr + '\'' +
                ", setlBegndAte=" + setlBegndAte +
                ", setlEndDate=" + setlEndDate +
                ", billNo='" + billNo + '\'' +
                ", billCode='" + billCode + '\'' +
                ", bmiCode='" + bmiCode + '\'' +
                ", bmiName='" + bmiName + '\'' +
                ", totalAmount=" + totalAmount +
                ", TCZF=" + TCZF +
                ", tradeNo='" + tradeNo + '\'' +
                ", specifiedDiseases='" + specifiedDiseases + '\'' +
                ", wipedMoney=" + wipedMoney +
                ", cashPay=" + cashPay +
                ", iptMedType='" + iptMedType + '\'' +
                ", trtType='" + trtType + '\'' +
                ", diagCodeCnt=" + diagCodeCnt +
                ", oprnOprtCodeCnt=" + oprnOprtCodeCnt +
                ", LONGTERM='" + LONGTERM + '\'' +
                ", stasType='" + stasType + '\'' +
                ", hsorgOpterCode='" + hsorgOpterCode + '\'' +
                ", hsorgOpterName='" + hsorgOpterName + '\'' +
                ", hsorgName='" + hsorgName + '\'' +
                ", hsorgCode='" + hsorgCode + '\'' +
                ", chkCont='" + chkCont + '\'' +
                ", isUpload='" + isUpload + '\'' +
                ", isValid='" + isValid + '\'' +
                ", OPERATOR='" + OPERATOR + '\'' +
                ", operatingDate=" + operatingDate +
                ", yyId='" + yyId + '\'' +
                '}';
    }
}
