// LeetCode 1275 · 找出井字棋的获胜者 / Find Winner on a Tic Tac Toe Game · Easy
// 配套笔记  ../LT_1275_矩阵与模拟_找出井字棋的获胜者.md
// 手算样例 1（参数列表 → 参考结果）  [[[0,0],[2,0],[1,1],[2,1],[2,2]]] → "A"
// 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
// 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #917
// https://leetcode.cn/problems/find-winner-on-a-tic-tac-toe-game/
// 判断最后一个落棋的人能否获胜
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1275.Find%20Winner%20on%20a%20Tic%20Tac%20Toe%20Game/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 判断最后一个落棋的人能否获胜
// $moves$ 合法且某人获胜后不会再下，故只需检查最后落子方是否已连成三。从后向前隔步取该方棋子，累计行、列、对角次数，达到 $3$ 即胜。否则满 $9$ 步为平局，未满则未结束。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为 moves 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1275.Find%20Winner%20on%20a%20Tic%20Tac%20Toe%20Game/README.md
namespace method1 {
class Solution {
public:
    string tictactoe(vector<vector<int>>& moves) {
        int n = moves.size();
        int cnt[8]{};
        for (int k = n - 1; k >= 0; k -= 2) {
            int i = moves[k][0], j = moves[k][1];
            cnt[i]++;
            cnt[j + 3]++;
            if (i == j) {
                cnt[6]++;
            }
            if (i + j == 2) {
                cnt[7]++;
            }
            if (cnt[i] == 3 || cnt[j + 3] == 3 || cnt[6] == 3 || cnt[7] == 3) {
                return k % 2 == 0 ? "A" : "B";
            }
        }
        return n == 9 ? "Draw" : "Pending";
    }
};
}

// 解法 2 · 位运算
// 时间 O(1)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-winner-on-a-tic-tac-toe-game.cpp
namespace method2 {
// Time:  O(1)
// Space: O(1)

class Solution {
public:
    string tictactoe(vector<vector<int>>& moves) {
        vector<vector<int>> row(2, vector<int>(3));
        vector<vector<int>> col(2, vector<int>(3));
        vector<int> diag(2), anti_diag(2);
        int p = 0;
        for (const auto& move : moves) {
            int r = move[0], c = move[1];
            ++row[p][r];
            ++col[p][c];
            diag[p] += (r == c);
            anti_diag[p] += (r + c == 2);
            vector<int> tmp = {row[p][r], col[p][c], diag[p], anti_diag[p]};
            if (find(tmp.cbegin(), tmp.cend(), 3) != tmp.cend()) {
                return string(1, "AB"[p]);
            }
            p ^= 1;
        }
        return  moves.size() == 9 ? "Draw" : "Pending";
    }
};
}

using Solution = method1::Solution;
