// LeetCode 1764 · 通过连接另一个数组的子数组得到一个数组 / Form Array by Concatenating Subarrays of Another Array · Medium
// 配套笔记  ../LT_1764_贪心_通过连接另一个数组的子数组得到一个数组.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,-1,-1],[3,-2,0]],[1,-1,0,1,-1,-1,3,-2,0]] → true
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1667
// https://leetcode.cn/problems/form-array-by-concatenating-subarrays-of-another-array/
// 贪心枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1764.Form%20Array%20by%20Concatenating%20Subarrays%20of%20Another%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心枚举
// 要在 $nums$ 中按顺序找到互不重叠的子数组依次匹配 $groups$。组数与长度都很小，从左到右贪心匹配即可：能匹配当前组就消耗它，否则起点右移一格。 指针 $i$ 指向当前组、 $j$ 指向 $nums$。切片相等则 $j$ 跳过该组长度且 $i$ 加一，否则 $j$ 加一。 $i$ 走到组数则成功。
// 时间复杂度 O(nm)，空间复杂度 O(1)。其中 n 和 m 分别为 groups 和 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1764.Form%20Array%20by%20Concatenating%20Subarrays%20of%20Another%20Array/README.md
namespace method1 {
class Solution {
public:
    bool canChoose(vector<vector<int>>& groups, vector<int>& nums) {
        auto check = [&](vector<int>& a, vector<int>& b, int j) {
            int m = a.size(), n = b.size();
            int i = 0;
            for (; i < m && j < n; ++i, ++j) {
                if (a[i] != b[j]) {
                    return false;
                }
            }
            return i == m;
        };
        int n = groups.size(), m = nums.size();
        int i = 0;
        for (int j = 0; i < n && j < m;) {
            if (check(groups[i], nums, j)) {
                j += groups[i].size();
                ++i;
            } else {
                ++j;
            }
        }
        return i == n;
    }
};
}

// 解法 2 · 前缀和
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/form-array-by-concatenating-subarrays-of-another-array.cpp
namespace method2 {
// Time:  O(n)
// Space: O(n)

class Solution {
public:
    bool canChoose(vector<vector<int>>& groups, vector<int>& nums) {
        int pos = 0;
        for (const auto& group : groups) {
            pos = KMP(nums, group, pos);
            if (pos == -1) {
                return false;
            }
            pos += size(group);
        }
        return true;
    }

private:
    int KMP(const vector<int>& text, const vector<int>& pattern, int start) {
        const auto& prefix = getPrefix(pattern);
        int j = -1;
        for (int i = start; i < size(text); ++i) {
            while (j + 1 > 0 && pattern[j + 1] != text[i]) {
                j = prefix[j];
            }
            if (pattern[j + 1] == text[i]) {
                ++j;
            }
            if (j + 1 == size(pattern)) {
                return i - j;
            }
        }
        return -1;
    }

    vector<int> getPrefix(const vector<int>& pattern) {
        vector<int> prefix(size(pattern), -1);
        int j = -1;
        for (int i = 1; i < size(pattern); ++i) {
            while (j + 1 > 0 && pattern[j + 1] != pattern[i]) {
                j = prefix[j];
            }
            if (pattern[j + 1] == pattern[i]) {
                ++j;
            }
            prefix[i] = j;
        }
        return prefix;
    }
};
}

using Solution = method1::Solution;
