package com.org.dsmms.busi.homepage.service;

import java.util.List;

import com.org.dsmms.busi.homepage.domain.ListOperation;

/**
 * 手术列Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IListOperationService {
    /**
     * 查询手术列
     *
     * @param listOperationId 手术列主键
     * @return 手术列
     */
    public ListOperation selectListOperationByListOperationId(Long listOperationId);

    /**
     * 查询手术列列表
     *
     * @param listOperation 手术列
     * @return 手术列集合
     */
    public List<ListOperation> selectListOperationList(ListOperation listOperation);

    /**
     * 新增手术列
     *
     * @param listOperation 手术列
     * @return 结果
     */
    public int insertListOperation(ListOperation listOperation);

    /**
     * 修改手术列
     *
     * @param listOperation 手术列
     * @return 结果
     */
    public int updateListOperation(ListOperation listOperation);

    /**
     * 批量删除手术列
     *
     * @param listOperationIds 需要删除的手术列主键集合
     * @return 结果
     */
    public int deleteListOperationByListOperationIds(String listOperationIds);

    /**
     * 删除手术列信息
     *
     * @param listOperationId 手术列主键
     * @return 结果
     */
    public int deleteListOperationByListOperationId(Long listOperationId);

    List<ListOperation> selectListOperationByHomePageIdANDAdmissionNo(String admissionNo);

    void deleteListOperationByAdmissionNo(String admissionNo);

    /**
     * @description:校验手术字段
     * @Param : listOperation
     * @Date: 2023/9/10 13:11
     * @Return: void
     */
    void checklistOperation(ListOperation listOperation);
}
