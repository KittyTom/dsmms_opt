package com.org.dsmms.busi.drg.service.impl;


import com.org.dsmms.busi.common.domain.OperationDict;
import com.org.dsmms.busi.common.service.IOperationDictService;
import com.org.dsmms.busi.drg.domain.*;
import com.org.dsmms.busi.drg.service.*;
import com.org.dsmms.busi.drg.utils.*;
import com.org.dsmms.common.utils.ListUtil;
import com.org.dsmms.common.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * @author 不知名小卒
 * @create 2022-12-15 13:55
 * @Describe
 */
@Service
public class DRGServiceImpl implements IDRGService {
    //MDC诊断
    @Autowired
    private IDrgMdcDiagService drgMdcDiagService;
    //ADRG诊断
    @Autowired
    private IDrgAdrgDiagService drgAdrgDiagService;
    //ADRG手术
    @Autowired
    private IDrgAdrgOperService drgAdrgOperService;
    //DRG分组规则
    @Autowired
    private IDrgGroupRuleService drgGroupRuleService;
    //MCC
    @Autowired
    private IDrgMccService drgMccService;
    //
    @Autowired
    private IDrgCcService drgCcService;
    //排除诊断表
    @Autowired
    private IDrgExcludeService drgExcludeService;
    //标准手术集
    @Autowired
    private IOperationDictService operationDictService;
    @Autowired
    private IDrgDataOriginService drgDataOriginService;

