// LeetCode 2197 · 替换数组中的非互质数 / Replace Non-Coprime Numbers in Array · Hard
// 配套笔记  ../LT_2197_栈与队列_替换数组中的非互质数.md
// 手算样例 1（参数列表 → 参考结果）  [[6,4,3,2,7,6,2]] → [12,7,6]
// 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
// 06_栈与队列 / 01_栈队列与解析 · 全局 #1543
// https://leetcode.cn/problems/replace-non-coprime-numbers-in-array/
// 栈、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2197.Replace%20Non-Coprime%20Numbers%20in%20Array/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2197.%20Replace%20Non-Coprime%20Numbers%20in%20Array
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 栈
// 相邻不互质则换成它们的 LCM，并继续与两侧合并，直到不能再合。三个数的合并与结合律无关，结果都是 LCM，因而可以只向左合。 栈顶与新来的数若不互质，就弹出并用 LCM 替换栈顶，循环直到互质或栈中不足两个。 每元素至多入出栈一次，中间 $\gcd$ 的代价为对数。
// 时间复杂度 O(n log M)，空间复杂度 O(n)。其中 M 为数组中的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2197.Replace%20Non-Coprime%20Numbers%20in%20Array/README.md
namespace method1 {
class Solution {
public:
    vector<int> replaceNonCoprimes(vector<int>& nums) {
        vector<int> stk;
        for (int x : nums) {
            stk.push_back(x);
            while (stk.size() > 1) {
                x = stk.back();
                int y = stk[stk.size() - 2];
                int g = __gcd(x, y);
                if (g == 1) {
                    break;
                }
                stk.pop_back();
                stk.back() = 1LL * x * y / g;
            }
        }
        return stk;
    }
};
}

// 解法 2 · 逐项维护状态
// 时间 O(nlog 10^8)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2197.%20Replace%20Non-Coprime%20Numbers%20in%20Array
namespace method2 {
class Solution {
 public:
  vector<int> replaceNonCoprimes(vector<int>& nums) {
    vector<int> ans;

    for (int num : nums) {
      while (!ans.empty() && std::gcd(ans.back(), num) > 1)
        num = std::lcm(ans.back(), num), ans.pop_back();
      ans.push_back(num);
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
