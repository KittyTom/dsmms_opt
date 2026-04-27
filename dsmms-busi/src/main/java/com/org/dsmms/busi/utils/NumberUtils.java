package com.org.dsmms.busi.utils;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.regex.Pattern;

/**
 * @author 不知名小卒
 * @create 2023-02-18 11:20
 * @Describe
 */
public class NumberUtils {
    public static boolean isNumeric(String str) {
        if (null == str || "".equals(str)) {
            return false;
        }
        String regx = "[+-]*\\d+\\.?\\d*[Ee]*[+-]*\\d+";
        Pattern pattern = Pattern.compile(regx);
        boolean isNumber = pattern.matcher(str).matches();
        if (isNumber) {
            return isNumber;
        }
        regx = "^[-\\+]?[.\\d]*$";
        pattern = Pattern.compile(regx);
        return pattern.matcher(str).matches();
    }

    public static Double getFormatDouble(Double number) {
        DecimalFormat df = new DecimalFormat("#.0000");
        String formatted = df.format(number);
        return Double.valueOf(formatted);
    }

    /*处理bigDecimalToLong*/
    public static Long dealBigToLong(BigDecimal number, Integer multiple) {
        if (number != null) {
            Long result = null;
            result = number.multiply(new BigDecimal(multiple)).longValue();
            return result;
        }
        return null;
    }

    /*处理bigDecimalToLong*/
    public static BigDecimal dealLongToDec(Long number, Integer multiple) {
        if (number != null) {
            BigDecimal result = new BigDecimal(number / multiple);
            return result;
        }
        return null;
    }

}
