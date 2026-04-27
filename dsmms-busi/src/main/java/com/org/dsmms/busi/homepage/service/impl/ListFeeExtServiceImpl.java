package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.ListFeeExt;
import com.org.dsmms.busi.homepage.mapper.ListFeeExtMapper;
import com.org.dsmms.busi.homepage.service.IListFeeExtService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 收费明细扩展Service业务层处理
 *
 * @author Captain
 * @date 2023-01-05
 */
@Service
public class ListFeeExtServiceImpl implements IListFeeExtService {
    @Autowired
    private ListFeeExtMapper listFeeExtMapper;

    /**
     * 查询收费明细扩展
     *
     * @param listFeeExtId 收费明细扩展主键
     * @return 收费明细扩展
     */
    @Override
    public ListFeeExt selectListFeeExtByListFeeExtId(Long listFeeExtId) {
        return listFeeExtMapper.selectListFeeExtByListFeeExtId(listFeeExtId);
    }

    /**
     * 查询收费明细扩展列表
     *
     * @param listFeeExt 收费明细扩展
     * @return 收费明细扩展
     */
    @Override
    public List<ListFeeExt> selectListFeeExtList(ListFeeExt listFeeExt) {
        return listFeeExtMapper.selectListFeeExtList(listFeeExt);
    }

    /**
     * 新增收费明细扩展
     *
     * @param listFeeExt 收费明细扩展
     * @return 结果
     */
    @Override
    public int insertListFeeExt(ListFeeExt listFeeExt) {
        return listFeeExtMapper.insertListFeeExt(listFeeExt);
    }

    /**
     * 修改收费明细扩展
     *
     * @param listFeeExt 收费明细扩展
     * @return 结果
     */
    @Override
    public int updateListFeeExt(ListFeeExt listFeeExt) {
        return listFeeExtMapper.updateListFeeExt(listFeeExt);
    }

    /**
     * 批量删除收费明细扩展
     *
     * @param listFeeExtIds 需要删除的收费明细扩展主键
     * @return 结果
     */
    @Override
    public int deleteListFeeExtByListFeeExtIds(String listFeeExtIds) {
        return listFeeExtMapper.deleteListFeeExtByListFeeExtIds(Convert.toStrArray(listFeeExtIds));
    }

    /**
     * 删除收费明细扩展信息
     *
     * @param listFeeExtId 收费明细扩展主键
     * @return 结果
     */
    @Override
    public int deleteListFeeExtByListFeeExtId(Long listFeeExtId) {
        return listFeeExtMapper.deleteListFeeExtByListFeeExtId(listFeeExtId);
    }

    @Override
    public void deleteListFeeExtByAdmission(String admissionNo) {
        listFeeExtMapper.deleteListFeeExtByAdmission(admissionNo);
    }
}
