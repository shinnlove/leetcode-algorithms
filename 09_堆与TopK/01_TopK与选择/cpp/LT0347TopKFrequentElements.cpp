// LeetCode 347 · 前 K 个高频元素 / Top K Frequent Elements · Medium
// 配套笔记  ../LT_0347_堆与TopK_前_K_个高频元素.md
// 手算样例 1（参数列表 → 参考结果）  [[1,1,1,2,2,3],2] → [1,2]
// 自测  比较的是出现次数。元素值越大不代表越热门，本题也不要求结果按频率排好。
// 09_堆与TopK / 01_TopK与选择 · 全局 #15
// https://leetcode.cn/problems/top-k-frequent-elements/
// 哈希表 + 优先队列（小根堆）、按出现次数分桶、按频次全量排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0347.Top%20K%20Frequent%20Elements/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/top-k-elements-in-list.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 优先队列（小根堆）
// 前 $k$ 个高频元素。全排序为 $O(n log n)$。只需前 $k$，用频次堆或选择即可。 先计数，再取频次最高的 $k$ 个。Python 直接调用 `Counter.most_common(k)`，Java 和 C++ 用大小受限的小根堆选择候选。
// 设 m 为不同元素数。平均时间 O(n + m log(k+1))，频率表和候选合计占 O(m) 空间。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0347.Top%20K%20Frequent%20Elements/README.md
namespace method1 {
class Solution {
public:
    vector<int> topKFrequent(vector<int>& nums, int k) {
        unordered_map<int, int> cnt;
        using pii = pair<int, int>;
        for (int x : nums) {
            ++cnt[x];
        }
        // 1. 堆顶要放入选者中频率最低的一项，超过 k 个候选时才能立即淘汰它。
        priority_queue<pii, vector<pii>, greater<pii>> pq;
        for (auto& [x, c] : cnt) {
            pq.push({c, x});
            // 2. 加入后再检查容量，新候选也可能立刻淘汰自己。
            if (pq.size() > k) {
                pq.pop();
            }
        }
        vector<int> ans;
        while (!pq.empty()) {
            ans.push_back(pq.top().second);
            pq.pop();
        }
        return ans;
    }
};
}

// 解法 2 · 按出现次数分桶
// Each number in the array appears a certain number of times, and the maximum possible frequency is the length of the array. We can use this idea by creating a list where the index represents a frequency, and at each index we store all numbers that appear exactly that many times. For example: - All numbers that appear `1` time go into group `freq[1]`. - All numbers that appear `2` times go into group `freq[2]`. - And so on.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/top-k-elements-in-list.md
namespace method2 {
class Solution {
public:
    vector<int> topKFrequent(vector<int>& nums, int k) {
        unordered_map<int, int> count;
        vector<vector<int>> freq(nums.size() + 1);

        for (int n : nums) {
            count[n] = 1 + count[n];
        }
        for (const auto& entry : count) {
            freq[entry.second].push_back(entry.first);
        }

        vector<int> res;
        for (int i = freq.size() - 1; i > 0; --i) {
            for (int n : freq[i]) {
                res.push_back(n);
                if (res.size() == k) {
                    return res;
                }
            }
        }
        return res;
    }
};
}

// 解法 3 · 按频次全量排序
// To find the `k` most frequent elements, we first need to know how often each number appears. Once we count the frequencies, we can sort the unique numbers based on how many times they occur. After sorting, the numbers with the highest frequencies will naturally appear at the end of the list. By taking the last `k` entries, we get the `k` most frequent elements. This approach is easy to reason about: count the frequencies → …
// 时间: O(n log n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/top-k-elements-in-list.md
namespace method3 {
class Solution {
public:
    vector<int> topKFrequent(vector<int>& nums, int k) {
        unordered_map<int, int> count;
        for (int num : nums) {
            // count 以 num 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            count[num]++;
        }

        vector<pair<int, int>> arr;
        for (const auto& p : count) {
            arr.push_back({p.second, p.first});
        }
        sort(arr.rbegin(), arr.rend());

        vector<int> res;
        for (int i = 0; i < k; ++i) {
            res.push_back(arr[i].second);
        }
        return res;
    }
};
}

using Solution = method1::Solution;
