// LeetCode 3296 · 移山所需的最少秒数 / Minimum Number of Seconds to Make Mountain Height Zero · Medium
// 配套笔记  ../LT_3296_二分查找_移山所需的最少秒数.md
// 手算样例 1（参数列表 → 参考结果）  [4,[2,1,1]] → 3
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #1162
// https://leetcode.cn/problems/minimum-number-of-seconds-to-make-mountain-height-zero/
// 二分查找、最小堆模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3296.Minimum%20Number%20of%20Seconds%20to%20Make%20Mountain%20Height%20Zero/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/416/b/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找
// 工人 $i$ 降低 $h$ 层耗时 $wt_i· h(h+1)/2$，可并行，求使总降低量达到 $H$ 的最短时间。 $H≤ 10^5$、工人 $10^4$，枚举时间不可行。时间越大完成量越大，可二分。 $check(t)$ 对每个工人解不等式得到其在 $t$ 内最多降低的层数并求和。二分上界取足够大的常数（如 $10^{16}$），`bisect_left` 找最小可行 $t$。
// 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 为工人的数量，而 M 为二分查找的右边界，本题中 M = 10^{16}。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3296.Minimum%20Number%20of%20Seconds%20to%20Make%20Mountain%20Height%20Zero/README.md
namespace method1 {
class Solution {
public:
    long long minNumberOfSeconds(int mountainHeight, vector<int>& workerTimes) {
        using ll = long long;
        ll l = 1, r = 1e16;
        auto check = [&](ll t) -> bool {
            ll h = 0;
            for (int& wt : workerTimes) {
                h += (long long) (sqrt(t * 2.0 / wt + 0.25) - 0.5);
            }
            return h >= mountainHeight;
        };
        while (l < r) {
            // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            ll mid = (l + r) >> 1;
            if (check(mid)) {
                // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                r = mid;
            } else {
                // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = mid + 1;
            }
        }
        return l;
    }
};
}

// 解法 2 · 最小堆模拟
// 循环 $mountainHeight$ 次，每次选一个「工作后总用时」最短的工人，把山的高度降低 $1$。 注意工人们是同时工作的，这个算法不是贪心，是按照事件发生顺序的模拟。
// 时间复杂度：O(mountainHeightlog n)，其中 n 是 workerTimes 的长度。 空间复杂度：O(n)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/416/b/README.md
namespace method2 {
class Solution {
public:
    long long minNumberOfSeconds(int mountainHeight, vector<int>& workerTimes) {
        // greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<tuple<long long, long long, int>, vector<tuple<long long, long long, int>>, greater<>> pq;
        for (int t : workerTimes) {
            pq.emplace(t, t, t);
        }

        long long ans = 0;
        while (mountainHeight--) {
            // 工作后总用时，当前工作（山高度降低 1）用时，workerTimes[i]
            auto [total, cur, base] = pq.top(); pq.pop();
            ans = total; // 最后一个出堆的 total 即为答案
            pq.emplace(total + cur + base, cur + base, base);
        }
        return ans;
    }
};
}

// 解法 3 · 二分答案
// 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/416/b/README.md
namespace method3 {
class Solution {
public:
    long long minNumberOfSeconds(int mountainHeight, vector<int>& workerTimes) {
        auto check = [&](long long m) {
            int left_h = mountainHeight;
            for (int t : workerTimes) {
                left_h -= ((int) sqrt(m / t * 8 + 1) - 1) / 2;
                if (left_h <= 0) {
                    return true;
                }
            }
            return false;
        };

        int max_t = ranges::max(workerTimes);
        int h = (mountainHeight - 1) / workerTimes.size() + 1;
        long long left = 0, right = (long long) max_t * h * (h + 1) / 2;
        while (left + 1 < right) {
            // 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            long long mid = (left + right) / 2;
            (check(mid) ? right : left) = mid;
        }
        return right;
    }
};
}

using Solution = method1::Solution;
