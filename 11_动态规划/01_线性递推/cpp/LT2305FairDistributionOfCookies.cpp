// LeetCode 2305 · 公平分发饼干 / Fair Distribution of Cookies · Medium
// 配套笔记  ../LT_2305_动态规划_公平分发饼干.md
// 手算样例 1（参数列表 → 参考结果）  [[8,15,10,20,8],2] → 31
// 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
// 11_动态规划 / 01_线性递推 · 全局 #1629
// https://leetcode.cn/problems/fair-distribution-of-cookies/
// 回溯 + 剪枝、位运算
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2305.Fair%20Distribution%20of%20Cookies/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/297/c/c.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 回溯 + 剪枝
// 以 dfs(i + 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 要把 $n ≤ 8$ 包饼干分给 $k ≤ 8$ 个孩子并最小化最大份量。若无约束地枚举分配，状态数为 $k^n$，在上限附近过于庞大。 同一分配的不公平度与包的先后无关，但大包先放更容易触发剪枝。将包降序排列后回溯：若某孩子加上当前包已不小于已知答案则跳过；相邻孩子份量相同则视为对称，只尝试一种。全部包分完后用当前最大值更新答案。
// n 袋、k 个孩子。分配回溯最多 kⁿ 个叶子，保守 O(k^(n+1)) 时间、O(n+k) 递归空间；子集 DP 枚举子掩码 O(k·3ⁿ)，表 O(k·2ⁿ)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2305.Fair%20Distribution%20of%20Cookies/README.md
namespace method1 {
class Solution {
public:
    int distributeCookies(vector<int>& cookies, int k) {
        sort(cookies.rbegin(), cookies.rend());
        int cnt[k];
        memset(cnt, 0, sizeof cnt);
        int n = cookies.size();
        int ans = 1 << 30;
        function<void(int)> dfs = [&](int i) {
            if (i >= n) {
                ans = *max_element(cnt, cnt + k);
                return;
            }
            for (int j = 0; j < k; ++j) {
                if (cnt[j] + cookies[i] >= ans || (j && cnt[j] == cnt[j - 1])) {
                    continue;
                }
                cnt[j] += cookies[i];
                dfs(i + 1);
                cnt[j] -= cookies[i];
            }
        };
        dfs(0);
        return ans;
    }
};
}

// 解法 2 · 位运算
// --- 阅读提示：请注意「前 $i$ 个」和「第 $i$ 个」的区别，前者用来表示状态，后者用于参与状态转移。 定义 $f[i][j]$ 表示前 $i$ 个孩子分配的饼干集合为 $j$ 时，前 $i$ 个孩子的不公平程度的最小值。 下文中 $j \setminus s$ 表示从集合 $j$ 中去掉集合 $s$ 的元素后，剩余元素组成的集合。 考虑给第 $i$ 个孩子分配的饼干集合为 $s$，设集合 $s$ 的元素和为 $sum[s]$，分类讨论： - 如果 $sum[s] > f[i-1][j \setminus s]$，说明给第 $i$ 个孩子分配的饼干比前面的孩子多，不公平程度变为 $sum[s]$； - 如果 $sum[s] ≤ f[i-1][j \setminus s]$，说明给第 $i$ 个孩子分配的饼干没有比前面的孩子多，不公平程度不变，仍为 $f[i-1][j \setminus s]$。
// n 袋、k 个孩子。分配回溯最多 kⁿ 个叶子，保守 O(k^(n+1)) 时间、O(n+k) 递归空间；子集 DP 枚举子掩码 O(k·3ⁿ)，表 O(k·2ⁿ)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/297/c/c.md
namespace method2 {
class Solution {
public:
    int distributeCookies(vector<int>& cookies, int k) {
        int n = cookies.size();
        vector<int> sum(1 << n);
        for (int i = 0; i < n; i++) {
            // 1. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
            for (int j = 0, bit = 1 << i; j < bit; j++) {
                sum[bit | j] = sum[j] + cookies[i];
            }
        }

        // 2. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        vector<int> f(sum);
        for (int i = 1; i < k; i++) {
            for (int j = (1 << n) - 1; j; j--) {
                for (int s = j; s; s = (s - 1) & j) {
                    // 3. 写入 f[j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[j] = min(f[j], max(f[j ^ s], sum[s]));
                }
            }
        }
        return f.back();
    }
};
}

// 解法 3 · 深度优先搜索
// 时间 O(k^n)，空间 O(k + n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2305.%20Fair%20Distribution%20of%20Cookies
namespace method3 {
class Solution {
 public:
  int distributeCookies(vector<int>& cookies, int k) {
    // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
    int ans = INT_MAX;
    dfs(cookies, 0, k, vector<int>(k), ans);
    return ans;
  }

 private:
  void dfs(const vector<int>& cookies, int s, int k, vector<int>&& children,
           int& ans) {
    if (s == cookies.size()) {
      // 2. ans 是滚动维护的历史最小值。新候选 ranges::max(children) 不能改进时保留原值。
      ans = min(ans, ranges::max(children));
      return;
    }

    for (int i = 0; i < k; ++i) {
      children[i] += cookies[s];
      dfs(cookies, s + 1, k, std::move(children), ans);
      children[i] -= cookies[s];
    }
  }
};
}

using Solution = method1::Solution;
