package org.passionate.suma.service.impl;

import cn.dev33.satoken.secure.BCrypt;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.passionate.suma.mapper.SysUserMapper;
import org.passionate.suma.model.entity.SysUserEntity;
import org.passionate.suma.model.vo.auth.LoginVO;
import org.passionate.suma.model.vo.auth.RegisterVO;
import org.passionate.suma.service.AuthService;
import org.springframework.stereotype.Service;

/**
 * @author Jiao Yinrui
 * @since 2025/6/11
 */
@Slf4j
@Service
public class AuthServiceImpl extends ServiceImpl<SysUserMapper, SysUserEntity> implements AuthService {

    @Override
    public LoginVO login(String username, String password) {
        LoginVO vo = new LoginVO();

        SysUserEntity user = baseMapper.selectOne(
                Wrappers.<SysUserEntity>lambdaQuery()
                        .eq(SysUserEntity::getUsername, username));
        if (user == null) {
            vo.setStatus(-1);
            vo.setMsg("用户不存在");
            return vo;
        }

        if (!BCrypt.checkpw(password, user.getPassword())) {
            vo.setStatus(-1);
            vo.setMsg("密码错误");
            return vo;
        }

        StpUtil.login(user.getUid());
//        String bearerToken = "Bearer " + StpUtil.getTokenValue();
        vo.setToken(StpUtil.getTokenValue());
        vo.setStatus(0);
        vo.setMsg("登录成功");
        return vo;
    }

    @Override
    public RegisterVO register(String username, String password) {
        RegisterVO vo = new RegisterVO();
        SysUserEntity registerUserEntity = baseMapper.selectOne(Wrappers.<SysUserEntity>lambdaQuery()
                .eq(SysUserEntity::getUsername, username));
        if (ObjectUtil.isNotNull(registerUserEntity)) {
            vo.setStatus(-1);
            vo.setMsg("账号已被占用");
            return vo;
        }

        SysUserEntity sysUserEntity = new SysUserEntity();
        sysUserEntity.setUsername(username);
        String hashedPwd = BCrypt.hashpw(password, BCrypt.gensalt());
        log.info("hashedPwd:{}", hashedPwd);
        sysUserEntity.setPassword(hashedPwd);
        baseMapper.insert(sysUserEntity);
        vo.setStatus(0);
        vo.setMsg("注册成功");
        vo.setRegisterUid(sysUserEntity.getUid());
        vo.setRegisterUsername(sysUserEntity.getUsername());
        return vo;
    }
}
