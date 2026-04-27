package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.MdedrecordsIcu;
import com.org.dsmms.busi.homepage.mapper.MdedrecordsIcuMapper;
import com.org.dsmms.busi.homepage.service.IMdedrecordsIcuService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 病案首页重症信息Service业务层处理
 *
 * @author Captain
 * @date 2023-01-08
 */
@Service
public class MdedrecordsIcuServiceImpl implements IMdedrecordsIcuService {
    @Autowired
    private MdedrecordsIcuMapper mdedrecordsIcuMapper;

    /**
     * 查询病案首页重症信息
     *
     * @param mdedrecordsIcuId 病案首页重症信息主键
     * @return 病案首页重症信息
     */
    @Override
    public MdedrecordsIcu selectMdedrecordsIcuByMdedrecordsIcuId(Long mdedrecordsIcuId) {
        return mdedrecordsIcuMapper.selectMdedrecordsIcuByMdedrecordsIcuId(mdedrecordsIcuId);
    }

    /**
     * 查询病案首页重症信息列表
     *
     * @param mdedrecordsIcu 病案首页重症信息
     * @return 病案首页重症信息
     */
    @Override
    public List<MdedrecordsIcu> selectMdedrecordsIcuList(MdedrecordsIcu mdedrecordsIcu) {
        return mdedrecordsIcuMapper.selectMdedrecordsIcuList(mdedrecordsIcu);
    }

    /**
     * 新增病案首页重症信息
     *
     * @param mdedrecordsIcu 病案首页重症信息
     * @return 结果
     */
    @Override
    public int insertMdedrecordsIcu(MdedrecordsIcu mdedrecordsIcu) {
        return mdedrecordsIcuMapper.insertMdedrecordsIcu(mdedrecordsIcu);
    }

    /**
     * 修改病案首页重症信息
     *
     * @param mdedrecordsIcu 病案首页重症信息
     * @return 结果
     */
    @Override
    public int updateMdedrecordsIcu(MdedrecordsIcu mdedrecordsIcu) {
        return mdedrecordsIcuMapper.updateMdedrecordsIcu(mdedrecordsIcu);
    }

    /**
     * 批量删除病案首页重症信息
     *
     * @param mdedrecordsIcuIds 需要删除的病案首页重症信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsIcuByMdedrecordsIcuIds(String mdedrecordsIcuIds) {
        return mdedrecordsIcuMapper.deleteMdedrecordsIcuByMdedrecordsIcuIds(Convert.toStrArray(mdedrecordsIcuIds));
    }

    /**
     * 删除病案首页重症信息信息
     *
     * @param mdedrecordsIcuId 病案首页重症信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsIcuByMdedrecordsIcuId(Long mdedrecordsIcuId) {
        return mdedrecordsIcuMapper.deleteMdedrecordsIcuByMdedrecordsIcuId(mdedrecordsIcuId);
    }

    @Override
    public void deleteMdedrecordsIcuByMedicalHomePageId(Long medicalHomePageId) {
        mdedrecordsIcuMapper.deleteMdedrecordsIcuByMedicalHomePageId(medicalHomePageId);
    }

    @Override
    public void deleteMdedrecordsIcuByAdmissionNo(String admissionNo) {
        mdedrecordsIcuMapper.deleteMdedrecordsIcuByAdmissionNo(admissionNo);
    }
}
