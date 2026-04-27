package com.org.dsmms.busi.kc.service.impl;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.kc.domain.Kc22N041;
import com.org.dsmms.busi.kc.domain.N041Icu;
import com.org.dsmms.busi.kc.mapper.Kc22N041Mapper;
import com.org.dsmms.busi.kc.service.IKc22N041Service;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.ListUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 出院（在院）患者费用明细信息Service业务层处理
 *
 * @author Captain
 * @date 2023-12-03
 */
@Service
public class Kc22N041ServiceImpl implements IKc22N041Service {
    @Autowired
    private Kc22N041Mapper kc22N041Mapper;

    /**
     * 查询出院（在院）患者费用明细信息
     *
     * @param kc22N041Id 出院（在院）患者费用明细信息主键
     * @return 出院（在院）患者费用明细信息
     */
    @Override
    public Kc22N041 selectKc22N041ByKc22N041Id(Long kc22N041Id) {
        return kc22N041Mapper.selectKc22N041ByKc22N041Id(kc22N041Id);
    }

    /**
     * 查询出院（在院）患者费用明细信息列表
     *
     * @param kc22N041 出院（在院）患者费用明细信息
     * @return 出院（在院）患者费用明细信息
     */
    @Override
    public List<Kc22N041> selectKc22N041List(Kc22N041 kc22N041) {
        return kc22N041Mapper.selectKc22N041List(kc22N041);
    }

    /**
     * 新增出院（在院）患者费用明细信息
     *
     * @param kc22N041 出院（在院）患者费用明细信息
     * @return 结果
     */
    @Override
    public int insertKc22N041(Kc22N041 kc22N041) {
        return kc22N041Mapper.insertKc22N041(kc22N041);
    }

    /**
     * 修改出院（在院）患者费用明细信息
     *
     * @param kc22N041 出院（在院）患者费用明细信息
     * @return 结果
     */
    @Override
    public int updateKc22N041(Kc22N041 kc22N041) {
        return kc22N041Mapper.updateKc22N041(kc22N041);
    }

    /**
     * 批量删除出院（在院）患者费用明细信息
     *
     * @param kc22N041Ids 需要删除的出院（在院）患者费用明细信息主键
     * @return 结果
     */
    @Override
    public int deleteKc22N041ByKc22N041Ids(String kc22N041Ids) {
        return kc22N041Mapper.deleteKc22N041ByKc22N041Ids(Convert.toStrArray(kc22N041Ids));
    }

    /**
     * 删除出院（在院）患者费用明细信息信息
     *
     * @param kc22N041Id 出院（在院）患者费用明细信息主键
     * @return 结果
     */
    @Override
    public int deleteKc22N041ByKc22N041Id(Long kc22N041Id) {
        return kc22N041Mapper.deleteKc22N041ByKc22N041Id(kc22N041Id);
    }

    @Override
    public List<Kc22N041> selectKc22N041ByAaz217(Long id) {
        Kc22N041 queryN041= new Kc22N041();
        queryN041.setAaz217(String.valueOf(id));
        queryN041.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        List<Kc22N041> kc22N041s = this.selectKc22N041List(queryN041);
        if (!ListUtil.isListEmpty(kc22N041s)) {
            return kc22N041s;
        } else {
            throw new RuntimeException("获取n401Icu报错");
        }

    }
}
