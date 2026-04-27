package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.MdedrecordsVent;
import com.org.dsmms.busi.homepage.mapper.MdedrecordsVentMapper;
import com.org.dsmms.busi.homepage.service.IMdedrecordsVentService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 病案首页呼吸机使用时间Service业务层处理
 *
 * @author Captain
 * @date 2023-01-05
 */
@Service
public class MdedrecordsVentServiceImpl implements IMdedrecordsVentService {
    @Autowired
    private MdedrecordsVentMapper mdedrecordsVentMapper;

    /**
     * 查询病案首页呼吸机使用时间
     *
     * @param mdedrecordsVentId 病案首页呼吸机使用时间主键
     * @return 病案首页呼吸机使用时间
     */
    @Override
    public MdedrecordsVent selectMdedrecordsVentByMdedrecordsVentId(Long mdedrecordsVentId) {
        return mdedrecordsVentMapper.selectMdedrecordsVentByMdedrecordsVentId(mdedrecordsVentId);
    }

    /**
     * 查询病案首页呼吸机使用时间列表
     *
     * @param mdedrecordsVent 病案首页呼吸机使用时间
     * @return 病案首页呼吸机使用时间
     */
    @Override
    public List<MdedrecordsVent> selectMdedrecordsVentList(MdedrecordsVent mdedrecordsVent) {
        return mdedrecordsVentMapper.selectMdedrecordsVentList(mdedrecordsVent);
    }

    /**
     * 新增病案首页呼吸机使用时间
     *
     * @param mdedrecordsVent 病案首页呼吸机使用时间
     * @return 结果
     */
    @Override
    public int insertMdedrecordsVent(MdedrecordsVent mdedrecordsVent) {
        return mdedrecordsVentMapper.insertMdedrecordsVent(mdedrecordsVent);
    }

    /**
     * 修改病案首页呼吸机使用时间
     *
     * @param mdedrecordsVent 病案首页呼吸机使用时间
     * @return 结果
     */
    @Override
    public int updateMdedrecordsVent(MdedrecordsVent mdedrecordsVent) {
        return mdedrecordsVentMapper.updateMdedrecordsVent(mdedrecordsVent);
    }

    /**
     * 批量删除病案首页呼吸机使用时间
     *
     * @param mdedrecordsVentIds 需要删除的病案首页呼吸机使用时间主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsVentByMdedrecordsVentIds(String mdedrecordsVentIds) {
        return mdedrecordsVentMapper.deleteMdedrecordsVentByMdedrecordsVentIds(Convert.toStrArray(mdedrecordsVentIds));
    }

    /**
     * 删除病案首页呼吸机使用时间信息
     *
     * @param mdedrecordsVentId 病案首页呼吸机使用时间主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsVentByMdedrecordsVentId(Long mdedrecordsVentId) {
        return mdedrecordsVentMapper.deleteMdedrecordsVentByMdedrecordsVentId(mdedrecordsVentId);
    }

    @Override
    public void deleteMdedrecordsVentByAdmissionNo(String admissionNo) {
        mdedrecordsVentMapper.deleteMdedrecordsVentByAdmissionNo(admissionNo);
    }
}
