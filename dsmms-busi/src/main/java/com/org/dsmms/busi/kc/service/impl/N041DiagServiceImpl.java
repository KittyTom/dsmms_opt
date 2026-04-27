package com.org.dsmms.busi.kc.service.impl;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.kc.domain.N041Diag;
import com.org.dsmms.busi.kc.domain.N041Main;
import com.org.dsmms.busi.kc.mapper.N041DiagMapper;
import com.org.dsmms.busi.kc.service.IN041DiagService;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.ListUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 出院（在院）患者诊断Service业务层处理
 *
 * @author Captain
 * @date 2023-12-03
 */
@Service
public class N041DiagServiceImpl implements IN041DiagService {
    @Autowired
    private N041DiagMapper n041DiagMapper;

    /**
     * 查询出院（在院）患者诊断
     *
     * @param n041DiagId 出院（在院）患者诊断主键
     * @return 出院（在院）患者诊断
     */
    @Override
    public N041Diag selectN041DiagByN041DiagId(Long n041DiagId) {
        return n041DiagMapper.selectN041DiagByN041DiagId(n041DiagId);
    }

    /**
     * 查询出院（在院）患者诊断列表
     *
     * @param n041Diag 出院（在院）患者诊断
     * @return 出院（在院）患者诊断
     */
    @Override
    public List<N041Diag> selectN041DiagList(N041Diag n041Diag) {
        return n041DiagMapper.selectN041DiagList(n041Diag);
    }

    /**
     * 新增出院（在院）患者诊断
     *
     * @param n041Diag 出院（在院）患者诊断
     * @return 结果
     */
    @Override
    public int insertN041Diag(N041Diag n041Diag) {
        return n041DiagMapper.insertN041Diag(n041Diag);
    }

    /**
     * 修改出院（在院）患者诊断
     *
     * @param n041Diag 出院（在院）患者诊断
     * @return 结果
     */
    @Override
    public int updateN041Diag(N041Diag n041Diag) {
        return n041DiagMapper.updateN041Diag(n041Diag);
    }

    /**
     * 批量删除出院（在院）患者诊断
     *
     * @param n041DiagIds 需要删除的出院（在院）患者诊断主键
     * @return 结果
     */
    @Override
    public int deleteN041DiagByN041DiagIds(String n041DiagIds) {
        return n041DiagMapper.deleteN041DiagByN041DiagIds(Convert.toStrArray(n041DiagIds));
    }

    /**
     * 删除出院（在院）患者诊断信息
     *
     * @param n041DiagId 出院（在院）患者诊断主键
     * @return 结果
     */
    @Override
    public int deleteN041DiagByN041DiagId(Long n041DiagId) {
        return n041DiagMapper.deleteN041DiagByN041DiagId(n041DiagId);
    }

    @Override
    public List<N041Diag> selectN041DiagByAaz217(Long id) {
        N041Diag queryDiag = new N041Diag();
        queryDiag.setAaz217(String.valueOf(id));
        queryDiag.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        List<N041Diag> n041Diags = this.selectN041DiagList(queryDiag);
        if (!ListUtil.isListEmpty(n041Diags)) {
            return n041Diags;
        }  else {
            throw new RuntimeException("获取n401Diag报错");
        }
    }
}
