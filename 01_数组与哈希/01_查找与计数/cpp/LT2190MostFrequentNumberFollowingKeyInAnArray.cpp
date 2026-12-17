// LeetCode 2190 · 数组中紧跟 key 之后出现最频繁的数字 / Most Frequent Number Following Key In an Array · Easy
// 配套笔记  ../LT_2190_数组与哈希_数组中紧跟_key_之后出现最频繁的数字.md
// 手算样例 1（参数列表 → 参考结果）  [[1,100,200,1,100],1] → 100
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1918
// https://leetcode.cn/problems/most-frequent-number-following-key-in-an-array/
// 遍历计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2190.Most%20Frequent%20Number%20Following%20Key%20In%20an%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 遍历计数
// 统计每个紧跟在 $key$ 之后的值出现次数，返回最频繁者（保证唯一）。一次扫描相邻对即可。 对 $nums$ 的相邻对，若左元等于 $key$ 则给右元计数，并维护当前最大值对应的答案。 哈希表大小不超过值域。
// 时间复杂度 O(n)，空间复杂度 O(M)。其中 n 和 M 分别为数组 nums 的长度和数组 nums 中元素的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2190.Most%20Frequent%20Number%20Following%20Key%20In%20an%20Array/README.md
namespace method1 {
class Solution {
public:
    int mostFrequent(vector<int>& nums, int key) {
        int cnt[1001]{};
        int ans = 0, mx = 0;
        for (int i = 0; i < nums.size() - 1; ++i) {
            if (nums[i] == key) {
                if (mx < ++cnt[nums[i + 1]]) {
                    mx = cnt[nums[i + 1]];
                    ans = nums[i + 1];
                }
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
