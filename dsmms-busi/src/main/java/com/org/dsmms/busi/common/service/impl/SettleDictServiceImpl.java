package com.org.dsmms.busi.common.service.impl;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.common.domain.SettleDict;
import com.org.dsmms.busi.common.mapper.SettleDictMapper;
import com.org.dsmms.busi.common.service.ISettleDictService;
import com.org.dsmms.busi.common.service.ISettleRatioDictService;
import com.org.dsmms.busi.common.vo.exc.SettleDictExc;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.CalcJexl3Utils;
import com.org.dsmms.common.utils.ListUtil;
import com.org.dsmms.common.utils.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 结算方式Service业务层处理
 *
 * @author Captain
 * @date 2022-11-20
 */
@Service
public class SettleDictServiceImpl implements ISettleDictService {
    @Resource
    private SettleDictMapper settleDictMapper;

    @Resource
    private ISettleRatioDictService settleRatioDictService;
    @Autowired
    private ISettleDictService settleDictService;

    /**
     * 查询结算方式
     *
     * @param settleDictId 结算方式主键
     * @return 结算方式
     */
    @Override
    public SettleDict selectSettleDictBySettleDictId(Long settleDictId) {
        return settleDictMapper.selectSettleDictBySettleDictId(settleDictId);
    }

    /**
     * 查询结算方式列表
     *
     * @param settleDict 结算方式
     * @return 结算方式
     */
    @Override
    public List<SettleDict> selectSettleDictList(SettleDict settleDict) {
        List<SettleDict> settleDicts = settleDictMapper.selectSettleDictList(settleDict);
        List<SettleDict> newSettleDicts = settleDicts.stream().map(settleDict1 -> {
            //rw
            if (settleDict1.getRwSettleFormula() != null) {
                String rwSettleFormula = settleDict1.getRwSettleFormula();
                settleDict1.setRwSettleFormula(settleDict1.getRwSettleFormula().replace(",", ""));
                String[] rwStrings = rwSettleFormula.split(",");
                settleDict1.setRwList(Arrays.asList(rwStrings));
            }
            //st
            if (settleDict1.getStSettleFormula() != null) {
                String stSettleFormula = settleDict1.getStSettleFormula();
                settleDict1.setStSettleFormula(settleDict1.getStSettleFormula().replace(",", ""));
                String[] stStrings = stSettleFormula.split(",");
                settleDict1.setStList(Arrays.asList(stStrings));
            }
            return settleDict1;
        }).collect(Collectors.toList());
        return newSettleDicts;
    }

    /**
     * 新增结算方式
     *
     * @param settleDict 结算方式
     * @return 结果
     */
    @Override
    @Transactional
    public int insertSettleDict(SettleDict settleDict) {
        String rw = StringUtils.join(settleDict.getRwList());
        String rwReplace1 = rw.replace("[", "");
        String rwReplace2 = rwReplace1.replace("]", "");
        settleDict.setRwSettleFormula(rwReplace2);
        if (!"-".equals(rwReplace2)) {
            this.checkFormulaUpdateUse(rwReplace2, "rw", settleDict.getSettleCode(), "");
        }//结算标准公式
        String st = StringUtils.join(settleDict.getStList());
        String stReplace1 = st.replace("[", "");
        String stReplace2 = stReplace1.replace("]", "");
        settleDict.setStSettleFormula(stReplace2);
        if (!"-".equals(stReplace2)) {
            this.checkFormulaUpdateUse(stReplace2, "st", settleDict.getSettleCode(), "");
        }
        settleDictMapper.insertSettleDict(settleDict);
        return 0;
    }

