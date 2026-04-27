package com.org.dsmms.busi.kc.service.impl;

import com.org.dsmms.busi.kc.domain.Kc22;
import com.org.dsmms.busi.kc.mapper.Kc22Mapper;
import com.org.dsmms.busi.kc.service.IKc22Service;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 参保人员医疗服务明细信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-08
 */
@Service
public class Kc22ServiceImpl implements IKc22Service {
    @Autowired
    private Kc22Mapper kc22Mapper;

    /**
     * 查询参保人员医疗服务明细信息
     *
     * @param kc22Id 参保人员医疗服务明细信息主键
     * @return 参保人员医疗服务明细信息
     */
    @Override
    public Kc22 selectKc22ByKc22Id(Long kc22Id) {
        return kc22Mapper.selectKc22ByKc22Id(kc22Id);
    }

    /**
     * 查询参保人员医疗服务明细信息列表
     *
     * @param kc22 参保人员医疗服务明细信息
     * @return 参保人员医疗服务明细信息
     */
    @Override
    public List<Kc22> selectKc22List(Kc22 kc22) {
        return kc22Mapper.selectKc22List(kc22);
    }

    /**
     * 新增参保人员医疗服务明细信息
     *
     * @param kc22 参保人员医疗服务明细信息
     * @return 结果
     */
    @Override
    public int insertKc22(Kc22 kc22) {
        return kc22Mapper.insertKc22(kc22);
    }

    /**
     * 修改参保人员医疗服务明细信息
     *
     * @param kc22 参保人员医疗服务明细信息
     * @return 结果
     */
    @Override
    public int updateKc22(Kc22 kc22) {
        return kc22Mapper.updateKc22(kc22);
    }

    /**
     * 批量删除参保人员医疗服务明细信息
     *
     * @param kc22Ids 需要删除的参保人员医疗服务明细信息主键
     * @return 结果
     */
    @Override
    public int deleteKc22ByKc22Ids(String kc22Ids) {
        return kc22Mapper.deleteKc22ByKc22Ids(Convert.toStrArray(kc22Ids));
    }

    /**
     * 删除参保人员医疗服务明细信息信息
     *
     * @param kc22Id 参保人员医疗服务明细信息主键
     * @return 结果
     */
    @Override
    public int deleteKc22ByKc22Id(Long kc22Id) {
        return kc22Mapper.deleteKc22ByKc22Id(kc22Id);
    }
}
