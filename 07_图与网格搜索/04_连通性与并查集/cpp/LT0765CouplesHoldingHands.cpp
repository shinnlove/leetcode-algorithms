// LeetCode 765 · 情侣牵手 / Couples Holding Hands · Hard
// 配套笔记  ../LT_0765_图与网格搜索_情侣牵手.md
// 手算样例 1（参数列表 → 参考结果）  [[0,2,1,3]] → 1
// 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
// 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1319
// https://leetcode.cn/problems/couples-holding-hands/
// 并查集
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0765.Couples%20Holding%20Hands/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 并查集
// 情侣两两相邻入座，求最少交换。 $n$ 对情侣，模拟交换可行，但交换次数等于「错坐」连通块的结构。 把一对座位上的两个人映射成情侣编号后，若两对坐在一起则这两对进入同一置换。大小为 $y$ 的环需要 $y-1$ 次交换。 并查集合并每对座位上的情侣编号，答案为对数减去连通块数。
// 时间复杂度 O(n α(n))，空间复杂度 O(n)。其中 α(n) 为阿克曼函数的反函数，可以认为是一个很小的常数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0765.Couples%20Holding%20Hands/README.md
namespace method1 {
class Solution {
public:
    int minSwapsCouples(vector<int>& row) {
        int n = row.size() / 2;
        int p[n];
        iota(p, p + n, 0);
        function<int(int)> find = [&](int x) -> int {
            if (p[x] != x) {
                // 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                p[x] = find(p[x]);
            }
            return p[x];
        };
        for (int i = 0; i < n << 1; i += 2) {
            int a = row[i] >> 1, b = row[i + 1] >> 1;
            p[find(a)] = find(b);
        }
        int ans = n;
        for (int i = 0; i < n; ++i) {
            ans -= i == find(i);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
