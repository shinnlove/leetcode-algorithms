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
 * LeetCode 588 · 设计内存文件系统 / Design In-Memory File System · Hard
 * 14_数据结构设计 / 04_索引与文件系统 · 全局 #574
 * https://leetcode.cn/problems/design-in-memory-file-system/
 * Using separate Directory and File List、Using unified Directory and File List
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-in-memory-file-system.md
 */
public class LT0588DesignInMemoryFileSystem {
    /**
     * 解法 1 · Using separate Directory and File List
     * A file system has a natural tree structure where each directory can contain subdirectories and files. We model this by creating a `Dir` class that holds two hash maps: one for subdirectories and one for files. The root of the file system is a single `Dir` object. When we need to navigate to a path, we split it by "/" and traverse through the tree one directory at a time. This separation of directories and files makes it eas…
     * 路径长 L，各级最多 F 个子项。哈希目录的路径解析期望 O(L)，ls 的排序另需 O(F log F) 次名称比较；文件读写还与字符数有关。存储 O(全部路径和内容的字符数)。
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-in-memory-file-system.md
     */
    public static class Method1 {
        public static class FileSystem {

            class Dir {
                HashMap < String, Dir > dirs = new HashMap < > ();
                HashMap < String, String > files = new HashMap < > ();
            }

            Dir root;

            public FileSystem() {
                root = new Dir();
            }

            public List < String > ls(String path) {
                Dir t = root;
                List < String > files = new ArrayList < > ();
                if (!path.equals("/")) {
                    String[] d = path.split("/");
                    for (int i = 1; i < d.length - 1; i++) {
                        t = t.dirs.get(d[i]);
                    }
                    if (t.files.containsKey(d[d.length - 1])) {
                        files.add(d[d.length - 1]);
                        return files;
                    } else {
                        t = t.dirs.get(d[d.length - 1]);
                    }
                }
                files.addAll(new ArrayList < > (t.dirs.keySet()));
                files.addAll(new ArrayList < > (t.files.keySet()));
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Collections.sort(files);
                return files;
            }

            public void mkdir(String path) {
                Dir t = root;
                String[] d = path.split("/");
                for (int i = 1; i < d.length; i++) {
                    if (!t.dirs.containsKey(d[i]))
                        t.dirs.put(d[i], new Dir());
                    t = t.dirs.get(d[i]);
                }
            }

            public void addContentToFile(String filePath, String content) {
                Dir t = root;
                String[] d = filePath.split("/");
                for (int i = 1; i < d.length - 1; i++) {
                    t = t.dirs.get(d[i]);
                }
                t.files.put(d[d.length - 1], t.files.getOrDefault(d[d.length - 1], "") + content);
            }

            public String readContentFromFile(String filePath) {
                Dir t = root;
                String[] d = filePath.split("/");
                for (int i = 1; i < d.length - 1; i++) {
                    t = t.dirs.get(d[i]);
                }
                return t.files.get(d[d.length - 1]);
            }
        }
    }

    /**
     * 解法 2 · Using unified Directory and File List
     * Instead of maintaining separate maps for directories and files, we can use a single unified structure. Each node in our tree is a `File` object that can act as either a directory or a file. A boolean flag `isFile` tells us which role it plays. Directories store child nodes in a map, while files store their content in a string. This unified approach simplifies the data structure since we only need one type of node, and path …
     * 路径长 L，各级最多 F 个子项。哈希目录的路径解析期望 O(L)，ls 的排序另需 O(F log F) 次名称比较；文件读写还与字符数有关。存储 O(全部路径和内容的字符数)。
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-in-memory-file-system.md
     */
    public static class Method2 {
        public static class FileSystem {

            class File {
                boolean isfile = false;
                HashMap < String, File > files = new HashMap < > ();
                String content = "";
            }

            File root;
            public FileSystem() {
                root = new File();
            }

            public List < String > ls(String path) {
                File t = root;
                List < String > files = new ArrayList < > ();
                if (!path.equals("/")) {
                    String[] d = path.split("/");
                    for (int i = 1; i < d.length; i++) {
                        t = t.files.get(d[i]);
                    }
                    if (t.isfile) {
                        files.add(d[d.length - 1]);
                        return files;
                    }
                }
                List < String > res_files = new ArrayList < > (t.files.keySet());
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Collections.sort(res_files);
                return res_files;
            }

            public void mkdir(String path) {
                File t = root;
                String[] d = path.split("/");
                for (int i = 1; i < d.length; i++) {
                    if (!t.files.containsKey(d[i]))
                        t.files.put(d[i], new File());
                    t = t.files.get(d[i]);
                }
            }

            public void addContentToFile(String filePath, String content) {
                File t = root;
                String[] d = filePath.split("/");
                for (int i = 1; i < d.length - 1; i++) {
                    t = t.files.get(d[i]);
                }
                if (!t.files.containsKey(d[d.length - 1]))
                    t.files.put(d[d.length - 1], new File());
                t = t.files.get(d[d.length - 1]);
                t.isfile = true;
                t.content = t.content + content;
            }

            public String readContentFromFile(String filePath) {
                File t = root;
                String[] d = filePath.split("/");
                for (int i = 1; i < d.length - 1; i++) {
                    t = t.files.get(d[i]);
                }
                return t.files.get(d[d.length - 1]).content;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(588, new Class<?>[]{Method1.FileSystem.class, Method2.FileSystem.class}, CASES);
    }

    private static final String CASES = "{\"id\":588,\"name\":\"ls\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"FileSystem\",\"ls\",\"mkdir\",\"addContentToFile\",\"ls\",\"readContentFromFile\"],[[],[\"/\"],[\"/a/b/c\"],[\"/a/b/c/d\",\"hello\"],[\"/\"],[\"/a/b/c/d\"]]],\"expected\":[null,[],null,null,[\"a\"],\"hello\"]}]}";
}
