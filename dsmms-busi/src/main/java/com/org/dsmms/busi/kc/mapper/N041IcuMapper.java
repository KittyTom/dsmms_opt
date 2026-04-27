package com.org.dsmms.busi.kc.mapper;

import com.org.dsmms.busi.kc.domain.N041Icu;

import java.util.List;

/**
 * 出院（在院）患者重症Mapper接口
 *
 * @author Captain
 * @date 2023-12-03
 */
public interface N041IcuMapper {
    /**
     * 查询出院（在院）患者重症
     *
     * @param n041IcuId 出院（在院）患者重症主键
     * @return 出院（在院）患者重症
     */
    public N041Icu selectN041IcuByN041IcuId(Long n041IcuId);

    /**
     * 查询出院（在院）患者重症列表
     *
     * @param n041Icu 出院（在院）患者重症
     * @return 出院（在院）患者重症集合
     */
    public List<N041Icu> selectN041IcuList(N041Icu n041Icu);

    /**
     * 新增出院（在院）患者重症
     *
     * @param n041Icu 出院（在院）患者重症
     * @return 结果
     */
    public int insertN041Icu(N041Icu n041Icu);

    /**
     * 修改出院（在院）患者重症
     *
     * @param n041Icu 出院（在院）患者重症
     * @return 结果
     */
    public int updateN041Icu(N041Icu n041Icu);

    /**
     * 删除出院（在院）患者重症
     *
     * @param n041IcuId 出院（在院）患者重症主键
     * @return 结果
     */
    public int deleteN041IcuByN041IcuId(Long n041IcuId);

    /**
     * 批量删除出院（在院）患者重症
     *
     * @param n041IcuIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteN041IcuByN041IcuIds(String[] n041IcuIds);
}
