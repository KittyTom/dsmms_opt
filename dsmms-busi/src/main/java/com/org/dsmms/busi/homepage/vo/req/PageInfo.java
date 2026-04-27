package com.org.dsmms.busi.homepage.vo.req;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * @author 不知名小卒
 * @create 2022-11-18 16:03
 * @Describe
 */
@Data
@AllArgsConstructor
public class PageInfo {
    private Integer pageSize;
    private Integer pageIndex;
}
