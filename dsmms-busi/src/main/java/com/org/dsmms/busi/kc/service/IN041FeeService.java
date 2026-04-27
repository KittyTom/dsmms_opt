package com.org.dsmms.busi.kc.service;

import com.org.dsmms.busi.kc.domain.N041Fee;

import java.util.List;

/**
 * 出院（在院）患者费用Service接口
 *
 * @author Captain
 * @date 2023-12-03
 */
public interface IN041FeeService {
    /**
     * 查询出院（在院）患者费用
     *
     * @param n041FeeId 出院（在院）患者费用主键
     * @return 出院（在院）患者费用
     */
    public N041Fee selectN041FeeByN041FeeId(Long n041FeeId);

    /**
     * 查询出院（在院）患者费用列表
     *
     * @param n041Fee 出院（在院）患者费用
     * @return 出院（在院）患者费用集合
     */
    public List<N041Fee> selectN041FeeList(N041Fee n041Fee);

    /**
     * 新增出院（在院）患者费用
     *
     * @param n041Fee 出院（在院）患者费用
     * @return 结果
     */
    public int insertN041Fee(N041Fee n041Fee);

    /**
     * 修改出院（在院）患者费用
     *
     * @param n041Fee 出院（在院）患者费用
     * @return 结果
     */
    public int updateN041Fee(N041Fee n041Fee);

    /**
     * 批量删除出院（在院）患者费用
     *
     * @param n041FeeIds 需要删除的出院（在院）患者费用主键集合
     * @return 结果
     */
    public int deleteN041FeeByN041FeeIds(String n041FeeIds);

    /**
     * 删除出院（在院）患者费用信息
     *
     * @param n041FeeId 出院（在院）患者费用主键
     * @return 结果
     */
    public int deleteN041FeeByN041FeeId(Long n041FeeId);

    /**
     * @description:通过就诊记录号查询信息
     * @Param : id
     * @Date: 2023/12/20 17:06
     * @Return: List<N041Fee>
     */
    List<N041Fee> selectN041FeeByAaz217(Long id);
}
