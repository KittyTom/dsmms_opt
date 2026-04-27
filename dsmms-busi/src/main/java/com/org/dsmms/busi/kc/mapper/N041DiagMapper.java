package com.org.dsmms.busi.kc.mapper;

import com.org.dsmms.busi.kc.domain.N041Diag;

import java.util.List;

/**
 * 出院（在院）患者诊断Mapper接口
 *
 * @author Captain
 * @date 2023-12-03
 */
public interface N041DiagMapper {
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
     * 删除出院（在院）患者诊断
     *
     * @param n041DiagId 出院（在院）患者诊断主键
     * @return 结果
     */
    public int deleteN041DiagByN041DiagId(Long n041DiagId);

    /**
     * 批量删除出院（在院）患者诊断
     *
     * @param n041DiagIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteN041DiagByN041DiagIds(String[] n041DiagIds);
}
