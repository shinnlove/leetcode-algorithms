#pragma once
#include "platform.hpp"
#include "json.hpp"
namespace study {
using J=nlohmann::json;
struct Context{int id;TreeNode* root=nullptr;Node* node=nullptr;ListNode* list=nullptr;};
template<class T> struct IsVector:std::false_type{};
template<class T,class A> struct IsVector<std::vector<T,A>>:std::true_type{};
template<class N>N* binary(const J& values,bool chars=false){
 if(!values.is_array()||values.empty()||values[0].is_null())return nullptr;
 auto allocate=[chars](const J& v){return new N(v.is_string()?int(v.get<string>()[0]):v.get<int>());};
 N*root=allocate(values[0]);queue<N*> q;q.push(root);size_t k=1;
 while(!q.empty()&&k<values.size()){auto* u=q.front();q.pop();for(auto addr:{&u->left,&u->right}){if(k>=values.size())break;if(!values[k].is_null()){*addr=allocate(values[k]);if constexpr(requires(N n){n.parent;}) (*addr)->parent=u;q.push(*addr);}k++;}}
 return root;
}
template<class N>N* findNode(N*r,int v){if(!r||r->val==v)return r;if(auto*x=findNode(r->left,v))return x;return findNode(r->right,v);}
template<class N>J binaryData(N*r,bool chars=false){J a=J::array();if(!r)return a;queue<N*> q;q.push(r);while(!q.empty()){auto u=q.front();q.pop();if(!u){a.push_back(nullptr);continue;}if(chars)a.push_back(string(1,char(u->val)));else a.push_back(u->val);q.push(u->left);q.push(u->right);if(a.size()>30000)throw runtime_error("tree cycle");}while(!a.empty()&&a.back().is_null())a.erase(a.end()-1);return a;}
inline ListNode* linked(const J& a){ListNode dummy;auto*t=&dummy;for(auto&v:a){t->next=new ListNode(v.get<int>());t=t->next;}return dummy.next;}
inline J linkedData(ListNode*h){J a=J::array();unordered_set<ListNode*>seen;for(;h;h=h->next){if(!seen.insert(h).second)throw runtime_error("list cycle");a.push_back(h->val);}return a;}
inline NestedInteger nested(const J& v){if(v.is_number_integer())return NestedInteger(v.get<int>());NestedInteger a;for(auto&x:v)a.add(nested(x));return a;}
inline J nestedData(const NestedInteger& n){if(n.isInteger())return n.getInteger();J a=J::array();for(auto&v:n.getList())a.push_back(nestedData(v));return a;}
inline vector<Node*> nary(const J&a){vector<Node*> nodes;if(a.empty())return nodes;nodes.push_back(new Node(a[0].get<int>()));size_t k=2;for(size_t j=0;j<nodes.size()&&k<a.size();++j){while(k<a.size()&&!a[k].is_null()){auto *n=new Node(a[k++].get<int>());nodes[j]->children.push_back(n);nodes.push_back(n);}k++;}return nodes;}
inline J naryData(Node*r){J a=J::array();if(!r)return a;a.push_back(r->val);queue<Node*> q;q.push(r);while(!q.empty()){auto*u=q.front();q.pop();a.push_back(nullptr);for(auto*n:u->children){a.push_back(n->val);q.push(n);}}while(!a.empty()&&a.back().is_null())a.erase(a.end()-1);return a;}
template<class T>T read(const J& x,Context& c){
 if constexpr(IsVector<T>::value){T a;for(const auto&z:x)a.push_back(read<typename T::value_type>(z,c));return a;}
 else if constexpr(requires(T z){z.first;z.second;}){return T(read<typename T::first_type>(x.at(0),c),read<typename T::second_type>(x.at(1),c));}
 else if constexpr(is_same_v<T,TreeNode*>){if(x.is_null())return nullptr;if(x.is_number())return findNode(c.root,x.get<int>());auto* r=binary<TreeNode>(x);if(!c.root)c.root=r;return r;}
 else if constexpr(is_same_v<T,ListNode*>){if(x.is_number()){auto*v=c.list;while(v&&v->val!=x.get<int>())v=v->next;return v;}return linked(x);}
 else if constexpr(is_same_v<T,Node*>){if(x.is_number())return findNode(c.node,x.get<int>());if(c.id==589||c.id==559||c.id==1490||c.id==1522||c.id==429||c.id==428){auto a=nary(x);return a.empty()?nullptr:a[0];}auto*v=binary<Node>(x);if(!c.node)c.node=v;return v;}
 else if constexpr(is_same_v<T,NestedInteger>)return nested(x);
 else if constexpr(is_same_v<T,Interval>)return Interval(x.at(0),x.at(1));
 else if constexpr(is_same_v<T,CustomFunction>){T v;v.id=x.get<int>();return v;}
 else if constexpr(is_same_v<T,MountainArray>){T v;v.a=x.get<vector<int>>();return v;}
 else if constexpr(is_same_v<T,GridMaster>){T g;g.g=x.at(0).get<vector<vector<int>>>();if(x.size()==5){g.r=x[1];g.c=x[2];g.tr=x[3];g.tc=x[4];}else for(int r=0;r<(int)g.g.size();r++)for(int j=0;j<(int)g.g[r].size();j++){if(g.g[r][j]==-1){g.r=r;g.c=j;}if(g.g[r][j]==2){g.tr=r;g.tc=j;}}return g;}
 else if constexpr(is_same_v<T,Employee*>){auto*v=new Employee;v->id=x.at(0);v->importance=x.at(1);v->subordinates=x.at(2).get<vector<int>>();return v;}
 else if constexpr(is_same_v<T,PolyNode*>){PolyNode dummy;auto*t=&dummy;for(auto&v:x){t->next=new PolyNode(v.at(0),v.at(1));t=t->next;}return dummy.next;}
 else if constexpr(is_same_v<T,HtmlParser>){HtmlParser h;h.links=x.get<unordered_map<string,vector<string>>>();return h;}
 else if constexpr(is_same_v<T,char>)return x.is_string()?x.get<string>().at(0):char(x.get<int>());
 else if constexpr(is_same_v<T,string>)return x.get<string>();
 else if constexpr(is_arithmetic_v<T>)return x.get<T>();
 else throw runtime_error("special platform argument required");
}
template<class T>J write(const T& x,Context& c){
 if constexpr(IsVector<T>::value){J a=J::array();for(auto z:x)a.push_back(write(static_cast<typename T::value_type>(z),c));return a;}
 else if constexpr(is_same_v<T,TreeNode*>)return binaryData(x);
 else if constexpr(is_same_v<T,ListNode*>)return linkedData(x);
 else if constexpr(is_same_v<T,Node*>){if(c.id==1490||c.id==428||c.id==1506)return naryData(x);return binaryData(x,c.id==1597);}
 else if constexpr(is_same_v<T,NestedInteger>)return nestedData(x);
 else if constexpr(is_same_v<T,Interval>)return J::array({x.start,x.end});
 else if constexpr(is_same_v<T,PolyNode*>){J a=J::array();for(auto*z=x;z;z=z->next)a.push_back(J::array({z->coefficient,z->power}));return a;}
 else if constexpr(is_same_v<T,char>)return string(1,x);
 else if constexpr(is_arithmetic_v<T>||is_same_v<T,string>)return J(x);
 else if constexpr(is_pointer_v<T> && requires {x->evaluate();})return x->evaluate();
 else if constexpr(is_pointer_v<T> && requires {x->left; x->right; x->val;})return binaryData(x,c.id==1597);
 else throw runtime_error("special platform result required");
}
template<class C,class R,class...A,size_t...K>J callImpl(C& o,R(C::*fn)(A...),const J& x,Context& c,index_sequence<K...>){
 tuple<decay_t<A>...> args{read<decay_t<A>>(x.at(K),c)...};
 if constexpr(is_void_v<R>){apply([&](auto&... a){(o.*fn)(a...);},args);if constexpr(sizeof...(A)>0){if(c.id==31||c.id==48||c.id==73||c.id==75||c.id==88||c.id==143||c.id==189||c.id==280||c.id==283||c.id==286||c.id==289||c.id==324||c.id==344||c.id==130||c.id==186||c.id==1089||c.id==1920||c.id==37||c.id==99||c.id==114)return write(get<0>(args),c);}return nullptr;}
 else {auto ret=apply([&](auto&... a){return (o.*fn)(a...);},args);if constexpr(is_same_v<R,TreeNode*>||is_same_v<R,Node*>){if(c.id==236||c.id==235||c.id==1676||c.id==285||c.id==1644||c.id==1602||c.id==1650||c.id==510||c.id==1379)return ret?J(ret->val):J(nullptr);}return write(ret,c);}
}
template<class C,class R,class...A>J call(C& o,R(C::*fn)(A...),const J& x,Context& c){return callImpl(o,fn,x,c,index_sequence_for<A...>{});}
template<class C,class R,class...A>J call(C& o,R(C::*fn)(A...)const,const J& x,Context& c){return call(o,reinterpret_cast<R(C::*)(A...)>(fn),x,c);}
}
