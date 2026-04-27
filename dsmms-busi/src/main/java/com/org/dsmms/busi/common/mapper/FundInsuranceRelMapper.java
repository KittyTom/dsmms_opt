package com.org.dsmms.busi.common.mapper;

import com.org.dsmms.busi.common.domain.FundInsuranceRel;
import com.org.dsmms.busi.common.domain.InsuranceTypeDict;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 险种基金关系Mapper接口
 *
 * @author Captain
 * @date 2022-11-20
 */
public interface FundInsuranceRelMapper {
    /**
     * 查询险种基金关系
     *
     * @param fundInsuranceRelId 险种基金关系主键
     * @return 险种基金关系
     */
    public FundInsuranceRel selectFundInsuranceRelByFundInsuranceRelId(Long fundInsuranceRelId);

    /**
     * 查询险种基金关系列表
     *
     * @param fundInsuranceRel 险种基金关系
     * @return 险种基金关系集合
     */
    public List<FundInsuranceRel> selectFundInsuranceRelList(FundInsuranceRel fundInsuranceRel);

    /**
     * 新增险种基金关系
     *
     * @param fundInsuranceRel 险种基金关系
     * @return 结果
     */
    public int insertFundInsuranceRel(FundInsuranceRel fundInsuranceRel);

    /**
     * 修改险种基金关系
     *
     * @param fundInsuranceRel 险种基金关系
     * @return 结果
     */
    public int updateFundInsuranceRel(FundInsuranceRel fundInsuranceRel);

    /**
     * 删除险种基金关系
     *
     * @param fundInsuranceRelId 险种基金关系主键
     * @return 结果
     */
    public int deleteFundInsuranceRelByFundInsuranceRelId(Long fundInsuranceRelId);

    /**
     * 批量删除险种基金关系
     *
     * @param fundInsuranceRelIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteFundInsuranceRelByFundInsuranceRelIds(String[] fundInsuranceRelIds);

    int  deleteFundInsuranceRelByFuncTypeDIctId(@Param("funcTypeDictId") Long funcTypeDictId);

    int deleteFundInsuranceRelByFuncTypeDIctIds( String[] funcTypeDictIds);

    int insertFundInsuranceRels(List<FundInsuranceRel> fundInsuranceRels);
}
