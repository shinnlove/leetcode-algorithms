// LeetCode 904 · 水果成篮 / Fruit Into Baskets · Medium
// 配套笔记  ../LT_0904_滑动窗口_水果成篮.md
// 最多保留两种水果。
// 手算样例 1（参数列表 → 参考结果）  [[1,2,1]] → 3
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #195
// https://leetcode.cn/problems/fruit-into-baskets/
// 哈希表 + 滑动窗口、单调变长滑动窗口、滑动窗口 - III
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0904.Fruit%20Into%20Baskets/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/fruit-into-baskets.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 滑动窗口
// 所求为至多含两种水果的最长子数组。 $n≤ 10^5$，枚举左右端点再统计种类不可行。右端每纳入一种水果，种类超过 $2$ 时必须右移左端。 用计数表维护窗口内各水果个数，种类由哈希表大小给出；每当种类大于 $2$ 就弹出左端，并记录窗口长度的最大值。 我们用哈希表 $cnt$ 维护当前窗口内的水果种类以及对应的数量，用双指针 $j$ 和 $i$ 维护窗口的左右边界。 遍历数组 $fruits$，将当前水果 $x$ 加入窗口，即 $cnt[x]++$，然后判断当前窗口内的水果种类是否超过了 $2$ 种，如果超过了 $2$ 种，就需要将窗口的左边界 $j$ 右移，直到窗口内的水果种类不超过 $2$ 种为止。然后更新答案，即 $ans = max(ans, i - j + 1)$。 遍历结束后，即可得到最终的答案。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 fruits 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0904.Fruit%20Into%20Baskets/README.md
namespace method1 {
class Solution {
public:
    int totalFruit(vector<int>& fruits) {
        unordered_map<int, int> cnt;
        int ans = 0;
        for (int i = 0, j = 0; i < fruits.size(); ++i) {
            int x = fruits[i];
            // 1. cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[x];
            while (cnt.size() > 2) {
                int y = fruits[j++];
                if (--cnt[y] == 0) {
                    cnt.erase(y);
                }
            }
            // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, i - j + 1);
        }
        return ans;
    }
};
}

// 解法 2 · 单调变长滑动窗口
// 方法一在种类超限时缩小窗口并反复更新答案，但题目只要最大长度，历史更短的窗口不必保留。窗口只增不减：种类超过 $2$ 时左端同步前进一步，遍历结束时 $n-j$ 即为最大可行窗口。 在方法一中，我们发现，窗口大小会时而变大，时而变小，这就需要我们每一次更新答案。 但本题实际上求的是水果的最大数目，也就是“最大”的窗口，我们没有必要缩小窗口，只需要让窗口单调增大。于是代码就少了每次更新答案的操作，只需要在遍历结束后将此时的窗口大小作为答案返回即可。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 fruits 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0904.Fruit%20Into%20Baskets/README.md
namespace method2 {
class Solution {
public:
    int totalFruit(vector<int>& fruits) {
        unordered_map<int, int> cnt;
        int j = 0, n = fruits.size();
        for (int& x : fruits) {
            // cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[x];
            if (cnt.size() > 2) {
                int y = fruits[j++];
                if (--cnt[y] == 0) {
                    cnt.erase(y);
                }
            }
        }
        return n - j;
    }
};
}

// 解法 3 · 滑动窗口 - III
// Since we only track two fruit types, we can avoid using a hash map entirely. Instead, we store the two fruit types and the last index where each appeared. When a third type appears, we can immediately jump the left pointer to just after the earlier of the two last indices. This approach uses `O(1)` space and handles the window adjustment in constant time by directly computing where the new window should start.
// 时间: O(n) 空间: O(1) extra space.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/fruit-into-baskets.md
namespace method3 {
class Solution {
public:
    int totalFruit(vector<int>& fruits) {
        int l = 0, fruit1_lastIdx = 0, fruit2_lastIdx = -1;
        int fruit1 = fruits[0], fruit2 = -1, total = 1, res = 1;

        for (int r = 0; r < fruits.size(); r++) {
            int f = fruits[r];
            if (f == fruit1) {
                total++;
                fruit1_lastIdx = r;
            } else if (f == fruit2 || fruit2 == -1) {
                total++;
                fruit2_lastIdx = r;
                fruit2 = f;
            } else {
                if (fruit2_lastIdx == min(fruit1_lastIdx, fruit2_lastIdx)) {
                    swap(fruit1_lastIdx, fruit2_lastIdx);
                    swap(fruit1, fruit2);
                }
                total -= (fruit1_lastIdx - l + 1);
                l = fruit1_lastIdx + 1;
                fruit1 = f;
                fruit1_lastIdx = r;
            }
            // 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
            res = max(res, r - l + 1);
        }
        return res;
    }
};
}

using Solution = method1::Solution;
