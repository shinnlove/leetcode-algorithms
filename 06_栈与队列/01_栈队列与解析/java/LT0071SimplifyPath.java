package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;
import java.util.LinkedList;
import java.util.Arrays;
import java.util.Set;
import java.util.Deque;
import java.util.HashSet;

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
 * LeetCode 71 · 简化路径 / Simplify Path · Medium
 * 配套笔记  ../LT_0071_栈与队列_简化路径.md
 * 路径段栈处理点与双点。
 * 手算样例 1（参数列表 → 参考结果）  ["/home/"] → "/home"
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #111
 * https://leetcode.cn/problems/simplify-path/
 * 栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0071.Simplify%20Path/README.md
 */
public class LT0071SimplifyPath {
    public String simplifyPath(String path) {
        return new Method1.Solution().simplifyPath(path);
    }

    /**
     * 解法 1 · 栈
     * Unix 风格路径由目录名与斜杠组成，规范过程需要消除多余斜杠、当前目录 `'.'` 以及返回上级 `'..'`。反复字符串替换在 $n ≤ 3000$ 时时间上可以接受，但连续斜杠与连续 `'..'` 叠加时规则交叉，顺序不易一次写对。 路径的本质是目录的进退：有效名字应能被 `'..'` 撤销，空段与 `'.'` 不改变当前位置。这是后进先出的结构，因此用栈保存从根到当前的目录序列。按 `'/'` 切分后逐段处理，根之上不能再退，最后将栈中目录拼成规范路径。 我们先将路径按照 `'/'` 分割成若干个子串，然后遍历每个子串，根据子串的内容进行如下操作： - 若子串为空，或者为 `'.'`，则不做任何操作，因为 `'.'` 表示当前目录； - 若子串为 `'..'`，则需要将栈顶元素弹出，因为 `'..'` 表示上一级目录； - 若子串为其他字符串，则将该子串入栈，因为该子串表示当前目录的子目录。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为路径的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0071.Simplify%20Path/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String simplifyPath(String path) {
                // Unix 风格路径由目录名与斜杠组成，规范过程需要消除多余斜杠、当前目录 '.' 以及返回上级 '..'。反复字符串替换在 n \le 3000 时时间上可以接受，但连续斜杠与连续 '..' 叠加时规则交叉，顺序不易一次写对。 路径的本质是目录的进退：有效名字应能被 '..' 撤销，空段与 '.' 不改变当前位置。这是后进先出的结构，因此用栈保存从根到当前的目录序列。按 '/' 切分后逐段处理，根之上不能再退，最后将栈中目录拼成规范路径。
                Deque<String> stk = new ArrayDeque<>();
                for (String s : path.split("/")) {
                    if ("".equals(s) || ".".equals(s)) {
                        continue;
                    }
                    if ("..".equals(s)) {
                        stk.pollLast();
                    } else {
                        stk.offerLast(s);
                    }
                }
                return "/" + String.join("/", stk);
            }
        }
    }


    /**
     * 解法 2 · 单调栈、哈希集合
     * 每次在线性容器中查找可能遍历 n 项；若外层逐项扫描，保守时间 O(n²)，辅助 O(n)。使用散列索引时查询可降为期望常数。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_71.java
     */
    public static class Method2 {
        public static class Solution {
        /*
         * For LinkedList class in Java, if you use pop(), then you'll have to use push() as its corresponding method to remove from the "top" of the stack, using pollLast() will not work.
         */
        public String simplifyPath(String path) {
            Deque<String> stack = new LinkedList<>();
            Set<String> skipSet = new HashSet<>(Arrays.asList("..", ".", ""));
            for (String dir : path.split("/")) {
                if (dir.equals("..") && !stack.isEmpty()) {
                    stack.pop();
                } else if (!skipSet.contains(dir)) {
                    stack.push(dir);
                }
            }
            String result = "";
            for (String dir : stack) {
                result = "/" + dir + result;
            }
            return result.isEmpty() ? "/" : result;
        }

        }
    }


    /**
     * 解法 3 · 栈 - I
     * A Unix-style path can contain special directory references: `.` means the current directory (stay in place), and `..` means the parent directory (go up one level). Multiple slashes should be treated as a single separator. A stack is ideal here because navigating to a parent directory is just like popping from a stack, while entering a subdirectory is like pushing onto it.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/simplify-path.md
     */
    public static class Method3 {
        public static class Solution {
            public String simplifyPath(String path) {
                Stack<String> stack = new Stack<>();
                StringBuilder cur = new StringBuilder();

                for (char c : (path + "/").toCharArray()) {
                    if (c == '/') {
                        if (cur.toString().equals("..")) {
                            if (!stack.isEmpty()) stack.pop();
                        } else if (!cur.toString().equals("") && !cur.toString().equals(".")) {
                            stack.push(cur.toString());
                        }
                        cur.setLength(0);
                    } else {
                        cur.append(c);
                    }
                }

                return "/" + String.join("/", stack);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(71, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":71,\"name\":\"simplifyPath\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"/home/\"],\"expected\":\"/home\"},{\"inputs\":[\"/home//foo/\"],\"expected\":\"/home/foo\"},{\"inputs\":[\"/home/user/Documents/../Pictures\"],\"expected\":\"/home/user/Pictures\"},{\"inputs\":[\"/../\"],\"expected\":\"/\"},{\"inputs\":[\"/.../a/../b/c/../d/./\"],\"expected\":\"/.../b/d\"}]}";
}
