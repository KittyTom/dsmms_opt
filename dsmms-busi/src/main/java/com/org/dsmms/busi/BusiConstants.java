package com.org.dsmms.busi;

import java.math.BigDecimal;
import java.util.*;

/**
 * 用户常量信息
 *
 * @author Captain
 */
public class BusiConstants {
    /**
     * 数据正常状态
     */
    public static final String STATUS_CD_USING = "1000";

    public static final String STATUS_CD_DEL = "9000";
    /**
     * 正常状态
     */
    public static volatile String NORMAL = "0";

    /**
     * 异常状态
     */
    public static final String EXCEPTION = "1";

    /**
     * 用户封禁状态
     */
    public static final String USER_DISABLE = "1";

    /**
     * 角色封禁状态
     */
    public static final String ROLE_DISABLE = "1";

    /**
     * 部门正常状态
     */
    public static final String DEPT_NORMAL = "0";

    /**
     * 部门停用状态
     */
    public static final String DEPT_DISABLE = "1";

    /**
     * 字典正常状态
     */
    public static final String DICT_NORMAL = "0";

    /**
     * 是否为系统默认（是）
     */
    public static final String YES = "Y";

    /**
     * 用户名长度限制
     */
    public static final int USERNAME_MIN_LENGTH = 2;
    public static final int USERNAME_MAX_LENGTH = 20;

    /**
     * 登录名称是否唯一的返回结果码
     */
    public final static String USER_NAME_UNIQUE = "0";
    public final static String USER_NAME_NOT_UNIQUE = "1";

    /**
     * 手机号码是否唯一的返回结果
     */
    public final static String USER_PHONE_UNIQUE = "0";
    public final static String USER_PHONE_NOT_UNIQUE = "1";

    /**
     * e-mail 是否唯一的返回结果
     */
    public final static String USER_EMAIL_UNIQUE = "0";
    public final static String USER_EMAIL_NOT_UNIQUE = "1";

    /**
     * 部门名称是否唯一的返回结果码
     */
    public final static String DEPT_NAME_UNIQUE = "0";
    public final static String DEPT_NAME_NOT_UNIQUE = "1";

    /**
     * 角色名称是否唯一的返回结果码
     */
    public final static String ROLE_NAME_UNIQUE = "0";
    public final static String ROLE_NAME_NOT_UNIQUE = "1";

    /**
     * 岗位名称是否唯一的返回结果码
     */
    public final static String POST_NAME_UNIQUE = "0";
    public final static String POST_NAME_NOT_UNIQUE = "1";

    /**
     * 角色权限是否唯一的返回结果码
     */
    public final static String ROLE_KEY_UNIQUE = "0";
    public final static String ROLE_KEY_NOT_UNIQUE = "1";

    /**
     * 岗位编码是否唯一的返回结果码
     */
    public final static String POST_CODE_UNIQUE = "0";
    public final static String POST_CODE_NOT_UNIQUE = "1";

    /**
     * 菜单名称是否唯一的返回结果码
     */
    public final static String MENU_NAME_UNIQUE = "0";
    public final static String MENU_NAME_NOT_UNIQUE = "1";

    /**
     * 字典类型是否唯一的返回结果码
     */
    public final static String DICT_TYPE_UNIQUE = "0";
    public final static String DICT_TYPE_NOT_UNIQUE = "1";

    /**
     * 参数键名是否唯一的返回结果码
     */
    public final static String CONFIG_KEY_UNIQUE = "0";
    public final static String CONFIG_KEY_NOT_UNIQUE = "1";

    /**
     * 密码长度限制
     */
    public static final int PASSWORD_MIN_LENGTH = 5;
    public static final int PASSWORD_MAX_LENGTH = 20;

    /**
     * 用户类型
     */
    public static final String SYSTEM_USER_TYPE = "00";
    public static final String REGISTER_USER_TYPE = "01";

    /**
     * 手机号码格式限制
     */
    public static final String MOBILE_PHONE_NUMBER_PATTERN = "^0{0,1}(13[0-9]|15[0-9]|14[0-9]|18[0-9])[0-9]{8}$";

    /**
     * 邮箱格式限制
     */
    public static final String EMAIL_PATTERN = "^((([a-z]|\\d|[!#\\$%&'\\*\\+\\-\\/=\\?\\^_`{\\|}~]|[\\u00A0-\\uD7FF\\uF900-\\uFDCF\\uFDF0-\\uFFEF])+(\\.([a-z]|\\d|[!#\\$%&'\\*\\+\\-\\/=\\?\\^_`{\\|}~]|[\\u00A0-\\uD7FF\\uF900-\\uFDCF\\uFDF0-\\uFFEF])+)*)|((\\x22)((((\\x20|\\x09)*(\\x0d\\x0a))?(\\x20|\\x09)+)?(([\\x01-\\x08\\x0b\\x0c\\x0e-\\x1f\\x7f]|\\x21|[\\x23-\\x5b]|[\\x5d-\\x7e]|[\\u00A0-\\uD7FF\\uF900-\\uFDCF\\uFDF0-\\uFFEF])|(\\\\([\\x01-\\x09\\x0b\\x0c\\x0d-\\x7f]|[\\u00A0-\\uD7FF\\uF900-\\uFDCF\\uFDF0-\\uFFEF]))))*(((\\x20|\\x09)*(\\x0d\\x0a))?(\\x20|\\x09)+)?(\\x22)))@((([a-z]|\\d|[\\u00A0-\\uD7FF\\uF900-\\uFDCF\\uFDF0-\\uFFEF])|(([a-z]|\\d|[\\u00A0-\\uD7FF\\uF900-\\uFDCF\\uFDF0-\\uFFEF])([a-z]|\\d|-|\\.|_|~|[\\u00A0-\\uD7FF\\uF900-\\uFDCF\\uFDF0-\\uFFEF])*([a-z]|\\d|[\\u00A0-\\uD7FF\\uF900-\\uFDCF\\uFDF0-\\uFFEF])))\\.)+(([a-z]|[\\u00A0-\\uD7FF\\uF900-\\uFDCF\\uFDF0-\\uFFEF])|(([a-z]|[\\u00A0-\\uD7FF\\uF900-\\uFDCF\\uFDF0-\\uFFEF])([a-z]|\\d|-|\\.|_|~|[\\u00A0-\\uD7FF\\uF900-\\uFDCF\\uFDF0-\\uFFEF])*([a-z]|[\\u00A0-\\uD7FF\\uF900-\\uFDCF\\uFDF0-\\uFFEF])))\\.?";

    public static final String TYEP_CODE_WHITE = "1000";
    public static final String TYEP_CODE_GREY = "2000";

    public static final String MAJOR_LEVEL_NOT_NULL = "1000";
    public static final String REL_TYPE_A0 = "A00000";

    public static final String REL_TYPE_PREFIX_A = "A";
    public static final String REL_TYPE_PREFIX_B = "B";
    public static final String REL_TYPE_PREFIX_C = "C";
    public static final String REL_TYPE_PREFIX_D = "D";
    public static final String REL_TYPE_PREFIX_E = "E";

    public static final char REL_TYPE_CODE_0 = '0';
    public static final char REL_TYPE_CODE_1 = '1';
    public static final char REL_TYPE_CODE_2 = '2';
    public static final char REL_TYPE_CODE_3 = '3';
    public static final char REL_TYPE_CODE_4 = '4';
    public static final char REL_TYPE_CODE_5 = '5';
    public static final char REL_TYPE_CODE_6 = '6';
    public static final char REL_TYPE_CODE_7 = '7';
    public static final char REL_TYPE_CODE_8 = '8';
    public static final char REL_TYPE_CODE_9 = '9';

    public static final char VALUE_TYPE_CODE_0 = '0';
    public static final char VALUE_TYPE_CODE_1 = '1';
    public static final char VALUE_TYPE_CODE_2 = '2';
    public static final char VALUE_TYPE_CODE_3 = '3';
    public static final char VALUE_TYPE_CODE_4 = '4';
    public static final char VALUE_TYPE_CODE_5 = '5';
    public static final char VALUE_TYPE_CODE_6 = '6';

    public static final char REL_TYPE_B_CODE_1 = '1';
    public static final char REL_TYPE_B_CODE_2 = '2';
    // 非空值
    public static final String COLUNM_VALUE_NOTNULL = "NOTNULL";
    // 非空值
    public static final String COLUNM_VALUE_NULL = "NULL";
    // 0或者正整数
    public static final String COLUNM_VALUE_INTEGER0 = "INTEGER0";
    // INTEGER
    public static final String COLUNM_VALUE_INTEGER = "INTEGER";
    // 自然数
    public static final String COLUNM_VALUE_NATURALNUMBER = "NATURALNUMBER";

    public static final String REL_TYPE_B10000 = "B10000";
    public static final String REL_TYPE_B30000 = "B30000";
    public static final String REL_TYPE_B43000 = "B43000";
    public static final String REL_TYPE_B44000 = "B44000";
    public static final String REL_TYPE_B45000 = "B45000";
    public static final String REL_TYPE_B46000 = "B46000";

    public static final String REL_TYPE_C10000 = "C10000";
    public static final String REL_TYPE_C10001 = "C10001";
    public static final String REL_TYPE_C10002 = "C10002";
    public static final String REL_TYPE_C22000 = "C22000";
    public static final String REL_TYPE_C22000N = "C22000N";
    public static final String REL_TYPE_C22100 = "C22100";
    public static final String REL_TYPE_C22200 = "C22200";
    public static final String REL_TYPE_C23000 = "C23000";
    public static final String REL_TYPE_C23000N = "C23000N";
    public static final String REL_TYPE_C23100 = "C23100";
    public static final String REL_TYPE_C24000 = "C24000";
    public static final String REL_TYPE_C30000 = "C30000";
    public static final String REL_TYPE_C30000N = "C30000N";
    public static final String REL_TYPE_C41000 = "C41000";
    public static final String REL_TYPE_C42000 = "C42000";
    public static final String REL_TYPE_C60000 = "C60000";
    public static final String REL_TYPE_C61000 = "C61000";
    public static final String REL_TYPE_C70000 = "C70000";
    public static final String REL_TYPE_C71000 = "C71000";
    public static final String REL_TYPE_C77000 = "C77000";
    public static final String REL_TYPE_C90000 = "C90000";
    public static final String REL_TYPE_C91000 = "C91000";
    public static final String REL_TYPE_C91100 = "C91100";
    public static final String REL_TYPE_C92000 = "C92000";
    public static final String REL_TYPE_C92100 = "C92100";
    public static final String REL_TYPE_C93000 = "C93000";
    public static final String REL_TYPE_C95000 = "C95000";

    public static final String REL_VALUE_TYPE_C20000 = "C20000";
    public static final String REL_VALUE_TYPE_C20001 = "C20001";
    public static final String REL_VALUE_TYPE_C20002 = "C20002";

    public static volatile List<String> DIAG_ITEM_KEYS = new ArrayList<>();

    static {
        DIAG_ITEM_KEYS.add("ZYZD");
        DIAG_ITEM_KEYS.add("JBDM");
        DIAG_ITEM_KEYS.add("");
    }

    public static final String CODE = "CODE";
    public static final String NAME = "NAME";

    /**
     * 出院主要诊断疾病编码
     */
    public static volatile Map<String, String> CY_DIAG_ITEM_KEY_MAP = new HashMap<>();

