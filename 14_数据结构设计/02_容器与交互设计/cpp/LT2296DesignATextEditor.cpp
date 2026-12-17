// LeetCode 2296 · 设计一个文本编辑器 / Design a Text Editor · Hard
// 配套笔记  ../LT_2296_数据结构设计_设计一个文本编辑器.md
// 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #811
// https://leetcode.cn/problems/design-a-text-editor/
// 左右栈
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2296.Design%20a%20Text%20Editor/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 左右栈
// 文本编辑器要在光标处插入、删除，并左右移动，总操作量 $2× 10^4$，单次文本长 $40$。若用字符串每次拼接，移动光标会反复复制。光标把文本分成左右两段，栈（或数组）在两端摊还 $O(1)$ 增删。 $left$ 存光标左侧， $right$ 存右侧（栈顶靠近光标）。插入、删除只动 $left$；左右移动则在两栈之间倒 $k$ 个字符。返回左侧末尾至多 $10$ 个字符。 我们可以使用两个栈 $left$ 和 $right$，其中栈 $left$ 存储光标左边的字符，另一个栈 $right$ 存储光标右边的字符。
// - 当调用 addText 方法时，我们将 text 中的字符依次入栈 left。时间复杂度 O(／text／)。 - 当调用 deleteText 方法时，我们将 left 中的字符出栈最多 k 次。时间复杂度 O(k)。 - 当调用 cursorLeft 方法时，我们将 left 中的字符出栈最多 k 次，然后将出栈的字符依次入栈 right，最后返回 left 栈最多 10 个字符。时间复杂度 O(k)。 - 当调用 cursorRight 方法时，我们将 right 中的字符出栈最多 k 次，然后将出栈的字符依次入栈 left，最后返回 left 栈最多 10 个字符。时间复杂度 O(k)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2296.Design%20a%20Text%20Editor/README.md
namespace method1 {
class TextEditor {
public:
    TextEditor() {
    }

    void addText(string text) {
        left += text;
    }

    int deleteText(int k) {
        // 1. k 是滚动维护的历史最小值。新候选 (int) left.size() 不能改进时保留原值。
        k = min(k, (int) left.size());
        left.resize(left.size() - k);
        return k;
    }

    string cursorLeft(int k) {
        k = min(k, (int) left.size());
        while (k--) {
            right += left.back();
            left.pop_back();
        }
        return left.substr(max(0, (int) left.size() - 10));
    }

    string cursorRight(int k) {
        // 2. k 是滚动维护的历史最小值。新候选 (int) right.size() 不能改进时保留原值。
        k = min(k, (int) right.size());
        while (k--) {
            left += right.back();
            right.pop_back();
        }
        return left.substr(max(0, (int) left.size() - 10));
    }

private:
    string left, right;
};

/**
 * Your TextEditor object will be instantiated and called as such:
 * TextEditor* obj = new TextEditor();
 * obj->addText(text);
 * int param_2 = obj->deleteText(k);
 * string param_3 = obj->cursorLeft(k);
 * string param_4 = obj->cursorRight(k);
 */
}

using TextEditor = method1::TextEditor;
