package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.InspMolPathologyMapper;
import com.org.dsmms.busi.settl.domain.InspMolPathology;
import com.org.dsmms.busi.settl.service.IInspMolPathologyService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 分子病理检查记录Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class InspMolPathologyServiceImpl implements IInspMolPathologyService {
    @Autowired
    private InspMolPathologyMapper inspMolPathologyMapper;

    /**
     * 查询分子病理检查记录
     *
     * @param inspMolPathologyId 分子病理检查记录主键
     * @return 分子病理检查记录
     */
    @Override
    public InspMolPathology selectInspMolPathologyByInspMolPathologyId(Long inspMolPathologyId) {
        return inspMolPathologyMapper.selectInspMolPathologyByInspMolPathologyId(inspMolPathologyId);
    }

    /**
     * 查询分子病理检查记录列表
     *
     * @param inspMolPathology 分子病理检查记录
     * @return 分子病理检查记录
     */
    @Override
    public List<InspMolPathology> selectInspMolPathologyList(InspMolPathology inspMolPathology) {
        return inspMolPathologyMapper.selectInspMolPathologyList(inspMolPathology);
    }

    /**
     * 新增分子病理检查记录
     *
     * @param inspMolPathology 分子病理检查记录
     * @return 结果
     */
    @Override
    public int insertInspMolPathology(InspMolPathology inspMolPathology) {
        inspMolPathology.setCreateTime(DateUtils.getNowDate());
        return inspMolPathologyMapper.insertInspMolPathology(inspMolPathology);
    }

    /**
     * 修改分子病理检查记录
     *
     * @param inspMolPathology 分子病理检查记录
     * @return 结果
     */
    @Override
    public int updateInspMolPathology(InspMolPathology inspMolPathology) {
        inspMolPathology.setUpdateTime(DateUtils.getNowDate());
        return inspMolPathologyMapper.updateInspMolPathology(inspMolPathology);
    }

    /**
     * 批量删除分子病理检查记录
     *
     * @param inspMolPathologyIds 需要删除的分子病理检查记录主键
     * @return 结果
     */
    @Override
    public int deleteInspMolPathologyByInspMolPathologyIds(String inspMolPathologyIds) {
        return inspMolPathologyMapper.deleteInspMolPathologyByInspMolPathologyIds(Convert.toStrArray(inspMolPathologyIds));
    }

    /**
     * 删除分子病理检查记录信息
     *
     * @param inspMolPathologyId 分子病理检查记录主键
     * @return 结果
     */
    @Override
    public int deleteInspMolPathologyByInspMolPathologyId(Long inspMolPathologyId) {
        return inspMolPathologyMapper.deleteInspMolPathologyByInspMolPathologyId(inspMolPathologyId);
    }
}
