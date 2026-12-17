// LeetCode 3646 · 下一个特殊回文数 / Next Special Palindrome Number · Hard
// 配套笔记  ../LT_3646_回溯_下一个特殊回文数.md
// 手算样例 1（参数列表 → 参考结果）  [2] → 22
// 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
// 10_回溯 / 03_构造枚举与剪枝 · 全局 #1995
// https://leetcode.cn/problems/next-special-palindrome-number/
// 合法数字集合与半边排列、枚举全排列、倒序贪心 + 0-1 背包
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/next-special-palindrome-number.cpp
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/462/d/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 合法数字集合与半边排列
// 选定出现的数字集合后，每个数字 d 恰好出现 d 次。至多一个奇数计数可放中心，只枚举左半边的多重排列并镜像。
// 枚举 2⁹ 个数字集合并生成 P 个可行半边排列。设 L≤16，Java 单次 O(2⁹·9 + PL)，栈 O(L)。Python/C++ 预处理 O(PL + P log P)，查询 O(log P)，表 O(P)。
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/next-special-palindrome-number.cpp
namespace method1 {
// Time:  precompute: O(9 * 2^9 + 16 * p + plogp), p = len(PALINDROMES)
//        runtime:    O(logp)
// Space: O(p)

// precompute, bitmasks, sort, binary search
const int MAX_LEN = 16;

const auto& precompute = []() {
    const auto& f = [](int mask) {
        string result, mid;
        for (int i = 0; i < 9; ++i) {
            if ((mask & (1 << i)) == 0) {
                continue;
            }
            if ((i + 1) % 2) {
                if (!empty(mid)) {
                    return tuple(result, mid, false);
                }
                mid = to_string(i + 1);
            }
            for (int _ = 0; _ < (i + 1) / 2; ++_) {
                result.push_back('0' + (i + 1));
            }
        }
        return tuple(result, mid, true);
    };

    vector<int64_t> result;
    for (int mask = 1; mask < (1 << 9); ++mask) {
        auto [left, mid, ok] = f(mask);
        if (!ok) {
            continue;
        }
        do {
            string right = left;
            reverse(begin(right), end(right));
            string p = left;
            p += mid;
            p += right;
            if (size(p) > MAX_LEN) {
                break;
            }
            result.emplace_back(stoll(p));
        } while (next_permutation(begin(left), end(left)));
    }
    sort(begin(result), end(result));
    return result;
};

const auto& PALINDROMES = precompute();
class Solution {
public:
    long long specialPalindrome(long long n) {
        // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
        return *upper_bound(begin(PALINDROMES), end(PALINDROMES), n);
    }
};
}

