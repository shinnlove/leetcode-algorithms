// LeetCode 179 · 最大数 / Largest Number · Medium
// 配套笔记  ../LT_0179_排序与分治_最大数.md
// 字符串拼接比较 ab 和 ba，而非数值直接比较。
// 手算样例 1（参数列表 → 参考结果）  [[10,2]] → "210"
// 自测  当两个排序键相等时，检查是否还要保留原来的相对顺序或增加第二个比较条件。
// 21_排序与分治 / 01_排序实现与比较器 · 全局 #223
// https://leetcode.cn/problems/largest-number/
// 自定义排序、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0179.Largest%20Number/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-number.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 自定义排序
// 拼接出一个最大整数。按数值或普通字典序排序都不对： $9$ 应排在 $98$ 前面，因为 $998>989$。 $n≤ 100$。比较 $a+b$ 与 $b+a$ 即可决定两串的先后，整体按这个比较排序再拼接；若最高位是 $0$，说明全是 $0$，返回 $"0"$。 先转成字符串列表，再对字符串列表进行字典序降序排列。最后将列表所有字符串拼接即可。
// 时间 O(n d log n)，辅助空间 O(n d)，d 为单个整数最多位数，包含字符串与排序缓冲。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0179.Largest%20Number/README.md
namespace method1 {
class Solution {
public:
    string largestNumber(vector<int>& nums) {
        vector<string> vs;
        for (int v : nums) vs.push_back(to_string(v));
        sort(vs.begin(), vs.end(), [](string& a, string& b) {
            return a + b > b + a;
        });
        if (vs[0] == "0") return "0";
        string ans;
        for (string v : vs) ans += v;
        return ans;
    }
};
}

// 解法 2 · 枚举所有候选
// To form the largest number, we need to decide the order of numbers such that when concatenated, they produce the maximum value. The key insight is that comparing two numbers `a` and `b` requires checking which concatenation is larger: `a + b` or `b + a`. For example, given `9` and `34`, we compare `"934"` vs `"349"` and pick the order that gives the larger result. The brute force approach repeatedly finds the "best" number …
// 时间: O(n * N) 空间: O(N)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-number.md
namespace method2 {
class Solution {
public:
    string largestNumber(vector<int>& nums) {
        vector<string> arr;
        for (int num : nums) {
            arr.push_back(to_string(num));
        }

        string res;
        while (!arr.empty()) {
            int maxi = 0;
            for (int i = 1; i < arr.size(); i++) {
                if (arr[i] + arr[maxi] > arr[maxi] + arr[i]) {
                    maxi = i;
                }
            }
            // 本轮对 res 的贡献是 arr[maxi]。手推时保留累加前后的两个值，检查是否多算了一次。
            res += arr[maxi];
            arr.erase(arr.begin() + maxi);
        }

        return res[0] == '0' ? "0" : res;
    }
};
}

using Solution = method1::Solution;
