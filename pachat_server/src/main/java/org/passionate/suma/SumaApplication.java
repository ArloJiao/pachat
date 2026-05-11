package org.passionate.suma;

import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.env.Environment;

@Slf4j
@MapperScan({"org.passionate.suma.mapper"})
@SpringBootApplication
public class SumaApplication {

    public static void main(String[] args) {
        // 解决Spring-cloud-ai-alibaba nacos logback冲突问题
        System.setProperty("nacos.logging.default.config.enabled","false");

        SpringApplication app = new SpringApplication(SumaApplication.class);
        Environment env = app.run(args).getEnvironment();
        // 获取协议 (http或https)
        String protocol = env.getProperty("server.ssl.key-store") != null ? "https" : "http";
        // 获取服务器地址 (默认为localhost)
        String host = env.getProperty("server.address", "localhost");
        // 如果配置为0.0.0.0，则替换为localhost方便访问
        host = "0.0.0.0".equals(host) ? "localhost" : host;
        // 获取端口
        String port = env.getProperty("server.port");
        // 获取上下文路径 (Spring Boot 3.x+)
        String contextPath = env.getProperty("server.servlet.application-display-name", "");
        // 处理可能的null或空值
        contextPath = contextPath == null ? "" : contextPath;
        // 构建完整URL
        String applicationUrl = String.format("%s://%s:%s%s", protocol, host, port, contextPath);
        log.info("---------------------------------------------------");
        log.info("Application started at: {}", applicationUrl);
        log.info("接口文档：{}/api/doc.html", applicationUrl);
        log.info("---------------------------------------------------");
    }

}
