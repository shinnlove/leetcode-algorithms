// LeetCode 3551 · 数位和排序需要的最小交换次数 / Minimum Swaps to Sort by Digit Sum · Medium
// 配套笔记  ../LT_3551_数组与哈希_数位和排序需要的最小交换次数.md
// 手算样例 1（参数列表 → 参考结果）  [[37,100]] → 1
// 自测  在第一次覆盖原数组之前，找出尚未读取的区间。检查覆盖后的旧值是否仍有用途。
// 01_数组与哈希 / 02_数组原地处理 · 全局 #1447
// https://leetcode.cn/problems/minimum-swaps-to-sort-by-digit-sum/
// 排序 + 置换环
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3551.Minimum%20Swaps%20to%20Sort%20by%20Digit%20Sum/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 置换环
// 任意两个位置都可以交换。先求出目标序列，再逐个把错位元素换到目标位置，在样例上能够得到正确答案，但 $n$ 达到 $10^5$ 时，每一步重新扫描剩余元素会退化成平方时间。任意交换下，最少次数由当前排列到目标排列的循环分解决定：长度为 $\ell$ 的循环只需 $\ell-1$ 次即可归位，总数等于 $n$ 减去循环个数。目标序由 $(digitSum(x), x)$ 唯一确定，因此先排序建立每个值到目标下标的映射，再沿这条映射逐环访问；哈希表与遍历顺序都来自该置换本身。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3551.Minimum%20Swaps%20to%20Sort%20by%20Digit%20Sum/README.md
namespace method1 {
class Solution {
public:
    int f(int x) {
        int s = 0;
        while (x) {
            s += x % 10;
            x /= 10;
        }
        return s;
    }

    int minSwaps(vector<int>& nums) {
        int n = nums.size();
        vector<pair<int, int>> arr(n);
        for (int i = 0; i < n; ++i) arr[i] = {f(nums[i]), nums[i]};
        // 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(arr.begin(), arr.end());
        unordered_map<int, int> d;
        for (int i = 0; i < n; ++i) d[arr[i].second] = i;
        vector<char> vis(n, 0);
        int ans = n;
        for (int i = 0; i < n; ++i) {
            if (!vis[i]) {
                --ans;
                int j = i;
                while (!vis[j]) {
                    vis[j] = 1;
                    j = d[nums[j]];
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 排序
// 与首解相比，省去字符排序键、散列表、递归调用。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
// 时间 O(nlogr + nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-swaps-to-sort-by-digit-sum.cpp
namespace method2 {
// Time:  O(nlogr + nlogn)
// Space: O(n)

// sort
class Solution {
public:
    int minSwaps(vector<int>& nums) {
        const auto& total = [](int x) {
            int result = 0;
            for (; x; x /= 10) {
                result += x % 10;
            }
            return result;
        };

        vector<int> totals(size(nums));
        for (int i = 0; i < size(nums); ++i) {
            totals[i] = total(nums[i]);
        }
        vector<int> idxs(size(nums));
        iota(begin(idxs), end(idxs), 0);
        sort(begin(idxs), end(idxs), [&](const auto& i, const auto& j) {
            return pair(totals[i], nums[i]) < pair(totals[j], nums[j]);
        });
        vector<int> i_to_idx(size(idxs), -1);
        for (int i = 0; i < size(idxs); ++i) {
            i_to_idx[idxs[i]] = i;
        }
        int result = 0;
        vector<bool> lookup(size(nums));
        for (int i = 0; i < size(nums); ++i) {
            int l = 0;
            while (!lookup[i]) {
                lookup[i] = true;
                ++l;
                i = i_to_idx[i];
            }
            result += max(l - 1, 0);
        }
        return result;
    }
};
}

// 解法 3 · 排序、哈希集合
// 时间 O(sort)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3551.%20Minimum%20Swaps%20to%20Sort%20by%20Digit%20Sum
namespace method3 {
class Solution {
 public:
  int minSwaps(vector<int>& nums) {
    int ans = 0;
    unordered_set<int> seen;
    unordered_map<int, int> numToIndex;
    vector<int> sortedNums = nums;

    // 直接重排 sortedNums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
    ranges::sort(sortedNums, ranges::less{}, [this](int num) {
      return pair<int, int>{getDigitSum(num), num};
    });

    for (int i = 0; i < sortedNums.size(); ++i)
      numToIndex[sortedNums[i]] = i;

    for (int i = 0; i < nums.size(); ++i) {
      if (seen.contains(i) || numToIndex[nums[i]] == i)
        continue;
      int cycleSize = 0;
      int j = i;
      while (seen.insert(j).second) {
        j = numToIndex[nums[j]];
        ++cycleSize;
      }
      ans += max(cycleSize - 1, 0);
    }

    return ans;
  }

 private:
  int getDigitSum(int num) {
    int sum = 0;
    while (num > 0) {
      sum += num % 10;
      num /= 10;
    }
    return sum;
  }
};
}

using Solution = method1::Solution;