    /**
     * 修改结算方式
     *
     * @param settleDict 结算方式
     * @return 结果
     */
    @Override
    @Transactional
    public int updateSettleDict(SettleDict settleDict) {
        //rw结算公式
        List<String> rwList = settleDict.getRwList();
        if (ListUtil.isListEmpty(rwList)) {
            rwList.add("-");
        }
        String rw = StringUtils.join(rwList);

        String rwReplace1 = rw.replace("[", "");
        String rwReplace2 = rwReplace1.replace("]", "");
        settleDict.setRwSettleFormula(rwReplace2);
        if (StringUtils.isEmpty(rwReplace2)) {
            settleDict.setRwSettleFormula("-");
        }
        if (!"-".equals(rwReplace2)) {
            this.checkFormulaUpdateUse(rwReplace2, "rw", settleDict.getSettleCode(), "");
        }
        //结算标准公式
        List<String> stList = settleDict.getStList();
        if (ListUtil.isListEmpty(stList)) {
            stList.add("-");
        }
        String st = StringUtils.join(stList);
        String stReplace1 = st.replace("[", "");
        String stReplace2 = stReplace1.replace("]", "");
        settleDict.setStSettleFormula(stReplace2);
        if (StringUtils.isEmpty(stReplace2)) {
            settleDict.setStSettleFormula("-");
        }
        if (!"-".equals(stReplace2)) {
            this.checkFormulaUpdateUse(stReplace2, "st", settleDict.getSettleCode(), "");
        }
        settleDictMapper.updateSettleDict(settleDict);
        return 0;
    }

    //修改添加结算方式使用
    private void checkFormulaUpdateUse(String formula, String formulaType, String settleCode, String settleType) {
        Map<String, String> rwMap = validFormula(formula, formulaType, settleCode, "");
        String validResult = rwMap.get("validResult");
        if (!"Y".equalsIgnoreCase(validResult)) {
            //公式校验失败。返回0
            throw new RuntimeException(formula + rwMap.get("validMsg"));
        }
    }


    /**
     * 批量删除结算方式
     *
     * @param settleDictIds 需要删除的结算方式主键
     * @return 结果
     */
    @Override
    public int deleteSettleDictBySettleDictIds(String settleDictIds) {
        return settleDictMapper.deleteSettleDictBySettleDictIds(Convert.toStrArray(settleDictIds));
    }

    /**
     * 删除结算方式信息
     *
     * @param settleDictId 结算方式主键
     * @return 结果
     */
    @Override
    public int deleteSettleDictBySettleDictId(Long settleDictId) {
        return settleDictMapper.deleteSettleDictBySettleDictId(settleDictId);
    }

    @Override
    public int updateSettleStatus(Long settleDictId, Integer settleStatus) {
        SettleDict settleDict = new SettleDict();
        settleDict.setSettleDictId(settleDictId);
        settleDict.setStatusCd(settleStatus);
        settleDictMapper.updateSettleDictStatus(settleDict);
        return 0;
    }

    @Override
    public BigDecimal getSettleScore(Map<String, String> param) {
        BigDecimal itemAllFee = getNumberForStr(param.get("itemAllFee"));
        BigDecimal payLevel = getNumberForStr(param.get("payLevel"));
        BigDecimal DIPDiseaseScore = getNumberForStr(param.get("DIPDiseaseScore"));
        BigDecimal DRGDiseaseWeight = getNumberForStr(param.get("DRGDiseaseWeight"));
        BigDecimal DRGDiseaseScore = getNumberForStr(param.get("DRGDiseaseScore"));
        BigDecimal settleRatio = getNumberForStr(param.get("settleRatio"));
        BigDecimal differCoefficient = getNumberForStr(param.get("differCoefficient"));
        Map<String, BigDecimal> valueMap = new HashMap<>();
        valueMap.put("itemAllFee", itemAllFee);
        valueMap.put("payLevel", payLevel);
        valueMap.put("DIPDiseaseScore", DIPDiseaseScore);
        valueMap.put("DRGDiseaseWeight", DRGDiseaseWeight);
        valueMap.put("DRGDiseaseScore", DRGDiseaseScore);
        valueMap.put("settleRatio", settleRatio);
        valueMap.put("differCoefficient", differCoefficient);
        BigDecimal res = this.calcSettleScore(param, valueMap);
        return res;
    }

    private BigDecimal getNumberForStr(String str) {
        if (StringUtils.isEmpty(str)) {
            return new BigDecimal(0);
        }
        return new BigDecimal(str);
    }

