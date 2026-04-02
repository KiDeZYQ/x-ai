package com.rampage;

import java.util.*;

public class SuffixExpression {

    private static final List<String> SYMBOLDS = Arrays.asList("+", "-", "*", "/");

    public static void main(String[] args) {
        /**
         * 算法题目：["4", "13", "5", "/", "+"] 后缀运算符，计算出结果
         */
        List<String> expressionList = List.of("4", "13", "5", "/", "+");
        SuffixExpression suffixExpression = new SuffixExpression();
        System.out.println(suffixExpression.calcSuffix(expressionList));
        expressionList = List.of("4", "13", "5", "+", "*"); // (4 * 13 + 5)  4 13 5 + *
        System.out.println(suffixExpression.calcSuffix(expressionList));
    }

    private int calcSuffix(List<String> expression) {
        Deque<Integer> numbers = new ArrayDeque<>(expression.size());
        List<String> symbols = new ArrayList<>();
        for (String element : expression) {
            if (SYMBOLDS.contains(element)) {
                symbols.add(element);
            } else {
                numbers.push(Integer.parseInt(element));
            }
        }

        for (int i = 0; i < symbols.size(); i++) {
            if (numbers.size() < 2) {
                throw new RuntimeException("非法的后缀表达式");
            }
            String symbol = symbols.get(i);
            int number1 = numbers.pop();
            int number2 = numbers.pop();
            int res = doCalc(number2, number1, symbol);
            numbers.push(res);
        }
        if (numbers.size() != 1) {
            throw new RuntimeException("不合法的后缀表达式");
        }

        return numbers.pop();
    }

    private int doCalc(int number1, int number2, String symbol) {
        if ("+".equals(symbol)) {
            return number1 + number2;
        } else if ("-".equals(symbol)) {
            return number1 - number2;
        } else if  ("*".equals(symbol)) {
            return number1 * number2;
        } else if ("/".equals(symbol)) {
            return number1 / number2;
        }
        throw new RuntimeException("不支持的操作符");
    }
}
