package com.org.dsmms.busi.kc.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 参保人员住院信息对象 kc21
 *
 * @author Captain
 * @date 2022-11-08
 */
public class Kc21 extends BaseEntity {
    /**
     * 记录id主键
     */
    private Long kc21Id;

    /**
     * 记录住院号,医院实际住院号，若为空时传-
     */
    @Excel(name = "记录住院号,医院实际住院号，若为空时传-")
    private String akc190;

    /**
     * 记录医疗服务机构编码,医保结算系统定点医疗机构的编码
     */
    @Excel(name = "记录医疗服务机构编码,医保结算系统定点医疗机构的编码")
    private String akb020;

    /**
     * 记录医院等级
     */
    @Excel(name = "记录医院等级")
    private String akb021;

    /**
     * 记录医院等级,ATTR_NBR=
     */
    @Excel(name = "记录医院等级,ATTR_NBR=")
    private String aka101;

    /**
     * 记录行政区划代码
     */
    @Excel(name = "记录行政区划代码")
    private String aab301;

    /**
     * 记录个人编号,医疗证号
     */
    @Excel(name = "记录个人编号,医疗证号")
    private String aac001;

    /**
     * 记录社会保障号码
     */
    @Excel(name = "记录社会保障号码")
    private String aac002;

    /**
     * 记录姓名,人员姓名
     */
    @Excel(name = "记录姓名,人员姓名")
    private String aac003;

    /**
     * 记录性别,ATTR_NBR=
     */
    @Excel(name = "记录性别,ATTR_NBR=")
    private String aac004;

    /**
     * 记录出生日期,yyyyMMdd
     */
    @Excel(name = "记录出生日期,yyyyMMdd")
    private String aac006;

    /**
     * 记录险种类型,ATTR_NBR=
     */
    @Excel(name = "记录险种类型,ATTR_NBR=")
    private String aae140;

    /**
     * 记录入院日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "记录入院日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date aae030;

    /**
     * 记录出院日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "记录出院日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date aae031;

    /**
     * 记录就诊方式,ATTR_NBR=
     */
    @Excel(name = "记录就诊方式,ATTR_NBR=")
    private String aka078;

    /**
     * 记录出院主要疾病诊断名称,医保字典中诊断名称
     */
    @Excel(name = "记录出院主要疾病诊断名称,医保字典中诊断名称")
    private String akc185;

    /**
     * 记录出院主要疾病诊断编码,医保字典中诊断编码
     */
    @Excel(name = "记录出院主要疾病诊断编码,医保字典中诊断编码")
    private String akc196;

    /**
     * 记录出院次要疾病诊断名称1,医保字典中诊断名称
     */
    @Excel(name = "记录出院次要疾病诊断名称1,医保字典中诊断名称")
    private String akc186;

    /**
     * 记录出院主要疾病诊断编码1,医保字典中诊断编码
     */
    @Excel(name = "记录出院主要疾病诊断编码1,医保字典中诊断编码")
    private String akc188;

    /**
     * 记录出院次要疾病诊断名称2,医保字典中诊断名称
     */
    @Excel(name = "记录出院次要疾病诊断名称2,医保字典中诊断名称")
    private String akc187;

    /**
     * 记录出院主要疾病诊断编码2,医保字典中诊断编码
     */
    @Excel(name = "记录出院主要疾病诊断编码2,医保字典中诊断编码")
    private String akc189;

    /**
     * 记录就诊记录号，住院流水号，唯一
     */
    @Excel(name = "记录就诊记录号，住院流水号，唯一")
    private String aaz217;

    /**
     * 记录患者ID，病案号
     */
    @Excel(name = "记录患者ID，病案号")
    private String patSn;

    /**
     * 记录就诊ID,住院次或者住院流水，唯一
     */
    @Excel(name = "记录就诊ID,住院次或者住院流水，唯一")
    private String visSn;

    /**
     * 记录结算时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "记录结算时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date akc194;

    /**
     * 记录待遇类型,ATTR_NBR=
     */
    @Excel(name = "记录待遇类型,ATTR_NBR=")
    private String bka006;

    /**
     * 记录就诊类别,ATTR_NBR=
     */
    @Excel(name = "记录就诊类别,ATTR_NBR=")
    private String jzlb;

    /**
     * 记录批次号id
     */
    @Excel(name = "记录批次号id")
    private String batnumer;

    /**
     * 记录上传时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "记录上传时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date sbmtTmstmp;

    /**
     * 记录有效状态
     */
    @Excel(name = "记录有效状态")
    private Long aae100;

    /**
     * 记录状态
     */
    @Excel(name = "记录状态")
    private Long kc21Status;

    /**
     * 记录数据状态
     */
    @Excel(name = "记录数据状态")
    private String dataStatus;

