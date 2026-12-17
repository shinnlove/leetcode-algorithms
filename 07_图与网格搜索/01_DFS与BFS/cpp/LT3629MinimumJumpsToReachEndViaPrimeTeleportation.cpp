// LeetCode 3629 · 通过质数传送到达终点的最少跳跃次数 / Minimum Jumps to Reach End via Prime Teleportation · Medium
// 配套笔记  ../LT_3629_图与网格搜索_通过质数传送到达终点的最少跳跃次数.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,4,6]] → 2
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #947
// https://leetcode.cn/problems/minimum-jumps-to-reach-end-via-prime-teleportation/
// 预处理 + BFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3629.Minimum%20Jumps%20to%20Reach%20End%20via%20Prime%20Teleportation/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 预处理 + BFS
// 从 $i$ 可走到相邻下标，或传送到所有满足 $p\mid nums[j]$ 的 $j$（ $p$ 为 $nums[i]$ 的质因子且 $p$ 为质数）。最短步数是无权图 BFS。 若每次按值扫描全数组， $n$ 与值域都会使边数爆炸。预处理每个数的质因子，按质数 $p$ 收集可被传送到的下标列表 $g[p]$。 BFS 扩展 $i\pm 1$ 以及 $g[nums[i]]$，并在首次使用后清空该列表，同一质数只扩展一次。到达 $n-1$ 的层数即为答案。 我们首先预处理出 $10^6$ 内的每个数的质因数列表，记录在 $factors$ 中。 然后我们构建一个图 $g$，对于每个下标 $i$ 和 $p \in factors[nums[i]]$，我们将 $i$ 加入 $g[p]$ 中。这样我们就得到了每个质数 $p$ 可以传送到的下标列表。 接下来我们使用广度优先搜索来求解最少跳跃次数。
// 时间复杂度 O(n log M)，空间复杂度 O(n log M)。其中 n 是数组的长度，而 M 是数组中元素的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3629.Minimum%20Jumps%20to%20Reach%20End%20via%20Prime%20Teleportation/README.md
namespace method1 {
const int mx = 1e6 + 1;
vector<int> factors[mx];

int init = [] {
    for (int i = 2; i < mx; ++i) {
        if (factors[i].empty()) {
            for (int j = i; j < mx; j += i) {
                factors[j].push_back(i);
            }
        }
    }
    return 0;
}();

class Solution {
public:
    int minJumps(vector<int>& nums) {
        int n = nums.size();
        unordered_map<int, vector<int>> g;
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            for (int p : factors[x]) {
                g[p].push_back(i);
            }
        }
        int ans = 0;
        vector<bool> vis(n, false);
        // 1. 记录已访问的位置 0。若其他路径也能到达这里，需要判断标记的有效期。
        vis[0] = true;
        queue<int> q;
        q.push(0);
        while (true) {
            queue<int> nq;
            while (!q.empty()) {
                int i = q.front();
                q.pop();
                if (i == n - 1) {
                    return ans;
                }
                vector<int> idx = g[nums[i]];
                idx.push_back(i + 1);
                if (i > 0) {
                    idx.push_back(i - 1);
                }
                for (int j : idx) {
                    if (!vis[j]) {
                        // 2. 记录已访问的位置 j。若其他路径也能到达这里，需要判断标记的有效期。
                        vis[j] = true;
                        nq.push(j);
                    }
                }
                g[nums[i]].clear();
            }
            q = nq;
            ans++;
        }
    }
};
}

// 解法 2 · 哈希计数
// 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-jumps-to-reach-end-via-prime-teleportation.cpp
namespace method2 {
// Time:  precompute: O(r)
//        runtime:    O(nlogr)
// Space: O(r + nlogr)

// number theory, bfs
vector<int> linear_sieve_of_eratosthenes(int n) {  // Time: O(n), Space: O(n)
    vector<int> spf(n + 1, -1);
    vector<int> primes;
    for (int i = 2; i <= n; ++i) {
        if (spf[i] == -1) {
            spf[i] = i;
            primes.emplace_back(i);
        }
        for (const auto& p : primes) {
            if (i * p > n || p > spf[i]) {
                break;
            }
            spf[i * p] = p;
        }
    }
    return spf;
};

const int MAX_NUM = 1e6;
const auto& SPF = linear_sieve_of_eratosthenes(MAX_NUM);
class Solution {
public:
    int minJumps(vector<int>& nums) {
        unordered_map<int, vector<int>> adj;
        for (int i = 0; i < size(nums); ++i) {
            int x = nums[i];
            while (x != 1) {
                const auto& p = SPF[x];
                while (x % p == 0) {
                    x /= p;
                }
                adj[p].emplace_back(i);
            }
        }
        vector<int> dist(size(nums), -1);
        dist[0] = 0;
        vector<int> q = {0};
        while (!empty(q)) {
            vector<int> new_q;
            for (const auto& i : q) {
                if (i == size(nums) - 1) {
                    return dist.back();
                }
                for (const auto& di : {-1, +1}) {
                    const int ni = i + di;
                    if (0 <= ni && ni < size(nums) && dist[ni] == -1) {
                        dist[ni] = dist[i] + 1;
                        new_q.emplace_back(ni);
                    }
                }
                const int p = nums[i];
                if (SPF[p] != p || !adj.count(p)) {
                    continue;
                }
                for (const auto& ni : adj[p]) {
                    if (dist[ni] != -1) {
                        continue;
                    }
                    dist[ni] = dist[i] + 1;
                    new_q.emplace_back(ni);
                }
                adj.erase(p);
            }
            q = move(new_q);
        }
        return -1;
    }
};
}

using Solution = method1::Solution;
