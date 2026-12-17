package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;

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
 * LeetCode 752 · 打开转盘锁 / Open the Lock · Medium
 * 配套笔记  ../LT_0752_图与网格搜索_打开转盘锁.md
 * 转盘状态有禁用点，用状态字符串或整数编码。
 * 手算样例 1（参数列表 → 参考结果）  [["0201","0101","0102","1212","2002"],"0202"] → 6
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #275
 * https://leetcode.cn/problems/open-the-lock/
 * 朴素 BFS、双向 BFS、A\*算法
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0752.Open%20the%20Lock/README.md
 */
public class LT0752OpenTheLock {
    public int openLock(String[] deadends, String target) {
        return new Method1.Solution().openLock(deadends, target);
    }

    public int openLockV2(String[] deadends, String target) {
        return new Method2.Solution().openLock(deadends, target);
    }

    public int openLockV3(String[] deadends, String target) {
        return new Method3.Solution().openLock(deadends, target);
    }

    /**
     * 解法 1 · 朴素 BFS
     * 四位转盘每次转动一位，避开死亡数字，求到目标的最少步数。状态空间 $10^4$，每点至多 $8$ 个邻居，最短路即 BFS。 死亡数字与已访问点一并加入集合，避免入队。起点本身若在死亡集合中则无解；目标为 `0000` 则零步。 按层扩展，邻居由四位各自 $\pm 1$（环形）生成。第一次到达目标的层数即答案。 直接用朴素 BFS。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
     * 时间 O(V·d²)，空间 O(V·d)，V<=10^d、d=4；两种 BFS 最坏相同。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0752.Open%20the%20Lock/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int openLock(String[] deadends, String target) {
                // 四位转盘每次转动一位，避开死亡数字，求到目标的最少步数。状态空间 10^4，每点至多 8 个邻居，最短路即 BFS。 死亡数字与已访问点一并加入集合，避免入队。起点本身若在死亡集合中则无解；目标为 0000 则零步。 按层扩展，邻居由四位各自 \pm 1（环形）生成。第一次到达目标的层数即答案。
                if ("0000".equals(target)) {
                    return 0;
                }
                Set<String> s = new HashSet<>(Arrays.asList(deadends));
                if (s.contains("0000")) {
                    return -1;
                }
                Deque<String> q = new ArrayDeque<>();
                q.offer("0000");
                s.add("0000");
                int ans = 0;
                while (!q.isEmpty()) {
                    ++ans;
                    // 固定本层节点数量，新入队的节点留到下一层处理。
                    for (int n = q.size(); n > 0; --n) {
                        String p = q.poll();
                        for (String t : next(p)) {
                            if (target.equals(t)) {
                                return ans;
                            }
                            if (!s.contains(t)) {
                                q.offer(t);
                                s.add(t);
                            }
                        }
                    }
                }
                return -1;
            }

            private List<String> next(String t) {
                List res = new ArrayList<>();
                char[] chars = t.toCharArray();
                for (int i = 0; i < 4; ++i) {
                    char c = chars[i];
                    chars[i] = c == '0' ? '9' : (char) (c - 1);
                    res.add(String.valueOf(chars));
                    chars[i] = c == '9' ? '0' : (char) (c + 1);
                    res.add(String.valueOf(chars));
                    chars[i] = c;
                }
                return res;
            }
        }
    }

    /**
     * 解法 2 · 双向 BFS
     * 单向 BFS 可能扩展近半个状态空间。起点与终点已知，两端同时扩展，在中间相遇即可得到最短路，队列更短。 每次选当前更小的一侧扩一层；若邻居已在对侧出现，步数相加即答案。死亡数字两侧都跳过。 本题也可以用双向 BFS 优化搜索空间，从而提升效率。 双向 BFS 是 BFS 常见的一个优化方法，主要实现思路如下： 1. 创建两个队列 q1, q2 分别用于“起点 -> 终点”、“终点 -> 起点”两个方向的搜索； 2. 创建两个哈希表 m1, m2 分别记录访问过的节点以及对应的扩展次数（步数）； 3. 每次搜索时，优先选择元素数量较少的队列进行搜索扩展，如果在扩展过程中，搜索到另一个方向已经访问过的节点，说明找到了最短路径； 4. 只要其中一个队列为空，说明当前方向的搜索已经进行不下去了，说明起点到终点不连通，无需继续搜索。
     * 时间 O(V·d²)，空间 O(V·d)，V<=10^d、d=4；两种 BFS 最坏相同。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0752.Open%20the%20Lock/README.md
     */
    public static class Method2 {
        public static class Solution {
            private String start;
            private String target;
            private Set<String> s = new HashSet<>();

            public int openLock(String[] deadends, String target) {
                // 单向 BFS 可能扩展近半个状态空间。起点与终点已知，两端同时扩展，在中间相遇即可得到最短路，队列更短。 每次选当前更小的一侧扩一层；若邻居已在对侧出现，步数相加即答案。死亡数字两侧都跳过。
                if ("0000".equals(target)) {
                    return 0;
                }
                start = "0000";
                this.target = target;
                for (String d : deadends) {
                    s.add(d);
                }
                if (s.contains(start)) {
                    return -1;
                }
                return bfs();
            }

