// LeetCode 2251 · 花期内花的数目 / Number of Flowers in Full Bloom · Hard
// 配套笔记  ../LT_2251_二分查找_花期内花的数目.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,6],[3,7],[9,12],[4,13]],[2,3,7,11]] → [1,2,2,2]
// 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
// 04_二分查找 / 01_有序查找与边界 · 全局 #1845
// https://leetcode.cn/problems/number-of-flowers-in-full-bloom/
// 排序 + 二分查找、差分 + 排序 + 离线查询、Two Min-Heaps
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2251.Number%20of%20Flowers%20in%20Full%20Bloom/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-flowers-in-full-bloom.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 二分查找
// 每位访客到达时，统计仍在花期的花数。花与人均为 $5× 10^4$，时间戳达 $10^9$，不能按天模拟。一朵花在 $t$ 开放当且仅当 $start ≤ t ≤ end$，即「已开放数减去已凋谢数」。 把所有 $start$、 $end$ 分别排序。对到达时刻 $p$，用 $bisect\_right$ 数出已开放的花，用 $bisect\_left$ 数出结束时间小于 $p$ 的花，二者之差即答案。
// 时间复杂度 O((m + n) log n)，空间复杂度 O(n)。其中 n 和 m 分别是数组 flowers 和 people 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2251.Number%20of%20Flowers%20in%20Full%20Bloom/README.md
namespace method1 {
class Solution {
public:
    vector<int> fullBloomFlowers(vector<vector<int>>& flowers, vector<int>& people) {
        int n = flowers.size();
        vector<int> start;
        vector<int> end;
        for (auto& f : flowers) {
            start.push_back(f[0]);
            end.push_back(f[1]);
        }
        // 1. 先使 start 有序，后面的二分才能根据中点判断整侧元素。
        sort(start.begin(), start.end());
        sort(end.begin(), end.end());
        vector<int> ans;
        for (auto& p : people) {
            // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
            auto r = upper_bound(start.begin(), start.end(), p) - start.begin();
            // 2. 左侧只允许严格小于查找值的项。若全部偏小，得到的是区间末尾之后的插入位置。
            auto l = lower_bound(end.begin(), end.end(), p) - end.begin();
            ans.push_back(r - l);
        }
        return ans;
    }
};
}

// 解法 2 · 差分 + 排序 + 离线查询
// 方法一对每个询问独立二分。也可以把花期差分离线处理：在 $start$ 加一、在 $end+1$ 减一，按时间排序后与按到达时间排序的询问一起扫描。 指针扫过不超过当前 $t$ 的差分点并累加，即可得到该时刻的开放数。时间同阶，少了对每次询问的两次二分。
// 时间复杂度 O(m log m + n log n)，空间复杂度 O(n + m)。其中 n 和 m 分别是数组 flowers 和 people 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2251.Number%20of%20Flowers%20in%20Full%20Bloom/README.md
namespace method2 {
class Solution {
public:
    vector<int> fullBloomFlowers(vector<vector<int>>& flowers, vector<int>& people) {
        map<int, int> d;
        for (auto& f : flowers) {
            d[f[0]]++;
            d[f[1] + 1]--;
        }
        int m = people.size();
        vector<int> idx(m);
        iota(idx.begin(), idx.end(), 0);
        sort(idx.begin(), idx.end(), [&](int i, int j) {
            return people[i] < people[j];
        });
        vector<int> ans(m);
        int s = 0;
        for (int i : idx) {
            int t = people[i];
            while (!d.empty() && d.begin()->first <= t) {
                s += d.begin()->second;
                d.erase(d.begin());
            }
            ans[i] = s;
        }
        return ans;
    }
};
}

// 解法 3 · Two Min-Heaps
// Instead of checking every flower for every person, we can process people in sorted order of their arrival times. By using two min-heaps (one for start times, one for end times), we can efficiently track how many flowers have started blooming and how many have finished. The difference gives us the count of flowers currently in bloom.
// 时间: O(m log m + n log n) 空间: O(m + n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-flowers-in-full-bloom.md
namespace method3 {
class Solution {
public:
    vector<int> fullBloomFlowers(vector<vector<int>>& flowers, vector<int>& people) {
        int m = people.size();
        vector<int> res(m);

        vector<pair<int, int>> sortedPeople;
        for (int i = 0; i < m; i++) {
            sortedPeople.push_back({people[i], i});
        }
        // 1. 先使 sortedPeople 有序，后面的二分才能根据中点判断整侧元素。
        sort(sortedPeople.begin(), sortedPeople.end());

        // 2. greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<int, vector<int>, greater<int>> startHeap, endHeap;
        for (const auto& f : flowers) {
            startHeap.push(f[0]);
            endHeap.push(f[1]);
        }

        int count = 0;
        for (const auto& person : sortedPeople) {
            int p = person.first, index = person.second;

            while (!startHeap.empty() && startHeap.top() <= p) {
                startHeap.pop();
                count++;
            }
            while (!endHeap.empty() && endHeap.top() < p) {
                endHeap.pop();
                count--;
            }

            res[index] = count;
        }

        return res;
    }
};
}

using Solution = method1::Solution;
