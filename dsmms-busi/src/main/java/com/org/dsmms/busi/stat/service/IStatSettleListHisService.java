package com.org.dsmms.busi.stat.service;

import java.util.List;

import com.org.dsmms.busi.stat.domain.StatSettleListHis;

/**
 * 报统计结算清单数据Service接口
 *
 * @author Captain
 * @date 2022-12-29
 */
public interface IStatSettleListHisService {
    /**
     * 查询报统计结算清单数据
     *
     * @param statSettleListHisId 报统计结算清单数据主键
     * @return 报统计结算清单数据
     */
    public StatSettleListHis selectStatSettleListHisByStatSettleListHisId(Long statSettleListHisId);

    /**
     * 查询报统计结算清单数据列表
     *
     * @param statSettleListHis 报统计结算清单数据
     * @return 报统计结算清单数据集合
     */
    public List<StatSettleListHis> selectStatSettleListHisList(StatSettleListHis statSettleListHis);

    /**
     * 新增报统计结算清单数据
     *
     * @param statSettleListHis 报统计结算清单数据
     * @return 结果
     */
    public int insertStatSettleListHis(StatSettleListHis statSettleListHis);

    /**
     * 修改报统计结算清单数据
     *
     * @param statSettleListHis 报统计结算清单数据
     * @return 结果
     */
    public int updateStatSettleListHis(StatSettleListHis statSettleListHis);

    /**
     * 批量删除报统计结算清单数据
     *
     * @param statSettleListHisIds 需要删除的报统计结算清单数据主键集合
     * @return 结果
     */
    public int deleteStatSettleListHisByStatSettleListHisIds(String statSettleListHisIds);

    /**
     * 删除报统计结算清单数据信息
     *
     * @param statSettleListHisId 报统计结算清单数据主键
     * @return 结果
     */
    public int deleteStatSettleListHisByStatSettleListHisId(Long statSettleListHisId);
}
