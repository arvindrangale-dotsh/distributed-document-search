package com.company.search.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class TenantFilter implements Filter {
    public void doFilter(ServletRequest r, ServletResponse s, FilterChain c) throws IOException, ServletException {
        HttpServletRequest h = (HttpServletRequest) r;
        TenantContext.set(h.getHeader("X-Tenant-Id"));
        try {
            c.doFilter(r, s);
        } finally {
            TenantContext.clear();
        }
    }
}