    /**
     * 获取DRG编码
     *
     * @param main_diag_code          主要诊断编码
     * @param other_diag_code         其他诊断编码
     * @param main_operation_code     主要手术编码
     * @param other_operation_code    其他手术编码
     * @param sex                     性别 数据类型enum sex {男, 女};
     * @param newborn_birth_weight    新生儿体重
     * @param age_large_than_one_year 年龄
     * @param age_less_than_one_year  新生儿年龄
     * @param key                     控制是否启用QY分组
     * @return
     * @throws Exception
     */
    @Override
    public Data getdrg(String main_diag_code, List<String> other_diag_code, String main_operation_code, List<String> other_operation_code, Enum sex, int newborn_birth_weight, int age_large_than_one_year, int age_less_than_one_year, boolean key, DataOrigin dataOrigin) throws Exception {
        try {
            //主要诊断的MDC编码
            String main_diag_MDC;
            //ADRG编码
            String ADRGcode;
            //DRG编码
            String DRGcode;
            //返回数据集合
            Data data;
            if (main_diag_code == null) return new Data(1, "主诊断编码不能为空", null);
            if ((sex != DataOrigin.sex.男 && sex != DataOrigin.sex.女) || sex == null)
                return new Data(2, "性别不合法", null);
            if ((age_large_than_one_year > 0 && age_less_than_one_year > 0))
                return new Data(3, "只能为超出1周岁或不足一周岁", null);
            if ((age_large_than_one_year < 0 && age_less_than_one_year < 0))
                return new Data(11, "请求参数格式不合理，（年龄）必须有一个年龄大于0，新生儿、非新生儿", null);

            String pd1 = MDC.getMDC_PD1(dataOrigin.getMDC_map(), main_diag_code);
            if (pd1 == null)
                return new Data(6, "主诊断编码不在MDC诊断的可识别的范围内。系统可识别的主诊断编码为医保版的诊断ICD编码", "0000");

            main_diag_MDC = MDC.getMDCCode(dataOrigin.getMDC_map(), main_diag_code);

            List<String> pd2 = ADRG.getADRG_PD2(dataOrigin.getADRG_ZD_map(), main_diag_code, main_diag_MDC);
            long endTime3 = System.currentTimeMillis(); //获取结束时间

            if (pd2.size() == 0) {
                return new Data(6, "主诊断编码不在ADRG诊断的可识别的范围内。系统可识别的主诊断编码为医保版的诊断ICD编码", "0000");
            }
            Map<String, Object> sd1ANDSD2 = getSD1ANDSD2(dataOrigin.getMDC_map(), dataOrigin.getADRG_ZD_map(), other_diag_code);
            Map<String, Object> op2ANDMO2 = getOP2ANDMO2(dataOrigin.getADRG_SS_map(), main_operation_code, other_operation_code, dataOrigin);

            List<String> sd1 = (List<String>) sd1ANDSD2.get("sd1");
            List<String> sd2 = (List<String>) sd1ANDSD2.get("sd2");
            List<String> mo2 = (List<String>) op2ANDMO2.get("mo2");
            List<String> op2 = (List<String>) op2ANDMO2.get("op2");

            int op = ADRG.isop(dataOrigin.getBZSS_map(), main_operation_code);
            //判断是否是多发性创伤
            long mstartTime = System.currentTimeMillis();//获取开始时间

            //去除重复
            pd2 = Utli.DuplicateRemoval(pd2);
            sd1 = Utli.DuplicateRemoval(sd1);
            sd2 = Utli.DuplicateRemoval(sd2);
            op2 = Utli.DuplicateRemoval(op2);
            mo2 = Utli.DuplicateRemoval(mo2);
            boolean multi_wound = getmulti_wound(main_diag_code, dataOrigin.getMDC_map(), sd1);

            //获取对应的RDG规则数据
            List<String[]> gzlist = DRGGZ.getGZ(dataOrigin.getDRG_GZ_map(), main_diag_MDC);

            //病例数据集合
            Map<String, Object> gz = new HashMap<>();
            gz.put("pd1", pd1);
            gz.put("pd2", pd2);
            gz.put("sd1", sd1);
            gz.put("sd2", sd2);
            gz.put("op2", op2);
            gz.put("mo2", mo2);
            gz.put("op", op);
            gz.put("multi_wound", multi_wound);
            gz.put("gender", sex == DataOrigin.sex.男 ? 1 : 2);
            gz.put("newborn_birth_weight", newborn_birth_weight);
            gz.put("newborn_age_day", age_less_than_one_year);
            gz.put("age", age_large_than_one_year);
            gz.put("MDC_Code", main_diag_MDC);
            gz.put("key", key);

            List<String> adrgCode = new ArrayList<>();
            List<String> drglist = new ArrayList<>();

            //获得规则列表
            List<String[]> adrg_drg_Code = getGZList(dataOrigin.getDRG_GZ_map(), dataOrigin.getDRG_GZ_xq_map(), gz, gzlist);
            for (String[] s : adrg_drg_Code) {
                adrgCode.add(s[0]);
                drglist.add(s[1]);
            }
            ADRGcode = Utli.priority(adrgCode);
            if (ADRGcode == null) {//判断未入组的情况
                return new Data(0, "分组成功", "0000");
            }
            if (ADRGcode.charAt(1) == 'Q' && ADRGcode.charAt(2) == 'Y') {//若开启QY分组，得到QY的话不用判断第四位
                return new Data(0, "分组成功", ADRGcode);
            }

            other_diag_code = CCorMcc.PCZZ(dataOrigin.getPCZZ_map(), main_diag_code, other_diag_code);//排除和主要诊断同表的其他诊断
            if (other_diag_code != null) {

                if (CCorMcc.isCCOrMCC(dataOrigin.getCC_map(), dataOrigin.getMCC_map(), other_diag_code) == 1) {
                    DRGcode = ADRGcode + "1";
                } else if (CCorMcc.isCCOrMCC(dataOrigin.getCC_map(), dataOrigin.getMCC_map(), other_diag_code) == -1) {
                    DRGcode = ADRGcode + "3";
                } else {
                    DRGcode = ADRGcode + "5";
                }
            } else {
                DRGcode = ADRGcode + "5";
            }

            char c = ADRGcode.charAt(0);
            //判断其他手术全部不识别是否报错
            if (c == 'A' || c == 'F' || c == 'J' || c == 'N') {
                if (other_operation_code != null ||
                        other_operation_code.size() != 0) {
                    if (mo2 == null || mo2.size() == 0) {
                        if (op2.size() == 0)
                            new Data(9, "其它手术编码不在可识别的范围内。系统可识别的其它手术编码为医保版的手术ICD编码", DRGcode);
                    } else if (mo2.size() != 0) {
                        if (op2.size() == mo2.size()) {
                            if (op2.size() == 0)
                                new Data(9, "其它手术编码不在可识别的范围内。系统可识别的其它手术编码为医保版的手术ICD编码", DRGcode);
                        }
                    }
                }
            }
            //判断其他诊断全部不识别是否报错
            if ((c == 'P' || c == 'Y' || c == 'Z') && (other_operation_code != null || !other_operation_code.isEmpty())) {

                if (c == 'Z') {
                    if (sd2.size() == 0)
                        return new Data(7, "其它诊断编码不在ADRG诊断表的可识别的范围内。系统可识别的其它诊断编码为医保版的诊断ICD编码", DRGcode);
                } else {
                    if (sd1.size() == 0)
                        return new Data(7, "其它诊断编码不在MDC诊断表的可识别的范围内。系统可识别的其它诊断编码为医保版的诊断ICD编码", DRGcode);
                }

            }
            //判断主要手术不识别是否报错
            if (main_operation_code != null) {
                if ((c != 'S' && c != 'T' && c != 'U' && c != 'X' && c != 'Y') && !main_operation_code.isEmpty()) {
//                    System.out.println(ADRGcode);
                    if (mo2.size() == 0)
                        return new Data(8, "主手术编码不在可识别的范围内。系统可识别的主手术断编码为医保版的手术ICD编码", DRGcode);
                }
            }


            return data = new Data(0, "分组成功", DRGcode);
        } catch (Exception e) {
            e.printStackTrace();
            return new Data(10, "未知原因的异常", null);
        }
    }


