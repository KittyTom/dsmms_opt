package com.org.dsmms.busi.utils;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author 不知名小卒
 * @create 2023-04-13 9:43
 * @Describe
 */
public class PageUtils {
    public static <T> PageInfo<T> commonDealPage(int pageIndex, int pageSize, List<T> lists) {
        if (pageIndex == -1) {
            pageIndex = 1;
            pageSize = lists.size();
        }
        int total = lists.size();
        List<T> collect = lists.stream()
                .skip((long) (pageIndex - 1) * pageSize)
                .limit(pageSize)
                .collect(Collectors.toList());
        //计算总页数
        int pageSum = total % pageSize == 0 ? total / pageSize : total / pageSize + 1;
        PageHelper.startPage(pageIndex, pageSize);
        PageInfo<T> pageInfo = new PageInfo<T>(collect);
        //总记录数
        pageInfo.setTotal(total);
        //总页数
        pageInfo.setPages(pageSum);
        return pageInfo;
    }
}
