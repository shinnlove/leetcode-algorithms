// LeetCode 556 · 下一个更大元素 III / Next Greater Element III · Medium
// 02_双指针 / 01_相向与同向指针 · 全局 #443
// https://leetcode.cn/problems/next-greater-element-iii/
// 双指针
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0556.Next%20Greater%20Element%20III/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双指针
// 要找比 $n$ 大的最小整数，且所用数字是 $n$ 的一个排列。下一个排列算法正好做这件事。 从右找第一个下降位置 $i$（ $cs[i] < cs[i+1]$），再从右找刚好比 $cs[i]$ 大的 $j$，交换后把 $i$ 右侧反转成升序。若不存在下降位置则已是最大排列，返回 $-1$。结果超出 $32$ 位整数也返回 $-1$。 从右找到首次上升位置，与右侧最小更大数字交换，然后反转后缀取得最小尾部。没有上升位置则不存在更大排列；结果超过 int 最大值也返回负一。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
// 时间 O(d)，辅助空间 O(d)，d 为十进制位数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0556.Next%20Greater%20Element%20III/README.md
namespace method1 {
class Solution {
public:
    int nextGreaterElement(int n) {
        string s = to_string(n);
        n = s.size();
        int i = n - 2, j = n - 1;
        for (; i >= 0 && s[i] >= s[i + 1]; --i)
            ;
        if (i < 0) return -1;
        for (; s[i] >= s[j]; --j)
            ;
        swap(s[i], s[j]);
        reverse(s.begin() + i + 1, s.end());
        long ans = stol(s);
        return ans > INT_MAX ? -1 : ans;
    }
};
}

// 解法 2 · 有穷排列枚举实现
// 代码使用有穷排列枚举。与首解相比，省去反转顺序。 完整实现位于本题的 C++ 文件。返回处 `return ans > INT_MAX || ans <= n ? -1 : ans` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/556.%20Next%20Greater%20Element%20III
namespace method2 {
class Solution {
 public:
  int nextGreaterElement(int n) {
    string s = to_string(n);
    ranges::next_permutation(s);
    const long ans = stol(s);
    return ans > INT_MAX || ans <= n ? -1 : ans;
  }
};
}

// 解法 3 · 递归调用实现
// 代码使用递归调用。 完整实现位于本题的 C++ 文件。返回处 `return is_greater` 给出了这一版最终取值的位置。
// 时间 O(logn) = O(1)，空间 O(logn) = O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/next-greater-element-iii.cpp
namespace method3 {
// Time:  O(logn) = O(1)
// Space: O(logn) = O(1)

class Solution {
public:
    int nextGreaterElement(int n) {
        auto digits = to_string(n);
        nextPermutation(begin(digits), end(digits));  // self-implemented next_permutattion()
        auto result = stoll(digits);
        return (result > numeric_limits<int>::max() || result <= n) ? -1 : result;
    }

private:
    template<typename BidiIt>
    bool nextPermutation(BidiIt begin, BidiIt end) {
        const auto rbegin = reverse_iterator<BidiIt>(end);
        const auto rend = reverse_iterator<BidiIt>(begin);
        
        // Find the first element (pivot) which is less than its successor.
        auto pivot = next(rbegin);
        while (pivot != rend && *pivot >= *prev(pivot)) {
            ++pivot;
        }

        bool is_greater = true;
        if (pivot != rend) {
            // Find the number which is greater than pivot, and swap it with pivot
            auto change = find_if(rbegin, pivot, bind1st(less<int>(), *pivot));
            swap(*change, *pivot);
        } else {
            is_greater = false;
        }
        
        // Make the sequence after pivot non-descending
        reverse(rbegin, pivot);
        
        return is_greater;
    }
};
}

using Solution = method1::Solution;
