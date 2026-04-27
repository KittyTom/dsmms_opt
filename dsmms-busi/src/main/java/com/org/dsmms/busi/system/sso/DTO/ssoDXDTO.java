package com.org.dsmms.busi.system.sso.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import javax.validation.constraints.NotBlank;

/**
 * @author 不知名小卒
 * @create 2023-12-08 11:53
 * @Describe
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ssoDXDTO {
    //路径来源识别
   // @NotBlank(message = "source不能为空")
    private String source;
    //加密结构体
    @NotBlank(message = "info不能为空")
    private String info;
}