// 解法 2 · 枚举全排列
// 由于 $0$ 出现 $0$ 次，不算，所以回文数由 $1$ 到 $9$ 中的数字组成。 如果回文数包含奇数，那么奇数出现奇数次，必须在回文中心放一个奇数。如果有多个奇数，无法对称放置，所以至多有一个奇数。 所以回文数由 $\{2,4,6,8\}$ 加上至多一个奇数组成，有 $2^4· 6 - 1 = 95$ 种非空组合。其中 $6$ 表示从 $5$ 种奇数中选一个，或者不选奇数。这就很少了，考虑暴力枚举。 枚举集合 $\{1,2,3,\dots,9\}$ 的至多包含一个奇数的非空子集。 对于每个子集，枚举回文数左半边的所有排列。比如子集 $\{2,3,4\}$ 生成的最小回文数是 $234434432$，保留左半边（奇数长度不含回文中心）的序列是 $[2,3,4,4]$。枚举这个序列的 47. 全排列 II，就枚举了子集 $\{2,3,4\}$ 生成的所有回文数。
// 时间复杂度：O(K· (m/2)!· m)，其中 K=10，m=log n。至多有 K 个子集，能生成长度恰好为 m 的回文串。每个子集需要 O((m/2)!) 的时间枚举排列。对于长度等于 m+1 的子集，算出最小的回文数后，就立刻结束了。最后，对于每个回文数，需要 O(m) 的时间计算（反转左半）。注：如果在回溯过程中同时计算反转后的结果，可以把 O(m) 优化为 O(1)。 空间复杂度：O(m)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/462/d/README.md
namespace method2 {
const int ODD_MASK = 0x155;
const int D = 9;

int size_[1 << D];

// 预处理 size_ 数组，详细解释见视频讲解
int init = []() {
    for (int mask = 1; mask < (1 << D); mask++) {
        int t = mask & ODD_MASK;
        if (t & (t - 1)) { // 至少有两个奇数
            continue;
        }
        for (int i = 0; i < D; i++) {
            if ((mask >> i) & 1) {
                size_[mask] += i + 1;
            }
        }
    }
    return 0;
}();

class Solution {
public:
    long long specialPalindrome(long long num) {
        int target_size = to_string(num).size();
        // 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        long long ans = LLONG_MAX;
        for (int mask = 1; mask < (1 << D); mask++) {
            int sz = size_[mask];
            if (sz != target_size && sz != target_size + 1) {
                continue;
            }

            // 构造排列 perm
            vector<int> perm;
            int odd = 0;
            for (int x = 1; x <= D; x++) {
                if ((mask >> (x - 1)) & 1) {
                    perm.insert(perm.end(), x / 2, x);
                    if (x % 2) {
                        odd = x;
                    }
                }
            }

            // 枚举 perm 的所有排列，生成对应的回文数
            do {
                long long pal = 0;
                for (int v : perm) {
                    pal = pal * 10 + v;
                }
                int v = pal;
                if (odd) {
                    pal = pal * 10 + odd;
                }
                // 反转 pal 的左半，拼在 pal 后面
                while (v) {
                    pal = pal * 10 + v % 10;
                    v /= 10;
                }
                if (pal >= ans) { // 最优性剪枝：答案不可能变小
                    break;
                }
                if (pal > num) { // 满足要求
                    ans = pal;
                    break;
                }
            } while (ranges::next_permutation(perm).found);
        }
        return ans;
    }
};
}

