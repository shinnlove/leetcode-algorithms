// LeetCode 271 · 字符串的编码与解码 / Encode and Decode Strings · Medium
// 配套笔记  ../LT_0271_字符串专项_字符串的编码与解码.md
// 编码需要可逆的边界协议，普通分隔符会与内容冲突。
// 手算样例 1（参数列表 → 参考结果）  [["Hello","World"]] → ["Hello","World"]
// 自测  跟踪下一个尚未解析的字符位置。每完成一个片段后，检查是否还需要消费分隔符。
// 17_字符串专项 / 03_解析与编码 · 全局 #422
// https://leetcode.cn/problems/encode-and-decode-strings/
// 编码字符串长度
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0271.Encode%20and%20Decode%20Strings/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 编码字符串长度
// 直接用分隔符拼接会与串内相同字符冲突。先写入定长的长度信息，再跟原文，即可无歧义切开。 编码时把长度格式化为 $4$ 位再拼接；解码时读 $4$ 位得到长度并截取。 编码时，将字符串的长度转成固定 $4$ 位的字符串，加上字符串本身，依次拼接到结果字符串。 解码时，先取前四位字符串，得到长度，再通过长度截取后面的字符串。依次截取，最终得到字符串列表。
// 时间复杂度 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0271.Encode%20and%20Decode%20Strings/README.md
namespace method1 {
class Codec {
public:
    // Encodes a list of strings to a single string.
    string encode(vector<string>& strs) {
        string ans;
        for (string s : strs) {
            int size = s.size();
            ans += string((const char*) &size, sizeof(size));
            ans += s;
        }
        return ans;
    }

    // Decodes a single string to a list of strings.
    vector<string> decode(string s) {
        vector<string> ans;
        int i = 0, n = s.size();
        int size = 0;
        // 边界自测  令 i 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
        while (i < n) {
            memcpy(&size, s.data() + i, sizeof(size));
            i += sizeof(size);
            ans.push_back(s.substr(i, size));
            i += size;
        }
        return ans;
    }
};

// Your Codec object will be instantiated and called as such:
// Codec codec;
// codec.decode(codec.encode(strs));
}

using Codec = method1::Codec;
