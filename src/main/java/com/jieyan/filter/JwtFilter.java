package com.jieyan.filter;

import com.jieyan.context.UserContext;
import com.jieyan.pojo.Result;
import com.jieyan.utlis.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import java.io.IOException;

@WebFilter(urlPatterns = "/*")
@Slf4j
public class JwtFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        String url = request.getRequestURI();
        log.info("请求的url: {}", url);

        // 放行登录请求
        if (url.contains("/login")) {
            log.info("登录操作, 放行...");
            filterChain.doFilter(request, response);
            return;
        }

        // 获取请求头中的令牌
        String jwt = request.getHeader("token");

        // 判断令牌是否存在
        if (!StringUtils.hasLength(jwt)) {
            log.info("请求头token为空,返回未登录的信息");
            Result error = Result.error("NOT_LOGIN");
            response.setStatus(401);
            response.getWriter().write(com.alibaba.fastjson2.JSON.toJSONString(error));
            return;
        }

        // 解析token
        try {
            Claims claims = JwtUtils.parseJwt(jwt);
            // 将用户ID存入ThreadLocal
            Integer userId = (Integer) claims.get("id");
            UserContext.setCurrentUserId(userId);
            log.info("令牌合法, 放行...");
            filterChain.doFilter(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            log.info("解析令牌失败, 返回未登录错误信息");
            Result error = Result.error("NOT_LOGIN");
            response.setStatus(401);
            response.getWriter().write(com.alibaba.fastjson2.JSON.toJSONString(error));
        } finally {
            // 清除ThreadLocal，防止内存泄漏
            UserContext.clear();
        }
    }
}
