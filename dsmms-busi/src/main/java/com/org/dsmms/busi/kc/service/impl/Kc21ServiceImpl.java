package com.org.dsmms.busi.kc.service.impl;

import com.org.dsmms.busi.kc.domain.Kc21;
import com.org.dsmms.busi.kc.mapper.Kc21Mapper;
import com.org.dsmms.busi.kc.service.IKc21Service;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 参保人员住院信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-08
 */
@Service
public class Kc21ServiceImpl implements IKc21Service {
    @Autowired
    private Kc21Mapper kc21Mapper;

    /**
     * 查询参保人员住院信息
     *
     * @param kc21Id 参保人员住院信息主键
     * @return 参保人员住院信息
     */
    @Override
    public Kc21 selectKc21ByKc21Id(Long kc21Id) {
        return kc21Mapper.selectKc21ByKc21Id(kc21Id);
    }

    /**
     * 查询参保人员住院信息列表
     *
     * @param kc21 参保人员住院信息
     * @return 参保人员住院信息
     */
    @Override
    public List<Kc21> selectKc21List(Kc21 kc21) {
        return kc21Mapper.selectKc21List(kc21);
    }

    /**
     * 新增参保人员住院信息
     *
     * @param kc21 参保人员住院信息
     * @return 结果
     */
    @Override
    public int insertKc21(Kc21 kc21) {
        return kc21Mapper.insertKc21(kc21);
    }

    /**
     * 修改参保人员住院信息
     *
     * @param kc21 参保人员住院信息
     * @return 结果
     */
    @Override
    public int updateKc21(Kc21 kc21) {
        return kc21Mapper.updateKc21(kc21);
    }

    /**
     * 批量删除参保人员住院信息
     *
     * @param kc21Ids 需要删除的参保人员住院信息主键
     * @return 结果
     */
    @Override
    public int deleteKc21ByKc21Ids(String kc21Ids) {
        return kc21Mapper.deleteKc21ByKc21Ids(Convert.toStrArray(kc21Ids));
    }

    /**
     * 删除参保人员住院信息信息
     *
     * @param kc21Id 参保人员住院信息主键
     * @return 结果
     */
    @Override
    public int deleteKc21ByKc21Id(Long kc21Id) {
        return kc21Mapper.deleteKc21ByKc21Id(kc21Id);
    }
}
