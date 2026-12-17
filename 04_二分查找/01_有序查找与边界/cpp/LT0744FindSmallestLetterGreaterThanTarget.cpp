// LeetCode 744 · 寻找比目标字母大的最小字母 / Find Smallest Letter Greater Than Target · Easy
// 配套笔记  ../LT_0744_二分查找_寻找比目标字母大的最小字母.md
// 手算样例 1（参数列表 → 参考结果）  [["c","f","j"],"a"] → "c"
// 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
// 04_二分查找 / 01_有序查找与边界 · 全局 #640
// https://leetcode.cn/problems/find-smallest-letter-greater-than-target/
// 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0744.Find%20Smallest%20Letter%20Greater%20Than%20Target/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找
// 在非递减的字母数组中找严格大于 $target$ 的最小字符，并环形回到开头。 $n≤ 10^4$，有序故可二分。 这是上界查找：第一个大于目标的位置。若该位置等于 $n$，则应取 $letters[0]$，对下标取模即可。 对码值做 $bisect\_right$，返回 $letters[i\bmod n]$。时间 $O(log n)$。 由于 $letters$ 是按照非递减顺序排序的，所以我们可以使用二分查找来找到大于 $target$ 的最小字符。 我们定义二分查找的左边界 $l = 0$，右边界 $r = n$。对于每一次二分查找，我们计算中间位置 $mid = (l + r) / 2$，如果 $letters[mid] > target$，则说明我们需要在左半部分继续查找，即 $r = mid$；否则我们需要在右半部分继续查找，即 $l = mid + 1$。 最后我们返回 $letters[l \bmod n]$ 即可。
// 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是 letters 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0744.Find%20Smallest%20Letter%20Greater%20Than%20Target/README.md
namespace method1 {
class Solution {
public:
    char nextGreatestLetter(vector<char>& letters, char target) {
        // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
        int i = upper_bound(letters.begin(), letters.end(), target) - letters.begin();
        return letters[i % letters.size()];
    }
};
}

using Solution = method1::Solution;
