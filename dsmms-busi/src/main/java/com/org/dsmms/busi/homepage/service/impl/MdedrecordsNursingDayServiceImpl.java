package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.MdedrecordsNursingDay;
import com.org.dsmms.busi.homepage.mapper.MdedrecordsNursingDayMapper;
import com.org.dsmms.busi.homepage.service.IMdedrecordsNursingDayService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 病案首页护理天数信息Service业务层处理
 *
 * @author Captain
 * @date 2023-01-05
 */
@Service
public class MdedrecordsNursingDayServiceImpl implements IMdedrecordsNursingDayService {
    @Autowired
    private MdedrecordsNursingDayMapper mdedrecordsNursingDayMapper;

    /**
     * 查询病案首页护理天数信息
     *
     * @param mdedrecordsNursingDayId 病案首页护理天数信息主键
     * @return 病案首页护理天数信息
     */
    @Override
    public MdedrecordsNursingDay selectMdedrecordsNursingDayByMdedrecordsNursingDayId(Long mdedrecordsNursingDayId) {
        return mdedrecordsNursingDayMapper.selectMdedrecordsNursingDayByMdedrecordsNursingDayId(mdedrecordsNursingDayId);
    }

    /**
     * 查询病案首页护理天数信息列表
     *
     * @param mdedrecordsNursingDay 病案首页护理天数信息
     * @return 病案首页护理天数信息
     */
    @Override
    public List<MdedrecordsNursingDay> selectMdedrecordsNursingDayList(MdedrecordsNursingDay mdedrecordsNursingDay) {
        return mdedrecordsNursingDayMapper.selectMdedrecordsNursingDayList(mdedrecordsNursingDay);
    }

    /**
     * 新增病案首页护理天数信息
     *
     * @param mdedrecordsNursingDay 病案首页护理天数信息
     * @return 结果
     */
    @Override
    public int insertMdedrecordsNursingDay(MdedrecordsNursingDay mdedrecordsNursingDay) {
        return mdedrecordsNursingDayMapper.insertMdedrecordsNursingDay(mdedrecordsNursingDay);
    }

    /**
     * 修改病案首页护理天数信息
     *
     * @param mdedrecordsNursingDay 病案首页护理天数信息
     * @return 结果
     */
    @Override
    public int updateMdedrecordsNursingDay(MdedrecordsNursingDay mdedrecordsNursingDay) {
        return mdedrecordsNursingDayMapper.updateMdedrecordsNursingDay(mdedrecordsNursingDay);
    }

    /**
     * 批量删除病案首页护理天数信息
     *
     * @param mdedrecordsNursingDayIds 需要删除的病案首页护理天数信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsNursingDayByMdedrecordsNursingDayIds(String mdedrecordsNursingDayIds) {
        return mdedrecordsNursingDayMapper.deleteMdedrecordsNursingDayByMdedrecordsNursingDayIds(Convert.toStrArray(mdedrecordsNursingDayIds));
    }

    /**
     * 删除病案首页护理天数信息信息
     *
     * @param mdedrecordsNursingDayId 病案首页护理天数信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsNursingDayByMdedrecordsNursingDayId(Long mdedrecordsNursingDayId) {
        return mdedrecordsNursingDayMapper.deleteMdedrecordsNursingDayByMdedrecordsNursingDayId(mdedrecordsNursingDayId);
    }

    @Override
    public void deleteMdedrecordsNursingDayByAdmissionNo(String admissionNo) {
        mdedrecordsNursingDayMapper.deleteMdedrecordsNursingDayByAdmissionNo(admissionNo);
    }
}