    public DataOrigin dataLoad1() {
        DataOrigin dataOrigin = new DataOrigin();
        long begin = System.currentTimeMillis();
        //5
        drgDataOriginService.getMdcDiagMap(dataOrigin);
        //Map<String, List<String[]>> mdcDiagMap = drgMdcDiagService.getMdcDiagMap();
        //4
        drgDataOriginService.getAdrgZdMap(dataOrigin);
        // Map<String, List<String[]>> adrgZdMap = drgAdrgDiagService.getAdrgZdMap();
        //5
        drgDataOriginService.getAdrgSsMap(dataOrigin);
        // Map<String, List<String[]>> adrgSsMap = drgAdrgOperService.getAdrgSsMap();
        //4
        drgDataOriginService.getBZMap(dataOrigin);
        // Map<String, Boolean> bzMap = operationDictService.getBZMap();
        //1
        drgDataOriginService.getOtherMap(dataOrigin);
        //Map<String, List<String[]>> drg_gz_map = drgGroupRuleService.getDRG_GZ_map();
        //Map<String, List<String[]>> drgGzXqMap = drgGroupRuleService.getDrgGzXqMap();
        //1.5
        //Map<String, String> pczzMap = drgExcludeService.getPczzMap();
        //7
        drgDataOriginService.getCMap(dataOrigin);
        //Map<String, Boolean> cMap = drgCcService.getCMap();
        //2
        drgDataOriginService.getMccMap(dataOrigin);
        //Map<String, Boolean> mccMap = drgMccService.getMccMap();
        // dataOrigin.setMDC_map(mdcDiagMap);
        //dataOrigin.setADRG_ZD_map(adrgZdMap);
        //dataOrigin.setADRG_SS_map(adrgSsMap);
        //dataOrigin.setBZSS_map(bzMap);
        //dataOrigin.setDRG_GZ_map(drg_gz_map);
        //dataOrigin.setDRG_GZ_xq_map(drgGzXqMap);
        //dataOrigin.setPCZZ_map(pczzMap);
        //dataOrigin.setCC_map(cMap);
        //dataOrigin.setMCC_map(mccMap);
        while (true) {
            long end = System.currentTimeMillis();
//            if (end - begin > 100000) {
//                throw new RuntimeException("加载数据源超时！");
//            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            List<Integer> sizes = new ArrayList<>();
            sizes.add(dataOrigin.getADRG_SS_map() == null ? 0 : dataOrigin.getADRG_SS_map().size());
            sizes.add(dataOrigin.getADRG_ZD_map() == null ? 0 : dataOrigin.getADRG_ZD_map().size());
            sizes.add(dataOrigin.getMDC_map() == null ? 0 : dataOrigin.getMDC_map().size());
            sizes.add(dataOrigin.getDRG_GZ_map() == null ? 0 : dataOrigin.getDRG_GZ_map().size());
            sizes.add(dataOrigin.getDRG_GZ_xq_map() == null ? 0 : dataOrigin.getDRG_GZ_xq_map().size());
            sizes.add(dataOrigin.getCC_map() == null ? 0 : dataOrigin.getCC_map().size());
            sizes.add(dataOrigin.getMCC_map() == null ? 0 : dataOrigin.getMCC_map().size());
            sizes.add(dataOrigin.getBZSS_map() == null ? 0 : dataOrigin.getBZSS_map().size());
            sizes.add(dataOrigin.getPCZZ_map() == null ? 0 : dataOrigin.getPCZZ_map().size());
            if ((!sizes.contains(0))) {
                break;
            }
        }
        return dataOrigin;
    }

    @Override
    public DataOrigin dataLoad() {
        DataOrigin dataOrigin = new DataOrigin();
        //5
        Map<String, List<String[]>> mdcDiagMap = drgMdcDiagService.getMdcDiagMap();
        //4
        Map<String, List<String[]>> adrgZdMap = drgAdrgDiagService.getAdrgZdMap();
        //5
        Map<String, List<String[]>> adrgSsMap = drgAdrgOperService.getAdrgSsMap();
        //4
        Map<String, Boolean> bzMap = operationDictService.getBZMap();
        //1

        Map<String, List<String[]>> drg_gz_map = drgGroupRuleService.getDRG_GZ_map();
        Map<String, List<String[]>> drgGzXqMap = drgGroupRuleService.getDrgGzXqMap();
        // 1.5
        Map<String, String> pczzMap = drgExcludeService.getPczzMap();
        //7

        Map<String, Boolean> cMap = drgCcService.getCMap();
        //2
        Map<String, Boolean> mccMap = drgMccService.getMccMap();
        dataOrigin.setMDC_map(mdcDiagMap);
        dataOrigin.setADRG_ZD_map(adrgZdMap);
        dataOrigin.setADRG_SS_map(adrgSsMap);
        dataOrigin.setBZSS_map(bzMap);
        dataOrigin.setDRG_GZ_map(drg_gz_map);
        dataOrigin.setDRG_GZ_xq_map(drgGzXqMap);
        dataOrigin.setPCZZ_map(pczzMap);
        dataOrigin.setCC_map(cMap);
        dataOrigin.setMCC_map(mccMap);

        return dataOrigin;
    }

    /**
     * 判断是否为多发创伤
     *
     * @param main_code 主要诊断代码
     * @param MDC_map   MDC诊断数据
     * @param sd1       其他诊断的MDC属性值
     * @return
     */
    public boolean getmulti_wound(String main_code, Map<String, List<String[]>> MDC_map, List<String> sd1) {
        if (sd1.size() == 0) {
            return false;
        }
        List<String> list = new ArrayList<>();
        String mdcz = MDC.isMDCZ(MDC_map, main_code);//判断主要诊断是否是在MDCZ中
        if (mdcz != null) {
            list.add(mdcz);
        }
        for (String Z : sd1) {
            char Z0 = Z.charAt(0);
            if (Z0 == 'Z') {
                list.add(Z);
            }
        }
        list = Utli.DuplicateRemoval(list);//所有的Z分组MDC标签去重
        if (list.size() >= 2) {//有两个以上Z分组的MDC标签认定为多创伤
            return true;
        }
        return false;
    }

