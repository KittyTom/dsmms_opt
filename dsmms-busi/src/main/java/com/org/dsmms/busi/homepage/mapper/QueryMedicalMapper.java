package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.QueryMedical;

import java.util.List;

/**
 * 病案首页加结算主单查询条件Mapper接口
 *
 * @author Captain
 * @date 2023-09-05
 */
public interface QueryMedicalMapper {
    /**
     * 查询病案首页加结算主单查询条件
     *
     * @param queryMedicalId 病案首页加结算主单查询条件主键
     * @return 病案首页加结算主单查询条件
     */
    public QueryMedical selectQueryMedicalByQueryMedicalId(Long queryMedicalId);

    /**
     * 查询病案首页加结算主单查询条件列表
     *
     * @param queryMedical 病案首页加结算主单查询条件
     * @return 病案首页加结算主单查询条件集合
     */
    public List<QueryMedical> selectQueryMedicalList(QueryMedical queryMedical);

    /**
     * 新增病案首页加结算主单查询条件
     *
     * @param queryMedical 病案首页加结算主单查询条件
     * @return 结果
     */
    public int insertQueryMedical(QueryMedical queryMedical);

    /**
     * 修改病案首页加结算主单查询条件
     *
     * @param queryMedical 病案首页加结算主单查询条件
     * @return 结果
     */
    public int updateQueryMedical(QueryMedical queryMedical);

    /**
     * 删除病案首页加结算主单查询条件
     *
     * @param queryMedicalId 病案首页加结算主单查询条件主键
     * @return 结果
     */
    public int deleteQueryMedicalByQueryMedicalId(Long queryMedicalId);

    /**
     * 批量删除病案首页加结算主单查询条件
     *
     * @param queryMedicalIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteQueryMedicalByQueryMedicalIds(String[] queryMedicalIds);

    /**
     * @description:修改queryMedical通过admissionNo
     * @Param : queryMedical
     * @Date: 2023/10/25 11:20
     * @Return: void
     */
    void updateQueryMedicalByAdmissionNo(QueryMedical queryMedical);
}