    @Override
    public BigDecimal getSettleScoreForDecimal(Map<String, Object> param) {
        String settleCode = String.valueOf(param.get("settleCode"));
        String settleTypeCode = String.valueOf(param.get("settleTypeCode"));
        String isDefault = String.valueOf(param.get("isDefault"));
        BigDecimal itemAllFee = new BigDecimal(0);
        if (param.containsKey("itemAllFee")) {
            itemAllFee = (BigDecimal) param.get("itemAllFee");
        }
        BigDecimal payLevel = new BigDecimal(0);
        if (param.containsKey("payLevel")) {
            payLevel = (BigDecimal) param.get("payLevel");
        }
        BigDecimal DIPDiseaseScore = new BigDecimal(0);
        if (param.containsKey("DIPDiseaseScore")) {
            DIPDiseaseScore = (BigDecimal) param.get("DIPDiseaseScore");
        }
        BigDecimal DRGDiseaseWeight = new BigDecimal(0);
        if (param.containsKey("DRGDiseaseWeight")) {
            DRGDiseaseWeight = (BigDecimal) param.get("DRGDiseaseWeight");
        }
        BigDecimal DRGDiseaseScore = new BigDecimal(0);
        if (param.containsKey("DRGDiseaseScore")) {
            DRGDiseaseScore = (BigDecimal) param.get("DRGDiseaseScore");
        }
        BigDecimal settleRatio = new BigDecimal(0);
        if (param.containsKey("settleRatio")) {
            settleRatio = (BigDecimal) param.get("settleRatio");
        }
        BigDecimal differCoefficient = new BigDecimal(0);
        if (param.containsKey("differCoefficient")) {
            differCoefficient = (BigDecimal) param.get("differCoefficient");
        }
        Map<String, BigDecimal> valueMap = new HashMap<>();
        valueMap.put("itemAllFee", itemAllFee);
        valueMap.put("payLevel", payLevel);
        valueMap.put("DIPDiseaseScore", DIPDiseaseScore);
        valueMap.put("DRGDiseaseWeight", DRGDiseaseWeight);
        valueMap.put("DRGDiseaseScore", DRGDiseaseScore);
        valueMap.put("settleRatio", settleRatio);
        valueMap.put("differCoefficient", differCoefficient);
        Map<String, String> codeMap = new HashMap<>();
        codeMap.put("isDefault", isDefault);
        codeMap.put("settleTypeCode", settleTypeCode);
        codeMap.put("settleCode", settleCode);
        BigDecimal res = this.calcSettleScore(codeMap, valueMap);
        return res;
    }

    private BigDecimal calcSettleScore(Map<String, String> codeMap, Map<String, BigDecimal> valueMap) {
        BigDecimal itemAllFee = valueMap.get("itemAllFee");
        BigDecimal payLevel = valueMap.get("payLevel");
        BigDecimal DIPDiseaseScore = valueMap.get("DIPDiseaseScore");
        BigDecimal DRGDiseaseWeight = valueMap.get("DRGDiseaseWeight");
        BigDecimal DRGDiseaseScore = valueMap.get("DRGDiseaseScore");
        BigDecimal settleRatio = valueMap.get("settleRatio");
        BigDecimal differCoefficient = valueMap.get("differCoefficient");
        String isDefault = codeMap.get("isDefault");
        String settleTypeCode = codeMap.get("settleTypeCode");
        String settleCode = codeMap.get("settleCode");
        BigDecimal res = new BigDecimal(0);
        int decimalSize = BusiConstants.DECIMAL_SIZE;
        if ("Y".equalsIgnoreCase(isDefault)) {
            if (BusiConstants.SETTLE_TYPE_CODE_H.equalsIgnoreCase(settleTypeCode)) {
                BigDecimal divide = itemAllFee.divide(payLevel, decimalSize, RoundingMode.HALF_UP);
                if (BusiConstants.SETTLE_CODE_DIPS.equalsIgnoreCase(settleCode)) {
                    res = divide.multiply(DIPDiseaseScore);
                }
                if (BusiConstants.SETTLE_CODE_DRGC.equalsIgnoreCase(settleCode)) {
                    res = divide.multiply(DRGDiseaseScore);
                }
                if (BusiConstants.SETTLE_CODE_DRGW.equalsIgnoreCase(settleCode)) {
                    res = divide.multiply(DRGDiseaseWeight);
                }
            } else if (BusiConstants.SETTLE_TYPE_CODE_M.equalsIgnoreCase(settleTypeCode)) {
                if (BusiConstants.SETTLE_CODE_DIPS.equalsIgnoreCase(settleCode)) {
                    res = DIPDiseaseScore;
                }
                if (BusiConstants.SETTLE_CODE_DRGC.equalsIgnoreCase(settleCode)) {
                    res = DRGDiseaseScore;
                }
                if (BusiConstants.SETTLE_CODE_DRGW.equalsIgnoreCase(settleCode)) {
                    res = DRGDiseaseWeight;
                }
            } else if (BusiConstants.SETTLE_TYPE_CODE_L.equalsIgnoreCase(settleTypeCode)) {
                BigDecimal divide = itemAllFee.divide(payLevel, decimalSize, RoundingMode.HALF_UP);
                BigDecimal subtract = divide.subtract(new BigDecimal(1));
                if (BusiConstants.SETTLE_CODE_DIPS.equalsIgnoreCase(settleCode)) {
                    res = subtract.multiply(DIPDiseaseScore);
                }
                if (BusiConstants.SETTLE_CODE_DRGC.equalsIgnoreCase(settleCode)) {
                    res = subtract.multiply(DRGDiseaseScore);
                }
                if (BusiConstants.SETTLE_CODE_DRGW.equalsIgnoreCase(settleCode)) {
                    res = subtract.multiply(DRGDiseaseWeight);
                }
            }
        } else {
            SettleDict settleDict = getSettleDict(settleCode, settleTypeCode);
            String rwSettleFormula = settleDict.getRwSettleFormula();
            Map<String, String> rwMap = validFormula(rwSettleFormula, "rw", settleCode, "");
            String validResult = rwMap.get("validResult");
            if (!"Y".equalsIgnoreCase(validResult)) {
                //公式校验失败。返回0
                return res;
            }
            rwSettleFormula = rwSettleFormula.replaceAll(",", "");
            Map<String, BigDecimal> caluParam = new HashMap<>();
            for (Map.Entry<String, String> entry : BusiConstants.FORMULA_ITEM_REL.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (rwSettleFormula.contains(key)) {
                    BigDecimal bigDecimal = valueMap.get(value);
                    caluParam.put(value, bigDecimal);
                    // 替换 计算 项目
                    rwSettleFormula = rwSettleFormula.replaceAll(key, value);
                }
            }
            res = CalcJexl3Utils.calcBigDecimal(rwSettleFormula, caluParam);
        }
        return res;
    }


