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
 * LeetCode 2424 · 最长上传前缀 / Longest Uploaded Prefix · Medium
 * 配套笔记  ../LT_2424_数据结构设计_最长上传前缀.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #1688
 * https://leetcode.cn/problems/longest-uploaded-prefix/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2424.Longest%20Uploaded%20Prefix/README.md
 */
public class LT2424LongestUploadedPrefix {
    /**
     * 解法 1 · 模拟
     * 上传与查询各至多 $2× 10^5$ 次，每次不能扫描 $[1,n]$。最长前缀是从 $1$ 起连续已上传的最大 $r$，新视频只有接到 $r+1$ 时才会推动 $r$。 用集合记录已上传编号，变量 $r$ 为当前前缀。上传后若 $r+1$ 已在集合中则循环递增。每个编号使 $r$ 前进至多一次，均摊 $O(1)$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为视频总数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2424.Longest%20Uploaded%20Prefix/README.md
     */
    public static class Method1 {
        public static class LUPrefix {
            private int r;
            private Set<Integer> s = new HashSet<>();

            public LUPrefix(int n) {
            }

            public void upload(int video) {
                // 样例 1 中，观察本行执行后 s 的变化（节选）  [3] → [1,3] → [1,2,3]。
                s.add(video);
                while (s.contains(r + 1)) {
                    ++r;
                }
            }

            public int longest() {
                return r;
            }
        }

        /**
         * Your LUPrefix object will be instantiated and called as such:
         * LUPrefix obj = new LUPrefix(n);
         * obj.upload(video);
         * int param_2 = obj.longest();
         */
    }

    public static void main(String[] args) {
        ExampleRunner.run(2424, new Class<?>[]{Method1.LUPrefix.class}, CASES);
    }

    private static final String CASES = "{\"id\":2424,\"name\":\"LUPrefix\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"LUPrefix\",\"upload\",\"longest\",\"upload\",\"longest\",\"upload\",\"longest\"],[[4],[3],[],[1],[],[2],[]]],\"expected\":[null,null,0,null,1,null,3]}]}";
}
