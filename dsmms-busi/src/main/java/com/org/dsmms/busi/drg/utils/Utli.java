package com.org.dsmms.busi.drg.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Utli {
    /**
     * 去除重复项
     * @param list
     * @return
     */
    public static List<String> DuplicateRemoval(List<String> list){
        // 新集合
        List<String> newList = new ArrayList<>();
        list.forEach(i -> {
            if (!newList.contains(i)) { // 如果新集合中不存在则插入
                newList.add(i);
            }
        });
        return newList;
    }


    /**
     * 返回List集合
     *
     * @param list
     * @param str
     * @return
     */
    public static List getList(List<String> list, String str) {
        List<String> list1 = new ArrayList<>();
        if (str != null) {
            list1.add(str);
        }
        if (list != null) {
            list1.addAll(list);
        }
        if (list1 != null) return list1;

        return null;
    }

    /**
     * 给定ARDG编码列表返回优先级最高的ARDG编码
     *
     * @param list ARDG列表
     * @return ARDG编码 list为空时返回null
     */
    public static String priority(List<String> list ) {

        if (list == null ||list.isEmpty()) return null;
        int size = list.size();
        String ADRG = list.get(0);//取第一个暂定为DRG的前三位
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            char c1 = str.charAt(0);//第一位
            char c2 = str.charAt(1);//第二位
            char c3 = str.charAt(2);//第三位
            char A1 = ADRG.charAt(0);//adrg第一位
            char A2 = ADRG.charAt(1);//adrg第二位
            char A3 = ADRG.charAt(2);//adrg第三位
            if(c1 == A1){//第一位相等  判断第二位
                if(c2 == A2){//第二位相等  判断第三位
                    if(c3 == A3){}//第三位相等表示两个编码相同，不做处理
                    else{
                        if(c3 < A3){//str优先级高 把str赋值给ADRG 否则不用
                            ADRG = str;
                        }
                    }
                }else {
                    if(c2 < A2){//str优先级高 把str赋值给ADRG 否则不用
                        ADRG = str;
                    }
                }
            }else {
                if(c1 < A1){ //str优先级高 把str赋值给ADRG 否则不用
                    ADRG = str;
                }
            }


        }
        return ADRG;
    }

    /**
     * 判断MDC类型的优先级
     * @param list
     * @return list为空时返回null
     */
    public static String MDCpriority(List<String> list) {
        if (list == null) return null;

        String ADRG = list.get(0).trim();

        for (int i = 1; i < list.size(); i++) {
            char ADRGcha = ADRG.charAt(3);
            char cha = list.get(i).trim().charAt(3);
            if(ADRGcha == cha) continue;
            else{
                if(ADRGcha < cha) {
                }else {
                    ADRG = list.get(i).trim();
                }
            }
        }
        return ADRG;
    }

    /**
     * 把字符串以  and or分割，and是封装到MAp中,or是分装到list中，最低层的是String类型
     *
     * @param str 字符串
     * @return 返回Map
     */
    public static Map<String, Object> getStrMap(String str) {
        Map<String, Object> map = new ConcurrentHashMap<>();
        if (str == null) return null;

        //存储解析到的符合条件的括号内容
        Map<String, String> mm = new ConcurrentHashMap<>();
        StringBuilder strb = new StringBuilder(str);
        // “(” 的下标集合
        List<Integer> ints1 = new ArrayList<>();
        // “）” 的下标集合
        List<Integer> ints2 = new ArrayList<>();
        //有几个符合规定的括号
        int key = 1;
        for (int i = 0; i < strb.length(); i++) {
            if (strb.charAt(i) == '(') ints1.add(i);
            else if (strb.charAt(i) == ')') ints2.add(i);
            //判断括号是否成对出现
            if (ints1.size() == ints2.size() && ints1.size() != 0 && ints2.size() != 0) {

                //判断括号内是否有逻辑符  or
                if (strb.substring(ints1.get(0), ints2.get(ints2.size() - 1)).indexOf("or") >= 0
                ) {
                    String kuohaostr = strb.substring(ints1.get(0) + 1, ints2.get(ints2.size() - 1));
                    strb.delete(ints1.get(0), ints2.get(ints2.size() - 1) + 1);
                    mm.put("()" + key, kuohaostr);
                    strb.insert(ints1.get(0), "()" + key);
                    key++;
                }
                ints1.removeAll(ints1);
                ints2.removeAll(ints2);

            }
        }

        String toString = strb.toString();
        if (toString.indexOf(" or ") >= 0) {
            int xb = 1;
            List<Object> orlist = new ArrayList<>();
            String[] ors = toString.split("or");
            for (String or : ors) {
                if (!mm.isEmpty()) {
                    for (Map.Entry<String, String> m : mm.entrySet()) {
                        StringBuilder stringBuilder = new StringBuilder(or);
                        int index = stringBuilder.indexOf(m.getKey().trim());
                        if (index < 0) {
                            if (stringBuilder.toString().trim().indexOf(" and ") >= 0 || stringBuilder.toString().trim().indexOf(" or ") >= 0) {
                                orlist.add(getStrMap(stringBuilder.toString().trim()));
                            } else {
                                orlist.add(stringBuilder.toString().trim());
                            }

                            xb++;
                            continue;
                        }

                        stringBuilder.delete(index, index + m.getKey().trim().length());
                        stringBuilder.insert(index, m.getValue());
                        if (stringBuilder.toString().trim().indexOf(" and ") >= 0 || stringBuilder.toString().trim().indexOf(" or ") >= 0) {
                            orlist.add(getStrMap(stringBuilder.insert(index, m.getValue()).toString()));
                        } else {
                            orlist.add(stringBuilder.toString().trim());
                        }

                        xb++;
                    }
                } else {
                    if (or.indexOf(" or ") >= 0 || or.indexOf(" and ") > 0) {
                        orlist.add(getStrMap(or));
                    } else {
                        orlist.add(or);

                    }
                }

            }
            if (orlist.size() != 0) map.put("Value" + xb, orlist);


        } else if (toString.indexOf(" and ") >= 0) {
            int xb = 1;


            String[] ands = toString.split(" and ");
            Map<String, Object> andmap = new ConcurrentHashMap<>();
            for (String and : ands) {
                if (!mm.isEmpty()) {
                    for (Map.Entry<String, String> m : mm.entrySet()) {
                        StringBuilder stringBuilder = new StringBuilder(and);
                        int index = stringBuilder.indexOf(m.getKey().trim());
                        if (index < 0) {
                            if (stringBuilder.toString().indexOf(" or ") >= 0 || stringBuilder.toString().indexOf(" and ") >= 0) {
                                andmap.put("Map" + xb, getStrMap(stringBuilder.toString()));
                            }
                            andmap.put("Map" + xb, stringBuilder.toString());

                            xb++;
                            continue;
                        }

                        stringBuilder.delete(index, index + m.getKey().trim().length());
                        stringBuilder.insert(index, m.getValue().trim());

                        if (stringBuilder.toString().indexOf(" or ") >= 0 ||
                                stringBuilder.toString().indexOf(" and ") >= 0) {
                            andmap.put("Map" + xb, (getStrMap(stringBuilder.toString())));

                        } else {

                            andmap.put("Map" + xb, (stringBuilder.insert(index, m.getValue().trim()).toString()));
                        }
                        xb++;
                    }

                } else {
                    if (and.indexOf(" or ") >= 0 || and.indexOf(" and ") >= 0) {
                        andmap.put("Value" + xb, getStrMap(and));

                    } else andmap.put("Value" + xb, and);
                    xb++;
                }


            }
            if (andmap.size() != 0)
                map.put("Map", andmap);
        } else if (str.indexOf(" or ") < 0 && str.indexOf(" and ") < 0) {
            map.put("String", str);
        }


        return map;


    }

    /**
     * 把集合中的数据提取出来，方便下一步的处理
     *
     * @param obj
     * @return
     */
    public static Map<String, Object> Value(Object obj) {
        ConcurrentHashMap<String, Object> hashMap = null;
        if (obj == null) return null;
        if (obj instanceof ConcurrentHashMap) {
            hashMap = (ConcurrentHashMap<String, Object>) obj;
            for (Map.Entry m : hashMap.entrySet()) {
                if (m.getValue() instanceof ConcurrentHashMap) {
                    Value(m.getValue());
                } else if (m.getValue() instanceof List) {
                    Value(m.getValue());

                } else if (m.getValue() instanceof String) {

                    hashMap.put((String) m.getKey(), ValuetoString((String) m.getValue()));
                }
            }
        } else if (obj instanceof List) {
            List<Object> list = (List<Object>) obj;
            for (int i = 0; i < list.size(); i++) {

                if (list.get(i) instanceof ConcurrentHashMap) {
                    Value(list.get(i));
                } else if (list.get(i) instanceof List) {
                    Value(list.get(i));

                } else if (list.get(i) instanceof String) {
                    String sss = (String) list.get(i);
                    list.remove(i);
                    list.add(i, ValuetoString(sss));
                }


            }
        } else if (obj instanceof String) {
            String str = (String) obj;
            if (obj == null) return null;
            obj = ValuetoString(str);

        }
        return hashMap;
    }

    /**
     * 字符串的处理，处理成能用的字符串
     *
     * @param str
     * @return
     */
    public static String ValuetoString(String str) {

        if (str == null) return null;
        String result = "";
        if (str.indexOf("is_pd1") >= 0) {
            String[] split = str.split("'");
            str = "pd1" + ":" + split[1].trim();

        } else if (str.indexOf("is_pd2") >= 0) {
            String[] split = str.split("'");
            str = "pd2" + ":" + split[1].trim();

        } else if (str.indexOf("is_sd1") >= 0) {
            String[] split = str.split("'");
            str = "sd1" + ":" + split[1].trim();

        } else if (str.indexOf("is_sd2") >= 0) {
            String[] split = str.split("'");
            str = "sd2" + ":" + split[1].trim();

        } else if (str.indexOf("is_op2") >= 0) {
            String[] split = str.split("'");
            str = "op2" + ":" + split[1].trim();

        } else if (str.indexOf("is_mo2") >= 0) {
            String[] split = str.split("'");
            str = "mo2" + ":" + split[1].trim();

        } else if (str.indexOf(".age") >= 0) {
            String[] split = str.split("==");
            str = ".age"+":"+split[1].trim();

        } else if (str.indexOf("newborn_birth_weight") >= 0) {
            String Mix = "";
            String Max = "";
            if (str.indexOf(" <= ") >= 0) {
                String[] split = str.split(" <= ");
                if (split.length == 3) {
                    Mix = "Mix<=" + ":" + split[0].trim();
                    Max = "Max<=" + ":" + split[2].trim();
                } else if (split.length == 2) {
                    if (split[0].indexOf("<") >= 0) {
                        String[] split1 = split[0].split("<");
                        Mix = "Mix" + ":" + split1[0].trim();
                        Max = "Max<=" + ":" + split[1].trim();
                    } else if (split[1].indexOf("<") >= 0) {
                        String[] split1 = split[1].split("<");
                        Mix = "Mix<=" + ":" + split[0].trim();
                        Max = "Max" + ":" + split1[1].trim();
                    }
                } else {
                    System.out.println("检查规则sheet中有newborn_birth_weight的格式出错");
                }
            } else if (str.indexOf(" < ") >= 0) {
                String[] split = str.split(" < ");
                if (split.length == 3) {
                    Max = "Max" + ":" + split[2].trim();
                    Mix = "Mix" + ":" + split[0].trim();
                } else if (split.length == 2) {
                    if (split[0].indexOf("<=") >= 0) {
                        String[] split1 = split[0].split("<=");
                        Mix = "Mix<=" + ":" + split1[0].trim();
                        Max = "Max" + ":" + split[1].trim();
                    } else if (split[1].indexOf("<=") >= 0) {
                        String[] split1 = split[1].split("<=");
                        Mix = "Mix" + ":" + split[0].trim();
                        Max = "Max<=" + ":" + split[1].trim();
                    }
                } else {
                    System.out.println("检查规则sheet中有newborn_birth_weight的格式出错");
                }
            }
            str = Mix + "newborn_birth_weight" + Max;
        } else if (str.indexOf("newborn_age_day") >= 0) {
            String Mix = "";
            String Max = "";
            if (str.indexOf(" <= ") >= 0) {
                String[] split = str.split(" <= ");
                if (split.length == 3) {
                    Mix = "Mix<=" + ":" + split[0].trim();
                    Max = "Max<=" + ":" + split[2].trim();
                } else if (split.length == 2) {
                    if (split[0].indexOf("<") >= 0) {
                        String[] split1 = split[0].split("<");
                        Mix = "Mix" + ":" + split1[0].trim();
                        Max = "Max<=" + ":" + split[1].trim();
                    } else if (split[1].indexOf("<") >= 0) {
                        String[] split1 = split[1].split("<");
                        Mix = "Mix<=" + ":" + split[0].trim();
                        Max = "Max" + ":" + split1[1].trim();
                    }
                } else {
                    System.out.println("检查规则sheet中有newborn_age_day的格式出错");
                }
            } else if (str.indexOf(" < ") >= 0) {
                String[] split = str.split(" < ");
                if (split.length == 3) {
                    Max = "Max" + ":" + split[2].trim();
                    Mix = "Mix" + ":" + split[0].trim();
                } else if (split.length == 2) {
                    if (split[0].indexOf("<=") >= 0) {
                        String[] split1 = split[0].split("<=");
                        Mix = "Mix<=" + ":" + split1[0].trim();
                        Max = "Max" + ":" + split[1].trim();
                    } else if (split[1].indexOf("<=") >= 0) {
                        String[] split1 = split[1].split("<=");
                        Mix = "Mix" + ":" + split[0].trim();
                        Max = "Max<=" + ":" + split[1].trim();
                    }
                } else {
                    System.out.println("检查规则sheet中有newborn_age_day的格式出错");
                }
            }
            str = Mix + "newborn_age_day" + Max;
        } else if (str.indexOf("gender") >= 0) {
            String[] split = str.split(" == ");
            str = "gender" + ":" + split[1];

        } else if (str.indexOf("multi_wound") >= 0) {
            str = "multi_wound";
        }
        return str;

    }

    /**
     * 判断是否符合集合规则
     *
     * @param obj
     * @param map
     * @return
     */
    public static boolean isADRGCode(Object obj, Map<String, Object> map) {

        ConcurrentHashMap<String, Object> hashMap = null;
        if (obj == null) return true;
        if (obj instanceof ConcurrentHashMap) {
            hashMap = (ConcurrentHashMap<String, Object>) obj;
            for (Map.Entry m : hashMap.entrySet()) {
                boolean kay = false;
                if (m.getValue() instanceof ConcurrentHashMap) {

                    if (!isADRGCode(m.getValue(), map)) kay = false;
                    else kay = true;
                } else if (m.getValue() instanceof List) {
                    if (!isADRGCode(m.getValue(), map)) kay = false;
                    else kay = true;

                } else if (m.getValue() instanceof String) {

                    if (!getboolean((String) m.getValue(), map)) kay = false;
                    else kay = true;
                }
                if (kay == false) return false;

            }
            return true;
        } else if (obj instanceof List) {
            List<Object> list = (List<Object>) obj;
            boolean kay = false;
            for (int i = 0; i < list.size(); i++) {

                if (list.get(i) instanceof ConcurrentHashMap) {
                    if (!isADRGCode(list.get(i), map)) kay = false;
                    else kay = true;
                } else if (list.get(i) instanceof List) {
                    if (!isADRGCode(list.get(i), map)) kay = false;
                    else kay = true;

                } else if (list.get(i) instanceof String) {

                    if (!getboolean((String) list.get(i), map)) kay = false;
                    else kay = true;
                }
                if (kay) return true;

            }
            return false;

        } else if (obj instanceof String) {
            if (!getboolean((String) obj, map)) return false;
            else return true;

        }
        return false;
    }

    /**
     * 判断规则分支和参数是否匹配
     *
     * @param str
     * @param map
     * @return
     */
    public static boolean getboolean(String str, Map<String, Object> map) {

        if (str == null) return false;
        boolean result = false;
        if (str.indexOf("pd1") >= 0) { //判断新主要诊断MDC标签
            result = is(str, map);

        } else if (str.indexOf("pd2") >= 0) { //判断主要诊断ADRG标签
            result = is(str, map);

        } else if (str.indexOf("sd1") >= 0) {
            result = is(str, map);

        } else if (str.indexOf("sd2") >= 0) {
            result = is(str, map);
        } else if (str.indexOf("op2") >= 0) {
            result = is(str, map);

        } else if (str.indexOf("mo2") >= 0) {
            result = is(str, map);


        } else if (str.indexOf(".age") >= 0){
            String[] split = str.split(":");
            int age = (int) map.get("age");
            int sage = Integer.parseInt(split[1].trim());
            if(age == sage) {
                result = true;
            }else {
                result = false;
            }

        }else if (str.indexOf("newborn_birth_weight") >= 0) {  //判断新生儿体重
            boolean mix = false;
            boolean max = false;
            String[] split = str.split("newborn_birth_weight");
            for (String s : split) {
                if (s.trim().indexOf("Mix<=") >= 0) {
                    String[] split1 = s.split(":");
                    Integer newborn_birth_weight = Integer.valueOf((String) map.get("newborn_birth_weight").toString().trim());
                    if (Integer.valueOf(split1[1]) <= newborn_birth_weight) mix = true;
                } else {
                    String[] split1 = s.split(":");
                    Integer newborn_birth_weight = Integer.valueOf((String) map.get("newborn_birth_weight").toString().trim());
                    if (Integer.valueOf(split1[1]) < newborn_birth_weight) mix = true;

                }
                if (s.trim().indexOf("Max<=") >= 0 && mix) {
                    String[] split1 = s.split(":");
                    Integer newborn_birth_weight = Integer.valueOf((String) map.get("newborn_birth_weight").toString().trim());
                    if (Integer.valueOf(split1[1]) >= newborn_birth_weight) max = true;
                } else if (mix) {
                    String[] split1 = s.split(":");
                    Integer newborn_birth_weight = Integer.valueOf((String) map.get("newborn_birth_weight").toString().trim());
                    if (Integer.valueOf(split1[1]) > newborn_birth_weight) max = true;
                }
                if (mix && max) result = true;
                else result = false;


            }


        } else if (str.indexOf("newborn_age_day") >= 0) { //判断新生儿天数

            boolean mix = false;
            boolean max = false;
            String[] split = str.split("newborn_age_day");
            for (String s : split) {
                if (s.trim().indexOf("Mix<=") >= 0) {
                    String[] split1 = s.split(":");
                    Integer newborn_birth_weight = Integer.valueOf((String) map.get("newborn_age_day").toString().trim());
                    if (Integer.valueOf(split1[1]) <= newborn_birth_weight) mix = true;
                } else {
                    String[] split1 = s.split(":");
                    Integer newborn_birth_weight = Integer.valueOf((String) map.get("newborn_age_day").toString().trim());
                    if (Integer.valueOf(split1[1]) < newborn_birth_weight) mix = true;

                }
                if (s.trim().indexOf("Max<=") >= 0 && mix) {
                    String[] split1 = s.split(":");
                    Integer newborn_birth_weight = Integer.valueOf((String) map.get("newborn_age_day").toString().trim());
                    if (Integer.valueOf(split1[1]) >= newborn_birth_weight) max = true;
                } else if (mix) {
                    String[] split1 = s.split(":");
                    Integer newborn_birth_weight = Integer.valueOf((String) map.get("newborn_age_day").toString().trim());
                    if (Integer.valueOf(split1[1]) > newborn_birth_weight) max = true;
                }
                if (mix && max) result = true;
                else result = false;

            }
        } else if (str.indexOf("gender") >= 0) { //判断性别
            String[] split1 = str.split(":");
            int gender = Integer.valueOf(split1[1].trim());
            int sex = Integer.valueOf(map.get("gender").toString().trim());
            if (gender == sex) result = true;


        } else if (str.indexOf("multi_wound") >= 0) {//判断是否多创伤
            if ((Boolean) map.get("multi_wound"))
                result = true;
        }
        return result;
    }

    /**
     * 判断是否匹配
     *
     * @param str
     * @param map
     * @return
     */
    public static boolean is(String str, Map<String, Object> map) {

        String[] split = str.split(":");
        Object o = map.get(split[0].trim());
        if (o == null) return false;
        if (o != null) {
            if (o instanceof String) {
                if (((String) o).trim().equals(split[1])) return true;
            } else if (o instanceof List) {
                List<String> list = (List<String>) o;
                int size = list.size();
                if(size == 0 || list == null) return false;
                for (int i = 0;i<size;i++) {
                    String s=list.get(i);
                    String trim = s.trim();
                    if (trim.equals(split[1])) return true;
                }

            }
        }
        return false;
    }


}
