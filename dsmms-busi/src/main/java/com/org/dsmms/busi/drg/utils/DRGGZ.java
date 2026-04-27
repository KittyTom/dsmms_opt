package com.org.dsmms.busi.drg.utils;

import java.util.List;
import java.util.Map;

public class DRGGZ {

    /**
     * 传入sheet 和要返回的名字以及对应列的列号  返回对应的集合
     *
     * @param map
     * @param MDC_code
     * @return
     */
    public static List<String[]> getGZ(Map<String, List<String[]>> map, String MDC_code) {
        return map.get(MDC_code);

    }
}
