// LeetCode 2029 · 石子游戏 IX / Stone Game IX · Medium
// 配套笔记  ../LT_2029_贪心_石子游戏_IX.md
// 手算样例 1（参数列表 → 参考结果）  [[2,1]] → true
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1342
// https://leetcode.cn/problems/stone-game-ix/
// 贪心 + 分情况讨论、哈希计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2029.Stone%20Game%20IX/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2029.%20Stone%20Game%20IX
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 分情况讨论
// 胜负只与价值和模 $3$ 有关， $n ≤ 10^5$ 不能模拟到取完。余 $0$ 不改变当前模，可穿插使用；先手第一枚不能取 $0$。 先手选 $1$ 后，最优序列为 $1,1,2,1,2,\ldots$（对称地从 $2$ 开始）。把余 $0$ 的个数计入回合长度后，若总回合为奇数且两种非零余数尚未耗尽成平局，则先手胜。 对 $cnt$ 与对调后的 $(cnt[0],cnt[2],cnt[1])$ 各判定一次，存在一种开局即可。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 stones 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2029.Stone%20Game%20IX/README.md
namespace method1 {
class Solution {
public:
    bool stoneGameIX(vector<int>& stones) {
        vector<int> c1(3);
        for (int x : stones) {
            // 1. c1 以 x % 3 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++c1[x % 3];
        }
        vector<int> c2 = {c1[0], c1[2], c1[1]};
        auto check = [](auto& cnt) -> bool {
            if (--cnt[1] < 0) {
                return false;
            }
            int r = 1 + min(cnt[1], cnt[2]) * 2 + cnt[0];
            if (cnt[1] > cnt[2]) {
                // 2. cnt 以 1 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                --cnt[1];
                ++r;
            }
            return r % 2 && cnt[1] != cnt[2];
        };
        return check(c1) || check(c2);
    }
};
}

// 解法 2 · 哈希计数
// 时间 O(n)，空间 O(3) = O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2029.%20Stone%20Game%20IX
namespace method2 {
class Solution {
 public:
  bool stoneGameIX(vector<int>& stones) {
    vector<int> count(3);

    for (const int stone : stones)
      // count 以 stone % 3 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
      ++count[stone % 3];

    if (count[0] % 2 == 0)
      return min(count[1], count[2]) > 0;
    return abs(count[1] - count[2]) > 2;
  }
};
}

// 解法 3 · 计算最大回合数
// 本文介绍两种方法。 - 方法一思维量小，但代码比方法二略多。 - 方法二虽然讨论了大量情况，但得到了简洁的结论，代码也很短。 设已移除的元素之和为 $S$。根据题意，如果当前玩家操作后 $S\bmod 3 = 0$，那么当前玩家输掉游戏。由于我们只关心 $S\bmod 3$ 的值，所以 $S$ 增加 $4$ 还是增加 $1$，在模 $3$ 意义下是一样的。一般地，$stones[i]$ 是 $x$ 还是 $x\bmod 3$，没有区别。 于是问题得到简化。想一想，在 $stones$ 只包含 $0,1,2$ 的情况下，两人的策略是什么样的？ 第一回合 Alice 不能移除 $0$，否则直接输掉游戏。因此第一回合 Alice 只能移除 $1$ 或者 $2$。我们可以枚举这两种情况，如果其中一种可以让 Alice 获胜就返回 $true$，否则返回 $false$。 先思考 $stones$ 没有 $0$ 的情况。
// 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/261/c/2029.md
namespace method3 {
class Solution {
private:
    bool check(int n, int cnt[3]) {
        if (cnt[1] == 0) {
            return false;
        }
        // 1. cnt 以 1 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
        cnt[1]--;
        // 第一回合 Alice 移除 1，后面两人交替移除 1 和 2，中途可以插入 cnt[0] 个 0
        int rounds = 1 + min(cnt[1], cnt[2]) * 2 + cnt[0];
        if (cnt[1] > cnt[2]) { // 可以再移除一个 1
            rounds++;
        }
        return rounds < n && rounds % 2 > 0;
    }

public:
    bool stoneGameIX(vector<int>& stones) {
        int cnt[3]{};
        for (int x : stones) {
            // 2. cnt 以 x % 3 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[x % 3]++;
        }

        int n = stones.size();
        // 小技巧：交换 cnt[1] 和 cnt[2] 再调用 check，相当于 Alice 第一回合移除了 2
        int cnt2[3] = {cnt[0], cnt[2], cnt[1]};
        return check(n, cnt) || check(n, cnt2);
    }
};
}

using Solution = method1::Solution;
