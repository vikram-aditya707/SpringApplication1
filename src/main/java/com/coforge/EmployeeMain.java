package com.coforge;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.coforge.model.Employee;

public class EmployeeMain {

    public static void main(String[] args) {

        ClassPathXmlApplicationContext context =
                new ClassPathXmlApplicationContext("beans.xml");

        Employee emp = context.getBean("emp1", Employee.class);

        System.out.println("Employee Id : " + emp.getId());
        System.out.println("Employee Name : " + emp.getName());

        System.out.println("Address Id : " + emp.getAddress().getAddr_id());
        System.out.println("Location : " + emp.getAddress().getLocation());
        System.out.println("City : " + emp.getAddress().getCity());

        context.close();
    }
}