// LeetCode 752 · 打开转盘锁 / Open the Lock · Medium
// 配套笔记  ../LT_0752_图与网格搜索_打开转盘锁.md
// 转盘状态有禁用点，用状态字符串或整数编码。
// 手算样例 1（参数列表 → 参考结果）  [["0201","0101","0102","1212","2002"],"0202"] → 6
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #275
// https://leetcode.cn/problems/open-the-lock/
// 朴素 BFS、双向 BFS、A\*算法
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0752.Open%20the%20Lock/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 朴素 BFS
// 四位转盘每次转动一位，避开死亡数字，求到目标的最少步数。状态空间 $10^4$，每点至多 $8$ 个邻居，最短路即 BFS。 死亡数字与已访问点一并加入集合，避免入队。起点本身若在死亡集合中则无解；目标为 `0000` 则零步。 按层扩展，邻居由四位各自 $\pm 1$（环形）生成。第一次到达目标的层数即答案。 直接用朴素 BFS。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
// 时间 O(V·d²)，空间 O(V·d)，V<=10^d、d=4；两种 BFS 最坏相同。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0752.Open%20the%20Lock/README.md
namespace method1 {
class Solution {
public:
    int openLock(vector<string>& deadends, string target) {
        unordered_set<string> s(deadends.begin(), deadends.end());
        if (s.count("0000")) return -1;
        if (target == "0000") return 0;
        queue<string> q{{"0000"}};
        s.insert("0000");
        int ans = 0;
        while (!q.empty()) {
            ++ans;
            // 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for (int n = q.size(); n > 0; --n) {
                string p = q.front();
                q.pop();
                for (string t : next(p)) {
                    if (target == t) return ans;
                    if (!s.count(t)) {
                        q.push(t);
                        s.insert(t);
                    }
                }
            }
        }
        return -1;
    }

    vector<string> next(string& t) {
        vector<string> res;
        for (int i = 0; i < 4; ++i) {
            char c = t[i];
            t[i] = c == '0' ? '9' : (char) (c - 1);
            res.push_back(t);
            t[i] = c == '9' ? '0' : (char) (c + 1);
            res.push_back(t);
            t[i] = c;
        }
        return res;
    }
};
}

// 解法 2 · 双向 BFS
// 单向 BFS 可能扩展近半个状态空间。起点与终点已知，两端同时扩展，在中间相遇即可得到最短路，队列更短。 每次选当前更小的一侧扩一层；若邻居已在对侧出现，步数相加即答案。死亡数字两侧都跳过。 本题也可以用双向 BFS 优化搜索空间，从而提升效率。 双向 BFS 是 BFS 常见的一个优化方法，主要实现思路如下： 1. 创建两个队列 q1, q2 分别用于“起点 -> 终点”、“终点 -> 起点”两个方向的搜索； 2. 创建两个哈希表 m1, m2 分别记录访问过的节点以及对应的扩展次数（步数）； 3. 每次搜索时，优先选择元素数量较少的队列进行搜索扩展，如果在扩展过程中，搜索到另一个方向已经访问过的节点，说明找到了最短路径； 4. 只要其中一个队列为空，说明当前方向的搜索已经进行不下去了，说明起点到终点不连通，无需继续搜索。
// 时间 O(V·d²)，空间 O(V·d)，V<=10^d、d=4；两种 BFS 最坏相同。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0752.Open%20the%20Lock/README.md
namespace method2 {
class Solution {
public:
    unordered_set<string> s;
    string start;
    string target;

    int openLock(vector<string>& deadends, string target) {
        if (target == "0000") return 0;
        for (auto d : deadends) s.insert(d);
        if (s.count("0000")) return -1;
        this->start = "0000";
        this->target = target;
        return bfs();
    }

    int bfs() {
        unordered_map<string, int> m1;
        unordered_map<string, int> m2;
        m1[start] = 0;
        m2[target] = 0;
        queue<string> q1{{start}};
        queue<string> q2{{target}};
        while (!q1.empty() && !q2.empty()) {
            int t = q1.size() <= q2.size() ? extend(m1, m2, q1) : extend(m2, m1, q2);
            if (t != -1) return t;
        }
        return -1;
    }

    int extend(unordered_map<string, int>& m1, unordered_map<string, int>& m2, queue<string>& q) {
        // 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
        for (int n = q.size(); n > 0; --n) {
            string p = q.front();
            int step = m1[p];
            q.pop();
            for (string t : next(p)) {
                if (s.count(t) || m1.count(t)) continue;
                if (m2.count(t)) return step + 1 + m2[t];
                m1[t] = step + 1;
                q.push(t);
            }
        }
        return -1;
    }

    vector<string> next(string& t) {
        vector<string> res;
        for (int i = 0; i < 4; ++i) {
            char c = t[i];
            t[i] = c == '0' ? '9' : (char) (c - 1);
            res.push_back(t);
            t[i] = c == '9' ? '0' : (char) (c + 1);
            res.push_back(t);
            t[i] = c;
        }
        return res;
    }
};
}

// 解法 3 · A\*算法
// 双向 BFS 仍均匀扩展。每位到目标的环形距离之和是可采纳启发，A* 用 $dist+f$ 作堆键，终点首次出堆即为最短路。 $f$ 不超过真实剩余步数（忽略死亡数字），因此可采纳。死亡格不扩展；松弛时更新 $dist$ 并入堆。
// 时间保守 O(V·d² log V)，空间 O(V·d)，V<=10^d、d=4；启发式为各转盘最短转动距离之和。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0752.Open%20the%20Lock/README.md
namespace method3 {
class Solution {
public:
    string target;

    int openLock(vector<string>& deadends, string target) {
        if (target == "0000") return 0;
        unordered_set<string> s(deadends.begin(), deadends.end());
        if (s.count("0000")) return -1;
        string start = "0000";
        this->target = target;
        typedef pair<int, string> PIS;
        // greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<PIS, vector<PIS>, greater<PIS>> q;
        unordered_map<string, int> dist;
        dist[start] = 0;
        q.push({f(start), start});
        while (!q.empty()) {
            PIS t = q.top();
            q.pop();
            string state = t.second;
            int step = dist[state];
            if (state == target) return step;
            for (string& t : next(state)) {
                if (s.count(t)) continue;
                if (!dist.count(t) || dist[t] > step + 1) {
                    dist[t] = step + 1;
                    q.push({step + 1 + f(t), t});
                }
            }
        }
        return -1;
    }

    int f(string s) {
        int ans = 0;
        for (int i = 0; i < 4; ++i) {
            int a = s[i] - '0';
            int b = target[i] - '0';
            if (a < b) {
                int t = a;
                a = b;
                b = t;
            }
            ans += min(b - a, a + 10 - b);
        }
        return ans;
    }

    vector<string> next(string& t) {
        vector<string> res;
        for (int i = 0; i < 4; ++i) {
            char c = t[i];
            t[i] = c == '0' ? '9' : (char) (c - 1);
            res.push_back(t);
            t[i] = c == '9' ? '0' : (char) (c + 1);
            res.push_back(t);
            t[i] = c;
        }
        return res;
    }
};
}

using Solution = method1::Solution;
