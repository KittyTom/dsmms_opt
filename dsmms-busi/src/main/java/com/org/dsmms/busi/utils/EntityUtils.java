package com.org.dsmms.busi.utils;

import com.org.dsmms.busi.settl.vo.operationAnalysis.ReportListVo;
import org.apache.commons.lang3.StringUtils;

import java.lang.reflect.Field;
import java.util.*;

/**
 * @author 不知名小卒
 * @create 2023-04-18 11:04
 * @Describe
 */
public class EntityUtils {

    public static boolean checkObjAllFieldsIsNull(Object object) {
        if (null == object) {
            return true;
        }

        try {
            for (Field f : object.getClass().getDeclaredFields()) {
                f.setAccessible(true);

//                System.out.print(f.getName() + ":");
//                System.out.println(f.get(object));

                if (f.get(object) != null && StringUtils.isNotBlank(f.get(object).toString())) {
                    return false;
                }

            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return true;
    }

    /**
     * @description:获取集合中是否有相同元素，并记录
     * @Param : list
     * @Date: 2023/7/10 17:35
     * @Return: Map<T, Integer>
     */
    public static <T> Map<T, Integer> findDuplicates(List<T> list) {
        Map<T, Integer> frequencyMap = new HashMap<>();

        for (T element : list) {
            frequencyMap.put(element, frequencyMap.getOrDefault(element, 0) + 1);
        }

        Map<T, Integer> duplicates = new HashMap<>();
        for (Map.Entry<T, Integer> entry : frequencyMap.entrySet()) {
            if (entry.getValue() > 1) {
                duplicates.put(entry.getKey(), entry.getValue() - 1);
            }
        }

        return duplicates;
    }

    /**
     * @description:通过某字段排序
     * @Param : null
     * @Date: 2023/11/27 15:19
     * @Return: null
     */
    public static void sortByField(List<ReportListVo> people, String fieldName, boolean ascending) {
        Collections.sort(people, new Comparator<ReportListVo>() {
            @Override
            public int compare(ReportListVo ReportListVo1, ReportListVo ReportListVo2) {
                try {
                    // 利用反射获取字段的值
                    java.lang.reflect.Field field = ReportListVo.class.getDeclaredField(fieldName);
                    field.setAccessible(true);

                    // 获取字段的值，如果为null，将其视为最小值
                    Comparable fieldValue1 = (Comparable) field.get(ReportListVo1);
                    Comparable fieldValue2 = (Comparable) field.get(ReportListVo2);

                    // 处理null值的情况
                    if (fieldValue1 == null && fieldValue2 == null) {
                        return 0; // 两者均为null，视为相等
                    } else if (fieldValue1 == null) {
                        return ascending ? -1 : 1; // null视为最小值
                    } else if (fieldValue2 == null) {
                        return ascending ? 1 : -1; // null视为最小值
                    }

                    // 根据字段值进行比较
                    if (ascending) {
                        return fieldValue1.compareTo(fieldValue2);
                    } else {
                        return fieldValue2.compareTo(fieldValue1);
                    }
                } catch (NoSuchFieldException | IllegalAccessException e) {
                    e.printStackTrace();
                    return 0;
                }
            }
        });
    }

    /**
     * @description:默认正序排列
     * @Param : people
     * @Param : fieldName
     * @Date: 2023/11/27 15:46
     * @Return: void
     */
    public static void sortByField(List<ReportListVo> people, String fieldName) {
        sortByField(people, fieldName, true);
    }
}
