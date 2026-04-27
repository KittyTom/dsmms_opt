package com.org.dsmms.busi.homepage.mapper;

import java.util.List;

import com.org.dsmms.busi.homepage.domain.ListOperationDetail;
import org.apache.ibatis.annotations.Param;

/**
 * 手术明细Mapper接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface ListOperationDetailMapper {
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
     * 删除手术明细
     *
     * @param listOperationDetailId 手术明细主键
     * @return 结果
     */
    public int deleteListOperationDetailByListOperationDetailId(Long listOperationDetailId);

    /**
     * 批量删除手术明细
     *
     * @param listOperationDetailIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteListOperationDetailByListOperationDetailIds(String[] listOperationDetailIds);

    List<ListOperationDetail> selectListOperationDetailByHomePageIdANDAdmissionNo(@Param("admissionNo") String admissionNo);

    void deleteListOperationDetailByAdmissionNo(@Param("admissionNo") String admissionNo);

    List<ListOperationDetail> selectAllMainOperDetailList();
}
