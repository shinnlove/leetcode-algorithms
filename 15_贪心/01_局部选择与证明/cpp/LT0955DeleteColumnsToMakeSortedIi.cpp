// LeetCode 955 · 删列造序 II / Delete Columns to Make Sorted II · Medium
// 配套笔记  ../LT_0955_贪心_删列造序_II.md
// 手算样例 1（参数列表 → 参考结果）  [["ca","bb","ac"]] → 1
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1362
// https://leetcode.cn/problems/delete-columns-to-make-sorted-ii/
// 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0955.Delete%20Columns%20to%20Make%20Sorted%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// 删除最少列使整行从上到下按字典序非降。字典序由左到右第一处不同决定，已分出大小的相邻对不再受后面列影响。从左扫描：若某对尚未确定且当前列逆序，则该列必须删；否则用本列严格升序把对标记为已确定。
// 时间复杂度 O(nm)，空间复杂度 O(n)。其中 n 和 m 分别为字符串数组的长度和每个字符串的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0955.Delete%20Columns%20to%20Make%20Sorted%20II/README.md
namespace method1 {
class Solution {
public:
    int minDeletionSize(vector<string>& strs) {
        int n = strs.size();
        int m = strs[0].size();
        vector<bool> st(n - 1, false);
        int ans = 0;
        for (int j = 0; j < m; ++j) {
            bool must_del = false;
            for (int i = 0; i < n - 1; ++i) {
                if (!st[i] && strs[i][j] > strs[i + 1][j]) {
                    must_del = true;
                    break;
                }
            }
            if (must_del) {
                ++ans;
            } else {
                for (int i = 0; i < n - 1; ++i) {
                    if (!st[i] && strs[i][j] < strs[i + 1][j]) {
                        st[i] = true;
                    }
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 哈希集合
// 时间 O(n * l)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/delete-columns-to-make-sorted-ii.cpp
namespace method2 {
// Time:  O(n * l)
// Space: O(n)

class Solution {
public:
    int minDeletionSize(vector<string>& A) {
        int result = 0;
        unordered_set<int> unsorted;
        for (int i = 0; i < A.size() - 1; ++i) {
            unsorted.emplace(i);
        }
        for (int j = 0; j < A[0].size(); ++j) {
            if (any_of(unsorted.begin(), unsorted.end(),
                       [&](int i) {
                           return A[i][j] > A[i + 1][j];
                       })
               ) {
                ++result;
            } else {
                unordered_set<int> tmp(unsorted);
                for (const auto& i : tmp) {
                    if (A[i][j] < A[i + 1][j]) {
                        unsorted.erase(i);
                    }
                }
            }
        }
        return result;
    }
};
}

// 解法 3 · 排序
// 时间 O(n * m)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/delete-columns-to-make-sorted-ii.cpp
namespace method3 {
class Solution {
public:
    int minDeletionSize(vector<string>& A) {
        int result = 0;
        vector<bool> is_sorted(A.size() - 1);
        for (int j = 0; j < A[0].size(); ++j) {
            vector<bool> tmp(is_sorted);
            int i = 0;
            for (; i < A.size() - 1; ++i) {
                if (A[i][j] > A[i + 1][j] && tmp[i] == false) {
                    ++result;
                    break;
                }
                if (A[i][j] < A[i + 1][j]) {
                    tmp[i] = true;
                }
            }
            if (i == A.size() - 1) {
                is_sorted = move(tmp);
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
