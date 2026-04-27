package com.org.dsmms.busi.settl.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 就诊基本信息对象 visit_info
 *
 * @author Captain
 * @date 2022-11-06
 */
@ApiModel("就诊基本信息对象")
public class VisitInfo extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 数据行唯一记录
     */
    private Long visitInfoId;

    /**
     * 患者ID(患者唯一)
     */
    @ApiModelProperty("")
    @Excel(name = "患者ID(患者唯一)")
    private String patientId;

    /**
     * 单次就诊唯一标识号(唯一)
     */
    @ApiModelProperty("单次就诊唯一标识号(唯一)")
    @Excel(name = "单次就诊唯一标识号(唯一)")
    private String visitSn;

    /**
     * 就诊类型
     */
    @ApiModelProperty("就诊类型")
    @Excel(name = "就诊类型")
    private String visitType;

    /**
     * 就诊卡号
     */
    @ApiModelProperty("就诊卡号")
    @Excel(name = "就诊卡号")
    private String visitCardNo;

    /**
     * 门诊号
     */
    @ApiModelProperty("门诊号")
    @Excel(name = "门诊号")
    private String outpatientNo;

    /**
     * 就诊次数
     */
    @ApiModelProperty("就诊次数")
    @Excel(name = "就诊次数")
    private Long visitTimes;

    /**
     * 就诊时间
     */
    @ApiModelProperty("就诊时间")
    @Excel(name = "就诊时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date visitDatetime;

    /**
     * 病案号
     */
    @ApiModelProperty("病案号")
    @Excel(name = "病案号")
    private String medicalRecordNo;

    /**
     * 住院号
     */
    @ApiModelProperty("住院号")
    @Excel(name = "住院号")
    private String inpatientNo;

    /**
     * 住院次数
     */
    @ApiModelProperty("住院次数")
    @Excel(name = "住院次数")
    private String hospitalizationTimes;

    /**
     * 入院时间
     */
    @ApiModelProperty("入院时间")
    @Excel(name = "入院时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date admissionDatetime;

    /**
     * 出院时间
     */
    @ApiModelProperty("出院时间")
    @Excel(name = "出院时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date dischargeDatetime;

    /**
     * 就诊医生代码
     */
    @ApiModelProperty("就诊医生代码")
    @Excel(name = "就诊医生代码")
    private String visitDoctorNo;

    /**
     * 姓名
     */
    @ApiModelProperty("姓名")
    @Excel(name = "姓名")
    private String NAME;

    /**
     * 性别
     */
    @ApiModelProperty("性别")
    @Excel(name = "性别")
    private String GENDER;

    /**
     * 性别编码
     */
    @ApiModelProperty("性别编码")
    @Excel(name = "性别编码")
    private String patientGender;

    /**
     * 出生日期
     */
    @ApiModelProperty("出生日期")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "出生日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date dateOfBirth;

    /**
     * 职业类别代码
     */
    @ApiModelProperty("职业类别代码")
    @Excel(name = "职业类别代码")
    private String occupationCode;

    /**
     * 职业类别名称
     */
    @ApiModelProperty("职业类别名称")
    @Excel(name = "职业类别名称")
    private String occupationName;

    /**
     * 国籍
     */
    @ApiModelProperty("国籍")
    @Excel(name = "国籍")
    private String NATIONALITY;

    /**
     * 民族
     */
    @ApiModelProperty(" 民族")
    @Excel(name = "民族")
    private String ETHNICITY;

    /**
     * 文化程度
     */
    @ApiModelProperty("文化程度")
    @Excel(name = "文化程度")
    private String EDUCATION;

    /**
     * 婚姻状况类别
     */
    @ApiModelProperty("婚姻状况类别")
    @Excel(name = "婚姻状况类别")
    private String maritalStatus;

    /**
     * 是否新生儿
     */
    @ApiModelProperty("是否新生儿")
    @Excel(name = "是否新生儿")
    private String newbronMark;

    /**
     * 证件类型
     */
    @ApiModelProperty("证件类型")
    @Excel(name = "证件类型")
    private String certificateType;

    /**
     * 证件号码
     */
    @ApiModelProperty("证件号码")
    @Excel(name = "证件号码")
    private String certificateNo;

    /**
     * 健康卡类型
     */
    @ApiModelProperty("健康卡类型")
    @Excel(name = "健康卡类型")
    private String healthCardType;

    /**
     * 健康卡号
     */
    @ApiModelProperty("健康卡号")
    @Excel(name = "健康卡号")
    private String healthCardNo;

    /**
     * 医保类型
     */
    @ApiModelProperty("医保类型")
    @Excel(name = "医保类型")
    private String insuranceType;

    /**
     * 医保卡号
     */
    @ApiModelProperty(" 医保卡号")
    @Excel(name = "医保卡号")
    private String insuranceNo;

    /**
     * 户籍地址-省名称
     */
    @ApiModelProperty("户籍地址-省名称")
    @Excel(name = "户籍地址-省名称")
    private String residenceProvince;

    /**
     * 户籍地址-市名称
     */
    @ApiModelProperty("户籍地址-市名称")
    @Excel(name = "户籍地址-市名称")
    private String residenceCity;

    /**
     * 户籍地址-县名称
     */
    @ApiModelProperty("户籍地址-县名称")
    @Excel(name = "户籍地址-县名称")
    private String residenceCounty;

    /**
     * 现住址
     */
    @ApiModelProperty("现住址")
    @Excel(name = "现住址")
    private String currentAddress;

    /**
     * 联系电话
     */
    @ApiModelProperty(" 联系电话")
    @Excel(name = "联系电话")
    private String phoneNo;

    /**
     * 联系电话2
     */
    @ApiModelProperty("联系电话2")
    @Excel(name = "联系电话2")
    private String phoneNo2;

    /**
     * 邮箱
     */
    @ApiModelProperty("邮箱")
    @Excel(name = "邮箱")
    private String EMAIL;

    /**
     * 微信
     */
    @ApiModelProperty("微信")
    @Excel(name = "微信")
    private String WEIXIN;

    /**
     * 紧急联系人1
     */
    @ApiModelProperty("紧急联系人1")
    @Excel(name = "紧急联系人1")
    private String contactPerson1;

    /**
     * 紧急联系人电话1
     */
    @ApiModelProperty("紧急联系人电话1")
    @Excel(name = "紧急联系人电话1")
    private String contactPhoneNo1;

    /**
     * 紧急联系人2
     */
    @ApiModelProperty("紧急联系人2")
    @Excel(name = "紧急联系人2")
    private String contactPerson2;

    /**
     * 紧急联系人电话2
     */
    @ApiModelProperty("紧急联系人电话2")
    @Excel(name = "紧急联系人电话2")
    private String contactPhoneNo2;

    /**
     * ABO血型
     */
    @ApiModelProperty("ABO血型")
    @Excel(name = "ABO血型")
    private String aboBloodType;

    /**
     * Rh血型
     */
    @ApiModelProperty("Rh血型")
    @Excel(name = "Rh血型")
    private String rhBloodType;

    /**
     * 医院编号
     */
    @ApiModelProperty("医院编号")
    @Excel(name = "医院编号")
    private String hospitalId;

    /**
     * 医院名称
     */
    @ApiModelProperty("医院名称")
    @Excel(name = "医院名称")
    private String hospitalName;

    /**
     * 医院级别
     */
    @ApiModelProperty("医院级别")
    @Excel(name = "医院级别")
    private String hospitalLevel;

    /**
     * 出入院状态（0：在院 1：出院）
     */
    @ApiModelProperty("出入院状态（0：在院 1：出院）")
    @Excel(name = "出入院状态", readConverterExp = "0=：在院,1=：出院")
    private String isDischarge;

    /**
     * 患者身份（医保身份名称：0自费，1医保）
     */
    @ApiModelProperty("患者身份（医保身份名称：0自费，1医保）")
    @Excel(name = "患者身份", readConverterExp = "医=保身份名称：0自费，1医保")
    private String patienIdentity;

    /**
     * 血型(首位代码)
     */
    @ApiModelProperty("血型(首位代码)")
    @Excel(name = "血型(首位代码)")
    private String bloodTypeS;

    /**
     * 血型(末位代码)
     */
    @ApiModelProperty("血型(末位代码)")
    @Excel(name = "血型(末位代码)")
    private String bloodTypeE;

    /**
     * 身高（CM）
     */
    @ApiModelProperty("身高（CM）")
    @Excel(name = "身高", readConverterExp = "C=M")
    private String HEIGHT;

    /**
     * 体重（KG）
     */
    @ApiModelProperty("体重（KG）")
    @Excel(name = "体重", readConverterExp = "K=G")
    private String WEIGHT;

    /**
     * 新生儿出生日期
     */
    @ApiModelProperty("新生儿出生日期")
    @Excel(name = "新生儿出生日期")
    private String newbornDate;

    /**
     * 新生儿出生体重（G）
     */
    @ApiModelProperty("新生儿出生体重（G）")
    @Excel(name = "新生儿出生体重", readConverterExp = "G=")
    private String newbornWeight;

    /**
     * 新生儿当前体重（G）
     */
    @ApiModelProperty("新生儿当前体重（G）")
    @Excel(name = "新生儿当前体重", readConverterExp = "G=")
    private String newbornCurrentWeight;

    /**
     * 是否药物过敏
     */
    @ApiModelProperty("是否药物过敏")
    @Excel(name = "是否药物过敏")
    private String isDrugAllergy;

    /**
     * 过敏药物编码
     */
    @ApiModelProperty("过敏药物编码")
    @Excel(name = "过敏药物编码")
    private String allergyDrugCode;

    /**
     * 过敏药物名称
     */
    @ApiModelProperty("过敏药物名称")
    @Excel(name = "过敏药物名称")
    private String allergyDrugName;

    /**
     * 是否怀孕
     */
    @ApiModelProperty("是否怀孕")
    @Excel(name = "是否怀孕")
    private String patientPregnant;

    /**
     * 是否哺乳期
     */
    @ApiModelProperty("是否哺乳期")
    @Excel(name = "是否哺乳期")
    private String patientLactating;

    /**
     * 入院床位号
     */
    @ApiModelProperty("入院床位号")
    @Excel(name = "入院床位号")
    private String inBedNo;

    /**
     * 出院床位号
     */
    @ApiModelProperty("出院床位号")
    @Excel(name = "出院床位号")
    private String outBedNo;

    /**
     * 入院科室编码
     */
    @ApiModelProperty("入院科室编码")
    @Excel(name = "入院科室编码")
    private String imdeptCode;

    /**
     * 入院科室名称
     */
    @ApiModelProperty("入院科室名称")
    @Excel(name = "入院科室名称")
    private String imdeptName;

    /**
     * 转科科室编码
     */
    @ApiModelProperty("转科科室编码")
    @Excel(name = "转科科室编码")
    private String transferdeptCode;

    /**
     * 转科科室名称
     */
    @ApiModelProperty(" 转科科室名称")
    @Excel(name = "转科科室名称")
    private String transferdeptName;

    /**
     * 出院科室编码
     */
    @ApiModelProperty("出院科室编码")
    @Excel(name = "出院科室编码")
    private String deptCode;

    /**
     * 出院科室名称
     */
    @ApiModelProperty("出院科室名称")
    @Excel(name = "出院科室名称")
    private String deptName;

    /**
     * 主诊组编码
     */
    @ApiModelProperty("主诊组编码")
    @Excel(name = "主诊组编码")
    private String doctorGroupCode;

    /**
     * 主诊组名称
     */
    @ApiModelProperty("主诊组名称")
    @Excel(name = "主诊组名称")
    private String doctorGroupName;

    /**
     * 责任医生编码（经治医生）
     */
    @ApiModelProperty("责任医生编码（经治医生）")
    @Excel(name = "责任医生编码", readConverterExp = "经=治医生")
    private String doctorCode;

    /**
     * 责任医生名称
     */
    @ApiModelProperty("责任医生名称")
    @Excel(name = "责任医生名称")
    private String doctorName;

    /**
     * 住院时长
     */
    @ApiModelProperty("住院时长")
    @Excel(name = "住院时长")
    private String hospitalTime;

    /**
     * 离院方式
     */
    @ApiModelProperty("离院方式")
    @Excel(name = "离院方式")
    private String leaveHospitalType;

    /**
     * 已上传时间
     */
    @ApiModelProperty("已上传时间")
    @Excel(name = "已上传时间")
    private String isUploadDate;

    /**
     * 入院诊断编码
     */
    @ApiModelProperty("入院诊断编码")
    @Excel(name = "入院诊断编码")
    private String admissionDiseaseId;

    /**
     * 入院诊断名称
     */
    @ApiModelProperty("入院诊断名称")
    @Excel(name = "入院诊断名称")
    private String admissionDiseaseName;

    /**
     * 出院诊断编码（在院为主要诊断）
     */
    @ApiModelProperty("出院诊断编码（在院为主要诊断）")
    @Excel(name = "出院诊断编码", readConverterExp = "在=院为主要诊断")
    private String dischargeDiseaseId;

    /**
     * 出院诊断名称（在院为主要诊断）
     */
    @ApiModelProperty("出院诊断名称（在院为主要诊断）")
    @Excel(name = "出院诊断名称", readConverterExp = "在=院为主要诊断")
    private String dischargeDiseaseName;

    /**
     * 出院原因
     */
    @ApiModelProperty("出院原因")
    @Excel(name = "出院原因")
    private String dischargeReason;

    /**
     * 特殊病例标识（具体值）
     */
    @ApiModelProperty(" 特殊病例标识（具体值）")
    @Excel(name = "特殊病例标识", readConverterExp = "具=体值")
    private String TSBLBS;

    /**
     * 入院诊断方位（具体值）
     */
    @ApiModelProperty("入院诊断方位（具体值）")
    @Excel(name = "入院诊断方位", readConverterExp = "具=体值")
    private String diagnosePosition1;

    /**
     * 出院诊断方位（具体值）
     */
    @ApiModelProperty("出院诊断方位（具体值）")
    @Excel(name = "出院诊断方位", readConverterExp = "具=体值")
    private String diagnosePosition2;

    /**
     * 是否有病理检查
     */
    @ApiModelProperty("是否有病理检查")
    @Excel(name = "是否有病理检查")
    private String isPathologicalExamination;

    /**
     * 病理号
     */
    @ApiModelProperty("病理号")
    @Excel(name = "病理号")
    private String pathologyCode;

    /**
     * 是否院内感染（0否，1是）
     */
    @ApiModelProperty("是否院内感染（0否，1是）")
    @Excel(name = "是否院内感染", readConverterExp = "0=否，1是")
    private String isHospitalInfected;

    /**
     * 院内感染诊断编码
     */
    @ApiModelProperty("院内感染诊断编码")
    @Excel(name = "院内感染诊断编码")
    private String hospitalInfectedCode;

    /**
     * 是否特病慢病单据标志
     */
    @ApiModelProperty("是否特病慢病单据标志")
    @Excel(name = "是否特病慢病单据标志")
    private String diseaseType;

    /**
     * 慢病特病代码
     */
    @ApiModelProperty("慢病特病代码")
    @Excel(name = "慢病特病代码")
    private String specialDiseaseCode;

    /**
     * 出院转归（1-治愈/2-好转/3-未治愈/4-死亡/5-其它）在院病例为“5”
     */
    @ApiModelProperty("出院转归（1-治愈/2-好转/3-未治愈/4-死亡/5-其它）在院病例为“5”")
    @Excel(name = "出院转归", readConverterExp = "1=-治愈/2-好转/3-未治愈/4-死亡/5-其它")
    private String dischargeOutcome;

    /**
     * 扩展字段1
     */
    @ApiModelProperty("扩展字段1")
    @Excel(name = "扩展字段1")
    private String extendData1;

    /**
     * 扩展字段2
     */
    @ApiModelProperty("扩展字段2")
    @Excel(name = "扩展字段2")
    private String extendData2;
    /**
     * 性别
     */
    @ApiModelProperty("性别")
    @Excel(name = "性别")
    private String standardGender;

    /**
     * 职业类别名称
     */
    @ApiModelProperty("职业类别名称")
    @Excel(name = "职业类别名称")
    private String standardOccupationName;

    /**
     * 国籍
     */
    @ApiModelProperty("国籍")
    @Excel(name = "国籍")
    private String standardNationality;

    /**
     * 民族
     */
    @ApiModelProperty("民族")
    @Excel(name = "民族")
    private String standardEthnicity;

    /**
     * 文化程度
     */
    @ApiModelProperty("文化程度")
    @Excel(name = "文化程度")
    private String standardEducation;

    /**
     * 婚姻状况类别
     */
    @ApiModelProperty("婚姻状况类别")
    @Excel(name = "婚姻状况类别")
    private String standardMaritalStatus;

    /**
     * 证件类型
     */
    @ApiModelProperty("证件类型")
    @Excel(name = "证件类型")
    private String standardCertificateType;

    /**
     * 证件号码
     */
    @ApiModelProperty("证件号码")
    @Excel(name = "证件号码")
    private String standardCertificateNo;

    /**
     * 健康卡类型
     */
    @ApiModelProperty("健康卡类型")
    @Excel(name = "健康卡类型")
    private String standardHealthCardType;

    /**
     * 医保类型
     */
    @ApiModelProperty("医保类型")
    @Excel(name = "医保类型")
    private String standardInsuranceType;

    /**
     * 就诊类型
     */
    @ApiModelProperty("就诊类型")
    @Excel(name = "就诊类型")
    private String standardVisitType;

    /**
     * 户籍地址-省名称
     */
    @ApiModelProperty("户籍地址-省名称")
    @Excel(name = "户籍地址-省名称")
    private String standardResidenceProvince;

    /**
     * 户籍地址-市名称
     */
    @ApiModelProperty(" 户籍地址-市名称")
    @Excel(name = "户籍地址-市名称")
    private String standardResidenceCity;

    /**
     * 户籍地址-县名称
     */
    @ApiModelProperty("户籍地址-县名称")
    @Excel(name = "户籍地址-县名称")
    private String standardResidenceCounty;

    /**
     * 现住址
     */
    @ApiModelProperty("现住址")
    @Excel(name = "现住址")
    private String standardCurrentAddress;

    /**
     * ABO血型
     */
    @ApiModelProperty("ABO血型")
    @Excel(name = "ABO血型")
    private String standardAboBloodType;

    /**
     * Rh血型
     */
    @ApiModelProperty("Rh血型")
    @Excel(name = "Rh血型")
    private String standardRhBloodType;

    /**
     * 性别
     */
    @ApiModelProperty("性别")
    @Excel(name = "性别")
    private String jsonGender;

    /**
     * 职业类别名称
     */
    @ApiModelProperty("职业类别名称")
    @Excel(name = "职业类别名称")
    private String jsonOccupationName;

    /**
     * 国籍
     */
    @ApiModelProperty("国籍")
    @Excel(name = "国籍")
    private String jsonNationality;

    /**
     * 民族
     */
    @ApiModelProperty(" 民族")
    @Excel(name = "民族")
    private String jsonEthnicity;

    /**
     * 文化程度
     */
    @ApiModelProperty("文化程度")
    @Excel(name = "文化程度")
    private String jsonEducation;

    /**
     * 婚姻状况类别
     */
    @ApiModelProperty("婚姻状况类别")
    @Excel(name = "婚姻状况类别")
    private String jsonMaritalStatus;

    /**
     * 证件类型
     */
    @ApiModelProperty("证件类型")
    @Excel(name = "证件类型")
    private String jsonCertificateType;

    /**
     * 证件号码
     */
    @ApiModelProperty("证件号码")
    @Excel(name = "证件号码")
    private String jsonCertificateNo;

    /**
     * 健康卡类型
     */
    @ApiModelProperty("健康卡类型")
    @Excel(name = "健康卡类型")
    private String jsonHealthCardType;

    /**
     * 医保类型
     */
    @ApiModelProperty("医保类型")
    @Excel(name = "医保类型")
    private String jsonInsuranceType;

    /**
     * 就诊类型
     */
    @ApiModelProperty("就诊类型")
    @Excel(name = "就诊类型")
    private String jsonVisitType;

    /**
     * 户籍地址-省1
     */
    @ApiModelProperty("户籍地址-省1")
    @Excel(name = "户籍地址-省1")
    private String jsonResidenceProvince1;

    /**
     * 户籍地址-市1
     */
    @ApiModelProperty("户籍地址-市1")
    @Excel(name = "户籍地址-市1")
    private String jsonResidenceCity1;

    /**
     * 户籍地址-区县1
     */
    @ApiModelProperty("户籍地址-区县1")
    @Excel(name = "户籍地址-区县1")
    private String jsonResidenceArea1;

    /**
     * 户籍地址-详细地址1
     */
    @ApiModelProperty("户籍地址-详细地址1")
    @Excel(name = "户籍地址-详细地址1")
    private String jsonResidenceDetail1;

    /**
     * 户籍地址-省2
     */
    @ApiModelProperty("户籍地址-省2")
    @Excel(name = "户籍地址-省2")
    private String jsonResidenceProvince2;

    /**
     * 户籍地址-市2
     */
    @ApiModelProperty("户籍地址-市2")
    @Excel(name = "户籍地址-市2")
    private String jsonResidenceCity2;

    /**
     * 户籍地址-区县2
     */
    @ApiModelProperty("户籍地址-区县2")
    @Excel(name = "户籍地址-区县2")
    private String jsonResidenceArea2;

    /**
     * 户籍地址-详细地址3
     */
    @ApiModelProperty("户籍地址-详细地址3")
    @Excel(name = "户籍地址-详细地址3")
    private String jsonResidenceDetail2;

    /**
     * 户籍地址-省3
     */
    @ApiModelProperty("户籍地址-省3")
    @Excel(name = "户籍地址-省3")
    private String jsonResidenceProvince3;

    /**
     * 户籍地址-市3
     */
    @ApiModelProperty("户籍地址-市3")
    @Excel(name = "户籍地址-市3")
    private String jsonResidenceCity3;

    /**
     * 户籍地址-区县3
     */
    @ApiModelProperty("户籍地址-区县3")
    @Excel(name = "户籍地址-区县3")
    private String jsonResidenceArea3;

    /**
     * 户籍地址-详细地址3
     */
    @ApiModelProperty("户籍地址-详细地址3")
    @Excel(name = "户籍地址-详细地址3")
    private String jsonResidenceDetail3;

    /**
     * 现住址-省
     */
    @ApiModelProperty("现住址-省")
    @Excel(name = "现住址-省")
    private String jsonCurrentAddressProvince;

    /**
     * 现住址-市
     */
    @ApiModelProperty("现住址-市")
    @Excel(name = "现住址-市")
    private String jsonCurrentAddressCity;

    /**
     * 现住址-区县
     */
    @ApiModelProperty("现住址-区县")
    @Excel(name = "现住址-区县")
    private String jsonCurrentAddressArea;

    /**
     * 现住址-详细地址
     */
    @ApiModelProperty("现住址-详细地址")
    @Excel(name = "现住址-详细地址")
    private String jsonCurrentAddressDetail;

    /**
     * ABO血型
     */
    @ApiModelProperty("ABO血型")
    @Excel(name = "ABO血型")
    private String jsonAboBloodType;

    /**
     * Rh血型
     */
    @ApiModelProperty("Rh血型")
    @Excel(name = "Rh血型")
    private String jsonRhBloodType;

    /**
     * 数据唯一标识
     */
    @ApiModelProperty("数据唯一标识")
    @Excel(name = "数据唯一标识")
    private String yyId;

    public void setVisitInfoId(Long visitInfoId) {
        this.visitInfoId = visitInfoId;
    }

    public Long getVisitInfoId() {
        return visitInfoId;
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

    public void setVisitType(String visitType) {
        this.visitType = visitType;
    }

    public String getVisitType() {
        return visitType;
    }

    public void setVisitCardNo(String visitCardNo) {
        this.visitCardNo = visitCardNo;
    }

    public String getVisitCardNo() {
        return visitCardNo;
    }

    public void setOutpatientNo(String outpatientNo) {
        this.outpatientNo = outpatientNo;
    }

    public String getOutpatientNo() {
        return outpatientNo;
    }

    public void setVisitTimes(Long visitTimes) {
        this.visitTimes = visitTimes;
    }

    public Long getVisitTimes() {
        return visitTimes;
    }

    public void setVisitDatetime(Date visitDatetime) {
        this.visitDatetime = visitDatetime;
    }

    public Date getVisitDatetime() {
        return visitDatetime;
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

    public void setAdmissionDatetime(Date admissionDatetime) {
        this.admissionDatetime = admissionDatetime;
    }

    public Date getAdmissionDatetime() {
        return admissionDatetime;
    }

    public void setDischargeDatetime(Date dischargeDatetime) {
        this.dischargeDatetime = dischargeDatetime;
    }

    public Date getDischargeDatetime() {
        return dischargeDatetime;
    }

    public void setVisitDoctorNo(String visitDoctorNo) {
        this.visitDoctorNo = visitDoctorNo;
    }

    public String getVisitDoctorNo() {
        return visitDoctorNo;
    }

    public void setNAME(String NAME) {
        this.NAME = NAME;
    }

    public String getNAME() {
        return NAME;
    }

    public void setGENDER(String GENDER) {
        this.GENDER = GENDER;
    }

    public String getGENDER() {
        return GENDER;
    }

    public void setPatientGender(String patientGender) {
        this.patientGender = patientGender;
    }

    public String getPatientGender() {
        return patientGender;
    }

    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public void setOccupationCode(String occupationCode) {
        this.occupationCode = occupationCode;
    }

    public String getOccupationCode() {
        return occupationCode;
    }

    public void setOccupationName(String occupationName) {
        this.occupationName = occupationName;
    }

    public String getOccupationName() {
        return occupationName;
    }

    public void setNATIONALITY(String NATIONALITY) {
        this.NATIONALITY = NATIONALITY;
    }

    public String getNATIONALITY() {
        return NATIONALITY;
    }

    public void setETHNICITY(String ETHNICITY) {
        this.ETHNICITY = ETHNICITY;
    }

    public String getETHNICITY() {
        return ETHNICITY;
    }

    public void setEDUCATION(String EDUCATION) {
        this.EDUCATION = EDUCATION;
    }

    public String getEDUCATION() {
        return EDUCATION;
    }

    public void setMaritalStatus(String maritalStatus) {
        this.maritalStatus = maritalStatus;
    }

    public String getMaritalStatus() {
        return maritalStatus;
    }

    public void setNewbronMark(String newbronMark) {
        this.newbronMark = newbronMark;
    }

    public String getNewbronMark() {
        return newbronMark;
    }

    public void setCertificateType(String certificateType) {
        this.certificateType = certificateType;
    }

    public String getCertificateType() {
        return certificateType;
    }

    public void setCertificateNo(String certificateNo) {
        this.certificateNo = certificateNo;
    }

    public String getCertificateNo() {
        return certificateNo;
    }

    public void setHealthCardType(String healthCardType) {
        this.healthCardType = healthCardType;
    }

    public String getHealthCardType() {
        return healthCardType;
    }

    public void setHealthCardNo(String healthCardNo) {
        this.healthCardNo = healthCardNo;
    }

    public String getHealthCardNo() {
        return healthCardNo;
    }

    public void setInsuranceType(String insuranceType) {
        this.insuranceType = insuranceType;
    }

    public String getInsuranceType() {
        return insuranceType;
    }

    public void setInsuranceNo(String insuranceNo) {
        this.insuranceNo = insuranceNo;
    }

    public String getInsuranceNo() {
        return insuranceNo;
    }

    public void setResidenceProvince(String residenceProvince) {
        this.residenceProvince = residenceProvince;
    }

    public String getResidenceProvince() {
        return residenceProvince;
    }

    public void setResidenceCity(String residenceCity) {
        this.residenceCity = residenceCity;
    }

    public String getResidenceCity() {
        return residenceCity;
    }

    public void setResidenceCounty(String residenceCounty) {
        this.residenceCounty = residenceCounty;
    }

    public String getResidenceCounty() {
        return residenceCounty;
    }

    public void setCurrentAddress(String currentAddress) {
        this.currentAddress = currentAddress;
    }

    public String getCurrentAddress() {
        return currentAddress;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo2(String phoneNo2) {
        this.phoneNo2 = phoneNo2;
    }

    public String getPhoneNo2() {
        return phoneNo2;
    }

    public void setEMAIL(String EMAIL) {
        this.EMAIL = EMAIL;
    }

    public String getEMAIL() {
        return EMAIL;
    }

    public void setWEIXIN(String WEIXIN) {
        this.WEIXIN = WEIXIN;
    }

    public String getWEIXIN() {
        return WEIXIN;
    }

    public void setContactPerson1(String contactPerson1) {
        this.contactPerson1 = contactPerson1;
    }

    public String getContactPerson1() {
        return contactPerson1;
    }

    public void setContactPhoneNo1(String contactPhoneNo1) {
        this.contactPhoneNo1 = contactPhoneNo1;
    }

    public String getContactPhoneNo1() {
        return contactPhoneNo1;
    }

    public void setContactPerson2(String contactPerson2) {
        this.contactPerson2 = contactPerson2;
    }

    public String getContactPerson2() {
        return contactPerson2;
    }

    public void setContactPhoneNo2(String contactPhoneNo2) {
        this.contactPhoneNo2 = contactPhoneNo2;
    }

    public String getContactPhoneNo2() {
        return contactPhoneNo2;
    }

    public void setAboBloodType(String aboBloodType) {
        this.aboBloodType = aboBloodType;
    }

    public String getAboBloodType() {
        return aboBloodType;
    }

    public void setRhBloodType(String rhBloodType) {
        this.rhBloodType = rhBloodType;
    }

    public String getRhBloodType() {
        return rhBloodType;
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

    public void setHEIGHT(String HEIGHT) {
        this.HEIGHT = HEIGHT;
    }

    public String getHEIGHT() {
        return HEIGHT;
    }

    public void setWEIGHT(String WEIGHT) {
        this.WEIGHT = WEIGHT;
    }

    public String getWEIGHT() {
        return WEIGHT;
    }

    public void setNewbornDate(String newbornDate) {
        this.newbornDate = newbornDate;
    }

    public String getNewbornDate() {
        return newbornDate;
    }

    public void setNewbornWeight(String newbornWeight) {
        this.newbornWeight = newbornWeight;
    }

    public String getNewbornWeight() {
        return newbornWeight;
    }

    public void setNewbornCurrentWeight(String newbornCurrentWeight) {
        this.newbornCurrentWeight = newbornCurrentWeight;
    }

    public String getNewbornCurrentWeight() {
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

    public void setHospitalTime(String hospitalTime) {
        this.hospitalTime = hospitalTime;
    }

    public String getHospitalTime() {
        return hospitalTime;
    }

    public void setLeaveHospitalType(String leaveHospitalType) {
        this.leaveHospitalType = leaveHospitalType;
    }

    public String getLeaveHospitalType() {
        return leaveHospitalType;
    }

    public void setIsUploadDate(String isUploadDate) {
        this.isUploadDate = isUploadDate;
    }

    public String getIsUploadDate() {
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

    public void setDiseaseType(String diseaseType) {
        this.diseaseType = diseaseType;
    }

    public String getDiseaseType() {
        return diseaseType;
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

    public void setStandardGender(String standardGender) {
        this.standardGender = standardGender;
    }

    public String getStandardGender() {
        return standardGender;
    }

    public void setStandardOccupationName(String standardOccupationName) {
        this.standardOccupationName = standardOccupationName;
    }

    public String getStandardOccupationName() {
        return standardOccupationName;
    }

    public void setStandardNationality(String standardNationality) {
        this.standardNationality = standardNationality;
    }

    public String getStandardNationality() {
        return standardNationality;
    }

    public void setStandardEthnicity(String standardEthnicity) {
        this.standardEthnicity = standardEthnicity;
    }

    public String getStandardEthnicity() {
        return standardEthnicity;
    }

    public void setStandardEducation(String standardEducation) {
        this.standardEducation = standardEducation;
    }

    public String getStandardEducation() {
        return standardEducation;
    }

    public void setStandardMaritalStatus(String standardMaritalStatus) {
        this.standardMaritalStatus = standardMaritalStatus;
    }

    public String getStandardMaritalStatus() {
        return standardMaritalStatus;
    }

    public void setStandardCertificateType(String standardCertificateType) {
        this.standardCertificateType = standardCertificateType;
    }

    public String getStandardCertificateType() {
        return standardCertificateType;
    }

    public void setStandardCertificateNo(String standardCertificateNo) {
        this.standardCertificateNo = standardCertificateNo;
    }

    public String getStandardCertificateNo() {
        return standardCertificateNo;
    }

    public void setStandardHealthCardType(String standardHealthCardType) {
        this.standardHealthCardType = standardHealthCardType;
    }

    public String getStandardHealthCardType() {
        return standardHealthCardType;
    }

    public void setStandardInsuranceType(String standardInsuranceType) {
        this.standardInsuranceType = standardInsuranceType;
    }

    public String getStandardInsuranceType() {
        return standardInsuranceType;
    }

    public void setStandardVisitType(String standardVisitType) {
        this.standardVisitType = standardVisitType;
    }

    public String getStandardVisitType() {
        return standardVisitType;
    }

    public void setStandardResidenceProvince(String standardResidenceProvince) {
        this.standardResidenceProvince = standardResidenceProvince;
    }

    public String getStandardResidenceProvince() {
        return standardResidenceProvince;
    }

    public void setStandardResidenceCity(String standardResidenceCity) {
        this.standardResidenceCity = standardResidenceCity;
    }

    public String getStandardResidenceCity() {
        return standardResidenceCity;
    }

    public void setStandardResidenceCounty(String standardResidenceCounty) {
        this.standardResidenceCounty = standardResidenceCounty;
    }

    public String getStandardResidenceCounty() {
        return standardResidenceCounty;
    }

    public void setStandardCurrentAddress(String standardCurrentAddress) {
        this.standardCurrentAddress = standardCurrentAddress;
    }

    public String getStandardCurrentAddress() {
        return standardCurrentAddress;
    }

    public void setStandardAboBloodType(String standardAboBloodType) {
        this.standardAboBloodType = standardAboBloodType;
    }

    public String getStandardAboBloodType() {
        return standardAboBloodType;
    }

    public void setStandardRhBloodType(String standardRhBloodType) {
        this.standardRhBloodType = standardRhBloodType;
    }

    public String getStandardRhBloodType() {
        return standardRhBloodType;
    }

    public void setJsonGender(String jsonGender) {
        this.jsonGender = jsonGender;
    }

    public String getJsonGender() {
        return jsonGender;
    }

    public void setJsonOccupationName(String jsonOccupationName) {
        this.jsonOccupationName = jsonOccupationName;
    }

    public String getJsonOccupationName() {
        return jsonOccupationName;
    }

    public void setJsonNationality(String jsonNationality) {
        this.jsonNationality = jsonNationality;
    }

    public String getJsonNationality() {
        return jsonNationality;
    }

    public void setJsonEthnicity(String jsonEthnicity) {
        this.jsonEthnicity = jsonEthnicity;
    }

    public String getJsonEthnicity() {
        return jsonEthnicity;
    }

    public void setJsonEducation(String jsonEducation) {
        this.jsonEducation = jsonEducation;
    }

    public String getJsonEducation() {
        return jsonEducation;
    }

    public void setJsonMaritalStatus(String jsonMaritalStatus) {
        this.jsonMaritalStatus = jsonMaritalStatus;
    }

    public String getJsonMaritalStatus() {
        return jsonMaritalStatus;
    }

    public void setJsonCertificateType(String jsonCertificateType) {
        this.jsonCertificateType = jsonCertificateType;
    }

    public String getJsonCertificateType() {
        return jsonCertificateType;
    }

    public void setJsonCertificateNo(String jsonCertificateNo) {
        this.jsonCertificateNo = jsonCertificateNo;
    }

    public String getJsonCertificateNo() {
        return jsonCertificateNo;
    }

    public void setJsonHealthCardType(String jsonHealthCardType) {
        this.jsonHealthCardType = jsonHealthCardType;
    }

    public String getJsonHealthCardType() {
        return jsonHealthCardType;
    }

    public void setJsonInsuranceType(String jsonInsuranceType) {
        this.jsonInsuranceType = jsonInsuranceType;
    }

    public String getJsonInsuranceType() {
        return jsonInsuranceType;
    }

    public void setJsonVisitType(String jsonVisitType) {
        this.jsonVisitType = jsonVisitType;
    }

    public String getJsonVisitType() {
        return jsonVisitType;
    }

    public void setJsonResidenceProvince1(String jsonResidenceProvince1) {
        this.jsonResidenceProvince1 = jsonResidenceProvince1;
    }

    public String getJsonResidenceProvince1() {
        return jsonResidenceProvince1;
    }

    public void setJsonResidenceCity1(String jsonResidenceCity1) {
        this.jsonResidenceCity1 = jsonResidenceCity1;
    }

    public String getJsonResidenceCity1() {
        return jsonResidenceCity1;
    }

    public void setJsonResidenceArea1(String jsonResidenceArea1) {
        this.jsonResidenceArea1 = jsonResidenceArea1;
    }

    public String getJsonResidenceArea1() {
        return jsonResidenceArea1;
    }

    public void setJsonResidenceDetail1(String jsonResidenceDetail1) {
        this.jsonResidenceDetail1 = jsonResidenceDetail1;
    }

    public String getJsonResidenceDetail1() {
        return jsonResidenceDetail1;
    }

    public void setJsonResidenceProvince2(String jsonResidenceProvince2) {
        this.jsonResidenceProvince2 = jsonResidenceProvince2;
    }

    public String getJsonResidenceProvince2() {
        return jsonResidenceProvince2;
    }

    public void setJsonResidenceCity2(String jsonResidenceCity2) {
        this.jsonResidenceCity2 = jsonResidenceCity2;
    }

    public String getJsonResidenceCity2() {
        return jsonResidenceCity2;
    }

    public void setJsonResidenceArea2(String jsonResidenceArea2) {
        this.jsonResidenceArea2 = jsonResidenceArea2;
    }

    public String getJsonResidenceArea2() {
        return jsonResidenceArea2;
    }

    public void setJsonResidenceDetail2(String jsonResidenceDetail2) {
        this.jsonResidenceDetail2 = jsonResidenceDetail2;
    }

    public String getJsonResidenceDetail2() {
        return jsonResidenceDetail2;
    }

    public void setJsonResidenceProvince3(String jsonResidenceProvince3) {
        this.jsonResidenceProvince3 = jsonResidenceProvince3;
    }

    public String getJsonResidenceProvince3() {
        return jsonResidenceProvince3;
    }

    public void setJsonResidenceCity3(String jsonResidenceCity3) {
        this.jsonResidenceCity3 = jsonResidenceCity3;
    }

    public String getJsonResidenceCity3() {
        return jsonResidenceCity3;
    }

    public void setJsonResidenceArea3(String jsonResidenceArea3) {
        this.jsonResidenceArea3 = jsonResidenceArea3;
    }

    public String getJsonResidenceArea3() {
        return jsonResidenceArea3;
    }

    public void setJsonResidenceDetail3(String jsonResidenceDetail3) {
        this.jsonResidenceDetail3 = jsonResidenceDetail3;
    }

    public String getJsonResidenceDetail3() {
        return jsonResidenceDetail3;
    }

    public void setJsonCurrentAddressProvince(String jsonCurrentAddressProvince) {
        this.jsonCurrentAddressProvince = jsonCurrentAddressProvince;
    }

    public String getJsonCurrentAddressProvince() {
        return jsonCurrentAddressProvince;
    }

    public void setJsonCurrentAddressCity(String jsonCurrentAddressCity) {
        this.jsonCurrentAddressCity = jsonCurrentAddressCity;
    }

    public String getJsonCurrentAddressCity() {
        return jsonCurrentAddressCity;
    }

    public void setJsonCurrentAddressArea(String jsonCurrentAddressArea) {
        this.jsonCurrentAddressArea = jsonCurrentAddressArea;
    }

    public String getJsonCurrentAddressArea() {
        return jsonCurrentAddressArea;
    }

    public void setJsonCurrentAddressDetail(String jsonCurrentAddressDetail) {
        this.jsonCurrentAddressDetail = jsonCurrentAddressDetail;
    }

    public String getJsonCurrentAddressDetail() {
        return jsonCurrentAddressDetail;
    }

    public void setJsonAboBloodType(String jsonAboBloodType) {
        this.jsonAboBloodType = jsonAboBloodType;
    }

    public String getJsonAboBloodType() {
        return jsonAboBloodType;
    }

    public void setJsonRhBloodType(String jsonRhBloodType) {
        this.jsonRhBloodType = jsonRhBloodType;
    }

    public String getJsonRhBloodType() {
        return jsonRhBloodType;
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
                .append("visitInfoId", getVisitInfoId())
                .append("patientId", getPatientId())
                .append("visitSn", getVisitSn())
                .append("visitType", getVisitType())
                .append("visitCardNo", getVisitCardNo())
                .append("outpatientNo", getOutpatientNo())
                .append("visitTimes", getVisitTimes())
                .append("visitDatetime", getVisitDatetime())
                .append("medicalRecordNo", getMedicalRecordNo())
                .append("inpatientNo", getInpatientNo())
                .append("hospitalizationTimes", getHospitalizationTimes())
                .append("admissionDatetime", getAdmissionDatetime())
                .append("dischargeDatetime", getDischargeDatetime())
                .append("visitDoctorNo", getVisitDoctorNo())
                .append("NAME", getNAME())
                .append("GENDER", getGENDER())
                .append("patientGender", getPatientGender())
                .append("dateOfBirth", getDateOfBirth())
                .append("occupationCode", getOccupationCode())
                .append("occupationName", getOccupationName())
                .append("NATIONALITY", getNATIONALITY())
                .append("ETHNICITY", getETHNICITY())
                .append("EDUCATION", getEDUCATION())
                .append("maritalStatus", getMaritalStatus())
                .append("newbronMark", getNewbronMark())
                .append("certificateType", getCertificateType())
                .append("certificateNo", getCertificateNo())
                .append("healthCardType", getHealthCardType())
                .append("healthCardNo", getHealthCardNo())
                .append("insuranceType", getInsuranceType())
                .append("insuranceNo", getInsuranceNo())
                .append("residenceProvince", getResidenceProvince())
                .append("residenceCity", getResidenceCity())
                .append("residenceCounty", getResidenceCounty())
                .append("currentAddress", getCurrentAddress())
                .append("phoneNo", getPhoneNo())
                .append("phoneNo2", getPhoneNo2())
                .append("EMAIL", getEMAIL())
                .append("WEIXIN", getWEIXIN())
                .append("contactPerson1", getContactPerson1())
                .append("contactPhoneNo1", getContactPhoneNo1())
                .append("contactPerson2", getContactPerson2())
                .append("contactPhoneNo2", getContactPhoneNo2())
                .append("aboBloodType", getAboBloodType())
                .append("rhBloodType", getRhBloodType())
                .append("hospitalId", getHospitalId())
                .append("hospitalName", getHospitalName())
                .append("hospitalLevel", getHospitalLevel())
                .append("isDischarge", getIsDischarge())
                .append("patienIdentity", getPatienIdentity())
                .append("bloodTypeS", getBloodTypeS())
                .append("bloodTypeE", getBloodTypeE())
                .append("HEIGHT", getHEIGHT())
                .append("WEIGHT", getWEIGHT())
                .append("newbornDate", getNewbornDate())
                .append("newbornWeight", getNewbornWeight())
                .append("newbornCurrentWeight", getNewbornCurrentWeight())
                .append("isDrugAllergy", getIsDrugAllergy())
                .append("allergyDrugCode", getAllergyDrugCode())
                .append("allergyDrugName", getAllergyDrugName())
                .append("patientPregnant", getPatientPregnant())
                .append("patientLactating", getPatientLactating())
                .append("inBedNo", getInBedNo())
                .append("outBedNo", getOutBedNo())
                .append("imdeptCode", getImdeptCode())
                .append("imdeptName", getImdeptName())
                .append("transferdeptCode", getTransferdeptCode())
                .append("transferdeptName", getTransferdeptName())
                .append("deptCode", getDeptCode())
                .append("deptName", getDeptName())
                .append("doctorGroupCode", getDoctorGroupCode())
                .append("doctorGroupName", getDoctorGroupName())
                .append("doctorCode", getDoctorCode())
                .append("doctorName", getDoctorName())
                .append("hospitalTime", getHospitalTime())
                .append("leaveHospitalType", getLeaveHospitalType())
                .append("isUploadDate", getIsUploadDate())
                .append("admissionDiseaseId", getAdmissionDiseaseId())
                .append("admissionDiseaseName", getAdmissionDiseaseName())
                .append("dischargeDiseaseId", getDischargeDiseaseId())
                .append("dischargeDiseaseName", getDischargeDiseaseName())
                .append("dischargeReason", getDischargeReason())
                .append("TSBLBS", getTSBLBS())
                .append("diagnosePosition1", getDiagnosePosition1())
                .append("diagnosePosition2", getDiagnosePosition2())
                .append("isPathologicalExamination", getIsPathologicalExamination())
                .append("pathologyCode", getPathologyCode())
                .append("isHospitalInfected", getIsHospitalInfected())
                .append("hospitalInfectedCode", getHospitalInfectedCode())
                .append("diseaseType", getDiseaseType())
                .append("specialDiseaseCode", getSpecialDiseaseCode())
                .append("dischargeOutcome", getDischargeOutcome())
                .append("extendData1", getExtendData1())
                .append("extendData2", getExtendData2())
                .append("statusCd", getStatusCd())
                .append("standardGender", getStandardGender())
                .append("standardOccupationName", getStandardOccupationName())
                .append("standardNationality", getStandardNationality())
                .append("standardEthnicity", getStandardEthnicity())
                .append("standardEducation", getStandardEducation())
                .append("standardMaritalStatus", getStandardMaritalStatus())
                .append("standardCertificateType", getStandardCertificateType())
                .append("standardCertificateNo", getStandardCertificateNo())
                .append("standardHealthCardType", getStandardHealthCardType())
                .append("standardInsuranceType", getStandardInsuranceType())
                .append("standardVisitType", getStandardVisitType())
                .append("standardResidenceProvince", getStandardResidenceProvince())
                .append("standardResidenceCity", getStandardResidenceCity())
                .append("standardResidenceCounty", getStandardResidenceCounty())
                .append("standardCurrentAddress", getStandardCurrentAddress())
                .append("standardAboBloodType", getStandardAboBloodType())
                .append("standardRhBloodType", getStandardRhBloodType())
                .append("jsonGender", getJsonGender())
                .append("jsonOccupationName", getJsonOccupationName())
                .append("jsonNationality", getJsonNationality())
                .append("jsonEthnicity", getJsonEthnicity())
                .append("jsonEducation", getJsonEducation())
                .append("jsonMaritalStatus", getJsonMaritalStatus())
                .append("jsonCertificateType", getJsonCertificateType())
                .append("jsonCertificateNo", getJsonCertificateNo())
                .append("jsonHealthCardType", getJsonHealthCardType())
                .append("jsonInsuranceType", getJsonInsuranceType())
                .append("jsonVisitType", getJsonVisitType())
                .append("jsonResidenceProvince1", getJsonResidenceProvince1())
                .append("jsonResidenceCity1", getJsonResidenceCity1())
                .append("jsonResidenceArea1", getJsonResidenceArea1())
                .append("jsonResidenceDetail1", getJsonResidenceDetail1())
                .append("jsonResidenceProvince2", getJsonResidenceProvince2())
                .append("jsonResidenceCity2", getJsonResidenceCity2())
                .append("jsonResidenceArea2", getJsonResidenceArea2())
                .append("jsonResidenceDetail2", getJsonResidenceDetail2())
                .append("jsonResidenceProvince3", getJsonResidenceProvince3())
                .append("jsonResidenceCity3", getJsonResidenceCity3())
                .append("jsonResidenceArea3", getJsonResidenceArea3())
                .append("jsonResidenceDetail3", getJsonResidenceDetail3())
                .append("jsonCurrentAddressProvince", getJsonCurrentAddressProvince())
                .append("jsonCurrentAddressCity", getJsonCurrentAddressCity())
                .append("jsonCurrentAddressArea", getJsonCurrentAddressArea())
                .append("jsonCurrentAddressDetail", getJsonCurrentAddressDetail())
                .append("jsonAboBloodType", getJsonAboBloodType())
                .append("jsonRhBloodType", getJsonRhBloodType())
                .append("yyId", getYyId())
                .append("updateTime", getUpdateTime())
                .append("createTime", getCreateTime())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}
