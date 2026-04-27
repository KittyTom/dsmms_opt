package com.org.dsmms.busi.common.service.impl;

import com.org.dsmms.busi.common.domain.GrouperCalcInfo;
import com.org.dsmms.busi.common.domain.GrouperCalcRels;
import com.org.dsmms.busi.common.mapper.GrouperCalcRelsMapper;
import com.org.dsmms.busi.common.service.IGrouperCalcRelsService;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.List;

/**
 * 分组类型计算配置扩展属性Service业务层处理
 *
 * @author Captain
 * @date 2023-02-10
 */
@Service
public class GrouperCalcRelsServiceImpl implements IGrouperCalcRelsService {
    @Autowired
    private GrouperCalcRelsMapper grouperCalcRelsMapper;

    /**
     * 查询分组类型计算配置扩展属性
     *
     * @param grouperCalcRelsId 分组类型计算配置扩展属性主键
     * @return 分组类型计算配置扩展属性
     */
    @Override
    public GrouperCalcRels selectGrouperCalcRelsByGrouperCalcRelsId(Long grouperCalcRelsId) {
        return grouperCalcRelsMapper.selectGrouperCalcRelsByGrouperCalcRelsId(grouperCalcRelsId);
    }

    /**
     * 查询分组类型计算配置扩展属性列表
     *
     * @param grouperCalcRels 分组类型计算配置扩展属性
     * @return 分组类型计算配置扩展属性
     */
    @Override
    public List<GrouperCalcRels> selectGrouperCalcRelsList(GrouperCalcRels grouperCalcRels) {
        return grouperCalcRelsMapper.selectGrouperCalcRelsList(grouperCalcRels);
    }

    /**
     * 新增分组类型计算配置扩展属性
     *
     * @param grouperCalcRels 分组类型计算配置扩展属性
     * @return 结果
     */
    @Override
    public int insertGrouperCalcRels(GrouperCalcRels grouperCalcRels) {
        return grouperCalcRelsMapper.insertGrouperCalcRels(grouperCalcRels);
    }

    /**
     * 修改分组类型计算配置扩展属性
     *
     * @param grouperCalcRels 分组类型计算配置扩展属性
     * @return 结果
     */
    @Override
    public int updateGrouperCalcRels(GrouperCalcRels grouperCalcRels) {
        return grouperCalcRelsMapper.updateGrouperCalcRels(grouperCalcRels);
    }

    /**
     * 批量删除分组类型计算配置扩展属性
     *
     * @param grouperCalcRelsIds 需要删除的分组类型计算配置扩展属性主键
     * @return 结果
     */
    @Override
    public int deleteGrouperCalcRelsByGrouperCalcRelsIds(String grouperCalcRelsIds) {
        return grouperCalcRelsMapper.deleteGrouperCalcRelsByGrouperCalcRelsIds(Convert.toStrArray(grouperCalcRelsIds));
    }

    /**
     * 删除分组类型计算配置扩展属性信息
     *
     * @param grouperCalcRelsId 分组类型计算配置扩展属性主键
     * @return 结果
     */
    @Override
    public int deleteGrouperCalcRelsByGrouperCalcRelsId(Long grouperCalcRelsId) {
        return grouperCalcRelsMapper.deleteGrouperCalcRelsByGrouperCalcRelsId(grouperCalcRelsId);
    }

    @Override
    public void deleteGrouperCalcRelsByGrouperCalInfoId(Long grouperCalcInfoId) {
        grouperCalcRelsMapper.deleteGrouperCalcRelsByGrouperCalInfoId(grouperCalcInfoId);
    }

