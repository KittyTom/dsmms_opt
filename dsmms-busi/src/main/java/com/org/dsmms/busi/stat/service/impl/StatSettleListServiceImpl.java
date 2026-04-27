package com.org.dsmms.busi.stat.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.stat.mapper.StatSettleListMapper;
import com.org.dsmms.busi.stat.domain.StatSettleList;
import com.org.dsmms.busi.stat.service.IStatSettleListService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 报统计结算清单数据Service业务层处理
 *
 * @author Captain
 * @date 2022-12-29
 */
@Service
public class StatSettleListServiceImpl implements IStatSettleListService {
    @Autowired
    private StatSettleListMapper statSettleListMapper;

    /**
     * 查询报统计结算清单数据
     *
     * @param statSettleListId 报统计结算清单数据主键
     * @return 报统计结算清单数据
     */
    @Override
    public StatSettleList selectStatSettleListByStatSettleListId(Long statSettleListId) {
        return statSettleListMapper.selectStatSettleListByStatSettleListId(statSettleListId);
    }

    /**
     * 查询报统计结算清单数据列表
     *
     * @param statSettleList 报统计结算清单数据
     * @return 报统计结算清单数据
     */
    @Override
    public List<StatSettleList> selectStatSettleListList(StatSettleList statSettleList) {
        return statSettleListMapper.selectStatSettleListList(statSettleList);
    }

    /**
     * 新增报统计结算清单数据
     *
     * @param statSettleList 报统计结算清单数据
     * @return 结果
     */
    @Override
    public int insertStatSettleList(StatSettleList statSettleList) {
        return statSettleListMapper.insertStatSettleList(statSettleList);
    }

    /**
     * 修改报统计结算清单数据
     *
     * @param statSettleList 报统计结算清单数据
     * @return 结果
     */
    @Override
    public int updateStatSettleList(StatSettleList statSettleList) {
        return statSettleListMapper.updateStatSettleList(statSettleList);
    }

    /**
     * 批量删除报统计结算清单数据
     *
     * @param statSettleListIds 需要删除的报统计结算清单数据主键
     * @return 结果
     */
    @Override
    public int deleteStatSettleListByStatSettleListIds(String statSettleListIds) {
        return statSettleListMapper.deleteStatSettleListByStatSettleListIds(Convert.toStrArray(statSettleListIds));
    }

    /**
     * 删除报统计结算清单数据信息
     *
     * @param statSettleListId 报统计结算清单数据主键
     * @return 结果
     */
    @Override
    public int deleteStatSettleListByStatSettleListId(Long statSettleListId) {
        return statSettleListMapper.deleteStatSettleListByStatSettleListId(statSettleListId);
    }
}
