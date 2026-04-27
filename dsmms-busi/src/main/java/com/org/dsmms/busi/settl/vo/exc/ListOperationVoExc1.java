package com.org.dsmms.busi.settl.vo.exc;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.org.dsmms.common.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @author 不知名小卒
 * @create 2023-02-24 16:24
 * @Describe
 */
@Data
public class ListOperationVoExc1 {

    /**
     * 就诊流水号
     */
    @ApiModelProperty("就诊流水号")
    @Excel(name = "就诊流水号")
    private String admissionNo;

    /**
     * 麻醉方式字典表
     */
    @ApiModelProperty("麻醉方式字典表")
    @Excel(name = "麻醉方式字典表")
    private String anaesthesiaType;

    /**
     * 麻醉师编码
     */
    @ApiModelProperty("麻醉师编码")
    @Excel(name = "麻醉师编码")
    private String anesthesiologistCode;
    /**
     * 麻醉师姓名
     */
    @ApiModelProperty("麻醉师姓名")
    @Excel(name = "麻醉师姓名")
    private String anesthesiologistName;

    /**
     * 手术并发症编码
     */
    @ApiModelProperty("手术并发症编码")
    @Excel(name = "手术并发症编码")
    private String complicationCode;


    /**
     * 手术并发症名称
     */
    @ApiModelProperty("手术并发症名称")
    @Excel(name = "手术并发症名称")
    private String complicationName;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date createDate;

    /**
     * 手术医师编码
     */
    @ApiModelProperty("手术医师编码")
    @Excel(name = "手术医师编码")
    private String operationDoctorCode;

    /**
     * 手术医师姓名
     */
    @ApiModelProperty("手术医师姓名")
    @Excel(name = "手术医师姓名")
    private String operationDoctorName;

    /**
     * 手术医师I助编码
     */
    @ApiModelProperty("手术医师I助编码")
    @Excel(name = "手术医师I助编码")
    private String firstOperdoctorcode;

    /**
     * 手术医师I助姓名
     */
    @ApiModelProperty("手术医师I助姓名")
    @Excel(name = "手术医师I助姓名")
    private String firstOperdoctorname;

    /**
     * 手术医师II助编码
     */
    @ApiModelProperty("手术医师II助编码")
    @Excel(name = "手术医师II助编码")
    private String secondOperdoctorcode;

    /**
     * 手术医师II助姓名
     */
    @ApiModelProperty("手术医师II助姓名")
    @Excel(name = "手术医师II助姓名")
    private String secondOperdoctorname;
    /**
     * 是否有手术并发症(0否，1是)
     */
    @ApiModelProperty("是否有手术并发症(0否，1是)")
    @Excel(name = "是否有手术并发症(0否，1是)")
    private String isComplication;

    /**
     * 数据行唯一记录
     */
    private Long listOperationId;

    /**
     * 数据行唯一记录
     */
    private Long listOperationDetailId;

    /**
     * 手术编码
     */
    @ApiModelProperty("手术编码")
    @Excel(name = "手术编码")
    private String operationCode;

    /**
     * 手术名称
     */
    @ApiModelProperty("手术名称")
    @Excel(name = "手术名称")
    private String operationName;
    /**
     * 参考手术切口愈合等级字典
     */
    @ApiModelProperty("参考手术切口愈合等级字典")
    @Excel(name = "参考手术切口愈合等级字典")
    private String operationHealClass;

    /**
     * 参考手术切口分类
     */
    @ApiModelProperty("参考手术切口分类")
    @Excel(name = "参考手术切口分类")
    private String operationIncisionClass;
    /**
     * 参考手术等级字典表
     */
    @ApiModelProperty("参考手术等级字典表")
    @Excel(name = "参考手术等级字典表")
    private String operationLevel;
    /**
     * 指本条记录的是第几个手术
     */
    @ApiModelProperty("指本条记录的是第几个手术")
    @Excel(name = "指本条记录的是第几个手术")
    private String operationNo;
    /**
     * 医院的手术记录序号
     */
    @ApiModelProperty("医院的手术记录序号")
    @Excel(name = "医院的手术记录序号")
    private String operationRecordNo;
    /**
     * 主次标识，0-非主手术；1-主手术;一次手术记录，有且只有一个主手术
     */
    @ApiModelProperty("主次标识，0-非主手术；1-主手术;一次手术记录，有且只有一个主手术")
    private String isMajorIden;

    /**
     * 手术执行日期时间（精确到秒）
     */
    @ApiModelProperty("手术执行日期时间（精确到秒）")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "手术执行日期时间", readConverterExp = "精=确到秒")
    private Date operationDate;

    /**
     * 手术执行结束时间(精确到秒)等于开始时间
     */
    @ApiModelProperty("手术执行结束时间(精确到秒)等于开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "手术执行结束时间(精确到秒)等于开始时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date operationFinishDate;


}
