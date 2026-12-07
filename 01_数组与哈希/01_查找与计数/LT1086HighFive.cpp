// LeetCode 1086 · 前五科的均分 / High Five · Easy
// 01_数组与哈希 / 01_查找与计数 · 全局 #1506
// https://leetcode.cn/problems/high-five/
// 排序、Using 排序、Using Map and 大根堆
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1086.High%20Five/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/high-five.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序
// 每名学生至少五门成绩，要最高五门的整数平均，并按编号升序输出。先按人收集分数再取最大的五门即可。 哈希表存各人的分数列表，扫到的最大编号为 $m$。从 $1$ 到 $m$ 依序对存在的列表用 `nlargest(5)` 求和整除 $5$。 空编号自然跳过，输出已按编号有序。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是学生的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1086.High%20Five/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> highFive(vector<vector<int>>& items) {
        vector<int> d[1001];
        for (auto& item : items) {
            int i = item[0], x = item[1];
            d[i].push_back(x);
        }
        vector<vector<int>> ans;
        for (int i = 1; i <= 1000; ++i) {
            if (!d[i].empty()) {
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                sort(d[i].begin(), d[i].end(), greater<int>());
                int s = 0;
                for (int j = 0; j < 5; ++j) {
                    s += d[i][j];
                }
                ans.push_back({i, s / 5});
            }
        }
        return ans;
    }
};
}

// 解法 2 · Using 排序
// We need to find each student's average of their top `5` scores. If we sort all items by student ID (ascending) and by score (descending), then for each student, their first `5` entries will be their highest scores. We can then group by student, sum their top `5` scores, and compute the average.
// 时间: O(N log N) 空间: O(N)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/high-five.md
namespace method2 {
class Solution {
private:
    int K;

public:
    vector<vector<int>> highFive(vector<vector<int>>& items) {
        this->K = 5;
        // sort items using the custom comparator
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(items.begin(), items.end(),
            [](const vector<int> &a, const vector<int> &b) {
                if (a[0] != b[0])
                // item with lower id goes first
                return a[0] < b[0];
                // in case of tie for ids, item with higher score goes first
                return a[1] > b[1];
            });
        vector<vector<int>> solution;
        int n = items.size();
        int i = 0;
        while (i < n) {
            int id = items[i][0];
            int sum = 0;
            // obtain total using the top 5 scores
            for (int k = i; k < i + this->K; ++k)
                sum += items[k][1];
            // ignore all the other scores for the same id
            while (i < n && items[i][0] == id)
                i++;
            solution.push_back({id, sum / this->K});
        }
        return solution;
    }
};
}

// 解法 3 · Using Map and 大根堆
// Instead of sorting all items, we can use a map to group scores by student ID and a max heap for each student. The max heap naturally keeps the largest scores at the top, so extracting the top `5` is straightforward. Using a TreeMap (or sorted map) ensures students are processed in ID order.
// 时间: O(N log N) 空间: O(N)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/high-five.md
namespace method3 {
class Solution {
private:
    int K;

public:
    vector<vector<int>> highFive(vector<vector<int>>& items) {
        this->K = 5;
        map<int, priority_queue<int>> allScores;
        for (const auto &item: items) {
            int id = item[0];
            int score = item[1];
            // Add score to the max heap
            allScores[id].push(score);
        }
        vector<vector<int>> solution;
        for (auto &[id, scores] : allScores) {
            int sum = 0;
            // obtain the top k scores (k = 5)
            for (int i = 0; i < this->K; ++i) {
                // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                sum += scores.top();
                scores.pop();
            }
            solution.push_back({id, sum / this->K});
        }
        return solution;
    }
};
}

using Solution = method1::Solution;
