package com.org.dsmms.busi.stat.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.stat.mapper.StatSettleListHisMapper;
import com.org.dsmms.busi.stat.domain.StatSettleListHis;
import com.org.dsmms.busi.stat.service.IStatSettleListHisService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 报统计结算清单数据Service业务层处理
 *
 * @author Captain
 * @date 2022-12-29
 */
@Service
public class StatSettleListHisServiceImpl implements IStatSettleListHisService {
    @Autowired
    private StatSettleListHisMapper statSettleListHisMapper;

    /**
     * 查询报统计结算清单数据
     *
     * @param statSettleListHisId 报统计结算清单数据主键
     * @return 报统计结算清单数据
     */
    @Override
    public StatSettleListHis selectStatSettleListHisByStatSettleListHisId(Long statSettleListHisId) {
        return statSettleListHisMapper.selectStatSettleListHisByStatSettleListHisId(statSettleListHisId);
    }

    /**
     * 查询报统计结算清单数据列表
     *
     * @param statSettleListHis 报统计结算清单数据
     * @return 报统计结算清单数据
     */
    @Override
    public List<StatSettleListHis> selectStatSettleListHisList(StatSettleListHis statSettleListHis) {
        return statSettleListHisMapper.selectStatSettleListHisList(statSettleListHis);
    }

    /**
     * 新增报统计结算清单数据
     *
     * @param statSettleListHis 报统计结算清单数据
     * @return 结果
     */
    @Override
    public int insertStatSettleListHis(StatSettleListHis statSettleListHis) {
        return statSettleListHisMapper.insertStatSettleListHis(statSettleListHis);
    }

    /**
     * 修改报统计结算清单数据
     *
     * @param statSettleListHis 报统计结算清单数据
     * @return 结果
     */
    @Override
    public int updateStatSettleListHis(StatSettleListHis statSettleListHis) {
        return statSettleListHisMapper.updateStatSettleListHis(statSettleListHis);
    }

    /**
     * 批量删除报统计结算清单数据
     *
     * @param statSettleListHisIds 需要删除的报统计结算清单数据主键
     * @return 结果
     */
    @Override
    public int deleteStatSettleListHisByStatSettleListHisIds(String statSettleListHisIds) {
        return statSettleListHisMapper.deleteStatSettleListHisByStatSettleListHisIds(Convert.toStrArray(statSettleListHisIds));
    }

    /**
     * 删除报统计结算清单数据信息
     *
     * @param statSettleListHisId 报统计结算清单数据主键
     * @return 结果
     */
    @Override
    public int deleteStatSettleListHisByStatSettleListHisId(Long statSettleListHisId) {
        return statSettleListHisMapper.deleteStatSettleListHisByStatSettleListHisId(statSettleListHisId);
    }
}
