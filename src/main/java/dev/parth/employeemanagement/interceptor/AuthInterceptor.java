package dev.parth.employeemanagement.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Slf4j
@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler){
        String authToken=request.getHeader("bhavuya-garg");
        if("1234@1234".equals(authToken)){
            log.info("request is valid");
            return true;
        }else if("123@".equals(authToken)){
            log.error("old token is being used");
            return false;
        }
        log.warn("request coming without token");
        return false;
    }
}
