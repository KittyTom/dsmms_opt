package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.InspPathologyMapper;
import com.org.dsmms.busi.settl.domain.InspPathology;
import com.org.dsmms.busi.settl.service.IInspPathologyService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 病理检查记录Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class InspPathologyServiceImpl implements IInspPathologyService {
    @Autowired
    private InspPathologyMapper inspPathologyMapper;

    /**
     * 查询病理检查记录
     *
     * @param inspPathologyId 病理检查记录主键
     * @return 病理检查记录
     */
    @Override
    public InspPathology selectInspPathologyByInspPathologyId(Long inspPathologyId) {
        return inspPathologyMapper.selectInspPathologyByInspPathologyId(inspPathologyId);
    }

    /**
     * 查询病理检查记录列表
     *
     * @param inspPathology 病理检查记录
     * @return 病理检查记录
     */
    @Override
    public List<InspPathology> selectInspPathologyList(InspPathology inspPathology) {
        return inspPathologyMapper.selectInspPathologyList(inspPathology);
    }

    /**
     * 新增病理检查记录
     *
     * @param inspPathology 病理检查记录
     * @return 结果
     */
    @Override
    public int insertInspPathology(InspPathology inspPathology) {
        inspPathology.setCreateTime(DateUtils.getNowDate());
        return inspPathologyMapper.insertInspPathology(inspPathology);
    }

    /**
     * 修改病理检查记录
     *
     * @param inspPathology 病理检查记录
     * @return 结果
     */
    @Override
    public int updateInspPathology(InspPathology inspPathology) {
        inspPathology.setUpdateTime(DateUtils.getNowDate());
        return inspPathologyMapper.updateInspPathology(inspPathology);
    }

    /**
     * 批量删除病理检查记录
     *
     * @param inspPathologyIds 需要删除的病理检查记录主键
     * @return 结果
     */
    @Override
    public int deleteInspPathologyByInspPathologyIds(String inspPathologyIds) {
        return inspPathologyMapper.deleteInspPathologyByInspPathologyIds(Convert.toStrArray(inspPathologyIds));
    }

    /**
     * 删除病理检查记录信息
     *
     * @param inspPathologyId 病理检查记录主键
     * @return 结果
     */
    @Override
    public int deleteInspPathologyByInspPathologyId(Long inspPathologyId) {
        return inspPathologyMapper.deleteInspPathologyByInspPathologyId(inspPathologyId);
    }
}
