// LeetCode 1345 · 跳跃游戏 IV / Jump Game IV · Hard
// 配套笔记  ../LT_1345_图与网格搜索_跳跃游戏_IV.md
// 手算样例 1（参数列表 → 参考结果）  [[100,-23,-23,404,100,23,23,23,3,404]] → 3
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #508
// https://leetcode.cn/problems/jump-game-iv/
// 题解实现、哈希计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1345.Jump%20Game%20IV/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/19/d/1345.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 合并同值下标的跳转
// 每步可到相邻下标或任一等值下标，求到末尾的最少步数。 $n ≤ 5 × 10^4$，同一值的下标列表若反复遍历会退化。按层 BFS，出队时把 $i\pm 1$ 以及同值下标入队，并用 $pop$ 清空该值的列表，保证每条同值边只用一次。
// 每个下标与每组相同值的跳转表只扩展一次。均摊时间 O(n)，辅助 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1345.Jump%20Game%20IV/README.md
namespace method1 {
class Solution {
public:
    int minJumps(vector<int>& arr) {
        unordered_map<int, vector<int>> g;
        int n = arr.size();
        for (int i = 0; i < n; ++i) {
            g[arr[i]].push_back(i);
        }
        vector<bool> vis(n);
        queue<int> q{{0}};
        // 1. 记录已访问的位置 0。若其他路径也能到达这里，需要判断标记的有效期。
        vis[0] = true;
        for (int ans = 0;; ++ans) {
            for (int k = q.size(); k; --k) {
                int i = q.front();
                q.pop();
                if (i == n - 1) {
                    return ans;
                }
                for (int j : g[arr[i]]) {
                    if (!vis[j]) {
                        // 2. 记录已访问的位置 j。若其他路径也能到达这里，需要判断标记的有效期。
                        vis[j] = true;
                        q.push(j);
                    }
                }
                g[arr[i]].clear();
                for (int j : {i - 1, i + 1}) {
                    if (0 <= j && j < n && !vis[j]) {
                        vis[j] = true;
                        q.push(j);
                    }
                }
            }
        }
    }
};
}

// 解法 2 · 哈希计数
// 用图论术语描述，问题等价于： - 给你一个 $n$ 个节点的无向图，节点编号从 $0$ 到 $n-1$，点权为 $arr$。图中的边为 $i≤ftrightarrow i+1$。此外，所有点权相同的点之间都有边。 - 计算从 $0$ 到 $n-1$ 的最短路长度（边权均为 $1$）。 求边权均为 $1$ 的最短路，用 BFS 实现。 如何实现「所有点权相同的点之间都有边」？用哈希表记录相同点权对应的所有节点。哈希表的 key 是 $arr[i]$，value 是所有值为 $arr[i]$ 的元素的下标组成的列表。 由于所有点权相同的点之间都有边，最坏情况下有 $O(n^2)$ 条边。遍历所有边太慢了，怎么办？ 对于 BFS 算法，访问过的点不能重复入队，所以对于元素 $x$，我们可以在把所有与元素 $x$ 相同的点（下标）入队后，删除哈希表中的 $x$。这样可以保证哈希表中的每个下标至多访问一次，从而做到 $O(n)$ 时间。
// 时间复杂度：O(n)，其中 n 是 arr 的长度。每个下标至多入队出队各一次，哈希表中的每个下标至多访问一次。 空间复杂度：O(n)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/19/d/1345.md
namespace method2 {
class Solution {
public:
    int minJumps(vector<int>& arr) {
        int n = arr.size();
        unordered_map<int, vector<int>> pos; // 元素值 -> [下标]
        for (int i = 0; i < n; i++) {
            pos[arr[i]].push_back(i);
        }

        vector<int8_t> vis(n);
        // 1. 记录已访问的位置 0。若其他路径也能到达这里，需要判断标记的有效期。
        vis[0] = true;
        vector<int> q = {0}; // 起点

        for (int ans = 0; ; ans++) {
            auto tmp = move(q); // move 后 q 为空
            for (int i : tmp) {
                if (i == n - 1) { // 到达终点
                    return ans;
                }

                // 往右
                if (!vis[i + 1]) {
                    // 2. 记录已访问的位置 i + 1。若其他路径也能到达这里，需要判断标记的有效期。
                    vis[i + 1] = true;
                    q.push_back(i + 1);
                }

                // 往左
                if (i > 0 && !vis[i - 1]) {
                    // 3. 记录已访问的位置 i - 1。若其他路径也能到达这里，需要判断标记的有效期。
                    vis[i - 1] = true;
                    q.push_back(i - 1);
                }

                // 访问所有元素值为 arr[i] 的点（下标）
                int x = arr[i];
                auto it = pos.find(x);
                if (it == pos.end()) { // 之前访问过
                    continue;
                }
                for (int j : it->second) {
                    if (!vis[j]) {
                        vis[j] = true;
                        q.push_back(j);
                    }
                }
                pos.erase(it); // 避免重复访问
            }
        }
    }
};
}

// 解法 3 · 广度优先搜索、哈希计数、哈希集合
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/jump-game-iv.cpp
namespace method3 {
// Time:  O(n)
// Space: O(n)

class Solution {
public:
    int minJumps(vector<int>& arr) {
        unordered_map<int, vector<int>> groups;
        for (int i = 0; i < arr.size(); ++i) {
            groups[arr[i]].emplace_back(i);
        }
        int result = 0;
        queue<pair<int, int>> q({{0, 0}});
        unordered_set<int> lookup = {0};
        while (!q.empty()) {
            const auto [pos, step] = q.front(); q.pop();
            if (pos == arr.size() - 1) {
                result = step;
                break;
            }
            unordered_set<int> neighbors(groups[arr[pos]].cbegin(),
                                         groups[arr[pos]].cend());
            groups[arr[pos]].clear();
            neighbors.emplace(pos - 1), neighbors.emplace(pos + 1);
            for (const auto& p : neighbors) {
                if (0 <= p && p < arr.size() && !lookup.count(p)) {
                    lookup.emplace(p);
                    q.emplace(p, step + 1);
                }
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
