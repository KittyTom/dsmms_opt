package com.org.dsmms.busi.common.mapper;

import com.org.dsmms.busi.common.domain.FuncTypeDict;
import com.org.dsmms.busi.common.domain.InsuranceTypeDict;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 险种类型付费方式Mapper接口
 *
 * @author Captain
 * @date 2022-11-20
 */
public interface InsuranceTypeDictMapper {
    /**
     * 查询险种类型付费方式
     *
     * @param insuranceTypeDictId 险种类型付费方式主键
     * @return 险种类型付费方式
     */
    public InsuranceTypeDict selectInsuranceTypeDictByInsuranceTypeDictId(Long insuranceTypeDictId);

    /**
     * 查询险种类型付费方式列表
     *
     * @param insuranceTypeDict 险种类型付费方式
     * @return 险种类型付费方式集合
     */
    public List<InsuranceTypeDict> selectInsuranceTypeDictList(InsuranceTypeDict insuranceTypeDict);

    /**
     * 新增险种类型付费方式
     *
     * @param insuranceTypeDict 险种类型付费方式
     * @return 结果
     */
    public int insertInsuranceTypeDict(InsuranceTypeDict insuranceTypeDict);

    /**
     * 修改险种类型付费方式
     *
     * @param insuranceTypeDict 险种类型付费方式
     * @return 结果
     */
    public int updateInsuranceTypeDict(InsuranceTypeDict insuranceTypeDict);

    /**
     * 删除险种类型付费方式
     *
     * @param insuranceTypeDictId 险种类型付费方式主键
     * @return 结果
     */
    public int deleteInsuranceTypeDictByInsuranceTypeDictId(Long insuranceTypeDictId);

    /**
     * 批量删除险种类型付费方式
     *
     * @param insuranceTypeDictIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteInsuranceTypeDictByInsuranceTypeDictIds(String[] insuranceTypeDictIds);

    int insertInsuranceTypeDicts(List<InsuranceTypeDict> insuranceTypeDicts);

    List<FuncTypeDict> selectInsuranceTypeName(@Param("insuranceTypeName") String insuranceTypeName);

    InsuranceTypeDict checkInsruanceTypeDictUniqueName(@Param("insuranceTypeDictName") String insuranceTypeDictName);

    InsuranceTypeDict checkInsruanceTypeDictUniqueCode(@Param("insuranceTypeCode") String insuranceTypeCode);

    /**
     * @description:查询基金通过险种和医保
     * @Param : insuranceTypeCode
     * @Date: 2023/8/23 15:38
     * @Return: List<FuncTypeDict>
     */
    List<FuncTypeDict> selectFuncByInsuranceAndUns(@Param("insuranceTypeCode") String insuranceTypeCode);
}
