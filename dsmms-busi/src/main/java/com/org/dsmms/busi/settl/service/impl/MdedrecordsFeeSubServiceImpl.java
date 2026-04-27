package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.MdedrecordsFeeSubMapper;
import com.org.dsmms.busi.settl.domain.MdedrecordsFeeSub;
import com.org.dsmms.busi.settl.service.IMdedrecordsFeeSubService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 病案首页费用子项目信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class MdedrecordsFeeSubServiceImpl implements IMdedrecordsFeeSubService {
    @Autowired
    private MdedrecordsFeeSubMapper mdedrecordsFeeSubMapper;

    /**
     * 查询病案首页费用子项目信息
     *
     * @param mdedrecordsFeeSubId 病案首页费用子项目信息主键
     * @return 病案首页费用子项目信息
     */
    @Override
    public MdedrecordsFeeSub selectMdedrecordsFeeSubByMdedrecordsFeeSubId(Long mdedrecordsFeeSubId) {
        return mdedrecordsFeeSubMapper.selectMdedrecordsFeeSubByMdedrecordsFeeSubId(mdedrecordsFeeSubId);
    }

    /**
     * 查询病案首页费用子项目信息列表
     *
     * @param mdedrecordsFeeSub 病案首页费用子项目信息
     * @return 病案首页费用子项目信息
     */
    @Override
    public List<MdedrecordsFeeSub> selectMdedrecordsFeeSubList(MdedrecordsFeeSub mdedrecordsFeeSub) {
        return mdedrecordsFeeSubMapper.selectMdedrecordsFeeSubList(mdedrecordsFeeSub);
    }

    /**
     * 新增病案首页费用子项目信息
     *
     * @param mdedrecordsFeeSub 病案首页费用子项目信息
     * @return 结果
     */
    @Override
    public int insertMdedrecordsFeeSub(MdedrecordsFeeSub mdedrecordsFeeSub) {
        return mdedrecordsFeeSubMapper.insertMdedrecordsFeeSub(mdedrecordsFeeSub);
    }

    /**
     * 修改病案首页费用子项目信息
     *
     * @param mdedrecordsFeeSub 病案首页费用子项目信息
     * @return 结果
     */
    @Override
    public int updateMdedrecordsFeeSub(MdedrecordsFeeSub mdedrecordsFeeSub) {
        return mdedrecordsFeeSubMapper.updateMdedrecordsFeeSub(mdedrecordsFeeSub);
    }

    /**
     * 批量删除病案首页费用子项目信息
     *
     * @param mdedrecordsFeeSubIds 需要删除的病案首页费用子项目信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsFeeSubByMdedrecordsFeeSubIds(String mdedrecordsFeeSubIds) {
        return mdedrecordsFeeSubMapper.deleteMdedrecordsFeeSubByMdedrecordsFeeSubIds(Convert.toStrArray(mdedrecordsFeeSubIds));
    }

    /**
     * 删除病案首页费用子项目信息信息
     *
     * @param mdedrecordsFeeSubId 病案首页费用子项目信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsFeeSubByMdedrecordsFeeSubId(Long mdedrecordsFeeSubId) {
        return mdedrecordsFeeSubMapper.deleteMdedrecordsFeeSubByMdedrecordsFeeSubId(mdedrecordsFeeSubId);
    }
}
