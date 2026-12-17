package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.inplace;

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
 * LeetCode 1233 · 删除子文件夹 / Remove Sub-Folders from the Filesystem · Medium
 * 配套笔记  ../LT_1233_数组与哈希_删除子文件夹.md
 * 路径排序后去除已有父目录的子路径。
 * 手算样例 1（参数列表 → 参考结果）  [["/a","/a/b","/c/d","/c/d/e","/c/f"]] → ["/a","/c/d","/c/f"]
 * 自测  在第一次覆盖原数组之前，找出尚未读取的区间。检查覆盖后的旧值是否仍有用途。
 * 01_数组与哈希 / 02_数组原地处理 · 全局 #499
 * https://leetcode.cn/problems/remove-sub-folders-from-the-filesystem/
 * 排序、字典树、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1233.Remove%20Sub-Folders%20from%20the%20Filesystem/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-sub-folders-from-the-filesystem.md
 */
public class LT1233RemoveSubFoldersFromTheFilesystem {
    public List<String> removeSubfolders(String[] folder) {
        return new Method1.Solution().removeSubfolders(folder);
    }

    public List<String> removeSubfoldersV2(String[] folder) {
        return new Method2.Solution().removeSubfolders(folder);
    }

    public List<String> removeSubfoldersV3(String[] folder) {
        return new Method3.Solution().removeSubfolders(folder);
    }

    /**
     * 解法 1 · 排序
     * 子文件夹在字典序下一定排在其父文件夹之后，且以父路径加 $/$ 为前缀。 $n$ 达 $4× 10^4$，两两检查前缀过慢。 排序后只需与答案中最近保留的文件夹比较：若当前路径是它的子孙则丢弃，否则它本身是新的根文件夹。排序把父子关系变成相邻前缀关系，一遍扫描即可。 我们先将数组 `folder` 按照字典序排序，然后遍历数组，对于当前遍历到的文件夹 $f$，如果它的长度大于等于答案数组中最后一个文件夹的长度，并且它的前缀包含答案数组的最后一个文件夹再加上一个 `/`，则说明 $f$ 是答案数组中最后一个文件夹的子文件夹，我们不需要将其加入答案数组中。否则，我们将 $f$ 加入答案数组中。 遍历结束后，答案数组中的文件夹即为题目要求的答案。
     * 时间复杂度 O(mn log n)，空间复杂度 O(m)。其中 n 和 m 分别为数组 folder 的长度和数组 folder 中字符串的最大长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1233.Remove%20Sub-Folders%20from%20the%20Filesystem/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<String> removeSubfolders(String[] folder) {
                // 子文件夹在字典序下一定排在其父文件夹之后，且以父路径加 / 为前缀。 n 达 4\times 10^4，两两检查前缀过慢。 排序后只需与答案中最近保留的文件夹比较：若当前路径是它的子孙则丢弃，否则它本身是新的根文件夹。排序把父子关系变成相邻前缀关系，一遍扫描即可。
                // 1. 直接重排 folder 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(folder);
                List<String> ans = new ArrayList<>();
                ans.add(folder[0]);
                for (int i = 1; i < folder.length; ++i) {
                    int m = ans.get(ans.size() - 1).length();
                    int n = folder[i].length();
                    if (m >= n
                        || !(ans.get(ans.size() - 1).equals(folder[i].substring(0, m))
                            && folder[i].charAt(m) == '/')) {
                        // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  ["/a","/c/d"] → ["/a","/c/d","/c/f"]。
                        ans.add(folder[i]);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 字典树
     * 以 dfs(this, ans) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 排序依赖全局字典序，比较字符串前缀的常数较大。字典树按路径分量插入，节点标记文件夹终点；搜索时一旦碰到终点便整棵子树都是子文件夹，无需再往下走。时间与路径总长成正比，省去排序。 我们可以使用字典树存储数组 `folder` 中的所有文件夹。字典树的每个节点包含 `children` 字段，用于存储当前节点的子节点，以及 `fid` 字段，用于存储当前节点对应的文件夹在数组 `folder` 中的下标。 对于数组 `folder` 中的每个文件夹 $f$，我们先将 $f$ 按照 `/` 分割成若干个子串，然后从根节点开始，依次将子串加入字典树中。接下来，我们从根节点开始搜索字典树，如果当前节点的 `fid` 字段不为 `-1`，则说明当前节点对应的文件夹是答案数组中的一个文件夹，我们将其加入答案数组并且返回。否则，我们递归地搜索当前节点的所有子节点，最终返回答案数组。
     * 时间复杂度 O(nm)，空间复杂度 O(nm)。其中 n 和 m 分别为数组 folder 的长度和数组 folder 中字符串的最大长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1233.Remove%20Sub-Folders%20from%20the%20Filesystem/README.md
     */
    public static class Method2 {
        public static class Trie {
            private Map<String, Trie> children = new HashMap<>();
            private int fid = -1;