    /**
     * 获得符合规则的ADRG编码
     *
     * @param gzlist 规则
     * @param map    参数
     * @return
     */
    public List<String[]> getDRGCode(List<String[]> gzlist, Map<String, Object> map) {
        List<String[]> DRGCode_list = new ArrayList<>();
        int mapop = (int) map.get("op");

        for (String[] row : gzlist) {
            String[] code = new String[2];
            String Dcell = row[2].trim();
            String Ecell = row[3].trim();
            int op = Integer.parseInt(row[5].trim());
            if (Dcell.equals("-1")) {
                if (!Ecell.equals("1")) {
                    Map<String, Object> strMap = Utli.getStrMap(Ecell);
                    Map<String, Object> value = Utli.Value(strMap);

                    if (Utli.isADRGCode(value, map)) {
                        //判断主要手术编码是否在标准手术集
                        if (op == -1) { // 判断DRG规则表中的
                            if (op == mapop) {
                                code[0] = row[0].trim();
                                code[1] = row[1].trim();
                                DRGCode_list.add(code);
                            }
                        } else {
                            code[0] = row[0].trim();
                            code[1] = row[1].trim();
                            DRGCode_list.add(code);
                        }
                    }
                } else {
                    char c1 = row[0].trim().charAt(0);
                    String mdc_code = (String) map.get("MDC_Code");
                    char c2 = mdc_code.trim().charAt(3);
                    //验证和主要诊断的MDC编码是否一致
                    if (c1 == c2) {
                        if (op == -1) {
                            if (op == mapop) {
                                code[0] = row[0].trim();
                                code[1] = row[1].trim();
                                DRGCode_list.add(code);
                            }
                        } else {
                            code[0] = row[0].trim();
                            code[1] = row[1].trim();
                            DRGCode_list.add(code);
                        }
                    }


                }

            } else {
                if (!Ecell.equals("1")) {
                    Map<String, Object> DstrMap = Utli.getStrMap(Dcell);
                    Map<String, Object> Dvalue = Utli.Value(DstrMap);
                    Map<String, Object> EstrMap = Utli.getStrMap(Ecell);
                    Map<String, Object> Evalue = Utli.Value(EstrMap);
//                    System.out.println(Utli.isADRGCode(Dvalue,map));
//                    System.out.println(Utli.isADRGCode(Evalue,map));

                    if (Utli.isADRGCode(Dvalue, map) && Utli.isADRGCode(Evalue, map)) {
                        if (op == -1) {
                            if (op == mapop) {
                                code[0] = row[0].trim();
                                code[1] = row[1].trim();
                                DRGCode_list.add(code);
                            }
                        } else {
                            code[0] = row[0].trim();
                            code[1] = row[1].trim();
                            DRGCode_list.add(code);
                        }
                    }
                } else {
                    Map<String, Object> strMap = Utli.getStrMap(Dcell);
                    Map<String, Object> value = Utli.Value(strMap);
//                    System.out.println(Utli.isADRGCode(value,map));
//                    if (row[0].trim().equals("MDC")) {
//
//
//                    }
                    if (Utli.isADRGCode(value, map)) {
                        if (op == -1) {
                            if (op == mapop) {
                                code[0] = row[0].trim();
                                code[1] = row[1].trim();
                                DRGCode_list.add(code);
                            }
                        } else {
                            code[0] = row[0].trim();
                            code[1] = row[1].trim();
                            DRGCode_list.add(code);
                        }
                    }

                }

            }
        }

        return DRGCode_list;
    }

    /**
     * 给sd1和sd2添加数据
     *
     * @param map1           MDC 诊断数据
     * @param map2           ADRG 诊断数据
     * @param diag_code_List 其他诊断编码集合
     */
    public Map<String, Object> getSD1ANDSD2(Map<String, List<String[]>> map1, Map<String, List<String[]>> map2, List<String> diag_code_List) {
        Map<String, Object> map = new HashMap<>();
        if (diag_code_List == null) return map;
        List<String> sd1 = MDC.getMDC_SD1(map1, diag_code_List);
        List<String> sd2 = ADRG.getADRG_SD2(map2, diag_code_List);
        map.put("sd1", sd1);
        map.put("sd2", sd2);
        return map;
    }

    /**
     * 给mo2 op2 添加数据
     *
     * @param map                  ADRG 手术数据
     * @param main_operation_code  主要手术编码
     * @param other_operation_code 其他手术编码
     */
    public Map<String, Object> getOP2ANDMO2(Map<String, List<String[]>> map,
                                            String main_operation_code, List<String> other_operation_code, DataOrigin dataOrigin) {
        Map<String, Object> map1 = new HashMap<>();
        List<String> mo2 = new CopyOnWriteArrayList<>();
        List<String> op2 = new CopyOnWriteArrayList<>();
        if (main_operation_code != null) {
            mo2 = ADRG.getADRG_MO2(dataOrigin.getADRG_SS_map(), main_operation_code);
            if (other_operation_code != null || other_operation_code.size() != 0) {
                List operation_list = Utli.getList(other_operation_code, main_operation_code);
                op2 = ADRG.getADRG_OP2(dataOrigin.getADRG_SS_map(), operation_list);
            } else {
                op2 = mo2;
            }
            map1.put("op2", op2);
            map1.put("mo2", mo2);
        } else {
            map1.put("op2", op2);
            map1.put("mo2", mo2);
        }
        return map1;
    }

    /**
     * 获取ADRG编码列表
     *
     * @param map    非先期规则
     * @param xq_map 先期分组规则数据
     * @param gz     属性
     * @param gzlist 主要诊断的MDC编码对应的规则
     * @return
     */

