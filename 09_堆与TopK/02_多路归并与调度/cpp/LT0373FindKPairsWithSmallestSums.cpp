// LeetCode 373 · 查找和最小的 K 对数字 / Find K Pairs with Smallest Sums · Medium
// 配套笔记  ../LT_0373_堆与TopK_查找和最小的_K_对数字.md
// 两个有序数组的笛卡尔积，用堆懒扩展候选。
// 手算样例 1（参数列表 → 参考结果）  [[1,7,11],[2,4,6],3] → [[1,2],[1,4],[1,6]]
// 自测  某一路已经耗尽时，检查下一项应由哪一路补入，空来源是否仍可能被取到。
// 09_堆与TopK / 02_多路归并与调度 · 全局 #198
// https://leetcode.cn/problems/find-k-pairs-with-smallest-sums/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0373.Find%20K%20Pairs%20with%20Smallest%20Sums/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 按数对和堆归并
// 两升序数组中和最小的 $k$ 对。枚举全部对再排序为 $O(mn log(mn))$。固定 $nums1[i]$ 后， $j$ 增大则和增大，可用堆弹出当前最小并只扩展 $j+1$。 先把 $(nums1[i]+nums2[0], i, 0)$ 对 $i<k$ 入堆。每次弹出一对，若 $j+1$ 合法则压入同 $i$ 的下一列。至多 $k$ 次弹出。
// 令 h=min(k,m)，m 为第一个数组长度。维护 h 个候选，输出至多 k 对，时间 O((h+k) log(h+1))，辅助 O(h)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0373.Find%20K%20Pairs%20with%20Smallest%20Sums/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> kSmallestPairs(vector<int>& nums1, vector<int>& nums2, int k) {
        auto cmp = [&nums1, &nums2](const pair<int, int>& a, const pair<int, int>& b) {
            return nums1[a.first] + nums2[a.second] > nums1[b.first] + nums2[b.second];
        };

        int m = nums1.size();
        int n = nums2.size();
        vector<vector<int>> ans;
        priority_queue<pair<int, int>, vector<pair<int, int>>, decltype(cmp)> pq(cmp);
        for (int i = 0; i < min(k, m); i++)
            pq.emplace(i, 0);
        while (k-- && !pq.empty()) {
            auto [x, y] = pq.top();
            pq.pop();
            ans.emplace_back(initializer_list<int>{nums1[x], nums2[y]});
            if (y + 1 < n)
                pq.emplace(x, y + 1);
        }

        return ans;
    }
};
}

using Solution = method1::Solution;
