package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.ListFees;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 费用明细Mapper接口
 *
 * @author Captain
 * @date 2023-09-05
 */
public interface ListFeesMapper {
    /**
     * 查询费用明细
     *
     * @param listFeeId 费用明细主键
     * @return 费用明细
     */
    public ListFees selectListFeesByListFeeId(Long listFeeId);

    /**
     * 查询费用明细列表
     *
     * @param listFees 费用明细
     * @return 费用明细集合
     */
    public List<ListFees> selectListFeesList(ListFees listFees);

    /**
     * 新增费用明细
     *
     * @param listFees 费用明细
     * @return 结果
     */
    public int insertListFees(ListFees listFees);

    /**
     * 修改费用明细
     *
     * @param listFees 费用明细
     * @return 结果
     */
    public int updateListFees(ListFees listFees);

    /**
     * 删除费用明细
     *
     * @param listFeeId 费用明细主键
     * @return 结果
     */
    public int deleteListFeesByListFeeId(Long listFeeId);

    /**
     * 批量删除费用明细
     *
     * @param listFeeIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteListFeesByListFeeIds(String[] listFeeIds);

    /**
     * @description: 查询多条费用结果
     * @Param : admissionNo
     * @Param : itemTypes
     * @Date: 2023/10/17 10:07
     * @Return: List<ListFees>
     */
    List<ListFees> selectListFeesListByItemTypes(@Param("admissionNo") String admissionNo, @Param("itemTypes") List<String> itemTypes);

    /**
     * @description:删除费用信息
     * @Param : admissionNo
     * @Date: 2023/10/20 15:08
     * @Return: void
     */
    void deleteListFeesByAdmissionNo(@Param("admissionNo") String admissionNo);

    /**
     * @description:查询费用信息
     * @Param : admissionNo
     * @Date: 2024/1/12 14:13
     * @Return: List<ListFees>
     */
    List<ListFees> selectListFeesListByAdmissionNo(@Param("admissionNo") String admissionNo);
}
