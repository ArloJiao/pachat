package org.passionate.suma.interceptor;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * @author Jiao Yinrui
 * @date 2025/6/12
 */
@Component
public class AuthInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 检查是否登录
        if (!StpUtil.isLogin()) {
            // 未登录，返回401错误
            response.setContentType("application/json;charset=UTF-8");
            JSONObject jsonObject = new JSONObject();
            jsonObject.set("code", 401);
            jsonObject.set("msg", "未登录");
            response.getWriter().println(jsonObject);
            return false;
        }
        // 已登录，放行
        return true;
    }

}
