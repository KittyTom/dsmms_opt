package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.MdedrecordsSurgeryExtendMapper;
import com.org.dsmms.busi.settl.domain.MdedrecordsSurgeryExtend;
import com.org.dsmms.busi.settl.service.IMdedrecordsSurgeryExtendService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 病案首页Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class MdedrecordsSurgeryExtendServiceImpl implements IMdedrecordsSurgeryExtendService {
    @Autowired
    private MdedrecordsSurgeryExtendMapper mdedrecordsSurgeryExtendMapper;

    /**
     * 查询病案首页
     *
     * @param mdedrecordsSurgeryExtendId 病案首页主键
     * @return 病案首页
     */
    @Override
    public MdedrecordsSurgeryExtend selectMdedrecordsSurgeryExtendByMdedrecordsSurgeryExtendId(Long mdedrecordsSurgeryExtendId) {
        return mdedrecordsSurgeryExtendMapper.selectMdedrecordsSurgeryExtendByMdedrecordsSurgeryExtendId(mdedrecordsSurgeryExtendId);
    }

    /**
     * 查询病案首页列表
     *
     * @param mdedrecordsSurgeryExtend 病案首页
     * @return 病案首页
     */
    @Override
    public List<MdedrecordsSurgeryExtend> selectMdedrecordsSurgeryExtendList(MdedrecordsSurgeryExtend mdedrecordsSurgeryExtend) {
        return mdedrecordsSurgeryExtendMapper.selectMdedrecordsSurgeryExtendList(mdedrecordsSurgeryExtend);
    }

    /**
     * 新增病案首页
     *
     * @param mdedrecordsSurgeryExtend 病案首页
     * @return 结果
     */
    @Override
    public int insertMdedrecordsSurgeryExtend(MdedrecordsSurgeryExtend mdedrecordsSurgeryExtend) {
        mdedrecordsSurgeryExtend.setCreateTime(DateUtils.getNowDate());
        return mdedrecordsSurgeryExtendMapper.insertMdedrecordsSurgeryExtend(mdedrecordsSurgeryExtend);
    }

    /**
     * 修改病案首页
     *
     * @param mdedrecordsSurgeryExtend 病案首页
     * @return 结果
     */
    @Override
    public int updateMdedrecordsSurgeryExtend(MdedrecordsSurgeryExtend mdedrecordsSurgeryExtend) {
        mdedrecordsSurgeryExtend.setUpdateTime(DateUtils.getNowDate());
        return mdedrecordsSurgeryExtendMapper.updateMdedrecordsSurgeryExtend(mdedrecordsSurgeryExtend);
    }

    /**
     * 批量删除病案首页
     *
     * @param mdedrecordsSurgeryExtendIds 需要删除的病案首页主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsSurgeryExtendByMdedrecordsSurgeryExtendIds(String mdedrecordsSurgeryExtendIds) {
        return mdedrecordsSurgeryExtendMapper.deleteMdedrecordsSurgeryExtendByMdedrecordsSurgeryExtendIds(Convert.toStrArray(mdedrecordsSurgeryExtendIds));
    }

    /**
     * 删除病案首页信息
     *
     * @param mdedrecordsSurgeryExtendId 病案首页主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsSurgeryExtendByMdedrecordsSurgeryExtendId(Long mdedrecordsSurgeryExtendId) {
        return mdedrecordsSurgeryExtendMapper.deleteMdedrecordsSurgeryExtendByMdedrecordsSurgeryExtendId(mdedrecordsSurgeryExtendId);
    }
}
