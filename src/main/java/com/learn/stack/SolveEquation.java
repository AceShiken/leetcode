package com.learn.stack;

import java.util.Stack;

public class SolveEquation {
    public static void main(String[] args) {
        String case1 = "3 4 +";
        String case2 = "1 2 + 3 -";
        String case3 = "4 5 6 + /";
        System.out.println(result(case1));
        System.out.println(result(case2));
        System.out.println(result(case3));
    }

    public static String result(String param) {
        String[] op = param.split(" ");
        Stack<String> stack = new Stack<>();
        for (String s : op) {
            if (tryParse(s) != null) {
                stack.push(s);
            } else {
                double num2 = tryParse(stack.pop());
                double num1 = tryParse(stack.pop());
                switch (s) {
                    case "+":
                        stack.push((num1 + num2) + "");
                        break;
                    case "-":
                        stack.push((num1 - num2) + "");
                        break;
                    case "*":
                        stack.push((num1 * num2) + "");
                        break;
                    case "/":
                        stack.push((num1 / num2) + "");
                        break;
                }
            }
        }
        return stack.pop();
    }

    public static Double tryParse(String num) {
        try {
            return Double.parseDouble(num);
        } catch (Exception e) {
            return null;
        }
    }
}
