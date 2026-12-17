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
 * LeetCode 1166 · 设计文件系统 / Design File System · Medium
 * 配套笔记  ../LT_1166_数据结构设计_设计文件系统.md
 * 手算样例 1（参数列表 → 参考结果）  [["FileSystem","createPath","get"],[[],["/a",1],["/a"]]] → [null,true,1]
 * 自测  先建立一个已有条目，再尝试访问不存在的分支。确认只读操作不会意外创建新条目。
 * 14_数据结构设计 / 04_索引与文件系统 · 全局 #615
 * https://leetcode.cn/problems/design-file-system/
 * 前缀树
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1166.Design%20File%20System/README.md
 */
public class LT1166DesignFileSystem {
    /**
     * 解法 1 · 前缀树
     * 路径按 `/` 分段，创建时父路径必须已存在且本路径尚未创建，查询则沿段下行。前缀树以路径段为边：插入时除最后一段外均须已有孩子，最后一段不能已存在；查找任一段缺失即返回 $-1$。哈希孩子使每段查找为期望常数。 我们可以使用前缀树来存储路径，每个节点存储一个值，表示该节点对应的路径的值。 定义前缀树的节点结构如下： - `children`：子节点，使用哈希表存储，键为子节点的路径，值为子节点的引用； - `v`：当前节点对应的路径的值。 定义前缀树的方法如下：
     * - `insert(w, v)`：插入路径 w，并将其对应的值设为 v。如果路径 w 已经存在或其父路径不存在，则返回 `false`，否则返回 `true`。时间复杂度为 O(／w／)，其中 ／w／ 为路径 w 的长度； - `search(w)`：返回路径 w 对应的值。如果路径 w 不存在，则返回 -1。时间复杂度为 O(／w／)。 时间复杂度 O(Σ_{w \in W}／w／)，空间复杂度 O(Σ_{w \in W}／w／)。其中 W 为所有插入的路径的集合。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1166.Design%20File%20System/README.md
     */
    public static class Method1 {
        public static class Trie {
            Map<String, Trie> children = new HashMap<>();
            int v;

            Trie(int v) {
                this.v = v;
            }

            boolean insert(String w, int v) {
                Trie node = this;
                String[] ps = w.split("/");
                for (int i = 1; i < ps.length - 1; ++i) {
                    String p = ps[i];
                    if (!node.children.containsKey(p)) {
                        return false;
                    }
                    node = node.children.get(p);
                }
                if (node.children.containsKey(ps[ps.length - 1])) {
                    return false;
                }
                node.children.put(ps[ps.length - 1], new Trie(v));
                return true;
            }

            int search(String w) {
                Trie node = this;
                String[] ps = w.split("/");
                for (int i = 1; i < ps.length; ++i) {
                    String p = ps[i];
                    if (!node.children.containsKey(p)) {
                        return -1;
                    }
                    node = node.children.get(p);
                }
                return node.v;
            }
        }

        public static class FileSystem {
            private Trie trie = new Trie(-1);

            public FileSystem() {
            }

            public boolean createPath(String path, int value) {
                // 路径按 / 分段，创建时父路径必须已存在且本路径尚未创建，查询则沿段下行。前缀树以路径段为边：插入时除最后一段外均须已有孩子，最后一段不能已存在；查找任一段缺失即返回 -1。哈希孩子使每段查找为期望常数。
                return trie.insert(path, value);
            }

            public int get(String path) {
                return trie.search(path);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1166, new Class<?>[]{Method1.FileSystem.class}, CASES);
    }

    private static final String CASES = "{\"id\":1166,\"name\":\"createPath\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"FileSystem\",\"createPath\",\"get\"],[[],[\"/a\",1],[\"/a\"]]],\"expected\":[null,true,1]},{\"inputs\":[[\"FileSystem\",\"createPath\",\"createPath\",\"get\",\"createPath\",\"get\"],[[],[\"/leet\",1],[\"/leet/code\",2],[\"/leet/code\"],[\"/c/d\",1],[\"/c\"]]],\"expected\":[null,true,true,2,false,-1]}]}";
}
