package com.shinnlove.springall.algorithm.leetcode.design_14.cache;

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
 * LeetCode 1146 · 快照数组 / Snapshot Array · Medium
 * 配套笔记  ../LT_1146_数据结构设计_快照数组.md
 * 按下标保存版本变更记录，snap 只推进版本号。
 * 手算样例 1（参数列表 → 参考结果）  [["SnapshotArray","set","snap","set","get"],[[3],[0,5],[],[0,6],[0,0]]] → [null,null,0,null,5]
 * 自测  连续访问同一个键，再覆盖旧值，核对条目数量、访问顺序或历史版本是否仍符合接口约定。
 * 14_数据结构设计 / 01_缓存与版本索引 · 全局 #294
 * https://leetcode.cn/problems/snapshot-array/
 * 数组 + 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1146.Snapshot%20Array/README.md
 */
public class LT1146SnapshotArray {
    /**
     * 解法 1 · 数组 + 二分查找
     * 每次 `snap` 若复制整个数组，空间与快照次数、长度之积成正比。每个下标只记录「快照编号 $\to$ 值」的变更历史，`set` 追加当前快照号与新值。`get` 在该下标的有序历史上二分到 $≤ snap\_id$ 的最后一次修改；若无修改则默认为 $0$。 我们维护一个长度为 $length$ 的数组，数组中的每个元素是一个列表，用来存储每次设置的值以及对应的快照 ID。
     * 调用 set 方法时，将值和快照 ID 添加到对应索引的列表中。时间复杂度 O(1)。 调用 snap 方法时，我们先将快照 ID 加一，然后返回快照 ID 减一。时间复杂度 O(1)。 调用 get 方法时，我们使用二分查找找到对应位置的第一个快照 ID 大于 snap\_id 的值，然后返回前一个的值。如果找不到，则返回 0。时间复杂度 O(log n)。 空间复杂度 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1146.Snapshot%20Array/README.md
     */
    public static class Method1 {
        public static class SnapshotArray {
            private List<int[]>[] arr;
            private int idx;

            public SnapshotArray(int length) {
                arr = new List[length];
                Arrays.setAll(arr, k -> new ArrayList<>());
            }

            public void set(int index, int val) {
                // 每次 snap 若复制整个数组，空间与快照次数、长度之积成正比。每个下标只记录「快照编号 \to 值」的变更历史，set 追加当前快照号与新值。get 在该下标的有序历史上二分到 \le snap\_id 的最后一次修改；若无修改则默认为 0。
                arr[index].add(new int[] {idx, val});
            }

            public int snap() {
                return idx++;
            }

            public int get(int index, int snap_id) {
                int l = 0, r = arr[index].size();
                // 当 l 和 r 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
                while (l < r) {
                    int mid = (l + r) >> 1;
                    if (arr[index].get(mid)[0] > snap_id) {
                        r = mid;
                    } else {
                        l = mid + 1;
                    }
                }
                --l;
                return l < 0 ? 0 : arr[index].get(l)[1];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1146, new Class<?>[]{Method1.SnapshotArray.class}, CASES);
    }

    private static final String CASES = "{\"id\":1146,\"name\":\"SnapshotArray\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"SnapshotArray\",\"set\",\"snap\",\"set\",\"get\"],[[3],[0,5],[],[0,6],[0,0]]],\"expected\":[null,null,0,null,5]}]}";
}
