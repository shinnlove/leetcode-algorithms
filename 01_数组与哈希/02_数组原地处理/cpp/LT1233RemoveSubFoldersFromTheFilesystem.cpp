// LeetCode 1233 · 删除子文件夹 / Remove Sub-Folders from the Filesystem · Medium
// 配套笔记  ../LT_1233_数组与哈希_删除子文件夹.md
// 路径排序后去除已有父目录的子路径。
// 手算样例 1（参数列表 → 参考结果）  [["/a","/a/b","/c/d","/c/d/e","/c/f"]] → ["/a","/c/d","/c/f"]
// 自测  在第一次覆盖原数组之前，找出尚未读取的区间。检查覆盖后的旧值是否仍有用途。
// 01_数组与哈希 / 02_数组原地处理 · 全局 #499
// https://leetcode.cn/problems/remove-sub-folders-from-the-filesystem/
// 排序、字典树、哈希集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1233.Remove%20Sub-Folders%20from%20the%20Filesystem/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-sub-folders-from-the-filesystem.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序
// 子文件夹在字典序下一定排在其父文件夹之后，且以父路径加 $/$ 为前缀。 $n$ 达 $4× 10^4$，两两检查前缀过慢。 排序后只需与答案中最近保留的文件夹比较：若当前路径是它的子孙则丢弃，否则它本身是新的根文件夹。排序把父子关系变成相邻前缀关系，一遍扫描即可。 我们先将数组 `folder` 按照字典序排序，然后遍历数组，对于当前遍历到的文件夹 $f$，如果它的长度大于等于答案数组中最后一个文件夹的长度，并且它的前缀包含答案数组的最后一个文件夹再加上一个 `/`，则说明 $f$ 是答案数组中最后一个文件夹的子文件夹，我们不需要将其加入答案数组中。否则，我们将 $f$ 加入答案数组中。 遍历结束后，答案数组中的文件夹即为题目要求的答案。
// 时间复杂度 O(mn log n)，空间复杂度 O(m)。其中 n 和 m 分别为数组 folder 的长度和数组 folder 中字符串的最大长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1233.Remove%20Sub-Folders%20from%20the%20Filesystem/README.md
namespace method1 {
class Solution {
public:
    vector<string> removeSubfolders(vector<string>& folder) {
        // 直接重排 folder 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(folder.begin(), folder.end());
        vector<string> ans = {folder[0]};
        for (int i = 1; i < folder.size(); ++i) {
            int m = ans.back().size();
            int n = folder[i].size();
            if (m >= n || !(ans.back() == folder[i].substr(0, m) && folder[i][m] == '/')) {
                ans.emplace_back(folder[i]);
            }
        }
        return ans;
    }
};
}

// 解法 2 · 字典树
// 以 dfs(child) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 排序依赖全局字典序，比较字符串前缀的常数较大。字典树按路径分量插入，节点标记文件夹终点；搜索时一旦碰到终点便整棵子树都是子文件夹，无需再往下走。时间与路径总长成正比，省去排序。 我们可以使用字典树存储数组 `folder` 中的所有文件夹。字典树的每个节点包含 `children` 字段，用于存储当前节点的子节点，以及 `fid` 字段，用于存储当前节点对应的文件夹在数组 `folder` 中的下标。 对于数组 `folder` 中的每个文件夹 $f$，我们先将 $f$ 按照 `/` 分割成若干个子串，然后从根节点开始，依次将子串加入字典树中。接下来，我们从根节点开始搜索字典树，如果当前节点的 `fid` 字段不为 `-1`，则说明当前节点对应的文件夹是答案数组中的一个文件夹，我们将其加入答案数组并且返回。否则，我们递归地搜索当前节点的所有子节点，最终返回答案数组。
// 时间复杂度 O(nm)，空间复杂度 O(nm)。其中 n 和 m 分别为数组 folder 的长度和数组 folder 中字符串的最大长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1233.Remove%20Sub-Folders%20from%20the%20Filesystem/README.md
namespace method2 {
class Trie {
public:
    void insert(int fid, string& f) {
        Trie* node = this;
        vector<string> ps = split(f, '/');
        for (int i = 1; i < ps.size(); ++i) {
            auto& p = ps[i];
            if (!node->children.count(p)) {
                node->children[p] = new Trie();
            }
            node = node->children[p];
        }
        node->fid = fid;
    }

    vector<int> search() {
        vector<int> ans;
        function<void(Trie*)> dfs = [&](Trie* root) {
            if (root->fid != -1) {
                ans.push_back(root->fid);
                return;
            }
            for (auto& [_, child] : root->children) {
                dfs(child);
            }
        };
        dfs(this);
        return ans;
    }

    vector<string> split(string& s, char delim) {
        stringstream ss(s);
        string item;
        vector<string> res;
        while (getline(ss, item, delim)) {
            res.emplace_back(item);
        }
        return res;
    }

private:
    unordered_map<string, Trie*> children;
    int fid = -1;
};

class Solution {
public:
    vector<string> removeSubfolders(vector<string>& folder) {
        Trie* trie = new Trie();
        for (int i = 0; i < folder.size(); ++i) {
            trie->insert(i, folder[i]);
        }
        vector<string> ans;
        for (int i : trie->search()) {
            ans.emplace_back(folder[i]);
        }
        return ans;
    }
};
}

// 解法 3 · 哈希集合
// A folder is a subfolder if any of its ancestor paths exist in the input. We can check this efficiently by storing all folder paths in a hash set. For each folder, we examine every prefix ending at a `/` character. If any such prefix exists in the set, the current folder is a subfolder and should be excluded. In code, we use `i` to iterate through the path and check if `f[:i]` exists in the folder set.
// 时间: O(n * m ^ 2) 空间: O(n * m)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-sub-folders-from-the-filesystem.md
namespace method3 {
class Solution {
public:
    vector<string> removeSubfolders(vector<string>& folder) {
        vector<string> res;
        unordered_set<string> folder_set(folder.begin(), folder.end());

        for (string& f : folder) {
            res.push_back(f);
            for (int i = 0; i < f.size(); i++) {
                if (f[i] == '/' && folder_set.count(f.substr(0, i))) {
                    res.pop_back();
                    break;
                }
            }
        }

        return res;
    }
};
}

using Solution = method1::Solution;