    @Override
    public BigDecimal getSettleFee(Map<String, String> param) {
        BigDecimal res = new BigDecimal(0);
        String settleCode = param.get("settleCode");
        String settleTypeCode = param.get("settleTypeCode");
        String isDefault = param.get("isDefault");
        BigDecimal itemAllFee = getNumberForStr(param.get("itemAllFee"));
        BigDecimal settleRatio = getNumberForStr(param.get("settleRatio"));
        List<String> scoreSettleTypeCodes = new ArrayList<>();
        scoreSettleTypeCodes.add(BusiConstants.SETTLE_TYPE_CODE_H);
        scoreSettleTypeCodes.add(BusiConstants.SETTLE_TYPE_CODE_M);
        scoreSettleTypeCodes.add(BusiConstants.SETTLE_TYPE_CODE_L);
        if ("Y".equalsIgnoreCase(isDefault)) {
            if (scoreSettleTypeCodes.contains(settleTypeCode)) {
                if (BusiConstants.SETTLE_TYPE_CODE_L.equalsIgnoreCase(settleTypeCode)
                        && BusiConstants.SETTLE_CODE_DRGW.equalsIgnoreCase(settleCode)) {
                    res = itemAllFee;
                } else {
                    BigDecimal settleScore = getSettleScore(param);
                    res = settleRatio.multiply(settleScore);
                }
            } else {
                res = itemAllFee;
            }
        } else {
            SettleDict settleDict = getSettleDict(settleCode, settleTypeCode);
            String stSettleFormula = settleDict.getStSettleFormula();
            Map<String, String> rwMap = validFormula(stSettleFormula, "st", settleCode, "");
            String validResult = rwMap.get("validResult");
            if (!"Y".equalsIgnoreCase(validResult)) {
                //公式校验失败。返回0
                return res;
            }
            stSettleFormula = stSettleFormula.replaceAll(",", "");
            // 准备计算。
            Map<String, BigDecimal> caluParam = new HashMap<>();

            for (Map.Entry<String, String> entry : BusiConstants.FORMULA_ITEM_REL.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (stSettleFormula.contains(key)) {
                    BigDecimal bigDecimal = getNumberForStr(param.get(value));
                    caluParam.put(value, bigDecimal);
                    if (BusiConstants.FORMULA_ITEM_RW_ITEMS.keySet().contains(key)) {
                        // 提前计算结算RW
                        BigDecimal rwScoreForDecimal = this.getSettleScore(param);
                        caluParam.put(value, rwScoreForDecimal);
                    }
                    // 替换 计算 项目
                    stSettleFormula = stSettleFormula.replaceAll(key, value);
                }
            }
            res = CalcJexl3Utils.calcBigDecimal(stSettleFormula, caluParam);
        }
        return res;
    }

