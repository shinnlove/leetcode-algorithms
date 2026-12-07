#pragma once
#include <bits/stdc++.h>
#if __has_include(<ext/pb_ds/assoc_container.hpp>)
#include <ext/pb_ds/assoc_container.hpp>
#include <ext/pb_ds/tree_policy.hpp>
#endif
using namespace std;
struct ListNode { int val; ListNode* next; ListNode(int v=0,ListNode*n=nullptr):val(v),next(n){} };
struct TreeNode { int val; TreeNode *left,*right; TreeNode(int v=0,TreeNode*l=nullptr,TreeNode*r=nullptr):val(v),left(l),right(r){} };
struct Node { int val=0; bool isLeaf=false; Node *next=nullptr,*prev=nullptr,*child=nullptr,*left=nullptr,*right=nullptr,*random=nullptr,*parent=nullptr,*topLeft=nullptr,*topRight=nullptr,*bottomLeft=nullptr,*bottomRight=nullptr;vector<Node*> neighbors,children; Node()=default;Node(int v):val(v){} Node(int v,Node*l,Node*r):val(v),left(l),right(r){} Node(int v,Node*l,Node*r,Node*n):val(v),next(n),left(l),right(r){} Node(int v,vector<Node*> c):val(v),neighbors(c),children(c){} Node(bool v,bool leaf):val(v),isLeaf(leaf){} Node(bool v,bool leaf,Node*a,Node*b,Node*c,Node*d):val(v),isLeaf(leaf),topLeft(a),topRight(b),bottomLeft(c),bottomRight(d){} };
using NodeCopy=Node;
struct PolyNode {int coefficient,power; PolyNode* next; PolyNode(int c=0,int p=0,PolyNode*n=nullptr):coefficient(c),power(p),next(n){} };
struct RopeTreeNode {int len=0;string val;RopeTreeNode *left=nullptr,*right=nullptr;};
struct Interval {int start=0,end=0; Interval(int l=0,int r=0):start(l),end(r){} };
struct Employee {int id=0,importance=0;vector<int>subordinates;};
class NestedInteger {bool scalar=false;int v=0;vector<NestedInteger>a;public:NestedInteger()=default;NestedInteger(int n):scalar(true),v(n){}bool isInteger()const{return scalar;}int getInteger()const{return v;}void setInteger(int x){scalar=true;v=x;a.clear();}void add(const NestedInteger&i){scalar=false;a.push_back(i);}const vector<NestedInteger>&getList()const{return a;}vector<NestedInteger>&getList(){return a;} };
inline int firstBad=0,guessTarget=0;inline bool isBadVersion(int n){return n>=firstBad;}inline int guess(int n){return (guessTarget>n)-(guessTarget<n);}inline vector<vector<int>> knowsGraph;inline bool knows(int a,int b){return knowsGraph.at(a).at(b)!=0;}
inline int rand7(){static mt19937 e(42);return uniform_int_distribution<int>(1,7)(e);}inline string inputFile;inline size_t fileCursor=0;inline int read4(char* dst){int n=0;while(n<4&&fileCursor<inputFile.size())dst[n++]=inputFile[fileCursor++];return n;}
struct MountainArray{vector<int>a;int calls=0;int get(int i){if(++calls>100)throw runtime_error("get limit");return a.at(i);}int length(){return a.size();}};
struct Master{string secret;int calls=0,limit=10;bool found=false;int guess(string s){if(++calls>limit)throw runtime_error("guess limit");int m=0;for(size_t i=0;i<s.size();i++)m+=secret.at(i)==s[i];found|=s==secret;return m;}};
struct CustomFunction{int id=1;int f(int x,int y){return id==1?x+y:x*y;}};
struct HtmlParser{unordered_map<string,vector<string>> links;vector<string>getUrls(string s){return links[s];}};
struct GridMaster {vector<vector<int>>g;int r=0,c=0,tr=0,tc=0;pair<int,int> step(char d){int k=string("URDL").find(d);if(k<0||k>3)throw runtime_error("direction");return {r+array<int,4>{-1,0,1,0}[k],c+array<int,4>{0,1,0,-1}[k]};}bool canMove(char d){auto [i,j]=step(d);return i>=0&&i<(int)g.size()&&j>=0&&j<(int)g[i].size()&&g[i][j]!=0;}int move(char d){if(!canMove(d))return -1;tie(r,c)=step(d);return g[r][c];}bool isTarget(){return r==tr&&c==tc;}};
struct Robot {vector<vector<int>>g;int r=0,c=0,dir=0;set<pair<int,int>> cleaned;bool move(){int i=r+array<int,4>{-1,0,1,0}[dir],j=c+array<int,4>{0,1,0,-1}[dir];if(i<0||i>=(int)g.size()||j<0||j>=(int)g[i].size()||!g[i][j])return false;r=i;c=j;return true;}void clean(){cleaned.insert({r,c});}void turnRight(){dir=(dir+1)%4;}void turnLeft(){dir=(dir+3)%4;}};