    static {
        CY_DIAG_ITEM_KEY_MAP.put("JBDM", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM1", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM2", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM3", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM4", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM5", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM6", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM7", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM8", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM9", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM10", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM11", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM12", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM13", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM14", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM15", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM16", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM17", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM18", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM19", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM20", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM21", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM22", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM23", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM24", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM25", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM26", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM27", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM28", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM29", "CODE");
        CY_DIAG_ITEM_KEY_MAP.put("JBDM30", "CODE");
    }

    /**
     * 疾病诊断
     */
    public static volatile Map<String, String> DIAG_ITEM_KEY_MAP = new HashMap<>();

    static {
        DIAG_ITEM_KEY_MAP.put("ZYZD", "NAME");
        DIAG_ITEM_KEY_MAP.put("JBDM", "CODE");
        DIAG_ITEM_KEY_MAP.put("JBDM1", "CODE");
        DIAG_ITEM_KEY_MAP.put("JBDM2", "CODE");
        DIAG_ITEM_KEY_MAP.put("JBDM3", "CODE");
        DIAG_ITEM_KEY_MAP.put("JBDM4", "CODE");
        DIAG_ITEM_KEY_MAP.put("JBDM5", "CODE");
        DIAG_ITEM_KEY_MAP.put("JBDM6", "CODE");
        DIAG_ITEM_KEY_MAP.put("JBDM7", "CODE");
        DIAG_ITEM_KEY_MAP.put("JBDM8", "CODE");
        DIAG_ITEM_KEY_MAP.put("JBDM9", "CODE");
        DIAG_ITEM_KEY_MAP.put("JBDM10", "CODE");
        DIAG_ITEM_KEY_MAP.put("JBDM11", "CODE");
        DIAG_ITEM_KEY_MAP.put("JBDM12", "CODE");
        DIAG_ITEM_KEY_MAP.put("JBDM13", "CODE");
        DIAG_ITEM_KEY_MAP.put("JBDM14", "CODE");
        DIAG_ITEM_KEY_MAP.put("JBDM15", "CODE");
        DIAG_ITEM_KEY_MAP.put("JBDM16", "CODE");
        DIAG_ITEM_KEY_MAP.put("JBDM17", "CODE");
        DIAG_ITEM_KEY_MAP.put("JBDM18", "CODE");
        DIAG_ITEM_KEY_MAP.put("JBDM19", "CODE");
        DIAG_ITEM_KEY_MAP.put("JBDM20", "CODE");
        DIAG_ITEM_KEY_MAP.put("JBDM21", "CODE");
        DIAG_ITEM_KEY_MAP.put("JBDM22", "CODE");
        DIAG_ITEM_KEY_MAP.put("JBDM23", "CODE");
        DIAG_ITEM_KEY_MAP.put("JBDM24", "CODE");
        DIAG_ITEM_KEY_MAP.put("QTZD", "NAME");
        DIAG_ITEM_KEY_MAP.put("QTZD1", "NAME");
        DIAG_ITEM_KEY_MAP.put("QTZD2", "NAME");
        DIAG_ITEM_KEY_MAP.put("QTZD3", "NAME");
        DIAG_ITEM_KEY_MAP.put("QTZD4", "NAME");
        DIAG_ITEM_KEY_MAP.put("QTZD5", "NAME");
        DIAG_ITEM_KEY_MAP.put("QTZD6", "NAME");
        DIAG_ITEM_KEY_MAP.put("QTZD7", "NAME");
        DIAG_ITEM_KEY_MAP.put("QTZD8", "NAME");
        DIAG_ITEM_KEY_MAP.put("QTZD9", "NAME");
        DIAG_ITEM_KEY_MAP.put("QTZD10", "NAME");
        DIAG_ITEM_KEY_MAP.put("QTZD11", "NAME");
        DIAG_ITEM_KEY_MAP.put("QTZD12", "NAME");
        DIAG_ITEM_KEY_MAP.put("QTZD13", "NAME");
        DIAG_ITEM_KEY_MAP.put("QTZD14", "NAME");
        DIAG_ITEM_KEY_MAP.put("QTZD15", "NAME");
        DIAG_ITEM_KEY_MAP.put("QTZD16", "NAME");
        DIAG_ITEM_KEY_MAP.put("QTZD17", "NAME");
        DIAG_ITEM_KEY_MAP.put("QTZD18", "NAME");
        DIAG_ITEM_KEY_MAP.put("QTZD19", "NAME");
        DIAG_ITEM_KEY_MAP.put("QTZD20", "NAME");
        DIAG_ITEM_KEY_MAP.put("QTZD21", "NAME");
        DIAG_ITEM_KEY_MAP.put("QTZD22", "NAME");
        DIAG_ITEM_KEY_MAP.put("QTZD23", "NAME");
        DIAG_ITEM_KEY_MAP.put("QTZD24", "NAME");
        DIAG_ITEM_KEY_MAP.put("QTZD25", "NAME");
        DIAG_ITEM_KEY_MAP.put("QTZD26", "NAME");
        DIAG_ITEM_KEY_MAP.put("QTZD27", "NAME");
        DIAG_ITEM_KEY_MAP.put("QTZD28", "NAME");
        DIAG_ITEM_KEY_MAP.put("QTZD29", "NAME");
        // TODO 待定是否有RYBQ
        DIAG_ITEM_KEY_MAP.put("RYBQ", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ1", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ2", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ3", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ4", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ5", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ6", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ7", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ8", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ9", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ10", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ11", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ12", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ13", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ14", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ15", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ16", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ17", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ18", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ19", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ20", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ21", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ22", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ23", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ24", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ25", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ26", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ27", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ28", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ29", "RYBQ");
        DIAG_ITEM_KEY_MAP.put("RYBQ30", "RYBQ");
    }

    public static volatile Map<String, String> OPER_ITEM_KEY_MAP = new HashMap<>();

    static {
        OPER_ITEM_KEY_MAP.put("SSJCZMC", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC1", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC2", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC3", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC4", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC5", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC6", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC7", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC8", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC9", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC10", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC11", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC12", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC13", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC14", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC15", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC16", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC17", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC18", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC19", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC20", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC21", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC22", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC23", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC24", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC25", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC26", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC27", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC28", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC29", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZMC30", "NAME");
        OPER_ITEM_KEY_MAP.put("SSJCZBM", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM1", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM2", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM3", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM4", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM5", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM6", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM7", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM8", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM9", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM10", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM11", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM12", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM13", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM14", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM15", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM16", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM17", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM18", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM19", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM20", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM21", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM22", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM23", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM24", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM25", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM26", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM27", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM28", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM29", "CODE");
        OPER_ITEM_KEY_MAP.put("SSJCZBM30", "CODE");
    }


    public static volatile Map<String, String> FEE_ITEM_KEY_MAP = new HashMap<>();

    static {
        FEE_ITEM_KEY_MAP.put("CWF_JE", "");
        FEE_ITEM_KEY_MAP.put("ZCF_JE", "");
        FEE_ITEM_KEY_MAP.put("JCF_JE", "");
        FEE_ITEM_KEY_MAP.put("HYF_JE", "");
        FEE_ITEM_KEY_MAP.put("ZLF_JE", "");
        FEE_ITEM_KEY_MAP.put("SSF_JE", "");
        FEE_ITEM_KEY_MAP.put("HLF_JE", "");
        FEE_ITEM_KEY_MAP.put("WSCLF_JE", "");
        FEE_ITEM_KEY_MAP.put("XYF_JE", "");
        FEE_ITEM_KEY_MAP.put("ZYYPF_JE", "");
        FEE_ITEM_KEY_MAP.put("ZCYF_JE", "");
        FEE_ITEM_KEY_MAP.put("YBZLF_JE", "");
        FEE_ITEM_KEY_MAP.put("GHF_JE", "");
        FEE_ITEM_KEY_MAP.put("QTF_JE", "");
    }

    public static final Set<String> UNUSUAL_CHARACTERS_SET = new HashSet<>();

    static {
        String uncaualStr = "厷厸厹厺厼厽厾叀叁参叄叅叆叇亝" +
                "収叏叐叒叓叕叚叜叝叞叠睿丛" +
                "叧叨叭叱叴叵叺叻叼叽叾卟叿吀吁吂吅吆吇吋吏吒吔吖吗吘吙吚吜吡吢吣吤吥吧吩吪吭吮吰吱吲吴呐吷吺吽呀呁呃呄呅呇呉呋呋呌呍呎呏呐呒呓呔呕呗呙呚呛呜呝呞呟呠呡呢呣呤呥呦呧周呩呪呫呬呭呮呯呰呱呲呴呶呵呷呸呹呺呻呾呿咀咁咂咃咄咅咇咈咉咊咋咍咎咐咑咓咔咕咖咗咘咙咚咛咜咝咞咟咠咡咢咣咤咥咦咧咨咩咪咫咬咭咮咯咰咲咳咴咵咶啕咹咺咻呙咽咾咿哂哃哅哆哇哈哊哋哌哎哏哐哑哒哓哔哕哖哗哘哙哚哛哜哝哞哟哠员哢哣哤哦哧哩哪哫哬哯哰嗊颜哵哶哷哸哹哻哼哽哾哿唀唁唂唃呗唅唆唈唉唊唋唌唍唎唏唑唒唓唔唕唖唗唘唙唚唛唜唝唞唟唠唡唢唣唤唥唦唧唨唩唪唫唬唭唯唰唲唳唴唵唶唷念唹唺唻唼唽唾唿啀啁啃啄啅啇啈啉啋啌啍啎问啐啑啒启啔啕啖啖啘啙啚啛啜啝哑启啠啡啢衔啥啦啧啨啩啪啫啬啭啮啯啰啱啲啳啴啵啶啷啹啺啻啼啽啾啿喀喁喂喃善喅喆喇喈喉喊喋喌喍喎喏喐喑喒喓喔喕喖喗喙喛喞喟喠喡喢喣喤喥喦喨喩丧吃乔单喯喭喯喰喱哟喳喴喵営喷喸喹喺喼喽喾喿嗀嗁嗂嗃嗄嗅呛啬嗈嗉嗊嗋嗌嗍吗嗏嗐嗑嗒嗓嗕嗖嗗嗘嗙呜嗛嗜嗝嗞嗟嗠嗡嗢嗧嗨唢嗪嗫嗬嗭嗮嗯嗰嗱嗲嗳嗴嗵哔嗷嗸嗹嗺嗻嗼嗽嗾嗿嘀嘁嘂嘃嘄嘅嘅叹嘇嘈嘉嘊嘋嘌喽嘎嘏嘐嘑嘒嘓呕嘕啧尝嘘嘙嘚嘛唛嘝嘞嘞嘟嘠嘡嘢嘣嘤嘥嘦嘧嘨哗嘪嘫嘬嘭唠啸囍鰢嘴哓嘶嘷呒嘹嘺嘻嘼嘽嘾嘿噀恶噂噃噄噅噆噇噈噉噊噋噌噍噎噏噐噑噒嘘噔噕噖噗噘噙噚噛噜噝噞噟哒噡噢噣噤哝哕噧噩噪噫噬噭噮嗳噰噱哙噳喷噵噶噷吨当噺噻噼噽噾噿咛嚁嚂嚃嚄嚅嚆吓嚈嚉嚊嚋哜嚍嚎嚏尝嚑嚒嚓嚔噜嚖嚗嚘啮嚚嚛嚜嚝嚞嚟嚠嚡嚢嚣嚤咽呖嚧咙嚩咙嚧嚪嚫嚬嚭向嚯嚰嚱嚲喾严嚵嘤嚷嚸嚹嚺嚻嚼嚽嚾嚿啭嗫嚣囃囄冁囆囇呓罗囊囋苏囍囎囏囐嘱囒啮囔囕囖" +
                "囘囙囜囝回囟因囡団囤囥囦囧囨囩囱囫囬囮囯困囱囲図囵囶囷囸囹囻囼图囿圀圁圂圂圃圄圅圆囵圈圉圊国圌围圎圏圎圐圑园圆圔圕图圗团圙圚圛圜圝圞" +
                "圠圡圢圤圥圦圧圩圪圫圬圮圯地圱圲圳圴圵圶圷圸圹圻圼埢鴪址坁坂坃坄坅坆坈坉坊坋坌坍坒坓坔坕坖坘坙坜坞坢坣坥坧坨坩坪坫坬坭坮坯坰坱坲坳坴坶坸坹坺坻坼坽坾坿垀垁垃垅垆垇垈垉垊垌垍垎垏垐垑垓垔垕垖垗垘垙垚垛垜垝垞垟垠垡垤垥垧垨垩垪垫垬垭垮垯垰垱垲垲垳垴垵垶垷垸垹垺垺垻垼垽垾垽垿埀埁埂埃埄埅埆埇埈埉埊埋埌埍城埏埐埑埒埓埔埕埖埗埘埙埚埛野埝埞域埠垭埢埣埤埥埦埧埨埩埪埫埬埭埮埯埰埱埲埳埴埵埶执埸培基埻埼埽埾埿堀堁堃堄坚堆堇堈堉垩堋堌堍堎堏堐堑堒堓堔堕堖堗堘堙堚堛堜埚堞堟堠堢堣堥堦堧堨堩堫堬堭堮尧堰报堲堳场堶堷堸堹堺堻堼堽堾堼堾碱塀塁塂塃塄塅塇塆塈塉块茔塌塍塎垲塐塑埘塓塕塖涂塘塙冢塛塜塝塟塠墘塣墘_塥塦塧塨塩塪填塬塭塮塯塰塱塲塳塴尘塶塷塸堑塺塻塼塽塾塿墀墁墂墄墅墆墇墈墉垫墋墌墍墎墏墐墒墒墓墔墕墖墘墖墚墛坠墝增墠墡墢墣墤墥墦墧墨墩墪樽墬墭堕墯墰墱墲坟墴墵墶墷墸墹墺墙墼墽垦墿壀壁壂壃壄壅壆坛壈壉壊壋壌壍埙壏壐壑壒压壔壕壖壗垒圹垆壛壜壝坏垄壠壡坜壣壤壥壦壧壨坝壪" +
                "壭壮壱売壳壴壵壶壷壸壶壻壼寿壾壿夀夁" +
                "夃夅夆夈変夊夌夎夐夑夒夓夔夗夘夛夝夞够够夡梦夣夤夥夦" +
                "夨夨夬夯夰夲夳夵夶夹夻夼夽夹夿奀奁奃奂奄奃奅奆奊奌奍奏奂奒奓奘奙奚奛奜奝奞奟奡奢奣奤奦奥奨奁夺奫奫妸奯奰奱奲" +
                "奵奺奻奼奾奿妀妁妅妆妉妊妋妌妍妎妏妐妑妔妕妗妘妚妛妜妆妟妠妡妢*妤妦妧妩妫妭妮妯妰妱妲你妴妵妶妷妸妺妼妽妿姀姁姂姃姄姅姆姇姈姉姊姌姗姎姏姒姕姖姗姘姙姛姝姞姟姠姡姢姣姤姥奸姧姨姩侄姫姬姭姮姯姰姱姲姳姴姵姶姷姸姹姺姻姼姽姾娀威娂娅娆娈娉娊娋娌娍娎娏娐娑娒娓娔娕娖娗娙娚娱娜娝娞娟娠娡娢娣娤娥娦娧娨娩娪娫娬娭娮娯娰娱娲娳娴娵娷娸娹娺娻*娽娾娿婀娄婂婃婄婅婇婈*婋婌婍婎婏婐婑婒婓婔婕婖婗婘婙婛婜婝婞婟婠婡婢婣婤婥妇婧婨婩婪婫淫娅婮婯婰婱婲婳婵婶婷婸婹婺婻婼婽婾婿媀媁媂媄媃媅媪媈媉媊媋媌媍媎媏媐媑媒媓媔媕媖媗媘媙媚媛媜媝媜媞媟媠媡媢媣媤媥媦娲媨媩媪媫媬媭偷妫媰媱媲媳媴媵媶媷媸媹媺媻媪媾愧嫀嫃嫄嫅嫆嫇嫈嫉嫊袅嫌嫍嫎嫎嫏嫐嫑嫒嫓嫔嫔嫕嫖嫕嫖妪嫘嫙嫚嫛嫜嫜嫝嫞嫟嫠嫡嫢嫣嫤嫥嫦嫧嫨嫧嫩嫪嫫嫬嫬嫭嫮嫯嫰嫱嫲嫳嫴嫳妩嫶嫷嫸嫹嫺娴嫼娴嫽嫾嫿妫嬁嬂嬃嬄嬅嬆嬇娆嬉嬊婵娇嬍嬎嬏嬐嬑嬒嬓嬔嬕嬖嬗嬘嫱嬚嬛嬜袅嬞嬟嬠嫒嬢嬣嬷嬥嬦嬧嬨嬩嫔嬫嬬奶嬬嬮嬯婴嬱嬲嬳嬴嬵嬶嬷婶嬹嬺嬻嬼嬽嬾嬿孀孁孂娘孄孅孆孇孆孈孉孊娈孋孊孍孎孏" +
                "孑孒孓孖孚孛孜孞孠孠孡孢孥学孧孨孪孙孬孭孮孯孰孱孲孳孴孵孶孷学孹孻孼孽孾" +
                "宄宆宊宍宎宐宑宒宓宔宖実宥宧宨宩宬宭宯宱宲宷宸宺宻宼寀寁寃寈寉寊寋寍寎寏寔寕寖寗寘寙寚寜寝寠寡寣寥实宁寨审寪写宽寭寮寯寰寱寰寲寳寴宠宝寷" +
                "寽対尀専尃尅将专寻尌" +
                "尐尒尕尗尛尜尞尟尠" +
                "尣尢尥尦尨尩尪尫尬尭尮尯尰尲尳尴尵尶尴" +
                "尾屃届屇屈屉尸屎屐屑屒屓屔屖屗屘屙屚屛屉屝屟屝屟屡屣层履屦屧屦屩屪屫属屭" +
                "敳屮屰屲屳屴屵屶屷屸屹屺屻屼屽屾屿岃岄岅岆岇岈岉岊岋岌岍岎岏岐岑岒岓岔岕岖岘岙岚岜岝岞岟岠冈岢岣岤岥岦岧岨岪岫岬岮岯岰岲岴岵岶岷岹岺岻岼岽岾岿峀峁峂峃峄峅峆峇峈峉峊峋峌峍峎峏峐峑峒峓崓峖峗峘峚峙峛峜峝峞峟峠峢峣峤峥峦峧峨峩峪峬峫峭峮峯峰峱峲峳岘峵岛峷峸峹峺峼峡峾峿崀崁崂崃崄崅崆崇崈崉崊崋崌崃崎崏崐昆崒崓崔崕崖岗崘仑崚崛崜崝崞崟岽崡峥崣崤崥崦崧崨崩崪崫崬崭崮崯崰崱崲嵛崴崵崶崷崸崹崺崻崼崽崾崿嵀嵁嵂嵃嵄嵅嵆嵇嵈嵉嵊嵋嵌嵍嵎嵏岚嵑岩嵓嵔嵕嵖嵗嵘嵙嵚嵛嵜嵝嵞嵟嵠嵡嵢嵣嵤嵥嵦嵧嵨嵩嵪嵫嵬嵭嵮嵯嵰嵱嵲嵳嵴嵵嵶嵷嵸嵹嵺嵻嵼嵽嵾嵿嶀嵝嶂嶃崭嶅嶆岖嶈嶉嶊嶋嶌嶍嶎嶏嶐嶑嶒嶓嶔嶕嶖崂嶘嶙嶚嶛嶜嶝嶞嶟峤嶡嶢嶣嶤嶥嶦峄嶨嶩嶪嶫嶬嶭嶮嶯嶰嶱嶲嶳嶴嶵嶶嶷嵘嶹岭嶻屿岳帋巀巁巂巃巄巅巆巇巈巉巊岿巌巍巎巏巐巑峦巓巅巕岩巗巘巙巚" +
                "巪巬巭巯巯" +
                "巵巶巸卺巺巼巽" +
                "巿帀币帄帇帉帊帋帍帎帏帑帒帓帔帗帙帚帚帞帟帠帡帢帣帤帅帨帩帪帬帯帰帱帲帴帵带帷帹帺帻帼帽帾帿帧幁幂帏幄幅幆幇幈幉幊幋幌幍幎幏幐幑幒幓幖帼帻幙幚幛幜幝幞帜幠幡幢幤幥幦幧幨幩幪帮帱幭幮幯幰幱" +
                "幷" +
                "庀庁仄広庄庅庇庈庉庋庌庍庎庑庖庘庛庝庞庠庡庢庣庤庥庨庩庪库庬庮庯庰庱庲庳庴庵庹庺庻庼庽庿廀厕廃厩廅廆廇厦廋廌廍廎廏廐廑廒廓廔廕廖廗廘廙厨廛廜厮廞庙厂庑废廤廥廦廧廨廪廪弿廭廮廯廰廱廲厅" +
                "廵廸廹廻廼廽" +
                "廿弁弅弆弇弉" +
                "弋弌弍弎弐弑弑" +
                "弖弙弚弜弝弞弡弢弣弤弦弨弩弪弫弬弭弮弰弲弪弴弶弸弻弼弽弿彀彁彂彃彄彅别彇弹彉强彋弥彍弯彏" +
                "彑彔彖彗彘汇彚彛彜彝彞彟彠" +
                "彡彣彧彨雕彭彮彯彲" +
                "彳彴彵彶彷彸役彺彻彽彾佛徂徃徆徇徉后徍徎徏径徒従徔徕徖徙徚徛徜徝从徟徕御徢徣徤徥徦徧徨复循徫彷徭微徯徰徱徲徳徴徵徶德徸彻徺徻徼徽徾徿忀忁忂" +
                "忄惔愔忇忈忉忊忋忎忏忐忑忒忓忔忕忖忚忛応忝忞忟忡忢忣忥忦忨忩忪忬忭忮忯忰忱忲忳忴念忶汹忸忹忺忻忼忾忿怂怃怄怅怆怇怈怉怊怋怌怍怏怐怑怓怔怖怗怘怙怚怛怞怟怡怢怣怤怦怩怫怬怭怮怯怰怲怳怴怵怶怷怸怹怺怼悙怿恀恁恂恃恄恅恒恇恈恉恊恌恍恎恏恑恒恓恔恖恗恘恙恚恛恜恝恞汹恠恡恦恧恫恬恮恰恱恲恴恷恹恺恻恽恾恿悀悁悂悃悄悦悆悇悈悊悋悌悍悎悏悐悑悒悓悕悖悗悘悙悚悛悜悝悞悟悡悢悤悥悧悩悪悫悭悮悰悱悳悴怅悷悹悺悻悼凄悾悿惀惁惂惃惄惆敦惈惉惊惋惌惍惎惏惐惑惒惓惔惕惖惗惘惙惚惛惜惝惞惠恶惢惣惤惥惦惧惨惩惪惫惬惮恼恽惴惵惶蠢惸惺惼惽惾惿愀愂愃愄愅愆愇愉愊愋愌愍愎愐愑愒愓愕愖愗愘愙爱惬愝愞愠愡愢愣愥愦愧悫愩愪愫愬愭愮愯愰愱愲愳怆愵愶恺愸愹愺愻愼愽忾愿慀慁慂慃栗慅慆殷慈慉慊态愠慏慐慑慒慓慔慖慗惨慙惭慛慜慝慞恸慠慡慢悫慥慦慧慨慩怄怂慬悯慯慰慱慲悭慴慵庆慷慸慹慺慻戚慽欲慿憀憁忧憃憄憅憆憇憈憉惫憋憌憍憎憏怜凭愦憓憔憕憖憗憘憙惮憛憜憝憞憟憠憡憢憣愤憥憦憧憨憩憪悯憬憭怃憯憰憱宪憳憴憵忆憷憸憹憺憻憼憽憾憿懀懁懂勤懄懅懆恳懈应懊懋怿懔懎懏懐懑懓懔懕懖懗懘懙懚懛懜懝蒙怼懠懡懢懑懤懥懦懧恹懩懪懫懬懭懮懯懰懱惩懳懴懵懒怀悬懹懹忏懻惧懽慑懿恋戁戂戃戄戅戆戆" +
                "戉戊戋戌戍戎戓戋戕彧或戗戙戛戜戝戞戟戠戡戢戣戤戥戦戗戨戬截戫戬戭戮戯战戱戏戳戴戵 户部：戸戹戺戻戼戽戾扂扃扄扅扆扈扊" +
                "顒舍扎打扏扐払扖扗扙扚扜扝扞扟扠扡扢扣扤扥扦扨扪扭扮扯扰扲扴扵扷扸批抵扻扽抁挸瓛抆抇抈抉抋抌抍抎抏抐抔抖抙抝択抟抠抡抢抣护报抦抧抨抩抪抬抮抰抱抲抳曳抵抶抷抸抹抺抻抽抾抿拀拁拃拄拇拈拊拌拎拏拑拓拕拗拘拙拚拝拞拠拡拢拣拤拧择拪拫括拭拮拯拰拱拲拳拴拵拶拷拸拹拺拻拼拽拾拿挀挂挃挄挅挆挈挊挋格挍挎挏挐挒挓挔挕挗挘挙挚挛挜挝挞挟挠挡挢挣挦挧挨挩挪挫挬挭挮挰挱挲挳挴挵挶挷挸挹挺挻挼挽挟挿捀捁捂捃捄捅捆捇捈捊捋捌捍捎捏捐捑捒捓捔捕捖捗捘捙捚捛捜捝捞损捠捡换捣捤捥捦捧顒舍捩捪扪捬捭据捯捰捱卷捳捴捵捶捷捸捹捺捻捼捽捾捿掀掁掂扫抡掅掆掇授掉掊掋掍掎掐掑排掓掔掕掗掖掘挣掚挂掜掝掞掟掠采探掣掤掦措掫掬掭掮掯掰掱掲掳掴掵掶掸掹掺掻掼掽掾掿拣揁揂揃揅揄揆揇揈揉揊揋揌揍揎描提揑揓揔揕揖揗揘揙扬揜揝揞揟揠揢揤揥揦揧揨揫捂^揰揱揲揳援揵揶揷揸背揺揻揼揽揾揿搀搁搂搃搄搅构搇搈搉搊搋搌损搎搏搐搑搒搓搔搕搓搕摇捣搘搙搚搛搝搞擀搠搡搢搣搤捶搦搧搨搩搪搫搬搭搮掏搰搱搲搳搴搵抢搷搸搹搻搼搽榨搿捂摁摂扛摄摅摆摇摈摉摊摋摌摍摎摏摐掴摒摓摔摕摖摗摘摙摚摛掼摝摞搂摠摡摢摣摤摥摦摧摨摩摪摫摬摭摮挚摰摱摲抠摴摵抟摷摸摹摺掺摼摽摾摿撀撁撂撃撄撅撆撇捞撉撊撋撌撍撎撏撑撑撒挠撒挠撔撕撖撗撘撙捻撛撜撝撞挢撠撡掸掸撤拨撦撧撨撩撪抚撬播撮撯撰撱扑揿撴撵撶撷撸撹撺挞撼撽挝捡擀拥擂擃掳擅擆择擈擉击挡擌操擎擏擐擑擒擓担擕擖擗擘擙据擛擜擝擞擟挤擡擢捣擤擥擦擧擨擩擪擫拟擭擮摈拧搁掷擳扩擵擶撷擸擹摆敂擽扰擿攀攁攂攃摅攅撵攇攈攉攊攋攌攍攎拢攐攑攒攓拦攕撄攗攘搀攚撺携摄攞攟攠攡攒挛摊攥攦攧攨攩搅攫揽攭攮" +
                "攰攱攲攳攴攵考攸攺攼攽敀敁敂敃敄敆敇敉敊敋敍敐敒敓敔敕敖叙敚敜敟敠敡敤敥敧敨敩敪敫敭敮敯敱敲敳敌敶敹敺敻敼敽敾敿斀斁敛斄斅斆" +
                "斈斉斊斍斎斏斑斒斓斔斓斖" +
                "斘料斚斛斜斝斞斟斠斡斢斣" +
                "斦斨斪斫斩斮斱斲斳斴斵斶断斸" +
                "斺斻於斾斿旀旗旃旄旆旇旈旉旊旍旎旐旑旒旓旔旕旖旘旙旚幡旜旝旞旟" +
                "旡旣旤" +
                "旪旫旬旮旯旰旱旲旳旴旵旸旹旻旼旽旾旿昀昁昃昄昅升昈昉昊昋昍昐昑昒昕昖昗昘昙昚昛昜昝晻昢昣昤春昦昧昩昪昫昬昮昰昱昲昳昴昵昶昷昸昹昺昻昼昽昿晀晁时晃晄晅晆晇晈晋晊晌晍晎晏晐晑晒晓晔晕晖晗晘晙晛晜昼晞晟晠晡晢晣晤晥晦晧晪晫晬晭晰晱晲晳晴晵晷晸晹晻晼晽晾晿暀暁暂暃暄暅暆暇晕晖暊暋暌暍暎暏暐暑暒暓暔暕暖暗暘暙暚暛暜暝暞暟暠暡畅暣暤暥暦暧暨暩暪暂暬暭暮暯暰昵暲暳暴暵暶暷暸暹暺暻暼暽暾暿曀曁曂曃晔曅历昙曈晓曊曋曌曍曎曏曐曑曒曓曔曕暧曗曘曙曚曛曜曝曞曟旷曡曢曣曤曥曦曧曨曩曪曫晒曭曮曯" +
                "曰曱曵曶曷书曹曺曻曽朁朂会朄朅朆朇" +
                "朊朌朎朏朐朑朒朓朕朖朘朙朚朜朞朠朡望朣朤朥朦胧" +
                "朩术朰朲朳枛朸朹朻朼朾朿杁杄杅杆圬杈杉杊杋杍杒杓杔杕杗杘杙杚杛杝杞杢杣杤来杦杧杩杪杫杬杮杰东杲杳杴杵杶杷杸杹杺杻杼杽枀枂枃枅枆枇枈枊枋枌枍枎枏析枑枒枓枔枖枘枙枛枞枟枠枡枢枤枥枦枧枨枩枪枫枬枭枮枰枱枲枳拐枵枷枸枹枺枻枼枽枾枿柀柁柂柃柄柅柆柇柈柉柊柋柌柍柎柒柕柖柗柘柙柚柛柜柝柞柟柠柡柢柣柤柦柧柨柩柪柬柭柮柯柰柲柳栅柶柷柸柹拐査柼柽柾柿栀栁栂栃栄栅栆栈栉栊栋栌栍栎栐栒栔栕栗栘栙栚栛栜栝栞栟栠栢栣栤栥栦栧栨栩株栫栬栭栮栯栰栱栲栳栴栵栶核栺栻栽栾栿桀桁桂桄桅桇桉桊桋桍桎桏桒桕桖桗桘桙桚桛桜桝桞桟桠桡桢档桤桦桧桨桩桪桫桬桭杯桯桰桱桲桳桴桵桶桷桸桹桺桻桼桽桾杆梀梁梂梃梄梅梆梇梈梉枣梌梍梎梏梐梑梒梓栀梕梖梗梘梙梚梛梜条梞枭梠梡梢梣梤梥梦梧梩梪梫梬梭梮梯械捆梲梴梵梶梷梸梹梺梻梼梽梾梿检棁棂棃弃棅棆棇棈棉棊棋棌棍棎棏棐棒棓棔棕枨枣棘棙棚棛棜棝棞栋棠棡棢棣棤棥棦栈棨棩棪棫棬棭棯棰棱栖棳棴棵棶棷棸棹棺棻棼棽棾棿椀椁椂椃椄椆椇椈椉椊椋椌植椎桠椐椒椓椔椕椖椗椘椙椚椛検椝椞椟椠椡椢椣椤椥椦椧椨椩椪椫椬椭椮椯椰椱椲椳椴椵椶椷椸椹椺椻椼椽椾椿楀楁楂楃匾楅楆楇楈楉杨楋楌楍楎楏楐楑楒枫楔楕楖楗楘楙楛楜楝楞楟楠楡楢楣楤楥楦楧桢楩楪楫楬业楮椑楯楰楱楲楳楴极楶林榉榊榋榌楷楸楹楺楻楽楾楿榀榁榃榄榅榆榇榈榉榊榋榌榍槝搌榑榒榓榔榕榖榗榘榙榚榛榜榝榞榟榠榡榢榣榤榥干榧榨榩杩榫榬榭荣榯榰榱榲榳榴榵榶榷榸榹榺榻榼榽榾桤槀槁槂盘槄槅槆槇槈槉槊构槌枪槎槏槐槑槒杠槔槕槖槗様槙槚槛槜槝槞槟槠槡槢槣连槥槦椠椁槩槪槫槬槭槮槯槰槱槲桨槴槵槶槷槸槹槺槻槼槽槾槿樀桩乐樃樄枞樆樇樈樉樊樋樌樍樎樏樐梁樒楼樔樕樖樗樘标樚樛樜樝枢樟樠模樢样樤樥樦樧樨権横樫樬樭樮樯樰樱樲樳樴樵樶樷朴树桦樻樼樽樾樿橀橁橂橃橄橅橆橇桡橉橊桥橌橍橎橏橐橑橒橓橔橕橖橗橘橙橚橛橜橝橞机橠橡椭橣橤橥橦橧橨橩橪横橬橭橮橯橰橱橲橳橴橵橶橷橸橹橺橻橼柜橿檀檩檂檃檄檅檆檇檈柽檊檋檌檍檎檏檐檑檒檓档檕檖檗檘檙檚檛桧檝檞檟檠檡检樯檤檥檦檧檨檩檪檫檬檭檮台檰檱檲槟檴檵檶祢柠檹檺槛檼檽檾檿櫀櫁棹柜櫄櫅櫆櫇櫈櫉櫊櫋櫌櫍櫎櫏櫐櫑櫒橹櫔櫕櫖櫗櫘櫙榈栉櫜椟橼栎櫠櫡櫢櫣櫤橱櫦槠栌櫩枥橥榇櫭櫮櫯櫰櫱櫲栊櫴櫵櫶櫷榉櫹棂樱櫼櫽櫾櫿欀欁欂欃栏欅欆欇欈欉权欋欌欍欎椤欐欑栾欓欔欕榄欗欘欙欚欛欜欝棂欟" +
                "欤欥欦欨欩欪欫欬欭欮欯欰欱欳欴欵欶欷欸欹欻欼钦款欿歀歁歂歃歄歅歆歇歈歉歊歋歍叹歏欧歑歒歓歔殓歗歘歙歚歛歜歝歞欤歠欢" +
                "歧歨歩歫歬歭歮歯歰歱岁歳歴歵歶历归歾殁夭殁殂殃殄殅殆殇殈殉殌殍殎殏殐殑殒殓殔殕殖殗残殙殚殛殜殝殒殟殠殡殢殣殇殥殦殧殨殩殪殚殬僵殓殡殰殱歼" +
                "殶殸殹杀壳壳肴殾殿毂毃毄毅殴毇毇毈毉毊" +
                "毋毋毎毐毑毓" +
                "毖毗毘毚" +
                "毜毝毞毟毠毡毢毣毤毥毦毧毨毩毪毫毬毭毮毯毰毱毲毳毴毵毶毷毸毹毺毻毼毽毾毵氀氁氂氃氋氄氅氆氇毡氉氊氇氍氎" +
                "氒" +
                "氕氖気氘氙氚氜氝氞氟氠氡氢气氤氥氦氧氨氩氪氢氩氭氮氯氰氱氲氲" +
                "蒙氶氷氹氺氻氼氽氾氿汀汃汄汅氽汈汊汋汌丸泛汏汐汑汒汓汔汕汖汘污汚汛汜汞污汢汣汥汦汧汨汩汫汬汭汮汯汰汱汲汳汴汵汶汷汸汹决汻汼汽汾汿沀沂沃沄沅沆沇沈沊沋沌冱沎沏沐洓沓沔沕冲沗沘沚沛沜沝沞沠沢沣沤沥沦沧沨沩沪沫沬沭沮沯沰沱沲河沴沵沶沷沸沺治沼沽沾泀泀况泂泃泄泅泆泇泈泊泋泌泍泎泏泐泑泒泓泔泖泗泘泙泚泜溯泞泟泠泡波泤泦泧泩泫泬泭泮泯泰泱泲泴泵泶泷泸泹泺泻泼泽泾泿洀洂洃洄洅洆洇洈洉洊洋洌洍洎洏洐洑洒洓洔洕洖洗洘洙洚洛洜洝涕洠洡洢洣洤洦洧洨泄洫洬洭洮洯洰洱洳洴洵汹洷洸洹洺活洼洽洿浀流浂浃浄浈浉浊浌浍浏浐浒浔浕浖浗浘浚浛浜浝浞浟浠浡浢浣浤浥浦浧浨浩浪浫里浭浮浯浰浱浲浳浴浵浶海浸浃浺浻浼浽浾浿涀涁涂涃涄涅涆泾涊涋涍涎涐涑涒涓涔涖涗涘涙涚涜涝涞涟涠涡涢涣涤涥润涧涨涩涪涫涬涭涮涯涰涱涳涴涵涶涷涸涹涺涻凉涽涾涿淀淁淂淃淄淅淆淇淈淉淊淌淍淎淏淐凄淓淔淕淖淗淙泪淛淜淞淟淠淢淣淤渌淦淧净淩沦淫淬淭淯淰淲淳淴渊涞淹滍祸淾淿渀渁渂渃渄清渆渇済渋渌渍渎渏渐渑渒渓渕渖渗渘涣渚减渜渝渞渟渢渣渤渥涡渧渨渪渫测渮渰渱渲渳渵渶渷渹渻渼渽浑渿湀湁湂湃湄湅湆湇湈湉凑湋湌湍湎湏湐湑湒湓湔湕湗湙湚湜湝浈湟湠湡湢闵湤湥湦涌湨湩湪湫湬湭湮汤湰湱湲湳湴湵湶湷湸湹湺湻湼湽満溁溂溃溄溆溇沩溉溊溋溌溍溎溏源溑溒溓溔溕准溗溘溙溚溛溜沟溞溟溠溡溢溣溤溥溦溧溨溩溪温溬溭溮溯溰溱溲溳溴溵溶溷溸溹溺溻湿溽溾溿滀滁滂滃沧灭滆滇滈滉滊滋涤滍荥滏滐滒滓滕滖滗滘滙滚滛滜滝滞滟滠滢滣滤滥滦滧滪滫沪滭滮滞滰滱渗滳滵滶卤浒滹滺滻滼滽滚满漀漃漄漅漆漇漈漉漊漋漌漍漎漐漑澙熹颤漗漘漙沤漛漜漝漞漟漠漡汉涟漤漥漦漧漨漪渍漭漮漯漰漱漳漴溆漶漷渐漹漺漻漼漽漾浆潀颍潂潃潄潅潆潇潈潉潊潋潌潍潎潏潐泼潒潓洁潕潖潗潘沩潚潜潜潝潞潟潠潡潢潣润潥潦潧潨潩潪潫潬潭潮浔溃潱潲潳潴潵潶滗潸潹潺潻潼潽潾涠涩澁澄澃澅浇涝澈澉澊澋澌澍澎澏澐澑澒澓澔澕澖涧澘澙澚澛澜澝澞澟渑澢澣泽澥澦澧澨泶澪澫澬澭浍澯澰淀澲澳澴澵澶澷澸澹澺澻澼澽澾澿浊濂浓濄濅濆濇濈濉濊濋濌濍濎濏濐濑濒濓濔湿濖濗泞濙濚蒙濜濝濞济濠濡濢濣涛濥濦濧濨濩濪滥浚濭濮濯潍滨濲濳濴濵濶濷濸濹溅濻泺濽滤濿瀀漾瀂瀃灋渎瀇瀈泻瀊渖瀌瀍瀎浏瀐瀒瀓瀔濒瀖瀗泸瀙瀚瀛瀜沥瀞潇潆瀡瀢瀣瀤瀥潴泷濑瀩瀪瀫瀬瀭瀮瀯弥瀱潋瀳瀴瀵瀶瀷瀸瀹瀺瀻瀼瀽澜瀿灀灁瀺灂沣滠灅灆灇灈灉灊灋灌灍灎灏灐洒灒灓漓灖灗滩灙灚灛灜灏灞灟灠灡灢湾滦灥灦灧灨灪" +
                "灬灮灱灲灳灴灷灸灹灺灻灼灾炀炁炂炃炄炅炆炇炈炋炌炍炏炐炑炓炔炕炖炗炘炙炚炛炜炝炞炟炠炡炢炣炤炥炦炧炨炩炪炫炯炰炱炲炳炴炵炶炷为炻炽炾炿烀烁烃烄烅烆烇烉烊烋烌烍烎乌烐烑烒烓烔烕烖烗烙烚烛烜烝烞烠烡烢烣烥烩烪烫烬烮烯烰烱烲烳烃烵烶烷烸烹烺烻烼烽烾烿焀焁焂焃焄烟焇焈焉焊焋焌焍焎焏焐焑焒焓焔焕焖焗焘焙焛焜焝焞焟焠无焢焣焤焥焧焨焩焪焫焬焭焮焯焱焲焳焴焵焷焸焹焺焻焼焽焾焿煀煁煂煃煄煅煆煇煈炼煊煋煌煍煎煏煐煑炜煓煔暖煗煘烟煚煛煜煝煞煟煠煡茕煣煤焕煦照煨烦煪煫炀煭煯煰煱煲煳煴煵煶煷煸煹煺煻煼煽煾煿熀熁熂熃熄熅熆熇熈熉熋熌熍熎熏熐熑荧熓熔熕熖炝熘熚熛熜熝熞熠熡熢熣熤熥熦熧熨熩熪熫熬熭熮熯熰热熲熳熴熵熶熷熸熹熺熻熼熽炽熿燀烨燂燃焰燅燆燇灯炖燊燋燌燍燎燏燐燑烧燓燔燕燖燗燘烫燚燛焖燝燞营燠燡燢燣燤燥灿燧燨燩燪燫毁烛燮燯燰燱燲燳烩燵燵牋燸燹燺熏烬燽焘燿爀爁爂爃爄爅爆爇爈爉爊爋爌烁爎烁爏炉爑爒爓爔爕爖爗爘爙爚烂爜爝爞爟爠爡爢爣爤爥爦爧爨爩" +
                "爮爯爰为爳爴" +
                "爻爼爽尔" +
                "牀牁牂牃牄牅墙牉牊牋牍牎牏牐牑牒牓牔牕牖牗牍" +
                "牚" +
                "牜牝牞牟它牣牤牥牦牨牪牫牬牭牮牯牰牱牳牴牶牷牸牻牼牵牾牿犂犃犄犅犆犇犈犉犊犋犌犍犎犏犐犑犒犓犔犕荦犗犘犙犚犛犜犝犞犟犠犡犊犣犤犥犦牺犨犩犪犫" +
                "犭犰犱犲犳犴犵犷犸犹犺犻犼犽犾犿状狁狃狄狅狆狇狈狉狊狋狌狍狎狏狐狑狒狓狔狕狖狘狙狚狛狜狝狞狟狡猯狢狣狤狥狦狧狨狩狪狫独狭狮狗狯狰狱狲狳狴狵狶狷狸狭狺狻狾狿猀猁猂猃猄猅猆猇猈猉猊猋猌猍猑猒猓猔猕猗猘狰猚猛猜猝猞猟猠猡猢猣猤猥猦猧猨猬猭猰猱猲猳猴猵犹猷猸猹猺狲猼猽猾獀獁獂呆狱狮獆獇獈獉獊獋獌獍奖獏獐獑獒獓獔獕獖獗獘獙獚獛獜獝獞獟獠獡獢獣獤獥獦獧独獩狯猃獬獭獮獯狞獱获獳獴猎獶犷兽獹獭献猕獽獾獿猡玁玂玃";

        for (int i = 0; i < uncaualStr.length(); i++) {
            UNUSUAL_CHARACTERS_SET.add(String.valueOf(uncaualStr.charAt(i)));
        }
    }


    public static final Long ISNULLABLE_Y = 1L;
    public static final Long ISNULLABLE_N = 0L;

    public static final String PARAM_TYPE_STR = "1000";
    public static final String PARAM_TYPE_LONG = "2000";
    public static final String PARAM_TYPE_DOUBLE = "3000";
    public static final String PARAM_TYPE_DATE = "4000";

    public static final String COMMON_STAFF_ID = "10086";
    public static final String COMMON_TRANS_DUMP_STAFF_ID = "10087";
    public static volatile Map<String, String> SHEET_NAME_DATA_TYPE_REL = new HashMap<>();

    static {
        SHEET_NAME_DATA_TYPE_REL.put("结算清单", "settleInfo");
        SHEET_NAME_DATA_TYPE_REL.put("DISEINFO（诊断信息）", "diagInfo");
        SHEET_NAME_DATA_TYPE_REL.put("OPRNINFO（手术信息）", "operInfo");
        SHEET_NAME_DATA_TYPE_REL.put("ITEMINFO（收费项目信息）", "feeItemInfo");
        SHEET_NAME_DATA_TYPE_REL.put("费用（统筹结算）", "feePlanSettle");
    }

    //首页部分定义转换类型名称
    public static final String HOMEPAGE_NAME_DATA_TYPE_REL_HOMEPAGE = "homepageInfo";
    public static final String HOMEPAGE_NAME_DATA_TYPE_REL_DIAGINFO = "diagInfo";
    public static final String HOMEPAGE_NAME_DATA_TYPE_REL_OPERINFO = "operInfo";
    public static final String HOMEPAGE_NAME_DATA_TYPE_REL_FEEITEMINFO = "feeItemInfo";


    public static volatile String TRANS_TYPE_1000 = "1000";
    // homepage_diagnosis_extend  DIAG_FIELD 门诊急诊
    public static volatile String DIAG_FIELD_1000 = "1000";
    // homepage_diagnosis_extend  DIAG_FIELD 住院
    public static volatile String DIAG_FIELD_2000 = "2000";
    // ListOperationDetail OPER_FIELD 门诊急诊
    public static volatile String OPER_FIELD_1000 = "1000";
    // ListOperationDetail  OPER_FIELD 住院
    public static volatile String OPER_FIELD_2000 = "2000";

    public static volatile String DIAGNOSIS_TYPE_A10000 = "A10000";
    public static volatile String DIAGNOSIS_TYPE_NAME_A10000 = "门（急）诊西医诊断";

    public static volatile String DIAGNOSIS_TYPE_A11000 = "A11000";
    public static volatile String DIAGNOSIS_TYPE_NAME_A11000 = "门（急）诊中医诊断";

    public static volatile String DIAGNOSIS_TYPE_C10000 = "C10000";
    public static volatile String DIAGNOSIS_TYPE_NAME_C10000 = "门慢门特病种";

    public static volatile String DIAGNOSIS_TYPE_Z10000 = "Z10000";
    public static volatile String DIAGNOSIS_TYPE_NAME_Z10000 = "门慢门特病种";

    public static volatile String DIAGNOSIS_TYPE_X10000 = "X10000";
    public static volatile String DIAGNOSIS_TYPE_NAME_X10000 = "出院中医主证诊断";

    // 0 药品
    public static volatile String LIST_FEE_PTYPE_0 = "0";
    //  1 项目
    public static volatile String LIST_FEE_PTYPE_1 = "1";
    //  99 记录分项（个人自付、个人自费、个人账户支出、个人现金支付、等）
    public static volatile String LIST_FEE_PTYPE_99 = "400000";
    // 大病保险、医疗救助、公务员医疗补助、大额补充、企业补充
    public static volatile String LIST_FEE_PTYPE_79 = "100000";
    // 统筹结算 部分
    public static volatile String LIST_FEE_PTYPE_69 = "300100";
    //综合医疗服务类
    public static volatile String LIST_FEE_PTYPE_59 = "100200";
    //诊断类
    public static volatile String LIST_FEE_PTYPE_54 = "100300";
    //治疗类
    public static volatile String LIST_FEE_PTYPE_49 = "101100";
    //康复类
    public static volatile String LIST_FEE_PTYPE_44 = "100400";
    //中医类
    public static volatile String LIST_FEE_PTYPE_42 = "100500";
    //中药类
    public static volatile String LIST_FEE_PTYPE_39 = "100700";
    //西药类
    public static volatile String LIST_FEE_PTYPE_37 = "100600";
    //血液和血液制品类
    public static volatile String LIST_FEE_PTYPE_34 = "100800";
    //耗材类
    public static volatile String LIST_FEE_PTYPE_29 = "100900";
    //其他类
    public static volatile String LIST_FEE_PTYPE_24 = "101000";


    //费用
    public static volatile String LIST_FEE_FEETYPE_1 = "1";
    public static volatile String LIST_FEE_FEETYPE_69 = "10010001";
    public static volatile String LIST_FEE_FEETYPE_10010001 = "10010001";
    public static volatile String LIST_FEE_FEETYPE_NAME_69 = "总费用";
    // 个人自付
    public static volatile String LIST_FEE_FEETYPE_99 = "40010001";
    public static volatile String LIST_FEE_FEETYPE_40010001 = "40010001";
    public static volatile String LIST_FEE_FEETYPE_NAME_99 = "个人自付";
    // 个人自付
    public static volatile String LIST_FEE_FEETYPE_98 = "98";
    public static volatile String LIST_FEE_FEETYPE_40020001 = "40020001";
    public static volatile String LIST_FEE_FEETYPE_NAME_98 = "个人自费";
    // 个人账户支出
    public static volatile String LIST_FEE_FEETYPE_97 = "97";
    public static volatile String LIST_FEE_FEETYPE_40030001 = "40030001";
    public static volatile String LIST_FEE_FEETYPE_NAME_97 = "个人账户支出";
    // 个人现金支付
    public static volatile String LIST_FEE_FEETYPE_96 = "96";
    public static volatile String LIST_FEE_FEETYPE_NAME_96 = "个人现金支付";
    // 大病保险
    public static volatile String LIST_FEE_FEETYPE_79 = "79";
    public static volatile String LIST_FEE_FEETYPE_30030001 = "30030001";
    public static volatile String LIST_FEE_FEETYPE_NAME_79 = "大病保险";
    // 医疗救助
    public static volatile String LIST_FEE_FEETYPE_78 = "78";
    public static volatile String LIST_FEE_FEETYPE_30040001 = "30040001";
    public static volatile String LIST_FEE_FEETYPE_NAME_78 = "医疗救助";
    // 公务员医疗补助
    public static volatile String LIST_FEE_FEETYPE_77 = "77";
    public static volatile String LIST_FEE_FEETYPE_30050001 = "30050001";
    public static volatile String LIST_FEE_FEETYPE_NAME_77 = "公务员医疗补助";
    // 大额补充
    public static volatile String LIST_FEE_FEETYPE_76 = "76";
    public static volatile String LIST_FEE_FEETYPE_30060001 = "30060001";
    public static volatile String LIST_FEE_FEETYPE_NAME_76 = "大额补充";
    // 企业补充
    public static volatile String LIST_FEE_FEETYPE_75 = "30070001";
    public static volatile String LIST_FEE_FEETYPE_30070001 = "30070001";
    public static volatile String LIST_FEE_FEETYPE_NAME_75 = "企业补充";
    // 医保统筹基金支付
    public static volatile String LIST_FEE_FEETYPE_74 = "100800";
    public static volatile String LIST_FEE_FEETYPE_30010001 = "30010001";
    public static volatile String LIST_FEE_FEETYPE_NAME_74 = "医保统筹基金支付";
    // 其他补助基金支付
    public static volatile String LIST_FEE_FEETYPE_73 = "73";
    public static volatile String LIST_FEE_FEETYPE_NAME_73 = "其他补助基金支付";
    // 政策范围外个人自费金额
    public static volatile String LIST_FEE_FEETYPE_72 = "72";
    public static volatile String LIST_FEE_FEETYPE_NAME_72 = "政策范围外个人自费金额";
    // 政策范围外个人自费金额
    public static volatile String LIST_FEE_FEETYPE_71 = "71";
    public static volatile String LIST_FEE_FEETYPE_NAME_71 = "政策范围内个人自付金额";

    //(1) 一般医疗服务费
    public static volatile String LIST_FEE_FEETYPE_59 = "10020001";
    public static volatile String LIST_FEE_FEETYPE_NAME_59 = "一般医疗服务费";
    //(2) 一般治疗操作费58
    public static volatile String LIST_FEE_FEETYPE_58 = "10020004";
    public static volatile String LIST_FEE_FEETYPE_NAME_58 = "一般治疗操作费";
    //(3) 护理费[feeType存在，左侧序号为18]57
    public static volatile String LIST_FEE_FEETYPE_57 = "10020005";
    public static volatile String LIST_FEE_FEETYPE_NAME_57 = "护理费";
    //(4) 其他费[feeType存在,左侧序号为25]56
    public static volatile String LIST_FEE_FEETYPE_56 = "10020006";
    public static volatile String LIST_FEE_FEETYPE_NAME_56 = "其他费";
    //(5) 病理诊断费54
    public static volatile String LIST_FEE_FEETYPE_54 = "10030001";
    public static volatile String LIST_FEE_FEETYPE_NAME_54 = "病理诊断费";
    //(6) 实验室诊断费53
    public static volatile String LIST_FEE_FEETYPE_53 = "10030002";
    public static volatile String LIST_FEE_FEETYPE_NAME_53 = "实验室诊断费";
    //(7) 影像学诊断费52
    public static volatile String LIST_FEE_FEETYPE_52 = "10030003";
    public static volatile String LIST_FEE_FEETYPE_NAME_52 = "影像学诊断费";
    // (8) 临床诊断项目费51
    public static volatile String LIST_FEE_FEETYPE_51 = "10030004";
    public static volatile String LIST_FEE_FEETYPE_NAME_51 = "临床诊断项目费";
    //(9) 非手术治疗项目费49
    public static volatile String LIST_FEE_FEETYPE_49 = "10030005";
    public static volatile String LIST_FEE_FEETYPE_NAME_49 = "非手术治疗项目费";
    // 包含 临床物理治疗费48
    public static volatile String LIST_FEE_FEETYPE_48 = "10030006";
    public static volatile String LIST_FEE_FEETYPE_NAME_48 = "临床物理治疗费";
    //(10) 手术治疗费 47
    public static volatile String LIST_FEE_FEETYPE_47 = "10030007";
    public static volatile String LIST_FEE_FEETYPE_NAME_47 = "手术治疗费";
    //包含  麻醉费46
    public static volatile String LIST_FEE_FEETYPE_46 = "10030008";
    public static volatile String LIST_FEE_FEETYPE_NAME_46 = "麻醉费";
    //包含  手术费45
    public static volatile String LIST_FEE_FEETYPE_45 = "10030009";
    public static volatile String LIST_FEE_FEETYPE_NAME_45 = "手术费";
    //(11) 康复费44
    public static volatile String LIST_FEE_FEETYPE_44 = "44";
    public static volatile String LIST_FEE_FEETYPE_NAME_44 = "康复费";
    //(12) 中医治疗费42
    public static volatile String LIST_FEE_FEETYPE_42 = "10040001";
    public static volatile String LIST_FEE_FEETYPE_NAME_42 = "中医治疗费";
    //(13) 西药费37 [feeType存在，左侧序号为20]
    public static volatile String LIST_FEE_FEETYPE_37 = "10060001";
    public static volatile String LIST_FEE_FEETYPE_NAME_37 = "西药费";
    //包含  抗菌药物费用 36
    public static volatile String LIST_FEE_FEETYPE_36 = "10060002";
    public static volatile String LIST_FEE_FEETYPE_NAME_36 = "包含抗菌药物费用";
    //(14) 中成药费39
    public static volatile String LIST_FEE_FEETYPE_39 = "10070001";
    public static volatile String LIST_FEE_FEETYPE_NAME_39 = "中成药费";
    //(15) 中草药费38
    public static volatile String LIST_FEE_FEETYPE_38 = "10070003";
    public static volatile String LIST_FEE_FEETYPE_NAME_38 = "中草药费";
    //(16) 血费34
    public static volatile String LIST_FEE_FEETYPE_34 = "10080001";
    public static volatile String LIST_FEE_FEETYPE_NAME_34 = "血费";
    //(17) 白蛋白类制品费33
    public static volatile String LIST_FEE_FEETYPE_33 = "10080002";
    public static volatile String LIST_FEE_FEETYPE_NAME_33 = "白蛋白类制品费";
    //(18) 球蛋白类制品费32
    public static volatile String LIST_FEE_FEETYPE_32 = "10080003";
    public static volatile String LIST_FEE_FEETYPE_NAME_32 = "球蛋白类制品费";
    //(19) 凝血因子类制品费31
    public static volatile String LIST_FEE_FEETYPE_31 = "10080004";
    public static volatile String LIST_FEE_FEETYPE_NAME_31 = "凝血因子类制品费";
    //(20) 细胞因子类制品费30
    public static volatile String LIST_FEE_FEETYPE_30 = "10080005";
    public static volatile String LIST_FEE_FEETYPE_10080005 = "10080005";
    public static volatile String LIST_FEE_FEETYPE_NAME_30 = "细胞因子类制品费";
    //(21) 检查用一次性医用材料费29
    public static volatile String LIST_FEE_FEETYPE_29 = "10090001";
    public static volatile String LIST_FEE_FEETYPE_NAME_29 = "检查用一次性医用材料费";
    //(22) 治疗用一次性医用材料费28
    public static volatile String LIST_FEE_FEETYPE_28 = "10090002";
    public static volatile String LIST_FEE_FEETYPE_NAME_28 = "治疗用一次性医用材料费";
    //(23) 手术用一次性医用材料费27
    public static volatile String LIST_FEE_FEETYPE_27 = "10090003";
    public static volatile String LIST_FEE_FEETYPE_NAME_27 = "手术用一次性医用材料费";
    //(24) 其他费24
    public static volatile String LIST_FEE_FEETYPE_24 = "10100001";
    public static volatile String LIST_FEE_FEETYPE_NAME_24 = "其他费";

    // kc22表的 材料费
    public static volatile String LIST_FEE_FEETYPE_KC22004 = "KC22004";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22004 = "材料费";
    // kc22表的 治疗费
    public static volatile String LIST_FEE_FEETYPE_KC22005 = "KC22005";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22005 = "治疗费";
    // kc22表的 输氧费
    public static volatile String LIST_FEE_FEETYPE_KC22007 = "KC22007";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22007 = "输氧费";
    // kc22表的 诊察费
    public static volatile String LIST_FEE_FEETYPE_KC22008 = "KC22008";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22008 = "诊察费";
    // kc22表的 特治费
    public static volatile String LIST_FEE_FEETYPE_KC22009 = "KC22009";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22009 = "特治费";
    // kc22表的 检查费
    public static volatile String LIST_FEE_FEETYPE_KC22011 = "KC22011";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22011 = "检查费";
    // kc22表的 化验费
    public static volatile String LIST_FEE_FEETYPE_KC22012 = "KC22012";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22012 = "化验费";
    // kc22表的 特检费
    public static volatile String LIST_FEE_FEETYPE_KC22013 = "KC22013";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22013 = "特检费";
    // kc22表的 床位费
    public static volatile String LIST_FEE_FEETYPE_KC22017 = "KC22017";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22017 = "床位费";
    // kc22表的 内置材料
    public static volatile String LIST_FEE_FEETYPE_KC22018 = "KC22018";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22018 = "内置材料";
    // kc22表的 新生儿费用
    public static volatile String LIST_FEE_FEETYPE_KC22019 = "KC22019";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22019 = "新生儿费用";
    // kc22表的 急诊费
    public static volatile String LIST_FEE_FEETYPE_KC22020 = "KC22020";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22020 = "急诊费";
    // kc22表的 药店药费
    public static volatile String LIST_FEE_FEETYPE_KC22021 = "KC22021";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22021 = "药店药费";
    // kc22表的 康复治疗费
    public static volatile String LIST_FEE_FEETYPE_KC22022 = "KC22022";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22022 = "康复治疗费";
    // kc22表的 医疗康复
    public static volatile String LIST_FEE_FEETYPE_KC22023 = "KC22023";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22023 = "医疗康复";
    // kc22表的 职业社会康复
    public static volatile String LIST_FEE_FEETYPE_KC22024 = "KC22024";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22024 = "职业社会康复";
    // kc22表的 放射费
    public static volatile String LIST_FEE_FEETYPE_KC22025 = "KC22025";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22025 = "放射费";
    // kc22表的 抢救费
    public static volatile String LIST_FEE_FEETYPE_KC22026 = "KC22026";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22026 = "抢救费";
    // kc22表的 辅助器具鉴定费
    public static volatile String LIST_FEE_FEETYPE_KC22027 = "KC22027";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22027 = "辅助器具鉴定费";
    // kc22表的 B超费(限门诊)
    public static volatile String LIST_FEE_FEETYPE_KC22028 = "KC22028";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22028 = "B超费(限门诊)";
    // kc22表的 辅助器具
    public static volatile String LIST_FEE_FEETYPE_KC22029 = "KC22029";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22029 = "辅助器具";
    // kc22表的 化疗费
    public static volatile String LIST_FEE_FEETYPE_KC22030 = "KC22030";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22030 = "化疗费";
    // kc22表的 CT费
    public static volatile String LIST_FEE_FEETYPE_KC22031 = "KC22031";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22031 = "CT费";
    // kc22表的 核磁费
    public static volatile String LIST_FEE_FEETYPE_KC22032 = "KC22032";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22032 = "核磁费";
    // kc22表的 B超费
    public static volatile String LIST_FEE_FEETYPE_KC22033 = "KC22033";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22033 = "B超费";
    // kc22表的 注射费
    public static volatile String LIST_FEE_FEETYPE_KC22034 = "KC22034";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22034 = "注射费";
    // kc22表的 透析费
    public static volatile String LIST_FEE_FEETYPE_KC22035 = "KC22035";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22035 = "透析费";
    // kc22表的 接生费
    public static volatile String LIST_FEE_FEETYPE_KC22036 = "KC22036";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22036 = "接生费";
    // kc22表的 家庭病床(出诊费)
    public static volatile String LIST_FEE_FEETYPE_KC22037 = "KC22037";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22037 = "家庭病床(出诊费)";
    // kc22表的 计划生育手术费
    public static volatile String LIST_FEE_FEETYPE_KC22038 = "KC22038";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22038 = "计划生育手术费";
    // kc22表的 伙食费
    public static volatile String LIST_FEE_FEETYPE_KC22040 = "KC22040";
    public static volatile String LIST_FEE_FEETYPE_NAMEKC22040 = "伙食费";

    public static volatile Map<String, String> FEE_ITEM_INFO_CHRGITM_TYPE_REL = new HashMap<>();

    static {
        FEE_ITEM_INFO_CHRGITM_TYPE_REL.put("1", "床位费");
        FEE_ITEM_INFO_CHRGITM_TYPE_REL.put("2", "诊查费");
        FEE_ITEM_INFO_CHRGITM_TYPE_REL.put("3", "检查费");
        FEE_ITEM_INFO_CHRGITM_TYPE_REL.put("4", "化验费");
        FEE_ITEM_INFO_CHRGITM_TYPE_REL.put("5", "治疗费");
        FEE_ITEM_INFO_CHRGITM_TYPE_REL.put("6", "手术费");
        FEE_ITEM_INFO_CHRGITM_TYPE_REL.put("7", "护理费");
        FEE_ITEM_INFO_CHRGITM_TYPE_REL.put("8", "卫生材料费");
        FEE_ITEM_INFO_CHRGITM_TYPE_REL.put("9", "西药费");
        FEE_ITEM_INFO_CHRGITM_TYPE_REL.put("10", "中药饮片费");
        FEE_ITEM_INFO_CHRGITM_TYPE_REL.put("11", "中成药费");
        FEE_ITEM_INFO_CHRGITM_TYPE_REL.put("12", "一般诊疗费");
        FEE_ITEM_INFO_CHRGITM_TYPE_REL.put("13", "挂号费");
        FEE_ITEM_INFO_CHRGITM_TYPE_REL.put("14", "其他费");
        FEE_ITEM_INFO_CHRGITM_TYPE_REL.put("19", "金额合计");
    }

    public static volatile Map<String, String> FEE_ITEM_INFO_CHRGITM_TYPE_REVERSE_REL = new HashMap<>();

    static {
        FEE_ITEM_INFO_CHRGITM_TYPE_REVERSE_REL.put("床位费", "1");
        FEE_ITEM_INFO_CHRGITM_TYPE_REVERSE_REL.put("诊查费", "2");
        FEE_ITEM_INFO_CHRGITM_TYPE_REVERSE_REL.put("检查费", "3");
        FEE_ITEM_INFO_CHRGITM_TYPE_REVERSE_REL.put("化验费", "4");
        FEE_ITEM_INFO_CHRGITM_TYPE_REVERSE_REL.put("治疗费", "5");
        FEE_ITEM_INFO_CHRGITM_TYPE_REVERSE_REL.put("手术费", "6");
        FEE_ITEM_INFO_CHRGITM_TYPE_REVERSE_REL.put("护理费", "7");
        FEE_ITEM_INFO_CHRGITM_TYPE_REVERSE_REL.put("卫生材料费", "8");
        FEE_ITEM_INFO_CHRGITM_TYPE_REVERSE_REL.put("西药费", "9");
        FEE_ITEM_INFO_CHRGITM_TYPE_REVERSE_REL.put("中药饮片费", "10");
        FEE_ITEM_INFO_CHRGITM_TYPE_REVERSE_REL.put("中成药费", "11");
        FEE_ITEM_INFO_CHRGITM_TYPE_REVERSE_REL.put("一般诊疗费", "12");
        FEE_ITEM_INFO_CHRGITM_TYPE_REVERSE_REL.put("挂号费", "13");
        FEE_ITEM_INFO_CHRGITM_TYPE_REVERSE_REL.put("其他费", "14");
        FEE_ITEM_INFO_CHRGITM_TYPE_REVERSE_REL.put("金额合计", "19");
    }

    public static volatile Map<String, String> FEE_PLAN_SETTL_REL = new HashMap<>();

    static {
        FEE_PLAN_SETTL_REL.put("10010001", "FJ医疗费总金额");
        FEE_PLAN_SETTL_REL.put("40030001", "FJ个人账户支付金额");
        FEE_PLAN_SETTL_REL.put("40040001", "FJ个人现金支付金额");
        FEE_PLAN_SETTL_REL.put("30010001", "FJ基金支付总额");
        FEE_PLAN_SETTL_REL.put("30080001", "医院负担金额");
    }

    /**
     * 转化数据使用内部诊断代码
     */
    public static volatile Boolean USE_INSIDE_DIAG_CODE = new Boolean(true);

    public static final String VERIF_STATUS_CD_SUCCESS = "1000";
    public static final String VERIF_STATUS_CD_FAIL = "2000";

    public static final String FEE_TYPE_ITEM_ID_JEHJ = "19";
    public static final String FEE_TYPE_ITEM_ID_QTF = "14";
    public static final String FEE_TYPE_ITEM_ID_GHF = "13";
    public static final String FEE_TYPE_ITEM_ID_YBZLF = "12";
    public static final String FEE_TYPE_ITEM_ID_ZCYF = "11";
    public static final String FEE_TYPE_ITEM_ID_ZYYPF = "10";
    public static final String FEE_TYPE_ITEM_ID_XYF = "9";
    public static final String FEE_TYPE_ITEM_ID_WSCLF = "8";
    public static final String FEE_TYPE_ITEM_ID_HLF = "7";
    public static final String FEE_TYPE_ITEM_ID_SSF = "6";
    public static final String FEE_TYPE_ITEM_ID_ZLF = "5";
    public static final String FEE_TYPE_ITEM_ID_HYF = "4";
    public static final String FEE_TYPE_ITEM_ID_JCF = "3";
    public static final String FEE_TYPE_ITEM_ID_ZCF = "2";
    public static final String FEE_TYPE_ITEM_ID_CWF = "1";
    public static final String FEE_TYPE_ITEM_ID_FJ01 = "FJ01";
    public static final String FEE_TYPE_ITEM_ID_FJ02 = "FJ02";
    public static final String FEE_TYPE_ITEM_ID_FJ03 = "FJ03";
    public static final String FEE_TYPE_ITEM_ID_FJ04 = "FJ04";


    public static volatile Map<String, String> FEE_TYPE_ITEM_ID_NAMES = new HashMap<>();

    static {
        FEE_TYPE_ITEM_ID_NAMES.put("1", "床位费");
        FEE_TYPE_ITEM_ID_NAMES.put("2", "诊查费");
        FEE_TYPE_ITEM_ID_NAMES.put("3", "检查费");
        FEE_TYPE_ITEM_ID_NAMES.put("4", "化验费");
        FEE_TYPE_ITEM_ID_NAMES.put("5", "治疗费");
        FEE_TYPE_ITEM_ID_NAMES.put("6", "手术费");
        FEE_TYPE_ITEM_ID_NAMES.put("7", "护理费");
        FEE_TYPE_ITEM_ID_NAMES.put("8", "卫生材料费");
        FEE_TYPE_ITEM_ID_NAMES.put("9", "西药费");
        FEE_TYPE_ITEM_ID_NAMES.put("10", "中药饮片费");
        FEE_TYPE_ITEM_ID_NAMES.put("11", "中成药费");
        FEE_TYPE_ITEM_ID_NAMES.put("12", "一般诊疗费");
        FEE_TYPE_ITEM_ID_NAMES.put("13", "挂号费");
        FEE_TYPE_ITEM_ID_NAMES.put("14", "其他费");
        FEE_TYPE_ITEM_ID_NAMES.put(FEE_TYPE_ITEM_ID_JEHJ, "金额合计");
    }

    public static volatile Map<String, String> FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE = new HashMap<>();

    static {
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_69, LIST_FEE_FEETYPE_NAME_69);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_99, LIST_FEE_FEETYPE_NAME_99);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_59, LIST_FEE_FEETYPE_NAME_59);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_58, LIST_FEE_FEETYPE_NAME_58);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_57, LIST_FEE_FEETYPE_NAME_57);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_56, LIST_FEE_FEETYPE_NAME_56);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_54, LIST_FEE_FEETYPE_NAME_54);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_53, LIST_FEE_FEETYPE_NAME_53);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_52, LIST_FEE_FEETYPE_NAME_52);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_51, LIST_FEE_FEETYPE_NAME_51);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_49, LIST_FEE_FEETYPE_NAME_49);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_48, LIST_FEE_FEETYPE_NAME_48);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_47, LIST_FEE_FEETYPE_NAME_47);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_46, LIST_FEE_FEETYPE_NAME_46);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_45, LIST_FEE_FEETYPE_NAME_45);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_44, LIST_FEE_FEETYPE_NAME_44);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_42, LIST_FEE_FEETYPE_NAME_42);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_37, LIST_FEE_FEETYPE_NAME_37);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_36, LIST_FEE_FEETYPE_NAME_36);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_39, LIST_FEE_FEETYPE_NAME_39);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_38, LIST_FEE_FEETYPE_NAME_38);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_34, LIST_FEE_FEETYPE_NAME_34);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_33, LIST_FEE_FEETYPE_NAME_33);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_32, LIST_FEE_FEETYPE_NAME_32);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_31, LIST_FEE_FEETYPE_NAME_31);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_30, LIST_FEE_FEETYPE_NAME_30);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_29, LIST_FEE_FEETYPE_NAME_29);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_28, LIST_FEE_FEETYPE_NAME_28);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_27, LIST_FEE_FEETYPE_NAME_27);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_24, LIST_FEE_FEETYPE_NAME_24);

        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22004, LIST_FEE_FEETYPE_NAMEKC22004);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22005, LIST_FEE_FEETYPE_NAMEKC22005);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22007, LIST_FEE_FEETYPE_NAMEKC22007);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22008, LIST_FEE_FEETYPE_NAMEKC22008);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22009, LIST_FEE_FEETYPE_NAMEKC22009);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22011, LIST_FEE_FEETYPE_NAMEKC22011);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22012, LIST_FEE_FEETYPE_NAMEKC22012);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22013, LIST_FEE_FEETYPE_NAMEKC22013);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22017, LIST_FEE_FEETYPE_NAMEKC22017);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22018, LIST_FEE_FEETYPE_NAMEKC22018);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22019, LIST_FEE_FEETYPE_NAMEKC22019);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22020, LIST_FEE_FEETYPE_NAMEKC22020);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22021, LIST_FEE_FEETYPE_NAMEKC22021);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22022, LIST_FEE_FEETYPE_NAMEKC22022);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22023, LIST_FEE_FEETYPE_NAMEKC22023);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22024, LIST_FEE_FEETYPE_NAMEKC22024);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22025, LIST_FEE_FEETYPE_NAMEKC22025);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22026, LIST_FEE_FEETYPE_NAMEKC22026);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22027, LIST_FEE_FEETYPE_NAMEKC22027);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22028, LIST_FEE_FEETYPE_NAMEKC22028);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22029, LIST_FEE_FEETYPE_NAMEKC22029);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22030, LIST_FEE_FEETYPE_NAMEKC22030);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22031, LIST_FEE_FEETYPE_NAMEKC22031);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22032, LIST_FEE_FEETYPE_NAMEKC22032);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22033, LIST_FEE_FEETYPE_NAMEKC22033);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22034, LIST_FEE_FEETYPE_NAMEKC22034);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22035, LIST_FEE_FEETYPE_NAMEKC22035);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22036, LIST_FEE_FEETYPE_NAMEKC22036);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22037, LIST_FEE_FEETYPE_NAMEKC22037);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22038, LIST_FEE_FEETYPE_NAMEKC22038);
        FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.put(LIST_FEE_FEETYPE_KC22040, LIST_FEE_FEETYPE_NAMEKC22040);
    }

    //KC22集合
    public static volatile Map<String, String> FEE_TYPE_ITEM_ID_NAMES_KC22 = new HashMap<>();

    static {
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22004, LIST_FEE_FEETYPE_NAMEKC22004);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22005, LIST_FEE_FEETYPE_NAMEKC22005);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22007, LIST_FEE_FEETYPE_NAMEKC22007);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22008, LIST_FEE_FEETYPE_NAMEKC22008);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22009, LIST_FEE_FEETYPE_NAMEKC22009);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22011, LIST_FEE_FEETYPE_NAMEKC22011);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22012, LIST_FEE_FEETYPE_NAMEKC22012);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22013, LIST_FEE_FEETYPE_NAMEKC22013);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22017, LIST_FEE_FEETYPE_NAMEKC22017);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22018, LIST_FEE_FEETYPE_NAMEKC22018);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22019, LIST_FEE_FEETYPE_NAMEKC22019);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22020, LIST_FEE_FEETYPE_NAMEKC22020);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22021, LIST_FEE_FEETYPE_NAMEKC22021);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22022, LIST_FEE_FEETYPE_NAMEKC22022);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22023, LIST_FEE_FEETYPE_NAMEKC22023);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22024, LIST_FEE_FEETYPE_NAMEKC22024);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22025, LIST_FEE_FEETYPE_NAMEKC22025);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22026, LIST_FEE_FEETYPE_NAMEKC22026);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22027, LIST_FEE_FEETYPE_NAMEKC22027);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22028, LIST_FEE_FEETYPE_NAMEKC22028);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22029, LIST_FEE_FEETYPE_NAMEKC22029);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22030, LIST_FEE_FEETYPE_NAMEKC22030);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22031, LIST_FEE_FEETYPE_NAMEKC22031);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22032, LIST_FEE_FEETYPE_NAMEKC22032);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22033, LIST_FEE_FEETYPE_NAMEKC22033);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22034, LIST_FEE_FEETYPE_NAMEKC22034);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22035, LIST_FEE_FEETYPE_NAMEKC22035);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22036, LIST_FEE_FEETYPE_NAMEKC22036);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22037, LIST_FEE_FEETYPE_NAMEKC22037);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22038, LIST_FEE_FEETYPE_NAMEKC22038);
        FEE_TYPE_ITEM_ID_NAMES_KC22.put(LIST_FEE_FEETYPE_KC22040, LIST_FEE_FEETYPE_NAMEKC22040);
    }

    public static volatile Map<String, String> FEE_TYPE_ITEM_ID_COLUMN = new HashMap<>();

    static {
        FEE_TYPE_ITEM_ID_COLUMN.put(FEE_TYPE_ITEM_ID_JEHJ, "JEHJ");
        FEE_TYPE_ITEM_ID_COLUMN.put(FEE_TYPE_ITEM_ID_QTF, "QTF");
        FEE_TYPE_ITEM_ID_COLUMN.put(FEE_TYPE_ITEM_ID_GHF, "GHF");
        FEE_TYPE_ITEM_ID_COLUMN.put(FEE_TYPE_ITEM_ID_YBZLF, "YBZLF");
        FEE_TYPE_ITEM_ID_COLUMN.put(FEE_TYPE_ITEM_ID_ZCYF, "ZCYF");
        FEE_TYPE_ITEM_ID_COLUMN.put(FEE_TYPE_ITEM_ID_ZYYPF, "ZYYPF");
        FEE_TYPE_ITEM_ID_COLUMN.put(FEE_TYPE_ITEM_ID_XYF, "XYF");
        FEE_TYPE_ITEM_ID_COLUMN.put(FEE_TYPE_ITEM_ID_WSCLF, "WSCLF");
        FEE_TYPE_ITEM_ID_COLUMN.put(FEE_TYPE_ITEM_ID_HLF, "HLF");
        FEE_TYPE_ITEM_ID_COLUMN.put(FEE_TYPE_ITEM_ID_SSF, "SSF");
        FEE_TYPE_ITEM_ID_COLUMN.put(FEE_TYPE_ITEM_ID_ZLF, "ZLF");
        FEE_TYPE_ITEM_ID_COLUMN.put(FEE_TYPE_ITEM_ID_HYF, "HYF");
        FEE_TYPE_ITEM_ID_COLUMN.put(FEE_TYPE_ITEM_ID_JCF, "JCF");
        FEE_TYPE_ITEM_ID_COLUMN.put(FEE_TYPE_ITEM_ID_ZCF, "ZCF");
        FEE_TYPE_ITEM_ID_COLUMN.put(FEE_TYPE_ITEM_ID_CWF, "CWF");

        FEE_TYPE_ITEM_ID_COLUMN.put(LIST_FEE_FEETYPE_99, "GRZIF");
        FEE_TYPE_ITEM_ID_COLUMN.put(LIST_FEE_FEETYPE_98, "GRZF");
        FEE_TYPE_ITEM_ID_COLUMN.put(LIST_FEE_FEETYPE_97, "GRZHZF");
        FEE_TYPE_ITEM_ID_COLUMN.put(LIST_FEE_FEETYPE_96, "GRXJZF");

        FEE_TYPE_ITEM_ID_COLUMN.put(LIST_FEE_FEETYPE_75, "QYBC");
        FEE_TYPE_ITEM_ID_COLUMN.put(LIST_FEE_FEETYPE_76, "DEBC");
        FEE_TYPE_ITEM_ID_COLUMN.put(LIST_FEE_FEETYPE_77, "GWYYLBZ");
        FEE_TYPE_ITEM_ID_COLUMN.put(LIST_FEE_FEETYPE_78, "YLJZ");
        FEE_TYPE_ITEM_ID_COLUMN.put(LIST_FEE_FEETYPE_79, "DBBX");
        FEE_TYPE_ITEM_ID_COLUMN.put(LIST_FEE_FEETYPE_74, "YBTCJJZF");
    }

    public static volatile Map<String, String> FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE = new HashMap<>();

    static {
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_69, "ZFY");
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_99, "ZFJE");
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_59, "YLFUF");
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_58, "ZLCZF");
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_57, "HLF");
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_56, "QTFY");
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_54, "BLZDF");
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_53, "SYSZDF");
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_52, "YXXZDF");
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_51, "LCZDXMF");
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_49, "FSSZLXMF");
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_48, "WLZLF");
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_47, "SSZLF");
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_46, "MAF");
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_45, "SSF");
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_44, "KFF");
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_42, "ZYZLF");
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_37, "XYF");
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_36, "KJYWF");
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_39, "ZCYF");
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_38, "ZCYF1");
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_34, "XF");
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_33, "BDBLZPF");
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_32, "QDBLZPF");
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_31, "NXYZLZPF");
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_30, "XBYZLZPF");
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_29, "HCYYCLF");
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_28, "YYCLF");
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_27, "YCXYYCLF");
        FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.put(LIST_FEE_FEETYPE_24, "QTF");
    }

    public static volatile String MAINDIAG_FLAG_1 = "1";
    public static volatile String MAINDIAG_FLAG_0 = "0";

    /**
     * 新费用编码合集
     */
