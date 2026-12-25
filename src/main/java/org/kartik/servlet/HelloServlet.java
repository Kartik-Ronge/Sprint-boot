package org.kartik.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/hello")
public class HelloServlet extends HttpServlet {
    public HelloServlet(){
        System.out.println("hello servelet constructor called");
    }

    @Override
    public void init(){
        System.out.println("Init method callded");
    }

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setStatus(200);
        response.setContentType("text/plain");
        response.getWriter().write("Hello world");
    }

    @Override
    public void destroy(){
        System.out.println("Destroy method called");
    }
}
