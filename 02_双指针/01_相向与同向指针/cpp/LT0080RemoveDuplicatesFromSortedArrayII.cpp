// LeetCode 80 · 删除有序数组中的重复项 II / Remove Duplicates from Sorted Array II · Medium
// 配套笔记  ../LT_0080_双指针_删除有序数组中的重复项_II.md
// 把保留上限改为两次，用写指针前两位判断。
// 手算样例 1（参数列表 → 参考结果）  [[1,1,1,2,2,3]] → 5
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #117
// https://leetcode.cn/problems/remove-duplicates-from-sorted-array-ii/
// 一次遍历、哈希表、双指针
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0080.Remove%20Duplicates%20from%20Sorted%20Array%20II/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-duplicates-from-sorted-array-ii.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 一次遍历
// 另开数组、每个值最多抄写两次可以完成，但题目要求原地修改且额外空间为 $O(1)$。 $n ≤ 3 × 10^4$，应当一趟完成。 由于数组有序，相同值必然相邻。问题 26 保留一次，本题保留至多两次。用 $k$ 表示已保留前缀的长度：当前值 $x$ 可以写入，当且仅当已保留不足两个，或它与倒数第二个保留值不同——否则即为第三次出现。写入 $nums[k]$ 后令 $k$ 加一，扫完返回 $k$。 我们用一个变量 $k$ 记录当前已经处理好的数组的长度，初始时 $k=0$，表示空数组。 然后我们从左到右遍历数组，对于遍历到的每个元素 $x$，如果 $k \lt 2$ 或者 $x \neq nums[k-2]$，我们就将 $x$ 放到 $nums[k]$ 的位置，然后 $k$ 自增 $1$。否则， $x$ 与 $nums[k-2]$ 相同，我们直接跳过这个元素。继续遍历，直到遍历完整个数组。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0080.Remove%20Duplicates%20from%20Sorted%20Array%20II/README.md
namespace method1 {
class Solution {
public:
    int removeDuplicates(vector<int>& nums) {
        int k = 0;
        for (int x : nums) {
            if (k < 2 || x != nums[k - 2]) {
                nums[k++] = x;
            }
        }
        return k;
    }
};
}

// 解法 2 · 哈希表
// We count occurrences of each element using a hash map while preserving order. Then we reconstruct the array, writing each element at most twice. This uses extra space but separates the counting logic from the placement logic.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-duplicates-from-sorted-array-ii.md
namespace method2 {
class Solution {
public:
    int removeDuplicates(vector<int>& nums) {
        unordered_map<int, int> count;
        vector<int> arr;
        for (int& num : nums) {
            // count 以 num 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            count[num]++;
            if (count[num] == 1) {
                arr.push_back(num);
            }
        }

        int i = 0;
        for (auto& num : arr) {
            int& cnt = count[num];
            nums[i++] = num;
            cnt--;
            if (cnt >= 1) {
                nums[i++] = num;
                cnt--;
            }
        }
        return i;
    }
};
}

// 解法 3 · 双指针
// We process groups of consecutive duplicates together. For each group, we write at most two copies to the result portion of the array. The left pointer tracks where to write, and the right pointer scans through the array finding groups.
// 时间: O(n) 空间: O(1) extra space.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-duplicates-from-sorted-array-ii.md
namespace method3 {
class Solution {
public:
    int removeDuplicates(vector<int>& nums) {
        int l = 0, r = 0;

        // 边界自测  令 r 恰好等于 nums.size()，不会进入循环体。若改变比较符号，最小反例是什么？
        while (r < nums.size()) {
            int count = 1;
            while (r + 1 < nums.size() && nums[r] == nums[r + 1]) {
                r++;
                count++;
            }

            for (int i = 0; i < min(2, count); i++) {
                nums[l] = nums[r];
                l++;
            }
            r++;
        }

        return l;
    }
};
}

using Solution = method1::Solution;
