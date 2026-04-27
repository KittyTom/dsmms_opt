package com.org.dsmms.busi.common.mapper;

import com.org.dsmms.busi.common.domain.FuncTypeDict;
import com.org.dsmms.busi.common.domain.FuncTypeDictVo;
import com.org.dsmms.busi.common.domain.InsuranceTypeDict;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 基金类型Mapper接口
 *
 * @author Captain
 * @date 2022-11-20
 */
public interface FuncTypeDictMapper {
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
     * @param funcTypeDict 基金类型
     * @return 结果
     */
    public int insertFuncTypeDict(FuncTypeDict funcTypeDict);

    /**
     * 修改基金类型
     *
     * @param funcTypeDict 基金类型
     * @return 结果
     */
    public int updateFuncTypeDict(FuncTypeDict funcTypeDict);

    /**
     * 删除基金类型
     *
     * @param funcTypeDictId 基金类型主键
     * @return 结果
     */
    public int deleteFuncTypeDictByFuncTypeDictId(Long funcTypeDictId);

    /**
     * 批量删除基金类型
     *
     * @param funcTypeDictIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteFuncTypeDictByFuncTypeDictIds(String[] funcTypeDictIds);

    FuncTypeDictVo selectFuncTypeDictById(@Param("funcTypeDictId") Long funcTypeDictId);

    List<InsuranceTypeDict> findInsuranceType(@Param("funcTypeDictId") Long funcTypeDictId);

    void updateFuncTypeDictStatus(FuncTypeDict funcTypeDict);

    FuncTypeDict selectFuncTypeDictByFuncTypeCode(@Param("fundTypeCode") String fundTypeCode);
}
