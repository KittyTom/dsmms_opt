package com.org.dsmms;

import com.org.dsmms.busi.config.MyInterceptorConfig;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.web.servlet.error.ErrorMvcAutoConfiguration;
import org.springframework.boot.web.servlet.ServletComponentScan;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * 启动程序
 *
 * @author Captain
 */
@SpringBootApplication(scanBasePackages = {"com.org.dsmms.*"},exclude = {DataSourceAutoConfiguration.class})
@MapperScan({"com.org.dsmms.system.mapper","com.org.dsmms.busi.*.mapper","com.org.dsmms.quartz.mapper"})
@ServletComponentScan("com.org.dsmms.busi.filter")
@EnableAsync
@EnableCaching
public class DsmmsApplication {
    public static void main(String[] args) {
        // System.setProperty("spring.devtools.restart.enabled", "false");
        SpringApplication.run(DsmmsApplication.class, args);
        System.out.println("(♥◠‿◠)ﾉﾞ启动成功");
    }
}
