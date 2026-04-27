package com.org.dsmms.busi.common.service.impl;

import com.org.dsmms.busi.common.domain.FundInsuranceRel;
import com.org.dsmms.busi.common.mapper.FundInsuranceRelMapper;
import com.org.dsmms.busi.common.service.IFundInsuranceRelService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * 险种基金关系Service业务层处理
 *
 * @author Captain
 * @date 2022-11-20
 */
@Service
public class FundInsuranceRelServiceImpl implements IFundInsuranceRelService {
    @Resource
    private FundInsuranceRelMapper fundInsuranceRelMapper;

    /**
     * 查询险种基金关系
     *
     * @param fundInsuranceRelId 险种基金关系主键
     * @return 险种基金关系
     */
    @Override
    public FundInsuranceRel selectFundInsuranceRelByFundInsuranceRelId(Long fundInsuranceRelId) {
        return fundInsuranceRelMapper.selectFundInsuranceRelByFundInsuranceRelId(fundInsuranceRelId);
    }

    /**
     * 查询险种基金关系列表
     *
     * @param fundInsuranceRel 险种基金关系
     * @return 险种基金关系
     */
    @Override
    public List<FundInsuranceRel> selectFundInsuranceRelList(FundInsuranceRel fundInsuranceRel) {
        return fundInsuranceRelMapper.selectFundInsuranceRelList(fundInsuranceRel);
    }

    /**
     * 新增险种基金关系
     *
     * @param fundInsuranceRel 险种基金关系
     * @return 结果
     */
    @Override
    public int insertFundInsuranceRel(FundInsuranceRel fundInsuranceRel) {
        return fundInsuranceRelMapper.insertFundInsuranceRel(fundInsuranceRel);
    }

    /**
     * 修改险种基金关系
     *
     * @param fundInsuranceRel 险种基金关系
     * @return 结果
     */
    @Override
    public int updateFundInsuranceRel(FundInsuranceRel fundInsuranceRel) {
        return fundInsuranceRelMapper.updateFundInsuranceRel(fundInsuranceRel);
    }

    /**
     * 批量删除险种基金关系
     *
     * @param fundInsuranceRelIds 需要删除的险种基金关系主键
     * @return 结果
     */
    @Override
    public int deleteFundInsuranceRelByFundInsuranceRelIds(String fundInsuranceRelIds) {
        return fundInsuranceRelMapper.deleteFundInsuranceRelByFundInsuranceRelIds(Convert.toStrArray(fundInsuranceRelIds));
    }

    /**
     * 删除险种基金关系信息
     *
     * @param fundInsuranceRelId 险种基金关系主键
     * @return 结果
     */
    @Override
    public int deleteFundInsuranceRelByFundInsuranceRelId(Long fundInsuranceRelId) {
        return fundInsuranceRelMapper.deleteFundInsuranceRelByFundInsuranceRelId(fundInsuranceRelId);
    }

    @Override
    public int deleteFundInsuranceRelByFuncTypeDIctId(Long funcTypeDictId) {
        fundInsuranceRelMapper.deleteFundInsuranceRelByFuncTypeDIctId(funcTypeDictId);
        return 0;
    }

    @Override
    public int deleteFundInsuranceRelByFuncTypeDIctIds(String[] funcTypeDictIds) {
     fundInsuranceRelMapper.deleteFundInsuranceRelByFuncTypeDIctIds(funcTypeDictIds);
        return 0;
    }

    @Override
    public int insertFundInsuranceRels(List<FundInsuranceRel> fundInsuranceRels) {
        fundInsuranceRelMapper.insertFundInsuranceRels(fundInsuranceRels);
        return 0;
    }
}
