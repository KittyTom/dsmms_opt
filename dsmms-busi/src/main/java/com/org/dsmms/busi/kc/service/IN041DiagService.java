package com.org.dsmms.busi.kc.service;

import com.org.dsmms.busi.kc.domain.N041Diag;

import java.util.List;

/**
 * 出院（在院）患者诊断Service接口
 *
 * @author Captain
 * @date 2023-12-03
 */
public interface IN041DiagService {
    /**
     * 查询出院（在院）患者诊断
     *
     * @param n041DiagId 出院（在院）患者诊断主键
     * @return 出院（在院）患者诊断
     */
    public N041Diag selectN041DiagByN041DiagId(Long n041DiagId);

    /**
     * 查询出院（在院）患者诊断列表
     *
     * @param n041Diag 出院（在院）患者诊断
     * @return 出院（在院）患者诊断集合
     */
    public List<N041Diag> selectN041DiagList(N041Diag n041Diag);

    /**
     * 新增出院（在院）患者诊断
     *
     * @param n041Diag 出院（在院）患者诊断
     * @return 结果
     */
    public int insertN041Diag(N041Diag n041Diag);

    /**
     * 修改出院（在院）患者诊断
     *
     * @param n041Diag 出院（在院）患者诊断
     * @return 结果
     */
    public int updateN041Diag(N041Diag n041Diag);

    /**
     * 批量删除出院（在院）患者诊断
     *
     * @param n041DiagIds 需要删除的出院（在院）患者诊断主键集合
     * @return 结果
     */
    public int deleteN041DiagByN041DiagIds(String n041DiagIds);

    /**
     * 删除出院（在院）患者诊断信息
     *
     * @param n041DiagId 出院（在院）患者诊断主键
     * @return 结果
     */
    public int deleteN041DiagByN041DiagId(Long n041DiagId);

    /**
     * @description:通过就诊记录号查询信息
     * @Param : id
     * @Date: 2023/12/20 17:05
     * @Return: List<N041Diag>
     */
    List<N041Diag> selectN041DiagByAaz217(Long id);
}
