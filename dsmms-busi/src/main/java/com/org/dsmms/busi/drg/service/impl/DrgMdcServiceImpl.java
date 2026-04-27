package com.org.dsmms.busi.drg.service.impl;

import com.org.dsmms.busi.drg.domain.DrgMdc;
import com.org.dsmms.busi.drg.mapper.DrgMdcMapper;
import com.org.dsmms.busi.drg.service.IDrgMdcService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * MDCService业务层处理
 *
 * @author Captain
 * @date 2022-12-11
 */
@Service
public class DrgMdcServiceImpl implements IDrgMdcService {
    @Autowired
    private DrgMdcMapper drgMdcMapper;

    /**
     * 查询MDC
     *
     * @param drgMdcId MDC主键
     * @return MDC
     */
    @Override
    public DrgMdc selectDrgMdcByDrgMdcId(Long drgMdcId) {
        return drgMdcMapper.selectDrgMdcByDrgMdcId(drgMdcId);
    }

    /**
     * 查询MDC列表
     *
     * @param drgMdc MDC
     * @return MDC
     */
    @Override
    public List<DrgMdc> selectDrgMdcList(DrgMdc drgMdc) {
        return drgMdcMapper.selectDrgMdcList(drgMdc);
    }

    /**
     * 新增MDC
     *
     * @param drgMdc MDC
     * @return 结果
     */
    @Override
    public int insertDrgMdc(DrgMdc drgMdc) {
        return drgMdcMapper.insertDrgMdc(drgMdc);
    }

    /**
     * 修改MDC
     *
     * @param drgMdc MDC
     * @return 结果
     */
    @Override
    public int updateDrgMdc(DrgMdc drgMdc) {
        return drgMdcMapper.updateDrgMdc(drgMdc);
    }

    /**
     * 批量删除MDC
     *
     * @param drgMdcIds 需要删除的MDC主键
     * @return 结果
     */
    @Override
    public int deleteDrgMdcByDrgMdcIds(String drgMdcIds) {
        return drgMdcMapper.deleteDrgMdcByDrgMdcIds(Convert.toStrArray(drgMdcIds));
    }

    /**
     * 删除MDC信息
     *
     * @param drgMdcId MDC主键
     * @return 结果
     */
    @Override
    public int deleteDrgMdcByDrgMdcId(Long drgMdcId) {
        return drgMdcMapper.deleteDrgMdcByDrgMdcId(drgMdcId);
    }
}
