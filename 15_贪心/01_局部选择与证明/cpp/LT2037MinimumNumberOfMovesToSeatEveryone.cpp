// LeetCode 2037 · 使每位学生都有座位的最少移动次数 / Minimum Number of Moves to Seat Everyone · Easy
// 配套笔记  ../LT_2037_贪心_使每位学生都有座位的最少移动次数.md
// 手算样例 1（参数列表 → 参考结果）  [[3,1,5],[2,7,4]] → 4
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1305
// https://leetcode.cn/problems/minimum-number-of-moves-to-seat-everyone/
// 排序、计数 Sort、计数 Sort (优化)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2037.Minimum%20Number%20of%20Moves%20to%20Seat%20Everyone/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-moves-to-seat-everyone.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序
// 座位与学生一一匹配，总移动为对应位置差的绝对值和。交叉匹配不会更优：排序后第 $i$ 小座位配第 $i$ 小学生。 $n ≤ 100$，排序后对应相减求和即可。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 seats 和 students 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2037.Minimum%20Number%20of%20Moves%20to%20Seat%20Everyone/README.md
namespace method1 {
class Solution {
public:
    int minMovesToSeat(vector<int>& seats, vector<int>& students) {
        // 直接重排 seats 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(seats.begin(), seats.end());
        sort(students.begin(), students.end());
        int ans = 0;
        for (int i = 0; i < seats.size(); ++i) {
            ans += abs(seats[i] - students[i]);
        }
        return ans;
    }
};
}

// 解法 2 · 计数 Sort
// When the range of positions is bounded, counting sort can be faster than comparison-based sorting. We create frequency arrays for both seats and students, then simulate the sorted pairing by walking through positions from smallest to largest. Two pointers traverse the count arrays, finding the next available seat and next waiting student. Each match contributes its distance to the `res`.
// 时间: O(n + m1 + m2) 空间: O(m1 + m2)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-moves-to-seat-everyone.md
namespace method2 {
class Solution {
public:
    int minMovesToSeat(vector<int>& seats, vector<int>& students) {
        int max_index = 0;
        // 1. max_index 是滚动维护的历史最大值。新候选 s 不能改进时保留原值。
        for (int s : seats) max_index = max(max_index, s);
        for (int s : students) max_index = max(max_index, s);
        max_index++;

        vector<int> count_seats(max_index, 0);
        vector<int> count_students(max_index, 0);

        for (int seat : seats) count_seats[seat]++;
        for (int student : students) count_students[student]++;

        int i = 0, j = 0, res = 0, remain = seats.size();
        while (remain > 0) {
            if (count_seats[i] == 0) {
                i++;
                continue;
            }
            if (count_students[j] == 0) {
                j++;
                continue;
            }
            // 2. 本轮对 res 的贡献是 abs(i - j)。手推时保留累加前后的两个值，检查是否多算了一次。
            res += abs(i - j);
            count_seats[i]--;
            // 3. count_students 以 j 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
            count_students[j]--;
            remain--;
        }
        return res;
    }
};
}

// 解法 3 · 计数 Sort (优化)
// When multiple students are at the same position or multiple seats are at the same position, we can batch process them. Instead of matching one pair at a time, we match `min(count_seats[i], count_students[j])` pairs at once, multiplying the distance by the batch `size`. This optimization reduces iterations when there are many duplicates, though the asymptotic complexity remains the same.
// 时间: O(n + m1 + m2) 空间: O(m1 + m2)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-moves-to-seat-everyone.md
namespace method3 {
class Solution {
public:
    int minMovesToSeat(vector<int>& seats, vector<int>& students) {
        int maxSeat = *max_element(seats.begin(), seats.end());
        int maxStudent = *max_element(students.begin(), students.end());

        vector<int> count_seats(maxSeat + 1, 0);
        vector<int> count_students(maxStudent + 1, 0);

        for (int s : seats) count_seats[s]++;
        for (int s : students) count_students[s]++;

        int remain = seats.size(), i = 0, j = 0, res = 0;
        // 边界自测  令 remain 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
        while (remain > 0) {
            if (count_seats[i] == 0) {
                i++;
                continue;
            }
            if (count_students[j] == 0) {
                j++;
                continue;
            }
            int tmp = min(count_seats[i], count_students[j]);
            res += abs(i - j) * tmp;
            count_seats[i] -= tmp;
            count_students[j] -= tmp;
            remain -= tmp;
        }
        return res;
    }
};
}

using Solution = method1::Solution;
