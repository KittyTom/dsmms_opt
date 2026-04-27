package com.org.dsmms.busi.kc.service.impl;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.kc.domain.N041Fee;
import com.org.dsmms.busi.kc.domain.N041Operation;
import com.org.dsmms.busi.kc.mapper.N041FeeMapper;
import com.org.dsmms.busi.kc.service.IN041FeeService;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.ListUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 出院（在院）患者费用Service业务层处理
 *
 * @author Captain
 * @date 2023-12-03
 */
@Service
public class N041FeeServiceImpl implements IN041FeeService {
    @Autowired
    private N041FeeMapper n041FeeMapper;

    /**
     * 查询出院（在院）患者费用
     *
     * @param n041FeeId 出院（在院）患者费用主键
     * @return 出院（在院）患者费用
     */
    @Override
    public N041Fee selectN041FeeByN041FeeId(Long n041FeeId) {
        return n041FeeMapper.selectN041FeeByN041FeeId(n041FeeId);
    }

    /**
     * 查询出院（在院）患者费用列表
     *
     * @param n041Fee 出院（在院）患者费用
     * @return 出院（在院）患者费用
     */
    @Override
    public List<N041Fee> selectN041FeeList(N041Fee n041Fee) {
        return n041FeeMapper.selectN041FeeList(n041Fee);
    }

    /**
     * 新增出院（在院）患者费用
     *
     * @param n041Fee 出院（在院）患者费用
     * @return 结果
     */
    @Override
    public int insertN041Fee(N041Fee n041Fee) {
        return n041FeeMapper.insertN041Fee(n041Fee);
    }

    /**
     * 修改出院（在院）患者费用
     *
     * @param n041Fee 出院（在院）患者费用
     * @return 结果
     */
    @Override
    public int updateN041Fee(N041Fee n041Fee) {
        return n041FeeMapper.updateN041Fee(n041Fee);
    }

    /**
     * 批量删除出院（在院）患者费用
     *
     * @param n041FeeIds 需要删除的出院（在院）患者费用主键
     * @return 结果
     */
    @Override
    public int deleteN041FeeByN041FeeIds(String n041FeeIds) {
        return n041FeeMapper.deleteN041FeeByN041FeeIds(Convert.toStrArray(n041FeeIds));
    }

    /**
     * 删除出院（在院）患者费用信息
     *
     * @param n041FeeId 出院（在院）患者费用主键
     * @return 结果
     */
    @Override
    public int deleteN041FeeByN041FeeId(Long n041FeeId) {
        return n041FeeMapper.deleteN041FeeByN041FeeId(n041FeeId);
    }

    @Override
    public List<N041Fee> selectN041FeeByAaz217(Long id) {
        N041Fee queryFee = new N041Fee();
        queryFee.setAaz217(String.valueOf(id));
        queryFee.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        List<N041Fee> n041Fees = this.selectN041FeeList(queryFee);
        if (!ListUtil.isListEmpty(n041Fees)) {
            return n041Fees;
        } else {
            throw new RuntimeException("获取n401Fee报错");
        }

    }
}