    @Override
    public BigDecimal getSettleFeeForDecimal(Map<String, Object> param) {
        BigDecimal res = new BigDecimal(0);
        String settleCode = String.valueOf(param.get("settleCode"));
        String settleTypeCode = String.valueOf(param.get("settleTypeCode"));
        String isDefault = String.valueOf(param.get("isDefault"));
        BigDecimal itemAllFee = new BigDecimal(0);
        if (param.containsKey("itemAllFee")) {
            itemAllFee = (BigDecimal) param.get("itemAllFee");
        }
        BigDecimal settleRatio = new BigDecimal(0);
        if (param.containsKey("settleRatio")) {
            settleRatio = (BigDecimal) param.get("settleRatio");
        }
        List<String> scoreSettleTypeCodes = new ArrayList<>();
        scoreSettleTypeCodes.add(BusiConstants.SETTLE_TYPE_CODE_H);
        scoreSettleTypeCodes.add(BusiConstants.SETTLE_TYPE_CODE_M);
        scoreSettleTypeCodes.add(BusiConstants.SETTLE_TYPE_CODE_L);
        if ("Y".equalsIgnoreCase(isDefault)) {
            if (scoreSettleTypeCodes.contains(settleTypeCode)) {
                if (BusiConstants.SETTLE_TYPE_CODE_L.equalsIgnoreCase(settleTypeCode)
                        && BusiConstants.SETTLE_CODE_DRGW.equalsIgnoreCase(settleCode)) {
                    res = itemAllFee;
                } else {
                    BigDecimal settleScore = getSettleScoreForDecimal(param);
                    res = settleRatio.multiply(settleScore);
                }
            } else {
                res = itemAllFee;
            }
        } else {
            SettleDict settleDict = getSettleDict(settleCode, settleTypeCode);
            String stSettleFormula = settleDict.getStSettleFormula();
            Map<String, String> rwMap = validFormula(stSettleFormula, "st", settleCode, "");
            String validResult = rwMap.get("validResult");
            if (!"Y".equalsIgnoreCase(validResult)) {
                //公式校验失败。返回0
                return res;
            }
            stSettleFormula = stSettleFormula.replaceAll(",", "");
            // 准备计算。
            Map<String, BigDecimal> caluParam = new HashMap<>();
            for (Map.Entry<String, String> entry : BusiConstants.FORMULA_ITEM_REL.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (stSettleFormula.contains(key)) {
                    BigDecimal bigDecimal = (BigDecimal) param.get(value);
                    caluParam.put(value, bigDecimal);
                    if (BusiConstants.FORMULA_ITEM_RW_ITEMS.keySet().contains(key)) {
                        // 提前计算结算RW
                        BigDecimal rwScoreForDecimal = this.getSettleScoreForDecimal(param);
                        caluParam.put(value, rwScoreForDecimal);
                    }
                    // 替换 计算 项目
                    stSettleFormula = stSettleFormula.replaceAll(key, value);
                }
            }
            res = CalcJexl3Utils.calcBigDecimal(stSettleFormula, caluParam);
        }
        return res;
    }

    private SettleDict getSettleDict(String settleCode, String settleTypeCode) {
//        SettleDict qrySetDict = new SettleDict();
//        qrySetDict.setSettleCode(settleCode);
//        qrySetDict.setSettleTypeCode(settleTypeCode);
//        List<SettleDict> settleDicts = settleDictMapper.selectSettleDictList(qrySetDict);
//        SettleDict settleDict = settleDicts.get(0);
        SettleDict settleDict1 = new SettleDict();
        List<SettleDict> settleDicts = settleDictMapper.selectSettleDictList(new SettleDict());
        for (SettleDict settleDict : settleDicts) {
            if (settleCode.equals(settleDict.getSettleCode()) && settleTypeCode.equals(settleDict.getSettleTypeCode())) {
                settleDict1 = settleDict;
            }
        }
        return settleDict1;
    }

