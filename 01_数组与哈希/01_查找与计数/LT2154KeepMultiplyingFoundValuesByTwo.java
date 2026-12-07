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
 * LeetCode 2154 · 将找到的值乘以 2 / Keep Multiplying Found Values by Two · Easy
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1541
 * https://leetcode.cn/problems/keep-multiplying-found-values-by-two/
 * 哈希表、逐项迭代、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2154.Keep%20Multiplying%20Found%20Values%20by%20Two/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2154.%20Keep%20Multiplying%20Found%20Values%20by%20Two
 */
public class LT2154KeepMultiplyingFoundValuesByTwo {
    public int findFinalValue(int[] nums, int original) {
        return new Method1.Solution().findFinalValue(nums, original);
    }

    public int findFinalValueV2(int[] nums, int original) {
        return new Method2.Solution().findFinalValue(nums, original);
    }

    public int findFinalValueV3(int[] nums, int original) {
        return new Method3.Solution().findFinalValue(nums, original);
    }

    /**
     * 解法 1 · 哈希表
     * 只要 $original$ 仍在数组中就乘 $2$。数组长度与值域有限，乘二很快超出集合。线性查找每次 $O(n)$，最坏乘若干次仍可接受，但哈希可把存在性降到均摊 $O(1)$。 把 $nums$ 放入集合，循环左移 $original$ 直到不在集合中。 答案即最终的 $original$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2154.Keep%20Multiplying%20Found%20Values%20by%20Two/README.md
     */
    public static class Method1 {
        public static class Solution {

            public int findFinalValue(int[] nums, int original) {
                Set<Integer> s = new HashSet<>();
                for (int num : nums) {
                    s.add(num);
                }
                while (s.contains(original)) {
                    original <<= 1;
                }
                return original;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 完整实现位于本题的 Java 文件。返回处 `return original` 给出了这一版最终取值的位置。
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2154.%20Keep%20Multiplying%20Found%20Values%20by%20Two
     */
    public static class Method2 {
        public static class Solution {
          public int findFinalValue(int[] nums, int original) {
            boolean[] seen = new boolean[1001];

            for (final int num : nums)
              seen[num] = true;

            while (original < 1001 && seen[original])
              original *= 2;

            return original;
          }
        }
    }

    /**
     * 解法 3 · 哈希集合
     * 完整实现位于本题的 Java 文件。返回处 `return original` 给出了这一版最终取值的位置。
     * 建哈希集合 O(n)，每次将值倍增，至多 O(log(M+1)) 轮，期望总 O(n+log(M+1))，空间 O(n)。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2154.%20Keep%20Multiplying%20Found%20Values%20by%20Two
     */
    public static class Method3 {
        public static class Solution {
          public int findFinalValue(int[] nums, int original) {
            Set<Integer> numsSet = Arrays.stream(nums).boxed().collect(Collectors.toSet());
            while (numsSet.contains(original))
              original *= 2;
            return original;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2154, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2154,\"name\":\"findFinalValue\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,3,6,1,12],3],\"expected\":24},{\"inputs\":[[2,7,9],4],\"expected\":4}]}";
}
