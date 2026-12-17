package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;
import java.util.Stack;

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
 * LeetCode 388 · 文件的最长绝对路径 / Longest Absolute File Path · Medium
 * 配套笔记  ../LT_0388_栈与队列_文件的最长绝对路径.md
 * 手算样例 1（参数列表 → 参考结果）  ["dir＼n＼tsubdir1＼n＼tsubdir2＼n＼t＼tfile.ext"] → 20
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #639
 * https://leetcode.cn/problems/longest-absolute-file-path/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0388.Longest%20Absolute%20File%20Path/README.md
 */
public class LT0388LongestAbsoluteFilePath {
    public int lengthLongestPath(String input) {
        return new Method1.Solution().lengthLongestPath(input);
    }

    /**
     * 解法 1 · 按目录深度维护路径长度
     * 由制表符表示的目录树求最长文件绝对路径。按行模拟进目录即可，无需建整棵树。 栈保存各层目录路径长度。当前缩进浅于栈则弹出。非文件则压入「父长度+1+本名」；文件则用该长度更新答案。点号判定文件。
     * 每个元素至多入栈和出栈各一次。时间 O(n)，辅助 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0388.Longest%20Absolute%20File%20Path/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int lengthLongestPath(String input) {
                int i = 0;
                int n = input.length();
                int ans = 0;
                Deque<Integer> stack = new ArrayDeque<>();
                while (i < n) {
                    int ident = 0;
                    for (; input.charAt(i) == '\t'; i++) {
                        ident++;
                    }

                    int cur = 0;
                    boolean isFile = false;
                    for (; i < n && input.charAt(i) != '\n'; i++) {
                        // 1. 样例 1 中，观察本行执行后 cur 的变化（节选）  1 → 2 → 3 → 1。
                        cur++;
                        if (input.charAt(i) == '.') {
                            isFile = true;
                        }
                    }
                    i++;

                    // popd
                    while (!stack.isEmpty() && stack.size() > ident) {
                        stack.pop();
                    }

                    if (stack.size() > 0) {
                        cur += stack.peek() + 1;
                    }

                    // pushd
                    if (!isFile) {
                        stack.push(cur);
                        continue;
                    }

                    // 2. ans 是滚动维护的历史最大值。新候选 cur 不能改进时保留原值。
                    ans = Math.max(ans, cur);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 栈
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/388.%20Longest%20Absolute%20File%20Path
     */
    public static class Method2 {
        public static class T {
          public int depth;
          public int length;
          public T(int depth, int length) {
            this.depth = depth;
            this.length = length;
          }
        }

        public static class Solution {
          public int lengthLongestPath(String input) {
            int ans = 0;
            Deque<T> stack = new ArrayDeque<>();
            stack.push(new T(-1, 0));

            for (String token : input.split("\n")) {
              final int depth = getDepth(token);
              // 样例 1 中，观察本行执行后 token 的变化（节选）  "dir" → "subdir1" → "subdir2" → "file.ext"。
              token = token.replace("\t", "");
              while (depth <= stack.peek().depth)
                stack.pop();
              if (token.contains(".")) // `token` is file.
                ans = Math.max(ans, stack.peek().length + token.length());
              else // directory + '/'
                stack.push(new T(depth, stack.peek().length + token.length() + 1));
            }

            return ans;
          }

          private int getDepth(final String token) {
            return (int) token.chars().filter(c -> c == '\t').count();
          }
        }
    }


    /**
     * 解法 3 · 单调栈
     * 与首解相比，省去双端队列。 完整实现位于本题的 Java 文件。返回处 `return longestLen` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_388.java
     */
    public static class Method3 {
        public static class Solution {
        public int lengthLongestPath(String input) {
            Stack<Integer> stack = new Stack();
            int longestLen = 0;
            int currDirLen = 0;
            int i = 0;
            int currLevel = 0;
            int nextLevel = 0;
            boolean isFile = false;
            Character period = '.';
            Character space = ' ';
            // 1. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
            while (i < input.length()) {
                currLevel = nextLevel;
                int currStrLen = 0;
                while (i < input.length()
                        && (Character.isLetterOrDigit(input.charAt(i))
                                || period.equals(input.charAt(i))
                                || space.equals(input.charAt(i)))) {
                    if (period.equals(input.charAt(i))) {
                        isFile = true;
                    }
                    i++;
                    // 2. 样例 1 中，观察本行执行后 currStrLen 的变化（节选）  1 → 2 → 3 → 1。
                    currStrLen++;
                }
                if (isFile) {
                    // 3. longestLen 是滚动维护的历史最大值。新候选 currDirLen + currStrLen 不能改进时保留原值。
                    longestLen = Math.max(longestLen, currDirLen + currStrLen);
                } else {
                    currDirLen += currStrLen + 1;
                    stack.push(currStrLen + 1);
                }

                nextLevel = 0;
                i = i + 1; // increment one to let it pass "\n" and start from "\t"
                while (i < input.length() - 1 && input.substring(i, i + 1).equals("\t")) {
                    nextLevel++;
                    i = i + 1;
                }

                if (nextLevel < currLevel) {
                    int j = 0;
                    if (isFile) {
                        while (!stack.isEmpty() && j < (currLevel - nextLevel)) {
                            currDirLen -= stack.pop();
                            j++;
                        }
                    } else {
                        while (!stack.isEmpty() && j <= (currLevel - nextLevel)) {
                            currDirLen -= stack.pop();
                            j++;
                        }
                    }
                } else if (nextLevel == currLevel) {
                    if (!isFile && !stack.isEmpty()) {
                        currDirLen -= stack.pop();
                    }
                }

                if (nextLevel == 0) {
                    currDirLen = 0;
                    stack.clear();
                }

                isFile = false;
            }

            return longestLen;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(388, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":388,\"name\":\"lengthLongestPath\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"dir\\n\\tsubdir1\\n\\tsubdir2\\n\\t\\tfile.ext\"],\"expected\":20},{\"inputs\":[\"dir\\n\\tsubdir1\\n\\t\\tfile1.ext\\n\\t\\tsubsubdir1\\n\\tsubdir2\\n\\t\\tsubsubdir2\\n\\t\\t\\tfile2.ext\"],\"expected\":32},{\"inputs\":[\"a\"],\"expected\":0}]}";
}