    /**
     * 检查公式
     * 包含的项目是否正常，符号是否正常，括号是否正常
     * 该方法暂时作废
     *
     * @param formula
     * @return
     */
    @Deprecated
    private boolean checkFormula(String formula) {
        if ("-".equalsIgnoreCase(formula)) {
            return false;
        }
        List<String> calcItems = new ArrayList<>();
        calcItems.add("+");
        calcItems.add("-");
        calcItems.add("/");
        calcItems.add("*");

        List<String> brackets = new ArrayList<>();
        brackets.add("(");
        brackets.add(")");

        List<String> formulaItems = new ArrayList<>();
        Set<String> strings = BusiConstants.FORMULA_ITEM_REL.keySet();
        formulaItems.addAll(strings);
        formulaItems.addAll(brackets);
        formulaItems.addAll(calcItems);

        List<String> items = new ArrayList<>();
        String[] split = formula.split(",");
        for (int i = 0; i < split.length; i++) {
            String s = split[i];
            if (StringUtils.isNotEmpty(s)) {
                items.add(s);
            }
        }
        /**
         * 包含的项目内容是否正常 只允许 formulaItems 的内容 加 数值
         */
        List<String> itemsCopy = new ArrayList<>();
        items.forEach(e -> {
            itemsCopy.add(e);
        });
        Iterator<String> iterator = itemsCopy.iterator();
        while (iterator.hasNext()) {
            String next = iterator.next();
            if (formulaItems.contains(next)) {
                iterator.remove();
            }
        }
        // 校验剩余的是否都是数值
        if (!ListUtil.isListEmpty(itemsCopy)) {
            for (String str : itemsCopy) {
                if (!StringUtils.checkAllNumber(str)) {
                    return false;
                }
            }
        }
        /**
         * 符号是否正常
         * 加减乘除不能是最后一位。
         * 乘除不与0计算
         */
        List<String> itemsCopyNew = new ArrayList<>();
        items.forEach(e -> {
            itemsCopyNew.add(e);
        });
        String lastItem = itemsCopyNew.get(itemsCopyNew.size() - 1);
        if (calcItems.contains(lastItem)) {
            return false;
        }
        List<String> checkSymbolStrs = new ArrayList<>();
        checkSymbolStrs.add("*_0");
        checkSymbolStrs.add("*_)");
        checkSymbolStrs.add("/_0");
        checkSymbolStrs.add("/_)");
        checkSymbolStrs.add("+_)");
        checkSymbolStrs.add("-_)");
        for (String str : checkSymbolStrs) {
            boolean checkSymbol = recursionCheckSymbolStr(itemsCopyNew, str);
            if (!checkSymbol) {
                return false;
            }
        }

        /**
         * 校验括号的完整性
         */
        List<String> itemsCopyNewT = new ArrayList<>();
        items.forEach(e -> {
            itemsCopyNewT.add(e);
        });
        List<String> checkBrackets = new ArrayList<>();
        for (String str : itemsCopyNewT) {
            if (brackets.contains(str)) {
                checkBrackets.add(str);
            }
        }
        boolean validBrackets = this.isValidBrackets(checkBrackets);
        if (!validBrackets) {
            return false;
        }
        return true;
    }


    private boolean recursionCheckSymbolStr(List<String> items, String str) {
        String[] s = str.split("_");
        return recursionCheckSymbol(items, s[0], s[1]);
    }

    /**
     * 递归校验 某个运算符 之后不是 特定的值
     *
     * @param items     整体列表
     * @param symbol    运算符
     * @param character 特定的值
     * @return
     */
    private boolean recursionCheckSymbol(List<String> items, String symbol, String character) {
        List<String> itemsCopy = new ArrayList<>();
        items.forEach(e -> {
            itemsCopy.add(e);
        });
        if (itemsCopy.contains(symbol)) {
            int i = itemsCopy.indexOf(symbol);
            int size = i + 1;
            if (size < itemsCopy.size()) {
                String s = itemsCopy.get(size);
                if (s.equalsIgnoreCase(character)) {
                    return false;
                } else {
                    List<String> list = itemsCopy.subList(size, itemsCopy.size());
                    if (!ListUtil.isListEmpty(list)) {
                        return recursionCheckSymbol(list, symbol, character);
                    } else {
                        return true;
                    }
                }
            } else {
                return true;
            }
        } else {
            return true;
        }
    }

