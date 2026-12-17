// 学习笔记：../LT_0056_区间与扫描线_合并区间.md
// LeetCode 56 · 合并区间 / Merge Intervals · Medium
// 12_区间与扫描线 / 01_合并插入与交集 · 全局 #3
// https://leetcode.cn/problems/merge-intervals/
// 排序 + 一次遍历、起点与终点事件扫描、以左端点为下标记录最远右端
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0056.Merge%20Intervals/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-intervals.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 一次遍历
// 按起点升序处理，只让最后一段继续生长。看到空隙时，后续区间的起点只会更大，当前段可以安全写出。
// 时间 O(n log n)，辅助空间 O(log n)，另计输出 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0056.Merge%20Intervals/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> merge(vector<vector<int>>& intervals) {
        // 1. 起点从小到大排列，输入顺序随之改变。
        sort(intervals.begin(), intervals.end());
        // 2. st 和 ed 是暂未写入答案的左右端点。题目保证至少一个区间。
        int st = intervals[0][0], ed = intervals[0][1];
        vector<vector<int>> ans;
        // 3. 第一段已用于初始化，从第二段起判断能否接上。
        for (int i = 1; i < intervals.size(); ++i) {
            // 4. 严格小于才有空隙，右端点恰等于下一个左端点也要合并。
            if (ed < intervals[i][0]) {
                ans.push_back({st, ed});
                // 接下来要保留眼前这一段。若再向后跳一格，会漏掉它，还可能越界。
                st = intervals[i][0];
                ed = intervals[i][1];
            } else {
                // 5. [1,8] 包含 [2,6]，直接赋值会把终点从 8 错缩到 6。
                ed = max(ed, intervals[i][1]);
            }
        }
        // 6. 最后一段等不到新的空隙，必须在循环结束后手动写出。
        ans.push_back({st, ed});
        return ans;
    }
};
}

// 解法 2 · 起点与终点事件扫描
// 把每个区间拆成起点 +1、终点 −1。同坐标的起止量一起处理，可让 [1,4] 与 [4,5] 接成一段。
// 时间 O(n log n)，空间 O(n)。
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-intervals.md
namespace method2 {
class Solution {
public:
    vector<vector<int>> merge(vector<vector<int>>& intervals) {
        // 1. 收集端点变化量。即使两项相消为 0，也要保留该坐标以处理 [x,x]。
        map<int, int> mp;
        for (const auto& interval : intervals) {
            mp[interval[0]]++;
            mp[interval[1]]--;
        }

        vector<vector<int>> res;
        vector<int> interval;
        int have = 0;
        // 2. 按端点升序走。进入某点前若没有尚未闭合的区间，该点就是新起点。
        for (const auto& [i, count] : mp) {
            if (interval.empty()) {
                interval.push_back(i);
            }
            have += count;
            // 3. 累加后已经没有延伸到右侧的区间，这里可以结束当前段。
            if (have == 0) {
                interval.push_back(i);
                res.push_back(interval);
                interval.clear();
            }
        }
        return res;
    }
};
}

// 解法 3 · 以左端点为下标记录最远右端
// 坐标范围较小时可以省去比较排序。每个左端点只保留最长区间，边扫描边维护必须覆盖到的最右位置。
// 时间 O(n + m)，辅助空间 O(m)，m 为最大左端点加一，另计输出 O(n)。
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-intervals.md
namespace method3 {
class Solution {
public:
    vector<vector<int>> merge(vector<vector<int>>& intervals) {
        // 1. 数组只按起点寻址，因此上限由最大左端点决定。
        int max_val = 0;
        for (const auto& interval : intervals) {
            max_val = max(interval[0], max_val);
        }

        vector<int> mp(max_val + 1, 0);
        for (const auto& interval : intervals) {
            int start = interval[0];
            int end = interval[1];
            // 2. 右端点加一后再保存，桶值 0 专指没有区间从此处起步。
            mp[start] = max(end + 1, mp[start]);
        }

        vector<vector<int>> res;
        int have = -1;
        int intervalStart = -1;
        for (int i = 0; i < mp.size(); i++) {
            // 3. 先吸收当前位置开始的新区间，再决定是否结束，避免把相接的区间拆开。
            if (mp[i] != 0) {
                if (intervalStart == -1) intervalStart = i;
                have = max(mp[i] - 1, have);
            }
            // have 是已遇区间能到达的最远位置。扫到它时，后面已不可能再与本段相接。
            if (have == i) {
                res.push_back({intervalStart, have});
                have = -1;
                intervalStart = -1;
            }
        }

        // 4. 若真实终点大于最大左端点，数组会先扫完。补上仍然敞开的最后一段。
        if (intervalStart != -1) {
            res.push_back({intervalStart, have});
        }

        return res;
    }
};
}

using Solution = method1::Solution;
