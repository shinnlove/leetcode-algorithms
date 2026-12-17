package com.shinnlove.springall.algorithm.leetcode.dp_11.mask;
import java.util.Map;
import java.util.List;
import java.util.HashMap;
import java.util.ArrayList;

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
 * LeetCode 638 · 大礼包 / Shopping Offers · Medium
 * 配套笔记  ../LT_0638_动态规划_大礼包.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,5],[[3,0,5],[1,2,10]],[3,2]] → 14
 * 自测  为每一位写出对应对象。用只有一个置位的状态检验加入、移出或覆盖操作。
 * 11_动态规划 / 12_状态压缩 · 全局 #1183
 * https://leetcode.cn/problems/shopping-offers/
 * 状态压缩 + 记忆化搜索、DFS、回溯
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0638.Shopping%20Offers/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/638.%20Shopping%20Offers
 */
public class LT0638ShoppingOffers {
    public int shoppingOffers(List<Integer> price, List<List<Integer>> special, List<Integer> needs) {
        return new Method1.Solution().shoppingOffers(price, special, needs);
    }

    public int shoppingOffersV2(List<Integer> price, List<List<Integer>> special, List<Integer> needs) {
        return new Method2.Solution().shoppingOffers(price, special, needs);
    }

    /**
     * 解法 1 · 状态压缩 + 记忆化搜索
     * 物品种类 $n≤ 6$、每种至多买 $10$ 件，暴力枚举每个礼包使用次数会重复大量相同剩余清单。 把每种需求用 $4$ 位打进一个整数，对剩余清单记忆化：先算原价买完，再尝试每个礼包（分量都不超过剩余）并递归。状态数可接受。
     * 时间复杂度 O(nkm^n)，空间复杂度 O(nm^n)。其中 n 表示物品的种类，而 k 和 m 分别表示大礼包的数量以及每种物品的最大需求量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0638.Shopping%20Offers/README.md
     */
    public static class Method1 {
        public static class Solution {
            private final int bits = 4;
            private int n;
            private List<Integer> price;
            private List<List<Integer>> special;
            private Map<Integer, Integer> f = new HashMap<>();

            public int shoppingOffers(
                List<Integer> price, List<List<Integer>> special, List<Integer> needs) {
                n = needs.size();
                this.price = price;
                this.special = special;
                int mask = 0;
                for (int i = 0; i < n; ++i) {
                    // 1. 样例 1 中，观察本行执行后 mask 的变化（节选）  3 → 35。
                    mask |= needs.get(i) << (i * bits);
                }
                return dfs(mask);
            }

            private int dfs(int cur) {
                if (f.containsKey(cur)) {
                    return f.get(cur);
                }
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    ans += price.get(i) * (cur >> (i * bits) & 0xf);
                }
                for (List<Integer> offer : special) {
                    int nxt = cur;
                    boolean ok = true;
                    for (int j = 0; j < n; ++j) {
                        if ((cur >> (j * bits) & 0xf) < offer.get(j)) {
                            ok = false;
                            break;
                        }
                        nxt -= offer.get(j) << (j * bits);
                    }
                    if (ok) {
                        // 2. ans 是滚动维护的历史最小值。新候选 offer.get(n) + dfs(nxt) 不能改进时保留原值。
                        ans = Math.min(ans, offer.get(n) + dfs(nxt));
                    }
                }
                f.put(cur, ans);
                return ans;
            }
        }
    }

    /**
     * 解法 2 · DFS、回溯
     * 以 dfs(price, special, needs, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 时间 O(／special／／needs／k), 其中 k = \text{max of needs} = 6，空间 O(6)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/638.%20Shopping%20Offers
     */
    public static class Method2 {
        public static class Solution {
          public int shoppingOffers(List<Integer> price, List<List<Integer>> special, List<Integer> needs) {
            return dfs(price, special, needs, 0);
          }

          private int dfs(List<Integer> price, List<List<Integer>> special, List<Integer> needs, int s) {
            int ans = 0;
            for (int i = 0; i < needs.size(); ++i)
              ans += needs.get(i) * price.get(i);

            for (int i = s; i < special.size(); ++i) {
              List<Integer> offer = special.get(i);
              if (isValid(offer, needs)) {
                // Use the special[i].
                for (int j = 0; j < needs.size(); ++j)
                  needs.set(j, needs.get(j) - offer.get(j));
                // 样例 1 中，观察本行执行后 ans 的变化（节选）  15 → 14。
                ans = Math.min(ans, offer.get(offer.size() - 1) + dfs(price, special, needs, i));
                // Unuse the special[i] (backtracking).
                for (int j = 0; j < needs.size(); ++j)
                  needs.set(j, needs.get(j) + offer.get(j));
              }
            }

            return ans;
          }

          // Returns true if this special offer is a valid one.
          private boolean isValid(List<Integer> offer, List<Integer> needs) {
            for (int i = 0; i < needs.size(); ++i)
              if (offer.get(i) > needs.get(i))
                return false;
            return true;
          }
        }
    }


    /**
     * 解法 3 · 哈希表、哈希集合
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0601_0700/s0638_shopping_offers/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int shoppingOffers(
                    List<Integer> price, List<List<Integer>> special, List<Integer> needs) {
                Map<List<Integer>, Integer> map = new HashMap<>();
                shoppingOffersUtil(price, special, needs, map);
                return map.get(needs);
            }

            private int shoppingOffersUtil(
                    List<Integer> price,
                    List<List<Integer>> special,
                    List<Integer> needs,
                    Map<List<Integer>, Integer> map) {
                if (map.containsKey(needs)) {
                    return map.get(needs);
                }
                Integer ans = computePrice(price, needs);
                for (int i = 0; i < special.size(); i++) {
                    if (verify(special.get(i), needs)) {
                        ans =
                                Math.min(
                                        special.get(i).get(needs.size())
                                                + shoppingOffersUtil(
                                                        price,
                                                        special,
                                                        updatedNeeds(needs, special.get(i)),
                                                        map),
                                        ans);
                    }
                }
                map.put(needs, ans);
                return map.get(needs);
            }

            private List<Integer> updatedNeeds(List<Integer> needs, List<Integer> special) {
                List<Integer> updatedNeeds = new ArrayList<>(needs);
                for (int i = 0; i < needs.size(); i++) {
                    updatedNeeds.set(i, updatedNeeds.get(i) - special.get(i));
                }
                return updatedNeeds;
            }

            private boolean verify(List<Integer> special, List<Integer> needs) {
                for (int i = 0; i < needs.size(); i++) {
                    if (special.get(i) > needs.get(i)) {
                        return false;
                    }
                }
                return true;
            }

            private Integer computePrice(List<Integer> price, List<Integer> needs) {
                int ans = 0;
                for (int i = 0; i < needs.size(); i++) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  6 → 16 → 0 → 10。
                    ans += (needs.get(i) * price.get(i));
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(638, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":638,\"name\":\"shoppingOffers\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,5],[[3,0,5],[1,2,10]],[3,2]],\"expected\":14},{\"inputs\":[[2,3,4],[[1,1,0,4],[2,2,1,9]],[1,2,1]],\"expected\":11}]}";
}
