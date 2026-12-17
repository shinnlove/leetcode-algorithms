// LeetCode 3640 · 三段式数组 II / Trionic Array II · Hard
// 配套笔记  ../LT_3640_动态规划_三段式数组_II.md
// 手算样例 1（参数列表 → 参考结果）  [[0,-2,-1,-3,0,2,-1]] → -4
// 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
// 11_动态规划 / 06_多维状态与计数 · 全局 #861
// https://leetcode.cn/problems/trionic-array-ii/
// 分组循环
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3640.Trionic%20Array%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 分组循环
// 求权和最大的三段式子数组。枚举所有峰谷为平方级。相邻三段式会共享上升段，可用分组循环在线性时间内枚举极大三段。 指针依次切出升、降、升三段；中段或末段退化则跳过。极大段的和由中部固定部分、左升段向左的最大后缀、右升段向右的最大前缀组成。 第三段上升可作为下一段的第一段，故将指针回退到谷底 $q$。全程每个下标进出常数次。 我们可以遍历数组，寻找所有可能的极大三段式子数组，从而计算其和并更新最大值。 我们定义一个指针 $i$，初始时 $i = 0$，表示当前指向数组的第一个元素。我们将 $i$ 向右移动，直到找到第一个不满足严格递增的元素，即 $nums[i-1] ≥ nums[i]$。如果此时 $i = l + 1$，说明这一段只有一个元素，无法形成递增序列，因此继续下一个循环。 接下来，我们定义指针 $p$，表示当前递增段的结束位置。然后找出第二段严格递减的部分，如果这一段只有一个元素或者到达数组末尾，或者出现相等的元素，则继续下一个循环。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3640.Trionic%20Array%20II/README.md
namespace method1 {
class Solution {
public:
    long long maxSumTrionic(vector<int>& nums) {
        int n = nums.size();
        int i = 0;
        // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        long long ans = LLONG_MIN;
        while (i < n) {
            int l = i;
            i += 1;
            while (i < n && nums[i - 1] < nums[i]) {
                i += 1;
            }
            if (i == l + 1) {
                continue;
            }

            int p = i - 1;
            long long s = nums[p - 1] + nums[p];
            while (i < n && nums[i - 1] > nums[i]) {
                // 2. 本轮对 s 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                s += nums[i];
                i += 1;
            }
            if (i == p + 1 || i == n || nums[i - 1] == nums[i]) {
                continue;
            }

            int q = i - 1;
            s += nums[i];
            i += 1;
            long long mx = 0, t = 0;
            while (i < n && nums[i - 1] < nums[i]) {
                t += nums[i];
                i += 1;
                // 3. mx 是滚动维护的历史最大值。新候选 t 不能改进时保留原值。
                mx = max(mx, t);
            }
            s += mx;

            mx = 0, t = 0;
            for (int j = p - 2; j >= l; j--) {
                t += nums[j];
                mx = max(mx, t);
            }
            s += mx;

            ans = max(ans, s);
            i = q;
        }
        return ans;
    }
};
}

// 解法 2 · 双指针, 贪心
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/trionic-array-ii.cpp
namespace method2 {
// Time:  O(n)
// Space: O(1)

// two pointers, greedy
class Solution {
public:
    long long maxSumTrionic(vector<int>& nums) {
        int64_t result = numeric_limits<int64_t>::min();
        for (int64_t right = 1, left = 0, p = 0, q = 0, prefix = nums[0]; right < size(nums); ++right) {
            prefix += nums[right];
            if (nums[right - 1] > nums[right]) {
                if (right - 2 >= 0 && nums[right - 2] < nums[right - 1]) {
                    p = right - 1;
                    while (left < q || (nums[left] < 0 && left + 1 < p)) {
                        prefix -= nums[left++];
                    }
                }
            } else if (nums[right - 1] < nums[right]) {
                if (right - 2 >= 0 && nums[right - 2] > nums[right - 1]) {
                    q = right - 1;
                }
                if (left != p) {
                    // result 是滚动维护的历史最大值。新候选 prefix 不能改进时保留原值。
                    result = max(result, prefix);
                }
            } else {
                left = p = q = right;
                prefix = nums[right];
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
