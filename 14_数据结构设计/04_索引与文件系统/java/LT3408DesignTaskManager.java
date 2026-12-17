package com.shinnlove.springall.algorithm.leetcode.design_14.index;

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
 * LeetCode 3408 · 设计任务管理器 / Design Task Manager · Medium
 * 配套笔记  ../LT_3408_数据结构设计_设计任务管理器.md
 * 自测  先建立一个已有条目，再尝试访问不存在的分支。确认只读操作不会意外创建新条目。
 * 14_数据结构设计 / 04_索引与文件系统 · 全局 #802
 * https://leetcode.cn/problems/design-task-manager/
 * 哈希表 + 有序集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3408.Design%20Task%20Manager/README.md
 */
public class LT3408DesignTaskManager {
    /**
     * 解法 1 · 哈希表 + 有序集合
     * 操作次数达 $2× 10^5$，需要按优先级与任务编号取最大者，同时按 $taskId$ 修改或删除。若每次 $execTop$ 都扫描全部任务，无法满足时限。 哈希表能 $O(1)$ 找到任务的用户与优先级，但不能单独给出全局最值；堆或有序集合能维护最值，但修改时必须能定位旧元组。 因此用哈希表 $d$ 存 $taskId\mapsto(userId,priority)$，用有序集合存 $(-priority,-taskId)$，使高优先级、大编号排在最前。增删改都先改表再同步集合， $execTop$ 弹出集合首元即可。 我们用一个哈希表 $d$ 来存储任务信息，键为任务 ID，值为一个二元组 $(userId, priority)$，表示该任务所属的用户 ID 以及任务的优先级。 我们用一个有序集合 $st$ 来存储当前系统中的所有任务，元素为一个二元组 $(-priority, -taskId)$，表示任务的优先级和任务 ID 的相反数。
     * 时间复杂度方面，初始化操作需要 O(n log n) 的时间，其中 n 是初始任务的数量。每个添加、编辑、删除和执行操作都需要 O(log m) 的时间，其中 m 是当前系统中的任务数量。由于总操作次数不超过 2 × 10^5，因此整体时间复杂度是可接受的。空间复杂度 O(n + m)，用于存储哈希表和有序集合。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3408.Design%20Task%20Manager/README.md
     */
    public static class Method1 {
        public static class TaskManager {
            private final Map<Integer, int[]> d = new HashMap<>();
            private final TreeSet<int[]> st = new TreeSet<>((a, b) -> {
                if (a[0] == b[0]) {
                    return b[1] - a[1];
                }
                return b[0] - a[0];
            });

            public TaskManager(List<List<Integer>> tasks) {
                for (List<Integer> task : tasks) {
                    add(task.get(0), task.get(1), task.get(2));
                }
            }

            public void add(int userId, int taskId, int priority) {
                // 操作次数达 2\times 10^5，需要按优先级与任务编号取最大者，同时按 taskId 修改或删除。若每次 execTop 都扫描全部任务，无法满足时限。 哈希表能 O(1) 找到任务的用户与优先级，但不能单独给出全局最值；堆或有序集合能维护最值，但修改时必须能定位旧元组。 因此用哈希表 d 存 taskId\mapsto(userId,priority)，用有序集合存 (-priority,-taskId)，使高优先级、大编号排在最前。增删改都先改表再同步集合， execTop 弹出集合首元即可。
                d.put(taskId, new int[] {userId, priority});
                st.add(new int[] {priority, taskId});
            }

            public void edit(int taskId, int newPriority) {
                int[] e = d.get(taskId);
                int userId = e[0], priority = e[1];
                st.remove(new int[] {priority, taskId});
                st.add(new int[] {newPriority, taskId});
                d.put(taskId, new int[] {userId, newPriority});
            }

            public void rmv(int taskId) {
                int[] e = d.remove(taskId);
                int priority = e[1];
                st.remove(new int[] {priority, taskId});
            }

            public int execTop() {
                if (st.isEmpty()) {
                    return -1;
                }
                int[] e = st.pollFirst();
                int[] t = d.remove(e[1]);
                return t[0];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3408, new Class<?>[]{Method1.TaskManager.class}, CASES);
    }

    private static final String CASES = "{\"id\":3408,\"name\":\"TaskManager\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"TaskManager\",\"add\",\"edit\",\"execTop\",\"rmv\",\"add\",\"execTop\"],[[[[1,101,10],[2,102,20],[3,103,15]]],[4,104,5],[102,8],[],[101],[5,105,15],[]]],\"expected\":[null,null,null,3,null,null,5]}]}";
}
