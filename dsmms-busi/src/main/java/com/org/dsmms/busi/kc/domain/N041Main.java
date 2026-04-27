package com.org.dsmms.busi.kc.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 出院（在院）患者主对象 n041_main
 *
 * @author Captain
 * @date 2023-12-03
 */
public class N041Main extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 记录主键
     */
    private Long n041MainId;

    /**
     * 主键
     */
    private Long nid;

    /**
     * 就诊记录号
     */
    private String aaz217;

    /**
     * 机构名称
     */
    private String username;

    /**
     * 医疗付费方式
     */
    private String ylfkfs;

    /**
     * 健康卡号
     */
    private String jkkh;

    /**
     * 住院次数
     */
    private String zycs;

    /**
     * 病案号
     */
    private String bah;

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
    private Integer nl;

    /**
     * 国籍
     */
    private String gj;

    /**
     * (年龄不足1周岁的)年龄
     */
    private Long bzyzsnl;

    /**
     * 新生儿出生体重(克)
     */
    private String xsecstz;

    /**
     * 新生儿入院体重(克）
     */
    private Long xserytz;

    /**
     * 出生地
     */
    private String csd;

    /**
     * 籍贯
     */
    private String gg;

    /**
     * 民族
     */
    private String mz;

    /**
     * 身份证号
     */
    private String sfzh;

    /**
     * 职业
     */
    private String zy;

    /**
     * 婚姻
     */
    private String hy;

    /**
     * 现住址
     */
    private String xzz;

    /**
     * 电话
     */
    private String dh;

    /**
     * 邮编
     */
    private String yb1;

    /**
     * 户口地址
     */
    private String hkdz;

    /**
     * 邮编
     */
    private String yb2;

    /**
     * 工作单位及地址
     */
    private String gzdwjdz;

    /**
     * 单位电话
     */
    private String dwdh;

    /**
     * 邮编
     */
    private String yb3;

    /**
     * 联系人姓名
     */
    private String lxrxm;

    /**
     * 关系
     */
    private String gx;

    /**
     * 地址
     */
    private String dz;

    /**
     * 电话
     */
    private String dh2;

    /**
     * 入院途径
     */
    private String rytj;

    /**
     * 入院时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date rysj;

    /**
     * 时
     */
    private Integer rysjs;

    /**
     * 入院科别
     */
    private String rykb;

    /**
     * 入院病房
     */
    private String rybf;

    /**
     * 转科科别
     */
    private String zkkb;

    /**
     * 出院时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date cysj;

    /**
     * 时
     */
    private Integer cysjs;

    /**
     * 出院科别
     */
    private String cykb;

    /**
     * 出院病房
     */
    private String cybf;

    /**
     * 实际住院(天)
     */
    private Integer sjzyts;

    /**
     * 门(急)诊诊断
     */
    private String mzzd;

    /**
     * 疾病编码
     */
    private String jbbm;

    /**
     * 中毒的外部原因
     */
    private String wbyy;

    /**
     * 中毒疾病编码
     */
    private String h23;

    /**
     * 病理诊断
     */
    private String blzd;

    /**
     * 疾病编码
     */
    private String jbmm;

    /**
     * 病理号
     */
    private String blh;

    /**
     * 药物过敏
     */
    private String ywgm;

    /**
     * 过敏药物疾病
     */
    private String gmyw;

    /**
     * 死亡患者尸检
     */
    private String swhzsj;

    /**
     * 血型
     */
    private String xx;

    /**
     * Rh
     */
    private String rh;

    /**
     * 科主任
     */
    private String kzr;

    /**
     * 主任（副主任）医师
     */
    @Excel(name = "主任", readConverterExp = "副=主任")
    private String zrys;

    /**
     * 主治医师
     */
    private String zzys;

    /**
     * 住院医师
     */
    private String zyys;

    /**
     * 责任护士
     */
    private String zrhs;

    /**
     * 进修医师住
     */
    private String jxys;

    /**
     * 实习医师
     */
    private String sxys;

    /**
     * 编码员
     */
    private String bmy;

    /**
     * 病案质量
     */
    private String bazl;

    /**
     * 质控医师
     */
    private String zkys;

    /**
     * 质控护士
     */
    private String zkhs;

    /**
     * 质控日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date zkrq;

    /**
     * 离院方式
     */
    private String lyfs;

    /**
     * 医嘱转院，拟接收医疗机构名称
     */
    private String yzzyYljg;

    /**
     * 医嘱转社区卫生服务机构/乡镇卫生院，拟接收医疗机构名称
     */
    private String wsyYljg;

    /**
     * 是否有出院31天内再住院计划手术情况
     */
    private String sfzzyjh;

    /**
     * 目的
     */
    private String md;

    /**
     * 颅脑损伤患者昏迷入院前时间：天
     */
    private Long ryqT;

    /**
     * 颅脑损伤患者昏迷入院前时间：小时
     */
    private Long ryqXs;

    /**
     * 颅脑损伤患者昏迷入院前时间：分
     */
    private Long ryqF;

    /**
     * 颅脑损伤患者昏迷入院后时间：天
     */
    private Long ryhT;

    /**
     * 颅脑损伤患者昏迷入院后时间：小时
     */
    private Long ryhXs;

    /**
     * 颅脑损伤患者昏迷入院后时间：分
     */
    private Long ryhF;

    /**
     * 术后非预期再手术
     */
    private String shfyqzss;

    /**
     * 病历分型
     */
    private String blfx;

    /**
     * 单病种管理
     */
    private String dbzgl;

    /**
     * 实施临床路径管理
     */
    private String sslcljgl;

    /**
     * 实施DRGS管理
     */
    private String ssdrgsgl;

    /**
     * 抗生素使用
     */
    private String ksssy;

    /**
     * 细菌培养标本送检
     */
    private String xjpybbsj;

    /**
     * 法定传染病
     */
    private String fdcrb;

    /**
     * 肿瘤分期：T
     */
    private String zlfqT;

    /**
     * 肿瘤分期：N
     */
    private String zlfqN;

    /**
     * 肿瘤分期：M
     */
    private String zlfqM;

    /**
     * 新生儿Apgar分
     */
    private Long apgar;

    /**
     * 院内感染
     */
    private String yngr;

    /**
     * 院感名称
     */
    private String ygmc;

    /**
     * 主要诊断转归情况
     */
    private String yzzdzg;

    /**
     * 进行抢救
     */
    private String qj;

    /**
     * 日常生活能力评定量表得分（入院）
     */
    @Excel(name = "日常生活能力评定量表得分", readConverterExp = "入=院")
    private Long ryrcsspddf;

    /**
     * 日常生活能力评定量表得分（出院）
     */
    @Excel(name = "日常生活能力评定量表得分", readConverterExp = "出=院")
    private Long cyrcsspddf;

    /**
     * 输血品种
     */
    private String sxpz;

    /**
     * 输血量
     */
    private BigDecimal sxl;

    /**
     * 输血剂量单位
     */
    private String sxldw;

    /**
     * 新生儿入院类型
     */
    private String sserylx;

    /**
     * 医保结算等级
     */
    private Long ybjsdj;

    /**
     * 住院医疗类型
     */
    private String zyyllx;

    /**
     * 治疗类别
     */
    private String zllx;

    /**
     * 特级护理天数
     */
    private Integer tjhlts;

    /**
     * 一级护理天数
     */
    private Integer yjhlts;

    /**
     * 二级护理天数
     */
    private Integer ejhlts;

    /**
     * 三级护理天数
     */
    private Integer sjhlts;

    /**
     * 医保支付方式
     */
    private String ybzffs;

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
     * 定点医疗机构代码
     */
    private String ddyljgdm;

    /**
     * 医疗服务机构编码
     */
    private String akb020;

    /**
     * 上传时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date fileDate;

    /**
     * 主诊组编码
     */
    private String mainDiagGroupCode;

    /**
     * 主诊组名称
     */
    private String mainDiagGroupName;

    /**
     * 主治医生代码
     */
    private String zzysdm;

    /**
     * 入院病房代码
     */
    private String rybfdm;

    /**
     * 呼吸机使用天数
     */
    private String hxjsyTs;

    /**
     * 呼吸机使用小时
     */
    private String hxjsyXs;

    /**
     * 呼吸机使用分钟
     */
    private String hxjsyFz;

    /**
     * 住院号
     */
    private String zyh;

    /**
     * 本次就诊基本医疗保险统筹基金支付金额
     */
    private BigDecimal ake039;

    /**
     * 本次就诊基本医疗费用补助基金支付金额
     */
    private BigDecimal ake029;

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
     * 上传状态
     */
    private String sbmtStatus;

    /**
     * 数据状态
     */
    private Integer dataStatus;

    /**
     * 有效标志
     */
    private Integer aae100;

    /**
     * 上传时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date sbmtTmstmp;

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

    public void setN041MainId(Long n041MainId) {
        this.n041MainId = n041MainId;
    }

    public Long getN041MainId() {
        return n041MainId;
    }

    public void setNid(Long nid) {
        this.nid = nid;
    }

    public Long getNid() {
        return nid;
    }

    public void setAaz217(String aaz217) {
        this.aaz217 = aaz217;
    }

    public String getAaz217() {
        return aaz217;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setYlfkfs(String ylfkfs) {
        this.ylfkfs = ylfkfs;
    }

    public String getYlfkfs() {
        return ylfkfs;
    }

    public void setJkkh(String jkkh) {
        this.jkkh = jkkh;
    }

    public String getJkkh() {
        return jkkh;
    }

    public void setZycs(String zycs) {
        this.zycs = zycs;
    }

    public String getZycs() {
        return zycs;
    }

    public void setBah(String bah) {
        this.bah = bah;
    }

    public String getBah() {
        return bah;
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

    public void setNl(Integer nl) {
        this.nl = nl;
    }

    public Integer getNl() {
        return nl;
    }

    public void setGj(String gj) {
        this.gj = gj;
    }

    public String getGj() {
        return gj;
    }

    public void setBzyzsnl(Long bzyzsnl) {
        this.bzyzsnl = bzyzsnl;
    }

    public Long getBzyzsnl() {
        return bzyzsnl;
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

    public void setCsd(String csd) {
        this.csd = csd;
    }

    public String getCsd() {
        return csd;
    }

    public void setGg(String gg) {
        this.gg = gg;
    }

    public String getGg() {
        return gg;
    }

    public void setMz(String mz) {
        this.mz = mz;
    }

    public String getMz() {
        return mz;
    }

    public void setSfzh(String sfzh) {
        this.sfzh = sfzh;
    }

    public String getSfzh() {
        return sfzh;
    }

    public void setZy(String zy) {
        this.zy = zy;
    }

    public String getZy() {
        return zy;
    }

    public void setHy(String hy) {
        this.hy = hy;
    }

    public String getHy() {
        return hy;
    }

    public void setXzz(String xzz) {
        this.xzz = xzz;
    }

    public String getXzz() {
        return xzz;
    }

    public void setDh(String dh) {
        this.dh = dh;
    }

    public String getDh() {
        return dh;
    }

    public void setYb1(String yb1) {
        this.yb1 = yb1;
    }

    public String getYb1() {
        return yb1;
    }

    public void setHkdz(String hkdz) {
        this.hkdz = hkdz;
    }

    public String getHkdz() {
        return hkdz;
    }

    public void setYb2(String yb2) {
        this.yb2 = yb2;
    }

    public String getYb2() {
        return yb2;
    }

    public void setGzdwjdz(String gzdwjdz) {
        this.gzdwjdz = gzdwjdz;
    }

    public String getGzdwjdz() {
        return gzdwjdz;
    }

    public void setDwdh(String dwdh) {
        this.dwdh = dwdh;
    }

    public String getDwdh() {
        return dwdh;
    }

    public void setYb3(String yb3) {
        this.yb3 = yb3;
    }

    public String getYb3() {
        return yb3;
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

    public void setDz(String dz) {
        this.dz = dz;
    }

    public String getDz() {
        return dz;
    }

    public void setDh2(String dh2) {
        this.dh2 = dh2;
    }

    public String getDh2() {
        return dh2;
    }

    public void setRytj(String rytj) {
        this.rytj = rytj;
    }

    public String getRytj() {
        return rytj;
    }

    public void setRysj(Date rysj) {
        this.rysj = rysj;
    }

    public Date getRysj() {
        return rysj;
    }

    public void setRysjs(Integer rysjs) {
        this.rysjs = rysjs;
    }

    public Integer getRysjs() {
        return rysjs;
    }

    public void setRykb(String rykb) {
        this.rykb = rykb;
    }

    public String getRykb() {
        return rykb;
    }

    public void setRybf(String rybf) {
        this.rybf = rybf;
    }

    public String getRybf() {
        return rybf;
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

    public void setCysjs(Integer cysjs) {
        this.cysjs = cysjs;
    }

    public Integer getCysjs() {
        return cysjs;
    }

    public void setCykb(String cykb) {
        this.cykb = cykb;
    }

    public String getCykb() {
        return cykb;
    }

    public void setCybf(String cybf) {
        this.cybf = cybf;
    }

    public String getCybf() {
        return cybf;
    }

    public void setSjzyts(Integer sjzyts) {
        this.sjzyts = sjzyts;
    }

    public Integer getSjzyts() {
        return sjzyts;
    }

    public void setMzzd(String mzzd) {
        this.mzzd = mzzd;
    }

    public String getMzzd() {
        return mzzd;
    }

    public void setJbbm(String jbbm) {
        this.jbbm = jbbm;
    }

    public String getJbbm() {
        return jbbm;
    }

    public void setWbyy(String wbyy) {
        this.wbyy = wbyy;
    }

    public String getWbyy() {
        return wbyy;
    }

    public void setH23(String h23) {
        this.h23 = h23;
    }

    public String getH23() {
        return h23;
    }

    public void setBlzd(String blzd) {
        this.blzd = blzd;
    }

    public String getBlzd() {
        return blzd;
    }

    public void setJbmm(String jbmm) {
        this.jbmm = jbmm;
    }

    public String getJbmm() {
        return jbmm;
    }

    public void setBlh(String blh) {
        this.blh = blh;
    }

    public String getBlh() {
        return blh;
    }

    public void setYwgm(String ywgm) {
        this.ywgm = ywgm;
    }

    public String getYwgm() {
        return ywgm;
    }

    public void setGmyw(String gmyw) {
        this.gmyw = gmyw;
    }

    public String getGmyw() {
        return gmyw;
    }

    public void setSwhzsj(String swhzsj) {
        this.swhzsj = swhzsj;
    }

    public String getSwhzsj() {
        return swhzsj;
    }

    public void setXx(String xx) {
        this.xx = xx;
    }

    public String getXx() {
        return xx;
    }

    public void setRh(String rh) {
        this.rh = rh;
    }

    public String getRh() {
        return rh;
    }

    public void setKzr(String kzr) {
        this.kzr = kzr;
    }

    public String getKzr() {
        return kzr;
    }

    public void setZrys(String zrys) {
        this.zrys = zrys;
    }

    public String getZrys() {
        return zrys;
    }

    public void setZzys(String zzys) {
        this.zzys = zzys;
    }

    public String getZzys() {
        return zzys;
    }

    public void setZyys(String zyys) {
        this.zyys = zyys;
    }

    public String getZyys() {
        return zyys;
    }

    public void setZrhs(String zrhs) {
        this.zrhs = zrhs;
    }

    public String getZrhs() {
        return zrhs;
    }

    public void setJxys(String jxys) {
        this.jxys = jxys;
    }

    public String getJxys() {
        return jxys;
    }

    public void setSxys(String sxys) {
        this.sxys = sxys;
    }

    public String getSxys() {
        return sxys;
    }

    public void setBmy(String bmy) {
        this.bmy = bmy;
    }

    public String getBmy() {
        return bmy;
    }

    public void setBazl(String bazl) {
        this.bazl = bazl;
    }

    public String getBazl() {
        return bazl;
    }

    public void setZkys(String zkys) {
        this.zkys = zkys;
    }

    public String getZkys() {
        return zkys;
    }

    public void setZkhs(String zkhs) {
        this.zkhs = zkhs;
    }

    public String getZkhs() {
        return zkhs;
    }

    public void setZkrq(Date zkrq) {
        this.zkrq = zkrq;
    }

    public Date getZkrq() {
        return zkrq;
    }

    public void setLyfs(String lyfs) {
        this.lyfs = lyfs;
    }

    public String getLyfs() {
        return lyfs;
    }

    public void setYzzyYljg(String yzzyYljg) {
        this.yzzyYljg = yzzyYljg;
    }

    public String getYzzyYljg() {
        return yzzyYljg;
    }

    public void setWsyYljg(String wsyYljg) {
        this.wsyYljg = wsyYljg;
    }

    public String getWsyYljg() {
        return wsyYljg;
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

    public void setRyqT(Long ryqT) {
        this.ryqT = ryqT;
    }

    public Long getRyqT() {
        return ryqT;
    }

    public void setRyqXs(Long ryqXs) {
        this.ryqXs = ryqXs;
    }

    public Long getRyqXs() {
        return ryqXs;
    }

    public void setRyqF(Long ryqF) {
        this.ryqF = ryqF;
    }

    public Long getRyqF() {
        return ryqF;
    }

    public void setRyhT(Long ryhT) {
        this.ryhT = ryhT;
    }

    public Long getRyhT() {
        return ryhT;
    }

    public void setRyhXs(Long ryhXs) {
        this.ryhXs = ryhXs;
    }

    public Long getRyhXs() {
        return ryhXs;
    }

    public void setRyhF(Long ryhF) {
        this.ryhF = ryhF;
    }

    public Long getRyhF() {
        return ryhF;
    }

    public void setShfyqzss(String shfyqzss) {
        this.shfyqzss = shfyqzss;
    }

    public String getShfyqzss() {
        return shfyqzss;
    }

    public void setBlfx(String blfx) {
        this.blfx = blfx;
    }

    public String getBlfx() {
        return blfx;
    }

    public void setDbzgl(String dbzgl) {
        this.dbzgl = dbzgl;
    }

    public String getDbzgl() {
        return dbzgl;
    }

    public void setSslcljgl(String sslcljgl) {
        this.sslcljgl = sslcljgl;
    }

    public String getSslcljgl() {
        return sslcljgl;
    }

    public void setSsdrgsgl(String ssdrgsgl) {
        this.ssdrgsgl = ssdrgsgl;
    }

    public String getSsdrgsgl() {
        return ssdrgsgl;
    }

    public void setKsssy(String ksssy) {
        this.ksssy = ksssy;
    }

    public String getKsssy() {
        return ksssy;
    }

    public void setXjpybbsj(String xjpybbsj) {
        this.xjpybbsj = xjpybbsj;
    }

    public String getXjpybbsj() {
        return xjpybbsj;
    }

    public void setFdcrb(String fdcrb) {
        this.fdcrb = fdcrb;
    }

    public String getFdcrb() {
        return fdcrb;
    }

    public void setZlfqT(String zlfqT) {
        this.zlfqT = zlfqT;
    }

    public String getZlfqT() {
        return zlfqT;
    }

    public void setZlfqN(String zlfqN) {
        this.zlfqN = zlfqN;
    }

    public String getZlfqN() {
        return zlfqN;
    }

    public void setZlfqM(String zlfqM) {
        this.zlfqM = zlfqM;
    }

    public String getZlfqM() {
        return zlfqM;
    }

    public void setApgar(Long apgar) {
        this.apgar = apgar;
    }

    public Long getApgar() {
        return apgar;
    }

    public void setYngr(String yngr) {
        this.yngr = yngr;
    }

    public String getYngr() {
        return yngr;
    }

    public void setYgmc(String ygmc) {
        this.ygmc = ygmc;
    }

    public String getYgmc() {
        return ygmc;
    }

    public void setYzzdzg(String yzzdzg) {
        this.yzzdzg = yzzdzg;
    }

    public String getYzzdzg() {
        return yzzdzg;
    }

    public void setQj(String qj) {
        this.qj = qj;
    }

    public String getQj() {
        return qj;
    }

    public void setRyrcsspddf(Long ryrcsspddf) {
        this.ryrcsspddf = ryrcsspddf;
    }

    public Long getRyrcsspddf() {
        return ryrcsspddf;
    }

    public void setCyrcsspddf(Long cyrcsspddf) {
        this.cyrcsspddf = cyrcsspddf;
    }

    public Long getCyrcsspddf() {
        return cyrcsspddf;
    }

    public void setSxpz(String sxpz) {
        this.sxpz = sxpz;
    }

    public String getSxpz() {
        return sxpz;
    }

    public void setSxl(BigDecimal sxl) {
        this.sxl = sxl;
    }

    public BigDecimal getSxl() {
        return sxl;
    }

    public void setSxldw(String sxldw) {
        this.sxldw = sxldw;
    }

    public String getSxldw() {
        return sxldw;
    }

    public void setSserylx(String sserylx) {
        this.sserylx = sserylx;
    }

    public String getSserylx() {
        return sserylx;
    }

    public void setYbjsdj(Long ybjsdj) {
        this.ybjsdj = ybjsdj;
    }

    public Long getYbjsdj() {
        return ybjsdj;
    }

    public void setZyyllx(String zyyllx) {
        this.zyyllx = zyyllx;
    }

    public String getZyyllx() {
        return zyyllx;
    }

    public void setZllx(String zllx) {
        this.zllx = zllx;
    }

    public String getZllx() {
        return zllx;
    }

    public void setTjhlts(Integer tjhlts) {
        this.tjhlts = tjhlts;
    }

    public Integer getTjhlts() {
        return tjhlts;
    }

    public void setYjhlts(Integer yjhlts) {
        this.yjhlts = yjhlts;
    }

    public Integer getYjhlts() {
        return yjhlts;
    }

    public void setEjhlts(Integer ejhlts) {
        this.ejhlts = ejhlts;
    }

    public Integer getEjhlts() {
        return ejhlts;
    }

    public void setSjhlts(Integer sjhlts) {
        this.sjhlts = sjhlts;
    }

    public Integer getSjhlts() {
        return sjhlts;
    }

    public void setYbzffs(String ybzffs) {
        this.ybzffs = ybzffs;
    }

    public String getYbzffs() {
        return ybzffs;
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

    public void setDdyljgdm(String ddyljgdm) {
        this.ddyljgdm = ddyljgdm;
    }

    public String getDdyljgdm() {
        return ddyljgdm;
    }

    public void setAkb020(String akb020) {
        this.akb020 = akb020;
    }

    public String getAkb020() {
        return akb020;
    }

    public void setFileDate(Date fileDate) {
        this.fileDate = fileDate;
    }

    public Date getFileDate() {
        return fileDate;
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

    public void setZzysdm(String zzysdm) {
        this.zzysdm = zzysdm;
    }

    public String getZzysdm() {
        return zzysdm;
    }

    public void setRybfdm(String rybfdm) {
        this.rybfdm = rybfdm;
    }

    public String getRybfdm() {
        return rybfdm;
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

    public void setZyh(String zyh) {
        this.zyh = zyh;
    }

    public String getZyh() {
        return zyh;
    }

    public void setAke039(BigDecimal ake039) {
        this.ake039 = ake039;
    }

    public BigDecimal getAke039() {
        return ake039;
    }

    public void setAke029(BigDecimal ake029) {
        this.ake029 = ake029;
    }

    public BigDecimal getAke029() {
        return ake029;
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

    public void setSbmtStatus(String sbmtStatus) {
        this.sbmtStatus = sbmtStatus;
    }

    public String getSbmtStatus() {
        return sbmtStatus;
    }

    public void setDataStatus(Integer dataStatus) {
        this.dataStatus = dataStatus;
    }

    public Integer getDataStatus() {
        return dataStatus;
    }

    public void setAae100(Integer aae100) {
        this.aae100 = aae100;
    }

    public Integer getAae100() {
        return aae100;
    }

    public void setSbmtTmstmp(Date sbmtTmstmp) {
        this.sbmtTmstmp = sbmtTmstmp;
    }

    public Date getSbmtTmstmp() {
        return sbmtTmstmp;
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
                .append("n041MainId", getN041MainId())
                .append("nid", getNid())
                .append("aaz217", getAaz217())
                .append("username", getUsername())
                .append("ylfkfs", getYlfkfs())
                .append("jkkh", getJkkh())
                .append("zycs", getZycs())
                .append("bah", getBah())
                .append("xm", getXm())
                .append("xb", getXb())
                .append("csrq", getCsrq())
                .append("nl", getNl())
                .append("gj", getGj())
                .append("bzyzsnl", getBzyzsnl())
                .append("xsecstz", getXsecstz())
                .append("xserytz", getXserytz())
                .append("csd", getCsd())
                .append("gg", getGg())
                .append("mz", getMz())
                .append("sfzh", getSfzh())
                .append("zy", getZy())
                .append("hy", getHy())
                .append("xzz", getXzz())
                .append("dh", getDh())
                .append("yb1", getYb1())
                .append("hkdz", getHkdz())
                .append("yb2", getYb2())
                .append("gzdwjdz", getGzdwjdz())
                .append("dwdh", getDwdh())
                .append("yb3", getYb3())
                .append("lxrxm", getLxrxm())
                .append("gx", getGx())
                .append("dz", getDz())
                .append("dh2", getDh2())
                .append("rytj", getRytj())
                .append("rysj", getRysj())
                .append("rysjs", getRysjs())
                .append("rykb", getRykb())
                .append("rybf", getRybf())
                .append("zkkb", getZkkb())
                .append("cysj", getCysj())
                .append("cysjs", getCysjs())
                .append("cykb", getCykb())
                .append("cybf", getCybf())
                .append("sjzyts", getSjzyts())
                .append("mzzd", getMzzd())
                .append("jbbm", getJbbm())
                .append("wbyy", getWbyy())
                .append("h23", getH23())
                .append("blzd", getBlzd())
                .append("jbmm", getJbmm())
                .append("blh", getBlh())
                .append("ywgm", getYwgm())
                .append("gmyw", getGmyw())
                .append("swhzsj", getSwhzsj())
                .append("xx", getXx())
                .append("rh", getRh())
                .append("kzr", getKzr())
                .append("zrys", getZrys())
                .append("zzys", getZzys())
                .append("zyys", getZyys())
                .append("zrhs", getZrhs())
                .append("jxys", getJxys())
                .append("sxys", getSxys())
                .append("bmy", getBmy())
                .append("bazl", getBazl())
                .append("zkys", getZkys())
                .append("zkhs", getZkhs())
                .append("zkrq", getZkrq())
                .append("lyfs", getLyfs())
                .append("yzzyYljg", getYzzyYljg())
                .append("wsyYljg", getWsyYljg())
                .append("sfzzyjh", getSfzzyjh())
                .append("md", getMd())
                .append("ryqT", getRyqT())
                .append("ryqXs", getRyqXs())
                .append("ryqF", getRyqF())
                .append("ryhT", getRyhT())
                .append("ryhXs", getRyhXs())
                .append("ryhF", getRyhF())
                .append("shfyqzss", getShfyqzss())
                .append("blfx", getBlfx())
                .append("dbzgl", getDbzgl())
                .append("sslcljgl", getSslcljgl())
                .append("ssdrgsgl", getSsdrgsgl())
                .append("ksssy", getKsssy())
                .append("xjpybbsj", getXjpybbsj())
                .append("fdcrb", getFdcrb())
                .append("zlfqT", getZlfqT())
                .append("zlfqN", getZlfqN())
                .append("zlfqM", getZlfqM())
                .append("apgar", getApgar())
                .append("yngr", getYngr())
                .append("ygmc", getYgmc())
                .append("yzzdzg", getYzzdzg())
                .append("qj", getQj())
                .append("ryrcsspddf", getRyrcsspddf())
                .append("cyrcsspddf", getCyrcsspddf())
                .append("sxpz", getSxpz())
                .append("sxl", getSxl())
                .append("sxldw", getSxldw())
                .append("sserylx", getSserylx())
                .append("ybjsdj", getYbjsdj())
                .append("zyyllx", getZyyllx())
                .append("zllx", getZllx())
                .append("tjhlts", getTjhlts())
                .append("yjhlts", getYjhlts())
                .append("ejhlts", getEjhlts())
                .append("sjhlts", getSjhlts())
                .append("ybzffs", getYbzffs())
                .append("patSn", getPatSn())
                .append("visSn", getVisSn())
                .append("batnumer", getBatnumer())
                .append("ddyljgdm", getDdyljgdm())
                .append("akb020", getAkb020())
                .append("fileDate", getFileDate())
                .append("mainDiagGroupCode", getMainDiagGroupCode())
                .append("mainDiagGroupName", getMainDiagGroupName())
                .append("updateTime", getUpdateTime())
                .append("zzysdm", getZzysdm())
                .append("rybfdm", getRybfdm())
                .append("hxjsyTs", getHxjsyTs())
                .append("hxjsyXs", getHxjsyXs())
                .append("hxjsyFz", getHxjsyFz())
                .append("zyh", getZyh())
                .append("ake039", getAke039())
                .append("ake029", getAke029())
                .append("checkStatus", getCheckStatus())
                .append("taskId", getTaskId())
                .append("taskLogId", getTaskLogId())
                .append("sbmtStatus", getSbmtStatus())
                .append("dataStatus", getDataStatus())
                .append("aae100", getAae100())
                .append("sbmtTmstmp", getSbmtTmstmp())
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
