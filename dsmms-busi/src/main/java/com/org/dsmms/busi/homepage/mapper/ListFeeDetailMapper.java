package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.ListFeeDetail;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 费用明细详细Mapper接口
 *
 * @author Captain
 * @date 2023-09-21
 */
public interface ListFeeDetailMapper {
    /**
     * 查询费用明细详细
     *
     * @param listFeeDetailId 费用明细详细主键
     * @return 费用明细详细
     */
    public ListFeeDetail selectListFeeDetailByListFeeDetailId(Long listFeeDetailId);

    /**
     * 查询费用明细详细列表
     *
     * @param listFeeDetail 费用明细详细
     * @return 费用明细详细集合
     */
    public List<ListFeeDetail> selectListFeeDetailList(ListFeeDetail listFeeDetail);

    /**
     * 新增费用明细详细
     *
     * @param listFeeDetail 费用明细详细
     * @return 结果
     */
    public int insertListFeeDetail(ListFeeDetail listFeeDetail);

    /**
     * 修改费用明细详细
     *
     * @param listFeeDetail 费用明细详细
     * @return 结果
     */
    public int updateListFeeDetail(ListFeeDetail listFeeDetail);

    /**
     * 删除费用明细详细
     *
     * @param listFeeDetailId 费用明细详细主键
     * @return 结果
     */
    public int deleteListFeeDetailByListFeeDetailId(Long listFeeDetailId);

    /**
     * 批量删除费用明细详细
     *
     * @param listFeeDetailIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteListFeeDetailByListFeeDetailIds(String[] listFeeDetailIds);

    /**
     * @description:通过清单流水号查询所有的费用项目
     * @Param : admissionNo
     * @Date: 2024/1/12 13:05
     * @Return: List<ListFeeDetail>
     */
    List<ListFeeDetail> selectListFeeDetailByAdmission(@Param("admissionNo") String admissionNo);
}