    private boolean isValidBrackets(List<String> items) {
        if (ListUtil.isListEmpty(items)) {
            return true;
        }
        Map<String, String> map = BusiConstants.VALID_BRACKETS_MAP;
        LinkedList<String> stack = new LinkedList<String>() {{
            add("?");
        }};
        for (String item : items) {
            if (map.containsKey(item)) {
                stack.addLast(item);
            } else if (!map.get(stack.removeLast()).equals(item)) {
                return false;
            }
        }
        return stack.size() == 1;
    }

    @Override
    public List<SettleDictExc> expectRemark(List<SettleDict> settleDicts) {
        List<SettleDictExc> settleDictExcs = new ArrayList<>();
        if (settleDicts.size() > 0) {
            for (SettleDict settleDict : settleDicts) {
                SettleDictExc settleDictExc = new SettleDictExc();
                BeanUtils.copyProperties(settleDict, settleDictExc);
                settleDictExcs.add(settleDictExc);
            }
        }
        return settleDictExcs;
    }

    @Override
    public SettleDict isExist(List<SettleDict> allSettleDicts, String settleCode) {
        if ("empty".equals(settleCode)) {
            SettleDict settleDict = new SettleDict();
            settleDict.setSettleCode("empty");
            settleDict.setSettleName("无");
            return settleDict;
        }
        for (SettleDict settleDict : allSettleDicts) {
            if (settleCode.equals(settleDict.getSettleCode())) {
                return settleDict;
            }
        }
        return null;
    }

