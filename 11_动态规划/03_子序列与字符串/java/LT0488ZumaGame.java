package com.shinnlove.springall.algorithm.leetcode.dp_11.sequence;
import java.util.HashMap;
import java.util.Map;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 488 · 祖玛游戏 / Zuma Game · Hard
 * 配套笔记  ../LT_0488_动态规划_祖玛游戏.md
 * 手算样例 1（参数列表 → 参考结果）  ["WRRBBW","RB"] → -1
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #1448
 * https://leetcode.cn/problems/zuma-game/
 * DFS、记忆化、哈希集合
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/488.%20Zuma%20Game
 */
public class LT0488ZumaGame {
    public int findMinStep(String board, String hand) {
        return new Method1.Solution().findMinStep(board, hand);
    }

    /**
     * 解法 1 · DFS、记忆化、哈希集合
     * 时间 O(m^2n^2), 其中 m = ／board／ and n = ／hand／，空间 O(m^2n^2)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/488.%20Zuma%20Game
     */
    public static class Method1 {
        public static class Solution {
          public int findMinStep(String board, String hand) {
            Map<String, Integer> mem = new HashMap<>();
            final int ans = dfs(board + '#', hand, mem);
            return ans == Integer.MAX_VALUE ? -1 : ans;
          }

          private int dfs(String board, final String hand, Map<String, Integer> mem) {
            final String hashKey = board + '#' + hand;
            if (mem.containsKey(hashKey))
              return mem.get(hashKey);
            // 1. 样例 1 中，观察本行执行后 board 的变化（节选）  "WRRBBW#" → "RWRRBBW#" → "BRWRRBBW#" → "RBWRRBBW#"。
            board = deDup(board);
            if (board.equals("#"))
              return 0;

            Set<Character> boardSet = new HashSet<>();
            for (final char c : board.toCharArray())
              boardSet.add(c);

            StringBuilder sb = new StringBuilder();
            for (final char h : hand.toCharArray())
              if (boardSet.contains(h))
                sb.append(h);
            final String hs = sb.toString();
            if (sb.length() == 0) // infeasible
              return Integer.MAX_VALUE;

            // 2. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int ans = Integer.MAX_VALUE;

            for (int i = 0; i < board.length(); ++i)
              for (int j = 0; j < hs.length(); ++j) {
                // Place hs[j] in board[i].
                final String newHand = hs.substring(0, j) + hs.substring(j + 1);
                String newBoard = board.substring(0, i) + hs.charAt(j) + board.substring(i);
                final int res = dfs(newBoard, newHand, mem);
                if (res < Integer.MAX_VALUE)
                  // 3. ans 是滚动维护的历史最小值。新候选 1 + res 不能改进时保留原值。
                  ans = Math.min(ans, 1 + res);
              }

            mem.put(hashKey, ans);
            return ans;
          }

          private String deDup(String board) {
            int start = 0; // the start index of a color sequenece
            for (int i = 0; i < board.length(); ++i)
              if (board.charAt(i) != board.charAt(start)) {
                if (i - start >= 3)
                  return deDup(board.substring(0, start) + board.substring(i));
                start = i; // Meet a new sequence.
              }
            return board;
          }
        }
    }


