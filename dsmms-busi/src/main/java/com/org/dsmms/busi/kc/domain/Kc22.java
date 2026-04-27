package com.org.dsmms.busi.kc.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 参保人员医疗服务明细信息对象 kc22
 *
 * @author Captain
 * @date 2022-11-08
 */
public class Kc22 extends BaseEntity {
    /**
     * 记录id主键
     */
    private Long kc22Id;

    /**
     * 记录单据号,结算发票号
     */
    @Excel(name = "记录单据号,结算发票号")
    private String aae072;

    /**
     * 记录住院号,医院实际住院号
     */
    @Excel(name = "记录住院号,医院实际住院号")
    private String akc190;

    /**
     * 记录医疗服务机构编码,医保结算系统定点医疗机构的编码
     */
    @Excel(name = "记录医疗服务机构编码,医保结算系统定点医疗机构的编码")
    private String akb020;

    /**
     * 记录id主键
     */
    @Excel(name = "记录id主键")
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
     * 记录社保三大目录统一编码
     */
    @Excel(name = "记录社保三大目录统一编码")
    private String ake001;

    /**
     * 记录社保三大目录名称
     */
    @Excel(name = "记录社保三大目录名称")
    private String ake002;

    /**
     * 记录三大目录类别,ATTR_NBR=
     */
    @Excel(name = "记录三大目录类别,ATTR_NBR=")
    private String ake003;

    /**
     * 记录医疗机构三大目录编码
     */
    @Excel(name = "记录医疗机构三大目录编码")
    private String ake005;

    /**
     * 记录医疗机构三大目录名称
     */
    @Excel(name = "记录医疗机构三大目录名称")
    private String ake006;

    /**
     * 记录医疗发票项目类别,ATTR_NBR=
     */
    @Excel(name = "记录医疗发票项目类别,ATTR_NBR=")
    private String aka063;

    /**
     * 记录费用发生日期,yyyyMMdd
     */
    @Excel(name = "记录费用发生日期,yyyyMMdd")
    private String ake007;

    /**
     * 记录计价单位,ATTR_NBR=
     */
    @Excel(name = "记录计价单位,ATTR_NBR=")
    private String aka052;

    /**
     * 记录单价
     */
    @Excel(name = "记录单价")
    private Long akc225;

    /**
     * 记录数量
     */
    @Excel(name = "记录数量")
    private Long akc226;

    /**
     * 记录药品剂量单位,药品项目必填
     */
    @Excel(name = "记录药品剂量单位,药品项目必填")
    private String aka067;

    /**
     * 记录剂型,药品项目必填
     */
    @Excel(name = "记录剂型,药品项目必填")
    private String aka070;

    /**
     * 记录规格,药品项目必填
     */
    @Excel(name = "记录规格,药品项目必填")
    private String aka074;

    /**
     * 记录金额
     */
    @Excel(name = "记录金额")
    private Long aae019;

    /**
     * 记录超限价自付金额,超限价项目必填
     */
    @Excel(name = "记录超限价自付金额,超限价项目必填")
    private Long akc268;

    /**
     * 记录自付金额
     */
    @Excel(name = "记录自付金额")
    private Long akc228;

    /**
     * 记录就诊记录号，住院流水号，唯一
     */
    @Excel(name = "记录就诊记录号，住院流水号，唯一")
    private String aaz217;

    /**
     * 记录术语类型，费用项类型，系统内提供
     */
    @Excel(name = "记录术语类型，费用项类型，系统内提供")
    private String terminologyType;

    /**
     * 记录术语编码，费用项编码，系统内提供
     */
    @Excel(name = "记录术语编码，费用项编码，系统内提供")
    private String terminologyCode;

    /**
     * 记录术语名称，费用项名称，系统内提供
     */
    @Excel(name = "记录术语名称，费用项名称，系统内提供")
    private String terminologyName;

    /**
     * 记录结算时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "记录结算时间" , width = 30, dateFormat = "yyyy-MM-dd")
    private Date akc194;

    /**
     * 记录医保费用分类,ATTR_NBR=
     */
    @Excel(name = "记录医保费用分类,ATTR_NBR=")
    private String aka065;

