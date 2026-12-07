"""本地平台接口。题目源码与这里的模拟器可以分开使用。"""
from collections import deque,Counter
class Node:
    def __init__(self,val=0,*args,**kwargs):
        self.val=val;self.next=self.left=self.right=self.parent=self.child=self.prev=self.random=None;self.children=[];self.neighbors=[];self.isLeaf=False
        if len(args)==1 and isinstance(args[0],list):self.children=self.neighbors=args[0]
        elif len(args)==1:self.next=args[0];self.isLeaf=args[0]
        elif len(args)==5:self.isLeaf,self.topLeft,self.topRight,self.bottomLeft,self.bottomRight=args
        elif len(args)>=2:self.left,self.right=args[:2]
        self.__dict__.update(kwargs)
class TreeNode(Node):pass
class ListNode(Node):pass
NodeCopy=Node
class PolyNode:
    def __init__(self,coefficient=0,power=0,next=None):self.coefficient,self.power,self.next=coefficient,power,next
class RopeTreeNode(Node):pass
class Interval:
    def __init__(self,start=0,end=0):self.start,self.end=start,end
class Employee:pass
class NestedInteger:
    def __init__(self,v=None):self.v=v;self.children=[]
    def isInteger(self):return self.v is not None
    def getInteger(self):return self.v
    def getList(self):return self.children
    def add(self,x):self.v=None;self.children.append(x)
    def setInteger(self,v):self.v=v;self.children=[]
class MountainArray:
    def __init__(self,a):self.a=a;self.calls=0
    def get(self,i):self.calls+=1;assert self.calls<=100;return self.a[i]
    def length(self):return len(self.a)
class Master:
    def __init__(self,secret,words,quota):self.secret,self.words,self.q=secret,set(words),quota;self.ok=False
    def guess(self,w):self.q-=1;assert self.q>=0 and w in self.words;self.ok|=self.secret==w;return sum(a==b for a,b in zip(self.secret,w))
class GridMaster:
    def __init__(self,g,start=None,goal=None):self.g=g;self.pos=tuple(start) if start is not None else next((i,j) for i,row in enumerate(g) for j,v in enumerate(row) if v==-1);self.goal=tuple(goal) if goal is not None else next(((i,j) for i,row in enumerate(g) for j,v in enumerate(row) if v==2),None)
    def neighbor(self,d):di,dj={'U':(-1,0),'R':(0,1),'D':(1,0),'L':(0,-1)}[d];i,j=self.pos;return i+di,j+dj
    def canMove(self,d):i,j=self.neighbor(d);return 0<=i<len(self.g) and 0<=j<len(self.g[0]) and self.g[i][j]!=0
    def move(self,d):
        if not self.canMove(d):return -1
        self.pos=i,j=self.neighbor(d);return self.g[i][j]
    def isTarget(self):return self.pos==self.goal
class Robot:
    def __init__(self,g,r,c):self.g,self.r,self.c,self.d,self.cleaned=g,r,c,0,set()
    def turnLeft(self):self.d=(self.d-1)%4
    def turnRight(self):self.d=(self.d+1)%4
    def clean(self):self.cleaned.add((self.r,self.c))
    def move(self):
        i=self.r+[-1,0,1,0][self.d];j=self.c+[0,1,0,-1][self.d]
        if 0<=i<len(self.g) and 0<=j<len(self.g[i]) and self.g[i][j]:self.r,self.c=i,j;return True
        return False
class HtmlParser:
    def __init__(self,links):self.links=links
    def getUrls(self,u):return self.links.get(u,[])
class CustomFunction:
    def __init__(self,i):self.i=i
    def f(self,x,y):return x+y if self.i==1 else x*y
class Reader4:pass
class VersionControl:pass
class GuessGame:pass
class SolBase:pass
class Relation:pass
class Iterator:pass
class TreeBuilder:pass
class BinaryMatrix:pass

def tree(a,cls=TreeNode):
    if not a or a[0] is None:return None
    root=cls(a[0]);q=deque([root]);k=1
    while q and k<len(a):
        u=q.popleft()
        for key in ['left','right']:
            if k==len(a):break
            if a[k] is not None:
                t=cls(a[k]);t.parent=u;setattr(u,key,t);q.append(t)
            k+=1
    return root
def treelist(r):
    if r is None:return []
    q=deque([r]);a=[]
    while q:
        t=q.popleft()
        if t is None:a.append(None)
        else:a.append(t.val);q.extend([t.left,t.right])
        if len(a)>30000:raise ValueError('tree cycle')
    while a and a[-1] is None:a.pop()
    return a
def find(t,v):return (t if t.val==v else find(t.left,v) or find(t.right,v)) if t else None
def chain(a):
    head=None
    for v in reversed(a):head=ListNode(v,head)
    return head
def chainlist(n):
    v=[];seen=set()
    while n is not None:
        assert id(n) not in seen;seen.add(id(n));v.append(n.val);n=n.next
    return v
def nth(x,n):
    for _ in range(n):x=x.next
    return x
def nested(x):
    if not isinstance(x,list):return NestedInteger(x)
    k=NestedInteger()
    for v in x:k.add(nested(v))
    return k
def nestout(x):return x.getInteger() if x.isInteger() else [nestout(v) for v in x.getList()]
def nary(a):
    if not a:return None,[]
    root=Node(a[0]);q=deque([root]);alln=[root];k=2
    while k<len(a) and q:
        t=q.popleft()
        while k<len(a) and a[k] is not None:x=Node(a[k]);t.children.append(x);alln.append(x);q.append(x);k+=1
        k+=1
    return root,alln
def naryout(t):
    if t is None:return []
    a=[t.val,None];q=deque([t]);
    while q:
        u=q.popleft();arr=u.children or [];a.extend(v.val for v in arr);a.append(None);q.extend(arr)
    while a and a[-1] is None:a.pop()
    return a
