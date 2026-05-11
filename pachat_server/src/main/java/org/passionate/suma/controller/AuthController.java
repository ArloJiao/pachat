package org.passionate.suma.controller;

import cn.dev33.satoken.stp.StpUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.passionate.suma.model.req.auth.LoginReq;
import org.passionate.suma.model.req.auth.RegisterReq;
import org.passionate.suma.model.resp.Resp;
import org.passionate.suma.model.vo.auth.LoginVO;
import org.passionate.suma.model.vo.auth.RegisterVO;
import org.passionate.suma.service.AuthService;
import org.springframework.web.bind.annotation.*;

/**
 * @author Jiao Yinrui
 * @since 2025/6/11
 */
@Slf4j
@RequestMapping("/auth")
@RestController
@Tag(name = "授权")
public class AuthController {
    @Resource
    private AuthService authService;

    @Operation(summary = "登录")
    @PostMapping(value = "/login")
    public Resp login(@RequestBody LoginReq request) {
        Resp loginResp = new Resp();
        LoginVO vo = authService.login(request.getUsername(), request.getPassword());
        loginResp.setStatus(vo.getStatus());
        loginResp.setMsg(vo.getMsg());
        loginResp.data("token", vo.getToken());
        return loginResp;
    }

    @Operation(summary = "注册")
    @PostMapping("/register")
    public Resp register(@RequestBody RegisterReq req) {
        Resp registerResp = new Resp();
        RegisterVO vo = authService.register(req.getUsername(), req.getPassword());
        registerResp.setStatus(vo.getStatus());
        registerResp.setMsg(vo.getMsg());
        registerResp.data("registerUid", vo.getRegisterUid())
                .data("registerUsername", vo.getRegisterUsername());
        return registerResp;
    }

    @Operation(summary = "登出")
    @GetMapping("/logout")
    public Resp logout() {
        Resp resp = new Resp();
        StpUtil.logout();
        resp.setStatus(0);
        resp.setMsg("登出成功");
        return resp;
    }
}
