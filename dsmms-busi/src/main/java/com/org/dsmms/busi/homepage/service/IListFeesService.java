package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.ListFees;
import com.org.dsmms.busi.model.homepage.vo.ListFeeVo;

import java.util.List;
import java.util.Map;

/**
 * 费用明细Service接口
 *
 * @author Captain
 * @date 2023-09-05
 */
public interface IListFeesService {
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
     * 批量删除费用明细
     *
     * @param listFeeIds 需要删除的费用明细主键集合
     * @return 结果
     */
    public int deleteListFeesByListFeeIds(String listFeeIds);

    /**
     * 删除费用明细信息
     *
     * @param listFeeId 费用明细主键
     * @return 结果
     */
    public int deleteListFeesByListFeeId(Long listFeeId);

    /**
     * @description: 通过itemType查询费用信息
     * @Param : admissionNo
     * @Param : itemType
     * @Date: 2023/10/17 9:55
     * @Return: ListFee
     */
    ListFees selectListFeesByItemType(String admissionNo, String itemType);

    /**
     * @description: 查询总费用
     * @Param : admissionNo
     * @Param : itemType
     * @Date: 2023/10/17 9:55
     * @Return: ListFee
     */
    ListFees getTotalAmount(String admissionNo);

    /**
     * @return
     * @description: 通过itemType查询多条费用信息
     * @Param : admissionNo
     * @Param : itemType
     * @Date: 2023/10/17 9:55
     * @Return: ListFee
     */
    Map<String, ListFees> selectListFeesByItemTypes(String admissionNo, List<String> itemTypes);

    /**
     * @description: 获取ListFeeVo模型
     * @Param : admissionNo
     * @Date: 2023/10/17 11:14
     * @Return: List<ListFeeVo>
     */
    List<ListFeeVo> getListFeeVo(String admissionNo);

    /**
     * @description: 删除费用信息
     * @Param : admissionNo
     * @Date: 2023/10/20 15:08
     * @Return: void
     */
    void deleteListFeesByAdmissionNo(String admissionNo);
}
