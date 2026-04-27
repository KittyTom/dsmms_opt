package com.org.dsmms.busi.kc.service.impl;

import com.org.dsmms.busi.kc.domain.Kc24;
import com.org.dsmms.busi.kc.mapper.Kc24Mapper;
import com.org.dsmms.busi.kc.service.IKc24Service;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 参保人员住院结算信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-08
 */
@Service
public class Kc24ServiceImpl implements IKc24Service {
    @Autowired
    private Kc24Mapper kc24Mapper;

    /**
     * 查询参保人员住院结算信息
     *
     * @param kc24Id 参保人员住院结算信息主键
     * @return 参保人员住院结算信息
     */
    @Override
    public Kc24 selectKc24ByKc24Id(Long kc24Id) {
        return kc24Mapper.selectKc24ByKc24Id(kc24Id);
    }

    /**
     * 查询参保人员住院结算信息列表
     *
     * @param kc24 参保人员住院结算信息
     * @return 参保人员住院结算信息
     */
    @Override
    public List<Kc24> selectKc24List(Kc24 kc24) {
        return kc24Mapper.selectKc24List(kc24);
    }

    /**
     * 新增参保人员住院结算信息
     *
     * @param kc24 参保人员住院结算信息
     * @return 结果
     */
    @Override
    public int insertKc24(Kc24 kc24) {
        return kc24Mapper.insertKc24(kc24);
    }

    /**
     * 修改参保人员住院结算信息
     *
     * @param kc24 参保人员住院结算信息
     * @return 结果
     */
    @Override
    public int updateKc24(Kc24 kc24) {
        return kc24Mapper.updateKc24(kc24);
    }

    /**
     * 批量删除参保人员住院结算信息
     *
     * @param kc24Ids 需要删除的参保人员住院结算信息主键
     * @return 结果
     */
    @Override
    public int deleteKc24ByKc24Ids(String kc24Ids) {
        return kc24Mapper.deleteKc24ByKc24Ids(Convert.toStrArray(kc24Ids));
    }

    /**
     * 删除参保人员住院结算信息信息
     *
     * @param kc24Id 参保人员住院结算信息主键
     * @return 结果
     */
    @Override
    public int deleteKc24ByKc24Id(Long kc24Id) {
        return kc24Mapper.deleteKc24ByKc24Id(kc24Id);
    }
}
