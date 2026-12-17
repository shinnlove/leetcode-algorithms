package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;
import java.util.Set;
import java.util.HashSet;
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
 * LeetCode 1386 · 安排电影院座位 / Cinema Seat Allocation · Medium
 * 配套笔记  ../LT_1386_贪心_安排电影院座位.md
 * 手算样例 1（参数列表 → 参考结果）  [3,[[1,2],[1,3],[1,8],[2,6],[3,1],[3,10]]] → 4
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #705
 * https://leetcode.cn/problems/cinema-seat-allocation/
 * 哈希表 + 状态压缩
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1386.Cinema%20Seat%20Allocation/README.md
 */
public class LT1386CinemaSeatAllocation {
    public int maxNumberOfFamilies(int n, int[][] reservedSeats) {
        return new Method1.Solution().maxNumberOfFamilies(n, reservedSeats);
    }

    /**
     * 解法 1 · 哈希表 + 状态压缩
     * 每行 $10$ 座，家庭占连续 $4$ 座（ $2$– $5$、 $4$– $7$、 $6$– $9$）， $n$ 可达 $10^9$ 但不能扫空行。无预约的行可坐两家，先计入 $2(n-|d|)$。有预约的行把座位压成十位掩码，依次尝试三个四座窗口，能放下就占上并加一，避免同一座位分给两家。 我们用哈希表 $d$ 来存储所有已经被预约的座位，其中键为行号，值为该行上已经被预约的座位的状态，即一个二进制数，第 $j$ 位为 $1$ 表示第 $j$ 个座位已经被预约，为 $0$ 表示第 $j$ 个座位尚未被预约。 我们遍历 $reservedSeats$，对于每个座位 $(i, j)$，将第 $j$ 个座位（对应低位的第 $10-j$ 位）的状态加入到 $d[i]$ 中即可。 对于没有出现在哈希表 $d$ 中的行，我们可以任意安排 $2$ 个家庭，因此，初始答案为 $(n - len(d)) × 2$。
     * 时间复杂度 O(m)，空间复杂度 O(m)。其中 m 是 reservedSeats 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1386.Cinema%20Seat%20Allocation/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxNumberOfFamilies(int n, int[][] reservedSeats) {
                // 每行 10 座，家庭占连续 4 座（ 2– 5、 4– 7、 6– 9）， n 可达 10^9 但不能扫空行。无预约的行可坐两家，先计入 2(n-|d|)。有预约的行把座位压成十位掩码，依次尝试三个四座窗口，能放下就占上并加一，避免同一座位分给两家。
                Map<Integer, Integer> d = new HashMap<>();
                for (int[] e : reservedSeats) {
                    int i = e[0], j = e[1];
                    d.merge(i, 1 << (10 - j), (x, y) -> x | y);
                }
                int[] masks = {0b0111100000, 0b0000011110, 0b0001111000};
                int ans = (n - d.size()) * 2;
                for (int x : d.values()) {
                    for (int mask : masks) {
                        if ((x & mask) == 0) {
                            x |= mask;
                            ++ans;
                        }
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 哈希表
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1301_1400/s1386_cinema_seat_allocation/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int maxNumberOfFamilies(int n, int[][] reservedSeats) {
                Map<Integer, int[]> occupiedFamilySeats = new HashMap<>();
                for (int[] reservedSeat : reservedSeats) {
                    // 样例 1 中，观察本行执行后 row 的变化（节选）  1 → 1 → 1 → 2。
                    int row = reservedSeat[0];
                    int col = reservedSeat[1];
                    if (col == 1 || col == 10) {
                        continue;
                    }
                    int[] rowFamilySeats = occupiedFamilySeats.getOrDefault(row, new int[3]);
                    if (col == 2 || col == 3) {
                        // mark left family seating as occupied
                        rowFamilySeats[0] = 1;
                        occupiedFamilySeats.put(row, rowFamilySeats);
                    }
                    if (col == 8 || col == 9) {
                        // mark right family seating as occupied
                        rowFamilySeats[2] = 1;
                        occupiedFamilySeats.put(row, rowFamilySeats);
                    }
                    if (col == 4 || col == 5) {
                        // mark left family seating as occupied
                        rowFamilySeats[0] = 1;
                        // mark min family seating as occupied
                        rowFamilySeats[1] = 1;
                        occupiedFamilySeats.put(row, rowFamilySeats);
                    }
                    if (col == 6 || col == 7) {
                        // mark min family seating as occupied
                        rowFamilySeats[1] = 1;
                        // mark right family seating as occupied
                        rowFamilySeats[2] = 1;
                        occupiedFamilySeats.put(row, rowFamilySeats);
                    }
                }
                // max number of family seats per row is 2, so we start that minus the rows for which we
                // have reservations
                int count = n * 2 - 2 * occupiedFamilySeats.size();
                // for each row with reservations, count remaining family seatings
                for (int[] familySeats : occupiedFamilySeats.values()) {
                    if (familySeats[0] == 0) {
                        count++;
                    }
                    if (familySeats[2] == 0) {
                        count++;
                    }
                    if (familySeats[0] != 0 && familySeats[2] != 0 && familySeats[1] == 0) {
                        count++;
                    }
                }
                return count;
            }
        }
    }

    /**
     * 解法 3 · 哈希表、哈希集合
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1386.java
     */
    public static class Method3 {
        public static class Solution {
        public int maxNumberOfFamilies(int n, int[][] reservedSeats) {
            Map<Integer, Set<Integer>> map = new HashMap<>();
            for (int[] seat : reservedSeats) {
                if (!map.containsKey(seat[0])) {
                    // 1. 样例 1 中，观察本行执行后 map 的变化（节选）  {1:[]} → {1:[2,3,8],2:[]} → {1:[2,3,8],2:[6],3:[]}。
                    map.put(seat[0], new HashSet<>());
                }
                map.get(seat[0]).add(seat[1]);
            }
            int count = (n - map.size()) * 2;
            for (int key : map.keySet()) {
                Set<Integer> reservedOnes = map.get(key);
                if (reservedOnes.size() > 6) {
                    continue;
                }
                if (!reservedOnes.contains(2)
                        && !reservedOnes.contains(3)
                        && !reservedOnes.contains(4)
                        && !reservedOnes.contains(5)
                        && !reservedOnes.contains(6)
                        && !reservedOnes.contains(7)
                        && !reservedOnes.contains(8)
                        && !reservedOnes.contains(9)) {
                    // 2. 本轮对 count 的贡献是 2。手推时保留累加前后的两个值，检查是否多算了一次。
                    count += 2;
                } else if (!reservedOnes.contains(4)
                        && !reservedOnes.contains(5)
                        && !reservedOnes.contains(6)
                        && !reservedOnes.contains(7)) {
                    count++;
                } else if (!reservedOnes.contains(2)
                        && !reservedOnes.contains(3)
                        && !reservedOnes.contains(4)
                        && !reservedOnes.contains(5)) {
                    count++;
                } else if (!reservedOnes.contains(6)
                        && !reservedOnes.contains(7)
                        && !reservedOnes.contains(8)
                        && !reservedOnes.contains(9)) {
                    count++;
                }
            }
            return count;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1386, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1386,\"name\":\"maxNumberOfFamilies\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,[[1,2],[1,3],[1,8],[2,6],[3,1],[3,10]]],\"expected\":4},{\"inputs\":[2,[[2,1],[1,8],[2,6]]],\"expected\":2},{\"inputs\":[4,[[4,3],[1,4],[4,6],[1,7]]],\"expected\":4}]}";
}
