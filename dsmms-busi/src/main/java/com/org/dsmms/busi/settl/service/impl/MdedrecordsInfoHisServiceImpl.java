package com.org.dsmms.busi.settl.service.impl;


import com.org.dsmms.busi.settl.domain.MdedrecordsInfoHis;
import com.org.dsmms.busi.settl.mapper.MdedrecordsInfoHisMapper;
import com.org.dsmms.busi.settl.service.IMdedrecordsInfoHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 病案首页基本信息历史Service业务层处理
 *
 * @author Captain
 * @date 2024-12-29
 */
@Service
public class MdedrecordsInfoHisServiceImpl implements IMdedrecordsInfoHisService {
    @Autowired
    private MdedrecordsInfoHisMapper mdedrecordsInfoHisMapper;

    /**
     * 查询病案首页基本信息历史
     *
     * @param mdedrecordsInfoHisId 病案首页基本信息历史主键
     * @return 病案首页基本信息历史
     */
    @Override
    public MdedrecordsInfoHis selectMdedrecordsInfoHisByMdedrecordsInfoHisId(Long mdedrecordsInfoHisId) {
        return mdedrecordsInfoHisMapper.selectMdedrecordsInfoHisByMdedrecordsInfoHisId(mdedrecordsInfoHisId);
    }

    /**
     * 查询病案首页基本信息历史列表
     *
     * @param mdedrecordsInfoHis 病案首页基本信息历史
     * @return 病案首页基本信息历史
     */
    @Override
    public List<MdedrecordsInfoHis> selectMdedrecordsInfoHisList(MdedrecordsInfoHis mdedrecordsInfoHis) {
        return mdedrecordsInfoHisMapper.selectMdedrecordsInfoHisList(mdedrecordsInfoHis);
    }

    /**
     * 新增病案首页基本信息历史
     *
     * @param mdedrecordsInfoHis 病案首页基本信息历史
     * @return 结果
     */
    @Override
    public int insertMdedrecordsInfoHis(MdedrecordsInfoHis mdedrecordsInfoHis) {
        return mdedrecordsInfoHisMapper.insertMdedrecordsInfoHis(mdedrecordsInfoHis);
    }

    /**
     * 修改病案首页基本信息历史
     *
     * @param mdedrecordsInfoHis 病案首页基本信息历史
     * @return 结果
     */
    @Override
    public int updateMdedrecordsInfoHis(MdedrecordsInfoHis mdedrecordsInfoHis) {
        return mdedrecordsInfoHisMapper.updateMdedrecordsInfoHis(mdedrecordsInfoHis);
    }

    /**
     * 批量删除病案首页基本信息历史
     *
     * @param mdedrecordsInfoHisIds 需要删除的病案首页基本信息历史主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsInfoHisByMdedrecordsInfoHisIds(String mdedrecordsInfoHisIds) {
        return mdedrecordsInfoHisMapper.deleteMdedrecordsInfoHisByMdedrecordsInfoHisIds(Convert.toStrArray(mdedrecordsInfoHisIds));
    }

    /**
     * 删除病案首页基本信息历史信息
     *
     * @param mdedrecordsInfoHisId 病案首页基本信息历史主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsInfoHisByMdedrecordsInfoHisId(Long mdedrecordsInfoHisId) {
        return mdedrecordsInfoHisMapper.deleteMdedrecordsInfoHisByMdedrecordsInfoHisId(mdedrecordsInfoHisId);
    }
}
