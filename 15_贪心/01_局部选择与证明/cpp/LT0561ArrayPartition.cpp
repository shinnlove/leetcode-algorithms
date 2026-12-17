// LeetCode 561 · 数组拆分 / Array Partition · Easy
// 配套笔记  ../LT_0561_贪心_数组拆分.md
// 手算样例 1（参数列表 → 参考结果）  [[1,4,3,2]] → 4
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #605
// https://leetcode.cn/problems/array-partition/
// 排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0561.Array%20Partition/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序
// 两两配对后取每对较小值之和，要让这个和最大。较小值被浪费的是较大的那个数，因此应让较大值尽量小——即与接近的数配对。 排序后相邻两项组成一对， $a_1+a_3+…$ 即为最优。证明上，任何交叉配对都可以调整成相邻配对且不变更差。 对于一个数对 $(a, b)$，我们不妨设 $a ≤ b$，那么 $min(a, b) = a$。为了使得总和尽可能大，我们取的 $b$ 应该与 $a$ 尽可能接近，这样可以保留更大的数。 因此，我们可以对数组 $nums$ 进行排序，然后将相邻的两个数分为一组，取每组的第一个数相加即可。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0561.Array%20Partition/README.md
namespace method1 {
class Solution {
public:
    int arrayPairSum(vector<int>& nums) {
        // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(nums.begin(), nums.end());
        int ans = 0;
        for (int i = 0; i < nums.size(); i += 2) {
            // 2. 本轮对 ans 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += nums[i];
        }
        return ans;
    }
};
}

// 解法 2 · 逐项维护状态
// n 个元素排序 O(n log n)，随后线性扫描或每项 O(log n) 的查找。辅助 O(n) 上界；按字符串排序时另计每次键比较的长度。
// 参考 https://github.com/ShusenTang/LeetCode/blob/17fdd4c39a37f2466eac3e1059f6485e0397371e/solutions/561.%20Array%20Partition%20I.md
namespace method2 {
class Solution {
public:
    int arrayPairSum(vector<int>& nums) {
        vector<int> hashtable(20001,0);
        for(size_t i=0;i<nums.size();i++)
        {
            // 1. hashtable 以 nums[i]+10000 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            hashtable[nums[i]+10000]++;
        }
        int ret=0;
        int flag=0;
        for(size_t i=0;i<20001;){
            if((hashtable[i]>0)&&(flag==0)){
                ret=ret+i-10000;
                flag=1;
                // 2. hashtable 以 i 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                hashtable[i]--;
            }else if((hashtable[i]>0)&&(flag==1)){
                hashtable[i]--;
                flag=0;
            }else i++;
        }
        return ret;
    }
};
}

using Solution = method1::Solution;
