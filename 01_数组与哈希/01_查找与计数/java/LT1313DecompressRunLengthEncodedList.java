package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 1313 · 解压缩编码列表 / Decompress Run-Length Encoded List · Easy
 * 配套笔记  ../LT_1313_数组与哈希_解压缩编码列表.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4]] → [2,4,4,4]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1886
 * https://leetcode.cn/problems/decompress-run-length-encoded-list/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1313.Decompress%20Run-Length%20Encoded%20List/README.md
 */
public class LT1313DecompressRunLengthEncodedList {
    public int[] decompressRLElist(int[] nums) {
        return new Method1.Solution().decompressRLElist(nums);
    }

    /**
     * 解法 1 · 模拟
     * 编码以 $(freq,val)$ 成对给出，按题意展开即可。没有重叠或依赖，从左到右每次取出一对，把 $val$ 重复 $freq$ 次写入答案。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。我们只需要遍历一次数组 nums 即可。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1313.Decompress%20Run-Length%20Encoded%20List/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] decompressRLElist(int[] nums) {
                List<Integer> ans = new ArrayList<>();
                for (int i = 0; i < nums.length; i += 2) {
                    for (int j = 0; j < nums[i]; ++j) {
                        // 样例 1 中，观察本行执行后 ans 的变化（节选）  [2] → [2,4] → [2,4,4] → [2,4,4,4]。
                        ans.add(nums[i + 1]);
                    }
                }
                return ans.stream().mapToInt(i -> i).toArray();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1313, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1313,\"name\":\"decompressRLElist\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4]],\"expected\":[2,4,4,4]},{\"inputs\":[[1,1,2,3]],\"expected\":[1,3,3]}]}";
}
