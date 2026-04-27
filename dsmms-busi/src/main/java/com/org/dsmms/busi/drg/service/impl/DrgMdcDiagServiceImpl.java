package com.org.dsmms.busi.drg.service.impl;

import com.org.dsmms.busi.drg.domain.DrgMdcDiag;
import com.org.dsmms.busi.drg.mapper.DrgMdcDiagMapper;
import com.org.dsmms.busi.drg.service.IDrgMdcDiagService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * MDC诊断Service业务层处理
 *
 * @author Captain
 * @date 2022-12-11
 */
@Service
public class DrgMdcDiagServiceImpl implements IDrgMdcDiagService {
    @Autowired
    private DrgMdcDiagMapper drgMdcDiagMapper;

    /**
     * 查询MDC诊断
     *
     * @param drgMdcDiagId MDC诊断主键
     * @return MDC诊断
     */
    @Override
    public DrgMdcDiag selectDrgMdcDiagByDrgMdcDiagId(Long drgMdcDiagId) {
        return drgMdcDiagMapper.selectDrgMdcDiagByDrgMdcDiagId(drgMdcDiagId);
    }

    /**
     * 查询MDC诊断列表
     *
     * @param drgMdcDiag MDC诊断
     * @return MDC诊断
     */
    @Override
    public List<DrgMdcDiag> selectDrgMdcDiagList(DrgMdcDiag drgMdcDiag) {
        return drgMdcDiagMapper.selectDrgMdcDiagList(drgMdcDiag);
    }

    /**
     * 新增MDC诊断
     *
     * @param drgMdcDiag MDC诊断
     * @return 结果
     */
    @Override
    public int insertDrgMdcDiag(DrgMdcDiag drgMdcDiag) {
        return drgMdcDiagMapper.insertDrgMdcDiag(drgMdcDiag);
    }

    /**
     * 修改MDC诊断
     *
     * @param drgMdcDiag MDC诊断
     * @return 结果
     */
    @Override
    public int updateDrgMdcDiag(DrgMdcDiag drgMdcDiag) {
        return drgMdcDiagMapper.updateDrgMdcDiag(drgMdcDiag);
    }

    /**
     * 批量删除MDC诊断
     *
     * @param drgMdcDiagIds 需要删除的MDC诊断主键
     * @return 结果
     */
    @Override
    public int deleteDrgMdcDiagByDrgMdcDiagIds(String drgMdcDiagIds) {
        return drgMdcDiagMapper.deleteDrgMdcDiagByDrgMdcDiagIds(Convert.toStrArray(drgMdcDiagIds));
    }

    /**
     * 删除MDC诊断信息
     *
     * @param drgMdcDiagId MDC诊断主键
     * @return 结果
     */
    @Override
    public int deleteDrgMdcDiagByDrgMdcDiagId(Long drgMdcDiagId) {
        return drgMdcDiagMapper.deleteDrgMdcDiagByDrgMdcDiagId(drgMdcDiagId);
    }

    @Override
    public void insertDrgMdcDiags(List<DrgMdcDiag> drgMdcDiags) {
        drgMdcDiagMapper.insertDrgMdcDiags(drgMdcDiags);
    }

    @Override
    public Map<String, List<String[]>> getMdcDiagMap() {
        List<DrgMdcDiag> drgMdcDiags = drgMdcDiagMapper.selectDrgMdcDiagList(new DrgMdcDiag());
        Map<String, List<String[]>> MDCDiag_map = new ConcurrentHashMap<>();
        for (DrgMdcDiag drgMdcDiag : drgMdcDiags) {
            if (!MDCDiag_map.containsKey(drgMdcDiag.getMdcCode())) {
                List<String[]> map = new CopyOnWriteArrayList<>();
                String[] strings = new String[2];
                strings[0] = drgMdcDiag.getMdcClassify();
                strings[1] = drgMdcDiag.getMdcDiagcode();
                map.add(strings);
                MDCDiag_map.put(drgMdcDiag.getMdcCode(), map);
            } else {
                List<String[]> map = MDCDiag_map.get(drgMdcDiag.getMdcCode());
                String[] strings = new String[2];
                strings[0] = drgMdcDiag.getMdcClassify();
                strings[1] = drgMdcDiag.getMdcDiagcode();
                map.add(strings);
                MDCDiag_map.put(drgMdcDiag.getMdcCode(), map);
            }
        }
        return MDCDiag_map;
    }
}