            public void insert(int fid, String f) {
                // 排序依赖全局字典序，比较字符串前缀的常数较大。字典树按路径分量插入，节点标记文件夹终点；搜索时一旦碰到终点便整棵子树都是子文件夹，无需再往下走。时间与路径总长成正比，省去排序。
                Trie node = this;
                String[] ps = f.split("/");
                for (int i = 1; i < ps.length; ++i) {
                    // 样例 1 中，观察本行执行后 p 的变化（节选）  "a" → "a" → "b" → "c"。
                    String p = ps[i];
                    if (!node.children.containsKey(p)) {
                        node.children.put(p, new Trie());
                    }
                    node = node.children.get(p);
                }
                node.fid = fid;
            }

            public List<Integer> search() {
                List<Integer> ans = new ArrayList<>();
                dfs(this, ans);
                return ans;
            }

            private void dfs(Trie root, List<Integer> ans) {
                if (root.fid != -1) {
                    ans.add(root.fid);
                    return;
                }
                for (Trie child : root.children.values()) {
                    dfs(child, ans);
                }
            }
        }

        public static class Solution {
            public List<String> removeSubfolders(String[] folder) {
                Trie trie = new Trie();
                for (int i = 0; i < folder.length; ++i) {
                    trie.insert(i, folder[i]);
                }
                List<String> ans = new ArrayList<>();
                for (int i : trie.search()) {
                    ans.add(folder[i]);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 哈希集合
     * A folder is a subfolder if any of its ancestor paths exist in the input. We can check this efficiently by storing all folder paths in a hash set. For each folder, we examine every prefix ending at a `/` character. If any such prefix exists in the set, the current folder is a subfolder and should be excluded. In code, we use `i` to iterate through the path and check if `f[:i]` exists in the folder set.
     * 时间: O(n * m ^ 2) 空间: O(n * m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-sub-folders-from-the-filesystem.md
     */
    public static class Method3 {
        public static class Solution {
            public List<String> removeSubfolders(String[] folder) {
                List<String> res = new ArrayList<>();
                Set<String> folder_set = new HashSet<>(Arrays.asList(folder));

                for (String f : folder) {
                    // 样例 1 中，观察本行执行后 res 的变化（节选）  ["/a"] → ["/a","/a/b"] → ["/a","/c/d"] → ["/a","/c/d","/c/d/e"]。
                    res.add(f);
                    for (int i = 0; i < f.length(); i++) {
                        if (f.charAt(i) == '/' && folder_set.contains(f.substring(0, i))) {
                            res.remove(res.size() - 1);
                            break;
                        }
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1233, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1233,\"name\":\"removeSubfolders\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"/a\",\"/a/b\",\"/c/d\",\"/c/d/e\",\"/c/f\"]],\"expected\":[\"/a\",\"/c/d\",\"/c/f\"]},{\"inputs\":[[\"/a\",\"/a/b/c\",\"/a/b/d\"]],\"expected\":[\"/a\"]},{\"inputs\":[[\"/a/b/c\",\"/a/b/ca\",\"/a/b/d\"]],\"expected\":[\"/a/b/c\",\"/a/b/ca\",\"/a/b/d\"]}]}";
}
