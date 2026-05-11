package org.passionate.suma.config;

import cn.dev33.satoken.context.SaHolder;
import cn.dev33.satoken.filter.SaServletFilter;
import cn.dev33.satoken.router.SaRouter;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaTokenConsts;
import cn.hutool.json.JSONObject;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;

/**
 * Sa-token token官方鉴权过滤器，适配@SaCheck注解
 * @author Jiao Yinrui
 * @since 2025/6/24
 */
@Slf4j
@Configuration
public class SaTokenConfig {
    @Bean
    public SaServletFilter getSaServletFilter() {
        return new SaServletFilter()
                .addInclude("/**")
                .addExclude("/auth/login",
                        "/auth/register",
                        "/doc.html",
                        "/webjars/**",
                        "/swagger-ui/**",
                        "/swagger-resources/**",
                        "/v3/api-docs/**")
                .setAuth(obj -> {
                    log.info("开始提取token...");
                    // 从 Authorization 中提取 Bearer Token
                    String auth = SaHolder.getRequest().getHeader("Authorization");
                    log.info("Authorization: {}", auth);
//                    if (auth != null && auth.startsWith("Bearer ")) {
//                        SaHolder.getStorage().set("token", auth.substring(7));
//                    }
                    StpUtil.checkLogin();
                })
                .setError(e -> {
                    try {
                        HttpServletResponse response = (HttpServletResponse) SaHolder.getResponse().getSource();
                        response.setContentType("application/json;charset=UTF-8");
                        response.setCharacterEncoding("UTF-8");

                        JSONObject json = new JSONObject();
                        json.set("code", 401);
                        json.set("msg", "未登录或无权限");
                        response.getWriter().write(json.toString());
                    } catch (IOException ex) {
                        log.warn("响应失败: ", ex);
                    }
                    // 为了防止Satoken把null写入响应字符串
                    return "";
                });
    }
}
