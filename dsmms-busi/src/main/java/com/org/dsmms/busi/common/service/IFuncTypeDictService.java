package com.org.dsmms.busi.common.service;

import com.org.dsmms.busi.common.domain.FuncTypeDict;
import com.org.dsmms.busi.common.domain.FuncTypeDictVo;
import com.org.dsmms.busi.common.vo.exc.FuncTypeDictExcVo;

import java.util.List;
import java.util.Map;

/**
 * 基金类型Service接口
 *
 * @author Captain
 * @date 2022-11-20
 */
public interface IFuncTypeDictService {
    /**
     * 查询基金类型
     *
     * @param funcTypeDictId 基金类型主键
     * @return 基金类型
     */
    public FuncTypeDict selectFuncTypeDictByFuncTypeDictId(Long funcTypeDictId);

    /**
     * 查询基金类型列表
     *
     * @param funcTypeDict 基金类型
     * @return 基金类型集合
     */
    public List<FuncTypeDictVo> selectFuncTypeDictList(FuncTypeDict funcTypeDict);

    /**
     * 新增基金类型
     *
     * @param funcTypeDictExcVo 基金类型
     * @return 结果
     */
    public int insertFuncTypeDict(FuncTypeDictExcVo funcTypeDictExcVo);

    /**
     * 修改基金类型
     *
     * @param funcTypeDictExcVo 基金类型
     * @return 结果
     */
    public int updateFuncTypeDict(FuncTypeDictExcVo funcTypeDictExcVo);

    /**
     * 批量删除基金类型
     *
     * @param funcTypeDictIds 需要删除的基金类型主键集合
     * @return 结果
     */
    public int deleteFuncTypeDictByFuncTypeDictIds(String funcTypeDictIds);

    /**
     * 删除基金类型信息
     *
     * @param funcTypeDictId 基金类型主键
     * @return 结果
     */
    public int deleteFuncTypeDictByFuncTypeDictId(Long funcTypeDictId);

    FuncTypeDictVo selectFuncTypeDictById(Long funcTypeDictId);

    List<FuncTypeDictVo> selectFuncTypeDictListVos(List<FuncTypeDictVo> funcTypeDictVos1);

    FuncTypeDict getFundTypeCode(String fundTypeName);

    List<FuncTypeDictExcVo> exceptRemark(List<FuncTypeDictVo> funcTypeDictVos);

    void updateFuncTypeStatus(Long funcTypeId, Integer status);

    FuncTypeDict isExist(List<FuncTypeDictVo> allFuncTypeDictVos, String fundTypeCode);

    List<Map<String, String>> tranSettleRatioNeed(List<FuncTypeDictVo> funcTypeDictVos);

    FuncTypeDict  selectFuncTypeDictByFuncTypeCode(String fundTypeCode);
}
