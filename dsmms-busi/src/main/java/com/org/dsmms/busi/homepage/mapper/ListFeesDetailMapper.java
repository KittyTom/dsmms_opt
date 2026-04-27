package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.ListFeesDetail;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 费用明细信息记录Mapper接口
 *
 * @author Captain
 * @date 2023-12-26
 */
public interface ListFeesDetailMapper {
    /**
     * 查询费用明细信息记录
     *
     * @param listFeesDetailId 费用明细信息记录主键
     * @return 费用明细信息记录
     */
    public ListFeesDetail selectListFeesDetailByListFeesDetailId(Long listFeesDetailId);

    /**
     * 查询费用明细信息记录列表
     *
     * @param listFeesDetail 费用明细信息记录
     * @return 费用明细信息记录集合
     */
    public List<ListFeesDetail> selectListFeesDetailList(ListFeesDetail listFeesDetail);

    /**
     * 新增费用明细信息记录
     *
     * @param listFeesDetail 费用明细信息记录
     * @return 结果
     */
    public int insertListFeesDetail(ListFeesDetail listFeesDetail);

    /**
     * 修改费用明细信息记录
     *
     * @param listFeesDetail 费用明细信息记录
     * @return 结果
     */
    public int updateListFeesDetail(ListFeesDetail listFeesDetail);

    /**
     * 删除费用明细信息记录
     *
     * @param listFeesDetailId 费用明细信息记录主键
     * @return 结果
     */
    public int deleteListFeesDetailByListFeesDetailId(Long listFeesDetailId);

    /**
     * 批量删除费用明细信息记录
     *
     * @param listFeesDetailIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteListFeesDetailByListFeesDetailIds(String[] listFeesDetailIds);

    /**
     * @description:通过清单流水号查询所有费用项目
     * @Param : admissionNo
     * @Date: 2024/1/12 13:22
     * @Return: List<ListFeesDetail>
     */
    List<ListFeesDetail> selectListFeesDetailByAdmission(@Param("admissionNo") String admissionNo);
}
