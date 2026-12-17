// LeetCode 1086 · 前五科的均分 / High Five · Easy
// 配套笔记  ../LT_1086_数组与哈希_前五科的均分.md
// 自测  同一学生有 6 科成绩，其中两科同为 100 分。如果先把分数去重，会漏掉哪一科？
// 01_数组与哈希 / 01_查找与计数 · 全局 #1506
// https://leetcode.cn/problems/high-five/
// 按学号分桶并在桶内降序排序、学号升序与成绩降序排序、按学号分组建大根堆
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1086.High%20Five/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/high-five.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 按学号分桶并在桶内降序排序
// d[i] 保存学号 i 的全部成绩。按学号递增扫描非空桶，每个桶内部按分数降序排列。
// 只累加前五项再做整数除法。题目保证每人至少有五科成绩，非空桶都可以安全读取下标 0 至 4。
// 最坏时间 O(N log N + U)，辅助空间 O(N + U)。N 为成绩条数，U 为学号上限。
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
                sort(d[i].begin(), d[i].end(), greater<int>());
                int s = 0;
                for (int j = 0; j < 5; ++j) {
                    // 本轮对 s 的贡献是 d[i][j]。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += d[i][j];
                }
                ans.push_back({i, s / 5});
            }
        }
        return ans;
    }
};
}

// 解法 2 · 学号升序与成绩降序排序
// 先按学号升序排，学号相同时按成绩降序排。每组开头的五条恰好是该学生最高的五科。
// 算完均分后，指针要越过这名学生的整组记录。若只前进五格，剩余的低分会被误当作一名新学生的成绩。
// 时间 O(N log N)，辅助空间 O(N)。N 为成绩条数。
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/high-five.md
namespace method2 {
class Solution {
private:
    int K;

public:
    vector<vector<int>> highFive(vector<vector<int>>& items) {
        this->K = 5;
        // sort items using the custom comparator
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
                // 本轮对 sum 的贡献是 items[k][1]。手推时保留累加前后的两个值，检查是否多算了一次。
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

// 解法 3 · 按学号分组建大根堆
// 将每人的全部成绩放入大根堆。按学号升序逐个处理学生，对每个堆连续弹出五次，再求整数平均分。
// map 的键按学号排列，priority_queue 默认将最大值放在堆顶。
// 时间 O(N log N)，辅助空间 O(N)。N 为成绩条数。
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
                // 本轮对 sum 的贡献是 scores.top()。手推时保留累加前后的两个值，检查是否多算了一次。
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
