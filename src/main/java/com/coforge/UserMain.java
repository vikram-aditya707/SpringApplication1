package com.coforge;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.coforge.model.User;

public class UserMain {

    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("beans.xml");

        User user = context.getBean("user", User.class);

        System.out.println("User ID : " + user.getUserId());
        System.out.println("User Name : " + user.getUserName());
        System.out.println("User Age : " + user.getUserAge());

        ((ClassPathXmlApplicationContext) context).close();
    }
}