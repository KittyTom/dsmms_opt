package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.QueryMedicalHis;

import java.util.List;

/**
 * 病案首页加结算主单查询条件历史Mapper接口
 *
 * @author Captain
 * @date 2023-09-06
 */
public interface QueryMedicalHisMapper {
    /**
     * 查询病案首页加结算主单查询条件历史
     *
     * @param queryMedicalHisId 病案首页加结算主单查询条件历史主键
     * @return 病案首页加结算主单查询条件历史
     */
    public QueryMedicalHis selectQueryMedicalHisByQueryMedicalHisId(Long queryMedicalHisId);

    /**
     * 查询病案首页加结算主单查询条件历史列表
     *
     * @param queryMedicalHis 病案首页加结算主单查询条件历史
     * @return 病案首页加结算主单查询条件历史集合
     */
    public List<QueryMedicalHis> selectQueryMedicalHisList(QueryMedicalHis queryMedicalHis);

    /**
     * 新增病案首页加结算主单查询条件历史
     *
     * @param queryMedicalHis 病案首页加结算主单查询条件历史
     * @return 结果
     */
    public int insertQueryMedicalHis(QueryMedicalHis queryMedicalHis);

    /**
     * 修改病案首页加结算主单查询条件历史
     *
     * @param queryMedicalHis 病案首页加结算主单查询条件历史
     * @return 结果
     */
    public int updateQueryMedicalHis(QueryMedicalHis queryMedicalHis);

    /**
     * 删除病案首页加结算主单查询条件历史
     *
     * @param queryMedicalHisId 病案首页加结算主单查询条件历史主键
     * @return 结果
     */
    public int deleteQueryMedicalHisByQueryMedicalHisId(Long queryMedicalHisId);

    /**
     * 批量删除病案首页加结算主单查询条件历史
     *
     * @param queryMedicalHisIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteQueryMedicalHisByQueryMedicalHisIds(String[] queryMedicalHisIds);
}
