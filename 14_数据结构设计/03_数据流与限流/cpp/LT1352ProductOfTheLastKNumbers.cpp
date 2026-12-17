// LeetCode 1352 · 最后 K 个数的乘积 / Product of the Last K Numbers · Medium
// 配套笔记  ../LT_1352_数据结构设计_最后_K_个数的乘积.md
// 前缀乘积遇零重置，查询区间跨零则结果为零。
// 自测  让两个操作紧邻边界发生，检查旧记录何时失效，以及重复调用会不会累计两次。
// 14_数据结构设计 / 03_数据流与限流 · 全局 #431
// https://leetcode.cn/problems/product-of-the-last-k-numbers/
// 前缀积、前缀和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1352.Product%20of%20the%20Last%20K%20Numbers/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1352.%20Product%20of%20the%20Last%20K%20Numbers
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀积
// 动态追加数字并查询末尾 $k$ 个的积。每次重乘是 $O(k)$，调用可达 $4 × 10^4$。前缀积使区间积变成两次取值相除。遇到 $0$ 时其后任何含该 $0$ 的积都是 $0$，因此把前缀重置为 $[1]$，查询时若长度不足 $k$ 则说明窗口里有 $0$。 我们初始化一个数组 $s$，其中 $s[i]$ 表示前 $i$ 个数字的乘积。 当调用 `add(num)` 时，我们判断 `num` 是否为 $0$，若是，则将 $s$ 置为 `[1]`，否则将 $s$ 的最后一个元素乘以 `num`，并将结果添加到 $s$ 的末尾。 当调用 `getProduct(k)` 时，此时判断 $s$ 的长度是否小于等于 $k$，若是，则返回 $0$，否则返回 $s$ 的最后一个元素除以 $s$ 的倒数第 $k + 1$ 个元素。即 $s[-1] / s[-k - 1]$。
// 时间复杂度 O(1)，空间复杂度 O(n)。其中 n 为调用 add 的次数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1352.Product%20of%20the%20Last%20K%20Numbers/README.md
namespace method1 {
class ProductOfNumbers {
public:
    ProductOfNumbers() {
        s.push_back(1);
    }

    void add(int num) {
        if (num == 0) {
            s.clear();
            s.push_back(1);
            return;
        }
        s.push_back(s.back() * num);
    }

    int getProduct(int k) {
        int n = s.size();
        return n <= k ? 0 : s.back() / s[n - k - 1];
    }

private:
    vector<int> s;
};

/**
 * Your ProductOfNumbers object will be instantiated and called as such:
 * ProductOfNumbers* obj = new ProductOfNumbers();
 * obj->add(num);
 * int param_2 = obj->getProduct(k);
 */
}

// 解法 2 · 前缀和
// 时间 Constructor: O(1) add(num: int): O(1) getProduct(k: int): O(1)，空间 O(／add()／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1352.%20Product%20of%20the%20Last%20K%20Numbers
namespace method2 {
class ProductOfNumbers {
 public:
  ProductOfNumbers() : prefix{1} {}

  void add(int num) {
    if (num == 0)
      prefix = {1};
    else
      prefix.push_back(prefix.back() * num);
  }

  int getProduct(int k) {
    return k >= prefix.size() ? 0
                              : prefix.back() / prefix[prefix.size() - k - 1];
  }

 private:
  vector<int> prefix;
};
}

using ProductOfNumbers = method1::ProductOfNumbers;
