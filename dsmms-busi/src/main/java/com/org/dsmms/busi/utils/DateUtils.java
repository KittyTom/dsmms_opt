package com.org.dsmms.busi.utils;

import com.org.dsmms.busi.settl.vo.DateVo;
import com.org.dsmms.common.utils.StringUtils;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * @author 不知名小卒
 * @create 2023-02-18 11:27
 * @Describe
 */
public class DateUtils {
    public static boolean isDate(String str) {
        String regex = "[0-9]{4}-[0-9]{2}-[0-9]{2}";
        Pattern pattern = Pattern.compile(regex);
        Matcher m = pattern.matcher(str);
        boolean dateFlag = m.matches();
        if (!dateFlag) {
            System.out.println("格式错误");
            return false;
        }
        DateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        formatter.setLenient(false);
        try {
            Date date = formatter.parse(str);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    //获取指定日期指定范围的时间
    public static List<String> getDateByRange(String dateStr, String dateType) {
        if (StringUtils.isEmpty(dateType) && StringUtils.isNotEmpty(dateStr)) {
            if (dateStr.length() == 4) {
                dateType = "year";
            } else if (dateStr.length() == 7) {
                dateType = "month";
            }
        }
        List<String> dates = new ArrayList<>();
        // 解析日期字符串为LocalDate对象
        if (StringUtils.isEmpty(dateStr)) {
            dates.add(null);
            dates.add(null);
            return dates;
        }
        if ("day".equals(dateType)) {
            // 获取一天之后的日期，使用plusDays()方法
            LocalDate date = LocalDate.parse(dateStr);
            dates.add(dateStr);
            LocalDate nextDay = date.plusDays(1);
            dates.add(nextDay.format(DateTimeFormatter.ISO_LOCAL_DATE));
        } else if ("month".equals(dateType)) {
            dateStr = dateStr + "-01";
            // 获取一个月之后的日期，使用plusMonths()方法
            dates.add(dateStr);
            LocalDate date = LocalDate.parse(dateStr);
            LocalDate nextMonth = date.plusMonths(1);
            dates.add(nextMonth.format(DateTimeFormatter.ISO_LOCAL_DATE));
        } else if ("year".equals(dateType)) {
            dateStr = dateStr + "-01-01";
            dates.add(dateStr);
            // 获取一年之后的日期，使用plusYears()方法
            LocalDate date = LocalDate.parse(dateStr);
            LocalDate nextYear = date.plusYears(1);
            dates.add(nextYear.format(DateTimeFormatter.ISO_LOCAL_DATE));
        } else if ("quarter".equals(dateType)) {
            int location = 6;
            String dateYear = dateStr.substring(0, 4);
            if (dateStr.charAt(location) == '1') {
                dates.add(dateYear + "-03-00");
                dates.add(dateYear + "-06-00");
            } else if (dateStr.charAt(location) == '2') {
                dates.add(dateYear + "-06-00");
                dates.add(dateYear + "-09-00");
            } else if (dateStr.charAt(location) == '3') {
                dates.add(dateYear + "-09-00");
                dates.add(dateYear + "-11-00");
            } else if (dateStr.charAt(location) == '4') {
                dates.add(dateYear + "-11-00");
                dates.add(dateYear + "-02-00");
            }
        }
        if (dates.get(1) != null) {
            //获取前一日日志
            Calendar calendar = Calendar.getInstance();
            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
            Date date = new Date();
            try {
                date = format.parse(dates.get(1));
            } catch (ParseException e) {
                e.printStackTrace();
            }
            calendar.setTime(date);
            // 将日期减去一天
            calendar.add(Calendar.DAY_OF_MONTH, -1);
            // 获取前一天日期
            Date previousDate = calendar.getTime();
            dates.set(1, format.format(previousDate));
        }
        if (dates.size() == 0) {
            dates.add(null);
            dates.add(null);
        }
        return dates;
    }

    /**
     * @description: 获取当前时间为第几季度
     * @Param : null
     * @Date: 2023/6/21 9:41
     * @Return: null
     */
    public static Integer getDateQuarter(String dateStr) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM");
        Date date = null; // 将字符串转换为Date类型
        try {
            date = sdf.parse(dateStr);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        int month = calendar.get(Calendar.MONTH) + 1; // 获取当前月份，注意需要加1
        int quarter = (month - 1) / 3 + 1; // 计算当前季度
        return quarter;
    }

    /**
     * @description: 获取不同类型下时间范围
     * @Param : null
     * @Date: 2023/6/21 9:57
     * @Return: null
     */
    public static DateVo getDateVo(String type, List<Date> dates, DateVo dateVo) {
        //移除空date
        dates = dates.stream().filter(Objects::nonNull).collect(Collectors.toList());
        //进行判断
        if ("year".equals(type)) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy");
            List<String> years = dates.stream().map(simpleDateFormat::format).distinct().collect(Collectors.toList());
            dateVo.setYear(years);
        } else if ("month".equals(type)) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM");
            List<String> mouths = dates.stream().map(simpleDateFormat::format).distinct().collect(Collectors.toList());
            dateVo.setMonth(mouths);
        } else if ("day".equals(type)) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            List<String> days = dates.stream().map(simpleDateFormat::format).distinct().collect(Collectors.toList());
            dateVo.setDay(days);
        } else if ("quarter".equals(type)) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM");
            List<String> months = dates.stream().map(simpleDateFormat::format).distinct().collect(Collectors.toList());
            List<String> quarter = new ArrayList<>();
            for (String date : months) {
                Integer dateQuarter = DateUtils.getDateQuarter(date);
                quarter.add(date.substring(0, 4) + "-Q" + dateQuarter);
            }
            dateVo.setQuarter(quarter);
        } else if ("all".equals(type)) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy");
            List<String> years = dates.stream().map(simpleDateFormat::format).distinct().collect(Collectors.toList());
            dateVo.setYear(years);
            SimpleDateFormat simpleDateFormat1 = new SimpleDateFormat("yyyy-MM");
            List<String> mouths = dates.stream().map(simpleDateFormat1::format).distinct().collect(Collectors.toList());
            dateVo.setMonth(mouths);
        }
        return dateVo;
    }

    /**
     * @description: 获取不同类型下时间范围
     * @Param : null
     * @Date: 2023/6/21 9:57
     * @Return: null
     */
    public static String getDateVo(String type, Date date) {
        if (date == null) {
            return null;
        }
        //进行判断
        if ("month".equals(type)) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM");
            return simpleDateFormat.format(date);
        } else if ("day".equals(type)) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            return simpleDateFormat.format(date);
        } else if ("quarter".equals(type)) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM");
            String format = simpleDateFormat.format(date);
            Integer dateQuarter = DateUtils.getDateQuarter(format);
            String result = format.substring(0, 4) + "-Q" + dateQuarter;
            return result;
        } else {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy");
            return simpleDateFormat.format(date);
        }
    }

    /*获取获取的日期*/
    public static String getLastDateStr(String dateString, String dateType, String tranDateType) {
        if (StringUtils.isEmpty(dateString)) {
            return "";
        }
        dateString = DateUtils.convertDateVo(dateString, dateType);
        LocalDate date = LocalDate.parse(dateString);
        // 获取一天之后的日期，使用plusDays()方法
        String dateNew = "";
        if ("day".equals(tranDateType)) {
            LocalDate nextDay = date.plusDays(-1);
            dateNew = nextDay.format(DateTimeFormatter.ISO_LOCAL_DATE);
        } else if ("month".equals(tranDateType)) {
            // 获取一个月之前的日期，使用plusMonths()方法
            LocalDate nextMonth = date.plusMonths(-1);
            dateNew = nextMonth.format(DateTimeFormatter.ISO_LOCAL_DATE);
        } else if ("quarter".equals(tranDateType)) {
            // 获取一个季度之前的日期，使用plusMonths()方法
            LocalDate nextMonth = date.plusMonths(-3);
            dateNew = nextMonth.format(DateTimeFormatter.ISO_LOCAL_DATE);
        } else if ("year".equals(tranDateType)) {
            // 获取一年之年的日期，使用plusYears()方法
            LocalDate nextYear = date.plusYears(-1);
            dateNew = nextYear.format(DateTimeFormatter.ISO_LOCAL_DATE);
        } else {
            return "错误日期";
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        try {
            return DateUtils.getDateVo(dateType, simpleDateFormat.parse(dateNew));
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return "";
    }

    /*反转getDateVo*/
    private static String convertDateVo(String dateString, String dateType) {
        //进行判断
        if ("month".equals(dateType)) {
            return dateString + "-01";
        } else if ("day".equals(dateType)) {
            return dateString;
        } else if ("quarter".equals(dateType)) {
            String quarter = dateString.substring(dateString.length() - 1);
            Integer quaNbr = Integer.valueOf(quarter) * 3;
            if (quaNbr < 10) {
                quarter = "0" + quaNbr;
            } else {
                quarter = String.valueOf(quaNbr);
            }
            String result = dateString.substring(0, 4) + "-" + quarter + "-01";
            return result;
        } else if ("year".equals(dateType)) {
            return dateString + "-01-01";
        } else {
            return "";
        }
    }

    //获取当前时间级别的下一级
    public static String getNextDateType(String dateType) {
        if ("month".equals(dateType)) {
            return "day";
        } else if ("day".equals(dateType)) {
            return "day";
        } else if ("quarter".equals(dateType)) {
            return "month";
        } else if ("year".equals(dateType)) {
            return "quarter";
        } else {
            return "";
        }
    }

    //处理不携带时间的同比占比
    public static List<String> getDefaultDate() {
        List<String> dates = new ArrayList<>();
        Date date = new Date();
        String month = getDateVo("month", date);
        dates.add(month);
        dates.add("month");
        return dates;
    }
}
