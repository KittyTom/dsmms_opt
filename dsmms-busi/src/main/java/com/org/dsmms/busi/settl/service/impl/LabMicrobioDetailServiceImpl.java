package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.LabMicrobioDetailMapper;
import com.org.dsmms.busi.settl.domain.LabMicrobioDetail;
import com.org.dsmms.busi.settl.service.ILabMicrobioDetailService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 微生物检验记录明细Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class LabMicrobioDetailServiceImpl implements ILabMicrobioDetailService {
    @Autowired
    private LabMicrobioDetailMapper labMicrobioDetailMapper;

    /**
     * 查询微生物检验记录明细
     *
     * @param labMicrobioDetailId 微生物检验记录明细主键
     * @return 微生物检验记录明细
     */
    @Override
    public LabMicrobioDetail selectLabMicrobioDetailByLabMicrobioDetailId(Long labMicrobioDetailId) {
        return labMicrobioDetailMapper.selectLabMicrobioDetailByLabMicrobioDetailId(labMicrobioDetailId);
    }

    /**
     * 查询微生物检验记录明细列表
     *
     * @param labMicrobioDetail 微生物检验记录明细
     * @return 微生物检验记录明细
     */
    @Override
    public List<LabMicrobioDetail> selectLabMicrobioDetailList(LabMicrobioDetail labMicrobioDetail) {
        return labMicrobioDetailMapper.selectLabMicrobioDetailList(labMicrobioDetail);
    }

    /**
     * 新增微生物检验记录明细
     *
     * @param labMicrobioDetail 微生物检验记录明细
     * @return 结果
     */
    @Override
    public int insertLabMicrobioDetail(LabMicrobioDetail labMicrobioDetail) {
        labMicrobioDetail.setCreateTime(DateUtils.getNowDate());
        return labMicrobioDetailMapper.insertLabMicrobioDetail(labMicrobioDetail);
    }

    /**
     * 修改微生物检验记录明细
     *
     * @param labMicrobioDetail 微生物检验记录明细
     * @return 结果
     */
    @Override
    public int updateLabMicrobioDetail(LabMicrobioDetail labMicrobioDetail) {
        labMicrobioDetail.setUpdateTime(DateUtils.getNowDate());
        return labMicrobioDetailMapper.updateLabMicrobioDetail(labMicrobioDetail);
    }

    /**
     * 批量删除微生物检验记录明细
     *
     * @param labMicrobioDetailIds 需要删除的微生物检验记录明细主键
     * @return 结果
     */
    @Override
    public int deleteLabMicrobioDetailByLabMicrobioDetailIds(String labMicrobioDetailIds) {
        return labMicrobioDetailMapper.deleteLabMicrobioDetailByLabMicrobioDetailIds(Convert.toStrArray(labMicrobioDetailIds));
    }

    /**
     * 删除微生物检验记录明细信息
     *
     * @param labMicrobioDetailId 微生物检验记录明细主键
     * @return 结果
     */
    @Override
    public int deleteLabMicrobioDetailByLabMicrobioDetailId(Long labMicrobioDetailId) {
        return labMicrobioDetailMapper.deleteLabMicrobioDetailByLabMicrobioDetailId(labMicrobioDetailId);
    }
}
