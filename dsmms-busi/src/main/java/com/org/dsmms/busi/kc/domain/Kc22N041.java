package com.org.dsmms.busi.kc.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 出院（在院）患者费用明细信息对象 kc22_n041
 *
 * @author Captain
 * @date 2023-12-03
 */
public class Kc22N041 extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 记录主键
     */
    private Long kc22N041Id;

    /**
     * kc22_index
     */
    private String kc22Index;

    /**
     * 单据号
     */
    private String aae072;

    /**
     * 住院号
     */
    private String akc190;

    /**
     * 医疗服务机构编码
     */
    private String akb020;

    /**
     * 行政区划代码
     */
    private String aab301;

    /**
     * 个人编号
     */
    private String aac001;

    /**
     * 社保三大目录统一编码
     */
    private String ake001;

    /**
     * 社保三大目录名称
     */
    private String ake002;

    /**
     * 三大目录类别
     */
    private String ake003;

    /**
     * 医疗机构三大目录编码
     */
    private String ake005;

    /**
     * 医疗机构三大目录名称
     */
    private String ake006;

    /**
     * 医疗发票项目类别
     */
    private String aka063;

    /**
     * 费用发生日期
     */
    private String ake007;

    /**
     * 计价单位
     */
    private String aka052;

    /**
     * 单价
     */
    private BigDecimal akc225;

    /**
     * 数量
     */
    private String akc226;

    /**
     * 药品剂量单位
     */
    private String aka067;

    /**
     * 剂型
     */
    private String aka070;

    /**
     * 规格
     */
    private String aka074;

    /**
     * 金额
     */
    private BigDecimal aae019;

    /**
     * 超限价自付金额
     */
    private BigDecimal akc268;

    /**
     * 自付金额
     */
    private BigDecimal akc228;

    /**
     * 就诊记录号
     */
    private String aaz217;

    /**
     * 术语类型
     */
    private String terminologyType;

    /**
     * 术语编码
     */
    private String terminologyCode;

    /**
     * 术语名称
     */
    private String terminologyName;

    /**
     * 结算时间
     */
    private String akc194;

    /**
     * 医保费用分类
     */
    private String aka065;

    /**
     * 主治医师
     */
    private String zzys;

    /**
     * 入院科别
     */
    private String rykb;

    /**
     * 出院科别
     */
    private String cykb;

    /**
     * 批次号ID
     */
    private String batnumer;

    /**
     * 上传时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date sbmtTmstmp;

    /**
     * 有效状态
     */
    private Long aae100;

    /**
     * 编码员
     */
    private String createStaff;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createDate;

    /**
     * 确认上传标记
     */
    private String isUpload;

    /**
     * 作废标记
     */
    private String isValid;

    /**
     * 作废操作人
     */
    private String operator;

    /**
     * 作废操作时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date operatingDate;

    /**
     * 外部标识字段
     */
    private String yyId;

    /**
     * 记录的修改时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updateDate;

    /**
     * 记录的修改员工
     */
    private String updateStaff;

    public void setKc22N041Id(Long kc22N041Id) {
        this.kc22N041Id = kc22N041Id;
    }

    public Long getKc22N041Id() {
        return kc22N041Id;
    }

    public void setKc22Index(String kc22Index) {
        this.kc22Index = kc22Index;
    }

    public String getKc22Index() {
        return kc22Index;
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

    public void setAkc225(BigDecimal akc225) {
        this.akc225 = akc225;
    }

    public BigDecimal getAkc225() {
        return akc225;
    }

    public void setAkc226(String akc226) {
        this.akc226 = akc226;
    }

    public String getAkc226() {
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

    public void setAae019(BigDecimal aae019) {
        this.aae019 = aae019;
    }

    public BigDecimal getAae019() {
        return aae019;
    }

    public void setAkc268(BigDecimal akc268) {
        this.akc268 = akc268;
    }

    public BigDecimal getAkc268() {
        return akc268;
    }

    public void setAkc228(BigDecimal akc228) {
        this.akc228 = akc228;
    }

    public BigDecimal getAkc228() {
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

    public void setAkc194(String akc194) {
        this.akc194 = akc194;
    }

    public String getAkc194() {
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

    public void setCreateStaff(String createStaff) {
        this.createStaff = createStaff;
    }

    public String getCreateStaff() {
        return createStaff;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public Date getCreateDate() {
        return createDate;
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

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public String getOperator() {
        return operator;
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

    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }

    public Date getUpdateDate() {
        return updateDate;
    }

    public void setUpdateStaff(String updateStaff) {
        this.updateStaff = updateStaff;
    }

    public String getUpdateStaff() {
        return updateStaff;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("kc22N041Id", getKc22N041Id())
                .append("kc22Index", getKc22Index())
                .append("aae072", getAae072())
                .append("akc190", getAkc190())
                .append("akb020", getAkb020())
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
                .append("sbmtTmstmp", getSbmtTmstmp())
                .append("aae100", getAae100())
                .append("createBy", getCreateBy())
                .append("createStaff", getCreateStaff())
                .append("createDate", getCreateDate())
                .append("isUpload", getIsUpload())
                .append("isValid", getIsValid())
                .append("operator", getOperator())
                .append("operatingDate", getOperatingDate())
                .append("yyId", getYyId())
                .append("updateDate", getUpdateDate())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}
