package com.org.dsmms.busi.kc.service.impl;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.kc.domain.N041Main;
import com.org.dsmms.busi.kc.mapper.N041MainMapper;
import com.org.dsmms.busi.kc.service.IN041MainService;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.DateUtils;
import com.org.dsmms.common.utils.ListUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 出院（在院）患者主Service业务层处理
 *
 * @author Captain
 * @date 2023-12-03
 */
@Service
public class N041MainServiceImpl implements IN041MainService {
    @Autowired
    private N041MainMapper n041MainMapper;

    /**
     * 查询出院（在院）患者主
     *
     * @param n041MainId 出院（在院）患者主主键
     * @return 出院（在院）患者主
     */
    @Override
    public N041Main selectN041MainByN041MainId(Long n041MainId) {
        return n041MainMapper.selectN041MainByN041MainId(n041MainId);
    }

    /**
     * 查询出院（在院）患者主列表
     *
     * @param n041Main 出院（在院）患者主
     * @return 出院（在院）患者主
     */
    @Override
    public List<N041Main> selectN041MainList(N041Main n041Main) {
        return n041MainMapper.selectN041MainList(n041Main);
    }

    /**
     * 新增出院（在院）患者主
     *
     * @param n041Main 出院（在院）患者主
     * @return 结果
     */
    @Override
    public int insertN041Main(N041Main n041Main) {
        return n041MainMapper.insertN041Main(n041Main);
    }

    /**
     * 修改出院（在院）患者主
     *
     * @param n041Main 出院（在院）患者主
     * @return 结果
     */
    @Override
    public int updateN041Main(N041Main n041Main) {
        n041Main.setUpdateTime(DateUtils.getNowDate());
        return n041MainMapper.updateN041Main(n041Main);
    }

    /**
     * 批量删除出院（在院）患者主
     *
     * @param n041MainIds 需要删除的出院（在院）患者主主键
     * @return 结果
     */
    @Override
    public int deleteN041MainByN041MainIds(String n041MainIds) {
        return n041MainMapper.deleteN041MainByN041MainIds(Convert.toStrArray(n041MainIds));
    }

    /**
     * 删除出院（在院）患者主信息
     *
     * @param n041MainId 出院（在院）患者主主键
     * @return 结果
     */
    @Override
    public int deleteN041MainByN041MainId(Long n041MainId) {
        return n041MainMapper.deleteN041MainByN041MainId(n041MainId);
    }

    @Override
    public N041Main selectN041MainByAaz217(Long id) {
        N041Main queryMain = new N041Main();
        queryMain.setAaz217(String.valueOf(id));
        queryMain.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        List<N041Main> n041Mains = this.selectN041MainList(queryMain);
        if (!ListUtil.isListEmpty(n041Mains)) {
            return n041Mains.get(0);
        } else if (n041Mains.size() > 1) {
            throw new RuntimeException(id + "存在多条记录");
        } else {
            throw new RuntimeException("获取n401Main报错");
        }
    }
}
