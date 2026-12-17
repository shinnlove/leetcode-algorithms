// LeetCode 341 · 扁平化嵌套列表迭代器 / Flatten Nested List Iterator · Medium
// 配套笔记  ../LT_0341_栈与队列_扁平化嵌套列表迭代器.md
// 惰性展开嵌套列表，hasNext 不得消费元素。
// 手算样例 1（参数列表 → 参考结果）  [[[1,1],2,[1,1]]] → [1,1,2,1,1]
// 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
// 06_栈与队列 / 01_栈队列与解析 · 全局 #416
// https://leetcode.cn/problems/flatten-nested-list-iterator/
// 递归、栈
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0341.Flatten%20Nested%20List%20Iterator/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/flatten-nested-list-iterator.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递归
// 以 dfs(nestedList) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 把嵌套整数摊平成迭代器。每次 `next` 再搜索下一叶子会把查找摊到调用上，且实现更绕。嵌套深度有限，可在构造时一次展开。 DFS 遇整数则写入数组，遇列表则递归。`next`/`hasNext` 只移动下标。空间换取每次调用 $O(1)$。 根据题意要求可以将 NestedInteger 数据结构视作一个 N 叉树，当元素为一个整数时，该节点是 N 叉树的叶子节点，当元素为一个整数数组时，该节点是 N 叉树的非叶子节点，数组中的每一个元素包含子树的所有节点。故直接递归遍历 N 叉树并记录所有的叶子节点即可。
// 构造 O(N)，next/hasNext O(1)，缓存 O(M)，递归栈 O(D)；N 为含列表在内总元素数，M 为整数数，D 为嵌套深度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0341.Flatten%20Nested%20List%20Iterator/README.md
namespace method1 {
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

class NestedIterator {
public:
    NestedIterator(vector<NestedInteger>& nestedList) {
        auto dfs = [&](this auto&& dfs, vector<NestedInteger>& ls) -> void {
            for (auto& x : ls) {
                if (x.isInteger()) {
                    nums.push_back(x.getInteger());
                } else {
                    dfs(x.getList());
                }
            }
        };
        dfs(nestedList);
    }

    int next() {
        return nums[++i];
    }

    bool hasNext() {
        return i + 1 < nums.size();
    }

private:
    vector<int> nums;
    int i = -1;
};

/**
 * Your NestedIterator object will be instantiated and called as such:
 * NestedIterator i(nestedList);
 * while (i.hasNext()) cout << i.next();
 */
}

// 解法 2 · 栈
// Instead of flattening everything upfront, we can flatten lazily using a stack. We push the `NestedInteger` objects themselves onto the stack (in reverse order). When checking `hasNext()`, we unpack nested lists on demand until we find an integer at the top. This approach is more memory-efficient when we don't need to iterate through all elements.
// 时间: O(n + d) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/flatten-nested-list-iterator.md
namespace method2 {
class NestedIterator {
private:
    vector<NestedInteger> stack;

public:
    NestedIterator(vector<NestedInteger> &nestedList) {
        stack = nestedList;
        reverse(stack.begin(), stack.end());
    }

    int next() {
        int val = stack.back().getInteger();
        stack.pop_back();
        return val;
    }

    bool hasNext() {
        while (!stack.empty()) {
            NestedInteger top = stack.back();
            if (top.isInteger()) {
                return true;
            }
            stack.pop_back();
            vector<NestedInteger> nestedList = top.getList();
            for (auto it = nestedList.rbegin(); it != nestedList.rend(); ++it) {
                stack.push_back(*it);
            }
        }
        return false;
    }
};
}

using NestedIterator = method1::NestedIterator;
