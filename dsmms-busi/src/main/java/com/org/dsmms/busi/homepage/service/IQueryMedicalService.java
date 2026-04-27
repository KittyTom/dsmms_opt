package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.MedicalHomePage;
import com.org.dsmms.busi.homepage.domain.QueryMedical;

import java.util.List;
import java.util.Map;

/**
 * 病案首页加结算主单查询条件Service接口
 *
 * @author Captain
 * @date 2023-09-05
 */
public interface IQueryMedicalService {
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
     * 批量删除病案首页加结算主单查询条件
     *
     * @param queryMedicalIds 需要删除的病案首页加结算主单查询条件主键集合
     * @return 结果
     */
    public int deleteQueryMedicalByQueryMedicalIds(String queryMedicalIds);

    /**
     * 删除病案首页加结算主单查询条件信息
     *
     * @param queryMedicalId 病案首页加结算主单查询条件主键
     * @return 结果
     */
    public int deleteQueryMedicalByQueryMedicalId(Long queryMedicalId);

    /**
     * @description:创建默认queryMedical
     * @Param : data 数据集合
     * @Date: 2023/10/25 9:43
     * @Return: QueryMedical
     */
    public QueryMedical getQueryMedical(Map<String, Object> data);

    /**
     * @description:
     * @Param : medicalHomePage
     * @Date: 2023/10/25 10:09
     * @Return: Map<String, Object>
     */
    public Map<String, Object> getDataMap(MedicalHomePage medicalHomePage);

    /**
     * @description:生成queryMedical数据
     * @Param : medicalHomePage
     * @Date: 2023/10/25 10:55
     * @Return: QueryMedical
     */
    public QueryMedical addQueryMedical(MedicalHomePage medicalHomePage);

    /**
     * @description:修改queryMedical通过AdmissionNO
     * @Param : queryMedical
     * @Date: 2023/10/25 11:19
     * @Return: void
     */
    void updateQueryMedicalByAdmissionNo(QueryMedical queryMedical);
}
