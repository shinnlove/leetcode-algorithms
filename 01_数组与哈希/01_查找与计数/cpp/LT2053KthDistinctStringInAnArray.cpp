// LeetCode 2053 · 数组中第 K 个独一无二的字符串 / Kth Distinct String in an Array · Easy
// 配套笔记  ../LT_2053_数组与哈希_数组中第_K_个独一无二的字符串.md
// 手算样例 1（参数列表 → 参考结果）  [["d","b","c","b","c","a"],2] → "a"
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1449
// https://leetcode.cn/problems/kth-distinct-string-in-an-array/
// 哈希表 + 计数、哈希集合、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2053.Kth%20Distinct%20String%20in%20an%20Array/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/kth-distinct-string-in-an-array.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 计数
// 「独特」指全局只出现一次。 $n ≤ 1000$，先计数再按原序扫第二次，遇到频次为 $1$ 则 $k$ 减一，减到 $0$ 即为答案。 两次线性扫描，无需额外下标结构。
// 时间复杂度 O(L)，空间复杂度 O(L)。其中 L 为数组 arr 所有字符串的长度之和。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2053.Kth%20Distinct%20String%20in%20an%20Array/README.md
namespace method1 {
class Solution {
public:
    string kthDistinct(vector<string>& arr, int k) {
        unordered_map<string, int> cnt;
        for (const auto& s : arr) {
            // cnt 以 s 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[s];
        }
        for (const auto& s : arr) {
            if (cnt[s] == 1 && --k == 0) {
                return s;
            }
        }
        return "";
    }
};
}

// 解法 2 · 哈希集合
// We can use two sets instead of a counting map. One set tracks strings that are currently distinct (seen exactly once), and another tracks strings we've already identified as duplicates. When we encounter a string, if it's in the `distinct` set, we move it to the `seen` set (it's no longer distinct). If it's not in either set, we add it to `distinct`. This achieves the same result with a slightly different data structure.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/kth-distinct-string-in-an-array.md
namespace method2 {
class Solution {
public:
    string kthDistinct(vector<string>& arr, int k) {
        unordered_set<string> distinct, seen;

        for (const string& s : arr) {
            if (distinct.count(s)) {
                distinct.erase(s);
                seen.insert(s);
            } else if (!seen.count(s)) {
                distinct.insert(s);
            }
        }

        for (const string& s : arr) {
            if (distinct.count(s)) {
                k--;
                if (k == 0) {
                    return s;
                }
            }
        }

        return "";
    }
};
}

// 解法 3 · 枚举所有候选
// A string is distinct if it appears exactly once in the array. The simplest approach is to check each string against all other strings. For each position, we scan the entire array to see if that string appears anywhere else. If not, it's distinct, and we decrement our counter until we find the k-th one.
// 时间: O(n ^ 2) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/kth-distinct-string-in-an-array.md
namespace method3 {
class Solution {
public:
    string kthDistinct(vector<string>& arr, int k) {
        for (int i = 0; i < arr.size(); i++) {
            bool flag = true;
            for (int j = 0; j < arr.size(); j++) {
                if (i == j) continue;

                if (arr[i] == arr[j]) {
                    flag = false;
                    break;
                }
            }

            if (flag) {
                k--;
                if (k == 0) {
                    return arr[i];
                }
            }
        }
        return "";
    }
};
}

using Solution = method1::Solution;