    @Override
    public void checkGrouperCalcInfo(List<GrouperCalcInfo> grouperCalcInfos, String settleCode) {
        if (grouperCalcInfos != null && grouperCalcInfos.size() > 0) {
            for (GrouperCalcInfo grouperCalcInfo : grouperCalcInfos) {
                String grouperDictCode = grouperCalcInfo.getGrouperDictCode();
                String grouperDictName = grouperCalcInfo.getGrouperDictName();
                if (StringUtils.isEmpty(grouperDictCode)) {
                    throw new RuntimeException("分组编码不能为空");
                }
                if (StringUtils.isEmpty(grouperDictName)) {
                    throw new RuntimeException("分组名称不能为空");
                }
                Integer overLengthDay = grouperCalcInfo.getOverLengthDay();
                if (ObjectUtils.isEmpty(overLengthDay)) {
                    throw new RuntimeException("超长住院时长不能为空");

                }
                if (grouperCalcInfo.getGrouperDictName().equals("高倍率设置")) {
                    for (GrouperCalcRels grouperCalcRels : grouperCalcInfo.getGrouperCalcRels()) {
                        checkGroupAllStatus(grouperCalcRels);
                        //头标准值
                        Double headCatMult = null;
                        if (StringUtils.isNotEmpty(grouperCalcRels.getHeadCatMult())) {
                            headCatMult = Double.parseDouble(grouperCalcRels.getHeadCatMult());
                        }
                        //头标准关系
                        String headCatMultRelType = grouperCalcRels.getHeadCatMultRelType();
                        //总费用病种支付
                        Double headCatPerc = null;
                        if (StringUtils.isNotEmpty(grouperCalcRels.getHeadCatPerc())) {
                            headCatPerc = Double.parseDouble(grouperCalcRels.getHeadCatPerc());
                        }
                        String headCatPercRelType = grouperCalcRels.getHeadCatPercRelType();
                        //尾部标准值
                        Double tailCatMult = null;
                        if (StringUtils.isNotEmpty(grouperCalcRels.getTailCatMult())) {
                            tailCatMult = Double.parseDouble(grouperCalcRels.getTailCatMult());
                        }
                        String tailCatMultRelType = grouperCalcRels.getTailCatMultRelType();
                        //获取平均住院日部分
                        Double headDiseaseDay = null;
                        if (StringUtils.isNotEmpty(grouperCalcRels.getHeadDiseaseDay())) {
                            headDiseaseDay = Double.parseDouble(grouperCalcRels.getHeadDiseaseDay());
                        }
                        String headDiseaseDayRelType = grouperCalcRels.getHeadDiseaseDayRelType();
                        if (grouperCalcRels.getRelSort() == 1 || grouperCalcRels.getRelSort() == grouperCalcInfo.getGrouperCalcRels().size()) {
                            checkName(headCatMultRelType, "高倍率头标准关系");
                            checkNumNull(headCatMult, "高倍率头部值");
                            //新增平均住院日的校验
                            checkNumNull(headDiseaseDay, "平均住院日倍数");
                            checkName(headDiseaseDayRelType, "平均住院日关系");
                            checkNumNull(headCatPerc, "高倍率总费/病种支付");
                            checkName(headCatPercRelType, "高倍率总费/病种关系");
                        } else {
                            checkName(headCatMultRelType, "高倍率头标准关系");
                            checkNumNull(headCatMult, "高倍率头部值");
                            checkNumNull(headCatPerc, "高倍率总费/病种支付");
                            checkName(headCatPercRelType, "高倍率总费/病种关系");
                            //新增平均住院日的校验
                            checkNumNull(headDiseaseDay, "平均住院日倍数");
                            checkName(headDiseaseDayRelType, "平均住院日关系");
                            checkNumNull(tailCatMult, "高倍率尾部标准值");
                            checkName(tailCatMultRelType, "高倍率尾部表准值关系");
                        }
                    }
                } else if (grouperCalcInfo.getGrouperDictName().equals("正常倍率设置")) {
                    for (GrouperCalcRels grouperCalcRels : grouperCalcInfo.getGrouperCalcRels()) {
                        //低倍率总费用关系
                        String lowMultFeeRelType = grouperCalcRels.getLowMultFeeRelType();
                        Boolean aBoolean = checkNormalName(lowMultFeeRelType);
                        //高倍率总费用关系
                        String highMultFeeRelType = grouperCalcRels.getHighMultFeeRelType();
                        Boolean bBoolean = checkNormalName(highMultFeeRelType);

                        Double lowFeeRelRate = null;
                        if (StringUtils.isNotEmpty(grouperCalcRels.getLowFeeRelRate())) {
                            lowFeeRelRate = Double.parseDouble(grouperCalcRels.getLowFeeRelRate());
                        }
                        Boolean cBoolean = checkNumberNumNull(lowFeeRelRate);
                        Double highFeeRelRate = null;
                        if (StringUtils.isNotEmpty(grouperCalcRels.getHighFeeRelRate())) {
                            highFeeRelRate = Double.parseDouble(grouperCalcRels.getHighFeeRelRate());
                        }
                        Boolean dBoolean = checkNumberNumNull(highFeeRelRate);
                        if (aBoolean && bBoolean && cBoolean && dBoolean) {
                            throw new RuntimeException("正常倍率设置错误");
                        }

                    }

                } else if (grouperCalcInfo.getGrouperDictName().equals("低倍率设置")) {
                    for (GrouperCalcRels grouperCalcRels : grouperCalcInfo.getGrouperCalcRels()) {
                        checkGroupAllStatus(grouperCalcRels);
                        //头标准值
                        Double headCatMult = null;
                        if (StringUtils.isNotEmpty(grouperCalcRels.getHeadCatMult())) {
                            headCatMult = Double.parseDouble(grouperCalcRels.getHeadCatMult());
                        }
                        //头标准关系
                        String headCatMultRelType = grouperCalcRels.getHeadCatMultRelType();
                        //总费用病种支付
                        Double headCatPerc = null;
                        if (StringUtils.isNotEmpty(grouperCalcRels.getHeadCatPerc())) {
                            headCatPerc = Double.parseDouble(grouperCalcRels.getHeadCatPerc());
                        }
                        String headCatPercRelType = grouperCalcRels.getHeadCatPercRelType();
                        //获取平均住院日部分
                        Double headDiseaseDay = null;
                        if (StringUtils.isNotEmpty(grouperCalcRels.getHeadDiseaseDay())) {
                            headDiseaseDay = Double.parseDouble(grouperCalcRels.getHeadDiseaseDay());
                        }
                        String headDiseaseDayRelType = grouperCalcRels.getHeadDiseaseDayRelType();
                        //尾部标准值
                        Double tailCatMult = null;
                        if (StringUtils.isNotEmpty(grouperCalcRels.getTailCatMult())) {
                            tailCatMult = Double.parseDouble(grouperCalcRels.getTailCatMult());
                        }
                        String tailCatMultRelType = grouperCalcRels.getTailCatMultRelType();
                        if (grouperCalcRels.getRelSort() == 1 || grouperCalcRels.getRelSort() == grouperCalcInfo.getGrouperCalcRels().size()) {
                            checkName(headCatMultRelType, "高倍率头标准关系");
                            checkNumNull(headCatMult, "高倍率头部值");
                            //新增平均住院日的校验
                            checkNumNull(headDiseaseDay, "平均住院日倍数");
                            checkName(headDiseaseDayRelType, "平均住院日关系");
                            checkNumNull(headCatPerc, "高倍率总费/病种支付");
                            checkName(headCatPercRelType, "高倍率总费/病种关系");
                        } else {
                            checkName(headCatMultRelType, "高倍率头标准关系");
                            checkNumNull(headCatMult, "高倍率头部值");
                            checkNumNull(headCatPerc, "高倍率总费/病种支付");
                            checkName(headCatPercRelType, "高倍率总费/病种关系");
                            //新增平均住院日的校验
                            checkNumNull(headDiseaseDay, "平均住院日倍数");
                            checkName(headDiseaseDayRelType, "平均住院日关系");
                            checkNumNull(tailCatMult, "高倍率尾部标准值");
                            checkName(tailCatMultRelType, "高倍率尾部表准值关系");
                        }
                    }
                }
            }
        }
    }

