package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.QueryMedicalHis;
import com.org.dsmms.busi.homepage.mapper.QueryMedicalHisMapper;
import com.org.dsmms.busi.homepage.service.IQueryMedicalHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 病案首页加结算主单查询条件历史Service业务层处理
 *
 * @author Captain
 * @date 2023-09-06
 */
@Service
public class QueryMedicalHisServiceImpl implements IQueryMedicalHisService {
    @Autowired
    private QueryMedicalHisMapper queryMedicalHisMapper;

    /**
     * 查询病案首页加结算主单查询条件历史
     *
     * @param queryMedicalHisId 病案首页加结算主单查询条件历史主键
     * @return 病案首页加结算主单查询条件历史
     */
    @Override
    public QueryMedicalHis selectQueryMedicalHisByQueryMedicalHisId(Long queryMedicalHisId) {
        return queryMedicalHisMapper.selectQueryMedicalHisByQueryMedicalHisId(queryMedicalHisId);
    }

    /**
     * 查询病案首页加结算主单查询条件历史列表
     *
     * @param queryMedicalHis 病案首页加结算主单查询条件历史
     * @return 病案首页加结算主单查询条件历史
     */
    @Override
    public List<QueryMedicalHis> selectQueryMedicalHisList(QueryMedicalHis queryMedicalHis) {
        return queryMedicalHisMapper.selectQueryMedicalHisList(queryMedicalHis);
    }

    /**
     * 新增病案首页加结算主单查询条件历史
     *
     * @param queryMedicalHis 病案首页加结算主单查询条件历史
     * @return 结果
     */
    @Override
    public int insertQueryMedicalHis(QueryMedicalHis queryMedicalHis) {
        return queryMedicalHisMapper.insertQueryMedicalHis(queryMedicalHis);
    }

    /**
     * 修改病案首页加结算主单查询条件历史
     *
     * @param queryMedicalHis 病案首页加结算主单查询条件历史
     * @return 结果
     */
    @Override
    public int updateQueryMedicalHis(QueryMedicalHis queryMedicalHis) {
        return queryMedicalHisMapper.updateQueryMedicalHis(queryMedicalHis);
    }

    /**
     * 批量删除病案首页加结算主单查询条件历史
     *
     * @param queryMedicalHisIds 需要删除的病案首页加结算主单查询条件历史主键
     * @return 结果
     */
    @Override
    public int deleteQueryMedicalHisByQueryMedicalHisIds(String queryMedicalHisIds) {
        return queryMedicalHisMapper.deleteQueryMedicalHisByQueryMedicalHisIds(Convert.toStrArray(queryMedicalHisIds));
    }

    /**
     * 删除病案首页加结算主单查询条件历史信息
     *
     * @param queryMedicalHisId 病案首页加结算主单查询条件历史主键
     * @return 结果
     */
    @Override
    public int deleteQueryMedicalHisByQueryMedicalHisId(Long queryMedicalHisId) {
        return queryMedicalHisMapper.deleteQueryMedicalHisByQueryMedicalHisId(queryMedicalHisId);
    }
}
