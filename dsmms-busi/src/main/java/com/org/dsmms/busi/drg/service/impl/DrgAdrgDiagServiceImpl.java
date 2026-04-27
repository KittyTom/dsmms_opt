package com.org.dsmms.busi.drg.service.impl;

import com.org.dsmms.busi.drg.domain.DrgAdrgDiag;
import com.org.dsmms.busi.drg.mapper.DrgAdrgDiagMapper;
import com.org.dsmms.busi.drg.service.IDrgAdrgDiagService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * ADRG诊断Service业务层处理
 *
 * @author Captain
 * @date 2022-12-11
 */
@Service
public class DrgAdrgDiagServiceImpl implements IDrgAdrgDiagService {
    @Autowired
    private DrgAdrgDiagMapper drgAdrgDiagMapper;

    /**
     * 查询ADRG诊断
     *
     * @param drgAdrgDiagId ADRG诊断主键
     * @return ADRG诊断
     */
    @Override
    public DrgAdrgDiag selectDrgAdrgDiagByDrgAdrgDiagId(Long drgAdrgDiagId) {
        return drgAdrgDiagMapper.selectDrgAdrgDiagByDrgAdrgDiagId(drgAdrgDiagId);
    }

    /**
     * 查询ADRG诊断列表
     *
     * @param drgAdrgDiag ADRG诊断
     * @return ADRG诊断
     */
    @Override
    public List<DrgAdrgDiag> selectDrgAdrgDiagList(DrgAdrgDiag drgAdrgDiag) {
        return drgAdrgDiagMapper.selectDrgAdrgDiagList(drgAdrgDiag);
    }

    /**
     * 新增ADRG诊断
     *
     * @param drgAdrgDiag ADRG诊断
     * @return 结果
     */
    @Override
    public int insertDrgAdrgDiag(DrgAdrgDiag drgAdrgDiag) {
        return drgAdrgDiagMapper.insertDrgAdrgDiag(drgAdrgDiag);
    }

    /**
     * 修改ADRG诊断
     *
     * @param drgAdrgDiag ADRG诊断
     * @return 结果
     */
    @Override
    public int updateDrgAdrgDiag(DrgAdrgDiag drgAdrgDiag) {
        return drgAdrgDiagMapper.updateDrgAdrgDiag(drgAdrgDiag);
    }

    /**
     * 批量删除ADRG诊断
     *
     * @param drgAdrgDiagIds 需要删除的ADRG诊断主键
     * @return 结果
     */
    @Override
    public int deleteDrgAdrgDiagByDrgAdrgDiagIds(String drgAdrgDiagIds) {
        return drgAdrgDiagMapper.deleteDrgAdrgDiagByDrgAdrgDiagIds(Convert.toStrArray(drgAdrgDiagIds));
    }

    /**
     * 删除ADRG诊断信息
     *
     * @param drgAdrgDiagId ADRG诊断主键
     * @return 结果
     */
    @Override
    public int deleteDrgAdrgDiagByDrgAdrgDiagId(Long drgAdrgDiagId) {
        return drgAdrgDiagMapper.deleteDrgAdrgDiagByDrgAdrgDiagId(drgAdrgDiagId);
    }

    @Override
    public void insertDrgAdrgDiags(List<DrgAdrgDiag> userList) {
        drgAdrgDiagMapper.insertDrgAdrgDiags(userList);
    }

    @Override
    public Map<String, List<String[]>> getAdrgZdMap() {
        List<DrgAdrgDiag> drgAdrgDiags = drgAdrgDiagMapper.selectDrgAdrgDiagList(new DrgAdrgDiag());
        Map<String, List<String[]>> AdrgZdMap = new ConcurrentHashMap<>();
        for (DrgAdrgDiag drgAdrgDiag : drgAdrgDiags) {
            if (!AdrgZdMap.containsKey(drgAdrgDiag.getMdcCode())) {
                List<String[]> map = new CopyOnWriteArrayList<>();
                String[] strings = new String[2];
                strings[0] = drgAdrgDiag.getAdrgClassify();
                strings[1] = drgAdrgDiag.getAdrgDiagcode();
                map.add(strings);
                AdrgZdMap.put(drgAdrgDiag.getMdcCode(), map);
            } else {
                List<String[]> map = AdrgZdMap.get(drgAdrgDiag.getMdcCode());
                String[] strings = new String[2];
                strings[0] = drgAdrgDiag.getAdrgClassify();
                strings[1] = drgAdrgDiag.getAdrgDiagcode();
                map.add(strings);
                AdrgZdMap.put(drgAdrgDiag.getMdcCode(), map);
            }
        }
        return AdrgZdMap;
    }
    public static List<String> getADRG_PD2(Map<String, List<String[]>> map, String main_code, String MDC_Code) {
        List<String> ADRG_Code_List = new ArrayList<>();
        //判断主要诊断编码是否合法
        if (main_code == null || main_code.isEmpty()) {//判断主诊不能为空且不能为null
            return ADRG_Code_List;
        }
        List<String[]> strings = map.get(MDC_Code); //获取相与主诊MDC编码相对应的ADRG诊断集合
        if(strings == null){
            return ADRG_Code_List;
        }
        for (String[] s : strings) {
            s[1] = s[1].replaceAll(" ", "");//去除数据中的空格
            main_code = main_code.replaceAll(" ", ""); //去除数据中的空格
            if (s[1].equals(main_code)) { //数据集合中寻找对应诊断编码的ADRG诊断标签
                ADRG_Code_List.add(s[0]);
            }
        }
        return ADRG_Code_List;
    }
}
