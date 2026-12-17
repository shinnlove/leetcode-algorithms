// LeetCode 246 · 中心对称数 / Strobogrammatic Number · Easy
// 配套笔记  ../LT_0246_双指针_中心对称数.md
// 双指针模拟：中心对称要求旋转 180^\circ 后仍是原数，只有 0,1,8 不变， 6 与 9 互换。从两端向中间检查映射是否匹配。
// 手算样例 1（参数列表 → 参考结果）  ["69"] → true
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #945
// https://leetcode.cn/problems/strobogrammatic-number/
// 双指针模拟、Reverse String、递归
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0246.Strobogrammatic%20Number/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/strobogrammatic-number.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双指针模拟
// 中心对称要求旋转 $180^\circ$ 后仍是原数，只有 $0,1,8$ 不变， $6$ 与 $9$ 互换。从两端向中间检查映射是否匹配。 我们定义一个数组 $d$，其中 $d[i]$ 表示数字 $i$ 旋转 180° 之后的数字。如果 $d[i]$ 为 $-1$，表示数字 $i$ 不能旋转 180° 得到一个数字。 定义两个指针 $i$ 和 $j$，分别指向字符串的左右两端，然后不断向中间移动指针，判断 $d[num[i]]$ 和 $num[j]$ 是否相等，如果不相等，说明该字符串不是中心对称数，直接返回 $false$ 即可。如果 $i \gt j$，说明遍历完了字符串，返回 $true$。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0246.Strobogrammatic%20Number/README.md
namespace method1 {
class Solution {
public:
    bool isStrobogrammatic(string num) {
        vector<int> d = {0, 1, -1, -1, -1, -1, 9, -1, 8, 6};
        for (int i = 0, j = num.size() - 1; i <= j; ++i, --j) {
            int a = num[i] - '0', b = num[j] - '0';
            if (d[a] != b) {
                return false;
            }
        }
        return true;
    }
};
}

// 解法 2 · Reverse String
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/strobogrammatic-number.md
namespace method2 {
class Solution {
public:
    bool isStrobogrammatic(string num) {
        unordered_map<char, char> rotated = {
            {'0', '0'}, {'1', '1'}, {'6', '9'}, {'8', '8'}, {'9', '6'}
        };
        string res;
        for (int i = num.size() - 1; i >= 0; i--) {
            if (!rotated.count(num[i])) {
                return false;
            }
            // 本轮对 res 的贡献是 rotated[num[i]]。手推时保留累加前后的两个值，检查是否多算了一次。
            res += rotated[num[i]];
        }
        return res == num;
    }
};
}

// 解法 3 · 递归
// 以 dfs(num, l + 1, r - 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 时间: O(n) 空间: O(n) for the recursion stack.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/strobogrammatic-number.md
namespace method3 {
class Solution {
public:
    bool isStrobogrammatic(string num) {
        return dfs(num, 0, num.size() - 1);
    }

private:
    unordered_map<char, char> rotated = {
        {'0', '0'}, {'1', '1'}, {'6', '9'}, {'8', '8'}, {'9', '6'}
    };

    bool dfs(const string& num, int l, int r) {
        if (l > r) {
            return true;
        }
        auto it = rotated.find(num[l]);
        if (it == rotated.end() || it->second != num[r]) {
            return false;
        }
        return dfs(num, l + 1, r - 1);
    }
};
}

using Solution = method1::Solution;