    public List<String[]> getGZList(Map<String, List<String[]>> map, Map<String, List<String[]>> xq_map, Map<String, Object> gz, List<String[]> gzlist) {
        List<String[]> adrg_drg_Code = getDRGCode(xq_map.get("Value"), gz);
        //不符合先期规则
        if (adrg_drg_Code.size() == 0) {
            adrg_drg_Code = getDRGCode(gzlist, gz);
            long endTime4 = System.currentTimeMillis(); //获取结束时间
//              System.out.println("getDRGCode： "+(endTime4-startTime4)+"ms");

            //符合先期规则
        } else {
            List<String> adrgCode = new ArrayList<>();
            List<String> drglist = new ArrayList<>();
            for (String[] s : adrg_drg_Code) {
                adrgCode.add(s[0]);
                drglist.add(s[1]);
            }
            boolean key = (boolean) gz.get("key");
            String ADRGcode = Utli.priority(adrgCode);

            //判断先期分组中出现DMC的情况
            if ("MDC".equals(ADRGcode)) {
                List<String> stringList = new ArrayList<>();
                for (String[] strings : adrg_drg_Code) {
                    if ("MDC".equals(strings[0])) {
                        stringList.add(strings[1]);
                    }
                }
                String s = Utli.MDCpriority(stringList);
                adrg_drg_Code = getDRGCode(DRGGZ.getGZ(map, s), gz);
                //判断没有符合先期规则的ADRG编码的情况
                if (adrg_drg_Code.size() == 0) {//没有符合的，按照主要诊断的类型划分
                    adrg_drg_Code = getDRGCode(gzlist, gz);
                }
            }
        }
        boolean key = (boolean) gz.get("key");
        if (!key) {//判断QY分组是是否开启
            if (adrg_drg_Code != null && adrg_drg_Code.size() == 1) { //因为QY的优先级在手术中最低且QY一定被读取到所以当列表中只有一个元素的时候一定是QY
                String[] strings = adrg_drg_Code.get(0);
                if (strings[0].indexOf("QY") >= 0) {
                    gz.put("op", 0);
                    return getGZList(map, xq_map, gz, gzlist);
                }
            }


        }
        return adrg_drg_Code;
    }

