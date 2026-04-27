package com.org.dsmms.busi.trans;

import lombok.Data;

/**
 * @author 不知名小卒
 * @create 2023-04-21 11:24
 * @Describe 保存excel列名
 */
public enum ExcelColName {
    COL_NAME_PAT_IN_HOS_ID("PAT_IN_HOS_ID", "", "", "col1"),
    COL_NAME_JGMC("USERNAME", "机构名称", "col5", "col2"),
    COL_NAME_XM("XM", "姓名", "col10", "col3"),
    COL_NAME_XB("XB", "性别", "col11", "col4"),
    COL_NAME_CSRQ("CSRQ", "出生日期", "col12", "col5"),
    COL_NAME_RYSJ("RYSJ", "入院时间", "col37", "col6"),
    COL_NAME_ZYZD("ZYZD", "主要诊断", "col49", "col7"),
    COL_NAME_BAH("BAH", "病案号", "col9", "col8"),
    COL_NAME_YLFKFS("YLFKFS", "医疗付款方式", "col6", "col9"),
    COL_NAME_XZZ("XZZ", "现住址", "col24", "col10"),
    COL_NAME_JKKH("JKKH", "健康卡号", "col7", "col11"),
    COL_NAME_ZYCS("ZYCS", "住院次数", "col8", "col12"),
    COL_NAME_NL("NL", "年龄", "col13", "col13"),
    COL_NAME_GJ("GJ", "国籍", "col14", "col14"),
    COL_NAME_BZYZSNL("BZYZSNL", "（年龄不足1周岁）年龄", "col15", "col15"),
    COL_NAME_XSECSTZ("XSECSTZ", "新生儿出生体重", "col16", "col16"),
    COL_NAME_XSERYTZ("XSERYTZ", "新生儿入院体重", "col17", "col17"),
    COL_NAME_CSD("CSD", "出生地", "col18", "col18"),
    COL_NAME_GG("GG", "籍贯", "col19", "col19"),
    COL_NAME_MZ("MZ", "民族", "col20", "col20"),
    COL_NAME_ZY("ZY", "职业", "col22", "col21"),
    COL_NAME_ZYDM("ZYDM", "职业代码", "", "col22"),
    COL_NAME_HY("HY", "婚姻", "col23", "col23"),
    COL_NAME_YB1("YB1", "邮编", "col26", "col24"),
    COL_NAME_YB2("YB2", "邮编", "col28", "col25"),
    COL_NAME_DWDH("DWDH", "单位电话", "col30", "col26"),
    COL_NAME_YB3("YB3", "邮编", "col31", "col27"),
    COL_NAME_LXRXM("LXRXM", "联系人姓名", "col32", "col28"),
    COL_NAME_GX("GX", "关系", "col33", "col29"),
    COL_NAME_RYTJ("RYTJ", "入院途径", "col36", "col30"),
    COL_NAME_RYSJS("RYSJS", "入院时间-时", "col38", "col31"),
    COL_NAME_RYKB("RYKB", "入院科别", "col39", "col32"),
    COL_NAME_RYBF("RYBF", "入院病房", "col40", "col33"),
    COL_NAME_ZKKB("ZKKB", "转科科别", "col41", "col34"),
    COL_NAME_CYSJ("CYSJ", "出院时间", "col42", "col35"),
    COL_NAME_CYRQ("CYRQ", "出院日期", "", "col36"),
    COL_NAME_CYSJS("CYSJS", "出院时间_时", "col43", "col37"),
    COL_NAME_CYKB("CYKB", "出院科别", "col44", "col38"),
    COL_NAME_CYBF("CYBF", "出院病房", "col45", "col39"),
    COL_NAME_SJZYTS("SJZYTS", "实际住院天数", "col45", "col40"),
    COL_NAME_ZYTS("ZYTS", "住院天数", "col45", "col41"),
    COL_NAME_WBYY("WBYY", "中毒的外部原因", "col112", "col71"),
    COL_NAME_H23("H23", "损伤中毒原因疾病编码", "col113", "col72"),
    COL_NAME_BLZD("BLZD", "病理诊断", "col114", "col73"),
    COL_NAME_JBMM("JBMM", "病理疾病编码", "col115", "col74"),
    COL_NAME_BLH("BLH", "病理号", "col116", "col75"),
    COL_NAME_YWGM("YWGM", "药物过敏", "col117", "col42"),
    COL_NAME_GMYW("GMYW", "过敏药物", "col118", "col43"),
    COL_NAME_SWHZSJ("SWHZSJ", "死亡患者尸检标志", "col119", "col44"),
    COL_NAME_XX("XX", "血型", "col120", "col45"),
    COL_NAME_RH("RH", "Rh", "col121", "col46"),
    COL_NAME_KZR("KZR", "科主任", "col122", "col47"),
    COL_NAME_ZRYS("ZRYS", "主任（副主任）医师", "col123", "col48"),
    COL_NAME_ZZYS("ZZYS", "主治医师", "col124", "col49"),
    COL_NAME_ZYYS("ZYYS", "住院医师", "col125", "col50"),
    COL_NAME_ZRHS("ZRHS", "责任护士", "col126", "col51"),
    COL_NAME_JXYS("JXYS", "进修医师", "col127", "col52"),
    COL_NAME_SXYS("SXYS", "实习医师", "col128", "col53"),
    COL_NAME_BMY("BMY", "编码员", "col129", "col54"),
    COL_NAME_BAZL("BAZL", "病案质量", "col130", "col55"),
    COL_NAME_ZKYS("ZKYS", "质控医师", "col131", "col56"),
    COL_NAME_ZKHS("ZKHS", "质控护士", "col132", "col57"),
    COL_NAME_ZKRQ("ZKRQ", "质控日期", "col133", "col58"),
    COL_NAME_LYFS("LYFS", "离院方式", "col354", "col59"),
    COL_NAME_YZZY_YLJG("YZZY_YLJG", "医嘱转院，拟接收医疗机构名称", "col355", "col60"),
    COL_NAME_WSY_YLJG("WSY_YLJG", "医嘱转社区卫生服务机构/乡镇卫生院，拟接收医疗机构名称", "col356", "col61"),
    COL_NAME_SFZZYJH("SFZZYJH", "是否有出院31天内再入院计划", "col357", "col62"),
    COL_NAME_MD("MD", "目的", "col358", "col63"),
    COL_NAME_RYQ_T("RYQ_T", "颅脑损伤患者昏迷时", "col359", "col64"),
    COL_NAME_RYQ_XS("RYQ_XS", "颅脑损伤患者昏迷时", "col360", "col65"),
    COL_NAME_RYQ_F("RYQ_F", "颅脑损伤患者昏迷时", "col361", "col66"),
    COL_NAME_RYH_T("RYH_T", "颅脑损伤患者昏迷时", "col362", "col67"),
    COL_NAME_RYH_XS("RYH_XS", "颅脑损伤患者昏迷时", "col363", "col68"),
    COL_NAME_RYH_F("RYH_F", "颅脑损伤患者昏迷时", "col364", "col69"),
    COL_NAME_ZYLSH("ZYLSH", "住院流水号", "col1", "col76"),
    COL_NAME_DDUSERID("DDUSERID", "定点医疗机构代码", "col2", "col77"),
    COL_NAME_DDUSERNAME("DDUSERNAME", "定点医疗机构名称", "col3", "col78"),
    COL_NAME_JGDM("USERID", "机构代码", "col4", "col79"),
    //COL_NAME_BZYZS_NL("BZYZS_NL", "年龄(月)", "col15", "col80"),
    COL_NAME_SFZH("SFZH", "身份证号", "col21", "col81"),
    COL_NAME_DH("DH", "电话", "col25", "col82"),
    COL_NAME_DH1("DH1", "电话1", "col35", "col83"),
    COL_NAME_HKDZ("HKDZ", "户口地址", "col27", "col84"),
    COL_NAME_GZDWJDZ("GZDWJDZ ", "工作单位及地址", "col29", "col85"),
    COL_NAME_DZ("DZ ", "地址", "col34", "col86");


    private String colCode;
    private String colName;
    private String colLocation;
    private String tranLocation;

    ExcelColName() {
    }

    ExcelColName(String colCode, String colName, String colLocation, String tranLocation) {
        this.colCode = colCode;
        this.colName = colName;
        this.colLocation = colLocation;
        this.tranLocation = tranLocation;
    }

    public String getColName() {
        return colName;
    }

    public void setColName(String colName) {
        this.colName = colName;
    }

    public String getColCode() {
        return colCode;
    }

    public void setColCode(String colCode) {
        this.colCode = colCode;
    }

    public String getColLocation() {
        return colLocation;
    }

    public void setColLocation(String colLocation) {

        this.colLocation = colLocation;
    }

    public String getTranLocation() {
        return tranLocation;
    }

    public void setTranLocaltion(String tranLocation) {
        this.tranLocation = tranLocation;
    }
}
