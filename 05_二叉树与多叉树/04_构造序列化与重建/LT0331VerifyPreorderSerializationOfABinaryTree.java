package com.shinnlove.springall.algorithm.leetcode.tree_05.construct;
import java.util.Deque;
import java.util.ArrayDeque;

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
 * LeetCode 331 · 验证二叉树的前序序列化 / Verify Preorder Serialization of a Binary Tree · Medium
 * 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #1641
 * https://leetcode.cn/problems/verify-preorder-serialization-of-a-binary-tree/
 * 栈、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0331.Verify%20Preorder%20Serialization%20of%20a%20Binary%20Tree/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/331.%20Verify%20Preorder%20Serialization%20of%20a%20Binary%20Tree
 */
public class LT0331VerifyPreorderSerializationOfABinaryTree {
    public boolean isValidSerialization(String preorder) {
        return new Method1.Solution().isValidSerialization(preorder);
    }

    public boolean isValidSerializationV2(String preorder) {
        return new Method2.Solution().isValidSerialization(preorder);
    }

    /**
     * 解法 1 · 栈
     * 判断逗号分隔的先序序列是否对应一棵二叉树。结点有两个孩子，空孩子为 `#`。计数槽位可做，也可用栈归约。 遇到 `值 # #` 说明一棵叶子子树已完成，将其收成一个 `#`。反复归约后若只剩一个 `#`，则整棵树合法。非空结点后必须能配上两棵子树，否则栈无法收干净。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 preorder 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0331.Verify%20Preorder%20Serialization%20of%20a%20Binary%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isValidSerialization(String preorder) {
                List<String> stk = new ArrayList<>();
                for (String s : preorder.split(",")) {
                    stk.add(s);
                    while (stk.size() >= 3 && stk.get(stk.size() - 1).equals("#")
                        && stk.get(stk.size() - 2).equals("#") && !stk.get(stk.size() - 3).equals("#")) {
                        stk.remove(stk.size() - 1);
                        stk.remove(stk.size() - 1);
                        stk.remove(stk.size() - 1);
                        stk.add("#");
                    }
                }
                return stk.size() == 1 && stk.get(0).equals("#");
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 完整实现位于本题的 Java 文件。返回处 `return degree == 0` 给出了这一版最终取值的位置。
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/331.%20Verify%20Preorder%20Serialization%20of%20a%20Binary%20Tree
     */
    public static class Method2 {
        public static class Solution {
          public boolean isValidSerialization(String preorder) {
            int degree = 1; // out-degree (children) - in-degree (parent)

            for (final String node : preorder.split(",")) {
              if (--degree < 0) // One parent
                return false;
              if (!node.equals("#"))
                degree += 2; // Two children
            }

            return degree == 0;
          }
        }
    }


    /**
     * 解法 3 · 单调栈
     * 代码使用双端队列。 完整实现位于本题的 Java 文件。返回处 `return stack.size() == 1 && stack.peekLast().equals("#")` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_331.java
     */
    public static class Method3 {
        public static class Solution {
        public boolean isValidSerialization(String preorder) {
            /*Idea: we keep inserting the string into the stack, if it's a number, we just push it onto the stack;
             * if it's a "#", we see if the top of the stack is a "#" or not,
             * 1. if it's a "#", we pop it and keep popping numbers from the stack,
             * 2. if it's not a "#", we push the "#" onto the stack*/
            if (preorder == null || preorder.length() == 0) {
                return false;
            }
            String[] pre = preorder.split(",");
            Deque<String> stack = new ArrayDeque<>();
            for (int i = 0; i < pre.length; i++) {
                while (pre[i].equals("#") && !stack.isEmpty() && stack.peekLast().equals("#")) {
                    stack.pollLast();
                    if (stack.isEmpty()) {
                        return false;
                    }
                    stack.pollLast();
                }
                stack.addLast(pre[i]);
            }
            return stack.size() == 1 && stack.peekLast().equals("#");
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(331, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":331,\"name\":\"isValidSerialization\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"9,3,4,#,#,1,#,#,2,#,6,#,#\"],\"expected\":true},{\"inputs\":[\"1,#\"],\"expected\":false},{\"inputs\":[\"9,#,#,1\"],\"expected\":false}]}";
}
