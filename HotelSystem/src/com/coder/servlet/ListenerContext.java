package com.coder.servlet;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.util.Timer;

@WebListener
public class ListenerContext implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("项目启动...");
        Timer timer = new Timer();
//        timer.schedule(new TimerTask() {
//            public void run() {
//                System.out.println(DateTimeFormatter.ofPattern("yyyy-MM--dd HH:mm:ss").format(
//                        LocalDateTime.now()
//                ));
//            }
//        }, 0, 3000);
    }
}
