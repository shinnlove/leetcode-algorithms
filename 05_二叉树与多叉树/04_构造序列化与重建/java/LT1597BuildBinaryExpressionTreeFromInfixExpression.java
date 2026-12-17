package com.shinnlove.springall.algorithm.leetcode.tree_05.construct;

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
 * LeetCode 1597 · 根据中缀表达式构造二叉表达式树 / Build Binary Expression Tree From Infix Expression · Hard
 * 配套笔记  ../LT_1597_二叉树与多叉树_根据中缀表达式构造二叉表达式树.md
 * 手算样例 1（参数列表 → 参考结果）  ["2+3*4"] → ["+","2","*",null,null,"3","4"]
 * 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
 * 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #1958
 * https://leetcode.cn/problems/build-binary-expression-tree-from-infix-expression/
 * 运算符优先级与双栈
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/build-binary-expression-tree-from-infix-expression.cpp
 */
public class LT1597BuildBinaryExpressionTreeFromInfixExpression {
    /**
     * 解法 1 · 运算符优先级与双栈
     * 数字压入操作数栈。同级的左结合运算先归约，右括号使归约持续到左括号；每次弹出右子树后再弹左子树。
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/build-binary-expression-tree-from-infix-expression.cpp
     */
    public static class Method1 {
        public static class Solution {
            private int priority(char op){return op=='+'||op=='-'?1:op=='*'||op=='/'?2:0;}
            private void reduce(Deque<Node> nodes,Deque<Character> ops){Node r=nodes.pop(),l=nodes.pop();Node root=new Node(ops.pop());root.left=l;root.right=r;nodes.push(root);}
            public Node expTree(String s){Deque<Node> nodes=new ArrayDeque<>();Deque<Character> ops=new ArrayDeque<>();
                for(char c:s.toCharArray()){if(Character.isDigit(c))nodes.push(new Node(c));else if(c=='(')ops.push(c);
                    else if(c==')'){while(ops.peek()!='(')reduce(nodes,ops);ops.pop();}else{
                        while(!ops.isEmpty()&&priority(ops.peek())>=priority(c))reduce(nodes,ops);ops.push(c);}}
                while(!ops.isEmpty())reduce(nodes,ops);return nodes.pop();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1597, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1597,\"name\":\"expTree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"2+3*4\"],\"expected\":[\"+\",\"2\",\"*\",null,null,\"3\",\"4\"]},{\"inputs\":[\"(2+3)*4\"],\"expected\":[\"*\",\"+\",\"4\",\"2\",\"3\"]}]}";
}
