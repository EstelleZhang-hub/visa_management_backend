package com.visa;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 签证申请信息采集与审核管理系统 - 启动类
 * 
 * @author System
 * @since 2026-03-16
 */
@SpringBootApplication
@MapperScan("com.visa.mapper")
public class VisaManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(VisaManagementApplication.class, args);
        System.out.println("========================================");
        System.out.println("签证管理系统启动成功！");
        System.out.println("接口文档地址: http://localhost:8080/api/doc.html");
        System.out.println("========================================");
    }
}
