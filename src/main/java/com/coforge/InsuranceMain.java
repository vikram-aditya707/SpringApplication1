package com.coforge;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.coforge.model.Insurance;

public class InsuranceMain {

    public static void main(String[] args) {

        ClassPathXmlApplicationContext context =
                new ClassPathXmlApplicationContext("application.xml");

        Insurance insurance =
                context.getBean("insurance", Insurance.class);

        System.out.println("Id : " + insurance.getInsuranceid());
        System.out.println("Name : " + insurance.getInsuranceName());

        context.close();
    }
}