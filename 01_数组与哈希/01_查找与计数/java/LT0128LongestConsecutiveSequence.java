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
 * LeetCode 128 · 最长连续序列 / Longest Consecutive Sequence · Medium
 * 配套笔记  ../LT_0128_数组与哈希_最长连续序列.md
 * 手算样例 1（参数列表 → 参考结果）  [[100,4,200,1,3,2]] → 4
 * 自测  [100,4,200,1,3,2,2] 中最长连续段是 1 到 4，重复的 2 不增加长度，输入位置也不必相邻。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #16
 * https://leetcode.cn/problems/longest-consecutive-sequence/
 * 哈希表、哈希表（优化）、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0128.Longest%20Consecutive%20Sequence/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-consecutive-sequence.md
 */
public class LT0128LongestConsecutiveSequence {
    public int longestConsecutive(int[] nums) {
        return new Method1.Solution().longestConsecutive(nums);
    }

    public int longestConsecutiveV2(int[] nums) {
        return new Method2.Solution().longestConsecutive(nums);
    }

    public int longestConsecutiveV3(int[] nums) {
        return new Method3.Solution().longestConsecutive(nums);
    }

    /**
     * 解法 1 · 哈希表
     * 排序后扫连续段是 $O(n log n)$，题目要求 $O(n)$。 $n ≤ 10^5$。放入哈希集合后，从每个尚未删除的 $x$ 向右延伸，直到断掉，并把这段长度记在起点上，供更早的起点拼接。每个数进出集合一次。 我们可以用一个哈希表 $s$ 存储数组中所有的元素，用一个变量 $ans$ 记录最长连续序列的长度，用一个哈希表 $d$ 记录每个元素 $x$ 所在的连续序列的长度。 接下来，我们遍历数组中每个元素 $x$，用一个临时变量 $y$ 记录当前连续序列的最大值，初始时 $y = x$。然后，我们不断尝试匹配 $y+1, y+2, y+3, \dots$，直到匹配不到为止，过程中将匹配到的元素从哈希表 $s$ 中移除。那么，当前元素 $x$ 所在的连续序列的长度即为 $d[x] = d[y] + y - x$，然后更新答案 $ans = max(ans, d[x])$。 遍历结束后，返回答案 $ans$ 即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0128.Longest%20Consecutive%20Sequence/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int longestConsecutive(int[] nums) {
                // 排序后扫连续段是 O(n \log n)，题目要求 O(n)。 n \le 10^5。放入哈希集合后，从每个尚未删除的 x 向右延伸，直到断掉，并把这段长度记在起点上，供更早的起点拼接。每个数进出集合一次。
                Set<Integer> s = new HashSet<>();
                for (int x : nums) {
                    s.add(x);
                }
                int ans = 0;
                Map<Integer, Integer> d = new HashMap<>();
                for (int x : nums) {
                    int y = x;
                    while (s.contains(y)) {
                        // 1. 删除已遍历的值，使每个不同的数字最多被这一层循环消费一次。
                        s.remove(y++);
                    }
                    // 2. 若 y 恰好是已算过的连续段起点，可以把它的长度接在刚走过的区间后。
                    d.put(x, d.getOrDefault(y, 0) + y - x);
                    ans = Math.max(ans, d.get(x));
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希表（优化）
     * 方法一额外用哈希表记下每段长度以便拼接。若只从「 $x-1$ 不在集合中」的位置开始向右数，则 $x$ 一定是某段起点，不必再保存 $d$。实现更短，仍保证每个数被访问常数次。 与方法一类似，我们用一个哈希表 $s$ 存储数组中所有的元素，用一个变量 $ans$ 记录最长连续序列的长度。但是，我们不再使用哈希表 $d$ 记录每个元素 $x$ 所在的连续序列的长度，在遍历的过程中，跳过那些 $x-1$ 也在哈希表 $s$ 中的元素，如果 $x-1$ 在哈希表 $s$ 中，那么 $x$ 一定不是连续序列的起点，因此我们可以直接跳过 $x$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0128.Longest%20Consecutive%20Sequence/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int longestConsecutive(int[] nums) {
                // 方法一额外用哈希表记下每段长度以便拼接。若只从「 x-1 不在集合中」的位置开始向右数，则 x 一定是某段起点，不必再保存 d。实现更短，仍保证每个数被访问常数次。
                Set<Integer> s = new HashSet<>();
                for (int x : nums) {
                    // 1. 样例 1 中，观察本行执行后 s 的变化（节选）  [100] → [100,4] → [100,4,200] → [1,100,4,200]。
                    s.add(x);
                }
                int ans = 0;
                for (int x : s) {
                    if (!s.contains(x - 1)) {
                        int y = x + 1;
                        while (s.contains(y)) {
                            ++y;
                        }
                        // 2. ans 是滚动维护的历史最大值。新候选 y - x 不能改进时保留原值。
                        ans = Math.max(ans, y - x);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 排序
     * If we sort the numbers first, then all consecutive values will appear next to each other. This makes it easy to walk through the sorted list and count how long each consecutive sequence is. We simply move forward while the current number matches the expected next value in the sequence. Duplicates don’t affect the result—they are just skipped—while gaps reset the streak count. This approach is simpler and more organized than…
     * 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-consecutive-sequence.md
     */
    public static class Method3 {
        public static class Solution {
            public int longestConsecutive(int[] nums) {
                if (nums.length == 0) {
                    return 0;
                }
                // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                int res = 0, curr = nums[0], streak = 0, i = 0;

                while (i < nums.length) {
                    if (curr != nums[i]) {
                        curr = nums[i];
                        streak = 0;
                    }
                    while (i < nums.length && nums[i] == curr) {
                        i++;
                    }
                    // 2. 样例 1 中，观察本行执行后 streak 的变化（节选）  1 → 2 → 3 → 4。
                    streak++;
                    curr++;
                    // 3. res 是滚动维护的历史最大值。新候选 streak 不能改进时保留原值。
                    res = Math.max(res, streak);
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(128, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":128,\"name\":\"longestConsecutive\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[100,4,200,1,3,2]],\"expected\":4},{\"inputs\":[[0,3,7,2,5,8,4,6,0,1]],\"expected\":9},{\"inputs\":[[1,0,1,2]],\"expected\":3},{\"inputs\":[[5,-5,-5]],\"expected\":1},{\"inputs\":[[-5,-1,3]],\"expected\":1},{\"inputs\":[[5,-3,2]],\"expected\":1},{\"inputs\":[[0,0,-1,-5]],\"expected\":2},{\"inputs\":[[3,-3,3,4,-1]],\"expected\":2},{\"inputs\":[[5,-5,1,4,-3,1]],\"expected\":2},{\"inputs\":[[4,-1,-3,-3,0]],\"expected\":2},{\"inputs\":[[-1]],\"expected\":1},{\"inputs\":[[5,-5,5,1,3,4]],\"expected\":3},{\"inputs\":[[-4,0,5,-5,5,-3,-4,4,0]],\"expected\":3},{\"inputs\":[[5,-2,-1,2,-4,1,0,-3,5]],\"expected\":7},{\"inputs\":[[2,-4,1,0,-4,-4,3]],\"expected\":4},{\"inputs\":[[3,-5,-2,3,-4,0,2]],\"expected\":2},{\"inputs\":[[3,3,5,2,2,-5,-2]],\"expected\":2},{\"inputs\":[[-3,5]],\"expected\":1},{\"inputs\":[[5,1,-2,5,-1,-1]],\"expected\":2},{\"inputs\":[[1,5,5,2,-4,1,-3]],\"expected\":2},{\"inputs\":[[1,4,5,5]],\"expected\":2},{\"inputs\":[[4,4,3,4,0,2,1,-4,-1]],\"expected\":6},{\"inputs\":[[1,3,4,4,-1,2]],\"expected\":4},{\"inputs\":[[4,0,0,3]],\"expected\":2},{\"inputs\":[[-1,-2,3,-3,0,-4,1,-1,-3]],\"expected\":6},{\"inputs\":[[-2,4,3,-2,1,4]],\"expected\":2},{\"inputs\":[[1,0,-3,-4,1,-5,2]],\"expected\":3},{\"inputs\":[[3,-4,5,-5,5]],\"expected\":2},{\"inputs\":[[-1,-4,-4,-5,3]],\"expected\":2},{\"inputs\":[[-3,1,1,0]],\"expected\":2},{\"inputs\":[[4,0]],\"expected\":1},{\"inputs\":[[-1,4,4,0,-2,4,0,4,3]],\"expected\":3},{\"inputs\":[[-3,5,-5,-5,-4,5]],\"expected\":3},{\"inputs\":[[-4,2,1,-2,4]],\"expected\":2},{\"inputs\":[[1,1,0,3,3,4,-5]],\"expected\":2}]}";
}
