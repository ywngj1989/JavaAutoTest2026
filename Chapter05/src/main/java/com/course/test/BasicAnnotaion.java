package com.course.test;

import org.testng.annotations.*;


public class BasicAnnotaion {
    //最基本的注解，
    @Test
    public void testCase1(){
        System.out.println("Test这是第一个测试用例");
    }

    @Test
    public void testCase2(){
        System.out.println("Test这是第二个测试用例");
    }
    @BeforeMethod
    public void beforeMethod(){
        System.out.println("BeforeMethod在测试方法之前运行的运行了");
    }


    @AfterMethod
    public void afterMethod(){
        System.out.println("AfterMethod测试方法之后运行的");
    }

    @BeforeClass
    public void beforeClass(){
        System.out.println("beforeClass 在类运行前运行的方法");
    }
    @AfterClass
    public void afterClass(){
        System.out.println("AfterClasss在类之后运行的");
    }

    @BeforeSuite
    public void beforeSuite(){
        System.out.println("BeforeSuite测试套件");
    }
    @AfterSuite
    public void afterSuite(){
        System.out.println("AfterSuite测试套件");
    }
}
