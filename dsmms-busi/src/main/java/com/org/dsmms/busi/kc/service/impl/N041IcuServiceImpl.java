package com.org.dsmms.busi.kc.service.impl;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.kc.domain.N041Icu;
import com.org.dsmms.busi.kc.domain.N041Icu;
import com.org.dsmms.busi.kc.mapper.N041IcuMapper;
import com.org.dsmms.busi.kc.service.IN041IcuService;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.ListUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 出院（在院）患者重症Service业务层处理
 *
 * @author Captain
 * @date 2023-12-03
 */
@Service
public class N041IcuServiceImpl implements IN041IcuService {
    @Autowired
    private N041IcuMapper n041IcuMapper;

    /**
     * 查询出院（在院）患者重症
     *
     * @param n041IcuId 出院（在院）患者重症主键
     * @return 出院（在院）患者重症
     */
    @Override
    public N041Icu selectN041IcuByN041IcuId(Long n041IcuId) {
        return n041IcuMapper.selectN041IcuByN041IcuId(n041IcuId);
    }

    /**
     * 查询出院（在院）患者重症列表
     *
     * @param n041Icu 出院（在院）患者重症
     * @return 出院（在院）患者重症
     */
    @Override
    public List<N041Icu> selectN041IcuList(N041Icu n041Icu) {
        return n041IcuMapper.selectN041IcuList(n041Icu);
    }

    /**
     * 新增出院（在院）患者重症
     *
     * @param n041Icu 出院（在院）患者重症
     * @return 结果
     */
    @Override
    public int insertN041Icu(N041Icu n041Icu) {
        return n041IcuMapper.insertN041Icu(n041Icu);
    }

    /**
     * 修改出院（在院）患者重症
     *
     * @param n041Icu 出院（在院）患者重症
     * @return 结果
     */
    @Override
    public int updateN041Icu(N041Icu n041Icu) {
        return n041IcuMapper.updateN041Icu(n041Icu);
    }

    /**
     * 批量删除出院（在院）患者重症
     *
     * @param n041IcuIds 需要删除的出院（在院）患者重症主键
     * @return 结果
     */
    @Override
    public int deleteN041IcuByN041IcuIds(String n041IcuIds) {
        return n041IcuMapper.deleteN041IcuByN041IcuIds(Convert.toStrArray(n041IcuIds));
    }

    /**
     * 删除出院（在院）患者重症信息
     *
     * @param n041IcuId 出院（在院）患者重症主键
     * @return 结果
     */
    @Override
    public int deleteN041IcuByN041IcuId(Long n041IcuId) {
        return n041IcuMapper.deleteN041IcuByN041IcuId(n041IcuId);
    }

    @Override
    public List<N041Icu> selectN041IcuByAaz217(Long id) {
        N041Icu queryIcu = new N041Icu();
        queryIcu.setAaz217(String.valueOf(id));
        queryIcu.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        List<N041Icu> n041Icus = this.selectN041IcuList(queryIcu);
        if (!ListUtil.isListEmpty(n041Icus)) {
            return n041Icus;
        } else {
            throw new RuntimeException("获取n401Icu报错");
        }

    }
}