    /**
     * 记录主治医师
     */
    @Excel(name = "记录主治医师")
    private String zzys;

    /**
     * 记录入院科别
     */
    @Excel(name = "记录入院科别")
    private String rykb;

    /**
     * 记录出院科别
     */
    @Excel(name = "记录出院科别")
    private String cykb;

    /**
     * 记录批次号id
     */
    @Excel(name = "记录批次号id")
    private String batnumer;

    /**
     * 记录医院生成时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "记录医院生成时间" , width = 30, dateFormat = "yyyy-MM-dd")
    private Date yyscsj;

    /**
     * 记录上传时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "记录上传时间" , width = 30, dateFormat = "yyyy-MM-dd")
    private Date sbmtTmstmp;

    /**
     * 记录有效状态,系统内自用接口可以没有
     */
    @Excel(name = "记录有效状态,系统内自用接口可以没有")
    private Long aae100;

    public Long getKc22Id() {
        return kc22Id;
    }

    public void setKc22Id(Long kc22Id) {
        this.kc22Id = kc22Id;
    }

    public void setAae072(String aae072) {
        this.aae072 = aae072;
    }

    public String getAae072() {
        return aae072;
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

    public void setAke001(String ake001) {
        this.ake001 = ake001;
    }

    public String getAke001() {
        return ake001;
    }

    public void setAke002(String ake002) {
        this.ake002 = ake002;
    }

    public String getAke002() {
        return ake002;
    }

    public void setAke003(String ake003) {
        this.ake003 = ake003;
    }

    public String getAke003() {
        return ake003;
    }

    public void setAke005(String ake005) {
        this.ake005 = ake005;
    }

    public String getAke005() {
        return ake005;
    }

    public void setAke006(String ake006) {
        this.ake006 = ake006;
    }

    public String getAke006() {
        return ake006;
    }

    public void setAka063(String aka063) {
        this.aka063 = aka063;
    }

    public String getAka063() {
        return aka063;
    }

    public void setAke007(String ake007) {
        this.ake007 = ake007;
    }

    public String getAke007() {
        return ake007;
    }

    public void setAka052(String aka052) {
        this.aka052 = aka052;
    }

    public String getAka052() {
        return aka052;
    }

    public void setAkc225(Long akc225) {
        this.akc225 = akc225;
    }

    public Long getAkc225() {
        return akc225;
    }

    public void setAkc226(Long akc226) {
        this.akc226 = akc226;
    }

    public Long getAkc226() {
        return akc226;
    }

    public void setAka067(String aka067) {
        this.aka067 = aka067;
    }

    public String getAka067() {
        return aka067;
    }

    public void setAka070(String aka070) {
        this.aka070 = aka070;
    }

    public String getAka070() {
        return aka070;
    }

    public void setAka074(String aka074) {
        this.aka074 = aka074;
    }

    public String getAka074() {
        return aka074;
    }

    public void setAae019(Long aae019) {
        this.aae019 = aae019;
    }

    public Long getAae019() {
        return aae019;
    }

    public void setAkc268(Long akc268) {
        this.akc268 = akc268;
    }

    public Long getAkc268() {
        return akc268;
    }

    public void setAkc228(Long akc228) {
        this.akc228 = akc228;
    }

    public Long getAkc228() {
        return akc228;
    }

    public void setAaz217(String aaz217) {
        this.aaz217 = aaz217;
    }

    public String getAaz217() {
        return aaz217;
    }

    public void setTerminologyType(String terminologyType) {
        this.terminologyType = terminologyType;
    }

    public String getTerminologyType() {
        return terminologyType;
    }

    public void setTerminologyCode(String terminologyCode) {
        this.terminologyCode = terminologyCode;
    }

    public String getTerminologyCode() {
        return terminologyCode;
    }

    public void setTerminologyName(String terminologyName) {
        this.terminologyName = terminologyName;
    }

    public String getTerminologyName() {
        return terminologyName;
    }

    public void setAkc194(Date akc194) {
        this.akc194 = akc194;
    }

    public Date getAkc194() {
        return akc194;
    }

    public void setAka065(String aka065) {
        this.aka065 = aka065;
    }

    public String getAka065() {
        return aka065;
    }

    public void setZzys(String zzys) {
        this.zzys = zzys;
    }

    public String getZzys() {
        return zzys;
    }

    public void setRykb(String rykb) {
        this.rykb = rykb;
    }

    public String getRykb() {
        return rykb;
    }

    public void setCykb(String cykb) {
        this.cykb = cykb;
    }

    public String getCykb() {
        return cykb;
    }

    public void setBatnumer(String batnumer) {
        this.batnumer = batnumer;
    }

    public String getBatnumer() {
        return batnumer;
    }

    public void setYyscsj(Date yyscsj) {
        this.yyscsj = yyscsj;
    }

    public Date getYyscsj() {
        return yyscsj;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("kc22Id" , getKc22Id())
                .append("aae072" , getAae072())
                .append("akc190" , getAkc190())
                .append("akb020" , getAkb020())
                .append("aka101" , getAka101())
                .append("aab301" , getAab301())
                .append("aac001" , getAac001())
                .append("ake001" , getAke001())
                .append("ake002" , getAke002())
                .append("ake003" , getAke003())
                .append("ake005" , getAke005())
                .append("ake006" , getAke006())
                .append("aka063" , getAka063())
                .append("ake007" , getAke007())
                .append("aka052" , getAka052())
                .append("akc225" , getAkc225())
                .append("akc226" , getAkc226())
                .append("aka067" , getAka067())
                .append("aka070" , getAka070())
                .append("aka074" , getAka074())
                .append("aae019" , getAae019())
                .append("akc268" , getAkc268())
                .append("akc228" , getAkc228())
                .append("aaz217" , getAaz217())
                .append("terminologyType" , getTerminologyType())
                .append("terminologyCode" , getTerminologyCode())
                .append("terminologyName" , getTerminologyName())
                .append("akc194" , getAkc194())
                .append("aka065" , getAka065())
                .append("zzys" , getZzys())
                .append("rykb" , getRykb())
                .append("cykb" , getCykb())
                .append("batnumer" , getBatnumer())
                .append("yyscsj" , getYyscsj())
                .append("sbmtTmstmp" , getSbmtTmstmp())
                .append("aae100" , getAae100())
                .append("statusCd" , getStatusCd())
                .append("createDate" , getCreateDate())
                .append("statusDate" , getStatusDate())
                .append("updateDate" , getUpdateDate())
                .append("createStaff" , getCreateStaff())
                .append("updateStaff" , getUpdateStaff())
                .append("REMARK" , getRemark())
                .append("kc22Id", getKc22Id())
                .append("aae072", getAae072())
                .append("akc190", getAkc190())
                .append("akb020", getAkb020())
                .append("aka101", getAka101())
                .append("aab301", getAab301())
                .append("aac001", getAac001())
                .append("ake001", getAke001())
                .append("ake002", getAke002())
                .append("ake003", getAke003())
                .append("ake005", getAke005())
                .append("ake006", getAke006())
                .append("aka063", getAka063())
                .append("ake007", getAke007())
                .append("aka052", getAka052())
                .append("akc225", getAkc225())
                .append("akc226", getAkc226())
                .append("aka067", getAka067())
                .append("aka070", getAka070())
                .append("aka074", getAka074())
                .append("aae019", getAae019())
                .append("akc268", getAkc268())
                .append("akc228", getAkc228())
                .append("aaz217", getAaz217())
                .append("terminologyType", getTerminologyType())
                .append("terminologyCode", getTerminologyCode())
                .append("terminologyName", getTerminologyName())
                .append("akc194", getAkc194())
                .append("aka065", getAka065())
                .append("zzys", getZzys())
                .append("rykb", getRykb())
                .append("cykb", getCykb())
                .append("batnumer", getBatnumer())
                .append("yyscsj", getYyscsj())
                .append("sbmtTmstmp", getSbmtTmstmp())
                .append("aae100", getAae100())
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
