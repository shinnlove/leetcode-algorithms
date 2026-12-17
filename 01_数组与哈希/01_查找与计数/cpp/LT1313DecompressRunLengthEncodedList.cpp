// LeetCode 1313 · 解压缩编码列表 / Decompress Run-Length Encoded List · Easy
// 01_数组与哈希 / 01_查找与计数 · 全局 #1886
// https://leetcode.cn/problems/decompress-run-length-encoded-list/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1313.Decompress%20Run-Length%20Encoded%20List/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 编码以 $(freq,val)$ 成对给出，按题意展开即可。没有重叠或依赖，从左到右每次取出一对，把 $val$ 重复 $freq$ 次写入答案。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。我们只需要遍历一次数组 nums 即可。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1313.Decompress%20Run-Length%20Encoded%20List/README.md
namespace method1 {
class Solution {
public:
    vector<int> decompressRLElist(vector<int>& nums) {
        vector<int> ans;
        for (int i = 0; i < nums.size(); i += 2) {
            for (int j = 0; j < nums[i]; j++) {
                ans.push_back(nums[i + 1]);
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
