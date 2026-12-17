// LeetCode 588 · 设计内存文件系统 / Design In-Memory File System · Hard
// 配套笔记  ../LT_0588_数据结构设计_设计内存文件系统.md
// 自测  先建立一个已有条目，再尝试访问不存在的分支。确认只读操作不会意外创建新条目。
// 14_数据结构设计 / 04_索引与文件系统 · 全局 #574
// https://leetcode.cn/problems/design-in-memory-file-system/
// Using separate Directory and File List、Using unified Directory and File List
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-in-memory-file-system.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · Using separate Directory and File List
// A file system has a natural tree structure where each directory can contain subdirectories and files. We model this by creating a `Dir` class that holds two hash maps: one for subdirectories and one for files. The root of the file system is a single `Dir` object. When we need to navigate to a path, we split it by "/" and traverse through the tree one directory at a time. This separation of directories and files makes it eas…
// 路径长 L，各级最多 F 个子项。哈希目录的路径解析期望 O(L)，ls 的排序另需 O(F log F) 次名称比较；文件读写还与字符数有关。存储 O(全部路径和内容的字符数)。
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-in-memory-file-system.md
namespace method1 {
class FileSystem {
private:
    class Dir {
    public:
        unordered_map<string, Dir*> dirs;
        unordered_map<string, string> files;
    };

    Dir* root;

    vector<string> split(const string& path) {
        vector<string> result;
        string current = "";

        for (char c : path) {
            if (c == '/') {
                if (!current.empty()) {
                    result.push_back(current);
                    current = "";
                }
            } else {
                current += c;
            }
        }
        if (!current.empty()) {
            result.push_back(current);
        }

        return result;
    }

public:
    FileSystem() {
        root = new Dir();
    }

    vector<string> ls(string path) {
        Dir* t = root;
        vector<string> files;

        if (path != "/") {
            vector<string> d = split(path);

            for (int i = 0; i < d.size() - 1; i++) {
                t = t->dirs[d[i]];
            }

            if (t->files.find(d[d.size() - 1]) != t->files.end()) {
                files.push_back(d[d.size() - 1]);
                return files;
            } else {
                t = t->dirs[d[d.size() - 1]];
            }
        }

        for (auto& pair : t->dirs) {
            files.push_back(pair.first);
        }

        for (auto& pair : t->files) {
            files.push_back(pair.first);
        }

        // 直接重排 files 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(files.begin(), files.end());
        return files;
    }

    void mkdir(string path) {
        Dir* t = root;
        vector<string> d = split(path);

        for (int i = 0; i < d.size(); i++) {
            if (t->dirs.find(d[i]) == t->dirs.end()) {
                t->dirs[d[i]] = new Dir();
            }
            t = t->dirs[d[i]];
        }
    }

    void addContentToFile(string filePath, string content) {
        Dir* t = root;
        vector<string> d = split(filePath);

        for (int i = 0; i < d.size() - 1; i++) {
            t = t->dirs[d[i]];
        }

        t->files[d[d.size() - 1]] += content;
    }

    string readContentFromFile(string filePath) {
        Dir* t = root;
        vector<string> d = split(filePath);

        for (int i = 0; i < d.size() - 1; i++) {
            t = t->dirs[d[i]];
        }

        return t->files[d[d.size() - 1]];
    }
};
}

// 解法 2 · Using unified Directory and File List
// Instead of maintaining separate maps for directories and files, we can use a single unified structure. Each node in our tree is a `File` object that can act as either a directory or a file. A boolean flag `isFile` tells us which role it plays. Directories store child nodes in a map, while files store their content in a string. This unified approach simplifies the data structure since we only need one type of node, and path …
// 路径长 L，各级最多 F 个子项。哈希目录的路径解析期望 O(L)，ls 的排序另需 O(F log F) 次名称比较；文件读写还与字符数有关。存储 O(全部路径和内容的字符数)。
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-in-memory-file-system.md
namespace method2 {
class FileSystem {
private:
    struct File {
        bool isfile = false;
        unordered_map<string, File*> files;
        string content = "";
    };

    File* root;

public:
    FileSystem() {
        root = new File();
    }

    vector<string> ls(string path) {
        File* t = root;
        vector<string> files;
        if (path != "/") {
            vector<string> d;
            stringstream ss(path);
            string item;
            while (getline(ss, item, '/')) {
                if (!item.empty()) d.push_back(item);
            }
            for (int i = 0; i < d.size(); i++) {
                t = t->files[d[i]];
            }
            if (t->isfile) {
                return {d[d.size() - 1]};
            }
        }
        for (auto& p : t->files) {
            files.push_back(p.first);
        }
        // 直接重排 files 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(files.begin(), files.end());
        return files;
    }

    void mkdir(string path) {
        File* t = root;
        vector<string> d;
        stringstream ss(path);
        string item;
        while (getline(ss, item, '/')) {
            if (!item.empty()) d.push_back(item);
        }
        for (int i = 0; i < d.size(); i++) {
            if (t->files.find(d[i]) == t->files.end()) {
                t->files[d[i]] = new File();
            }
            t = t->files[d[i]];
        }
    }

    void addContentToFile(string filePath, string content) {
        File* t = root;
        vector<string> d;
        stringstream ss(filePath);
        string item;
        while (getline(ss, item, '/')) {
            if (!item.empty()) d.push_back(item);
        }
        for (int i = 0; i < d.size() - 1; i++) {
            t = t->files[d[i]];
        }
        if (t->files.find(d[d.size() - 1]) == t->files.end()) {
            t->files[d[d.size() - 1]] = new File();
        }
        t = t->files[d[d.size() - 1]];
        t->isfile = true;
        t->content += content;
    }

    string readContentFromFile(string filePath) {
        File* t = root;
        vector<string> d;
        stringstream ss(filePath);
        string item;
        while (getline(ss, item, '/')) {
            if (!item.empty()) d.push_back(item);
        }
        for (int i = 0; i < d.size() - 1; i++) {
            t = t->files[d[i]];
        }
        return t->files[d[d.size() - 1]]->content;
    }
};
}

using FileSystem = method1::FileSystem;
