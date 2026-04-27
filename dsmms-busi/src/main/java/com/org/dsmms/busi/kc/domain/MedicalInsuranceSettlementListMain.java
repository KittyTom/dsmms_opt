package com.org.dsmms.busi.kc.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;

/**
 * n041主对象 medical_insurance_settlement_list_main
 *
 * @author Captain
 * @date 2023-12-03
 */
public class MedicalInsuranceSettlementListMain extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * $column.columnComment
     */
    private Long mislId;

    /**
     * 清单流水号
     */
    private String qdlsh;

    /**
     * 定点医疗机构名称
     */
    private String username;

    /**
     * 定点医疗机构代码
     */
    private String ddyljgdm;

    /**
     * 医保结算等级
     */
    private String ybjsdj;

    /**
     * 医保编号
     */
    private String ybbh;

    /**
     * 病案号
     */
    private String bah;

    /**
     * 申报时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date sbsj;

    /**
     * 姓名
     */
    private String xm;

    /**
     * 性别
     */
    private String xb;

    /**
     * 出生日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date csrq;

    /**
     * 年龄
     */
    private String nl;

    /**
     * （年龄不足1周岁）年龄
     */
    @Excel(name = "", readConverterExp = "年=龄不足1周岁")
    private String bzyzsnl;

    /**
     * 国籍
     */
    private String gj;

    /**
     * 民族
     */
    private String mz;

    /**
     * 患者证件类别
     */
    private String hzzjlb;

    /**
     * 患者证件号码
     */
    private String hzzjhm;

    /**
     * 职业
     */
    private String zy;

    /**
     * 现住址-省
     */
    private String jzdzSheng;

    /**
     * 现住址-市
     */
    private String jzdzShi;

    /**
     * 现住址-县
     */
    private String jzdzXian;

    /**
     * 现住址-门牌号
     */
    private String jzdzXxdz;

    /**
     * 工作单位名称
     */
    private String gzdwmc;

    /**
     * 工作单位地址
     */
    private String gzdwdz;

    /**
     * 单位电话
     */
    private String dwdh;

    /**
     * 工作单位邮编
     */
    private String yb;

    /**
     * 联系人姓名
     */
    private String lxrxm;

    /**
     * 联系人与患者关系
     */
    private String gx;

    /**
     * 联系人地址-省
     */
    private String lxdzSheng;

    /**
     * 联系人地址-市
     */
    private String lxdzShi;

    /**
     * 联系人地址-县
     */
    private String lxdzXian;

    /**
     * 联系人地址-门牌号
     */
    private String lxdzXxdz;

    /**
     * 联系人电话
     */
    private String dh;

    /**
     * 医保类型
     */
    private String yblx;

    /**
     * 特殊人员类型
     */
    private String tsrylx;

    /**
     * 参保地（医院上报）
     */
    @Excel(name = "参保地", readConverterExp = "医=院上报")
    private String cbd;

    /**
     * 新生儿入院类型
     */
    private String sserylx;

    /**
     * 新生儿出生体重
     */
    private String xsecstz;

    /**
     * 新生儿入院体重
     */
    private Long xserytz;

    /**
     * 诊断科别（门诊慢特病）
     */
    @Excel(name = "诊断科别", readConverterExp = "门=诊慢特病")
    private String mtZdkb;

    /**
     * 就诊日期（门诊慢特病）
     */
    @Excel(name = "就诊日期", readConverterExp = "门=诊慢特病")
    private Date mtJzrq;

    /**
     * 住院医疗类型
     */
    private String zyyllx;

    /**
     * 入院途径
     */
    private String rytj;

    /**
     * 治疗类别
     */
    private String zllx;

    /**
     * 入院时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date rysj;

    /**
     * 入科科别名称
     */
    private String yljgrykb;

    /**
     * 入院科别代码
     */
    private String rykb;

    /**
     * 转科科别名称
     */
    private String yljgzkkb;

    /**
     * 转科科别代码
     */
    private String zkkb;

    /**
     * 出院时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date cysj;

    /**
     * 出院科别名称
     */
    private String yljgcykb;

    /**
     * 出院科别代码
     */
    private String cykb;

    /**
     * 实际住院天数
     */
    private Long sjzyts;

    /**
     * 门（急）诊诊断-西医诊断
     */
    @Excel(name = "门", readConverterExp = "急=")
    private String mzzdXy;

    /**
     * 门（急）诊诊断代码-西医诊断
     */
    @Excel(name = "门", readConverterExp = "急=")
    private String jbbmXy;

    /**
     * 门（急）诊诊断-中医诊断
     */
    @Excel(name = "门", readConverterExp = "急=")
    private String mzzdZy;

    /**
     * 门（急）诊诊断代码-中医诊断
     */
    @Excel(name = "门", readConverterExp = "急=")
    private String jbbmZy;

    /**
     * 诊断代码计数
     */
    private String zddmjs;

    /**
     * 手术及操作代码计数
     */
    private String ssjczdmjs;

    /**
     * 呼吸机使用时间-天
     */
    private String hxjsyTs;

    /**
     * 呼吸机使用时间-小时
     */
    private String hxjsyXs;

    /**
     * 呼吸机使用时间-分钟
     */
    private String hxjsyFz;

    /**
     * 颅脑损伤患者昏迷时间(入院前)-天
     */
    private String ryqT;

    /**
     * 颅脑损伤患者昏迷时间(入院前)-小时
     */
    private String ryqXs;

    /**
     * 颅脑损伤患者昏迷时间(入院前)-分钟
     */
    private String ryqF;

    /**
     * 颅脑损伤患者昏迷时间(入院后)-天
     */
    private String ryhT;

    /**
     * 颅脑损伤患者昏迷时间(入院后)-小时
     */
    private String ryhXs;

    /**
     * 颅脑损伤患者昏迷时间(入院后)-分钟
     */
    private String ryhF;

    /**
     * 输血品种
     */
    private String sxpz;

    /**
     * 输血量
     */
    private String sxl;

    /**
     * 输血计量单位
     */
    private String sxldw;

    /**
     * 特级护理天数
     */
    private String tjhlts;

    /**
     * 一级护理天数
     */
    private String yjhlts;

    /**
     * 二级护理天数
     */
    private String ejhlts;

    /**
     * 三级护理天数
     */
    private String sjhlts;

    /**
     * 离院方式
     */
    private String lyfs;

    /**
     * 拟接收机构名称
     */
    private String yzzyJgmc;

    /**
     * 拟接收机构代码
     */
    private String yzzyJgdm;

    /**
     * 是否有出院31天内再入院计划
     */
    private String sfzzyjh;

    /**
     * 目的(出院31天内再入院计划)
     */
    private String md;

    /**
     * 主诊医师姓名
     */
    private String zzysxm;

    /**
     * 主诊医师代码
     */
    private String zzysdm;

    /**
     * 责任护士姓名
     */
    private String nurseName;

    /**
     * 责任护士代码
     */
    private String nurseCode;

    /**
     * 业务流水号
     */
    private String ywlsh;

    /**
     * 票据代码
     */
    private String pjdm;

    /**
     * 票据号码
     */
    private String pjhm;

    /**
     * 结算期间-开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date jsqjks;

    /**
     * 结算期间-结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date jsqjjz;

    /**
     * 医保统筹基金支付
     */
    private BigDecimal ybtcjjzf;

    /**
     * 其他支付-大病保险
     */
    private BigDecimal dbbx;

    /**
     * 其他支付-医疗救助
     */
    private BigDecimal yljz;

    /**
     * 其他支付-公务员医疗补助
     */
    private BigDecimal gwyylbz;

    /**
     * 其他支付-大额补助
     */
    private BigDecimal debc;

    /**
     * 其他支付-企业补助
     */
    private BigDecimal qybc;

    /**
     * 其他支付-医院负担
     */
    private BigDecimal yyfd;

    /**
     * 其他支付-商业保险
     */
    private BigDecimal sybx;

    /**
     * 个人自付
     */
    private BigDecimal grzif;

    /**
     * 个人自费
     */
    private BigDecimal grzf;

    /**
     * 个人账户支付
     */
    private BigDecimal grzhzf;

    /**
     * 个人现金支付
     */
    private BigDecimal grxjzf;

    /**
     * 医保支付方式
     */
    private String ybzffs;

    /**
     * 医疗机构填报部门
     */
    private String yljgtbbm;

    /**
     * 医疗机构填报人
     */
    private String yljgtbr;

    /**
     * 医保机构
     */
    private String ybjg;

    /**
     * 医保机构代码
     */
    private String ybjgCode;

    /**
     * 医保机构经办人
     */
    private String ybjgjbr;

    /**
     * 医保机构经办人代码
     */
    private String ybjgjbrCode;

    /**
     * 就诊记录号
     */
    private String aaz217;

    /**
     * 患者ID
     */
    private String patSn;

    /**
     * 就诊ID
     */
    private String visSn;

    /**
     * 批次号 id
     */
    private String batnumer;

    /**
     * 医疗服务机构编码
     */
    private String akb020;

    /**
     * 医院入院科室名称
     */
    private String rykbmc;

    /**
     * 医院出院科室名称
     */
    private String cykbmc;

    /**
     * 编码员代码
     */
    private String bmyCode;

    /**
     * 编码员名称
     */
    private String bmyName;

    /**
     * 上传状态
     */
    private String sbmtStatus;

    /**
     * 数据状态
     */
    private Long dataStatus;

    /**
     * 有效状态
     */
    private Long aae100;

    /**
     * 上传时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date sbmtTmstmp;

    /**
     * 医院上传时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date yyscsj;

    /**
     * 质控是否通过
     */
    private Long checkStatus;

    /**
     * 任务ID
     */
    private Long taskId;

    /**
     * 任务日志ID
     */
    private Long taskLogId;

    /**
     * 社会保险执行办法
     */
    private String ykb065;

    /**
     * 支付类别
     */
    private String aka130;

    /**
     * 医保结算编号
     */
    private String yka103;

    /**
     * 主诊组名称
     */
    private String mainDiagGroupCode;

    /**
     * 主诊组名称
     */
    private String mainDiagGroupName;

    /**
     * 出院病房代码
     */
    private String cybfdm;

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

    public void setMislId(Long mislId) {
        this.mislId = mislId;
    }

    public Long getMislId() {
        return mislId;
    }

    public void setQdlsh(String qdlsh) {
        this.qdlsh = qdlsh;
    }

    public String getQdlsh() {
        return qdlsh;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setDdyljgdm(String ddyljgdm) {
        this.ddyljgdm = ddyljgdm;
    }

    public String getDdyljgdm() {
        return ddyljgdm;
    }

    public void setYbjsdj(String ybjsdj) {
        this.ybjsdj = ybjsdj;
    }

    public String getYbjsdj() {
        return ybjsdj;
    }

    public void setYbbh(String ybbh) {
        this.ybbh = ybbh;
    }

    public String getYbbh() {
        return ybbh;
    }

    public void setBah(String bah) {
        this.bah = bah;
    }

    public String getBah() {
        return bah;
    }

    public void setSbsj(Date sbsj) {
        this.sbsj = sbsj;
    }

    public Date getSbsj() {
        return sbsj;
    }

    public void setXm(String xm) {
        this.xm = xm;
    }

    public String getXm() {
        return xm;
    }

    public void setXb(String xb) {
        this.xb = xb;
    }

    public String getXb() {
        return xb;
    }

    public void setCsrq(Date csrq) {
        this.csrq = csrq;
    }

    public Date getCsrq() {
        return csrq;
    }

    public void setNl(String nl) {
        this.nl = nl;
    }

    public String getNl() {
        return nl;
    }

    public void setBzyzsnl(String bzyzsnl) {
        this.bzyzsnl = bzyzsnl;
    }

    public String getBzyzsnl() {
        return bzyzsnl;
    }

    public void setGj(String gj) {
        this.gj = gj;
    }

    public String getGj() {
        return gj;
    }

    public void setMz(String mz) {
        this.mz = mz;
    }

    public String getMz() {
        return mz;
    }

    public void setHzzjlb(String hzzjlb) {
        this.hzzjlb = hzzjlb;
    }

    public String getHzzjlb() {
        return hzzjlb;
    }

    public void setHzzjhm(String hzzjhm) {
        this.hzzjhm = hzzjhm;
    }

    public String getHzzjhm() {
        return hzzjhm;
    }

    public void setZy(String zy) {
        this.zy = zy;
    }

    public String getZy() {
        return zy;
    }

    public void setJzdzSheng(String jzdzSheng) {
        this.jzdzSheng = jzdzSheng;
    }

    public String getJzdzSheng() {
        return jzdzSheng;
    }

    public void setJzdzShi(String jzdzShi) {
        this.jzdzShi = jzdzShi;
    }

    public String getJzdzShi() {
        return jzdzShi;
    }

    public void setJzdzXian(String jzdzXian) {
        this.jzdzXian = jzdzXian;
    }

    public String getJzdzXian() {
        return jzdzXian;
    }

    public void setJzdzXxdz(String jzdzXxdz) {
        this.jzdzXxdz = jzdzXxdz;
    }

    public String getJzdzXxdz() {
        return jzdzXxdz;
    }

    public void setGzdwmc(String gzdwmc) {
        this.gzdwmc = gzdwmc;
    }

    public String getGzdwmc() {
        return gzdwmc;
    }

    public void setGzdwdz(String gzdwdz) {
        this.gzdwdz = gzdwdz;
    }

    public String getGzdwdz() {
        return gzdwdz;
    }

    public void setDwdh(String dwdh) {
        this.dwdh = dwdh;
    }

    public String getDwdh() {
        return dwdh;
    }

    public void setYb(String yb) {
        this.yb = yb;
    }

    public String getYb() {
        return yb;
    }

    public void setLxrxm(String lxrxm) {
        this.lxrxm = lxrxm;
    }

    public String getLxrxm() {
        return lxrxm;
    }

    public void setGx(String gx) {
        this.gx = gx;
    }

    public String getGx() {
        return gx;
    }

    public void setLxdzSheng(String lxdzSheng) {
        this.lxdzSheng = lxdzSheng;
    }

    public String getLxdzSheng() {
        return lxdzSheng;
    }

    public void setLxdzShi(String lxdzShi) {
        this.lxdzShi = lxdzShi;
    }

    public String getLxdzShi() {
        return lxdzShi;
    }

    public void setLxdzXian(String lxdzXian) {
        this.lxdzXian = lxdzXian;
    }

    public String getLxdzXian() {
        return lxdzXian;
    }

    public void setLxdzXxdz(String lxdzXxdz) {
        this.lxdzXxdz = lxdzXxdz;
    }

    public String getLxdzXxdz() {
        return lxdzXxdz;
    }

    public void setDh(String dh) {
        this.dh = dh;
    }

    public String getDh() {
        return dh;
    }

    public void setYblx(String yblx) {
        this.yblx = yblx;
    }

    public String getYblx() {
        return yblx;
    }

    public void setTsrylx(String tsrylx) {
        this.tsrylx = tsrylx;
    }

    public String getTsrylx() {
        return tsrylx;
    }

    public void setCbd(String cbd) {
        this.cbd = cbd;
    }

    public String getCbd() {
        return cbd;
    }

    public void setSserylx(String sserylx) {
        this.sserylx = sserylx;
    }

    public String getSserylx() {
        return sserylx;
    }

    public void setXsecstz(String xsecstz) {
        this.xsecstz = xsecstz;
    }

    public String getXsecstz() {
        return xsecstz;
    }

    public void setXserytz(Long xserytz) {
        this.xserytz = xserytz;
    }

    public Long getXserytz() {
        return xserytz;
    }

    public void setMtZdkb(String mtZdkb) {
        this.mtZdkb = mtZdkb;
    }

    public String getMtZdkb() {
        return mtZdkb;
    }

    public void setMtJzrq(Date mtJzrq) {
        this.mtJzrq = mtJzrq;
    }

    public Date getMtJzrq() {
        return mtJzrq;
    }

    public void setZyyllx(String zyyllx) {
        this.zyyllx = zyyllx;
    }

    public String getZyyllx() {
        return zyyllx;
    }

    public void setRytj(String rytj) {
        this.rytj = rytj;
    }

    public String getRytj() {
        return rytj;
    }

    public void setZllx(String zllx) {
        this.zllx = zllx;
    }

    public String getZllx() {
        return zllx;
    }

    public void setRysj(Date rysj) {
        this.rysj = rysj;
    }

    public Date getRysj() {
        return rysj;
    }

    public void setYljgrykb(String yljgrykb) {
        this.yljgrykb = yljgrykb;
    }

    public String getYljgrykb() {
        return yljgrykb;
    }

    public void setRykb(String rykb) {
        this.rykb = rykb;
    }

    public String getRykb() {
        return rykb;
    }

    public void setYljgzkkb(String yljgzkkb) {
        this.yljgzkkb = yljgzkkb;
    }

    public String getYljgzkkb() {
        return yljgzkkb;
    }

    public void setZkkb(String zkkb) {
        this.zkkb = zkkb;
    }

    public String getZkkb() {
        return zkkb;
    }

    public void setCysj(Date cysj) {
        this.cysj = cysj;
    }

    public Date getCysj() {
        return cysj;
    }

    public void setYljgcykb(String yljgcykb) {
        this.yljgcykb = yljgcykb;
    }

    public String getYljgcykb() {
        return yljgcykb;
    }

    public void setCykb(String cykb) {
        this.cykb = cykb;
    }

    public String getCykb() {
        return cykb;
    }

    public void setSjzyts(Long sjzyts) {
        this.sjzyts = sjzyts;
    }

    public Long getSjzyts() {
        return sjzyts;
    }

    public void setMzzdXy(String mzzdXy) {
        this.mzzdXy = mzzdXy;
    }

    public String getMzzdXy() {
        return mzzdXy;
    }

    public void setJbbmXy(String jbbmXy) {
        this.jbbmXy = jbbmXy;
    }

    public String getJbbmXy() {
        return jbbmXy;
    }

    public void setMzzdZy(String mzzdZy) {
        this.mzzdZy = mzzdZy;
    }

    public String getMzzdZy() {
        return mzzdZy;
    }

    public void setJbbmZy(String jbbmZy) {
        this.jbbmZy = jbbmZy;
    }

    public String getJbbmZy() {
        return jbbmZy;
    }

    public void setZddmjs(String zddmjs) {
        this.zddmjs = zddmjs;
    }

    public String getZddmjs() {
        return zddmjs;
    }

    public void setSsjczdmjs(String ssjczdmjs) {
        this.ssjczdmjs = ssjczdmjs;
    }

    public String getSsjczdmjs() {
        return ssjczdmjs;
    }

    public void setHxjsyTs(String hxjsyTs) {
        this.hxjsyTs = hxjsyTs;
    }

    public String getHxjsyTs() {
        return hxjsyTs;
    }

    public void setHxjsyXs(String hxjsyXs) {
        this.hxjsyXs = hxjsyXs;
    }

    public String getHxjsyXs() {
        return hxjsyXs;
    }

    public void setHxjsyFz(String hxjsyFz) {
        this.hxjsyFz = hxjsyFz;
    }

    public String getHxjsyFz() {
        return hxjsyFz;
    }

    public void setRyqT(String ryqT) {
        this.ryqT = ryqT;
    }

    public String getRyqT() {
        return ryqT;
    }

    public void setRyqXs(String ryqXs) {
        this.ryqXs = ryqXs;
    }

    public String getRyqXs() {
        return ryqXs;
    }

    public void setRyqF(String ryqF) {
        this.ryqF = ryqF;
    }

    public String getRyqF() {
        return ryqF;
    }

    public void setRyhT(String ryhT) {
        this.ryhT = ryhT;
    }

    public String getRyhT() {
        return ryhT;
    }

    public void setRyhXs(String ryhXs) {
        this.ryhXs = ryhXs;
    }

    public String getRyhXs() {
        return ryhXs;
    }

    public void setRyhF(String ryhF) {
        this.ryhF = ryhF;
    }

    public String getRyhF() {
        return ryhF;
    }

    public void setSxpz(String sxpz) {
        this.sxpz = sxpz;
    }

    public String getSxpz() {
        return sxpz;
    }

    public void setSxl(String sxl) {
        this.sxl = sxl;
    }

    public String getSxl() {
        return sxl;
    }

    public void setSxldw(String sxldw) {
        this.sxldw = sxldw;
    }

    public String getSxldw() {
        return sxldw;
    }

    public void setTjhlts(String tjhlts) {
        this.tjhlts = tjhlts;
    }

    public String getTjhlts() {
        return tjhlts;
    }

    public void setYjhlts(String yjhlts) {
        this.yjhlts = yjhlts;
    }

    public String getYjhlts() {
        return yjhlts;
    }

    public void setEjhlts(String ejhlts) {
        this.ejhlts = ejhlts;
    }

    public String getEjhlts() {
        return ejhlts;
    }

    public void setSjhlts(String sjhlts) {
        this.sjhlts = sjhlts;
    }

    public String getSjhlts() {
        return sjhlts;
    }

    public void setLyfs(String lyfs) {
        this.lyfs = lyfs;
    }

    public String getLyfs() {
        return lyfs;
    }

    public void setYzzyJgmc(String yzzyJgmc) {
        this.yzzyJgmc = yzzyJgmc;
    }

    public String getYzzyJgmc() {
        return yzzyJgmc;
    }

    public void setYzzyJgdm(String yzzyJgdm) {
        this.yzzyJgdm = yzzyJgdm;
    }

    public String getYzzyJgdm() {
        return yzzyJgdm;
    }

    public void setSfzzyjh(String sfzzyjh) {
        this.sfzzyjh = sfzzyjh;
    }

    public String getSfzzyjh() {
        return sfzzyjh;
    }

    public void setMd(String md) {
        this.md = md;
    }

    public String getMd() {
        return md;
    }

    public void setZzysxm(String zzysxm) {
        this.zzysxm = zzysxm;
    }

    public String getZzysxm() {
        return zzysxm;
    }

    public void setZzysdm(String zzysdm) {
        this.zzysdm = zzysdm;
    }

    public String getZzysdm() {
        return zzysdm;
    }

    public void setNurseName(String nurseName) {
        this.nurseName = nurseName;
    }

    public String getNurseName() {
        return nurseName;
    }

    public void setNurseCode(String nurseCode) {
        this.nurseCode = nurseCode;
    }

    public String getNurseCode() {
        return nurseCode;
    }

    public void setYwlsh(String ywlsh) {
        this.ywlsh = ywlsh;
    }

    public String getYwlsh() {
        return ywlsh;
    }

    public void setPjdm(String pjdm) {
        this.pjdm = pjdm;
    }

    public String getPjdm() {
        return pjdm;
    }

    public void setPjhm(String pjhm) {
        this.pjhm = pjhm;
    }

    public String getPjhm() {
        return pjhm;
    }

    public void setJsqjks(Date jsqjks) {
        this.jsqjks = jsqjks;
    }

    public Date getJsqjks() {
        return jsqjks;
    }

    public void setJsqjjz(Date jsqjjz) {
        this.jsqjjz = jsqjjz;
    }

    public Date getJsqjjz() {
        return jsqjjz;
    }

    public void setYbtcjjzf(BigDecimal ybtcjjzf) {
        this.ybtcjjzf = ybtcjjzf;
    }

    public BigDecimal getYbtcjjzf() {
        return ybtcjjzf;
    }

    public void setDbbx(BigDecimal dbbx) {
        this.dbbx = dbbx;
    }

    public BigDecimal getDbbx() {
        return dbbx;
    }

    public void setYljz(BigDecimal yljz) {
        this.yljz = yljz;
    }

    public BigDecimal getYljz() {
        return yljz;
    }

    public void setGwyylbz(BigDecimal gwyylbz) {
        this.gwyylbz = gwyylbz;
    }

    public BigDecimal getGwyylbz() {
        return gwyylbz;
    }

    public void setDebc(BigDecimal debc) {
        this.debc = debc;
    }

    public BigDecimal getDebc() {
        return debc;
    }

    public void setQybc(BigDecimal qybc) {
        this.qybc = qybc;
    }

    public BigDecimal getQybc() {
        return qybc;
    }

    public void setYyfd(BigDecimal yyfd) {
        this.yyfd = yyfd;
    }

    public BigDecimal getYyfd() {
        return yyfd;
    }

    public void setSybx(BigDecimal sybx) {
        this.sybx = sybx;
    }

    public BigDecimal getSybx() {
        return sybx;
    }

    public void setGrzif(BigDecimal grzif) {
        this.grzif = grzif;
    }

    public BigDecimal getGrzif() {
        return grzif;
    }

    public void setGrzf(BigDecimal grzf) {
        this.grzf = grzf;
    }

    public BigDecimal getGrzf() {
        return grzf;
    }

    public void setGrzhzf(BigDecimal grzhzf) {
        this.grzhzf = grzhzf;
    }

    public BigDecimal getGrzhzf() {
        return grzhzf;
    }

    public void setGrxjzf(BigDecimal grxjzf) {
        this.grxjzf = grxjzf;
    }

    public BigDecimal getGrxjzf() {
        return grxjzf;
    }

    public void setYbzffs(String ybzffs) {
        this.ybzffs = ybzffs;
    }

    public String getYbzffs() {
        return ybzffs;
    }

    public void setYljgtbbm(String yljgtbbm) {
        this.yljgtbbm = yljgtbbm;
    }

    public String getYljgtbbm() {
        return yljgtbbm;
    }

    public void setYljgtbr(String yljgtbr) {
        this.yljgtbr = yljgtbr;
    }

    public String getYljgtbr() {
        return yljgtbr;
    }

    public void setYbjg(String ybjg) {
        this.ybjg = ybjg;
    }

    public String getYbjg() {
        return ybjg;
    }

    public void setYbjgCode(String ybjgCode) {
        this.ybjgCode = ybjgCode;
    }

    public String getYbjgCode() {
        return ybjgCode;
    }

    public void setYbjgjbr(String ybjgjbr) {
        this.ybjgjbr = ybjgjbr;
    }

    public String getYbjgjbr() {
        return ybjgjbr;
    }

    public void setYbjgjbrCode(String ybjgjbrCode) {
        this.ybjgjbrCode = ybjgjbrCode;
    }

    public String getYbjgjbrCode() {
        return ybjgjbrCode;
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

    public void setBatnumer(String batnumer) {
        this.batnumer = batnumer;
    }

    public String getBatnumer() {
        return batnumer;
    }

    public void setAkb020(String akb020) {
        this.akb020 = akb020;
    }

    public String getAkb020() {
        return akb020;
    }

    public void setRykbmc(String rykbmc) {
        this.rykbmc = rykbmc;
    }

    public String getRykbmc() {
        return rykbmc;
    }

    public void setCykbmc(String cykbmc) {
        this.cykbmc = cykbmc;
    }

    public String getCykbmc() {
        return cykbmc;
    }

    public void setBmyCode(String bmyCode) {
        this.bmyCode = bmyCode;
    }

    public String getBmyCode() {
        return bmyCode;
    }

    public void setBmyName(String bmyName) {
        this.bmyName = bmyName;
    }

    public String getBmyName() {
        return bmyName;
    }

    public void setSbmtStatus(String sbmtStatus) {
        this.sbmtStatus = sbmtStatus;
    }

    public String getSbmtStatus() {
        return sbmtStatus;
    }

    public void setDataStatus(Long dataStatus) {
        this.dataStatus = dataStatus;
    }

    public Long getDataStatus() {
        return dataStatus;
    }

    public void setAae100(Long aae100) {
        this.aae100 = aae100;
    }

    public Long getAae100() {
        return aae100;
    }

    public void setSbmtTmstmp(Date sbmtTmstmp) {
        this.sbmtTmstmp = sbmtTmstmp;
    }

    public Date getSbmtTmstmp() {
        return sbmtTmstmp;
    }

    public void setYyscsj(Date yyscsj) {
        this.yyscsj = yyscsj;
    }

    public Date getYyscsj() {
        return yyscsj;
    }

    public void setCheckStatus(Long checkStatus) {
        this.checkStatus = checkStatus;
    }

    public Long getCheckStatus() {
        return checkStatus;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskLogId(Long taskLogId) {
        this.taskLogId = taskLogId;
    }

    public Long getTaskLogId() {
        return taskLogId;
    }

    public void setYkb065(String ykb065) {
        this.ykb065 = ykb065;
    }

    public String getYkb065() {
        return ykb065;
    }

    public void setAka130(String aka130) {
        this.aka130 = aka130;
    }

    public String getAka130() {
        return aka130;
    }

    public void setYka103(String yka103) {
        this.yka103 = yka103;
    }

    public String getYka103() {
        return yka103;
    }

    public void setMainDiagGroupCode(String mainDiagGroupCode) {
        this.mainDiagGroupCode = mainDiagGroupCode;
    }

    public String getMainDiagGroupCode() {
        return mainDiagGroupCode;
    }

    public void setMainDiagGroupName(String mainDiagGroupName) {
        this.mainDiagGroupName = mainDiagGroupName;
    }

    public String getMainDiagGroupName() {
        return mainDiagGroupName;
    }

    public void setCybfdm(String cybfdm) {
        this.cybfdm = cybfdm;
    }

    public String getCybfdm() {
        return cybfdm;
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
                .append("mislId", getMislId())
                .append("qdlsh", getQdlsh())
                .append("username", getUsername())
                .append("ddyljgdm", getDdyljgdm())
                .append("ybjsdj", getYbjsdj())
                .append("ybbh", getYbbh())
                .append("bah", getBah())
                .append("sbsj", getSbsj())
                .append("xm", getXm())
                .append("xb", getXb())
                .append("csrq", getCsrq())
                .append("nl", getNl())
                .append("bzyzsnl", getBzyzsnl())
                .append("gj", getGj())
                .append("mz", getMz())
                .append("hzzjlb", getHzzjlb())
                .append("hzzjhm", getHzzjhm())
                .append("zy", getZy())
                .append("jzdzSheng", getJzdzSheng())
                .append("jzdzShi", getJzdzShi())
                .append("jzdzXian", getJzdzXian())
                .append("jzdzXxdz", getJzdzXxdz())
                .append("gzdwmc", getGzdwmc())
                .append("gzdwdz", getGzdwdz())
                .append("dwdh", getDwdh())
                .append("yb", getYb())
                .append("lxrxm", getLxrxm())
                .append("gx", getGx())
                .append("lxdzSheng", getLxdzSheng())
                .append("lxdzShi", getLxdzShi())
                .append("lxdzXian", getLxdzXian())
                .append("lxdzXxdz", getLxdzXxdz())
                .append("dh", getDh())
                .append("yblx", getYblx())
                .append("tsrylx", getTsrylx())
                .append("cbd", getCbd())
                .append("sserylx", getSserylx())
                .append("xsecstz", getXsecstz())
                .append("xserytz", getXserytz())
                .append("mtZdkb", getMtZdkb())
                .append("mtJzrq", getMtJzrq())
                .append("zyyllx", getZyyllx())
                .append("rytj", getRytj())
                .append("zllx", getZllx())
                .append("rysj", getRysj())
                .append("yljgrykb", getYljgrykb())
                .append("rykb", getRykb())
                .append("yljgzkkb", getYljgzkkb())
                .append("zkkb", getZkkb())
                .append("cysj", getCysj())
                .append("yljgcykb", getYljgcykb())
                .append("cykb", getCykb())
                .append("sjzyts", getSjzyts())
                .append("mzzdXy", getMzzdXy())
                .append("jbbmXy", getJbbmXy())
                .append("mzzdZy", getMzzdZy())
                .append("jbbmZy", getJbbmZy())
                .append("zddmjs", getZddmjs())
                .append("ssjczdmjs", getSsjczdmjs())
                .append("hxjsyTs", getHxjsyTs())
                .append("hxjsyXs", getHxjsyXs())
                .append("hxjsyFz", getHxjsyFz())
                .append("ryqT", getRyqT())
                .append("ryqXs", getRyqXs())
                .append("ryqF", getRyqF())
                .append("ryhT", getRyhT())
                .append("ryhXs", getRyhXs())
                .append("ryhF", getRyhF())
                .append("sxpz", getSxpz())
                .append("sxl", getSxl())
                .append("sxldw", getSxldw())
                .append("tjhlts", getTjhlts())
                .append("yjhlts", getYjhlts())
                .append("ejhlts", getEjhlts())
                .append("sjhlts", getSjhlts())
                .append("lyfs", getLyfs())
                .append("yzzyJgmc", getYzzyJgmc())
                .append("yzzyJgdm", getYzzyJgdm())
                .append("sfzzyjh", getSfzzyjh())
                .append("md", getMd())
                .append("zzysxm", getZzysxm())
                .append("zzysdm", getZzysdm())
                .append("nurseName", getNurseName())
                .append("nurseCode", getNurseCode())
                .append("ywlsh", getYwlsh())
                .append("pjdm", getPjdm())
                .append("pjhm", getPjhm())
                .append("jsqjks", getJsqjks())
                .append("jsqjjz", getJsqjjz())
                .append("ybtcjjzf", getYbtcjjzf())
                .append("dbbx", getDbbx())
                .append("yljz", getYljz())
                .append("gwyylbz", getGwyylbz())
                .append("debc", getDebc())
                .append("qybc", getQybc())
                .append("yyfd", getYyfd())
                .append("sybx", getSybx())
                .append("grzif", getGrzif())
                .append("grzf", getGrzf())
                .append("grzhzf", getGrzhzf())
                .append("grxjzf", getGrxjzf())
                .append("ybzffs", getYbzffs())
                .append("yljgtbbm", getYljgtbbm())
                .append("yljgtbr", getYljgtbr())
                .append("ybjg", getYbjg())
                .append("ybjgCode", getYbjgCode())
                .append("ybjgjbr", getYbjgjbr())
                .append("ybjgjbrCode", getYbjgjbrCode())
                .append("aaz217", getAaz217())
                .append("patSn", getPatSn())
                .append("visSn", getVisSn())
                .append("batnumer", getBatnumer())
                .append("akb020", getAkb020())
                .append("rykbmc", getRykbmc())
                .append("cykbmc", getCykbmc())
                .append("bmyCode", getBmyCode())
                .append("bmyName", getBmyName())
                .append("sbmtStatus", getSbmtStatus())
                .append("dataStatus", getDataStatus())
                .append("aae100", getAae100())
                .append("sbmtTmstmp", getSbmtTmstmp())
                .append("yyscsj", getYyscsj())
                .append("checkStatus", getCheckStatus())
                .append("taskId", getTaskId())
                .append("taskLogId", getTaskLogId())
                .append("ykb065", getYkb065())
                .append("aka130", getAka130())
                .append("yka103", getYka103())
                .append("mainDiagGroupCode", getMainDiagGroupCode())
                .append("mainDiagGroupName", getMainDiagGroupName())
                .append("cybfdm", getCybfdm())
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