    /**
     * 记录医院生成时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "记录医院生成时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date yyscsj;

    public void setKc21Id(Long kc21Id) {
        this.kc21Id = kc21Id;
    }

    public Long getKc21Id() {
        return kc21Id;
    }

    public void setAkc190(String akc190) {
        this.akc190 = akc190;
    }

    public String getAkc190() {
        return akc190;
    }

    public void setAkb020(String akb020) {
        this.akb020 = akb020;
    }

    public String getAkb020() {
        return akb020;
    }

    public void setAkb021(String akb021) {
        this.akb021 = akb021;
    }

    public String getAkb021() {
        return akb021;
    }

    public void setAka101(String aka101) {
        this.aka101 = aka101;
    }

    public String getAka101() {
        return aka101;
    }

    public void setAab301(String aab301) {
        this.aab301 = aab301;
    }

    public String getAab301() {
        return aab301;
    }

    public void setAac001(String aac001) {
        this.aac001 = aac001;
    }

    public String getAac001() {
        return aac001;
    }

    public void setAac002(String aac002) {
        this.aac002 = aac002;
    }

    public String getAac002() {
        return aac002;
    }

    public void setAac003(String aac003) {
        this.aac003 = aac003;
    }

    public String getAac003() {
        return aac003;
    }

    public void setAac004(String aac004) {
        this.aac004 = aac004;
    }

    public String getAac004() {
        return aac004;
    }

    public void setAac006(String aac006) {
        this.aac006 = aac006;
    }

    public String getAac006() {
        return aac006;
    }

    public void setAae140(String aae140) {
        this.aae140 = aae140;
    }

    public String getAae140() {
        return aae140;
    }

    public void setAae030(Date aae030) {
        this.aae030 = aae030;
    }

    public Date getAae030() {
        return aae030;
    }

    public void setAae031(Date aae031) {
        this.aae031 = aae031;
    }

    public Date getAae031() {
        return aae031;
    }

    public void setAka078(String aka078) {
        this.aka078 = aka078;
    }

    public String getAka078() {
        return aka078;
    }

    public void setAkc185(String akc185) {
        this.akc185 = akc185;
    }

    public String getAkc185() {
        return akc185;
    }

    public void setAkc196(String akc196) {
        this.akc196 = akc196;
    }

    public String getAkc196() {
        return akc196;
    }

    public void setAkc186(String akc186) {
        this.akc186 = akc186;
    }

    public String getAkc186() {
        return akc186;
    }

    public void setAkc188(String akc188) {
        this.akc188 = akc188;
    }

    public String getAkc188() {
        return akc188;
    }

    public void setAkc187(String akc187) {
        this.akc187 = akc187;
    }

    public String getAkc187() {
        return akc187;
    }

    public void setAkc189(String akc189) {
        this.akc189 = akc189;
    }

    public String getAkc189() {
        return akc189;
    }

    public void setAaz217(String aaz217) {
        this.aaz217 = aaz217;
    }

    public String getAaz217() {
        return aaz217;
    }

    public void setPatSn(String patSn) {
        this.patSn = patSn;
    }

    public String getPatSn() {
        return patSn;
    }

    public void setVisSn(String visSn) {
        this.visSn = visSn;
    }

    public String getVisSn() {
        return visSn;
    }

    public void setAkc194(Date akc194) {
        this.akc194 = akc194;
    }

    public Date getAkc194() {
        return akc194;
    }

    public void setBka006(String bka006) {
        this.bka006 = bka006;
    }

    public String getBka006() {
        return bka006;
    }

    public void setJzlb(String jzlb) {
        this.jzlb = jzlb;
    }

    public String getJzlb() {
        return jzlb;
    }

    public void setBatnumer(String batnumer) {
        this.batnumer = batnumer;
    }

    public String getBatnumer() {
        return batnumer;
    }

    public void setSbmtTmstmp(Date sbmtTmstmp) {
        this.sbmtTmstmp = sbmtTmstmp;
    }

    public Date getSbmtTmstmp() {
        return sbmtTmstmp;
    }

    public void setAae100(Long aae100) {
        this.aae100 = aae100;
    }

    public Long getAae100() {
        return aae100;
    }

    public void setKc21Status(Long kc21Status) {
        this.kc21Status = kc21Status;
    }

    public Long getKc21Status() {
        return kc21Status;
    }

    public void setDataStatus(String dataStatus) {
        this.dataStatus = dataStatus;
    }

    public String getDataStatus() {
        return dataStatus;
    }

    public void setYyscsj(Date yyscsj) {
        this.yyscsj = yyscsj;
    }

    public Date getYyscsj() {
        return yyscsj;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("kc21Id", getKc21Id())
                .append("akc190", getAkc190())
                .append("akb020", getAkb020())
                .append("akb021", getAkb021())
                .append("aka101", getAka101())
                .append("aab301", getAab301())
                .append("aac001", getAac001())
                .append("aac002", getAac002())
                .append("aac003", getAac003())
                .append("aac004", getAac004())
                .append("aac006", getAac006())
                .append("aae140", getAae140())
                .append("aae030", getAae030())
                .append("aae031", getAae031())
                .append("aka078", getAka078())
                .append("akc185", getAkc185())
                .append("akc196", getAkc196())
                .append("akc186", getAkc186())
                .append("akc188", getAkc188())
                .append("akc187", getAkc187())
                .append("akc189", getAkc189())
                .append("aaz217", getAaz217())
                .append("patSn", getPatSn())
                .append("visSn", getVisSn())
                .append("akc194", getAkc194())
                .append("bka006", getBka006())
                .append("jzlb", getJzlb())
                .append("batnumer", getBatnumer())
                .append("sbmtTmstmp", getSbmtTmstmp())
                .append("aae100", getAae100())
                .append("kc21Status", getKc21Status())
                .append("dataStatus", getDataStatus())
                .append("yyscsj", getYyscsj())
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
