package org.passionate.suma.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.context.annotation.Description;
import org.springframework.stereotype.Component;

/**
 * 日志切面类
 *
 * @author Jiao Yinrui
 * @date 2025/3/24
 */
@Aspect
@Component
@Slf4j
@Description("服务日志切面类")
public class LoggingAspect {

    @Pointcut("execution(* org.passionate.suma.controller.*.*(..))")
    public void controllerLayer() {
    }

    @Pointcut("execution(* org.passionate.suma.controller.AuthController.*(..))")
    public void authControllerLayer() {
    }

    @After("authControllerLayer()")
    public void logControllerRequest(JoinPoint joinPoint) {
        // 1. 获取方法名
        String methodName = joinPoint.getSignature().getDeclaringTypeName() + "." + joinPoint.getSignature().getName();
        // 2. 获取所有参数值（Object[] 数组）
        Object[] args = joinPoint.getArgs();
        // 3. 遍历输出参数
        log.info("方法名: {}", methodName);
        for (int i = 0; i < args.length; i++) {
            log.info("参数 {} {}", i, args[i]);
        }
    }
}
