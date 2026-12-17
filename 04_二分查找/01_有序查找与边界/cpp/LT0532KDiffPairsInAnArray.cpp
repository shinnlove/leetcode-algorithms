// LeetCode 532 · 数组中的 k-diff 数对 / K-diff Pairs in an Array · Medium
// 配套笔记  ../LT_0532_二分查找_数组中的_k-diff_数对.md
// 手算样例 1（参数列表 → 参考结果）  [[3,1,4,1,5],2] → 2
// 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
// 04_二分查找 / 01_有序查找与边界 · 全局 #1044
// https://leetcode.cn/problems/k-diff-pairs-in-an-array/
// 哈希表、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0532.K-diff%20Pairs%20in%20an%20Array/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/532.%20K-diff%20Pairs%20in%20an%20Array
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 统计满足 $|a-b|=k$ 的不同数对（值不同，与下标无关）。枚举所有下标对是 $O(n^2)$。 一边遍历一边把已见过的值放入集合：若 $x-k$ 或 $x+k$ 已出现，则把较小元加入答案集合，避免同一数对重复计数。 $k$ 固定，查找是期望常数。 由于 $k$ 是一个定值，我们可以用一个哈希表 $ans$ 记录数对的较小值，就能够确定较大的值。最后返回 $ans$ 的大小作为答案。 遍历数组 $nums$，当前遍历到的数 $x$，我们用哈希表 $vis$ 记录此前遍历到的所有数字。若 $x-k$ 在 $vis$ 中，则将 $x-k$ 添加至 $ans$；若 $x+k$ 在 $vis$ 中，则将 $x$ 添加至 $ans$。然后我们将 $x$ 添加至 $vis$。继续遍历数组 $nums$ 直至遍历结束。 最后返回 $ans$ 的大小作为答案。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0532.K-diff%20Pairs%20in%20an%20Array/README.md
namespace method1 {
class Solution {
public:
    int findPairs(vector<int>& nums, int k) {
        unordered_set<int> ans, vis;
        for (int x : nums) {
            if (vis.count(x - k)) {
                ans.insert(x - k);
            }
            if (vis.count(x + k)) {
                ans.insert(x);
            }
            vis.insert(x);
        }
        return ans.size();
    }
};
}

// 解法 2 · 哈希计数
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/532.%20K-diff%20Pairs%20in%20an%20Array
namespace method2 {
class Solution {
 public:
  int findPairs(vector<int>& nums, int k) {
    int ans = 0;
    unordered_map<int, int> numToIndex;

    for (int i = 0; i < nums.size(); ++i)
      numToIndex[nums[i]] = i;

    for (int i = 0; i < nums.size(); ++i) {
      const int target = nums[i] + k;
      if (const auto it = numToIndex.find(target);
          it != numToIndex.cend() && it->second != i) {
        ++ans;
        numToIndex.erase(target);
      }
    }

    return ans;
  }
};
}

// 解法 3 · 排序
// 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
// 参考 https://github.com/ShusenTang/LeetCode/blob/17fdd4c39a37f2466eac3e1059f6485e0397371e/solutions/532.%20K-diff%20Pairs%20in%20an%20Array.md
namespace method3 {
class Solution {
public:
    int findPairs(vector<int>& nums, int k) {
        if(k < 0) return 0;
        // 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
        sort(nums.begin(), nums.end());
        int count = 0;
        if(k == 0){
            /* 这种方法较下面的方法慢一些，因为判断多一些？
            int i = 0;
            while(i < nums.size()){
                while(i < nums.size() - 1 && nums[i+1] == nums[i]) i++;
                if(i != 0 && nums[i] == nums[i-1]) count++;
                i++;
            }
            */
            int tag = 0;
            for(int i = 1; i < nums.size(); i++){
                if(nums[i] == nums[i - 1]){
                    if(tag == 0) count++;
                    tag = 1;
                }
                else tag = 0;
            }
            return count;
        }
        int left = 0, right = 1;
        while(right < nums.size()){
            while(left < nums.size() - 1 && nums[left+1] == nums[left]) left++; // 左指针右移直到不能右移
            while(right < nums.size() - 1 && nums[right+1] == nums[right]) right++; // 右指针右移直到不能右移
            if(nums[left] + k == nums[right]){
                count++;
                left++;
                right++;
            }
            else if(nums[left] + k < nums[right]) left++;
            else right++;
        }
        return count;
    }
};
}

using Solution = method1::Solution;
