package com.org.dsmms.common.utils;

import org.apache.commons.jexl2.Expression;
import org.apache.commons.jexl2.JexlContext;
import org.apache.commons.jexl2.JexlEngine;
import org.apache.commons.jexl2.MapContext;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class CalcJexlUtils {
    public static void main(String[] args) {
        String formula = "x / 3";
        Map<String, BigDecimal> param = new HashMap<>();
        param.put("x", new BigDecimal(1.031f));
        BigDecimal calc = calcBigDecimal(formula, param);
        System.out.println(calc);
    }

    /**
     * 计算
     * 循环小数 默认小数保留 34位
     * 无线不循环小数保留  23位
     *
     * @param formula
     * @param param
     * @return
     */
    public static BigDecimal calcBigDecimal(String formula, Map<String, BigDecimal> param) {
        JexlContext jc = new MapContext();
        param.forEach((key, value) -> {
            jc.set(key, value);
        });
        final String formulaTemp = formula.replaceAll("%", "/100");
        Expression expression = new JexlEngine().createExpression(formulaTemp);
        Object evaluate = expression.evaluate(jc);
        String s = String.valueOf(evaluate);
        return new BigDecimal(s);
    }
}
