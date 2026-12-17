// LeetCode 3761 · 镜像对之间最小绝对距离 / Minimum Absolute Distance Between Mirror Pairs · Medium
// 配套笔记  ../LT_3761_数组与哈希_镜像对之间最小绝对距离.md
// 手算样例 1（参数列表 → 参考结果）  [[12,21,45,33,54]] → 1
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #974
// https://leetcode.cn/problems/minimum-absolute-distance-between-mirror-pairs/
// 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3761.Minimum%20Absolute%20Distance%20Between%20Mirror%20Pairs/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 镜像对要求 $reverse(nums[i])=nums[j]$。最近的 $j$ 一定来自该反转值最近一次出现的位置，从左到右扫描并用哈希表记下 $reverse(x)$ 的最后下标即可。 我们可以用一个哈希表 $pos$ 来记录每个反转后的数字最后一次出现的位置。 我们首先初始化答案 $ans = n + 1$，其中 $n$ 是数组 $nums$ 的长度。 接下来，遍历数组 $nums$，对于每个下标 $i$ 和对应的数字 $x = nums[i]$，如果 $pos$ 中存在键 $x$，则说明存在一个下标 $j$ 满足 $nums[j]$ 反转后等于 $x$，此时我们更新答案为 $min(ans, i - pos[x])$。然后，我们将 $pos[reverse(x)]$ 更新为 $i$。继续这个过程直到遍历完整个数组。 最后，如果答案 $ans$ 仍然等于 $n + 1$，则说明不存在镜像对，我们返回 $-1$；否则，返回答案 $ans$。
// 时间复杂度 O(n log M)，空间复杂度 O(n)。其中 n 是数组 nums 的长度，而 M 是数组中数字的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3761.Minimum%20Absolute%20Distance%20Between%20Mirror%20Pairs/README.md
namespace method1 {
class Solution {
public:
    int minMirrorPairDistance(vector<int>& nums) {
        int n = nums.size();
        int ans = n + 1;
        unordered_map<int, int> pos;
        auto reverse = [](int x) {
            int y = 0;
            for (; x > 0; x /= 10) {
                y = y * 10 + x % 10;
            }
            return y;
        };
        for (int i = 0; i < n; ++i) {
            if (pos.contains(nums[i])) {
                // ans 是滚动维护的历史最小值。新候选 i - pos[nums[i]] 不能改进时保留原值。
                ans = min(ans, i - pos[nums[i]]);
            }
            pos[reverse(nums[i])] = i;
        }
        return ans > n ? -1 : ans;
    }
};
}

using Solution = method1::Solution;
