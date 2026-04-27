package com.org.dsmms.busi.kc.service.impl;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.kc.domain.N041Diag;
import com.org.dsmms.busi.kc.domain.N041Operation;
import com.org.dsmms.busi.kc.mapper.N041OperationMapper;
import com.org.dsmms.busi.kc.service.IN041OperationService;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.ListUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 出院（在院）患者手术Service业务层处理
 *
 * @author Captain
 * @date 2023-12-03
 */
@Service
public class N041OperationServiceImpl implements IN041OperationService {
    @Autowired
    private N041OperationMapper n041OperationMapper;

    /**
     * 查询出院（在院）患者手术
     *
     * @param n041OperationId 出院（在院）患者手术主键
     * @return 出院（在院）患者手术
     */
    @Override
    public N041Operation selectN041OperationByN041OperationId(Long n041OperationId) {
        return n041OperationMapper.selectN041OperationByN041OperationId(n041OperationId);
    }

    /**
     * 查询出院（在院）患者手术列表
     *
     * @param n041Operation 出院（在院）患者手术
     * @return 出院（在院）患者手术
     */
    @Override
    public List<N041Operation> selectN041OperationList(N041Operation n041Operation) {
        return n041OperationMapper.selectN041OperationList(n041Operation);
    }

    /**
     * 新增出院（在院）患者手术
     *
     * @param n041Operation 出院（在院）患者手术
     * @return 结果
     */
    @Override
    public int insertN041Operation(N041Operation n041Operation) {
        return n041OperationMapper.insertN041Operation(n041Operation);
    }

    /**
     * 修改出院（在院）患者手术
     *
     * @param n041Operation 出院（在院）患者手术
     * @return 结果
     */
    @Override
    public int updateN041Operation(N041Operation n041Operation) {
        return n041OperationMapper.updateN041Operation(n041Operation);
    }

    /**
     * 批量删除出院（在院）患者手术
     *
     * @param n041OperationIds 需要删除的出院（在院）患者手术主键
     * @return 结果
     */
    @Override
    public int deleteN041OperationByN041OperationIds(String n041OperationIds) {
        return n041OperationMapper.deleteN041OperationByN041OperationIds(Convert.toStrArray(n041OperationIds));
    }

    /**
     * 删除出院（在院）患者手术信息
     *
     * @param n041OperationId 出院（在院）患者手术主键
     * @return 结果
     */
    @Override
    public int deleteN041OperationByN041OperationId(Long n041OperationId) {
        return n041OperationMapper.deleteN041OperationByN041OperationId(n041OperationId);
    }

    @Override
    public List<N041Operation> selectN041OperationByAaz217(Long id) {
        N041Operation queryOper = new N041Operation();
        queryOper.setAaz217(String.valueOf(id));
        queryOper.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        List<N041Operation> n041Operations = this.selectN041OperationList(queryOper);
        if (!ListUtil.isListEmpty(n041Operations)) {
            return n041Operations;
        } else {
            throw new RuntimeException("获取n401Oper报错");
        }

    }
}