//住院费用(元)：总费用
    public static volatile List<String> LIST_FEE_TYPE_10010001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10010001.add("住院费用(元)：总费用");
        LIST_FEE_TYPE_10010001.add("100000");
        LIST_FEE_TYPE_10010001.add("100100");
        LIST_FEE_TYPE_10010001.add("10010001");
    }

    //自付金额
    public static volatile List<String> LIST_FEE_TYPE_10010002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10010002.add("自付金额");
        LIST_FEE_TYPE_10010002.add("100000");
        LIST_FEE_TYPE_10010002.add("100100");
        LIST_FEE_TYPE_10010002.add("10010002");
    }

    //1.综合医疗服务类：(1)一般医疗服务费
    public static volatile List<String> LIST_FEE_TYPE_10020001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10020001.add("1.综合医疗服务类：(1)一般医疗服务费");
        LIST_FEE_TYPE_10020001.add("100000");
        LIST_FEE_TYPE_10020001.add("100200");
        LIST_FEE_TYPE_10020001.add("10020001");
    }

    //1.综合医疗服务类：中医辨证论治费
    public static volatile List<String> LIST_FEE_TYPE_10020002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10020002.add("1.综合医疗服务类：中医辨证论治费");
        LIST_FEE_TYPE_10020002.add("100000");
        LIST_FEE_TYPE_10020002.add("100200");
        LIST_FEE_TYPE_10020002.add("10020002");
    }

    //1.综合医疗服务类：中医辨证论治会诊费
    public static volatile List<String> LIST_FEE_TYPE_10020003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10020003.add("1.综合医疗服务类：中医辨证论治会诊费");
        LIST_FEE_TYPE_10020003.add("100000");
        LIST_FEE_TYPE_10020003.add("100200");
        LIST_FEE_TYPE_10020003.add("10020003");
    }

    //1.综合医疗服务类：(2)一般治疗操作费
    public static volatile List<String> LIST_FEE_TYPE_10020004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10020004.add("1.综合医疗服务类：(2)一般治疗操作费");
        LIST_FEE_TYPE_10020004.add("100000");
        LIST_FEE_TYPE_10020004.add("100200");
        LIST_FEE_TYPE_10020004.add("10020004");
    }

    //1.综合医疗服务类：(3)护理费
    public static volatile List<String> LIST_FEE_TYPE_10020005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10020005.add("1.综合医疗服务类：(3)护理费");
        LIST_FEE_TYPE_10020005.add("100000");
        LIST_FEE_TYPE_10020005.add("100200");
        LIST_FEE_TYPE_10020005.add("10020005");
    }

    //1.综合医疗服务类：(4)其他费用
    public static volatile List<String> LIST_FEE_TYPE_10020006 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10020006.add("1.综合医疗服务类：(4)其他费用");
        LIST_FEE_TYPE_10020006.add("100000");
        LIST_FEE_TYPE_10020006.add("100200");
        LIST_FEE_TYPE_10020006.add("10020006");
    }

    //2.诊断类：(5)病理诊断费
    public static volatile List<String> LIST_FEE_TYPE_10030001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10030001.add("2.诊断类：(5)病理诊断费");
        LIST_FEE_TYPE_10030001.add("100000");
        LIST_FEE_TYPE_10030001.add("100300");
        LIST_FEE_TYPE_10030001.add("10030001");
    }

    //2.诊断类：(6)实验室诊断费
    public static volatile List<String> LIST_FEE_TYPE_10030002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10030002.add("2.诊断类：(6)实验室诊断费");
        LIST_FEE_TYPE_10030002.add("100000");
        LIST_FEE_TYPE_10030002.add("100300");
        LIST_FEE_TYPE_10030002.add("10030002");
    }

    //2.诊断类：(7)影像学诊断费
    public static volatile List<String> LIST_FEE_TYPE_10030003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10030003.add("2.诊断类：(7)影像学诊断费");
        LIST_FEE_TYPE_10030003.add("100000");
        LIST_FEE_TYPE_10030003.add("100300");
        LIST_FEE_TYPE_10030003.add("10030003");
    }

    //2.诊断类：(8)临床诊断项目费
    public static volatile List<String> LIST_FEE_TYPE_10030004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10030004.add("2.诊断类：(8)临床诊断项目费");
        LIST_FEE_TYPE_10030004.add("100000");
        LIST_FEE_TYPE_10030004.add("100300");
        LIST_FEE_TYPE_10030004.add("10030004");
    }

    //3.治疗类：(9)非手术治疗项目费
    public static volatile List<String> LIST_FEE_TYPE_10110001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10110001.add("3.治疗类：(9)非手术治疗项目费");
        LIST_FEE_TYPE_10110001.add("100000");
        LIST_FEE_TYPE_10110001.add("101100.0");
        LIST_FEE_TYPE_10110001.add("10110001");
    }

    //3.治疗类：(9.01)临床物理治疗费
    public static volatile List<String> LIST_FEE_TYPE_10110002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10110002.add("3.治疗类：(9.01)临床物理治疗费");
        LIST_FEE_TYPE_10110002.add("100000");
        LIST_FEE_TYPE_10110002.add("101100.0");
        LIST_FEE_TYPE_10110002.add("10110002");
    }

    //3.治疗类：(10)手术治疗费
    public static volatile List<String> LIST_FEE_TYPE_10110003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10110003.add("3.治疗类：(10)手术治疗费");
        LIST_FEE_TYPE_10110003.add("100000");
        LIST_FEE_TYPE_10110003.add("101100.0");
        LIST_FEE_TYPE_10110003.add("10110003");
    }

    //3.治疗类：(10.01)麻醉费
    public static volatile List<String> LIST_FEE_TYPE_10110004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10110004.add("3.治疗类：(10.01)麻醉费");
        LIST_FEE_TYPE_10110004.add("100000");
        LIST_FEE_TYPE_10110004.add("101100.0");
        LIST_FEE_TYPE_10110004.add("10110004");
    }

    //3.治疗类：(10.2)手术费
    public static volatile List<String> LIST_FEE_TYPE_10110005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10110005.add("3.治疗类：(10.2)手术费");
        LIST_FEE_TYPE_10110005.add("100000");
        LIST_FEE_TYPE_10110005.add("101100.0");
        LIST_FEE_TYPE_10110005.add("10110005");
    }

    //4.康复类：(11)康复费
    public static volatile List<String> LIST_FEE_TYPE_10040001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10040001.add("4.康复类：(11)康复费");
        LIST_FEE_TYPE_10040001.add("100000");
        LIST_FEE_TYPE_10040001.add("100400");
        LIST_FEE_TYPE_10040001.add("10040001");
    }

    //5.中医类：(12)中医诊断
    public static volatile List<String> LIST_FEE_TYPE_10050001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10050001.add("5.中医类：(12)中医诊断");
        LIST_FEE_TYPE_10050001.add("100000");
        LIST_FEE_TYPE_10050001.add("100500");
        LIST_FEE_TYPE_10050001.add("10050001");
    }

    //(13)中医治疗费
    public static volatile List<String> LIST_FEE_TYPE_10050002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10050002.add("(13)中医治疗费");
        LIST_FEE_TYPE_10050002.add("100000");
        LIST_FEE_TYPE_10050002.add("100500");
        LIST_FEE_TYPE_10050002.add("10050002");
    }

    //(13.01)中医外治
    public static volatile List<String> LIST_FEE_TYPE_10050003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10050003.add("(13.01)中医外治");
        LIST_FEE_TYPE_10050003.add("100000");
        LIST_FEE_TYPE_10050003.add("100500");
        LIST_FEE_TYPE_10050003.add("10050003");
    }

    //(13.02)中医骨伤
    public static volatile List<String> LIST_FEE_TYPE_10050004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10050004.add("(13.02)中医骨伤");
        LIST_FEE_TYPE_10050004.add("100000");
        LIST_FEE_TYPE_10050004.add("100500");
        LIST_FEE_TYPE_10050004.add("10050004");
    }

    //(13.03)针刺与灸法
    public static volatile List<String> LIST_FEE_TYPE_10050005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10050005.add("(13.03)针刺与灸法");
        LIST_FEE_TYPE_10050005.add("100000");
        LIST_FEE_TYPE_10050005.add("100500");
        LIST_FEE_TYPE_10050005.add("10050005");
    }

    //(13.04)中医推拿治疗
    public static volatile List<String> LIST_FEE_TYPE_10050006 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10050006.add("(13.04)中医推拿治疗");
        LIST_FEE_TYPE_10050006.add("100000");
        LIST_FEE_TYPE_10050006.add("100500");
        LIST_FEE_TYPE_10050006.add("10050006");
    }

    //(13.05)中医肛肠治疗
    public static volatile List<String> LIST_FEE_TYPE_10050007 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10050007.add("(13.05)中医肛肠治疗");
        LIST_FEE_TYPE_10050007.add("100000");
        LIST_FEE_TYPE_10050007.add("100500");
        LIST_FEE_TYPE_10050007.add("10050007");
    }

    //(13.06)中医特殊治疗
    public static volatile List<String> LIST_FEE_TYPE_10050008 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10050008.add("(13.06)中医特殊治疗");
        LIST_FEE_TYPE_10050008.add("100000");
        LIST_FEE_TYPE_10050008.add("100500");
        LIST_FEE_TYPE_10050008.add("10050008");
    }

    //(14)中医其他
    public static volatile List<String> LIST_FEE_TYPE_10050009 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10050009.add("(14)中医其他");
        LIST_FEE_TYPE_10050009.add("100000");
        LIST_FEE_TYPE_10050009.add("100500");
        LIST_FEE_TYPE_10050009.add("10050009");
    }

    //(14.01)中医特殊调配加工
    public static volatile List<String> LIST_FEE_TYPE_10050010 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10050010.add("(14.01)中医特殊调配加工");
        LIST_FEE_TYPE_10050010.add("100000");
        LIST_FEE_TYPE_10050010.add("100500");
        LIST_FEE_TYPE_10050010.add("10050010");
    }

    //(14.02)辨证施膳
    public static volatile List<String> LIST_FEE_TYPE_10050011 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10050011.add("(14.02)辨证施膳");
        LIST_FEE_TYPE_10050011.add("100000");
        LIST_FEE_TYPE_10050011.add("100500");
        LIST_FEE_TYPE_10050011.add("10050011");
    }

    //6.西药类：(15)西药费
    public static volatile List<String> LIST_FEE_TYPE_10060001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10060001.add("6.西药类：(15)西药费");
        LIST_FEE_TYPE_10060001.add("100000");
        LIST_FEE_TYPE_10060001.add("100600");
        LIST_FEE_TYPE_10060001.add("10060001");
    }

    //6.西药类：(15.01)抗菌药物费
    public static volatile List<String> LIST_FEE_TYPE_10060002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10060002.add("6.西药类：(15.01)抗菌药物费");
        LIST_FEE_TYPE_10060002.add("100000");
        LIST_FEE_TYPE_10060002.add("100600");
        LIST_FEE_TYPE_10060002.add("10060002");
    }

    //7.中药类：(16)中成药费
    public static volatile List<String> LIST_FEE_TYPE_10070001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10070001.add("7.中药类：(16)中成药费");
        LIST_FEE_TYPE_10070001.add("100000");
        LIST_FEE_TYPE_10070001.add("100700");
        LIST_FEE_TYPE_10070001.add("10070001");
    }

    //7.中药类：(16.01)医疗机构中药制剂费
    public static volatile List<String> LIST_FEE_TYPE_10070002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10070002.add("7.中药类：(16.01)医疗机构中药制剂费");
        LIST_FEE_TYPE_10070002.add("100000");
        LIST_FEE_TYPE_10070002.add("100700");
        LIST_FEE_TYPE_10070002.add("10070002");
    }

    //(17)中草药费
    public static volatile List<String> LIST_FEE_TYPE_10070003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10070003.add("(17)中草药费");
        LIST_FEE_TYPE_10070003.add("100000");
        LIST_FEE_TYPE_10070003.add("100700");
        LIST_FEE_TYPE_10070003.add("10070003");
    }

    //8.血液和血液制品类：(18)血费
    public static volatile List<String> LIST_FEE_TYPE_10080001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10080001.add("8.血液和血液制品类：(18)血费");
        LIST_FEE_TYPE_10080001.add("100000");
        LIST_FEE_TYPE_10080001.add("100800");
        LIST_FEE_TYPE_10080001.add("10080001");
    }

    //8.血液和血液制品类：(19)白蛋白类制品费
    public static volatile List<String> LIST_FEE_TYPE_10080002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10080002.add("8.血液和血液制品类：(19)白蛋白类制品费");
        LIST_FEE_TYPE_10080002.add("100000");
        LIST_FEE_TYPE_10080002.add("100800");
        LIST_FEE_TYPE_10080002.add("10080002");
    }

    //8.血液和血液制品类：(20)球蛋白类制品费
    public static volatile List<String> LIST_FEE_TYPE_10080003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10080003.add("8.血液和血液制品类：(20)球蛋白类制品费");
        LIST_FEE_TYPE_10080003.add("100000");
        LIST_FEE_TYPE_10080003.add("100800");
        LIST_FEE_TYPE_10080003.add("10080003");
    }

    //8.血液和血液制品类：(21)凝血因子类制品费
    public static volatile List<String> LIST_FEE_TYPE_10080004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10080004.add("8.血液和血液制品类：(21)凝血因子类制品费");
        LIST_FEE_TYPE_10080004.add("100000");
        LIST_FEE_TYPE_10080004.add("100800");
        LIST_FEE_TYPE_10080004.add("10080004");
    }

    //8.血液和血液制品类：(22)细胞因子类制品费
    public static volatile List<String> LIST_FEE_TYPE_10080005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10080005.add("8.血液和血液制品类：(22)细胞因子类制品费");
        LIST_FEE_TYPE_10080005.add("100000");
        LIST_FEE_TYPE_10080005.add("100800");
        LIST_FEE_TYPE_10080005.add("10080005");
    }

    //9.耗材类：(23)检查用一次性医用材料费
    public static volatile List<String> LIST_FEE_TYPE_10090001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10090001.add("9.耗材类：(23)检查用一次性医用材料费");
        LIST_FEE_TYPE_10090001.add("100000");
        LIST_FEE_TYPE_10090001.add("100900");
        LIST_FEE_TYPE_10090001.add("10090001");
    }

    //9.耗材类：(24)治疗用一次性医用材料费
    public static volatile List<String> LIST_FEE_TYPE_10090002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10090002.add("9.耗材类：(24)治疗用一次性医用材料费");
        LIST_FEE_TYPE_10090002.add("100000");
        LIST_FEE_TYPE_10090002.add("100900");
        LIST_FEE_TYPE_10090002.add("10090002");
    }

    //9.耗材类：(25)手术用一次性医用材料费
    public static volatile List<String> LIST_FEE_TYPE_10090003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10090003.add("9.耗材类：(25)手术用一次性医用材料费");
        LIST_FEE_TYPE_10090003.add("100000");
        LIST_FEE_TYPE_10090003.add("100900");
        LIST_FEE_TYPE_10090003.add("10090003");
    }

    //10.其他类：(26)其他费
    public static volatile List<String> LIST_FEE_TYPE_10100001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10100001.add("10.其他类：(26)其他费");
        LIST_FEE_TYPE_10100001.add("100000");
        LIST_FEE_TYPE_10100001.add("101000");
        LIST_FEE_TYPE_10100001.add("10100001");
    }

    //D1医疗费用
    public static volatile List<String> LIST_FEE_TYPE_10100002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10100002.add("D1医疗费用");
        LIST_FEE_TYPE_10100002.add("100000");
        LIST_FEE_TYPE_10100002.add("101000");
        LIST_FEE_TYPE_10100002.add("10100002");
    }

    //D2护理费用
    public static volatile List<String> LIST_FEE_TYPE_10100003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10100003.add("D2护理费用");
        LIST_FEE_TYPE_10100003.add("100000");
        LIST_FEE_TYPE_10100003.add("101000");
        LIST_FEE_TYPE_10100003.add("10100003");
    }

    //D3医技费用
    public static volatile List<String> LIST_FEE_TYPE_10100004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10100004.add("D3医技费用");
        LIST_FEE_TYPE_10100004.add("100000");
        LIST_FEE_TYPE_10100004.add("101000");
        LIST_FEE_TYPE_10100004.add("10100004");
    }

    //D4管理费用
    public static volatile List<String> LIST_FEE_TYPE_10100005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10100005.add("D4管理费用");
        LIST_FEE_TYPE_10100005.add("100000");
        LIST_FEE_TYPE_10100005.add("101000");
        LIST_FEE_TYPE_10100005.add("10100005");
    }

    //D5药品费用
    public static volatile List<String> LIST_FEE_TYPE_10100006 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10100006.add("D5药品费用");
        LIST_FEE_TYPE_10100006.add("100000");
        LIST_FEE_TYPE_10100006.add("101000");
        LIST_FEE_TYPE_10100006.add("10100006");
    }

    //D5.01耗材费用
    public static volatile List<String> LIST_FEE_TYPE_10100007 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10100007.add("D5.01耗材费用");
        LIST_FEE_TYPE_10100007.add("100000");
        LIST_FEE_TYPE_10100007.add("101000");
        LIST_FEE_TYPE_10100007.add("10100007");
    }

    //D5.02西药+中成药+中草药
    public static volatile List<String> LIST_FEE_TYPE_10100008 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10100008.add("D5.02西药+中成药+中草药");
        LIST_FEE_TYPE_10100008.add("100000");
        LIST_FEE_TYPE_10100008.add("101000");
        LIST_FEE_TYPE_10100008.add("10100008");
    }

    //结算费用
    public static volatile List<String> LIST_FEE_TYPE_10010003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10010003.add("结算费用");
        LIST_FEE_TYPE_10010003.add("100000");
        LIST_FEE_TYPE_10010003.add("100100");
        LIST_FEE_TYPE_10010003.add("10010003");
    }

    //自费金额
    public static volatile List<String> LIST_FEE_TYPE_10010004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10010004.add("自费金额");
        LIST_FEE_TYPE_10010004.add("100000");
        LIST_FEE_TYPE_10010004.add("100100");
        LIST_FEE_TYPE_10010004.add("10010004");
    }

    //特定自付金额
    public static volatile List<String> LIST_FEE_TYPE_10010005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_10010005.add("特定自付金额");
        LIST_FEE_TYPE_10010005.add("100000");
        LIST_FEE_TYPE_10010005.add("100100");
        LIST_FEE_TYPE_10010005.add("10010005");
    }

    //总金额合计_金额
    public static volatile List<String> LIST_FEE_TYPE_20010001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20010001.add("总金额合计_金额");
        LIST_FEE_TYPE_20010001.add("200000");
        LIST_FEE_TYPE_20010001.add("200100");
        LIST_FEE_TYPE_20010001.add("20010001");
    }

    //总金额合计_甲类
    public static volatile List<String> LIST_FEE_TYPE_20010002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20010002.add("总金额合计_甲类");
        LIST_FEE_TYPE_20010002.add("200000");
        LIST_FEE_TYPE_20010002.add("200100");
        LIST_FEE_TYPE_20010002.add("20010002");
    }

    //总金额合计_乙类
    public static volatile List<String> LIST_FEE_TYPE_20010003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20010003.add("总金额合计_乙类");
        LIST_FEE_TYPE_20010003.add("200000");
        LIST_FEE_TYPE_20010003.add("200100");
        LIST_FEE_TYPE_20010003.add("20010003");
    }

    //总金额合计_自费
    public static volatile List<String> LIST_FEE_TYPE_20010004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20010004.add("总金额合计_自费");
        LIST_FEE_TYPE_20010004.add("200000");
        LIST_FEE_TYPE_20010004.add("200100");
        LIST_FEE_TYPE_20010004.add("20010004");
    }

    //总金额合计_其他
    public static volatile List<String> LIST_FEE_TYPE_20010005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20010005.add("总金额合计_其他");
        LIST_FEE_TYPE_20010005.add("200000");
        LIST_FEE_TYPE_20010005.add("200100");
        LIST_FEE_TYPE_20010005.add("20010005");
    }

    //床位费_总
    public static volatile List<String> LIST_FEE_TYPE_20020001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20020001.add("床位费_总");
        LIST_FEE_TYPE_20020001.add("200000");
        LIST_FEE_TYPE_20020001.add("200200");
        LIST_FEE_TYPE_20020001.add("20020001");
    }

    //床位费_甲类
    public static volatile List<String> LIST_FEE_TYPE_20020002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20020002.add("床位费_甲类");
        LIST_FEE_TYPE_20020002.add("200000");
        LIST_FEE_TYPE_20020002.add("200200");
        LIST_FEE_TYPE_20020002.add("20020002");
    }

    //床位费_乙类
    public static volatile List<String> LIST_FEE_TYPE_20020003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20020003.add("床位费_乙类");
        LIST_FEE_TYPE_20020003.add("200000");
        LIST_FEE_TYPE_20020003.add("200200");
        LIST_FEE_TYPE_20020003.add("20020003");
    }

    //床位费_自费
    public static volatile List<String> LIST_FEE_TYPE_20020004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20020004.add("床位费_自费");
        LIST_FEE_TYPE_20020004.add("200000");
        LIST_FEE_TYPE_20020004.add("200200");
        LIST_FEE_TYPE_20020004.add("20020004");
    }

    //床位费_其他
    public static volatile List<String> LIST_FEE_TYPE_20020005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20020005.add("床位费_其他");
        LIST_FEE_TYPE_20020005.add("200000");
        LIST_FEE_TYPE_20020005.add("200200");
        LIST_FEE_TYPE_20020005.add("20020005");
    }

    //诊察费_总
    public static volatile List<String> LIST_FEE_TYPE_20030001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20030001.add("诊察费_总");
        LIST_FEE_TYPE_20030001.add("200000");
        LIST_FEE_TYPE_20030001.add("200300");
        LIST_FEE_TYPE_20030001.add("20030001");
    }

    //诊察费_甲类
    public static volatile List<String> LIST_FEE_TYPE_20030002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20030002.add("诊察费_甲类");
        LIST_FEE_TYPE_20030002.add("200000");
        LIST_FEE_TYPE_20030002.add("200300");
        LIST_FEE_TYPE_20030002.add("20030002");
    }

    //诊察费_乙类
    public static volatile List<String> LIST_FEE_TYPE_20030003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20030003.add("诊察费_乙类");
        LIST_FEE_TYPE_20030003.add("200000");
        LIST_FEE_TYPE_20030003.add("200300");
        LIST_FEE_TYPE_20030003.add("20030003");
    }

    //诊察费_自费
    public static volatile List<String> LIST_FEE_TYPE_20030004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20030004.add("诊察费_自费");
        LIST_FEE_TYPE_20030004.add("200000");
        LIST_FEE_TYPE_20030004.add("200300");
        LIST_FEE_TYPE_20030004.add("20030004");
    }

    //诊察费_其他
    public static volatile List<String> LIST_FEE_TYPE_20030005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20030005.add("诊察费_其他");
        LIST_FEE_TYPE_20030005.add("200000");
        LIST_FEE_TYPE_20030005.add("200300");
        LIST_FEE_TYPE_20030005.add("20030005");
    }

    //检查费_总
    public static volatile List<String> LIST_FEE_TYPE_20040001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20040001.add("检查费_总");
        LIST_FEE_TYPE_20040001.add("200000");
        LIST_FEE_TYPE_20040001.add("200400");
        LIST_FEE_TYPE_20040001.add("20040001");
    }

    //检查费_甲类
    public static volatile List<String> LIST_FEE_TYPE_20040002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20040002.add("检查费_甲类");
        LIST_FEE_TYPE_20040002.add("200000");
        LIST_FEE_TYPE_20040002.add("200400");
        LIST_FEE_TYPE_20040002.add("20040002");
    }

    //检查费_乙类
    public static volatile List<String> LIST_FEE_TYPE_20040003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20040003.add("检查费_乙类");
        LIST_FEE_TYPE_20040003.add("200000");
        LIST_FEE_TYPE_20040003.add("200400");
        LIST_FEE_TYPE_20040003.add("20040003");
    }

    //检查费_自费
    public static volatile List<String> LIST_FEE_TYPE_20040004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20040004.add("检查费_自费");
        LIST_FEE_TYPE_20040004.add("200000");
        LIST_FEE_TYPE_20040004.add("200400");
        LIST_FEE_TYPE_20040004.add("20040004");
    }

    //检查费_其他
    public static volatile List<String> LIST_FEE_TYPE_20040005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20040005.add("检查费_其他");
        LIST_FEE_TYPE_20040005.add("200000");
        LIST_FEE_TYPE_20040005.add("200400");
        LIST_FEE_TYPE_20040005.add("20040005");
    }

    //化验费_总
    public static volatile List<String> LIST_FEE_TYPE_20050001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20050001.add("化验费_总");
        LIST_FEE_TYPE_20050001.add("200000");
        LIST_FEE_TYPE_20050001.add("200500");
        LIST_FEE_TYPE_20050001.add("20050001");
    }

    //化验费_甲类
    public static volatile List<String> LIST_FEE_TYPE_20050002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20050002.add("化验费_甲类");
        LIST_FEE_TYPE_20050002.add("200000");
        LIST_FEE_TYPE_20050002.add("200500");
        LIST_FEE_TYPE_20050002.add("20050002");
    }

    //化验费_乙类
    public static volatile List<String> LIST_FEE_TYPE_20050003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20050003.add("化验费_乙类");
        LIST_FEE_TYPE_20050003.add("200000");
        LIST_FEE_TYPE_20050003.add("200500");
        LIST_FEE_TYPE_20050003.add("20050003");
    }

    //化验费_自费
    public static volatile List<String> LIST_FEE_TYPE_20050004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20050004.add("化验费_自费");
        LIST_FEE_TYPE_20050004.add("200000");
        LIST_FEE_TYPE_20050004.add("200500");
        LIST_FEE_TYPE_20050004.add("20050004");
    }

    //化验费_其他
    public static volatile List<String> LIST_FEE_TYPE_20050005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20050005.add("化验费_其他");
        LIST_FEE_TYPE_20050005.add("200000");
        LIST_FEE_TYPE_20050005.add("200500");
        LIST_FEE_TYPE_20050005.add("20050005");
    }

    //治疗费_总
    public static volatile List<String> LIST_FEE_TYPE_20060001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20060001.add("治疗费_总");
        LIST_FEE_TYPE_20060001.add("200000");
        LIST_FEE_TYPE_20060001.add("200600");
        LIST_FEE_TYPE_20060001.add("20060001");
    }

    //治疗费_甲类
    public static volatile List<String> LIST_FEE_TYPE_20060002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20060002.add("治疗费_甲类");
        LIST_FEE_TYPE_20060002.add("200000");
        LIST_FEE_TYPE_20060002.add("200600");
        LIST_FEE_TYPE_20060002.add("20060002");
    }

    //治疗费_乙类
    public static volatile List<String> LIST_FEE_TYPE_20060003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20060003.add("治疗费_乙类");
        LIST_FEE_TYPE_20060003.add("200000");
        LIST_FEE_TYPE_20060003.add("200600");
        LIST_FEE_TYPE_20060003.add("20060003");
    }

    //治疗费_自费
    public static volatile List<String> LIST_FEE_TYPE_20060004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20060004.add("治疗费_自费");
        LIST_FEE_TYPE_20060004.add("200000");
        LIST_FEE_TYPE_20060004.add("200600");
        LIST_FEE_TYPE_20060004.add("20060004");
    }

    //治疗费_其他
    public static volatile List<String> LIST_FEE_TYPE_20060005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20060005.add("治疗费_其他");
        LIST_FEE_TYPE_20060005.add("200000");
        LIST_FEE_TYPE_20060005.add("200600");
        LIST_FEE_TYPE_20060005.add("20060005");
    }

    //手术费_总
    public static volatile List<String> LIST_FEE_TYPE_20070001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20070001.add("手术费_总");
        LIST_FEE_TYPE_20070001.add("200000");
        LIST_FEE_TYPE_20070001.add("200700.0");
        LIST_FEE_TYPE_20070001.add("20070001");
    }

    //手术费_甲类
    public static volatile List<String> LIST_FEE_TYPE_20070002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20070002.add("手术费_甲类");
        LIST_FEE_TYPE_20070002.add("200000");
        LIST_FEE_TYPE_20070002.add("200700");
        LIST_FEE_TYPE_20070002.add("20070002");
    }

    //手术费_乙类
    public static volatile List<String> LIST_FEE_TYPE_20070003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20070003.add("手术费_乙类");
        LIST_FEE_TYPE_20070003.add("200000");
        LIST_FEE_TYPE_20070003.add("200700");
        LIST_FEE_TYPE_20070003.add("20070003");
    }

    //手术费_自费
    public static volatile List<String> LIST_FEE_TYPE_20070004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20070004.add("手术费_自费");
        LIST_FEE_TYPE_20070004.add("200000");
        LIST_FEE_TYPE_20070004.add("200700");
        LIST_FEE_TYPE_20070004.add("20070004");
    }

    //手术费_其他
    public static volatile List<String> LIST_FEE_TYPE_20070005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20070005.add("手术费_其他");
        LIST_FEE_TYPE_20070005.add("200000");
        LIST_FEE_TYPE_20070005.add("200700");
        LIST_FEE_TYPE_20070005.add("20070005");
    }

    //护理费_总
    public static volatile List<String> LIST_FEE_TYPE_20080001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20080001.add("护理费_总");
        LIST_FEE_TYPE_20080001.add("200000");
        LIST_FEE_TYPE_20080001.add("200800");
        LIST_FEE_TYPE_20080001.add("20080001");
    }

    //护理费_甲类
    public static volatile List<String> LIST_FEE_TYPE_20080002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20080002.add("护理费_甲类");
        LIST_FEE_TYPE_20080002.add("200000");
        LIST_FEE_TYPE_20080002.add("200800");
        LIST_FEE_TYPE_20080002.add("20080002");
    }

    //护理费_乙类
    public static volatile List<String> LIST_FEE_TYPE_20080003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20080003.add("护理费_乙类");
        LIST_FEE_TYPE_20080003.add("200000");
        LIST_FEE_TYPE_20080003.add("200800");
        LIST_FEE_TYPE_20080003.add("20080003");
    }

    //护理费_自费
    public static volatile List<String> LIST_FEE_TYPE_20080004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20080004.add("护理费_自费");
        LIST_FEE_TYPE_20080004.add("200000");
        LIST_FEE_TYPE_20080004.add("200800");
        LIST_FEE_TYPE_20080004.add("20080004");
    }

    //护理费_其他
    public static volatile List<String> LIST_FEE_TYPE_20080005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20080005.add("护理费_其他");
        LIST_FEE_TYPE_20080005.add("200000");
        LIST_FEE_TYPE_20080005.add("200800");
        LIST_FEE_TYPE_20080005.add("20080005");
    }

    //卫生材料费_总
    public static volatile List<String> LIST_FEE_TYPE_20090001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20090001.add("卫生材料费_总");
        LIST_FEE_TYPE_20090001.add("200000");
        LIST_FEE_TYPE_20090001.add("200900");
        LIST_FEE_TYPE_20090001.add("20090001");
    }

    //卫生材料费_甲类
    public static volatile List<String> LIST_FEE_TYPE_20090002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20090002.add("卫生材料费_甲类");
        LIST_FEE_TYPE_20090002.add("200000");
        LIST_FEE_TYPE_20090002.add("200900");
        LIST_FEE_TYPE_20090002.add("20090002");
    }

    //卫生材料费_乙类
    public static volatile List<String> LIST_FEE_TYPE_20090003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20090003.add("卫生材料费_乙类");
        LIST_FEE_TYPE_20090003.add("200000");
        LIST_FEE_TYPE_20090003.add("200900");
        LIST_FEE_TYPE_20090003.add("20090003");
    }

    //卫生材料费_自费
    public static volatile List<String> LIST_FEE_TYPE_20090004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20090004.add("卫生材料费_自费");
        LIST_FEE_TYPE_20090004.add("200000");
        LIST_FEE_TYPE_20090004.add("200900");
        LIST_FEE_TYPE_20090004.add("20090004");
    }

    //卫生材料费_其他
    public static volatile List<String> LIST_FEE_TYPE_20090005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20090005.add("卫生材料费_其他");
        LIST_FEE_TYPE_20090005.add("200000");
        LIST_FEE_TYPE_20090005.add("200900");
        LIST_FEE_TYPE_20090005.add("20090005");
    }

    //西药费_总
    public static volatile List<String> LIST_FEE_TYPE_20100001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20100001.add("西药费_总");
        LIST_FEE_TYPE_20100001.add("200000");
        LIST_FEE_TYPE_20100001.add("201000");
        LIST_FEE_TYPE_20100001.add("20100001");
    }

    //西药费_甲类
    public static volatile List<String> LIST_FEE_TYPE_20100002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20100002.add("西药费_甲类");
        LIST_FEE_TYPE_20100002.add("200000");
        LIST_FEE_TYPE_20100002.add("201000");
        LIST_FEE_TYPE_20100002.add("20100002");
    }

    //西药费_乙类
    public static volatile List<String> LIST_FEE_TYPE_20100003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20100003.add("西药费_乙类");
        LIST_FEE_TYPE_20100003.add("200000");
        LIST_FEE_TYPE_20100003.add("201000");
        LIST_FEE_TYPE_20100003.add("20100003");
    }

    //西药费_自费
    public static volatile List<String> LIST_FEE_TYPE_20100004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20100004.add("西药费_自费");
        LIST_FEE_TYPE_20100004.add("200000");
        LIST_FEE_TYPE_20100004.add("201000");
        LIST_FEE_TYPE_20100004.add("20100004");
    }

    //西药费_其他
    public static volatile List<String> LIST_FEE_TYPE_20100005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20100005.add("西药费_其他");
        LIST_FEE_TYPE_20100005.add("200000");
        LIST_FEE_TYPE_20100005.add("201000");
        LIST_FEE_TYPE_20100005.add("20100005");
    }

    //中药饮片费_总
    public static volatile List<String> LIST_FEE_TYPE_20110001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20110001.add("中药饮片费_总");
        LIST_FEE_TYPE_20110001.add("200000");
        LIST_FEE_TYPE_20110001.add("201100");
        LIST_FEE_TYPE_20110001.add("20110001");
    }

    //中药饮片费_甲类
    public static volatile List<String> LIST_FEE_TYPE_20110002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20110002.add("中药饮片费_甲类");
        LIST_FEE_TYPE_20110002.add("200000");
        LIST_FEE_TYPE_20110002.add("201100");
        LIST_FEE_TYPE_20110002.add("20110002");
    }

    //中药饮片费_乙类
    public static volatile List<String> LIST_FEE_TYPE_20110003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20110003.add("中药饮片费_乙类");
        LIST_FEE_TYPE_20110003.add("200000");
        LIST_FEE_TYPE_20110003.add("201100");
        LIST_FEE_TYPE_20110003.add("20110003");
    }

    //中药饮片费_自费
    public static volatile List<String> LIST_FEE_TYPE_20110004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20110004.add("中药饮片费_自费");
        LIST_FEE_TYPE_20110004.add("200000");
        LIST_FEE_TYPE_20110004.add("201100");
        LIST_FEE_TYPE_20110004.add("20110004");
    }

    //中药饮片费_其他
    public static volatile List<String> LIST_FEE_TYPE_20110005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20110005.add("中药饮片费_其他");
        LIST_FEE_TYPE_20110005.add("200000");
        LIST_FEE_TYPE_20110005.add("201100");
        LIST_FEE_TYPE_20110005.add("20110005");
    }

    //中成药费_总
    public static volatile List<String> LIST_FEE_TYPE_20120001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20120001.add("中成药费_总");
        LIST_FEE_TYPE_20120001.add("200000");
        LIST_FEE_TYPE_20120001.add("201200");
        LIST_FEE_TYPE_20120001.add("20120001");
    }

    //中成药费_甲类
    public static volatile List<String> LIST_FEE_TYPE_20120002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20120002.add("中成药费_甲类");
        LIST_FEE_TYPE_20120002.add("200000");
        LIST_FEE_TYPE_20120002.add("201200");
        LIST_FEE_TYPE_20120002.add("20120002");
    }

    //中成药费_乙类
    public static volatile List<String> LIST_FEE_TYPE_20120003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20120003.add("中成药费_乙类");
        LIST_FEE_TYPE_20120003.add("200000");
        LIST_FEE_TYPE_20120003.add("201200");
        LIST_FEE_TYPE_20120003.add("20120003");
    }

    //中成药费_自费
    public static volatile List<String> LIST_FEE_TYPE_20120004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20120004.add("中成药费_自费");
        LIST_FEE_TYPE_20120004.add("200000");
        LIST_FEE_TYPE_20120004.add("201200");
        LIST_FEE_TYPE_20120004.add("20120004");
    }

    //中成药费_其他
    public static volatile List<String> LIST_FEE_TYPE_20120005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20120005.add("中成药费_其他");
        LIST_FEE_TYPE_20120005.add("200000");
        LIST_FEE_TYPE_20120005.add("201200");
        LIST_FEE_TYPE_20120005.add("20120005");
    }

    //一般诊疗费_总
    public static volatile List<String> LIST_FEE_TYPE_20130001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20130001.add("一般诊疗费_总");
        LIST_FEE_TYPE_20130001.add("200000");
        LIST_FEE_TYPE_20130001.add("201300");
        LIST_FEE_TYPE_20130001.add("20130001");
    }

    //一般诊疗费_甲类
    public static volatile List<String> LIST_FEE_TYPE_20130002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20130002.add("一般诊疗费_甲类");
        LIST_FEE_TYPE_20130002.add("200000");
        LIST_FEE_TYPE_20130002.add("201300");
        LIST_FEE_TYPE_20130002.add("20130002");
    }

    //一般诊疗费_乙类
    public static volatile List<String> LIST_FEE_TYPE_20130003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20130003.add("一般诊疗费_乙类");
        LIST_FEE_TYPE_20130003.add("200000");
        LIST_FEE_TYPE_20130003.add("201300");
        LIST_FEE_TYPE_20130003.add("20130003");
    }

    //一般诊疗费_自费
    public static volatile List<String> LIST_FEE_TYPE_20130004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20130004.add("一般诊疗费_自费");
        LIST_FEE_TYPE_20130004.add("200000");
        LIST_FEE_TYPE_20130004.add("201300");
        LIST_FEE_TYPE_20130004.add("20130004");
    }

    //一般诊疗费_其他
    public static volatile List<String> LIST_FEE_TYPE_20130005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20130005.add("一般诊疗费_其他");
        LIST_FEE_TYPE_20130005.add("200000");
        LIST_FEE_TYPE_20130005.add("201300");
        LIST_FEE_TYPE_20130005.add("20130005");
    }

    //挂号费_总
    public static volatile List<String> LIST_FEE_TYPE_20140001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20140001.add("挂号费_总");
        LIST_FEE_TYPE_20140001.add("200000");
        LIST_FEE_TYPE_20140001.add("201400");
        LIST_FEE_TYPE_20140001.add("20140001");
    }

    //挂号费_甲类
    public static volatile List<String> LIST_FEE_TYPE_20140002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20140002.add("挂号费_甲类");
        LIST_FEE_TYPE_20140002.add("200000");
        LIST_FEE_TYPE_20140002.add("201400");
        LIST_FEE_TYPE_20140002.add("20140002");
    }

    //挂号费_乙类
    public static volatile List<String> LIST_FEE_TYPE_20140003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20140003.add("挂号费_乙类");
        LIST_FEE_TYPE_20140003.add("200000");
        LIST_FEE_TYPE_20140003.add("201400");
        LIST_FEE_TYPE_20140003.add("20140003");
    }

    //挂号费_自费
    public static volatile List<String> LIST_FEE_TYPE_20140004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20140004.add("挂号费_自费");
        LIST_FEE_TYPE_20140004.add("200000");
        LIST_FEE_TYPE_20140004.add("201400");
        LIST_FEE_TYPE_20140004.add("20140004");
    }

    //挂号费_其他
    public static volatile List<String> LIST_FEE_TYPE_20140005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20140005.add("挂号费_其他");
        LIST_FEE_TYPE_20140005.add("200000");
        LIST_FEE_TYPE_20140005.add("201400");
        LIST_FEE_TYPE_20140005.add("20140005");
    }

    //其他费_总
    public static volatile List<String> LIST_FEE_TYPE_20150001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20150001.add("其他费_总");
        LIST_FEE_TYPE_20150001.add("200000");
        LIST_FEE_TYPE_20150001.add("201500");
        LIST_FEE_TYPE_20150001.add("20150001");
    }

    //其他费_甲类
    public static volatile List<String> LIST_FEE_TYPE_20150002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20150002.add("其他费_甲类");
        LIST_FEE_TYPE_20150002.add("200000");
        LIST_FEE_TYPE_20150002.add("201500");
        LIST_FEE_TYPE_20150002.add("20150002");
    }

    //其他费_乙类
    public static volatile List<String> LIST_FEE_TYPE_20150003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20150003.add("其他费_乙类");
        LIST_FEE_TYPE_20150003.add("200000");
        LIST_FEE_TYPE_20150003.add("201500");
        LIST_FEE_TYPE_20150003.add("20150003");
    }

    //其他费_自费
    public static volatile List<String> LIST_FEE_TYPE_20150004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20150004.add("其他费_自费");
        LIST_FEE_TYPE_20150004.add("200000");
        LIST_FEE_TYPE_20150004.add("201500");
        LIST_FEE_TYPE_20150004.add("20150004");
    }

    //其他费_其他
    public static volatile List<String> LIST_FEE_TYPE_20150005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20150005.add("其他费_其他");
        LIST_FEE_TYPE_20150005.add("200000");
        LIST_FEE_TYPE_20150005.add("201500");
        LIST_FEE_TYPE_20150005.add("20150005");
    }

    //针推费_总
    public static volatile List<String> LIST_FEE_TYPE_20160001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20160001.add("针推费_总");
        LIST_FEE_TYPE_20160001.add("200000");
        LIST_FEE_TYPE_20160001.add("201600");
        LIST_FEE_TYPE_20160001.add("20160001");
    }

    //针推费_甲
    public static volatile List<String> LIST_FEE_TYPE_20160002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20160002.add("针推费_甲");
        LIST_FEE_TYPE_20160002.add("200000");
        LIST_FEE_TYPE_20160002.add("201600");
        LIST_FEE_TYPE_20160002.add("20160002");
    }

    //针推费_乙
    public static volatile List<String> LIST_FEE_TYPE_20160003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20160003.add("针推费_乙");
        LIST_FEE_TYPE_20160003.add("200000");
        LIST_FEE_TYPE_20160003.add("201600");
        LIST_FEE_TYPE_20160003.add("20160003");
    }

    //针推费_自费
    public static volatile List<String> LIST_FEE_TYPE_20160004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20160004.add("针推费_自费");
        LIST_FEE_TYPE_20160004.add("200000");
        LIST_FEE_TYPE_20160004.add("201600");
        LIST_FEE_TYPE_20160004.add("20160004");
    }

    //针推费_其他
    public static volatile List<String> LIST_FEE_TYPE_20160005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20160005.add("针推费_其他");
        LIST_FEE_TYPE_20160005.add("200000");
        LIST_FEE_TYPE_20160005.add("201600");
        LIST_FEE_TYPE_20160005.add("20160005");
    }

    //输血费_总
    public static volatile List<String> LIST_FEE_TYPE_20170001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20170001.add("输血费_总");
        LIST_FEE_TYPE_20170001.add("200000");
        LIST_FEE_TYPE_20170001.add("201700");
        LIST_FEE_TYPE_20170001.add("20170001");
    }

    //输血费_甲
    public static volatile List<String> LIST_FEE_TYPE_20170002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20170002.add("输血费_甲");
        LIST_FEE_TYPE_20170002.add("200000");
        LIST_FEE_TYPE_20170002.add("201700");
        LIST_FEE_TYPE_20170002.add("20170002");
    }

    //输血费_乙
    public static volatile List<String> LIST_FEE_TYPE_20170003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20170003.add("输血费_乙");
        LIST_FEE_TYPE_20170003.add("200000");
        LIST_FEE_TYPE_20170003.add("201700");
        LIST_FEE_TYPE_20170003.add("20170003");
    }

    //输血费_自费
    public static volatile List<String> LIST_FEE_TYPE_20170004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20170004.add("输血费_自费");
        LIST_FEE_TYPE_20170004.add("200000");
        LIST_FEE_TYPE_20170004.add("201700");
        LIST_FEE_TYPE_20170004.add("20170004");
    }

    //输血费_其他
    public static volatile List<String> LIST_FEE_TYPE_20170005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20170005.add("输血费_其他");
        LIST_FEE_TYPE_20170005.add("200000");
        LIST_FEE_TYPE_20170005.add("201700");
        LIST_FEE_TYPE_20170005.add("20170005");
    }

    //取暖费_总
    public static volatile List<String> LIST_FEE_TYPE_20180001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20180001.add("取暖费_总");
        LIST_FEE_TYPE_20180001.add("200000");
        LIST_FEE_TYPE_20180001.add("201800");
        LIST_FEE_TYPE_20180001.add("20180001");
    }

    //取暖费_甲
    public static volatile List<String> LIST_FEE_TYPE_20180002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20180002.add("取暖费_甲");
        LIST_FEE_TYPE_20180002.add("200000");
        LIST_FEE_TYPE_20180002.add("201800");
        LIST_FEE_TYPE_20180002.add("20180002");
    }

    //取暖费_乙
    public static volatile List<String> LIST_FEE_TYPE_20180003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20180003.add("取暖费_乙");
        LIST_FEE_TYPE_20180003.add("200000");
        LIST_FEE_TYPE_20180003.add("201800");
        LIST_FEE_TYPE_20180003.add("20180003");
    }

    //取暖费_自费
    public static volatile List<String> LIST_FEE_TYPE_20180004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20180004.add("取暖费_自费");
        LIST_FEE_TYPE_20180004.add("200000");
        LIST_FEE_TYPE_20180004.add("201800");
        LIST_FEE_TYPE_20180004.add("20180004");
    }

    //取暖费_其他
    public static volatile List<String> LIST_FEE_TYPE_20180005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20180005.add("取暖费_其他");
        LIST_FEE_TYPE_20180005.add("200000");
        LIST_FEE_TYPE_20180005.add("201800");
        LIST_FEE_TYPE_20180005.add("20180005");
    }

    //核磁共振_总
    public static volatile List<String> LIST_FEE_TYPE_20190001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20190001.add("核磁共振_总");
        LIST_FEE_TYPE_20190001.add("200000");
        LIST_FEE_TYPE_20190001.add("201900");
        LIST_FEE_TYPE_20190001.add("20190001");
    }

    //核磁共振_甲
    public static volatile List<String> LIST_FEE_TYPE_20190002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20190002.add("核磁共振_甲");
        LIST_FEE_TYPE_20190002.add("200000");
        LIST_FEE_TYPE_20190002.add("201900");
        LIST_FEE_TYPE_20190002.add("20190002");
    }

    //核磁共振_乙
    public static volatile List<String> LIST_FEE_TYPE_20190003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20190003.add("核磁共振_乙");
        LIST_FEE_TYPE_20190003.add("200000");
        LIST_FEE_TYPE_20190003.add("201900");
        LIST_FEE_TYPE_20190003.add("20190003");
    }

    //核磁共振_自费
    public static volatile List<String> LIST_FEE_TYPE_20190004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20190004.add("核磁共振_自费");
        LIST_FEE_TYPE_20190004.add("200000");
        LIST_FEE_TYPE_20190004.add("201900");
        LIST_FEE_TYPE_20190004.add("20190004");
    }

    //核磁共振_其他
    public static volatile List<String> LIST_FEE_TYPE_20190005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20190005.add("核磁共振_其他");
        LIST_FEE_TYPE_20190005.add("200000");
        LIST_FEE_TYPE_20190005.add("201900");
        LIST_FEE_TYPE_20190005.add("20190005");
    }

    //处置费_总
    public static volatile List<String> LIST_FEE_TYPE_20200001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20200001.add("处置费_总");
        LIST_FEE_TYPE_20200001.add("200000");
        LIST_FEE_TYPE_20200001.add("202000");
        LIST_FEE_TYPE_20200001.add("20200001");
    }

    //处置费_甲
    public static volatile List<String> LIST_FEE_TYPE_20200002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20200002.add("处置费_甲");
        LIST_FEE_TYPE_20200002.add("200000");
        LIST_FEE_TYPE_20200002.add("202000");
        LIST_FEE_TYPE_20200002.add("20200002");
    }

    //处置费_乙
    public static volatile List<String> LIST_FEE_TYPE_20200003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20200003.add("处置费_乙");
        LIST_FEE_TYPE_20200003.add("200000");
        LIST_FEE_TYPE_20200003.add("202000");
        LIST_FEE_TYPE_20200003.add("20200003");
    }

    //处置费_自费
    public static volatile List<String> LIST_FEE_TYPE_20200004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20200004.add("处置费_自费");
        LIST_FEE_TYPE_20200004.add("200000");
        LIST_FEE_TYPE_20200004.add("202000");
        LIST_FEE_TYPE_20200004.add("20200004");
    }

    //处置费_其他
    public static volatile List<String> LIST_FEE_TYPE_20200005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20200005.add("处置费_其他");
        LIST_FEE_TYPE_20200005.add("200000");
        LIST_FEE_TYPE_20200005.add("202000");
        LIST_FEE_TYPE_20200005.add("20200005");
    }

    //抢救费_总
    public static volatile List<String> LIST_FEE_TYPE_20210001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20210001.add("抢救费_总");
        LIST_FEE_TYPE_20210001.add("200000");
        LIST_FEE_TYPE_20210001.add("202100");
        LIST_FEE_TYPE_20210001.add("20210001");
    }

    //抢救费_甲
    public static volatile List<String> LIST_FEE_TYPE_20210002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20210002.add("抢救费_甲");
        LIST_FEE_TYPE_20210002.add("200000");
        LIST_FEE_TYPE_20210002.add("202100");
        LIST_FEE_TYPE_20210002.add("20210002");
    }

    //抢救费_乙
    public static volatile List<String> LIST_FEE_TYPE_20210003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20210003.add("抢救费_乙");
        LIST_FEE_TYPE_20210003.add("200000");
        LIST_FEE_TYPE_20210003.add("202100");
        LIST_FEE_TYPE_20210003.add("20210003");
    }

    //抢救费_自费
    public static volatile List<String> LIST_FEE_TYPE_20210004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20210004.add("抢救费_自费");
        LIST_FEE_TYPE_20210004.add("200000");
        LIST_FEE_TYPE_20210004.add("202100");
        LIST_FEE_TYPE_20210004.add("20210004");
    }

    //抢救费_其他
    public static volatile List<String> LIST_FEE_TYPE_20210005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20210005.add("抢救费_其他");
        LIST_FEE_TYPE_20210005.add("200000");
        LIST_FEE_TYPE_20210005.add("202100");
        LIST_FEE_TYPE_20210005.add("20210005");
    }

    //特殊医用材料费_总
    public static volatile List<String> LIST_FEE_TYPE_20220001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20220001.add("特殊医用材料费_总");
        LIST_FEE_TYPE_20220001.add("200000");
        LIST_FEE_TYPE_20220001.add("202200");
        LIST_FEE_TYPE_20220001.add("20220001");
    }

    //特殊医用材料费_甲
    public static volatile List<String> LIST_FEE_TYPE_20220002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20220002.add("特殊医用材料费_甲");
        LIST_FEE_TYPE_20220002.add("200000");
        LIST_FEE_TYPE_20220002.add("202200");
        LIST_FEE_TYPE_20220002.add("20220002");
    }

    //特殊医用材料费_乙
    public static volatile List<String> LIST_FEE_TYPE_20220003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20220003.add("特殊医用材料费_乙");
        LIST_FEE_TYPE_20220003.add("200000");
        LIST_FEE_TYPE_20220003.add("202200");
        LIST_FEE_TYPE_20220003.add("20220003");
    }

    //特殊医用材料费_自费
    public static volatile List<String> LIST_FEE_TYPE_20220004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20220004.add("特殊医用材料费_自费");
        LIST_FEE_TYPE_20220004.add("200000");
        LIST_FEE_TYPE_20220004.add("202200");
        LIST_FEE_TYPE_20220004.add("20220004");
    }

    //特殊医用材料费_其他
    public static volatile List<String> LIST_FEE_TYPE_20220005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20220005.add("特殊医用材料费_其他");
        LIST_FEE_TYPE_20220005.add("200000");
        LIST_FEE_TYPE_20220005.add("202200");
        LIST_FEE_TYPE_20220005.add("20220005");
    }

    //普通医用材料费_总
    public static volatile List<String> LIST_FEE_TYPE_20230001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20230001.add("普通医用材料费_总");
        LIST_FEE_TYPE_20230001.add("200000");
        LIST_FEE_TYPE_20230001.add("202300");
        LIST_FEE_TYPE_20230001.add("20230001");
    }

    //普通医用材料费_甲
    public static volatile List<String> LIST_FEE_TYPE_20230002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20230002.add("普通医用材料费_甲");
        LIST_FEE_TYPE_20230002.add("200000");
        LIST_FEE_TYPE_20230002.add("202300");
        LIST_FEE_TYPE_20230002.add("20230002");
    }

    //普通医用材料费_乙
    public static volatile List<String> LIST_FEE_TYPE_20230003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20230003.add("普通医用材料费_乙");
        LIST_FEE_TYPE_20230003.add("200000");
        LIST_FEE_TYPE_20230003.add("202300");
        LIST_FEE_TYPE_20230003.add("20230003");
    }

    //普通医用材料费_自费
    public static volatile List<String> LIST_FEE_TYPE_20230004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20230004.add("普通医用材料费_自费");
        LIST_FEE_TYPE_20230004.add("200000");
        LIST_FEE_TYPE_20230004.add("202300");
        LIST_FEE_TYPE_20230004.add("20230004");
    }

    //普通医用材料费_其他
    public static volatile List<String> LIST_FEE_TYPE_20230005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20230005.add("普通医用材料费_其他");
        LIST_FEE_TYPE_20230005.add("200000");
        LIST_FEE_TYPE_20230005.add("202300");
        LIST_FEE_TYPE_20230005.add("20230005");
    }

    //CT费_总
    public static volatile List<String> LIST_FEE_TYPE_20240001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20240001.add("CT费_总");
        LIST_FEE_TYPE_20240001.add("200000");
        LIST_FEE_TYPE_20240001.add("202400");
        LIST_FEE_TYPE_20240001.add("20240001");
    }

    //CT费_甲
    public static volatile List<String> LIST_FEE_TYPE_20240002 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20240002.add("CT费_甲");
        LIST_FEE_TYPE_20240002.add("200000");
        LIST_FEE_TYPE_20240002.add("202400");
        LIST_FEE_TYPE_20240002.add("20240002");
    }

    //CT费_乙
    public static volatile List<String> LIST_FEE_TYPE_20240003 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20240003.add("CT费_乙");
        LIST_FEE_TYPE_20240003.add("200000");
        LIST_FEE_TYPE_20240003.add("202400");
        LIST_FEE_TYPE_20240003.add("20240003");
    }

    //CT费_自费
    public static volatile List<String> LIST_FEE_TYPE_20240004 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20240004.add("CT费_自费");
        LIST_FEE_TYPE_20240004.add("200000");
        LIST_FEE_TYPE_20240004.add("202400");
        LIST_FEE_TYPE_20240004.add("20240004");
    }

    //CT费_其他
    public static volatile List<String> LIST_FEE_TYPE_20240005 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_20240005.add("CT费_其他");
        LIST_FEE_TYPE_20240005.add("200000");
        LIST_FEE_TYPE_20240005.add("202400");
        LIST_FEE_TYPE_20240005.add("20240005");
    }

    //医保统筹基金支付
    public static volatile List<String> LIST_FEE_TYPE_30010001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_30010001.add("医保统筹基金支付");
        LIST_FEE_TYPE_30010001.add("300000");
        LIST_FEE_TYPE_30010001.add("300100");
        LIST_FEE_TYPE_30010001.add("30010001");
    }

    //其他支付
    public static volatile List<String> LIST_FEE_TYPE_30020001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_30020001.add("其他支付");
        LIST_FEE_TYPE_30020001.add("300000");
        LIST_FEE_TYPE_30020001.add("300200");
        LIST_FEE_TYPE_30020001.add("30020001");
    }

    //大病保险
    public static volatile List<String> LIST_FEE_TYPE_30030001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_30030001.add("大病保险");
        LIST_FEE_TYPE_30030001.add("300000");
        LIST_FEE_TYPE_30030001.add("300300");
        LIST_FEE_TYPE_30030001.add("30030001");
    }

    //医疗救助支付
    public static volatile List<String> LIST_FEE_TYPE_30040001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_30040001.add("医疗救助支付");
        LIST_FEE_TYPE_30040001.add("300000");
        LIST_FEE_TYPE_30040001.add("300400");
        LIST_FEE_TYPE_30040001.add("30040001");
    }

    //公务员医疗补助
    public static volatile List<String> LIST_FEE_TYPE_30050001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_30050001.add("公务员医疗补助");
        LIST_FEE_TYPE_30050001.add("300000");
        LIST_FEE_TYPE_30050001.add("300500");
        LIST_FEE_TYPE_30050001.add("30050001");
    }

    //大额补充金额
    public static volatile List<String> LIST_FEE_TYPE_30060001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_30060001.add("大额补充金额");
        LIST_FEE_TYPE_30060001.add("300000");
        LIST_FEE_TYPE_30060001.add("300600");
        LIST_FEE_TYPE_30060001.add("30060001");
    }

    //企业补充金额
    public static volatile List<String> LIST_FEE_TYPE_30070001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_30070001.add("企业补充金额");
        LIST_FEE_TYPE_30070001.add("300000");
        LIST_FEE_TYPE_30070001.add("300700");
        LIST_FEE_TYPE_30070001.add("30070001");
    }

    //定点医疗机构分担
    public static volatile List<String> LIST_FEE_TYPE_30080001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_30080001.add("定点医疗机构分担");
        LIST_FEE_TYPE_30080001.add("300000");
        LIST_FEE_TYPE_30080001.add("300800");
        LIST_FEE_TYPE_30080001.add("30080001");
    }

    //政府兜底
    public static volatile List<String> LIST_FEE_TYPE_30090001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_30090001.add("政府兜底");
        LIST_FEE_TYPE_30090001.add("300000");
        LIST_FEE_TYPE_30090001.add("300900");
        LIST_FEE_TYPE_30090001.add("30090001");
    }

    //180补充医保
    public static volatile List<String> LIST_FEE_TYPE_30100001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_30100001.add("180补充医保");
        LIST_FEE_TYPE_30100001.add("300000");
        LIST_FEE_TYPE_30100001.add("301000");
        LIST_FEE_TYPE_30100001.add("30100001");
    }

    //优抚医疗补助
    public static volatile List<String> LIST_FEE_TYPE_30110001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_30110001.add("优抚医疗补助");
        LIST_FEE_TYPE_30110001.add("300000");
        LIST_FEE_TYPE_30110001.add("301100");
        LIST_FEE_TYPE_30110001.add("30110001");
    }

    //伤残人员医疗保障
    public static volatile List<String> LIST_FEE_TYPE_30120001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_30120001.add("伤残人员医疗保障");
        LIST_FEE_TYPE_30120001.add("300000");
        LIST_FEE_TYPE_30120001.add("301200");
        LIST_FEE_TYPE_30120001.add("30120001");
    }

    //商业保险
    public static volatile List<String> LIST_FEE_TYPE_30130001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_30130001.add("商业保险");
        LIST_FEE_TYPE_30130001.add("300000");
        LIST_FEE_TYPE_30130001.add("301300");
        LIST_FEE_TYPE_30130001.add("30130001");
    }

    //个人自付
    public static volatile List<String> LIST_FEE_TYPE_40010001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_40010001.add("个人自付");
        LIST_FEE_TYPE_40010001.add("400000");
        LIST_FEE_TYPE_40010001.add("400100");
        LIST_FEE_TYPE_40010001.add("40010001");
    }

    //个人自费
    public static volatile List<String> LIST_FEE_TYPE_40020001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_40020001.add("个人自费");
        LIST_FEE_TYPE_40020001.add("400000");
        LIST_FEE_TYPE_40020001.add("400200");
        LIST_FEE_TYPE_40020001.add("40020001");
    }

    //个人账户支付
    public static volatile List<String> LIST_FEE_TYPE_40030001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_40030001.add("个人账户支付");
        LIST_FEE_TYPE_40030001.add("400000");
        LIST_FEE_TYPE_40030001.add("400300");
        LIST_FEE_TYPE_40030001.add("40030001");
    }

    //个人现金支付
    public static volatile List<String> LIST_FEE_TYPE_40040001 = new ArrayList<>();

    static {
        LIST_FEE_TYPE_40040001.add("个人现金支付");
        LIST_FEE_TYPE_40040001.add("400000");
        LIST_FEE_TYPE_40040001.add("400400");
        LIST_FEE_TYPE_40040001.add("40040001");
    }


    /**
     * 结算预估点值类型- 预估点值
     */
    public static volatile String SETTLE_RATIO_TYPE_PREDICT = "1000";
    /**
     * 结算预估点值类型- 按月份点值
     */
    public static volatile String SETTLE_RATIO_TYPE_MONTH = "2000";

    public static volatile String SETTLE_CODE_DIPS = "DIPScore";
    public static volatile String SETTLE_CODE_DIPS_NAME = "DIP分值法";
    public static volatile String SETTLE_CODE_DRGC = "DRGCount";
    public static volatile String SETTLE_CODE_DRGC_NAME = "DRG点数法";
    public static volatile String SETTLE_CODE_DRGW = "DRGWeight";
    public static volatile String SETTLE_CODE_DRGW_NAME = "DRG权重法";
    public static volatile String SETTLE_TYPE_CODE_H = "high";
    public static volatile String SETTLE_TYPE_CODE_H_NAME = "费用极高";
    public static volatile String SETTLE_TYPE_CODE_M = "normal";
    public static volatile String SETTLE_TYPE_CODE_M_NAME = "费用正常";
    public static volatile String SETTLE_TYPE_CODE_L = "low";
    public static volatile String SETTLE_TYPE_CODE_L_NAME = "费用极低";
    public static volatile String SETTLE_TYPE_CODE_LONG = "long";
    public static volatile String SETTLE_TYPE_CODE_LONG_NAME = "超长住院";
    public static volatile String SETTLE_TYPE_CODE_QY = "qy";
    public static volatile String SETTLE_TYPE_CODE_QY_NAME = "QY组";
    public static volatile String SETTLE_TYPE_GROUP_NULL = "0000";
    public static volatile String SETTLE_TYPE_GROUP_NULL_NAME = "00组";
    public static volatile String SETTLE_TYPE_GROUP_EMPTY = "empty";
    public static volatile String SETTLE_TYPE_GROUP_EMPTY_NAME = "无分组结果";
    public static volatile String SETTLE_TYPE_GROUP_NOTHING = "-";
    public static volatile String SETTLE_TYPE_GROUP_NOTHING_NAME = "-";
    public static volatile String SETTLE_TYPE_GROUP_INNOVATE = "innovate";
    public static volatile String SETTLE_TYPE_GROUP_INNOVATE_NAME = "新技术";
    public static volatile String SETTLE_TYPE_GROUP_ACTUAL_PAY = "actualPay";
    public static volatile String SETTLE_TYPE_GROUP_ACTUAL_PAY_NAME = "按项目据实支付";

    //分组异常状态
    public static volatile String GROUP_TYPE_ERROR_CODE = "9999";

    /**
     * 计算小数保留位数
     */
    public static volatile Integer DECIMAL_SIZE = 20;

    public static final Map<String, String> VALID_BRACKETS_MAP = new HashMap<String, String>() {{
        put("{", "}");
        put("[", "]");
        put("(", ")");
        put("?", "?");
    }};

    public static final Map<String, String> FORMULA_ITEM_REL = new HashMap<String, String>() {{
        put("病种支付标准", "payLevel");
        put("病种差异系数", "differCoefficient");
        put("点值费率", "settleRatio");
        put("DIP病种分值", "DIPDiseaseScore");
        put("DRG病种权重", "DRGDiseaseWeight");
        put("DRG基准点数", "DRGDiseaseScore");
        put("项目总费用", "itemAllFee");
        put("DRG结算权重", "DRGSettleWeight");
        put("DRG结算点数", "DRGSettleScore");
        put("DIP结算分值", "DIPSettleScore");
    }};
    public static final Map<String, String> FORMULA_ITEM_RW_ITEMS = new HashMap<String, String>() {{
        put("DRG结算权重", "DRGSettleWeight");
        put("DRG结算点数", "DRGSettleScore");
        put("DIP结算分值", "DIPSettleScore");
    }};
    public static final String SYSTEM_ROLES_YS = "YS";

    public static final String BUSI_CODE_TRANS = "3000";
    public static final String BUSI_CODE_TRANS_HOMEPAGE = "3100";
    public static final String BUSI_CODE_TRANS_INTER_DATA = "3500";
    public static final String BUSI_CODE_VERIF = "1100";
    public static final String BUSI_CODE_VERIF_CODE = "1200";
    public static final String BUSI_CODE_AUDIT = "1300";
    public static final String BUSI_CODE_GROUP_DIP = "2000";
    public static final String BUSI_CODE_GROUP_DRG_RW = "2100";
    public static final String BUSI_CODE_GROUP_DRG_SC = "2200";

    public static final String BUSI_STATUS_READY = "0";
    public static final String BUSI_STATUS_GO = "1";
    public static final String BUSI_STATUS_SUCC = "2";
    public static final String BUSI_STATUS_FAIL = "3";
    public static final String BUSI_STATUS_CANCEL = "4";
    public static final String BUSI_STATUS_PRE_READY = "5";

    // 质控编码问题校验字段集合
    public static volatile Set<String> VERIF_CODE_SETS = new HashSet<>();


    public static final Integer SYSTEM_SETTLE = 1000;
    public static final Integer SYSTEM_HOMEPAGE = 2000;
    public static final Integer SYSTEM_KC = 3000;


    static {
        // 编码
        VERIF_CODE_SETS.add("JBDM");
        VERIF_CODE_SETS.add("CYJBDM_ZB");
        VERIF_CODE_SETS.add("CYJBDM1_ZZ");
        VERIF_CODE_SETS.add("JBDM1");
        VERIF_CODE_SETS.add("JBDM2");
        VERIF_CODE_SETS.add("JBDM3");
        VERIF_CODE_SETS.add("JBDM4");
        VERIF_CODE_SETS.add("JBDM5");
        VERIF_CODE_SETS.add("JBDM6");
        VERIF_CODE_SETS.add("JBDM7");
        VERIF_CODE_SETS.add("JBDM8");
        VERIF_CODE_SETS.add("JBDM9");
        VERIF_CODE_SETS.add("JBDM10");
        // 代码
        VERIF_CODE_SETS.add("DDYLJGDM");
        VERIF_CODE_SETS.add("JBBM_XY");
        VERIF_CODE_SETS.add("ZDDMJS");
        VERIF_CODE_SETS.add("SSJCZBM");
        VERIF_CODE_SETS.add("SZYSDM");
        VERIF_CODE_SETS.add("MZYSDM");
        VERIF_CODE_SETS.add("SSJCZDMJS");
        VERIF_CODE_SETS.add("YZZY_JGDM");
        VERIF_CODE_SETS.add("ZZYSDM");
        VERIF_CODE_SETS.add("ZRHSDM");
        VERIF_CODE_SETS.add("PJDM");
        VERIF_CODE_SETS.add("SSJCZBM1");
        VERIF_CODE_SETS.add("SSJCZBM2");
        VERIF_CODE_SETS.add("SSJCZBM3");
        VERIF_CODE_SETS.add("SSJCZBM4");
        VERIF_CODE_SETS.add("SSJCZBM5");
        VERIF_CODE_SETS.add("SSJCZBM6");
        VERIF_CODE_SETS.add("SSJCZBM7");
        VERIF_CODE_SETS.add("SSJCZBM8");
        VERIF_CODE_SETS.add("SSJCZBM9");
        VERIF_CODE_SETS.add("SSJCZBM10");
        VERIF_CODE_SETS.add("SZYSDM1");
        VERIF_CODE_SETS.add("SZYSDM2");
        VERIF_CODE_SETS.add("SZYSDM3");
        VERIF_CODE_SETS.add("SZYSDM4");
        VERIF_CODE_SETS.add("SZYSDM5");
        VERIF_CODE_SETS.add("SZYSDM6");
        VERIF_CODE_SETS.add("SZYSDM7");
        VERIF_CODE_SETS.add("SZYSDM8");
        VERIF_CODE_SETS.add("SZYSDM9");
        VERIF_CODE_SETS.add("SZYSDM10");
        VERIF_CODE_SETS.add("MZYSDM1");
        VERIF_CODE_SETS.add("MZYSDM2");
        VERIF_CODE_SETS.add("MZYSDM3");
        VERIF_CODE_SETS.add("MZYSDM4");
        VERIF_CODE_SETS.add("MZYSDM5");
        VERIF_CODE_SETS.add("MZYSDM6");
        VERIF_CODE_SETS.add("MZYSDM7");
        VERIF_CODE_SETS.add("MZYSDM8");
        VERIF_CODE_SETS.add("MZYSDM9");
        VERIF_CODE_SETS.add("MZYSDM10");
    }

    //质控时同时计算得分开关
    public static volatile Boolean SAVE_VERIF_BATCH_CUCAL_SCORE_SWITCH = new Boolean(true);

    // 质控计算分数 所有权重类型
    public static volatile List<String> C_S_ALL_RULE_CTLG_TYPES = new ArrayList<>();

    static {
        C_S_ALL_RULE_CTLG_TYPES.add("1000");
        C_S_ALL_RULE_CTLG_TYPES.add("2000");
        C_S_ALL_RULE_CTLG_TYPES.add("3000");
        C_S_ALL_RULE_CTLG_TYPES.add("4000");
    }

    // 质控计算分数 所有检查项目类型
    public static volatile List<String> C_S_ALL_INFO_CTLG_TYPES = new ArrayList<>();

    static {
        C_S_ALL_INFO_CTLG_TYPES.add("1");
        C_S_ALL_INFO_CTLG_TYPES.add("2");
        C_S_ALL_INFO_CTLG_TYPES.add("3");
        C_S_ALL_INFO_CTLG_TYPES.add("4");
    }

    // 质控清单 算分  检查项目大类 和 项目 总分的关系
    public static volatile Map<String, BigDecimal> C_S_INFO_CTLG_SCORE_REL = new HashMap<>();

    static {
        C_S_INFO_CTLG_SCORE_REL.put("1", new BigDecimal(18));
        C_S_INFO_CTLG_SCORE_REL.put("2", new BigDecimal(4));
        C_S_INFO_CTLG_SCORE_REL.put("3", new BigDecimal(72));
        C_S_INFO_CTLG_SCORE_REL.put("4", new BigDecimal(6));
    }

    // 计算分数有前置条件的字段名称
    public static volatile Map<String, String> C_S_PRE_COND_COLUMNS = new HashMap<>();

    static {
        C_S_PRE_COND_COLUMNS.put("XSECSTZ", "1000");
        C_S_PRE_COND_COLUMNS.put("XSERYTZ", "1000");
    }

    // 相同项目且有总分的 项目 ,key 是检查项目的字段名称，value 是相同类型（相同的类型表明是同一类）
    public static volatile Map<String, String> C_S_SAME_ITEM_SCORE_RELS = new HashMap<>();

    static {
        C_S_SAME_ITEM_SCORE_RELS.put("YBLX", "1000");
        C_S_SAME_ITEM_SCORE_RELS.put("XM", "1000");
        C_S_SAME_ITEM_SCORE_RELS.put("GJ", "1000");
        C_S_SAME_ITEM_SCORE_RELS.put("MZ", "1000");
        C_S_SAME_ITEM_SCORE_RELS.put("HZZJLB", "1000");
        C_S_SAME_ITEM_SCORE_RELS.put("HZZJHM", "1000");
        C_S_SAME_ITEM_SCORE_RELS.put("ZY", "1000");
        C_S_SAME_ITEM_SCORE_RELS.put("JZDZ_SHENG", "1000");
        C_S_SAME_ITEM_SCORE_RELS.put("JZDZ_SHI", "1000");
        C_S_SAME_ITEM_SCORE_RELS.put("JZDZ_XIAN", "1000");
        C_S_SAME_ITEM_SCORE_RELS.put("JZDZ_XXDZ", "1000");
        C_S_SAME_ITEM_SCORE_RELS.put("GZDWMC", "1000");
        C_S_SAME_ITEM_SCORE_RELS.put("GZDWDZ", "1000");
        C_S_SAME_ITEM_SCORE_RELS.put("DWDH", "1000");
        C_S_SAME_ITEM_SCORE_RELS.put("YB", "1000");
        C_S_SAME_ITEM_SCORE_RELS.put("LXRXM", "1000");
        C_S_SAME_ITEM_SCORE_RELS.put("GX", "1000");
        C_S_SAME_ITEM_SCORE_RELS.put("LXDZ_SHENG", "1000");
        C_S_SAME_ITEM_SCORE_RELS.put("LXDZ_SHI", "1000");
        C_S_SAME_ITEM_SCORE_RELS.put("LXDZ_XIAN", "1000");
        C_S_SAME_ITEM_SCORE_RELS.put("LXDZ_XXDZ", "1000");
        C_S_SAME_ITEM_SCORE_RELS.put("DH", "1000");
        C_S_SAME_ITEM_SCORE_RELS.put("TSRYLX", "1000");
        C_S_SAME_ITEM_SCORE_RELS.put("CBD", "1000");
        C_S_SAME_ITEM_SCORE_RELS.put("QTZD1", "2000");
        C_S_SAME_ITEM_SCORE_RELS.put("QTZD2", "2000");
        C_S_SAME_ITEM_SCORE_RELS.put("QTZD3", "2000");
        C_S_SAME_ITEM_SCORE_RELS.put("QTZD4", "2000");
        C_S_SAME_ITEM_SCORE_RELS.put("QTZD5", "2000");
        C_S_SAME_ITEM_SCORE_RELS.put("QTZD6", "2000");
        C_S_SAME_ITEM_SCORE_RELS.put("QTZD7", "2000");
        C_S_SAME_ITEM_SCORE_RELS.put("QTZD8", "2000");
        C_S_SAME_ITEM_SCORE_RELS.put("QTZD9", "2000");
        C_S_SAME_ITEM_SCORE_RELS.put("QTZD10", "2000");
        C_S_SAME_ITEM_SCORE_RELS.put("JBDM1", "2100");
        C_S_SAME_ITEM_SCORE_RELS.put("JBDM2", "2100");
        C_S_SAME_ITEM_SCORE_RELS.put("JBDM3", "2100");
        C_S_SAME_ITEM_SCORE_RELS.put("JBDM4", "2100");
        C_S_SAME_ITEM_SCORE_RELS.put("JBDM5", "2100");
        C_S_SAME_ITEM_SCORE_RELS.put("JBDM6", "2100");
        C_S_SAME_ITEM_SCORE_RELS.put("JBDM7", "2100");
        C_S_SAME_ITEM_SCORE_RELS.put("JBDM8", "2100");
        C_S_SAME_ITEM_SCORE_RELS.put("JBDM9", "2100");
        C_S_SAME_ITEM_SCORE_RELS.put("JBDM10", "2100");
        C_S_SAME_ITEM_SCORE_RELS.put("SSJCZMC1", "3000");
        C_S_SAME_ITEM_SCORE_RELS.put("SSJCZMC2", "3000");
        C_S_SAME_ITEM_SCORE_RELS.put("SSJCZMC3", "3000");
        C_S_SAME_ITEM_SCORE_RELS.put("SSJCZMC4", "3000");
        C_S_SAME_ITEM_SCORE_RELS.put("SSJCZMC5", "3000");
        C_S_SAME_ITEM_SCORE_RELS.put("SSJCZMC6", "3000");
        C_S_SAME_ITEM_SCORE_RELS.put("SSJCZMC7", "3000");
        C_S_SAME_ITEM_SCORE_RELS.put("SSJCZMC8", "3000");
        C_S_SAME_ITEM_SCORE_RELS.put("SSJCZMC9", "3000");
        C_S_SAME_ITEM_SCORE_RELS.put("SSJCZBM1", "3100");
        C_S_SAME_ITEM_SCORE_RELS.put("SSJCZBM2", "3100");
        C_S_SAME_ITEM_SCORE_RELS.put("SSJCZBM3", "3100");
        C_S_SAME_ITEM_SCORE_RELS.put("SSJCZBM4", "3100");
        C_S_SAME_ITEM_SCORE_RELS.put("SSJCZBM5", "3100");
        C_S_SAME_ITEM_SCORE_RELS.put("SSJCZBM6", "3100");
        C_S_SAME_ITEM_SCORE_RELS.put("SSJCZBM7", "3100");
        C_S_SAME_ITEM_SCORE_RELS.put("SSJCZBM8", "3100");
        C_S_SAME_ITEM_SCORE_RELS.put("SSJCZBM9", "3100");
        C_S_SAME_ITEM_SCORE_RELS.put("SSJCZRQ1", "3200");
        C_S_SAME_ITEM_SCORE_RELS.put("SSJCZRQ2", "3200");
        C_S_SAME_ITEM_SCORE_RELS.put("SSJCZRQ3", "3200");
        C_S_SAME_ITEM_SCORE_RELS.put("SSJCZRQ4", "3200");
        C_S_SAME_ITEM_SCORE_RELS.put("SSJCZRQ5", "3200");
        C_S_SAME_ITEM_SCORE_RELS.put("SSJCZRQ6", "3200");
        C_S_SAME_ITEM_SCORE_RELS.put("SSJCZRQ7", "3200");
        C_S_SAME_ITEM_SCORE_RELS.put("SSJCZRQ8", "3200");
        C_S_SAME_ITEM_SCORE_RELS.put("SSJCZRQ9", "3200");
        C_S_SAME_ITEM_SCORE_RELS.put("SZ", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("SZYSDM", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("MZYS", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("MZYSDM", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("SZ1", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("MZYSDM1", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("MZYS1", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("MZYSDM1", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("SSJCZDMJS", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("HXJSY_TS", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("HXJSY_XS", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("HXJSY_FZ", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("RYQ_T", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("RYQ_XS", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("RYQ_F", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("RYH_T", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("RYH_XS", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("RYH_F", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("ICU_BFLX1", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("ICU_JRSJ1", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("ICU_ZCSJ1", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("ICU_HJXS1", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("ICU_BFLX2", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("ICU_JRSJ2", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("ICU_ZCSJ2", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("ICU_HJXS2", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("ICU_BFLX3", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("ICU_JRSJ3", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("ICU_ZCSJ3", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("ICU_HJXS3", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("SXPZ", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("SXL", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("SXLDW", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("TJHLTS", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("YJHLTS", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("EJHLTS", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("SJHLTS", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("YZZY_JGMC", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("YZZY_JGDM", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("SFZZYJH", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("MD", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("ZZYSXM", "4000");
        C_S_SAME_ITEM_SCORE_RELS.put("ZZYSDM", "4000");
    }

    // 相同项目且有总分的 有剩余分数要求的 ，类型与总分的关系
    public static volatile Map<String, BigDecimal> C_S_SAME_ITEM_TOTAL_RELS = new HashMap<>();

    static {
        C_S_SAME_ITEM_TOTAL_RELS.put("1000", new BigDecimal(4));
        C_S_SAME_ITEM_TOTAL_RELS.put("2000", new BigDecimal(4));
        C_S_SAME_ITEM_TOTAL_RELS.put("2100", new BigDecimal(4));
        C_S_SAME_ITEM_TOTAL_RELS.put("3000", new BigDecimal(2));
        C_S_SAME_ITEM_TOTAL_RELS.put("3100", new BigDecimal(2));
        C_S_SAME_ITEM_TOTAL_RELS.put("3200", new BigDecimal(2));
        C_S_SAME_ITEM_TOTAL_RELS.put("4000", new BigDecimal(18));
    }

    // 相同项目且有总分的 有剩余分数要求的，类型与剩余分数的关系
    public static volatile Map<String, BigDecimal> C_S_SAME_ITEM_SURPLUS_RELS = new HashMap<>();

    static {
        C_S_SAME_ITEM_SURPLUS_RELS.put("1000", new BigDecimal(0));
        C_S_SAME_ITEM_SURPLUS_RELS.put("2000", new BigDecimal(0));
        C_S_SAME_ITEM_SURPLUS_RELS.put("2100", new BigDecimal(0));
        C_S_SAME_ITEM_SURPLUS_RELS.put("3000", new BigDecimal(0));
        C_S_SAME_ITEM_SURPLUS_RELS.put("3100", new BigDecimal(0));
        C_S_SAME_ITEM_SURPLUS_RELS.put("3200", new BigDecimal(0));
        C_S_SAME_ITEM_SURPLUS_RELS.put("4000", new BigDecimal(3));
    }

    // 检查项目+权重类别 和 总分数的关系配置 ， key是检查项目+_+权重类别 ,value 是总分
    public static volatile Map<String, BigDecimal> C_S_CTLG_SCORE_RELS = new HashMap<>();

    static {
        C_S_CTLG_SCORE_RELS.put("1_1000", new BigDecimal(8));
        C_S_CTLG_SCORE_RELS.put("1_2000", new BigDecimal(3));
        C_S_CTLG_SCORE_RELS.put("1_3000", new BigDecimal(3));
        C_S_CTLG_SCORE_RELS.put("1_4000", new BigDecimal(4));
        C_S_CTLG_SCORE_RELS.put("2_1000", new BigDecimal(4));
        C_S_CTLG_SCORE_RELS.put("3_1000", new BigDecimal(30));
        C_S_CTLG_SCORE_RELS.put("3_2000", new BigDecimal(20));
        C_S_CTLG_SCORE_RELS.put("3_3000", new BigDecimal(4));
        C_S_CTLG_SCORE_RELS.put("3_4000", new BigDecimal(18));
        C_S_CTLG_SCORE_RELS.put("4_1000", new BigDecimal(4));
        C_S_CTLG_SCORE_RELS.put("4_2000", new BigDecimal(2));
    }

    /**
     * 审核用类型
     */
    //数字
    public static final String VERIF_COLUMN_TYPE_NUMBER = "A000";
    //小数
    public static final String VERIF_COLUMN_TYPE_DOUBLE = "A100";
    //字符串
    public static final String VERIF_COLUMN_TYPE_STRING = "C000";
    //日期
    public static final String VERIF_COLUMN_TYPE_DATE = "B000";
    /**
     * 审核配置用关系
     */
    public static final String RELATION_HIGH = "大于";
    public static final String RELATION_HIGNEQ = "大于等于";
    public static final String RELATION_LOWEQ = "小于等于";
    public static final String RELATION_LOW = "小于";
    public static final String RELATION_EQ = "等于";
    public static final String RELATION_NOT_EQ = "不等于";
    public static final String RELATION_STRING_CONTAIN = "字符串包含";
    public static final String RELATION_STRING_NOT_CONTAIN = "字符串不包含";
    public static final String RELATION_IN = "包含";
    public static final String RELATION_NOT_IN = "不包含";
    public static final String RELATION_RANGE = "在某范围";
    public static final String RELATION_NOT_RANGE = "不在某范围";
    public static final String RELATION_TYPE_IS = "为某类型";
    public static final String RELATION_TYPE_NOT_IS = "不为某类型";
    public static final String RELATION_EXCLUDE = "特殊处理";


    public static volatile Map<String, String> AUDIT_RELATION = new HashMap<>();

    static {
        //A等于 不等于 大于 小于 等
        //A类单位判断关系
        AUDIT_RELATION.put("A000", RELATION_EQ);
        AUDIT_RELATION.put("A100", RELATION_NOT_EQ);
        AUDIT_RELATION.put("A200", RELATION_HIGH);
        AUDIT_RELATION.put("A300", RELATION_HIGNEQ);
        AUDIT_RELATION.put("A400", RELATION_LOW);
        AUDIT_RELATION.put("A500", RELATION_LOWEQ);
        AUDIT_RELATION.put("A600", RELATION_STRING_CONTAIN);
        AUDIT_RELATION.put("A700", RELATION_STRING_NOT_CONTAIN);
        AUDIT_RELATION.put("A800", "首字母相等");
        //A800 A900 包含 不包含(类似枚举，值通过","分割，范围通过"-"分割)
        //B类双位判断关系(第一位是 1 是指两个指的相减计算，2 两个比较的关系)
        AUDIT_RELATION.put("B100", RELATION_EQ);
        AUDIT_RELATION.put("B110", RELATION_NOT_EQ);
        AUDIT_RELATION.put("B120", RELATION_HIGH);
        AUDIT_RELATION.put("B130", RELATION_HIGNEQ);
        AUDIT_RELATION.put("B140", RELATION_LOW);
        AUDIT_RELATION.put("B150", RELATION_LOWEQ);
        //在值域中 不在值域中
        //主要编码
        AUDIT_RELATION.put("C000", RELATION_RANGE);
        AUDIT_RELATION.put("C100", RELATION_NOT_RANGE);
//        //其他编码
//        AUDIT_RELATION.put("C010", RELATION_RANGE);
//        AUDIT_RELATION.put("C110", RELATION_NOT_RANGE);
//        //所有编码
//        AUDIT_RELATION.put("C020", RELATION_RANGE);
//        AUDIT_RELATION.put("C120", RELATION_NOT_RANGE);

        //D 为某类型
        AUDIT_RELATION.put("D000", RELATION_TYPE_IS);
        AUDIT_RELATION.put("D100", RELATION_TYPE_NOT_IS);
        //特殊类型
        AUDIT_RELATION.put("E000", RELATION_EXCLUDE);

    }

    // 医保v2.0诊断编码 类型
    public static final String CODE_TYPE_1000 = "1000";
    // 医保v2.0诊断编码-灰码 类型
    public static final String CODE_TYPE_2000 = "2000";
    // 医保v2.0主诊断字典 类型
    public static final String CODE_TYPE_3000 = "3000";
    // 医保v2.0新生儿诊断表 类型
    public static final String CODE_TYPE_4000 = "4000";
    // 国家临床版2.0疾病诊断编码（ICD-10） 类型
    public static final String CODE_TYPE_5000 = "5000";
    // 非主要诊断编码 类型
    public static final String CODE_TYPE_8000 = "8000";
    // 医保v2.0诊断编码-病理形态学编码 类型
    public static final String CODE_TYPE_9000 = "9000";

    // 地址类型编码  现住址 attr_nbr = 201010150
    public static final String ADDRESS_TYPE_1000 = "1000";
    // 地址类型编码  户籍地址 attr_nbr = 201010150
    public static final String ADDRESS_TYPE_2000 = "2000";
    // 地址类型编码  出生地址 attr_nbr = 201010150
    public static final String ADDRESS_TYPE_3000 = "3000";
    // 地址类型编码  工作单位地址 attr_nbr = 201010150
    public static final String ADDRESS_TYPE_4000 = "4000";
    // 地址类型编码  联系人地址 attr_nbr = 201010150
    public static final String ADDRESS_TYPE_5000 = "5000";
    // 地址类型编码  联系人2地址 attr_nbr = 201010150
    public static final String ADDRESS_TYPE_5100 = "5100";

    // 医师类型  medrecord_doctor_info 的 DOCTOR_TYPE 枚举值
    public static final String DOCTOR_TYPE_KZR = "KZR";
    // 医师类型  medrecord_doctor_info 的 DOCTOR_TYPE 枚举值
    public static final String DOCTOR_TYPE_ZRYS = "ZRYS";
    // 医师类型  medrecord_doctor_info 的 DOCTOR_TYPE 枚举值
    public static final String DOCTOR_TYPE_ZZYS = "ZZYS";
    // 医师类型  medrecord_doctor_info 的 DOCTOR_TYPE 枚举值
    public static final String DOCTOR_TYPE_ZYYS = "ZYYS";
    // 医师类型 责任护士 medrecord_doctor_info 的 DOCTOR_TYPE 枚举值
    public static final String DOCTOR_TYPE_ZYHS = "ZYHS";
    // 医师类型  medrecord_doctor_info 的 DOCTOR_TYPE 枚举值
    public static final String DOCTOR_TYPE_JXYS = "JXYS";
    // 医师类型  medrecord_doctor_info 的 DOCTOR_TYPE 枚举值
    public static final String DOCTOR_TYPE_SXYS = "SXYS";

    // 质控校验配置数据码值-医保版2.0
    public static final String DATA_VERSION_YB_20 = "1200";
    // 质控校验配置数据码值-临床版3.0
    public static final String DATA_VERSION_LC_20 = "9300";
    //病例是否出院状态码
    public static volatile String IS_DISCHARGE_TRUE = "1000";
    public static volatile String IS_DISCHARGE_TRUE_NAME = "已出院";
    public static volatile String IS_DISCHARGE_FALSE = "2000";
    public static volatile String IS_DISCHARGE_FALSE_NAME = "未出院";
    //是否有违规项目
    public static volatile String IS_ILLEGAL_TRUE = "1000";
    public static volatile String IS_ILLEGAL_TRUE_NAME = "有违规";
    public static volatile String IS_ILLEGAL_FALSE = "2000";
    public static volatile String IS_ILLEGAL_FALSE_NAME = "无违规";

    //定义审核配置数据中查询范围
    public static volatile String AUDIT_RANGE_OTHER_DIAG = "otherDiag";
    public static volatile String AUDIT_RANGE_ALL_DIAG = "allDiag";
    public static volatile String AUDIT_RANGE_OTHER_OPER = "otherOper";
    public static volatile String AUDIT_RANGE_ALL_OPER = "allOper";
    public static volatile String AUDIT_RANGE_ALL_FEE_DETAIL = "feeDetail";
    //审核自定义码
    public static volatile String AUDIT_CUSTOM_CODE_E00000 = "E00000";
    public static volatile String AUDIT_CUSTOM_CODE_E10000 = "E10000";
    public static volatile String AUDIT_CUSTOM_CODE_E20000 = "E20000";
    public static volatile String AUDIT_CUSTOM_CODE_E21000 = "E21000";
    public static volatile String AUDIT_CUSTOM_CODE_E22000 = "E22000";
    public static volatile String AUDIT_CUSTOM_CODE_E30000 = "E30000";
    public static volatile String AUDIT_CUSTOM_CODE_E40000 = "E40000";
    public static volatile String AUDIT_CUSTOM_CODE_E41000 = "E41000";
    public static volatile String AUDIT_CUSTOM_CODE_E42000 = "E42000";
    public static volatile String AUDIT_CUSTOM_CODE_E50000 = "E50000";
    public static volatile String AUDIT_CUSTOM_CODE_E60000 = "E60000";
    public static volatile String AUDIT_CUSTOM_CODE_E70000 = "E70000";
    public static volatile String AUDIT_CUSTOM_CODE_E80000 = "E80000";
    //定义一级审核规则类代码
    public static volatile String AUDIT_RULE_FIRST_CODE_1000 = "1000";
    public static volatile String AUDIT_RULE_FIRST_NAME_1000 = "医保政策类";
    public static volatile String AUDIT_RULE_FIRST_CODE_2000 = "2000";
    public static volatile String AUDIT_RULE_FIRST_NAME_2000 = "逻辑类";
    public static volatile String AUDIT_RULE_FIRST_CODE_3000 = "3000";
    public static volatile String AUDIT_RULE_FIRST_NAME_3000 = "异常行为类";
    public static volatile String AUDIT_RULE_FIRST_CODE_4000 = "4000";
    public static volatile String AUDIT_RULE_FIRST_NAME_4000 = "统计类";
    public static volatile String AUDIT_RULE_FIRST_CODE_5000 = "5000";
    public static volatile String AUDIT_RULE_FIRST_NAME_5000 = "临床诊疗类";

    public static volatile List<String> AUDIT_RULE_FIRST_CODES = new ArrayList<>();

    static {
        AUDIT_RULE_FIRST_CODES.add(AUDIT_RULE_FIRST_CODE_1000);
        AUDIT_RULE_FIRST_CODES.add(AUDIT_RULE_FIRST_CODE_2000);
        AUDIT_RULE_FIRST_CODES.add(AUDIT_RULE_FIRST_CODE_3000);
        AUDIT_RULE_FIRST_CODES.add(AUDIT_RULE_FIRST_CODE_4000);
        AUDIT_RULE_FIRST_CODES.add(AUDIT_RULE_FIRST_CODE_5000);
    }

    //定义二级审核规则类代码
    public static volatile String AUDIT_RULE_SECOND_CODE_1100 = "1100";
    public static volatile String AUDIT_RULE_SECOND_NAME_1100 = "国家政策类";
    public static volatile String AUDIT_RULE_SECOND_CODE_1200 = "1200";
    public static volatile String AUDIT_RULE_SECOND_NAME_1200 = "统筹区政策类";
    public static volatile String AUDIT_RULE_SECOND_CODE_2100 = "2100";
    public static volatile String AUDIT_RULE_SECOND_NAME_2100 = "病案数据校验类";
    public static volatile String AUDIT_RULE_SECOND_CODE_2200 = "2200";
    public static volatile String AUDIT_RULE_SECOND_NAME_2200 = "医学逻辑类";
    public static volatile String AUDIT_RULE_SECOND_CODE_3100 = "3100";
    public static volatile String AUDIT_RULE_SECOND_NAME_3100 = "门诊异常行为类";
    public static volatile String AUDIT_RULE_SECOND_CODE_3200 = "3200";
    public static volatile String AUDIT_RULE_SECOND_NAME_3200 = "住院异常行为类";
    public static volatile String AUDIT_RULE_SECOND_CODE_4100 = "4100";
    public static volatile String AUDIT_RULE_SECOND_NAME_4100 = "飞检统计指标类";
    public static volatile String AUDIT_RULE_SECOND_CODE_4200 = "4200";
    public static volatile String AUDIT_RULE_SECOND_NAME_4200 = "DRG绩效类";
    public static volatile String AUDIT_RULE_SECOND_CODE_4300 = "4300";
    public static volatile String AUDIT_RULE_SECOND_NAME_4300 = "DRG绩效类";
    public static volatile String AUDIT_RULE_SECOND_CODE_5100 = "5100";
    public static volatile String AUDIT_RULE_SECOND_NAME_5100 = "检查类";
    public static volatile String AUDIT_RULE_SECOND_CODE_5200 = "5200";
    public static volatile String AUDIT_RULE_SECOND_NAME_5200 = "治疗类";
    public static volatile String AUDIT_RULE_SECOND_CODE_5300 = "5300";
    public static volatile String AUDIT_RULE_SECOND_NAME_5300 = "药物类";
    public static volatile String AUDIT_RULE_SECOND_CODE_5400 = "5400";
    public static volatile String AUDIT_RULE_SECOND_NAME_5400 = "收费类";

    public static volatile List<String> AUDIT_RULE_SECOND_CODES = new ArrayList<>();

    static {
        AUDIT_RULE_SECOND_CODES.add(AUDIT_RULE_SECOND_CODE_1100);
        AUDIT_RULE_SECOND_CODES.add(AUDIT_RULE_SECOND_CODE_1200);
        AUDIT_RULE_SECOND_CODES.add(AUDIT_RULE_SECOND_CODE_2100);
        AUDIT_RULE_SECOND_CODES.add(AUDIT_RULE_SECOND_CODE_2200);
        AUDIT_RULE_SECOND_CODES.add(AUDIT_RULE_SECOND_CODE_3100);
        AUDIT_RULE_SECOND_CODES.add(AUDIT_RULE_SECOND_CODE_3200);
        AUDIT_RULE_SECOND_CODES.add(AUDIT_RULE_SECOND_CODE_4100);
        AUDIT_RULE_SECOND_CODES.add(AUDIT_RULE_SECOND_CODE_4200);
        AUDIT_RULE_SECOND_CODES.add(AUDIT_RULE_SECOND_CODE_4300);
        AUDIT_RULE_SECOND_CODES.add(AUDIT_RULE_SECOND_CODE_5100);
        AUDIT_RULE_SECOND_CODES.add(AUDIT_RULE_SECOND_CODE_5200);
        AUDIT_RULE_SECOND_CODES.add(AUDIT_RULE_SECOND_CODE_5300);
        AUDIT_RULE_SECOND_CODES.add(AUDIT_RULE_SECOND_CODE_5400);
    }

    public static volatile Map<String, String> KC22_LISTFEE_PYTYPE_REL = new HashMap<>();

    static {
        KC22_LISTFEE_PYTYPE_REL.put("1", "11");
        KC22_LISTFEE_PYTYPE_REL.put("2", "12");
        KC22_LISTFEE_PYTYPE_REL.put("3", "13");
        KC22_LISTFEE_PYTYPE_REL.put("4", "14");
    }

    public static volatile Map<String, String> KC22_LISTFEE_FEETYPE_REL = new HashMap<>();

    static {
        KC22_LISTFEE_FEETYPE_REL.put("001", LIST_FEE_FEETYPE_37);
        KC22_LISTFEE_FEETYPE_REL.put("002", LIST_FEE_FEETYPE_39);
        KC22_LISTFEE_FEETYPE_REL.put("003", LIST_FEE_FEETYPE_38);
        KC22_LISTFEE_FEETYPE_REL.put("004", LIST_FEE_FEETYPE_KC22004);
        KC22_LISTFEE_FEETYPE_REL.put("005", LIST_FEE_FEETYPE_KC22005);
        KC22_LISTFEE_FEETYPE_REL.put("006", LIST_FEE_FEETYPE_34);
        KC22_LISTFEE_FEETYPE_REL.put("007", LIST_FEE_FEETYPE_KC22007);
        KC22_LISTFEE_FEETYPE_REL.put("008", LIST_FEE_FEETYPE_KC22008);
        KC22_LISTFEE_FEETYPE_REL.put("009", LIST_FEE_FEETYPE_KC22009);
        KC22_LISTFEE_FEETYPE_REL.put("010", LIST_FEE_FEETYPE_57);
        KC22_LISTFEE_FEETYPE_REL.put("011", LIST_FEE_FEETYPE_KC22011);
        KC22_LISTFEE_FEETYPE_REL.put("012", LIST_FEE_FEETYPE_KC22012);
        KC22_LISTFEE_FEETYPE_REL.put("013", LIST_FEE_FEETYPE_KC22013);
        KC22_LISTFEE_FEETYPE_REL.put("014", LIST_FEE_FEETYPE_45);
        KC22_LISTFEE_FEETYPE_REL.put("015", LIST_FEE_FEETYPE_46);
        KC22_LISTFEE_FEETYPE_REL.put("016", LIST_FEE_FEETYPE_59);
        KC22_LISTFEE_FEETYPE_REL.put("017", LIST_FEE_FEETYPE_KC22017);
        KC22_LISTFEE_FEETYPE_REL.put("018", LIST_FEE_FEETYPE_KC22018);
        KC22_LISTFEE_FEETYPE_REL.put("019", LIST_FEE_FEETYPE_KC22019);
        KC22_LISTFEE_FEETYPE_REL.put("020", LIST_FEE_FEETYPE_KC22020);
        KC22_LISTFEE_FEETYPE_REL.put("021", LIST_FEE_FEETYPE_KC22021);
        KC22_LISTFEE_FEETYPE_REL.put("022", LIST_FEE_FEETYPE_KC22022);
        KC22_LISTFEE_FEETYPE_REL.put("023", LIST_FEE_FEETYPE_KC22023);
        KC22_LISTFEE_FEETYPE_REL.put("024", LIST_FEE_FEETYPE_KC22024);
        KC22_LISTFEE_FEETYPE_REL.put("025", LIST_FEE_FEETYPE_KC22025);
        KC22_LISTFEE_FEETYPE_REL.put("026", LIST_FEE_FEETYPE_KC22026);
        KC22_LISTFEE_FEETYPE_REL.put("027", LIST_FEE_FEETYPE_KC22027);
        KC22_LISTFEE_FEETYPE_REL.put("028", LIST_FEE_FEETYPE_KC22028);
        KC22_LISTFEE_FEETYPE_REL.put("029", LIST_FEE_FEETYPE_KC22029);
        KC22_LISTFEE_FEETYPE_REL.put("030", LIST_FEE_FEETYPE_KC22030);
        KC22_LISTFEE_FEETYPE_REL.put("031", LIST_FEE_FEETYPE_KC22031);
        KC22_LISTFEE_FEETYPE_REL.put("032", LIST_FEE_FEETYPE_KC22032);
        KC22_LISTFEE_FEETYPE_REL.put("033", LIST_FEE_FEETYPE_KC22033);
        KC22_LISTFEE_FEETYPE_REL.put("034", LIST_FEE_FEETYPE_KC22034);
        KC22_LISTFEE_FEETYPE_REL.put("035", LIST_FEE_FEETYPE_KC22035);
        KC22_LISTFEE_FEETYPE_REL.put("036", LIST_FEE_FEETYPE_KC22036);
        KC22_LISTFEE_FEETYPE_REL.put("037", LIST_FEE_FEETYPE_KC22037);
        KC22_LISTFEE_FEETYPE_REL.put("038", LIST_FEE_FEETYPE_KC22038);
        KC22_LISTFEE_FEETYPE_REL.put("040", LIST_FEE_FEETYPE_KC22040);
        KC22_LISTFEE_FEETYPE_REL.put("099", LIST_FEE_FEETYPE_24);
    }

    public static volatile Map<String, String> KC24_HOME_PAGE_SETTCODE_REL = new HashMap<>();

    static {
        KC24_HOME_PAGE_SETTCODE_REL.put("10", "10");
        KC24_HOME_PAGE_SETTCODE_REL.put("20", "20");
        KC24_HOME_PAGE_SETTCODE_REL.put("30", "30");
        KC24_HOME_PAGE_SETTCODE_REL.put("41", "41");
        KC24_HOME_PAGE_SETTCODE_REL.put("42", "42");
        KC24_HOME_PAGE_SETTCODE_REL.put("50", "50");
        KC24_HOME_PAGE_SETTCODE_REL.put("60", "60");
        KC24_HOME_PAGE_SETTCODE_REL.put("90", "90");
    }

    public static volatile Map<String, String> KC24_INSURANCE_CODE_NAME_REL = new HashMap<>();

    static {
        KC24_INSURANCE_CODE_NAME_REL.put("310", "职工基本医保");
        KC24_INSURANCE_CODE_NAME_REL.put("320", "公务员医疗补助");
        KC24_INSURANCE_CODE_NAME_REL.put("330", "大额医疗费用补助");
        KC24_INSURANCE_CODE_NAME_REL.put("340", "离休人员医疗保障");
        KC24_INSURANCE_CODE_NAME_REL.put("350", "一至六级残疾军人医疗补助");
        KC24_INSURANCE_CODE_NAME_REL.put("360", "老红军医疗保障");
        KC24_INSURANCE_CODE_NAME_REL.put("370", "企业补充医疗保险");
        KC24_INSURANCE_CODE_NAME_REL.put("380", "新型农村合作医疗");
        KC24_INSURANCE_CODE_NAME_REL.put("390", "城乡居民基本医疗保险");
        KC24_INSURANCE_CODE_NAME_REL.put("391", "城镇居民基本医疗保险");
        KC24_INSURANCE_CODE_NAME_REL.put("410", "工伤保险");
        KC24_INSURANCE_CODE_NAME_REL.put("510", "生育保险");
        KC24_INSURANCE_CODE_NAME_REL.put("611", "城乡医疗救助");
        KC24_INSURANCE_CODE_NAME_REL.put("612", "优抚对象医疗补助");
    }

    /**
     * 质控校验的配置数据是否走缓存
     */
    public static volatile Boolean VERIF_CONFIG_USE_CACHE_SWITCH = new Boolean(true);
    /**
     * DRG分组是否开启歧义
     */
    public static volatile Boolean GROUP_DRG_QY_SWITCH = new Boolean(true);
    /**
     * 医保反馈数据部分判断分组是否一致
     */
    public static final String MEDICALFEEDBACK_SAME = "1000";
    public static final String MEDICALFEEDBACK_NOTSAME = "2000";
    /**
     * 质控违规问题类型
     */
    public static final String MEDICALHOMEPAGE_CODE_PROBLEM = "code";
    public static final String MEDICALHOMEPAGE_UNCODE_PROBLEM = "unCode";
    public static final String MEDICALHOMEPAGE_ILLEGAL_PROBLEM = "illegal";
    public static final String MEDICALHOMEPAGE_NOT_PROBLEM = "not";

    /**
     * 多维分析报表 筛选项定义
     */

    public static final String REPORT_CODE_TYPE_MOM_PRE = "9";
    public static final String REPORT_CODE_TYPE_YOY_PRE = "5";
    public static final String REPORT_CODE_TYPE_PROPORTION = "3";
    public static final String REPORT_CODE_TYPE_MYSELF = "1";

    public static final String REPORT_CODE_100 = "100";
    public static final String REPORT_CODE_101 = "101";
    public static final String REPORT_CODE_102 = "102";
    public static final String REPORT_CODE_103 = "103";
    public static final String REPORT_CODE_104 = "104";
    public static final String REPORT_CODE_105 = "105";
    public static final String REPORT_CODE_106 = "106";
    public static final String REPORT_CODE_107 = "107";
    public static final String REPORT_CODE_108 = "108";
    public static final String REPORT_CODE_109 = "109";
    public static final String REPORT_CODE_201 = "201";
    public static final String REPORT_CODE_202 = "202";
    public static final String REPORT_CODE_203 = "203";
    public static final String REPORT_CODE_204 = "204";
    public static final String REPORT_CODE_301 = "301";
    public static final String REPORT_CODE_302 = "302";
    public static final String REPORT_CODE_303 = "303";
    public static final String REPORT_CODE_304 = "304";
    public static final String REPORT_CODE_305 = "305";
    public static final String REPORT_CODE_306 = "306";
    public static final String REPORT_CODE_401 = "401";
    public static final String REPORT_CODE_402 = "402";
    public static final String REPORT_CODE_403 = "403";
    public static final String REPORT_CODE_404 = "404";
    public static final String REPORT_CODE_405 = "405";
    public static final String REPORT_CODE_406 = "406";
    public static final String REPORT_CODE_407 = "407";
    public static final String REPORT_CODE_501 = "501";
    public static final String REPORT_CODE_502 = "502";
    public static final String REPORT_CODE_503 = "503";
    public static final String REPORT_CODE_504 = "504";
    public static final String REPORT_CODE_505 = "505";
    public static final String REPORT_CODE_506 = "506";
    public static final String REPORT_CODE_507 = "507";
    public static final String REPORT_CODE_508 = "508";
    public static final String REPORT_CODE_509 = "509";

    public static volatile Map<String, String> REPORT_CODE_LIST_MAP = new HashMap<>();

    static {
        REPORT_CODE_LIST_MAP.put(REPORT_CODE_100, "费用极高");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_101, "费用正常");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_102, "费用极低");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_103, "超长住院");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_104, "QY组");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_105, "00组");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_106, "无分组结果");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_107, "新技术");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_108, "按项目据实支付");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_109, "未知结果");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_201, "标准RW");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_202, "结算RW");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_203, "支付标注");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_204, "结算标准");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_301, "住院总费用");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_302, "例均住院费用");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_303, "原统筹支付总费用");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_304, "模拟统筹基金收入");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_305, "模拟统筹基金收入变化");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_306, "例均模拟统筹基金收入变化");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_401, "平均住院日总和");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_402, "例均平均住院日");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_403, "总标准RW");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_404, "总结算RW");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_405, "CMI");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_406, "费用消耗指数");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_407, "时间消耗指数");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_501, "出院病例数");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_502, "医保病例总数");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_503, "入组病例数");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_504, "未入组病例数");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_505, "入组率");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_506, "无分组结果病例数");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_507, "病种（组）数");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_508, "低风险组死亡率");

        REPORT_CODE_LIST_MAP.put(REPORT_CODE_509, "排除组病例数");
    }
    public static volatile Map<String, String> REPORT_CODE_PARAM_MAP = new HashMap<>();
    static {

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_100, "highCaseNum");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_101, "normalCaseNum");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_102, "lowCaseNum");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_103, "longCaseNum");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_104, "qyCaseNum");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_105, "_00CaseNum");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_106, "emptyNum");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_107, "innovateCaseNum");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_108, "actualCaseNum");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_109, "problemCaseNum");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_201, "levelRw");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_202, "settleRw");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_203, "payLevel");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_204, "settleLevel");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_301, "totalAmount");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_302, "hosExpensesAv");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_303, "oldPoolOfIncome");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_304, "groupPlanAsWholeAmount");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_305, "poolOfIncomeChange");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_306, "poolOfIncomeChangeAv");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_401, "hospActDayAv");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_402, "hospDayAv");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_403, "levelRwTotal");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_404, "settleRwTotal");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_405, "CMIIndex");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_406, "feeCostIndex");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_407, "timeCostIndex");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_501, "disChargeNum");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_502, "medicalNum");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_503, "inGroupNum");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_504, "notIntoGroupNum");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_505, "enrollmentRate");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_506, "emptyCaseNum");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_507, "diseaseNum");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_508, "lowCaseGroupDeathRate");

        REPORT_CODE_PARAM_MAP.put(REPORT_CODE_509, "excludeNum");
    }

    // 同步数据接口历史数据处理标识码值 1000 直接删除
    public static final String HIS_FLAG_1000 = "1000";
    // 同步数据接口历史数据处理标识码值 2000 转历史表
    public static final String HIS_FLAG_2000 = "2000";
}
