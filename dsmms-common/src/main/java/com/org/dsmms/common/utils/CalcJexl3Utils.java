package com.org.dsmms.common.utils;

import org.apache.commons.jexl3.JexlBuilder;
import org.apache.commons.jexl3.JexlContext;
import org.apache.commons.jexl3.JexlEngine;
import org.apache.commons.jexl3.JexlScript;
import org.apache.commons.jexl3.MapContext;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
public class CalcJexl3Utils {

    public static void main(String[] args) {
        String formula = "(x / 3 + (x - y) / (y - z)) / t";
        Map<String, BigDecimal> param = new HashMap<>();
        param.put("x", new BigDecimal(3));
        param.put("y", new BigDecimal(2));
        param.put("z", new BigDecimal(1));
        param.put("t", new BigDecimal(0.5));
        BigDecimal calc = calcBigDecimal(formula, param);
        System.out.println(calc);
    }

    public static BigDecimal calcBigDecimal(String formula, Map<String, BigDecimal> param) {

        // 初始化Jexl构造器
        JexlBuilder jexlBuilder = new JexlBuilder();
        // 创建Jexl表达式引擎
        JexlEngine jexlEngine = jexlBuilder.create();
        final String formulaTemp = formula.replaceAll("%", "/100");

        JexlScript jexlScript = jexlEngine.createScript(formulaTemp);
        // 创建Jexl表达式变量上下文
        JexlContext jexlContext = new MapContext();
        param.forEach((key, value) -> {
            jexlContext.set(key, value);
        });
        Object execute = jexlScript.execute(jexlContext);
        String s = String.valueOf(execute);
        return new BigDecimal(s);
    }


    public static void mainTestDemo(String[] args) {
        // 初始化Jexl构造器
        JexlBuilder jexlBuilder = new JexlBuilder();
        // 创建Jexl表达式引擎
        JexlEngine jexlEngine = jexlBuilder.create();
        // 创建Jexl表达式解析器
        JexlScript jexlScript = jexlEngine.createScript("if(tem>=25){grade=1;gradeName='有灾害';}else{grade=0;gradeName='无灾害';}");
        // 创建Jexl表达式变量上下文
        JexlContext jexlContext = new MapContext();
        jexlContext.set("tem", 15);
        // 执行Jexl表达式，得到结果
        jexlScript.execute(jexlContext);
        System.out.println(jexlContext.get("grade"));
        System.out.println(jexlContext.get("gradeName"));

    }
}
