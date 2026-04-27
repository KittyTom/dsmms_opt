package com.org.dsmms.busi.stat.service;

import java.util.List;

import com.org.dsmms.busi.stat.domain.StatSettleList;

/**
 * 报统计结算清单数据Service接口
 *
 * @author Captain
 * @date 2022-12-29
 */
public interface IStatSettleListService {
    /**
     * 查询报统计结算清单数据
     *
     * @param statSettleListId 报统计结算清单数据主键
     * @return 报统计结算清单数据
     */
    public StatSettleList selectStatSettleListByStatSettleListId(Long statSettleListId);

    /**
     * 查询报统计结算清单数据列表
     *
     * @param statSettleList 报统计结算清单数据
     * @return 报统计结算清单数据集合
     */
    public List<StatSettleList> selectStatSettleListList(StatSettleList statSettleList);

    /**
     * 新增报统计结算清单数据
     *
     * @param statSettleList 报统计结算清单数据
     * @return 结果
     */
    public int insertStatSettleList(StatSettleList statSettleList);

    /**
     * 修改报统计结算清单数据
     *
     * @param statSettleList 报统计结算清单数据
     * @return 结果
     */
    public int updateStatSettleList(StatSettleList statSettleList);

    /**
     * 批量删除报统计结算清单数据
     *
     * @param statSettleListIds 需要删除的报统计结算清单数据主键集合
     * @return 结果
     */
    public int deleteStatSettleListByStatSettleListIds(String statSettleListIds);

    /**
     * 删除报统计结算清单数据信息
     *
     * @param statSettleListId 报统计结算清单数据主键
     * @return 结果
     */
    public int deleteStatSettleListByStatSettleListId(Long statSettleListId);
}
