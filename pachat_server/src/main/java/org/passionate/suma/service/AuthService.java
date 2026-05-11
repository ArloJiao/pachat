package org.passionate.suma.service;

import org.passionate.suma.model.vo.auth.LoginVO;
import org.passionate.suma.model.vo.auth.RegisterVO;

/**
 * @author Jiao Yinrui
 * @since  2025/6/11
 */
public interface AuthService {
    LoginVO login(String username, String password);
    RegisterVO register(String username, String password);
}