    @Override
    public Data getdrgCodeNew(String mainDiagCode, List<String> otherDiagCodes, String mainOperCode, List<String> otherOperCodes, Enum sex, int newbornBirthWeight, int ageLargeThanOneYear, int ageLessThanOneYear, boolean key) throws Exception {
        try {
            //主要诊断的MDC编码
            String mainDiagMDC = null;
            //ADRG编码
            String ADRGcode;
            //DRG编码
            String DRGcode;
            //返回数据集合
            Data data;
            if (mainDiagCode == null) {
                return new Data(1, "主诊断编码不能为空", null);
            }
            if ((sex != DataOrigin.sex.男 && sex != DataOrigin.sex.女) || sex == null) {
                return new Data(2, "性别不合法", null);
            }
            if ((ageLargeThanOneYear > 0 && ageLessThanOneYear > 0)) {
                return new Data(3, "只能为超出1周岁或不足一周岁", null);
            }
            if ((ageLargeThanOneYear < 0 && ageLessThanOneYear < 0)) {
                return new Data(11, "请求参数格式不合理，（年龄）必须有一个年龄大于0，新生儿、非新生儿", null);
            }

            DrgMdcDiag drgMdcDiag = null;
            String pd1 = null;
            List<DrgMdcDiag> drgMdcDiags = this.getDrgMdcDiags(mainDiagCode, null);
            if (!ListUtil.isListEmpty(drgMdcDiags)) {
                drgMdcDiag = drgMdcDiags.get(0);
                mainDiagMDC = drgMdcDiag.getMdcCode();
                pd1 = drgMdcDiag.getMdcClassify();
            }
            if (StringUtils.isEmpty(pd1)) {
                return new Data(6, "主诊断编码不在MDC诊断的可识别的范围内。系统可识别的主诊断编码为医保版的诊断ICD编码", "0000");
            }

            List<DrgAdrgDiag> drgAdrgDiags = this.getDrgAdrgDiags(mainDiagMDC, mainDiagCode);
            List<String> pd2 = new ArrayList<>();
            if (!ListUtil.isListEmpty(drgAdrgDiags)) {
                for (DrgAdrgDiag drgAdrgDiag : drgAdrgDiags) {
                    pd2.add(drgAdrgDiag.getAdrgClassify());
                }
            }
            if (pd2.size() == 0) {
                return new Data(6, "主诊断编码不在ADRG诊断的可识别的范围内。系统可识别的主诊断编码为医保版的诊断ICD编码", "0000");
            }
            List<String> sd1 = new ArrayList<>();
            List<String> sd2 = new ArrayList<>();
            if (!ListUtil.isListEmpty(otherDiagCodes)) {
                for (String oDiagCode : otherDiagCodes) {
                    List<DrgMdcDiag> mdcDiags = this.getDrgMdcDiags(oDiagCode, null);
                    if (!ListUtil.isListEmpty(mdcDiags)) {
                        for (DrgMdcDiag mdcDiag : mdcDiags) {
                            sd1.add(mdcDiag.getMdcClassify());
                        }
                    }
                    List<DrgAdrgDiag> adrgDiags = this.getDrgAdrgDiags(null, oDiagCode);
                    if (!ListUtil.isListEmpty(adrgDiags)) {
                        for (DrgAdrgDiag adrgDiag : adrgDiags) {
                            sd2.add(adrgDiag.getAdrgClassify());
                        }
                    }
                }
            }

            List<String> mo2 = new ArrayList<>();
            List<String> op2 = new ArrayList<>();
            if (StringUtils.isNotEmpty(mainOperCode)) {
                List<DrgAdrgOper> drgAdrgOpers = getDrgAdrgOpers(mainOperCode);
                if (!ListUtil.isListEmpty(drgAdrgOpers)) {
                    for (DrgAdrgOper code : drgAdrgOpers) {
                        mo2.add(code.getAdrgClassify());
                    }
                }
                if (!ListUtil.isListEmpty(otherOperCodes)) {
                    for (String operCode : otherOperCodes) {
                        List<DrgAdrgOper> oDrgAdrgOpers = getDrgAdrgOpers(operCode);
                        if (!ListUtil.isListEmpty(oDrgAdrgOpers)) {
                            for (DrgAdrgOper code : oDrgAdrgOpers) {
                                op2.add(code.getAdrgClassify());
                            }
                        }
                    }
                }
                op2.addAll(mo2);
            }

            List<OperationDict> normOperDict = this.getNormOperDict(mainOperCode);
            int op = ListUtil.isListEmpty(normOperDict) ? 0 : 1;

            // 去除重复
            pd2 = Utli.DuplicateRemoval(pd2);
            sd1 = Utli.DuplicateRemoval(sd1);
            sd2 = Utli.DuplicateRemoval(sd2);
            op2 = Utli.DuplicateRemoval(op2);
            mo2 = Utli.DuplicateRemoval(mo2);

            // 判断是否是多发性创伤
            boolean multiWound = getmultiWound(mainDiagCode, sd1);

            //病例数据集合
            Map<String, Object> gz = new HashMap<>();
            gz.put("pd1", pd1);
            gz.put("pd2", pd2);
            gz.put("sd1", sd1);
            gz.put("sd2", sd2);
            gz.put("op2", op2);
            gz.put("mo2", mo2);
            gz.put("op", op);
            gz.put("multi_wound", multiWound);
            gz.put("gender", sex == DataOrigin.sex.男 ? 1 : 2);
            gz.put("newborn_birth_weight", newbornBirthWeight);
            gz.put("newborn_age_day", ageLessThanOneYear);
            gz.put("age", ageLargeThanOneYear);
            gz.put("MDC_Code", mainDiagMDC);
            gz.put("key", key);

            Map<String, List<DrgGroupRule>> drgRule = drgGroupRuleService.getClassifyDrgRule();
            //获得规则列表
            List<DrgGroupRule> gzListNew = getGZListNew(drgRule, gz, mainDiagMDC);
            List<String> adrgCode = new ArrayList<>();
            List<String> drglist = new ArrayList<>();
            for (DrgGroupRule rule : gzListNew) {
                //如果出现多个，去除QY
                if (gzListNew.size() > 1 && rule.getAdrgCode().charAt(1) == 'Q' && rule.getAdrgCode().charAt(2) == 'Y') {
                    continue;
                }
                adrgCode.add(rule.getAdrgCode());
                drglist.add(rule.getDrgCode());
            }
            ADRGcode = Utli.priority(adrgCode);
            if (ADRGcode == null) {
                //判断未入组的情况
                return new Data(0, "分组成功", "0000");
            }
            if (ADRGcode.charAt(1) == 'Q' && ADRGcode.charAt(2) == 'Y') {
                //若开启QY分组，得到QY的话不用判断第四位
                return new Data(0, "分组成功", ADRGcode);
            }

            //排除和主要诊断同表的其他诊断
            otherDiagCodes = exclusionDiag(mainDiagCode, otherDiagCodes);
            if (!ListUtil.isListEmpty(otherDiagCodes)) {
                if (checkCCOrMCC(otherDiagCodes) == 1) {
                    DRGcode = ADRGcode + "1";
                } else if (checkCCOrMCC(otherDiagCodes) == -1) {
                    DRGcode = ADRGcode + "3";
                } else {
                    DRGcode = ADRGcode + "5";
                }
            } else {
                DRGcode = ADRGcode + "5";
            }

            char c = ADRGcode.charAt(0);
            //判断其他手术全部不识别是否报错
            if (c == 'A' || c == 'F' || c == 'J' || c == 'N') {
                if (otherOperCodes != null ||
                        otherOperCodes.size() != 0) {
                    if (mo2 == null || mo2.size() == 0) {
                        if (op2.size() == 0)
                            new Data(9, "其它手术编码不在可识别的范围内。系统可识别的其它手术编码为医保版的手术ICD编码", DRGcode);
                    } else if (mo2.size() != 0) {
                        if (op2.size() == mo2.size()) {
                            if (op2.size() == 0)
                                new Data(9, "其它手术编码不在可识别的范围内。系统可识别的其它手术编码为医保版的手术ICD编码", DRGcode);
                        }
                    }
                }
            }
            //判断其他诊断全部不识别是否报错
            if ((c == 'P' || c == 'Y' || c == 'Z') && (otherOperCodes != null || !otherOperCodes.isEmpty())) {
                if (c == 'Z') {
                    if (sd2.size() == 0)
                        return new Data(7, "其它诊断编码不在ADRG诊断表的可识别的范围内。系统可识别的其它诊断编码为医保版的诊断ICD编码", DRGcode);
                } else {
                    if (sd1.size() == 0)
                        return new Data(7, "其它诊断编码不在MDC诊断表的可识别的范围内。系统可识别的其它诊断编码为医保版的诊断ICD编码", DRGcode);
                }
            }
            //判断主要手术不识别是否报错
            if (mainOperCode != null) {
                if ((c != 'S' && c != 'T' && c != 'U' && c != 'X' && c != 'Y') && !mainOperCode.isEmpty()) {
                    if (mo2.size() == 0)
                        return new Data(8, "主手术编码不在可识别的范围内。系统可识别的主手术断编码为医保版的手术ICD编码", DRGcode);
                }
            }

            return data = new Data(0, "分组成功", DRGcode);
        } catch (Exception e) {
            e.printStackTrace();
            return new Data(10, "未知原因的异常", null);
        }
    }

