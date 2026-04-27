package com.org.dsmms.busi.homepage.service;

import java.math.BigDecimal;
import java.util.List;

import com.org.dsmms.busi.homepage.domain.ListFee;
import com.org.dsmms.busi.homepage.vo.SettlementListDetailVo;
import com.org.dsmms.busi.model.homepage.vo.ListFeeVo;
import com.org.dsmms.busi.settl.vo.PayByFoundVo;

/**
 * 收费明细Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IListFeeService {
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
     * 批量删除收费明细
     *
     * @param listFeeIds 需要删除的收费明细主键集合
     * @return 结果
     */
    public int deleteListFeeByListFeeIds(String listFeeIds);

    /**
     * 删除收费明细信息
     *
     * @param listFeeId 收费明细主键
     * @return 结果
     */
    public int deleteListFeeByListFeeId(Long listFeeId);

    void updateListFeeAndExt(SettlementListDetailVo settlementListDetailVo);

    void deleteListFeeByAdmission(String admissionNo);

    /**
     * @description:处理统筹信息
     * @Param : listFeeVos
     * @Date: 2023/10/18 17:17
     * @Return: List<PayByFoundVo>
     */
    List<PayByFoundVo> dealListFeeToPayByFoundVo(List<ListFeeVo> listFeeVos);

    BigDecimal queryFee(String itemType, String admissionNo);

    //获取总费用专用接口
    ListFee selectListFeeByItemId(String admissionNo, String itemId);
}
