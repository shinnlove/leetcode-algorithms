// LeetCode 364 · 嵌套列表加权和 II / Nested List Weight Sum II · Medium
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #1240
// https://leetcode.cn/problems/nested-list-weight-sum-ii/
// DFS、BFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0364.Nested%20List%20Weight%20Sum%20II/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/364.%20Nested%20List%20Weight%20Sum%20II
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 与 339 相反，权重为 $maxDepth-depth+1$。先求最大深度再二次遍历亦可。一次 DFS 同时累加所有整数之和 $s$ 与带深度加权和 $ws$。 目标为 $\sum a_i(maxDepth-d_i+1)=(maxDepth+1)s-ws$。DFS 更新 $maxDepth$，遇整数则累加 $s$ 与 $ws$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为整数的个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0364.Nested%20List%20Weight%20Sum%20II/README.md
namespace method1 {
/**
 * // This is the interface that allows for creating nested lists.
 * // You should not implement it, or speculate about its implementation
 * class NestedInteger {
 *   public:
 *     // Constructor initializes an empty nested list.
 *     NestedInteger();
 *
 *     // Constructor initializes a single integer.
 *     NestedInteger(int value);
 *
 *     // Return true if this NestedInteger holds a single integer, rather than a nested list.
 *     bool isInteger() const;
 *
 *     // Return the single integer that this NestedInteger holds, if it holds a single integer
 *     // The result is undefined if this NestedInteger holds a nested list
 *     int getInteger() const;
 *
 *     // Set this NestedInteger to hold a single integer.
 *     void setInteger(int value);
 *
 *     // Set this NestedInteger to hold a nested list and adds a nested integer to it.
 *     void add(const NestedInteger &ni);
 *
 *     // Return the nested list that this NestedInteger holds, if it holds a nested list
 *     // The result is undefined if this NestedInteger holds a single integer
 *     const vector<NestedInteger> &getList() const;
 * };
 */
class Solution {
public:
    int depthSumInverse(vector<NestedInteger>& nestedList) {
        int maxDepth = 0, ws = 0, s = 0;
        function<void(NestedInteger&, int)> dfs = [&](NestedInteger& x, int d) {
            maxDepth = max(maxDepth, d);
            if (x.isInteger()) {
                ws += x.getInteger() * d;
                s += x.getInteger();
            } else {
                for (auto& y : x.getList()) {
                    dfs(y, d + 1);
                }
            }
        };
        for (auto& x : nestedList) {
            dfs(x, 1);
        }
        return (maxDepth + 1) * s - ws;
    }
};
}

// 解法 2 · BFS
// 用队列保存当前待处理的节点或状态，出队后再扩展下一批。
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/364.%20Nested%20List%20Weight%20Sum%20II
namespace method2 {
class Solution {
 public:
  int depthSumInverse(vector<NestedInteger>& nestedList) {
    int ans = 0;
    int prevSum = 0;
    queue<NestedInteger> q{{nestedList.begin(), nestedList.end()}};

    while (!q.empty()) {
      for (int sz = q.size(); sz > 0; --sz) {
        // 从队首取出待扩展状态；新发现的状态从队尾加入。
        const NestedInteger ni = q.front();
        q.pop();
        if (ni.isInteger())
          prevSum += ni.getInteger();
        else {
          for (const NestedInteger nextNi : ni.getList())
            q.push(nextNi);
        }
      }
      ans += prevSum;
    }

    return ans;
  }
};
}

// 解法 3 · 逐项维护状态
// 完整实现位于本题的 C++ 文件。返回处 `return sum` 给出了这一版最终取值的位置。
// 时间 O(n)，辅助 O(h)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/nested-list-weight-sum-ii.cpp
namespace method3 {
// Time:  O(n)
// Space: O(h)

/**
 * // This is the interface that allows for creating nested lists.
 * // You should not implement it, or speculate about its implementation
 * class NestedInteger {
 *   public:
 *     // Return true if this NestedInteger holds a single integer, rather than a nested list.
 *     bool isInteger() const;
 *
 *     // Return the single integer that this NestedInteger holds, if it holds a single integer
 *     // The result is undefined if this NestedInteger holds a nested list
 *     int getInteger() const;
 *
 *     // Return the nested list that this NestedInteger holds, if it holds a nested list
 *     // The result is undefined if this NestedInteger holds a single integer
 *     const vector<NestedInteger> &getList() const;
 * };
 */
class Solution {
public:
    int depthSumInverse(vector<NestedInteger>& nestedList) {
        vector<int> result;
        for (const auto& list : nestedList) {
            depthSumInverseHelper(list, 0, &result);
        }

        int sum = 0;
        for (int i = result.size() - 1; i >= 0; --i) {
            sum += result[i] * (result.size() - i);
        }
        return sum;
    }

private:
    void depthSumInverseHelper(const NestedInteger &list, int depth, vector<int> *result) {
        if (result->size() < depth + 1) {
            result->emplace_back(0);
        }
        if (list.isInteger()) {
            (*result)[depth] += list.getInteger();
        } else {
            for (const auto& l : list.getList()) {
                depthSumInverseHelper(l, depth + 1, result);
            }
        }
    }
};
}

using Solution = method1::Solution;
