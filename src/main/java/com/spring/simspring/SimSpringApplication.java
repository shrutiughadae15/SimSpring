package com.spring.simspring;

import com.spring.simspring.beans.Sim;
import com.spring.simspring.config.appConfig;
import com.spring.simspring.model.User;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class SimSpringApplication {

    public static void main(String[] args){
        ApplicationContext ctx=new ClassPathXmlApplicationContext("applicationContext.xml");
        Sim s=ctx.getBean("jio",Sim.class);
        s.Calling();

        Sim jio=ctx.getBean("jio",Sim.class);
        jio.Calling();
        Sim airtel=ctx.getBean("airtel",Sim.class);
        airtel.Calling();

      ApplicationContext ctx2=new AnnotationConfigApplicationContext(appConfig.class);
      User user1=ctx2.getBean(User.class);
      user1.setSim(String.valueOf(jio));
        System.out.println(user1.toString());


//        User user1=new User("Shweta" ,"Nagpur");
//        user1.setsim(jio);
//
    }

}
