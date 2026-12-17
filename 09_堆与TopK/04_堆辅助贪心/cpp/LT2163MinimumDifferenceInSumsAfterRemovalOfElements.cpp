// LeetCode 2163 · 删除元素后和的最小差值 / Minimum Difference in Sums After Removal of Elements · Hard
// 配套笔记  ../LT_2163_堆与TopK_删除元素后和的最小差值.md
// 手算样例 1（参数列表 → 参考结果）  [[3,1,2]] → -1
// 自测  加入一个新候选后，若资源限制被打破，应当舍弃哪一个？用两个优先级相反的候选检验。
// 09_堆与TopK / 04_堆辅助贪心 · 全局 #706
// https://leetcode.cn/problems/minimum-difference-in-sums-after-removal-of-elements/
// 优先队列（大小根堆）+ 前后缀和 + 枚举分割点
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2163.Minimum%20Difference%20in%20Sums%20After%20Removal%20of%20Elements/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 优先队列（大小根堆）+ 前后缀和 + 枚举分割点
// 删去 $n$ 个元素后，前 $n$ 个之和与后 $n$ 个之和的差要最小。等价于选一个分割点，左边保留最小的 $n$ 个，右边保留最大的 $n$ 个。枚举保留集合为组合数，不可行。 用大根堆维护前缀中最小 $n$ 元的和 $pre[i]$，用小根堆维护后缀中最大 $n$ 元的和 $suf[i]$。分割点 $i\in[n,2n]$ 处差为 $pre[i]-suf[i+1]$。 两边各扫一遍堆，再枚举分割点取最小差。 题目实际上等价于在 $nums$ 中找到一个分割点，将数组分成左右两部分，在前一部分中选取最小的 $n$ 个元素，在后一部分中选取最大的 $n$ 个元素，使得两部分和的差值最小。 我们可以用一个大根堆维护前缀中最小的 $n$ 个元素，用一个小根堆维护后缀中最大的 $n$ 个元素。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2163.Minimum%20Difference%20in%20Sums%20After%20Removal%20of%20Elements/README.md
namespace method1 {
class Solution {
public:
    long long minimumDifference(vector<int>& nums) {
        int m = nums.size();
        int n = m / 3;

        using ll = long long;
        ll s = 0;
        ll pre[m + 1];
        // 1. 默认优先队列先取最大值。若存放的是相反数，比较时要把符号换回。
        priority_queue<int> q1;
        for (int i = 1; i <= n * 2; ++i) {
            int x = nums[i - 1];
            // 2. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
            s += x;
            q1.push(x);
            if (q1.size() > n) {
                s -= q1.top();
                q1.pop();
            }
            pre[i] = s;
        }
        s = 0;
        ll suf[m + 1];
        // 3. greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<int, vector<int>, greater<int>> q2;
        for (int i = m; i > n; --i) {
            int x = nums[i - 1];
            s += x;
            q2.push(x);
            if (q2.size() > n) {
                s -= q2.top();
                q2.pop();
            }
            suf[i] = s;
        }
        ll ans = 1e18;
        for (int i = n; i <= n * 2; ++i) {
            ans = min(ans, pre[i] - suf[i + 1]);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