    private List<DrgMdcDiag> getDrgMdcDiags(String diagCode, String mdcCode) {
        DrgMdcDiag mdcDiag = new DrgMdcDiag();
        mdcDiag.setMdcDiagcode(diagCode.trim());
        if (StringUtils.isNotEmpty(mdcCode)) {
            mdcDiag.setMdcCode(mdcCode);
        }
        List<DrgMdcDiag> drgMdcDiags = drgMdcDiagService.selectDrgMdcDiagList(mdcDiag);
        return drgMdcDiags;
    }

    private List<DrgAdrgDiag> getDrgAdrgDiags(String mdcCode, String adrgDiagcode) {
        DrgAdrgDiag qryDrgAdrgDiag = new DrgAdrgDiag();
        if (StringUtils.isNotEmpty(mdcCode)) {
            qryDrgAdrgDiag.setMdcCode(mdcCode.trim());
        }
        qryDrgAdrgDiag.setAdrgDiagcode(adrgDiagcode);
        List<DrgAdrgDiag> drgAdrgDiags = drgAdrgDiagService.selectDrgAdrgDiagList(qryDrgAdrgDiag);
        return drgAdrgDiags;
    }

    private List<DrgAdrgOper> getDrgAdrgOpers(String operCode) {
        DrgAdrgOper adrgOper = new DrgAdrgOper();
        adrgOper.setAdrgOpercode(operCode);
        List<DrgAdrgOper> drgAdrgOpers = drgAdrgOperService.selectDrgAdrgOperList(adrgOper);
        return drgAdrgOpers;
    }

    private List<OperationDict> getNormOperDict(String operCode) {
        OperationDict operationDict = new OperationDict();
        operationDict.setOperTypeCode("标准手术集");
        operationDict.setDataVersionCode("1100");
        operationDict.setOperationCode(operCode);
        List<OperationDict> dicts = operationDictService.selectOperationDictList(operationDict);
        return dicts;
    }

    private boolean getmultiWound(String mainCode, List<String> sd1) {
        if (sd1.size() == 0) {
            return false;
        }
        List<String> list = new ArrayList<>();
        //判断主要诊断是否是在MDCZ中
        String mdcz = null;
        List<DrgMdcDiag> drgMdcDiags = this.getDrgMdcDiags(mainCode, "MDCZ");
        if (!ListUtil.isListEmpty(drgMdcDiags)) {
            for (DrgMdcDiag mdcDiag : drgMdcDiags) {
                mdcz = mdcDiag.getMdcClassify();
            }
        }
        if (StringUtils.isNotEmpty(mdcz)) {
            list.add(mdcz);
        }
        for (String Z : sd1) {
            char Z0 = Z.charAt(0);
            if (Z0 == 'Z') {
                list.add(Z);
            }
        }
        //所有的Z分组MDC标签去重
        list = Utli.DuplicateRemoval(list);
        //有两个以上Z分组的MDC标签认定为多创伤
        if (list.size() >= 2) {
            return true;
        }
        return false;
    }

    private List<DrgGroupRule> getGZListNew(Map<String, List<DrgGroupRule>> drgRuleMap, Map<String, Object> gz, String mainDiagMDC) {

        List<DrgGroupRule> xqDrgRules = new ArrayList<>();
        Map<String, List<DrgGroupRule>> gzDrgRuleMap = new HashMap<>();
        for (Map.Entry<String, List<DrgGroupRule>> entry : drgRuleMap.entrySet()) {
            if ("MDCA".equalsIgnoreCase(entry.getKey())) {
                //todo 和原代码保持一致,获取最后一个
                // xqDrgRules = entry.getValue();
                List<DrgGroupRule> value = entry.getValue();
                xqDrgRules.add(value.get(value.size() - 1));
            } else {
                gzDrgRuleMap.put(entry.getKey(), entry.getValue());
            }
        }
        List<DrgGroupRule> gzListRules = gzDrgRuleMap.get(mainDiagMDC);
        List<DrgGroupRule> drgRulesNew = getDRGCodeNew(xqDrgRules, gz);
        //不符合先期规则
        if (ListUtil.isListEmpty(drgRulesNew)) {
            drgRulesNew = getDRGCodeNew(gzListRules, gz);
            //符合先期规则
        } else {
            List<String> adrgCode = new ArrayList<>();
            List<String> drglist = new ArrayList<>();
            for (DrgGroupRule rule : drgRulesNew) {
                adrgCode.add(rule.getAdrgCode());
                drglist.add(rule.getDrgCode());
            }
            boolean key = (boolean) gz.get("key");
            String ADRGcode = Utli.priority(adrgCode);
            //判断先期分组中出现DMC的情况
            if ("MDC".equals(ADRGcode)) {
                List<String> stringList = new ArrayList<>();
                for (DrgGroupRule rule : drgRulesNew) {
                    if ("MDC".equals(rule.getAdrgCode())) {
                        stringList.add(rule.getDrgCode());
                    }
                }
                String s = Utli.MDCpriority(stringList);
                List<DrgGroupRule> tempRules = gzDrgRuleMap.get(s);
                drgRulesNew = getDRGCodeNew(tempRules, gz);
                //判断没有符合先期规则的ADRG编码的情况
                if (ListUtil.isListEmpty(drgRulesNew)) {
                    //没有符合的，按照主要诊断的类型划分
                    drgRulesNew = getDRGCodeNew(gzListRules, gz);
                }
            }
        }

        boolean key = (boolean) gz.get("key");
        //判断QY分组是是否开启
        if (!key) {
            //因为QY的优先级在手术中最低且QY一定被读取到所以当列表中只有一个元素的时候一定是QY
            if (!ListUtil.isListEmpty(drgRulesNew) && 1 == drgRulesNew.size()) {
                DrgGroupRule drgGroupRule = drgRulesNew.get(0);
                String adrgCode = drgGroupRule.getAdrgCode();
                if (adrgCode.contains("QY")) {
                    gz.put("op", 0);
                    return getGZListNew(drgRuleMap, gz, mainDiagMDC);
                }
            }
        }
        return drgRulesNew;
    }

