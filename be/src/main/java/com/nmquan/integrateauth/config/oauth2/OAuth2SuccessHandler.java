package com.nmquan.integrateauth.config.oauth2;

import com.nmquan.integrateauth.config.JwtUtils;
import com.nmquan.integrateauth.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class OAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    @Autowired
    private JwtUtils jwtUtils;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException {
        User user = (User) authentication.getPrincipal();
        String token = jwtUtils.generateToken(user.getEmail());
        getRedirectStrategy().sendRedirect(request, response, "http://localhost:3000/login-success?token=" + token);
    }
}
