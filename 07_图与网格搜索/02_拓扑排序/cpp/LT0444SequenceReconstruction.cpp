// LeetCode 444 · 序列重建 / Sequence Reconstruction · Medium
// 配套笔记  ../LT_0444_图与网格搜索_序列重建.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3],[[1,2],[1,3]]] → false
// 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
// 07_图与网格搜索 / 02_拓扑排序 · 全局 #1479
// https://leetcode.cn/problems/sequence-reconstruction/
// 拓扑排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0444.Sequence%20Reconstruction/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 拓扑排序
// 要判断 $nums$ 是否为所有序列的唯一最短超序列。多个拓扑序意味着超序列不唯一。 把每个 $seq$ 的相邻对建成有向边并统计入度。队列里始终只能有一个入度为 $0$ 的点，才能逐步确定唯一顺序；一旦同时出现两个，返回失败。 循环结束时队列为空则全部排出，顺序唯一。不必与 $nums$ 逐位比较：唯一拓扑序若存在，只能是 $nums$（题目保证 $nums$ 是 $[1,n]$ 的排列且覆盖）。
// 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是节点的个数和边的个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0444.Sequence%20Reconstruction/README.md
namespace method1 {
class Solution {
public:
    bool sequenceReconstruction(vector<int>& nums, vector<vector<int>>& sequences) {
        int n = nums.size();
        vector<int> indeg(n);
        vector<int> g[n];
        for (auto& seq : sequences) {
            for (int i = 1; i < seq.size(); ++i) {
                int a = seq[i - 1] - 1, b = seq[i] - 1;
                g[a].push_back(b);
                ++indeg[b];
            }
        }
        queue<int> q;
        for (int i = 0; i < n; ++i) {
            if (indeg[i] == 0) {
                q.push(i);
            }
        }
        while (q.size() == 1) {
            int i = q.front();
            q.pop();
            for (int j : g[i]) {
                // 去掉一条已经满足的依赖。剩余入度减到零才说明所有前置条件都已完成。
                if (--indeg[j] == 0) {
                    q.push(j);
                }
            }
        }
        return q.empty();
    }
};
}

// 解法 2 · 位运算
// 时间 O(n * s), n is the size of org, s is the size of seqs，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sequence-reconstruction.cpp
namespace method2 {
// Time:  O(n * s), n is the size of org, s is the size of seqs
// Space: O(n)

class Solution {
public:
    bool sequenceReconstruction(vector<int>& org, vector<vector<int>>& seqs) {
        if (seqs.empty()) {
            return false;
        }
        vector<int> pos(org.size() + 1);
        for (int i = 0; i < org.size(); ++i) {
            pos[org[i]] = i;
        }

        vector<bool> is_matched(org.size() + 1);
        int cnt_to_match = org.size() - 1;
        for (const auto& seq : seqs) {
            for (int i = 0; i < seq.size(); ++i) {
                if (seq[i] <= 0 || seq[i] > org.size()) {
                    return false;
                }
                if (i == 0) {
                    continue;
                }
                if (pos[seq[i - 1]] >= pos[seq[i]]) {
                    return false;
                }
                if (is_matched[seq[i - 1]] == false && pos[seq[i - 1]] + 1 == pos[seq[i]]) {
                    is_matched[seq[i - 1]] = true;
                    --cnt_to_match;
                }
            }
        }
        return cnt_to_match == 0;
    }
};
}

using Solution = method1::Solution;
