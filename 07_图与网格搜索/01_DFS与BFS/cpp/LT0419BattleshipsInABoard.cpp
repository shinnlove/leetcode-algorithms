// LeetCode 419 · 棋盘上的战舰 / Battleships in a Board · Medium
// 配套笔记  ../LT_0419_图与网格搜索_棋盘上的战舰.md
// 手算样例 1（参数列表 → 参考结果）  [[["X",".",".","X"],[".",".",".","X"],[".",".",".","X"]]] → 2
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #553
// https://leetcode.cn/problems/battleships-in-a-board/
// 直接遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0419.Battleships%20in%20a%20Board/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 直接遍历
// 战舰横放或竖放且彼此不相邻。深度优先搜索可以染色整艘舰，但会改图或占用额外标记。题目进阶要求一次遍历、常数空间。 每艘舰有唯一的「左上角」：该 $X$ 的上方与左方都不是 $X$。统计这样的格子即可。 不相邻保证一艘舰只有一个左上角，不会漏计或重计。 我们可以遍历矩阵，找到每个战舰的左上角，即当前位置为 `X` 且上方和左方都不是 `X` 的位置，将答案加一。 遍历结束后，返回答案即可。
// 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是矩阵的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0419.Battleships%20in%20a%20Board/README.md
namespace method1 {
class Solution {
public:
    int countBattleships(vector<vector<char>>& board) {
        int m = board.size(), n = board[0].size();
        int ans = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (board[i][j] == '.') {
                    continue;
                }
                if (i > 0 && board[i - 1][j] == 'X') {
                    continue;
                }
                if (j > 0 && board[i][j - 1] == 'X') {
                    continue;
                }
                ++ans;
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
