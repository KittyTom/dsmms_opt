package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.MdedrecordsPathologyMapper;
import com.org.dsmms.busi.settl.domain.MdedrecordsPathology;
import com.org.dsmms.busi.settl.service.IMdedrecordsPathologyService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 病案首页病理信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class MdedrecordsPathologyServiceImpl implements IMdedrecordsPathologyService {
    @Autowired
    private MdedrecordsPathologyMapper mdedrecordsPathologyMapper;

    /**
     * 查询病案首页病理信息
     *
     * @param mdedrecordsPathologyId 病案首页病理信息主键
     * @return 病案首页病理信息
     */
    @Override
    public MdedrecordsPathology selectMdedrecordsPathologyByMdedrecordsPathologyId(Long mdedrecordsPathologyId) {
        return mdedrecordsPathologyMapper.selectMdedrecordsPathologyByMdedrecordsPathologyId(mdedrecordsPathologyId);
    }

    /**
     * 查询病案首页病理信息列表
     *
     * @param mdedrecordsPathology 病案首页病理信息
     * @return 病案首页病理信息
     */
    @Override
    public List<MdedrecordsPathology> selectMdedrecordsPathologyList(MdedrecordsPathology mdedrecordsPathology) {
        return mdedrecordsPathologyMapper.selectMdedrecordsPathologyList(mdedrecordsPathology);
    }

    /**
     * 新增病案首页病理信息
     *
     * @param mdedrecordsPathology 病案首页病理信息
     * @return 结果
     */
    @Override
    public int insertMdedrecordsPathology(MdedrecordsPathology mdedrecordsPathology) {
        return mdedrecordsPathologyMapper.insertMdedrecordsPathology(mdedrecordsPathology);
    }

    /**
     * 修改病案首页病理信息
     *
     * @param mdedrecordsPathology 病案首页病理信息
     * @return 结果
     */
    @Override
    public int updateMdedrecordsPathology(MdedrecordsPathology mdedrecordsPathology) {
        return mdedrecordsPathologyMapper.updateMdedrecordsPathology(mdedrecordsPathology);
    }

    /**
     * 批量删除病案首页病理信息
     *
     * @param mdedrecordsPathologyIds 需要删除的病案首页病理信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsPathologyByMdedrecordsPathologyIds(String mdedrecordsPathologyIds) {
        return mdedrecordsPathologyMapper.deleteMdedrecordsPathologyByMdedrecordsPathologyIds(Convert.toStrArray(mdedrecordsPathologyIds));
    }

    /**
     * 删除病案首页病理信息信息
     *
     * @param mdedrecordsPathologyId 病案首页病理信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsPathologyByMdedrecordsPathologyId(Long mdedrecordsPathologyId) {
        return mdedrecordsPathologyMapper.deleteMdedrecordsPathologyByMdedrecordsPathologyId(mdedrecordsPathologyId);
    }
}
