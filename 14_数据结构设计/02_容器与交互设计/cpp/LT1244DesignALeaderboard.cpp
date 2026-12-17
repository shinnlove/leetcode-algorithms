// LeetCode 1244 · 力扣排行榜 / Design A Leaderboard · Medium
// 配套笔记  ../LT_1244_数据结构设计_力扣排行榜.md
// 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #1539
// https://leetcode.cn/problems/design-a-leaderboard/
// 哈希表 + 有序列表、堆 for top-K、Using a TreeMap / SortedMap
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1244.Design%20A%20Leaderboard/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-a-leaderboard.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 有序列表
// 需要按选手改分、重置，并求和最高的 $K$ 个分数。调用次数 $1000$，线性扫全部选手偏慢。哈希表按 $playerId$ 存当前分，有序表按分数维护多重集合。 加分时先删旧分再插入新分；重置对称删除； $top(K)$ 取有序表末尾 $K$ 项求和。哈希给出 $O(1)$ 定位，有序表给出对数更新与有序后缀。
// 当调用 addScore 函数时，我们先判断参赛者是否在哈希表 d 中，如果不在，我们将其分数加入有序列表 rank 中，否则我们先将其分数从有序列表 rank 中删除，再将其分数加入有序列表 rank 中，最后更新哈希表 d 中的分数。时间复杂度 O(log n)。 当调用 top 函数时，我们直接返回有序列表 rank 中前 K 个元素的和。时间复杂度 O(K log n)。 当调用 reset 函数时，我们先移除哈希表 d 中的参赛者，再将其分数从有序列表 rank 中移除。时间复杂度 O(log n)。 空间复杂度 O(n)。其中 n 为参赛者的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1244.Design%20A%20Leaderboard/README.md
namespace method1 {
class Leaderboard {
public:
    Leaderboard() {
    }

    void addScore(int playerId, int score) {
        d[playerId] += score;
        int newScore = d[playerId];
        if (newScore != score) {
            rank.erase(rank.find(newScore - score));
        }
        rank.insert(newScore);
    }

    int top(int K) {
        int ans = 0;
        for (auto& x : rank) {
            ans += x;
            if (--K == 0) {
                break;
            }
        }
        return ans;
    }

    void reset(int playerId) {
        int score = d[playerId];
        d.erase(playerId);
        rank.erase(rank.find(score));
    }

private:
    unordered_map<int, int> d;
    multiset<int, greater<int>> rank;
};

/**
 * Your Leaderboard object will be instantiated and called as such:
 * Leaderboard* obj = new Leaderboard();
 * obj->addScore(playerId,score);
 * int param_2 = obj->top(K);
 * obj->reset(playerId);
 */
}

// 解法 2 · 堆 for top-K
// Instead of sorting all `N` scores, we can use a min-heap of size `K` to find the top `K` scores more efficiently. As we iterate through all scores, we maintain a heap containing the `K` largest scores seen so far. When the heap exceeds size `K`, we remove the smallest element. After processing all scores, the heap contains exactly the top `K` scores, and we sum them up.
// 时间: 空间: O(N + K)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-a-leaderboard.md
namespace method2 {
class Leaderboard {
private:
    unordered_map<int, int> scores;

public:
    Leaderboard() {

    }

    void addScore(int playerId, int score) {
        if (scores.find(playerId) == scores.end()) {
            scores[playerId] = 0;
        }
        scores[playerId] += score;
    }

    int top(int K) {
        // By default, priority_queue is max-heap, so we use greater<int> for min-heap
        priority_queue<int, vector<int>, greater<int>> heap;

        for (const auto& entry : scores) {
            heap.push(entry.second);
            // 边界自测  令 heap.size() 恰好等于 K，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (heap.size() > K) {
                heap.pop();
            }
        }

        int total = 0;
        while (!heap.empty()) {
            total += heap.top();
            heap.pop();
        }
        return total;
    }

    void reset(int playerId) {
        scores[playerId] = 0;
    }
};
}

// 解法 3 · Using a TreeMap / SortedMap
// A `TreeMap` (or sorted dictionary) keeps scores in sorted order, allowing us to iterate from highest to lowest efficiently. The key insight is to track how many players share each score rather than storing individual player entries. When a score changes, we decrement the count for the old score and increment for the new one. For `top(K)`, we iterate through scores in descending order, accumulating until we reach `K` players.
// 时间: 空间: O(N) used by the `scores` dictionary. Also, if you obtain all the key-value pairs in a new list in the `top` function, then an additional O(N) would be used.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-a-leaderboard.md
namespace method3 {
class Leaderboard {
public:
    unordered_map<int, int> scores;
    map<int, int, greater<int>> sortedScores;

    Leaderboard() {}

    void addScore(int playerId, int score) {
        if (scores.find(playerId) == scores.end()) {
            scores[playerId] = score;
            sortedScores[score]++;
        } else {
            int preScore = scores[playerId];
            sortedScores[preScore]--;
            if (sortedScores[preScore] == 0) {
                sortedScores.erase(preScore);
            }

            int newScore = preScore + score;
            scores[playerId] = newScore;
            sortedScores[newScore]++;
        }
    }

    int top(int K) {
        int count = 0, sum = 0;

        for (auto& [key, times] : sortedScores) {
            for (int i = 0; i < times; i++) {
                sum += key;
                count++;
                if (count == K) break;
            }
            if (count == K) break;
        }

        return sum;
    }

    void reset(int playerId) {
        int preScore = scores[playerId];
        sortedScores[preScore]--;
        if (sortedScores[preScore] == 0) {
            sortedScores.erase(preScore);
        }
        scores.erase(playerId);
    }
};
}

using Leaderboard = method1::Leaderboard;
