package com.org.dsmms.busi.kc.mapper;

import com.org.dsmms.busi.kc.domain.N041Main;

import java.util.List;

/**
 * 出院（在院）患者主Mapper接口
 *
 * @author Captain
 * @date 2023-12-03
 */
public interface N041MainMapper {
    /**
     * 查询出院（在院）患者主
     *
     * @param n041MainId 出院（在院）患者主主键
     * @return 出院（在院）患者主
     */
    public N041Main selectN041MainByN041MainId(Long n041MainId);

    /**
     * 查询出院（在院）患者主列表
     *
     * @param n041Main 出院（在院）患者主
     * @return 出院（在院）患者主集合
     */
    public List<N041Main> selectN041MainList(N041Main n041Main);

    /**
     * 新增出院（在院）患者主
     *
     * @param n041Main 出院（在院）患者主
     * @return 结果
     */
    public int insertN041Main(N041Main n041Main);

    /**
     * 修改出院（在院）患者主
     *
     * @param n041Main 出院（在院）患者主
     * @return 结果
     */
    public int updateN041Main(N041Main n041Main);

    /**
     * 删除出院（在院）患者主
     *
     * @param n041MainId 出院（在院）患者主主键
     * @return 结果
     */
    public int deleteN041MainByN041MainId(Long n041MainId);

    /**
     * 批量删除出院（在院）患者主
     *
     * @param n041MainIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteN041MainByN041MainIds(String[] n041MainIds);
}