            private int bfs() {
                Map<String, Integer> m1 = new HashMap<>();
                Map<String, Integer> m2 = new HashMap<>();
                Deque<String> q1 = new ArrayDeque<>();
                Deque<String> q2 = new ArrayDeque<>();
                m1.put(start, 0);
                m2.put(target, 0);
                q1.offer(start);
                q2.offer(target);
                while (!q1.isEmpty() && !q2.isEmpty()) {
                    int t = q1.size() <= q2.size() ? extend(m1, m2, q1) : extend(m2, m1, q2);
                    if (t != -1) {
                        return t;
                    }
                }
                return -1;
            }

            private int extend(Map<String, Integer> m1, Map<String, Integer> m2, Deque<String> q) {
                // 固定本层节点数量，新入队的节点留到下一层处理。
                for (int n = q.size(); n > 0; --n) {
                    String p = q.poll();
                    // 样例 1 中，观察本行执行后 step 的变化（节选）  0 → 0 → 1 → 1。
                    int step = m1.get(p);
                    for (String t : next(p)) {
                        if (m1.containsKey(t) || s.contains(t)) {
                            continue;
                        }
                        if (m2.containsKey(t)) {
                            return step + 1 + m2.get(t);
                        }
                        m1.put(t, step + 1);
                        q.offer(t);
                    }
                }
                return -1;
            }

            private List<String> next(String t) {
                List res = new ArrayList<>();
                char[] chars = t.toCharArray();
                for (int i = 0; i < 4; ++i) {
                    char c = chars[i];
                    chars[i] = c == '0' ? '9' : (char) (c - 1);
                    res.add(String.valueOf(chars));
                    chars[i] = c == '9' ? '0' : (char) (c + 1);
                    res.add(String.valueOf(chars));
                    chars[i] = c;
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · A\*算法
     * 双向 BFS 仍均匀扩展。每位到目标的环形距离之和是可采纳启发，A* 用 $dist+f$ 作堆键，终点首次出堆即为最短路。 $f$ 不超过真实剩余步数（忽略死亡数字），因此可采纳。死亡格不扩展；松弛时更新 $dist$ 并入堆。
     * 时间保守 O(V·d² log V)，空间 O(V·d)，V<=10^d、d=4；启发式为各转盘最短转动距离之和。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0752.Open%20the%20Lock/README.md
     */
    public static class Method3 {
        public static class Solution {
            private String target;

            public int openLock(String[] deadends, String target) {
                // 双向 BFS 仍均匀扩展。每位到目标的环形距离之和是可采纳启发，A* 用 dist+f 作堆键，终点首次出堆即为最短路。 f 不超过真实剩余步数（忽略死亡数字），因此可采纳。死亡格不扩展；松弛时更新 dist 并入堆。
                if ("0000".equals(target)) {
                    return 0;
                }
                String start = "0000";
                this.target = target;
                Set<String> s = new HashSet<>();
                for (String d : deadends) {
                    s.add(d);
                }
                if (s.contains(start)) {
                    return -1;
                }
                PriorityQueue<Pair<Integer, String>> q
                    = new PriorityQueue<>(Comparator.comparingInt(Pair::getKey));
                q.offer(new Pair<>(f(start), start));
                Map<String, Integer> dist = new HashMap<>();
                dist.put(start, 0);
                while (!q.isEmpty()) {
                    String state = q.poll().getValue();
                    int step = dist.get(state);
                    if (target.equals(state)) {
                        return step;
                    }
                    for (String t : next(state)) {
                        if (s.contains(t)) {
                            continue;
                        }
                        if (!dist.containsKey(t) || dist.get(t) > step + 1) {
                            dist.put(t, step + 1);
                            q.offer(new Pair<>(step + 1 + f(t), t));
                        }
                    }
                }
                return -1;
            }

            private int f(String s) {
                int ans = 0;
                for (int i = 0; i < 4; ++i) {
                    int a = s.charAt(i) - '0';
                    int b = target.charAt(i) - '0';
                    // 1. 边界自测  令 a 恰好等于 b，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (a > b) {
                        int t = a;
                        a = b;
                        b = t;
                    }
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  0 → 2 → 2 → 4。
                    ans += Math.min(b - a, a + 10 - b);
                }
                return ans;
            }

            private List<String> next(String t) {
                List res = new ArrayList<>();
                char[] chars = t.toCharArray();
                for (int i = 0; i < 4; ++i) {
                    char c = chars[i];
                    chars[i] = c == '0' ? '9' : (char) (c - 1);
                    res.add(String.valueOf(chars));
                    chars[i] = c == '9' ? '0' : (char) (c + 1);
                    res.add(String.valueOf(chars));
                    chars[i] = c;
                }
                return res;
            }
        }

        public static class Pair<K,V> {
            private final K key; private final V value;
            public Pair(K key,V value) { this.key=key;this.value=value; }
            public K getKey() { return key; }
            public V getValue() { return value; }
            public boolean equals(Object o) { if (!(o instanceof Pair)) return false; Pair<?,?> p=(Pair<?,?>)o; return Objects.equals(key,p.key)&&Objects.equals(value,p.value); }
            public int hashCode() { return Objects.hash(key,value); }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(752, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":752,\"name\":\"openLock\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"0201\",\"0101\",\"0102\",\"1212\",\"2002\"],\"0202\"],\"expected\":6},{\"inputs\":[[\"8888\"],\"0009\"],\"expected\":1},{\"inputs\":[[\"8887\",\"8889\",\"8878\",\"8898\",\"8788\",\"8988\",\"7888\",\"9888\"],\"8888\"],\"expected\":-1}]}";
}