// 解法 3 · 倒序贪心 + 0-1 背包
// 不计入预处理的时间和空间。 - 时间复杂度：$O(log N)$，其中 $N=2296$。 - 空间复杂度：$O(1)$。 做法同 2048. 下一个更大的数值平衡数，我的题解。那题是从最右边开始遍历，本题是从中间开始往左遍历。 当字符串是奇数长度时，可以枚举正中间填的数字，这样逻辑就和 2048 题一样了。
// 时间复杂度：O(D^3log^2 n)，其中 D=10，log n 是 n 的十进制长度。枚举 O(Dlog n) 种把 s[i] 增大的情况，枚举 O(D) 种修改正中间数字的情况，每次需要 O(Dlog n) 的时间计算 0-1 背包。 空间复杂度：O(Dlog n)。0-1 背包需要的空间。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/462/d/README.md
namespace method3 {
class Solution {
    // 从 a 中选一个字典序最小的、元素和等于 target 的子序列
    // a 已经从小到大排序
    // 无解返回 {} 和 false
    pair<vector<int>, bool> zeroOneKnapsack(vector<int>& a, int target) {
        int n = a.size();
        vector f(n + 1, vector<int8_t>(target + 1));
        f[n][0] = true;

        // 倒着 DP，这样后面可以正着（从小到大）选
        for (int i = n - 1; i >= 0; i--) {
            int v = a[i];
            for (int j = 0; j <= target; j++) {
                if (j < v) {
                    f[i][j] = f[i + 1][j];
                } else {
                    f[i][j] = f[i + 1][j] || f[i + 1][j - v];
                }
            }
        }

        if (!f[0][target]) {
            return {};
        }

        vector<int> ans;
        int j = target;
        for (int i = 0; i < n; i++) {
            int v = a[i];
            if (j >= v && f[i + 1][j - v]) {
                ans.push_back(v);
                j -= v;
            }
        }
        return {ans, true};
    }

public:
    long long specialPalindrome(long long num) {
        string s = to_string(num);
        int m = s.size();
        int mid = (m - 1) / 2;

        constexpr int MX = 10;
        int cnt[MX]{};
        for (int i = 0; i <= mid; i++) {
            cnt[s[i] - '0'] += 2;
        }

        auto valid = [&]() -> bool {
            for (int i = 0; i < MX; i++) {
                if (cnt[i] > 0 && cnt[i] != i) {
                    return false;
                }
            }
            return true;
        };

        // 首先，单独处理中间位置
        string tmp = s.substr(0, m / 2);
        ranges::reverse(tmp);
        long long pal = stoll(s.substr(0, mid + 1) + tmp);
        if (m % 2 == 0) {
            // 不修改
            if (pal > num && valid()) {
                return pal;
            }
        } else {
            // 修改正中间
            cnt[s[mid] - '0'] -= 2;
            for (int j = s[mid] - '0'; j < MX; j++) {
                cnt[j]++;
                if (pal > num && valid()) {
                    return pal;
                }
                cnt[j]--;
                pal += (long long) pow(10, m / 2);
            }
        }

        // 下标 i 填 j，正中间填 mid_d（如果 m 是偶数则 mid_d 是 0）
        auto solve = [&](int i, int j, int mid_d) -> long long {
            // 中间 [i+1, m-2-i] 需要补满 0 < cnt[k] < k 的数字 k，然后左半剩余数位可以随便填
            int free = m / 2 - 1 - i; // 统计左半（不含正中间）可以随便填的数位个数
            int odd = 0;
            for (int k = 0; k < MX; k++) {
                int c = cnt[k];
                if (k < c) { // 不合法
                    free = -1;
                    break;
                }
                if (c > 0) {
                    odd += k % 2;
                    free -= (k - c) / 2;
                }
            }
            if (free < 0 || odd > m % 2) {
                return -1;
            }

            // 对于可以随便填的数位，计算字典序最小的填法
            vector<int> a;
            for (int k = 2; k < MX; k += 2) {
                if (cnt[k] == 0) {
                    a.push_back(k / 2); // 左半需要填 k/2 个数
                }
            }
            auto [missing, ok] = zeroOneKnapsack(a, free);
            if (!ok) {
                return -1;
            }

            for (int v : missing) {
                cnt[v * 2] = -v * 2; // 用负数表示可以随便填的数
            }

            string t = s.substr(0, i + 1);
            t[i] = '0' + j;

            for (int k = 0; k < MX; k++) {
                int c = cnt[k];
                if (c > 0) {
                    c = k - c;
                } else {
                    c = -c;
                    cnt[k] = 0; // 还原
                }
                for (int i = 0; i < c / 2; i++) {
                    t.push_back('0' + k); // 只考虑左半
                }
            }

            string right = t;
            ranges::reverse(right);
            if (mid_d > 0) {
                t.push_back('0' + mid_d);
            }
            t += right;

            return stoll(t);
        };

        // 从右往左尝试
        for (int i = m / 2 - 1; i >= 0; i--) {
            cnt[s[i] - '0'] -= 2; // 撤销

            // 增大 s[i] 为 j
            for (int j = s[i] - '0' + 1; j < MX; j++) {
                cnt[j] += 2;
                if (m % 2 == 0) {
                    long long ans = solve(i, j, 0);
                    if (ans != -1) {
                        return ans;
                    }
                } else {
                    // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                    long long ans = LLONG_MAX;
                    // 枚举正中间填 d
                    for (int d = 1; d < MX; d += 2) {
                        cnt[d]++;
                        long long res = solve(i, j, d);
                        if (res != -1) {
                            // 2. ans 是滚动维护的历史最小值。新候选 res 不能改进时保留原值。
                            ans = min(ans, res);
                        }
                        cnt[d]--;
                    }
                    if (ans != LLONG_MAX) {
                        return ans;
                    }
                }
                cnt[j] -= 2;
            }
        }

        // 没找到，返回长为 m+1 的最小回文数
        return specialPalindrome(pow(10, m));
    }
};
}

using Solution = method1::Solution;
