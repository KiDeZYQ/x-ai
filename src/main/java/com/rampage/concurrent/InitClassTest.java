package com.rampage.concurrent;

public class InitClassTest {

    static InitClassTest t1 = new  InitClassTest();

    static InitClassTest t2 = new  InitClassTest();

    static {
        System.out.println("静态方法");
    }

    {
        System.out.println("构造方法");
    }

    public static void main(String[] args) {
        InitClassTest t = new InitClassTest();
        /**
         * 输出顺序为：
         * 构造方法
         * 构造方法
         * 静态方法
         * 构造方法
         * 因为static域是按照代码顺序来执行的，先执行的是两个属性的定义初始化
         */

    }
}
