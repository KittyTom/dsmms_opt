package com.org.dsmms.busi.drg.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 *ADRG相关处理的包
 */
public class ADRG {


    /**
     * 依据主要诊断编码，返回相对应的ADRG标签
     *
     * @param map       sheet数据
     * @param main_code 主要诊断编码
     * @param MDC_Code  MDC的类型 如MDCA
     * @return 返回相对应的ADRG标签集合
     */
    public static List<String> getADRG_PD2(Map<String, List<String[]>> map, String main_code, String MDC_Code) {
        List<String> ADRG_Code_List = new ArrayList<>();
        //判断主要诊断编码是否合法
        if (main_code == null || main_code.isEmpty()) {//判断主诊不能为空且不能为null
            return ADRG_Code_List;
        }
        List<String[]> strings = map.get(MDC_Code); //获取相与主诊MDC编码相对应的ADRG诊断集合
        if(strings == null){
            return ADRG_Code_List;
        }
        for (String[] s : strings) {
            s[1] = s[1].replaceAll(" ", "");//去除数据中的空格
            main_code = main_code.replaceAll(" ", ""); //去除数据中的空格
            if (s[1].equals(main_code)) { //数据集合中寻找对应诊断编码的ADRG诊断标签
                ADRG_Code_List.add(s[0]);
            }
        }
        return ADRG_Code_List;
    }
    /**
     * 依据主要手术编码，返回相对应的ADRG标签
     *
     * @param map       sheet数据
     * @param main_code 主要手术编码
     * @return 返回相对应的ADRG标签集合
     */
    public static List<String> getADRG_MO2(Map<String, List<String[]>> map, String main_code) {
        List<String> ADRG_Code_List = new CopyOnWriteArrayList<>();
        //判断主要诊断或主要手术编码是否合法
        if (main_code == null || main_code.isEmpty()) { //判断主要手术的合法性
            return ADRG_Code_List;
        }

        for (Map.Entry list: map.entrySet()) { //遍历ADRG手术对比数据的MAP集合
            List<String[]> value = (List<String[]>) list.getValue();
            for (String[] s:value){//遍历List的集合
                s[1] = s[1].replaceAll(" ", ""); //去除空额
                main_code = main_code.replaceAll(" ", "");
                if (s[1].equals(main_code)) { //对比主要诊断是否在对比数据中出现
                    ADRG_Code_List.add(s[0]);
                }
            }

        }
        return ADRG_Code_List;
    }

    /**
     * 依据次要诊断编码，返回对应ADRG标签
     *
     * @param map ADRG诊断数据集合
     * @param code 其他诊断编码集合
     * @return
     */
    public static List<String> getADRG_SD2(Map<String, List<String[]>> map, List<String> code) {
        List<String> list = new CopyOnWriteArrayList<>();
        if (code == null || code.size() == 0){
            return list;
        }
        ExecutorService fixedThreadPool = Executors.newFixedThreadPool(10); //创建线程池减小查询时间
        for (String c:code) {
            Runnable runnable = () -> {
                for (Map.Entry M : map.entrySet()) {
                    List<String[]> value = (CopyOnWriteArrayList<String[]>) M.getValue();
                    if (value == null) continue;
                    for (String[] row : value) {
                        if (row[1].equals(c)) {
                                list.add(row[0]);
                        }
                    }
                }
            };
            fixedThreadPool.execute(runnable);
        }

        fixedThreadPool.shutdown();
        try {
            fixedThreadPool.awaitTermination(30, TimeUnit.MINUTES);//判断所有任务完成，确保数据的完整性
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return list;
    }
    /**
     * 依据次要手术编码，返回对应ADRG标签
     *
     * @param map ADRG手术数据
     * @param code 其他手术编码集合
     * @return
     */
    public static List<String> getADRG_OP2(Map<String, List<String[]>> map, List<String> code) {
        List<String> list = new CopyOnWriteArrayList<>();
        if (code == null || code.size() == 0){
            return list;
        }
        int size = code.size();

        ExecutorService fixedThreadPool = Executors.newFixedThreadPool(10);
        for (String c:code) {
            Runnable runnable = () -> {

                for (Map.Entry M : map.entrySet()) {
                    List<String[]> value = (List<String[]>) M.getValue();
                    if (value == null) continue;
                    for (String[] row : value) {
                        if (row[1].equals(c)) {

                                list.add(row[0]);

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

        return list;
    }

    /**
     * 判断主要手术编码是否为手术
     * @param map
     * @param code
     * @return 是手术返回1 ，不是手术返回0，为空返回-1
     */
    public static int isop(Map<String,Boolean> map,String code){
        if(code == null) {
            return 0;
        }
        else if(map.get(code) != null){
            return 1;

        }else {
            return 0;
        }

    }


}
