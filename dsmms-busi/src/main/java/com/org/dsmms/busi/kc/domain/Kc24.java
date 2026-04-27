package com.org.dsmms.busi.kc.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 参保人员住院结算信息对象 kc24
 *
 * @author Captain
 * @date 2022-11-08
 */
public class Kc24 extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 记录kc24_id主键
     */
    private Long kc24Id;

    /**
     * 记录住院号
     */
    @Excel(name = "记录住院号")
    private String akc190;

    /**
     * 记录医疗服务机构编码
     */
    @Excel(name = "记录医疗服务机构编码")
    private String akb020;

    /**
     * 记录医疗服务机构名称
     */
    @Excel(name = "记录医疗服务机构名称")
    private String akb021;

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
     * 社会保障号码
     */
    @Excel(name = "社会保障号码")
    private String aac002;

    /**
     * 记录主要费用结算方式,ATTR_NBR=
     */
    @Excel(name = "记录主要费用结算方式,ATTR_NBR=")
    private String aka105;

    /**
     * 记录本次就诊总费用
     */
    @Excel(name = "记录本次就诊总费用")
    private Long akc264;

    /**
     * 记录按病种结算的费用
     */
    @Excel(name = "记录按病种结算的费用")
    private Long ake089;

    /**
     * 记录本次就诊基本医疗保险统筹基金支付金额
     */
    @Excel(name = "记录本次就诊基本医疗保险统筹基金支付金额")
    private Long ake039;

    /**
     * 记录实际个人自付金额
     */
    @Excel(name = "记录实际个人自付金额")
    private Long akc254;

    /**
     * 记录本次就诊大额医疗费用补助基金支付金额
     */
    @Excel(name = "记录本次就诊大额医疗费用补助基金支付金额")
    private Long ake029;

    /**
     * 记录本次就诊公务员医疗补助基金支付金额
     */
    @Excel(name = "记录本次就诊公务员医疗补助基金支付金额")
    private Long ake035;

    /**
     * 记录本次就诊企业补充医疗保险基金支付金额
     */
    @Excel(name = "记录本次就诊企业补充医疗保险基金支付金额")
    private Long ake026;

    /**
     * 记录本次就诊政策范围外个人自费金额
     */
    @Excel(name = "记录本次就诊政策范围外个人自费金额")
    private Long akc253;

    /**
     * 记录其他补助基金支出
     */
    @Excel(name = "记录其他补助基金支出")
    private Long ake072;

    /**
     * 记录就诊记录号，住院流水号，唯一
     */
    @Excel(name = "记录就诊记录号，住院流水号，唯一")
    private String aaz217;

    /**
     * 记录本次就诊政策范围内个人自付金额
     */
    @Excel(name = "记录本次就诊政策范围内个人自付金额")
    private Long bkn633;

    /**
     * 记录批次号id
     */
    @Excel(name = "记录批次号id")
    private String batnumer;

    /**
     * 记录入院科别代码
     */
    @Excel(name = "记录入院科别代码")
    private String rykbdm;

    /**
     * 记录入院科别名称
     */
    @Excel(name = "记录入院科别名称")
    private String rykbmc;

    /**
     * 记录出院科别代码
     */
    @Excel(name = "记录出院科别代码")
    private String cykbdm;

    /**
     * 记录出院科别名称
     */
    @Excel(name = "记录出院科别名称")
    private String cykbmc;

    /**
     * 记录结算时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "记录结算时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date akc194;

    /**
     * 记录上传时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "记录上传时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date sbmtTmstmp;

    /**
     * 记录有效状态,系统内自用接口可以没有
     */
    @Excel(name = "记录有效状态,系统内自用接口可以没有")
    private Long aae100;

    /**
     * 记录医院生成时间,yyyy-mm-dd hh24:mi:ss,系统内自用接口可以没有
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "记录医院生成时间,yyyy-mm-dd hh24:mi:ss,系统内自用接口可以没有", width = 30, dateFormat = "yyyy-MM-dd")
    private Date yyscsj;

    /**
     * 记录实际住院天数
     */
    @Excel(name = "记录实际住院天数")
    private Long sjzyts;

    /**
     * 记录险种类型
     */
    @Excel(name = "记录险种类型")
    private String aae140;

    /**
     * 记录数据分类
     */
    @Excel(name = "记录数据分类")
    private String dataType;

    /**
     * 记录延期标识
     */
    @Excel(name = "记录延期标识")
    private String delayFlag;

    public void setKc24Id(Long kc24Id) {
        this.kc24Id = kc24Id;
    }

    public Long getKc24Id() {
        return kc24Id;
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

    public void setAka105(String aka105) {
        this.aka105 = aka105;
    }

    public String getAka105() {
        return aka105;
    }

    public void setAkc264(Long akc264) {
        this.akc264 = akc264;
    }

    public Long getAkc264() {
        return akc264;
    }

    public void setAke089(Long ake089) {
        this.ake089 = ake089;
    }

    public Long getAke089() {
        return ake089;
    }

    public void setAke039(Long ake039) {
        this.ake039 = ake039;
    }

    public Long getAke039() {
        return ake039;
    }

    public void setAkc254(Long akc254) {
        this.akc254 = akc254;
    }

    public Long getAkc254() {
        return akc254;
    }

    public void setAke029(Long ake029) {
        this.ake029 = ake029;
    }

    public Long getAke029() {
        return ake029;
    }

    public void setAke035(Long ake035) {
        this.ake035 = ake035;
    }

    public Long getAke035() {
        return ake035;
    }

    public void setAke026(Long ake026) {
        this.ake026 = ake026;
    }

    public Long getAke026() {
        return ake026;
    }

    public void setAkc253(Long akc253) {
        this.akc253 = akc253;
    }

    public Long getAkc253() {
        return akc253;
    }

    public void setAke072(Long ake072) {
        this.ake072 = ake072;
    }

    public Long getAke072() {
        return ake072;
    }

    public void setAaz217(String aaz217) {
        this.aaz217 = aaz217;
    }

    public String getAaz217() {
        return aaz217;
    }

    public void setBkn633(Long bkn633) {
        this.bkn633 = bkn633;
    }

    public Long getBkn633() {
        return bkn633;
    }

    public void setBatnumer(String batnumer) {
        this.batnumer = batnumer;
    }

    public String getBatnumer() {
        return batnumer;
    }

    public void setRykbdm(String rykbdm) {
        this.rykbdm = rykbdm;
    }

    public String getRykbdm() {
        return rykbdm;
    }

    public void setRykbmc(String rykbmc) {
        this.rykbmc = rykbmc;
    }

    public String getRykbmc() {
        return rykbmc;
    }

    public void setCykbdm(String cykbdm) {
        this.cykbdm = cykbdm;
    }

    public String getCykbdm() {
        return cykbdm;
    }

    public void setCykbmc(String cykbmc) {
        this.cykbmc = cykbmc;
    }

    public String getCykbmc() {
        return cykbmc;
    }

    public void setAkc194(Date akc194) {
        this.akc194 = akc194;
    }

    public Date getAkc194() {
        return akc194;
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

    public void setYyscsj(Date yyscsj) {
        this.yyscsj = yyscsj;
    }

    public Date getYyscsj() {
        return yyscsj;
    }

    public void setSjzyts(Long sjzyts) {
        this.sjzyts = sjzyts;
    }

    public Long getSjzyts() {
        return sjzyts;
    }

    public void setAae140(String aae140) {
        this.aae140 = aae140;
    }

    public String getAae140() {
        return aae140;
    }

    public void setDataType(String dataType) {
        this.dataType = dataType;
    }

    public String getDataType() {
        return dataType;
    }

    public void setDelayFlag(String delayFlag) {
        this.delayFlag = delayFlag;
    }

    public String getDelayFlag() {
        return delayFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("kc24Id", getKc24Id())
                .append("akc190", getAkc190())
                .append("akb020", getAkb020())
                .append("akb021", getAkb021())
                .append("aab301", getAab301())
                .append("aac001", getAac001())
                .append("aac002", getAac002())
                .append("aka105", getAka105())
                .append("akc264", getAkc264())
                .append("ake089", getAke089())
                .append("ake039", getAke039())
                .append("akc254", getAkc254())
                .append("ake029", getAke029())
                .append("ake035", getAke035())
                .append("ake026", getAke026())
                .append("akc253", getAkc253())
                .append("ake072", getAke072())
                .append("aaz217", getAaz217())
                .append("bkn633", getBkn633())
                .append("batnumer", getBatnumer())
                .append("rykbdm", getRykbdm())
                .append("rykbmc", getRykbmc())
                .append("cykbdm", getCykbdm())
                .append("cykbmc", getCykbmc())
                .append("akc194", getAkc194())
                .append("sbmtTmstmp", getSbmtTmstmp())
                .append("aae100", getAae100())
                .append("yyscsj", getYyscsj())
                .append("sjzyts", getSjzyts())
                .append("aae140", getAae140())
                .append("dataType", getDataType())
                .append("delayFlag", getDelayFlag())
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
