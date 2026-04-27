package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.MdedrecordsBoold;
import com.org.dsmms.busi.homepage.mapper.MdedrecordsBooldMapper;
import com.org.dsmms.busi.homepage.service.IMdedrecordsBooldService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 病案首页血液信息Service业务层处理
 *
 * @author Captain
 * @date 2023-01-10
 */
@Service
public class MdedrecordsBooldServiceImpl implements IMdedrecordsBooldService {
    @Autowired
    private MdedrecordsBooldMapper mdedrecordsBooldMapper;

    /**
     * 查询病案首页血液信息
     *
     * @param mdedrecordsBooldId 病案首页血液信息主键
     * @return 病案首页血液信息
     */
    @Override
    public MdedrecordsBoold selectMdedrecordsBooldByMdedrecordsBooldId(Long mdedrecordsBooldId) {
        return mdedrecordsBooldMapper.selectMdedrecordsBooldByMdedrecordsBooldId(mdedrecordsBooldId);
    }

    /**
     * 查询病案首页血液信息列表
     *
     * @param mdedrecordsBoold 病案首页血液信息
     * @return 病案首页血液信息
     */
    @Override
    public List<MdedrecordsBoold> selectMdedrecordsBooldList(MdedrecordsBoold mdedrecordsBoold) {
        return mdedrecordsBooldMapper.selectMdedrecordsBooldList(mdedrecordsBoold);
    }

    /**
     * 新增病案首页血液信息
     *
     * @param mdedrecordsBoold 病案首页血液信息
     * @return 结果
     */
    @Override
    public int insertMdedrecordsBoold(MdedrecordsBoold mdedrecordsBoold) {
        return mdedrecordsBooldMapper.insertMdedrecordsBoold(mdedrecordsBoold);
    }

    /**
     * 修改病案首页血液信息
     *
     * @param mdedrecordsBoold 病案首页血液信息
     * @return 结果
     */
    @Override
    public int updateMdedrecordsBoold(MdedrecordsBoold mdedrecordsBoold) {
        return mdedrecordsBooldMapper.updateMdedrecordsBoold(mdedrecordsBoold);
    }

    /**
     * 批量删除病案首页血液信息
     *
     * @param mdedrecordsBooldIds 需要删除的病案首页血液信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsBooldByMdedrecordsBooldIds(String mdedrecordsBooldIds) {
        return mdedrecordsBooldMapper.deleteMdedrecordsBooldByMdedrecordsBooldIds(Convert.toStrArray(mdedrecordsBooldIds));
    }

    /**
     * 删除病案首页血液信息信息
     *
     * @param mdedrecordsBooldId 病案首页血液信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsBooldByMdedrecordsBooldId(Long mdedrecordsBooldId) {
        return mdedrecordsBooldMapper.deleteMdedrecordsBooldByMdedrecordsBooldId(mdedrecordsBooldId);
    }

    @Override
    public void deleteMdedrecordsBooldByAdmissionNo(String admissionNo) {
        mdedrecordsBooldMapper.deleteMdedrecordsBooldByAdmissionNo(admissionNo);
    }
}
