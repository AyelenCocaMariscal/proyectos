package com.example.interceptores.Interceptor;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component //el inteceptor recibe las peticiones http antes que lleguen al controlador
public class LogInterceptor implements HandlerInterceptor {
    //se ejecuta antes de que el controlador procese la peticion
    @Override
    public boolean preHandle(HttpServletRequest request, 
                                HttpServletResponse response,
                                Object handler) throws Exception {
        System.out.println("Interceptando peticion.... " + request.getRequestURI());
        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, 
                                HttpServletResponse response,
                                Object handler, ModelAndView modelAndView) throws Exception {
        System.out.println("Post handle ejecutado para: " + request.getRequestURI());
    }

    @Override // se ejecuta despues de que la peticion ha sido completada y que la vista se renderizo
    public void afterCompletion(HttpServletRequest request, 
                                HttpServletResponse response,
                                Object handler, Exception ERROR) throws Exception {
        System.out.println("Despues de completar la peticion.... " + request.getRequestURI());
    }
}
