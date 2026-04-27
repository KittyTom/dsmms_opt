package com.org.dsmms.busi.homepage.service;

import java.util.List;

import com.org.dsmms.busi.homepage.domain.ListOperationDetail;

/**
 * 手术明细Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IListOperationDetailService {
    /**
     * 查询手术明细
     *
     * @param listOperationDetailId 手术明细主键
     * @return 手术明细
     */
    public ListOperationDetail selectListOperationDetailByListOperationDetailId(Long listOperationDetailId);

    /**
     * 查询手术明细列表
     *
     * @param listOperationDetail 手术明细
     * @return 手术明细集合
     */
    public List<ListOperationDetail> selectListOperationDetailList(ListOperationDetail listOperationDetail);

    /**
     * 新增手术明细
     *
     * @param listOperationDetail 手术明细
     * @return 结果
     */
    public int insertListOperationDetail(ListOperationDetail listOperationDetail);

    /**
     * 修改手术明细
     *
     * @param listOperationDetail 手术明细
     * @return 结果
     */
    public int updateListOperationDetail(ListOperationDetail listOperationDetail);

    /**
     * 批量删除手术明细
     *
     * @param listOperationDetailIds 需要删除的手术明细主键集合
     * @return 结果
     */
    public int deleteListOperationDetailByListOperationDetailIds(String listOperationDetailIds);

    /**
     * 删除手术明细信息
     *
     * @param listOperationDetailId 手术明细主键
     * @return 结果
     */
    public int deleteListOperationDetailByListOperationDetailId(Long listOperationDetailId);

    List<ListOperationDetail> selectListOperationDetailByHomePageIdANDAdmissionNo(String admissionNo);

    void deleteListOperationDetailByAdmissionNo(String admissionNo);

    /**
     * @description:校验手术详情信息
     * @Param : listOperationDetail
     * @Date: 2023/9/10 13:11
     * @Return: void
     */
    void checkListOperationDetail(ListOperationDetail listOperationDetail);

    List<ListOperationDetail> selectAllMainOperDetailList();

    ListOperationDetail isListOperExist(List<ListOperationDetail> listOperationDetails, String admissionNo);
}
