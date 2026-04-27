package com.org.dsmms.busi.drg.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CCorMcc {
    /**
     * 判断是否是CC或是否是MCC
     *
     * @param ccmap
     * @param mccmap
     * @param diag_code 诊断集合
     * @return MCC 返回 1 ，CC返回-1 ，nonCC返回 0
     */
    public static int isCCOrMCC(Map<String, Boolean> ccmap, Map<String, Boolean> mccmap, List<String> diag_code) {
        if (diag_code != null) {
            for (String s : diag_code) {

                if (mccmap.get(s.trim()) != null) {
                    if (mccmap.get(s.trim())) return 1;
                } else if (ccmap.get(s.trim()) != null) {
                    if (ccmap.get(s.trim())) return -1;
                }
            }

        }

        return 0;
    }

    /**
     * 排除和主诊断同表的其他诊断
     * @param map 排除诊断数据
     * @param main_diag_code 主要诊断
     * @param diag_code 其他诊断
     * @return
     */
    public static List<String> PCZZ( Map<String, String> map,String main_diag_code, List<String> diag_code){
        String s = map.get(main_diag_code);//获取主要诊断对应的排除诊断表
        List<String> list = new ArrayList<>();//创建新数组用于储存排除诊断后的其他代码
        if(s == null) return diag_code;
        int size = diag_code.size();
        for (int i = 0; i < size; i++) {
            String s1 = diag_code.get(i).trim();//其他诊断编码
            String s2 = map.get(s1);//其他诊断编码的排除诊断表
            if(s2 == null){
                list.add(s1);
            }
            else if(s.trim().equals(s2.trim())){
                continue;
            }else {
                list.add(s1);
            }
        }
        return list;
    }


}