    /**
     * 解法 2 · BFS与排序
     * 手中的球插入棋盘，三颗及以上同色消去，求最少步数清空。插入位置与颜色的组合很多，但棋盘与手球都短。 BFS：状态为当前棋盘与剩余手球。对每种手球、每个插入下标生成新串，用正则反复消去连续三段及以上。空棋盘时步数是已用球数。 手球按颜色去重再插入，避免同色球重复扩展。访问过的棋盘不再入队。需要继续消去是因为一次消除可能引发连锁。
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1)+K)。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键），K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0488.Zuma%20Game/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int findMinStep(String board, String hand) {
                final Zuma zuma = Zuma.create(board, hand);
                final HashSet<Long> visited = new HashSet<>();
                final ArrayList<Zuma> init = new ArrayList<>();

                visited.add(zuma.board());
                init.add(zuma);
                return bfs(init, 0, visited);
            }

            private int bfs(ArrayList<Zuma> curr, int k, HashSet<Long> visited) {
                if (curr.isEmpty()) {
                    return -1;
                }

                final ArrayList<Zuma> next = new ArrayList<>();

                for (Zuma zuma : curr) {
                    ArrayList<Zuma> neib = zuma.getNextLevel(k, visited);
                    if (neib == null) {
                        return k + 1;
                    }

                    next.addAll(neib);
                }
                return bfs(next, k + 1, visited);
            }
        }

        public static record Zuma(long board, long hand) {
            public static Zuma create(String boardStr, String handStr) {
                return new Zuma(Zuma.encode(boardStr, false), Zuma.encode(handStr, true));
            }

            public ArrayList<Zuma> getNextLevel(int depth, HashSet<Long> visited) {
                final ArrayList<Zuma> next = new ArrayList<>();
                final ArrayList<long[]> handList = this.buildHandList();
                final long[] boardList = new long[32];
                final int size = this.buildBoardList(boardList);

                for (long[] pair : handList) {
                    for (int i = 0; i < size; ++i) {
                        final long rawBoard = pruningCheck(boardList[i], pair[0], i * 3, depth);
                        if (rawBoard == -1) {
                            continue;
                        }

                        final long nextBoard = updateBoard(rawBoard);
                        if (nextBoard == 0) {
                            return null;
                        }

                        if (pair[1] == 0 || visited.contains(nextBoard)) {
                            continue;
                        }

                        visited.add(nextBoard);
                        next.add(new Zuma(nextBoard, pair[1]));
                    }
                }
                return next;
            }

            private long pruningCheck(long insBoard, long ball, int pos, int depth) {
                final long L = (insBoard >> (pos + 3)) & 0x7;
                final long R = (insBoard >> (pos - 3)) & 0x7;

                if (depth == 0 && (ball != R) && (L != R) || depth > 0 && (ball != R)) {
                    return -1;
                }
                return insBoard | (ball << pos);
            }

            private long updateBoard(long board) {
                long stack = 0;

                for (int i = 0; i < 64; i += 3) {
                    final long curr = (board >> i) & 0x7;
                    final long top = (stack) &0x7;

                    // pop (if possible)
                    if ((top > 0) && (curr != top) && (stack & 0x3F) == ((stack >> 3) & 0x3F)) {
                        stack >>= 9;
                        if ((stack & 0x7) == top) stack >>= 3;
                    }

                    if (curr == 0) {
                        // done
                        break;
                    }
                    // push and continue
                    stack = (stack << 3) | curr;
                }
                return stack;
            }

            private ArrayList<long[]> buildHandList() {
                final ArrayList<long[]> handList = new ArrayList<>();
                long prevBall = 0;
                long ballMask = 0;

                for (int i = 0; i < 16; i += 3) {
                    final long currBall = (this.hand >> i) & 0x7;
                    if (currBall == 0) {
                        break;
                    }

                    if (currBall != prevBall) {
                        prevBall = currBall;
                        handList.add(
                            new long[] {currBall, ((this.hand >> 3) & ~ballMask) | (this.hand & ballMask)});
                    }
                    ballMask = (ballMask << 3) | 0x7;
                }
                return handList;
            }

            private int buildBoardList(long[] buffer) {
                int ptr = 0;
                long ballMask = 0x7;
                long insBoard = this.board << 3;
                buffer[ptr++] = insBoard;

                while (true) {
                    final long currBall = this.board & ballMask;
                    if (currBall == 0) {
                        break;
                    }

                    ballMask <<= 3;
                    insBoard = (insBoard | currBall) & ~ballMask;
                    buffer[ptr++] = insBoard;
                }
                return ptr;
            }

            private static long encode(String stateStr, boolean sortFlag) {
                final char[] stateChars = stateStr.toCharArray();
                if (sortFlag) {
                    // 1. 直接重排 stateChars 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                    Arrays.sort(stateChars);
                }

                long stateBits = 0;
                for (char ch : stateChars) {
                    // 2. 样例 1 中，观察本行执行后 stateBits 的变化（节选）  4 → 33 → 265 → 2123。
                    stateBits = (stateBits << 3) | Zuma.encode(ch);
                }
                return stateBits;
            }

            private static long encode(char ch) {
                return switch (ch) {
                    case 'R' -> 0x1;
                    case 'G' -> 0x2;
                    case 'B' -> 0x3;
                    case 'W' -> 0x4;
                    case 'Y' -> 0x5;
                    case ' ' -> 0x0;
                    default  ->
                        throw new IllegalArgumentException("Invalid char: " + ch);
                };
            }
        }
    }

    /**
     * 解法 3 · 动态规划、哈希表、递归
     * 以 dfs(board, hand) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0401_0500/s0488_zuma_game/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int findMinStep(String board, String hand) {
                return dfs(board, hand);
            }

            private int dfs(String board, String hand) {
                return findMinStepDp(board, hand, new HashMap<>());
            }

            private int findMinStepDp(String board, String hand, Map<String, Map<String, Integer>> dp) {
                if (board.isEmpty()) {
                    return 0;
                }
                if (hand.isEmpty()) {
                    return -1;
                }
                if (dp.get(board) != null && dp.get(board).get(hand) != null) {
                    return dp.get(board).get(hand);
                }
                int min = -1;
                for (int i = 0; i <= board.length(); i++) {
                    for (int j = 0; j < hand.length(); j++) {
                        if ((j == 0 || hand.charAt(j) != hand.charAt(j - 1))
                                && (i == 0 || board.charAt(i - 1) != hand.charAt(j))
                                && ((i < board.length() && board.charAt(i) == hand.charAt(j))
                                        || (i > 0
                                                && i < board.length()
                                                && board.charAt(i - 1) == board.charAt(i)
                                                && board.charAt(i) != hand.charAt(j)))) {

                            StringBuilder newS = new StringBuilder(board);
                            newS.insert(i, hand.charAt(j));
                            int sR =
                                    findMinStepDp(
                                            removeRepeated(newS.toString()),
                                            hand.substring(0, j) + hand.substring(j + 1, hand.length()),
                                            dp);
                            if (sR != -1) {
                                min = min == -1 ? sR + 1 : Integer.min(min, sR + 1);
                            }
                        }
                    }
                }
                dp.putIfAbsent(board, new HashMap<>());
                dp.get(board).put(hand, min);
                return min;
            }

            private String removeRepeated(String original) {
                int count = 1;
                int i = 1;
                while (i < original.length()) {
                    if (original.charAt(i) == original.charAt(i - 1)) {
                        // 样例 1 中，观察本行执行后 count 的变化（节选）  2 → 3 → 2 → 2。
                        count++;
                        i++;
                    } else {
                        if (count >= 3) {
                            return removeRepeated(
                                    original.substring(0, i - count)
                                            + original.substring(i, original.length()));
                        } else {
                            count = 1;
                            i++;
                        }
                    }
                }
                if (count >= 3) {
                    return removeRepeated(original.substring(0, original.length() - count));
                } else {
                    return original;
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(488, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":488,\"name\":\"findMinStep\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"WRRBBW\",\"RB\"],\"expected\":-1},{\"inputs\":[\"WWRRBBWW\",\"WRBRW\"],\"expected\":2},{\"inputs\":[\"G\",\"GGGGG\"],\"expected\":2},{\"inputs\":[\"RBYYBBRRB\",\"YRBGB\"],\"expected\":3}]}";
}
