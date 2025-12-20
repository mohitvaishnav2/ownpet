package com.petadoption.filter;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.logging.Logger;

/**
 * LoggingFilter - Logs all HTTP requests
 * Innovation: Request tracking with timing information
 */
public class LoggingFilter implements Filter {
    private static final Logger LOGGER = Logger.getLogger(LoggingFilter.class.getName());

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        LOGGER.info("LoggingFilter initialized");
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) 
            throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        
        long startTime = System.currentTimeMillis();
        String method = httpRequest.getMethod();
        String uri = httpRequest.getRequestURI();
        String queryString = httpRequest.getQueryString();
        
        String fullURL = queryString != null ? uri + "?" + queryString : uri;
        
        LOGGER.info("Request started: " + method + " " + fullURL);
        
        try {
            chain.doFilter(request, response);
        } finally {
            long duration = System.currentTimeMillis() - startTime;
            LOGGER.info("Request completed: " + method + " " + fullURL + " (" + duration + "ms)");
        }
    }

    @Override
    public void destroy() {
        LOGGER.info("LoggingFilter destroyed");
    }
}
