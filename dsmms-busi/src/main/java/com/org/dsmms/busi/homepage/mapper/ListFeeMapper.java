package com.org.dsmms.busi.homepage.mapper;

import java.util.List;

import com.org.dsmms.busi.homepage.domain.ListFee;
import org.apache.ibatis.annotations.Param;

/**
 * 收费明细Mapper接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface ListFeeMapper {
    /**
     * 查询收费明细
     *
     * @param listFeeId 收费明细主键
     * @return 收费明细
     */
    public ListFee selectListFeeByListFeeId(Long listFeeId);

    /**
     * 查询收费明细列表
     *
     * @param listFee 收费明细
     * @return 收费明细集合
     */
    public List<ListFee> selectListFeeList(ListFee listFee);

    /**
     * 新增收费明细
     *
     * @param listFee 收费明细
     * @return 结果
     */
    public int insertListFee(ListFee listFee);

    /**
     * 修改收费明细
     *
     * @param listFee 收费明细
     * @return 结果
     */
    public int updateListFee(ListFee listFee);

    /**
     * 删除收费明细
     *
     * @param listFeeId 收费明细主键
     * @return 结果
     */
    public int deleteListFeeByListFeeId(Long listFeeId);

    /**
     * 批量删除收费明细
     *
     * @param listFeeIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteListFeeByListFeeIds(String[] listFeeIds);

    /**
     * @description: 删除费用信息
     * @Param : admissionNo
     * @Date: 2023/6/26 17:14
     * @Return: void
     */
    void deleteListFeeByAdmission(@Param("admissionNo") String admissionNo);

    /**
     * @description: 审核用查询费用信息
     * @Param : admissionNo
     * @Date: 2023/6/26 17:12
     * @Return: List<ListFee>
     */
    List<ListFee> selectListFeeListAndFeeAttr(@Param("admissionNo") String admissionNo);
}