    @Override
    public Map<String, String> validFormula(String formula, String formulaType, String settleCode, String settleType) {
        Map<String, String> result = new HashMap<>();
        String validResult = "Y";
        String validMsg = "公式校验通过";

        if ("-".equalsIgnoreCase(formula)) {
            return getReturn("N", "公式不符合规范");
        }
        List<String> calcItems = new ArrayList<>();
        calcItems.add("+");
        calcItems.add("-");
        calcItems.add("/");
        calcItems.add("*");

        List<String> brackets = new ArrayList<>();
        brackets.add("(");
        brackets.add(")");

        List<String> formulaItems = new ArrayList<>();
        Set<String> strings = BusiConstants.FORMULA_ITEM_REL.keySet();
        formulaItems.addAll(strings);
        formulaItems.addAll(brackets);
        formulaItems.addAll(calcItems);

        List<String> items = new ArrayList<>();
        String[] split = formula.split(",");
        for (int i = 0; i < split.length; i++) {
            String s = split[i];
            if (StringUtils.isNotEmpty(s)) {
                items.add(s);
            }
        }
        /**
         * 包含的项目内容是否正常 只允许 formulaItems 的内容 加 数值
         */
        List<String> itemsCopy = new ArrayList<>();
        items.forEach(e -> {
            itemsCopy.add(e);
        });
        Iterator<String> iterator = itemsCopy.iterator();
        while (iterator.hasNext()) {
            String next = iterator.next();
            if (formulaItems.contains(next.trim())) {
                iterator.remove();
            }
        }
        // 校验剩余的是否都是数值
        if (!ListUtil.isListEmpty(itemsCopy)) {
            for (String str : itemsCopy) {
                if (!StringUtils.checkAllNumber(str.trim())) {
                    String msg = "公式不符合规范，请检查是否存在【" + str + "】";
                    return getReturn("N", msg);
                }
            }
        }
        /**
         * 符号是否正常
         * 加减乘除不能是最后一位。
         * 乘除不与0计算
         */
        List<String> itemsCopyNew = new ArrayList<>();
        items.forEach(e -> {
            itemsCopyNew.add(e);
        });
        String lastItem = itemsCopyNew.get(itemsCopyNew.size() - 1);
        if (calcItems.contains(lastItem)) {
            return getReturn("N", "公式最后一位不允许是运算符【" + lastItem + "】");
        }
        List<String> checkSymbolStrs = new ArrayList<>();
        checkSymbolStrs.add("*_0");
        checkSymbolStrs.add("*_)");
        checkSymbolStrs.add("/_0");
        checkSymbolStrs.add("/_)");
        checkSymbolStrs.add("+_)");
        checkSymbolStrs.add("-_)");
        for (String str : checkSymbolStrs) {
            boolean checkSymbol = recursionCheckSymbolStr(itemsCopyNew, str);
            if (!checkSymbol) {
                String[] s = str.split("_");
                String msg = "公式中的【" + s[0] + "】不允许与【" + s[1] + "】进行直接运算";
                return getReturn("N", msg);
            }
        }

        /**
         * 校验括号的完整性
         */
        List<String> itemsCopyNewT = new ArrayList<>();
        items.forEach(e -> {
            itemsCopyNewT.add(e);
        });
        List<String> checkBrackets = new ArrayList<>();
        for (String str : itemsCopyNewT) {
            if (brackets.contains(str.trim())) {
                checkBrackets.add(str.trim());
            }
        }
        boolean validBrackets = this.isValidBrackets(checkBrackets);
        if (!validBrackets) {
            return getReturn("N", "检查括号左右是否符合规范");
        }

        if (StringUtils.isNotEmpty(formulaType) && "rw".equalsIgnoreCase(formulaType)) {
            for (String str : BusiConstants.FORMULA_ITEM_RW_ITEMS.keySet()) {
                if (itemsCopyNewT.contains(str)) {
                    return getReturn("N", "结算分值公式中不能包含自身的计算结果");
                }
            }
        } else if (StringUtils.isNotEmpty(settleCode)) {
            if (BusiConstants.SETTLE_CODE_DIPS.equalsIgnoreCase(settleCode)) {
                Set<String> exclusionSet = getExclusionSet(BusiConstants.FORMULA_ITEM_RW_ITEMS.keySet(), "DIP结算分值");
                for (String str : exclusionSet) {
                    if (itemsCopyNewT.contains(str)) {
                        return getReturn("N", BusiConstants.SETTLE_CODE_DIPS_NAME + "的结算费用公式中不能包含" + str);
                    }
                }
            }
            if (BusiConstants.SETTLE_CODE_DRGC.equalsIgnoreCase(settleCode)) {
                Set<String> exclusionSet = getExclusionSet(BusiConstants.FORMULA_ITEM_RW_ITEMS.keySet(), "DRG结算点数");
                for (String str : exclusionSet) {
                    if (itemsCopyNewT.contains(str)) {
                        return getReturn("N", BusiConstants.SETTLE_CODE_DRGC_NAME + "的结算费用公式中不能包含" + str);
                    }
                }
            }
            if (BusiConstants.SETTLE_CODE_DRGW.equalsIgnoreCase(settleCode)) {
                Set<String> exclusionSet = getExclusionSet(BusiConstants.FORMULA_ITEM_RW_ITEMS.keySet(), "DRG结算权重");
                for (String str : exclusionSet) {
                    if (itemsCopyNewT.contains(str)) {
                        return getReturn("N", BusiConstants.SETTLE_CODE_DRGW_NAME + "的结算费用公式中不能包含" + str);
                    }
                }
            }
        }
        result.put("validResult", validResult);
        result.put("validMsg", validMsg);
        return result;
    }

    @Override
    public SettleDict selectSettleDictBySettleCodeAndSettleType(String settCode, String diagType) {
        SettleDict settleDict = new SettleDict();
        settleDict.setSettleCode(settCode);
        settleDict.setSettleTypeCode(diagType);
        if (settCode == null) {
            throw new RuntimeException("未匹配结算方式");
        }
        settleDict = settleDictService.selectSettleDictList(settleDict).get(0);
        if (ObjectUtils.isEmpty(settleDict)) {
            throw new RuntimeException(settCode + diagType + "结算方式未找到");
        }
        Integer statusCd = settleDict.getStatusCd();
        if (ObjectUtils.isEmpty(statusCd) && "0".equals(String.valueOf(statusCd))) {
            throw new RuntimeException(settCode + diagType + "结算方式已禁用");
        }
        return settleDict;
    }

    private Map<String, String> getReturn(String validResult, String validMsg) {
        Map<String, String> result = new HashMap<>();
        result.put("validResult", validResult);
        result.put("validMsg", validMsg);
        return result;
    }

    private Set<String> getExclusionSet(Set<String> set, String exclusion) {
        Set<String> res = new HashSet<>();
        for (String s : set) {
            if (!s.equalsIgnoreCase(exclusion)) {
                res.add(s);
            }
        }
        return res;
    }
}