    public List<DrgGroupRule> getDRGCodeNew(List<DrgGroupRule> drgGroupRules, Map<String, Object> map) {
        int mapop = (int) map.get("op");
        List<DrgGroupRule> resultRules = new ArrayList<>();
        for (DrgGroupRule rule : drgGroupRules) {
            String Dcell = rule.getMdcRule();
            String Ecell = rule.getAdrgRule();
            Integer op = Integer.valueOf(rule.getOpFlag());
            if ("-1".equals(Dcell)) {
                if (!Ecell.equals("1")) {
                    // todo 等待补充
                    Map<String, Object> strMap = Utli.getStrMap(Ecell);
                    Map<String, Object> value = Utli.Value(strMap);
                    if (Utli.isADRGCode(value, map)) {
                        //判断主要手术编码是否在标准手术集
                        if (op != -1) { // 判断DRG规则表中的
                            resultRules.add(rule);
                        } else {
                            if (op == mapop) {
                                resultRules.add(rule);
                            }
                        }
                    }
                } else {
                    char c1 = rule.getAdrgCode().trim().charAt(0);
                    String mdcCode = (String) map.get("MDC_Code");
                    char c2 = mdcCode.trim().charAt(3);
                    //验证和主要诊断的MDC编码是否一致
                    if (c1 == c2) {
                        if (op != -1) {
                            resultRules.add(rule);
                        } else {
                            if (op == mapop) {
                                resultRules.add(rule);
                            }
                        }
                    }
                }
            } else {
                if (!Ecell.equals("1")) {
                    Map<String, Object> DstrMap = Utli.getStrMap(Dcell);
                    Map<String, Object> Dvalue = Utli.Value(DstrMap);
                    Map<String, Object> EstrMap = Utli.getStrMap(Ecell);
                    Map<String, Object> Evalue = Utli.Value(EstrMap);
                    if (Utli.isADRGCode(Dvalue, map) && Utli.isADRGCode(Evalue, map)) {
                        if (op != -1) {
                            resultRules.add(rule);
                        } else {
                            if (op == mapop) {
                                resultRules.add(rule);
                            }
                        }
                    }
                } else {
                    Map<String, Object> strMap = Utli.getStrMap(Dcell);
                    Map<String, Object> value = Utli.Value(strMap);
                    if (Utli.isADRGCode(value, map)) {
                        if (op != -1) {
                            resultRules.add(rule);
                        } else {
                            if (op == mapop) {
                                resultRules.add(rule);
                            }
                        }
                    }
                }
            }
        }
        return resultRules;
    }

    /**
     * 排除和主诊断同表的其他诊断
     *
     * @return
     */
    private List<String> exclusionDiag(String mainDiagCode, List<String> diagCodes) {
        //获取主要诊断对应的排除诊断表
        DrgExclude qryParam = new DrgExclude();
        qryParam.setExcludeOperCode(mainDiagCode.trim());
        List<DrgExclude> drgExcludes = drgExcludeService.selectDrgExcludeList(qryParam);
        if (ListUtil.isListEmpty(drgExcludes)) {
            return diagCodes;
        }
        String mainTableId = drgExcludes.get(0).getExcludeExcludeTableId();
        List<String> list = new ArrayList<>();
        if (ListUtil.isListEmpty(diagCodes)) {
            return list;
        }
        for (String diag : diagCodes) {
            diag = diag.trim();
            DrgExclude qry = new DrgExclude();
            qry.setExcludeOperCode(diag);
            List<DrgExclude> drgExcludeTemp = drgExcludeService.selectDrgExcludeList(qry);
            String tempTableId = null;
            if (!ListUtil.isListEmpty(drgExcludeTemp)) {
                tempTableId = drgExcludeTemp.get(0).getExcludeExcludeTableId();
            }
            if (StringUtils.isEmpty(tempTableId)) {
                list.add(diag);
            } else if (mainTableId.trim().equals(tempTableId.trim())) {
                continue;
            } else {
                list.add(diag);
            }
        }
        return list;
    }

    /**
     * 判断是否是CC或是否是MCC
     *
     * @return MCC 返回 1 ，CC返回-1 ，nonCC返回 0
     */
    private int checkCCOrMCC(List<String> diagCodes) {
        if (!ListUtil.isListEmpty(diagCodes)) {
            for (String diag : diagCodes) {
                DrgMcc qryMcc = new DrgMcc();
                qryMcc.setMccOperCode(diag.trim());
                List<DrgMcc> drgMccs = drgMccService.selectDrgMccList(qryMcc);
                if (!ListUtil.isListEmpty(drgMccs)) {
                    return 1;
                }
                DrgCc qryCc = new DrgCc();
                qryCc.setCcOperCode(diag.trim());
                List<DrgCc> drgCcs = drgCcService.selectDrgCcList(qryCc);
                if (!ListUtil.isListEmpty(drgCcs)) {
                    return -1;
                }
            }
        }
        return 0;
    }
}


