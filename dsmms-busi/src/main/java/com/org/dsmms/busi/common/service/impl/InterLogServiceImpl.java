package com.org.dsmms.busi.common.service.impl;

import com.org.dsmms.busi.common.domain.InterLog;
import com.org.dsmms.busi.common.mapper.InterLogMapper;
import com.org.dsmms.busi.common.service.IInterLogService;
import com.org.dsmms.busi.dip.vo.invoke.OriginGroupData;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.ListUtil;
import com.org.dsmms.common.utils.StringUtils;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.defaults.DefaultSqlSession;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * 外部系统调用接口日志Service业务层处理
 *
 * @author Captain
 * @date 2023-09-19
 */
@Service
public class InterLogServiceImpl implements IInterLogService {
    @Autowired
    private InterLogMapper interLogMapper;

    /**
     * 查询外部系统调用接口日志
     *
     * @param interLogId 外部系统调用接口日志主键
     * @return 外部系统调用接口日志
     */
    @Override
    public InterLog selectInterLogByInterLogId(Long interLogId) {
        return interLogMapper.selectInterLogByInterLogId(interLogId);
    }

    /**
     * 查询外部系统调用接口日志列表
     *
     * @param interLog 外部系统调用接口日志
     * @return 外部系统调用接口日志
     */
    @Override
    public List<InterLog> selectInterLogList(InterLog interLog) {
        return interLogMapper.selectInterLogList(interLog);
    }

    /**
     * 新增外部系统调用接口日志
     *
     * @param interLog 外部系统调用接口日志
     * @return 结果
     */
    @Override
    public int insertInterLog(InterLog interLog) {
        return interLogMapper.insertInterLog(interLog);
    }

    /**
     * 修改外部系统调用接口日志
     *
     * @param interLog 外部系统调用接口日志
     * @return 结果
     */
    @Override
    public int updateInterLog(InterLog interLog) {
        return interLogMapper.updateInterLog(interLog);
    }

    /**
     * 批量删除外部系统调用接口日志
     *
     * @param interLogIds 需要删除的外部系统调用接口日志主键
     * @return 结果
     */
    @Override
    public int deleteInterLogByInterLogIds(String interLogIds) {
        return interLogMapper.deleteInterLogByInterLogIds(Convert.toStrArray(interLogIds));
    }

    /**
     * 删除外部系统调用接口日志信息
     *
     * @param interLogId 外部系统调用接口日志主键
     * @return 结果
     */
    @Override
    public int deleteInterLogByInterLogId(Long interLogId) {
        return interLogMapper.deleteInterLogByInterLogId(interLogId);
    }

    @Override
    public void updateInterLogByGroupNbr(InterLog interLog) {
        interLogMapper.updateInterLogByGroupNbr(interLog);
    }

    @Override
    public List<InterLog> selectInterLogByExtGroupNbr(String extGroupNbr) {
        return interLogMapper.selectInterLogByExtGroupNbr(extGroupNbr);
    }

    @Override
    public void dealInterLog(OriginGroupData originGroupData, String message, Integer type) {
        if (originGroupData.getExtGroupNbr() != null) {
            List<InterLog> interLogs = this.selectInterLogByExtGroupNbr(originGroupData.getExtGroupNbr());
            if (!ListUtil.isListEmpty(interLogs)) {
                InterLog interLog = interLogs.get(0);
                interLog.setStatusCd(type);
                interLog.setResultType("1000");
                interLog.setUpdateDate(new Date());
                interLog.setResultContent(message);
                updateInterLog(interLog);
            }
        }
    }

    @Override
    public void dealSettleInterLog(String admissionNo, String message, Integer type) {
        if (StringUtils.isEmpty(admissionNo)) {
            InterLog interLog = interLogMapper.selectInterLogByExtGroupNbrType(Long.parseLong(admissionNo), Integer.valueOf(String.valueOf(type).charAt(0) + "000"));
            Integer statusCd = interLog.getStatusCd();
            if (statusCd != null) {
                type = statusCd + type;
            }
            interLog.setStatusCd(type);
            interLog.setResultType("1000");
            interLog.setUpdateDate(new Date());
            interLog.setResultContent(message);
            updateInterLog(interLog);
        }
    }

    @Override
    public void deleteInterLogStatus(String admissionNo, Integer status) {
        interLogMapper.deleteInterLogStatus(admissionNo, status);
    }
}
