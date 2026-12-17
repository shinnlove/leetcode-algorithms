package com.shinnlove.springall.algorithm.leetcode.design_14.containers;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 1628 · 设计带解析函数的表达式树 / Design an Expression Tree With Evaluate Function · Medium
 * 配套笔记  ../LT_1628_数据结构设计_设计带解析函数的表达式树.md
 * 手算样例 1（参数列表 → 参考结果）  [["3","4","+","2","*","7","/"]] → 2
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #1549
 * https://leetcode.cn/problems/design-an-expression-tree-with-evaluate-function/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1628.Design%20an%20Expression%20Tree%20With%20Evaluate%20Function/README.md
 */
public class LT1628DesignAnExpressionTreeWithEvaluateFunction {
    /**
     * 解法 1 · 按后缀表达式构造语法树
     * 输入是后缀表达式，运算符总在两个操作数之后出现，适合用栈还原二叉树。 扫描记号：数字直接入栈；遇到运算符则弹出右、左孩子挂到新结点再入栈。栈底即整棵树的根。 求值时叶子返回整数值，内部结点对左右子树结果做对应四则运算（除法整除）。
     * t 个逆波兰记号，建树 O(t) 时间、O(t) 存储。每次 evaluate 访问每个节点 O(t)，递归栈 O(树高)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1628.Design%20an%20Expression%20Tree%20With%20Evaluate%20Function/README.md
     */
    public static class Method1 {
        /**
         * This is the interface for the expression tree Node.
         * You should not remove it, and you can define some classes to implement it.
         */

        public static abstract class Node {
            public abstract int evaluate();
            // define your fields here
            protected String val;
            protected Node left;
            protected Node right;
        };

        public static class MyNode extends Node {
            public MyNode(String val) {
                this.val = val;
            }

            public int evaluate() {
                if (isNumeric()) {
                    return Integer.parseInt(val);
                }
                // 样例 1 中，观察本行执行后 leftVal 的变化（节选）  3 → 7 → 14。
                int leftVal = left.evaluate();
                int rightVal = right.evaluate();
                if (Objects.equals(val, "+")) {
                    return leftVal + rightVal;
                }
                if (Objects.equals(val, "-")) {
                    return leftVal - rightVal;
                }
                if (Objects.equals(val, "*")) {
                    return leftVal * rightVal;
                }
                if (Objects.equals(val, "/")) {
                    return leftVal / rightVal;
                }
                return 0;
            }

            public boolean isNumeric() {
                for (char c : val.toCharArray()) {
                    if (!Character.isDigit(c)) {
                        return false;
                    }
                }
                return true;
            }
        }

        /**
         * This is the TreeBuilder class.
         * You can treat it as the driver code that takes the postinfix input
         * and returns the expression tree represnting it as a Node.
         */

        public static class TreeBuilder {
            Node buildTree(String[] postfix) {
                Deque<MyNode> stk = new ArrayDeque<>();
                for (String s : postfix) {
                    MyNode node = new MyNode(s);
                    if (!node.isNumeric()) {
                        node.right = stk.pop();
                        node.left = stk.pop();
                    }
                    stk.push(node);
                }
                return stk.peek();
            }
        };

        /**
         * Your TreeBuilder object will be instantiated and called as such:
         * TreeBuilder obj = new TreeBuilder();
         * Node expTree = obj.buildTree(postfix);
         * int ans = expTree.evaluate();
         */
    }

    public static void main(String[] args) {
        ExampleRunner.run(1628, new Class<?>[]{Method1.TreeBuilder.class}, CASES);
    }

    private static final String CASES = "{\"id\":1628,\"name\":\"buildTree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"3\",\"4\",\"+\",\"2\",\"*\",\"7\",\"/\"]],\"expected\":2},{\"inputs\":[[\"4\",\"5\",\"7\",\"2\",\"+\",\"-\",\"*\"]],\"expected\":-16}]}";
}
