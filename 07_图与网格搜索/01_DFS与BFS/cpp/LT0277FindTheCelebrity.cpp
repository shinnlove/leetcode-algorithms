// LeetCode 277 · 搜寻名人 / Find the Celebrity · Medium
// 配套笔记  ../LT_0277_图与网格搜索_搜寻名人.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,1,0],[0,1,0],[1,1,1]]] → 1
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #704
// https://leetcode.cn/problems/find-the-celebrity/
// O(n) 遍历、Logical Deduction with Caching、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0277.Find%20the%20Celebrity/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-the-celebrity.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · O(n) 遍历
// 若候选认识i，候选不可能是名人，换成i；否则i不是名人。第一遍只保证留下唯一可能者，第二遍仍必须验证他不认识任何别人且所有人认识他。 经过验证，若暴力遍历，调用 $O(n^2)$ 次 $knows$ 方法，会报 TLE 错误。因此，我们需要寻找更优的解法。 要找出 $n$ 个人中的名人，题目给我们的关键信息是：1. 名人不认识其他所有人；2. 其他所有人都认识名人。 那么，我们初始时假定名人 $ans=0$。然后在 $[1,n)$ 范围内遍历 $i$，若 $ans$ 认识 $i$，说明 $ans$ 不是我们要找的名人，此时我们可以直接将 $ans$ 更新为 $i$。 为什么呢？我们来举个实际的例子。
// O(n)次knows调用，时间O(n)，辅助空间O(1)；本地模拟图的存储不计入题目API算法空间。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0277.Find%20the%20Celebrity/README.md
namespace method1 {
/* The knows API is defined for you.
      bool knows(int a, int b); */

class Solution {
public:
    int findCelebrity(int n) {
        int ans = 0;
        for (int i = 1; i < n; ++i) {
            if (knows(ans, i)) {
                ans = i;
            }
        }
        for (int i = 0; i < n; ++i) {
            if (ans != i) {
                if (knows(ans, i) || !knows(i, ans)) {
                    return -1;
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · Logical Deduction with Caching
// The logical deduction approach may call `knows(a, b)` multiple times with the same arguments during the verification phase. By caching the results of each call, we can avoid redundant API calls. This is particularly useful when the `knows` function is expensive to evaluate.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-the-celebrity.md
namespace method2 {
/* The knows API is defined for you.
      bool knows(int a, int b); */

class Solution {
private:
    int numberOfPeople;
    unordered_map<long long, bool> cache;

    bool cachedKnows(int a, int b) {
        long long key = (long long)a * numberOfPeople + b;
        auto it = cache.find(key);
        if (it == cache.end()) {
            it = cache.emplace(key, knows(a, b)).first;
        }
        return it->second;
    }

    bool isCelebrity(int i) {
        for (int j = 0; j < numberOfPeople; j++) {
            if (i == j) continue; // Don't ask if they know themselves.
            if (cachedKnows(i, j) || !cachedKnows(j, i)) {
                return false;
            }
        }
        return true;
    }

public:
    int findCelebrity(int n) {
        numberOfPeople = n;
        int celebrityCandidate = 0;
        for (int i = 0; i < n; i++) {
            if (cachedKnows(celebrityCandidate, i)) {
                celebrityCandidate = i;
            }
        }
        if (isCelebrity(celebrityCandidate)) {
            return celebrityCandidate;
        }
        return -1;
    }
};
}

// 解法 3 · 枚举所有候选
// A celebrity is someone who is known by everyone but knows nobody. For each person, we can check if they satisfy both conditions: they don't know anyone else, and everyone else knows them. If both conditions hold, that person is the celebrity.
// 时间: O(n^2) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-the-celebrity.md
namespace method3 {
/* The knows API is defined for you.
      bool knows(int a, int b); */

class Solution {
private:
    int numberOfPeople;

    bool isCelebrity(int i) {
        for (int j = 0; j < numberOfPeople; j++) {
            if (i == j) continue; // Don't ask if they know themselves.
            if (knows(i, j) || !knows(j, i)) {
                return false;
            }
        }
        return true;
    }

public:
    int findCelebrity(int n) {
        numberOfPeople = n;
        for (int i = 0; i < n; i++) {
            if (isCelebrity(i)) {
                return i;
            }
        }
        return -1;
    }
};
}

using Solution = method1::Solution;
