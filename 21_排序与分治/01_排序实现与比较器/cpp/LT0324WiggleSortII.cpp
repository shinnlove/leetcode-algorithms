// LeetCode 324 · 摆动排序 II / Wiggle Sort II · Medium
// 配套笔记  ../LT_0324_排序与分治_摆动排序_II.md
// 排序：排序后把较小一半和较大一半分别从大到小填入偶数位、奇数位，尽量把重复值隔开。题目要求严格小于/大于，不是普通非严格摆动。
// 手算样例 1（参数列表 → 参考结果）  [[1,5,1,1,6,4]] → [1,6,1,5,1,4]
// 自测  当两个排序键相等时，检查是否还要保留原来的相对顺序或增加第二个比较条件。
// 21_排序与分治 / 01_排序实现与比较器 · 全局 #799
// https://leetcode.cn/problems/wiggle-sort-ii/
// 排序、桶排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0324.Wiggle%20Sort%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序
// 排序后把较小一半和较大一半分别从大到小填入偶数位、奇数位，尽量把重复值隔开。题目要求严格小于/大于，不是普通非严格摆动。
// 排序版时间O(n log n)、辅助空间O(n)；桶版值域上界U，时间O(n+U)、辅助空间O(U)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0324.Wiggle%20Sort%20II/README.md
namespace method1 {
class Solution {
public:
    void wiggleSort(vector<int>& nums) {
        vector<int> arr = nums;
        // 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(arr.begin(), arr.end());
        int n = nums.size();
        int i = (n - 1) >> 1, j = n - 1;
        for (int k = 0; k < n; ++k) {
            if (k % 2 == 0)
                nums[k] = arr[i--];
            else
                nums[k] = arr[j--];
        }
    }
};
}

// 解法 2 · 桶排序
// 排序后把较小一半和较大一半分别从大到小填入偶数位、奇数位，尽量把重复值隔开。题目要求严格小于/大于，不是普通非严格摆动。
// 排序版时间O(n log n)、辅助空间O(n)；桶版值域上界U，时间O(n+U)、辅助空间O(U)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0324.Wiggle%20Sort%20II/README.md
namespace method2 {
class Solution {
public:
    void wiggleSort(vector<int>& nums) {
        vector<int> bucket(5001);
        // 1. bucket 以 v 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
        for (int& v : nums) ++bucket[v];
        int n = nums.size();
        int j = 5000;
        for (int i = 1; i < n; i += 2) {
            while (bucket[j] == 0) --j;
            nums[i] = j;
            // 2. bucket 以 j 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
            --bucket[j];
        }
        for (int i = 0; i < n; i += 2) {
            while (bucket[j] == 0) --j;
            nums[i] = j;
            --bucket[j];
        }
    }
};
}

// 解法 3 · 选择算法实现
// 时间 O(n) \to O(n^2)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/324.%20Wiggle%20Sort%20II
namespace method3 {
class Solution {
 public:
  void wiggleSort(vector<int>& nums) {
    const int n = nums.size();
    const auto it = nums.begin() + n / 2;
    nth_element(nums.begin(), it, nums.end());
    const int median = *it;

// index-rewiring
#define A(i) nums[(1 + 2 * i) % (n | 1)]

    for (int i = 0, j = 0, k = n - 1; i <= k;)
      if (A(i) > median)
        swap(A(i++), A(j++));
      else if (A(i) < median)
        swap(A(i), A(k--));
      else
        ++i;
  }
};
}

using Solution = method1::Solution;
