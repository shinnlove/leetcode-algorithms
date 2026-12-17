// LeetCode 1312 · 让字符串成为回文串的最少插入次数 / Minimum Insertion Steps to Make a String Palindrome · Hard
// 11_动态规划 / 03_子序列与字符串 · 全局 #1508
// https://leetcode.cn/problems/minimum-insertion-steps-to-make-a-string-palindrome/
// 记忆化搜索、动态规划（区间 DP）、题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1312.Minimum%20Insertion%20Steps%20to%20Make%20a%20String%20Palindrome/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 记忆化搜索
// 把 $s$ 变成回文的最少插入次数。枚举所有插入方案， $n ≤ 500$，状态空间过大。子问题由左右端点决定：若 $s[i]=s[j]$，只需处理开区间；否则在左侧或右侧插入一个与对端相同的字符，取两者较小者再加一。 区间互相重叠，同一 $(i,j)$ 会被反复问到。记忆化 $dfs(i,j)$ 后每个区间只算一次，复杂度 $O(n^2)$。
// 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1312.Minimum%20Insertion%20Steps%20to%20Make%20a%20String%20Palindrome/README.md
namespace method1 {
class Solution {
public:
    int minInsertions(string s) {
        int n = s.size();
        int f[n][n];
        memset(f, -1, sizeof(f));
        function<int(int, int)> dfs = [&](int i, int j) -> int {
            if (i >= j) {
                return 0;
            }
            if (f[i][j] != -1) {
                return f[i][j];
            }
            int ans = 1 << 30;
            if (s[i] == s[j]) {
                ans = dfs(i + 1, j - 1);
            } else {
                ans = min(dfs(i + 1, j), dfs(i, j - 1)) + 1;
            }
            return f[i][j] = ans;
        };
        return dfs(0, n - 1);
    }
};
}

// 解法 2 · 动态规划（区间 DP）
// 记忆化依赖递归栈与缓存。同一转移写成区间 DP 表 $f[i][j]$ 后，按 $i$ 从大到小、 $j$ 从小到大填表，即可保证 $f[i+1][j-1]$、 $f[i+1][j]$、 $f[i][j-1]$ 均已就绪，去掉递归。
// 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1312.Minimum%20Insertion%20Steps%20to%20Make%20a%20String%20Palindrome/README.md
namespace method2 {
class Solution {
public:
    int minInsertions(string s) {
        int n = s.size();
        int f[n][n];
        memset(f, 0, sizeof(f));
        for (int i = n - 2; i >= 0; --i) {
            for (int j = i + 1; j < n; ++j) {
                if (s[i] == s[j]) {
                    f[i][j] = f[i + 1][j - 1];
                } else {
                    f[i][j] = min(f[i + 1][j], f[i][j - 1]) + 1;
                }
            }
        }
        return f[0][n - 1];
    }
};
}

// 解法 3 · 状态递推
// 按端点下标填表只是一种合法顺序。改为枚举区间长度 $k$，再枚举左端 $i$（右端 $j=i+k-1$），较短区间先于较长区间计算，转移完全相同，实现上只需一层长度循环。
// 二维状态表各格只处理常数个转移。状态空间 n×m 时，时间与辅助空间 O(nm)，正方形状态表取 m=n。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1312.Minimum%20Insertion%20Steps%20to%20Make%20a%20String%20Palindrome/README.md
namespace method3 {
class Solution {
public:
    int minInsertions(string s) {
        int n = s.size();
        int f[n][n];
        memset(f, 0, sizeof(f));
        for (int k = 2; k <= n; ++k) {
            for (int i = 0; i + k - 1 < n; ++i) {
                int j = i + k - 1;
                if (s[i] == s[j]) {
                    f[i][j] = f[i + 1][j - 1];
                } else {
                    f[i][j] = min(f[i + 1][j], f[i][j - 1]) + 1;
                }
            }
        }
        return f[0][n - 1];
    }
};
}

using Solution = method1::Solution;
