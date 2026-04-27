package com.org.dsmms.busi.attr.service.impl;

import com.org.dsmms.busi.attr.domain.AttrValueSource;
import com.org.dsmms.busi.attr.domain.WeatherVo;
import com.org.dsmms.busi.attr.mapper.AttrValueSourceMapper;
import com.org.dsmms.busi.attr.service.IAttrValueSourceService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值Service业务层处理
 *
 * @author Captain
 * @date 2022-11-07
 */
@Service
public class AttrValueSourceServiceImpl implements IAttrValueSourceService {
    @Autowired
    private AttrValueSourceMapper attrValueSourceMapper;

    @Resource
    private RestTemplate restTemplate;

    /**
     * 查询用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值
     *
     * @param attrValueSourceId 用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值主键
     * @return 用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值
     */
    @Override
    public AttrValueSource selectAttrValueSourceByAttrValueSourceId(Long attrValueSourceId) {
        return attrValueSourceMapper.selectAttrValueSourceByAttrValueSourceId(attrValueSourceId);
    }

    /**
     * 查询用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值列表
     *
     * @param attrValueSource 用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值
     * @return 用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值
     */
    @Override
    public List<AttrValueSource> selectAttrValueSourceList(AttrValueSource attrValueSource) {
        return attrValueSourceMapper.selectAttrValueSourceList(attrValueSource);
    }

    /**
     * 新增用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值
     *
     * @param attrValueSource 用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值
     * @return 结果
     */
    @Override
    public int insertAttrValueSource(AttrValueSource attrValueSource) {
        return attrValueSourceMapper.insertAttrValueSource(attrValueSource);
    }

    /**
     * 修改用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值
     *
     * @param attrValueSource 用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值
     * @return 结果
     */
    @Override
    public int updateAttrValueSource(AttrValueSource attrValueSource) {
        return attrValueSourceMapper.updateAttrValueSource(attrValueSource);
    }

    /**
     * 批量删除用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值
     *
     * @param attrValueSourceIds 需要删除的用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值主键
     * @return 结果
     */
    @Override
    public int deleteAttrValueSourceByAttrValueSourceIds(String attrValueSourceIds) {
        return attrValueSourceMapper.deleteAttrValueSourceByAttrValueSourceIds(Convert.toStrArray(attrValueSourceIds));
    }

    /**
     * 删除用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值信息
     *
     * @param attrValueSourceId 用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值主键
     * @return 结果
     */
    @Override
    public int deleteAttrValueSourceByAttrValueSourceId(Long attrValueSourceId) {
        return attrValueSourceMapper.deleteAttrValueSourceByAttrValueSourceId(attrValueSourceId);
    }

    @Override
    public Map<String, Object> getyiketianqi(String cityName) {
        Map<String, Object> result = new HashMap<>();
        String url = "https://v0.yiketianqi.com/api?unescape={unescapeStr}&version={versionStr}&appid={appidStr}&appsecret={appsecretStr}&ext={extStr}&cityid={cityid}&city={city}";
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("unescapeStr", "1");
        paramMap.put("versionStr", "v91");
        paramMap.put("appidStr", "43656176");
        paramMap.put("appsecretStr", "I42og6Lm");
        paramMap.put("extStr", "");
        paramMap.put("cityid", "");
        paramMap.put("city", cityName);
        WeatherVo vo = restTemplate.getForObject(url, WeatherVo.class, paramMap);
        result.put("WeatherVo", vo);
        return result;
    }

}
