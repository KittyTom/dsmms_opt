package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.MdedrecordsSurgeryMapper;
import com.org.dsmms.busi.settl.domain.MdedrecordsSurgery;
import com.org.dsmms.busi.settl.service.IMdedrecordsSurgeryService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 病案首页手术信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class MdedrecordsSurgeryServiceImpl implements IMdedrecordsSurgeryService {
    @Autowired
    private MdedrecordsSurgeryMapper mdedrecordsSurgeryMapper;

    /**
     * 查询病案首页手术信息
     *
     * @param mdedrecordsSurgeryId 病案首页手术信息主键
     * @return 病案首页手术信息
     */
    @Override
    public MdedrecordsSurgery selectMdedrecordsSurgeryByMdedrecordsSurgeryId(Long mdedrecordsSurgeryId) {
        return mdedrecordsSurgeryMapper.selectMdedrecordsSurgeryByMdedrecordsSurgeryId(mdedrecordsSurgeryId);
    }

    /**
     * 查询病案首页手术信息列表
     *
     * @param mdedrecordsSurgery 病案首页手术信息
     * @return 病案首页手术信息
     */
    @Override
    public List<MdedrecordsSurgery> selectMdedrecordsSurgeryList(MdedrecordsSurgery mdedrecordsSurgery) {
        return mdedrecordsSurgeryMapper.selectMdedrecordsSurgeryList(mdedrecordsSurgery);
    }

    /**
     * 新增病案首页手术信息
     *
     * @param mdedrecordsSurgery 病案首页手术信息
     * @return 结果
     */
    @Override
    public int insertMdedrecordsSurgery(MdedrecordsSurgery mdedrecordsSurgery) {
        mdedrecordsSurgery.setCreateTime(DateUtils.getNowDate());
        return mdedrecordsSurgeryMapper.insertMdedrecordsSurgery(mdedrecordsSurgery);
    }

    /**
     * 修改病案首页手术信息
     *
     * @param mdedrecordsSurgery 病案首页手术信息
     * @return 结果
     */
    @Override
    public int updateMdedrecordsSurgery(MdedrecordsSurgery mdedrecordsSurgery) {
        mdedrecordsSurgery.setUpdateTime(DateUtils.getNowDate());
        return mdedrecordsSurgeryMapper.updateMdedrecordsSurgery(mdedrecordsSurgery);
    }

    /**
     * 批量删除病案首页手术信息
     *
     * @param mdedrecordsSurgeryIds 需要删除的病案首页手术信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsSurgeryByMdedrecordsSurgeryIds(String mdedrecordsSurgeryIds) {
        return mdedrecordsSurgeryMapper.deleteMdedrecordsSurgeryByMdedrecordsSurgeryIds(Convert.toStrArray(mdedrecordsSurgeryIds));
    }

    /**
     * 删除病案首页手术信息信息
     *
     * @param mdedrecordsSurgeryId 病案首页手术信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsSurgeryByMdedrecordsSurgeryId(Long mdedrecordsSurgeryId) {
        return mdedrecordsSurgeryMapper.deleteMdedrecordsSurgeryByMdedrecordsSurgeryId(mdedrecordsSurgeryId);
    }
}
