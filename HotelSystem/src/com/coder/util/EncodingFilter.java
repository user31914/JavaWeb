package com.coder.util;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.annotation.WebInitParam;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

@WebFilter(value = "/*", initParams = {@WebInitParam(name = "encode", value = "utf-8")})
public class EncodingFilter implements Filter {
    private String encode;

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        encode = filterConfig.getInitParameter("encode");
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        servletRequest.setCharacterEncoding(encode);
        servletResponse.setCharacterEncoding(encode);
        String path = ((HttpServletRequest) servletRequest).getRequestURI();
        if (path.endsWith(".css")) {
            servletResponse.setContentType("text/css;charset=" + encode);
        } else if (path.endsWith(".js")) {
            servletResponse.setContentType("application/javascript;charset=" + encode);
        } else if (path.endsWith(".jpg")) {
            servletResponse.setContentType("image/jpeg;charset=" + encode);
        } else {
            servletResponse.setContentType("text/html;charset=" + encode);
        }
        //表示当前过滤节点结束，向下一个节点跳;
        filterChain.doFilter(servletRequest, servletResponse);


    }
}