    public Boolean checkName(String name, String type) {
        if ("小于".equals(name))
            return true;
        else if ("大于".equals(name))
            return true;
        else if ("小于等于".equals(name))
            return true;
        else if ("大于等于".equals(name))
            return true;
        else if ("等于".equals(name))
            return true;
        else {
            throw new RuntimeException(type + "类型错误");
        }
    }

    public Boolean checkNormalName(String name) {
        if ("小于".equals(name))
            return true;
        else if ("大于".equals(name))
            return true;
        else if ("小于等于".equals(name))
            return true;
        else if ("大于等于".equals(name))
            return true;
        else if ("等于".equals(name))
            return true;
        else {
            return false;
        }
    }

    public Boolean checkNumNull(Double name, String type) {
        if (ObjectUtils.isEmpty(name)) {
            throw new RuntimeException(type + "不能为空");
        } else {
//            if (!name.matches("[+-]?[0-9]+(\\.[0-9]+)?")) {
//                throw new RuntimeException(type + "必须为数字");
//            } else return true;
        }
        return true;
    }

    public Boolean checkNumberNumNull(Double name) {
        if (ObjectUtils.isEmpty(name)) {
            return false;
        } else {
//            if (!name.matches("[+-]?[0-9]+(\\.[0-9]+)?")) {
//                throw new RuntimeException(type + "必须为数字");
//            } else return true;
        }
        return true;
    }

    public Boolean checkGroupStatus(String name) {
        if (ObjectUtils.isEmpty(name)) {
            return false;
        } else if ("1".equals(name) || "2".equals(name) || "0".equals(name)) {
            //0无,1且,2或
            return true;
        } else {
            return false;
        }
    }

    public Boolean checkGroupAllStatus(GrouperCalcRels grouperCalcRels) {
        Boolean statusFlag = false;
        //判断单条状态位
        if (grouperCalcRels.getStatusCd() != null) {
            statusFlag = checkGroupStatus(String.valueOf(grouperCalcRels.getStatusCd()));
        }
        Boolean aFlag = checkGroupStatus((grouperCalcRels.getHeadCatMultState()));
        Boolean bFlag = checkGroupStatus((grouperCalcRels.getHeadCatPercState()));
        Boolean cFlag = checkGroupStatus((grouperCalcRels.getHeadDiseaseDayState()));
        boolean allFlag = aFlag && bFlag && cFlag && statusFlag;
        if(!allFlag){
            throw new RuntimeException("分组类型配置状态位有误,请检查");
        }
        return aFlag && bFlag && cFlag && statusFlag;
    }
}



