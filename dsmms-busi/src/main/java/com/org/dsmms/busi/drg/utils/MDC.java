package com.org.dsmms.busi.drg.utils;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MDC {

    /**
     * 主要诊断在MDCZ分组中的MDC标签
     * @param map MDC数据结合
     * @param main_code 主要诊断代码
     * @return
     */
    public static String isMDCZ(Map<String, List<String[]>> map, String main_code){

        //判断主要诊断编码是否合法
        if (main_code == null || main_code.isEmpty()) {
            return null;
        }
        List<String[]> strings = map.get("MDCZ");

        for (String[] s : strings) {
            s[1] = s[1].replaceAll(" ", "");
            main_code = main_code.replaceAll(" ", "");
            if (s[1].equals(main_code)) {
                return s[0];
            }
        }
        return null;
    }

    /**
     * 获取主要诊断MDC的标签
     *
     * @return 返回String类型的mdc标签
     */
    public static String getMDC_PD1(Map<String, List<String[]>> map, String main_diag_code) {

        if (main_diag_code == null || main_diag_code.isEmpty()) return null;
        for (Map.Entry M : map.entrySet()) {
            for (String[] strings : (List<String[]>) M.getValue()) {
                if (strings[1].trim().equals(main_diag_code)) {
                    return strings[0].trim();
                }
            }
        }

        return null;
    }



    /**
     * 返回主诊断MDC编码
     *
     * @param map
     * @param main_diag_code
     * @return
     */
    public static String getMDCCode(Map<String, List<String[]>> map, String main_diag_code) {

        if (main_diag_code == null || main_diag_code.isEmpty()) return null;
        for (Map.Entry M : map.entrySet()) {
            for (String[] strings : (List<String[]>) M.getValue()) {

                strings[1] = strings[1].replaceAll(" ", "");
                main_diag_code = main_diag_code.replaceAll(" ", "");
                if (strings[1].trim().equals(main_diag_code)) {
                    return M.getKey().toString().trim();
                }
            }
        }
        return null;
    }

    /**
     * 获取其他诊断MDC标签
     *
     * @param map
     * @param list
     * @return
     */
    public static List<String> getMDC_SD1(Map<String, List<String[]>> map, List<String> list) {
        List<String> list1 = new CopyOnWriteArrayList<>();
        if(list == null || list.isEmpty()){
            return list1;
        }

        ExecutorService fixedThreadPool = Executors.newFixedThreadPool(5);

        for (String c:list) {
            Runnable runnable = () -> {

                for (Map.Entry M : map.entrySet()) {
                    List<String[]> value = (List<String[]>) M.getValue();
                    if (value == null) continue;
                    for (String[] row : (List<String[]>) M.getValue()) {

                        if (row[1].equals(c)) {
                                list1.add(row[0]);
                        }
                    }
                }
            };
            fixedThreadPool.execute(runnable);
        }

        fixedThreadPool.shutdown();
        try {
            fixedThreadPool.awaitTermination(30, TimeUnit.MINUTES);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

//
//        for (String S : list) {
//            list1.add(getMDCCode(map, S));
//        }

        return list1;
    }


}
