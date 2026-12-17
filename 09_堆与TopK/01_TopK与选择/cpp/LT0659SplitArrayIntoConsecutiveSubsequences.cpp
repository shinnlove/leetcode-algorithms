// LeetCode 659 · 分割数组为连续子序列 / Split Array into Consecutive Subsequences · Medium
// 配套笔记  ../LT_0659_堆与TopK_分割数组为连续子序列.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,3,4,5]] → true
// 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
// 09_堆与TopK / 01_TopK与选择 · 全局 #1254
// https://leetcode.cn/problems/split-array-into-consecutive-subsequences/
// 哈希表 + 优先队列（小根堆）
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0659.Split%20Array%20into%20Consecutive%20Subsequences/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 优先队列（小根堆）
// 要把数组拆成若干长度至少为 $3$ 的连续递增子序列。贪心「总是开新序列」可能让短序列无法延长。 哈希表把结尾为 $v$ 的各序列长度放进小根堆。当前值优先接到 $v-1$ 的最短序列上，否则新开长度为 $1$ 的序列。最后堆顶都不小于 $3$ 则可行。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0659.Split%20Array%20into%20Consecutive%20Subsequences/README.md
namespace method1 {
class Solution {
public:
    bool isPossible(vector<int>& nums) {
        // greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        unordered_map<int, priority_queue<int, vector<int>, greater<int>>> d;
        for (int v : nums) {
            if (d.count(v - 1)) {
                auto& q = d[v - 1];
                d[v].push(q.top() + 1);
                q.pop();
                if (q.empty()) {
                    d.erase(v - 1);
                }
            } else {
                d[v].push(1);
            }
        }
        for (auto& [_, v] : d) {
            if (v.top() < 3) {
                return false;
            }
        }
        return true;
    }
};
}

// 解法 2 · 逐项维护状态
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/split-array-into-consecutive-subsequences.cpp
namespace method2 {
// Time:  O(n)
// Space: O(1)

class Solution {
public:
    bool isPossible(vector<int>& nums) {
        auto pre = numeric_limits<int>::min(), cur = 0;
        auto cnt1 = 0, cnt2 = 0, cnt3 = 0;  // count of each length ending at cur
        for (int i = 0; i < nums.size(); pre = cur) {
            auto cnt = 0;
            for (cur = nums[i]; i < nums.size() && cur == nums[i]; ++cnt, ++i);

            if (cur != pre + 1) {
                if (cnt1 != 0 || cnt2 != 0) {
                    return false;
                }
                tie(cnt1, cnt2, cnt3) = make_tuple(cnt, 0, 0);
            } else {
                if (cnt < cnt1 + cnt2) {
                    return false;
                }
                tie(cnt1, cnt2, cnt3) = make_tuple(max(0, cnt - (cnt1 + cnt2 + cnt3)),
                                                   cnt1,
                                                   cnt2 + min(cnt3, cnt - (cnt1 + cnt2)));
            }
        }
        return cnt1 == 0 && cnt2 == 0;
    }
};
}

using Solution = method1::Solution;
