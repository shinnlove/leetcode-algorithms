package com.shinnlove.springall.algorithm.leetcode.support;

import java.lang.reflect.*;
import java.util.*;

/**
 * 通用本地验证入口。每次调用都重新构造输入，避免原地算法和成员状态污染后续解法。
 * 平台有多个合法答案时验证题意性质；这个工具不替代 LeetCode 的完整判题。
 */
public final class ExampleRunner {
    private ExampleRunner() {}
    @SuppressWarnings("unchecked")
    public static void run(int id, Class<?>[] variants, String json) {
        Map<String,Object> info=(Map<String,Object>)MiniJson.parse(json);
        List<Object> examples=(List<Object>)info.get("examples");
        String method=(String)info.get("name");
        boolean system=Boolean.TRUE.equals(info.get("systemdesign"));
        int checks=0;
        try {
            for(Class<?> type:variants){
                if (System.getProperty("lc.method") != null && variants[Integer.parseInt(System.getProperty("lc.method")) - 1] != type) continue;
                int index=0;
                for(Object eo:examples){
                    index++;
                    Map<String,Object> e=(Map<String,Object>)eo;
                    if(!e.containsKey("inputs"))throw new AssertionError("Missing executable input");
                    List<Object> input=(List<Object>)e.get("inputs");Object expected=e.get("expected");
                    try{
                        if(extendedPlatform(id,type,method,input,expected)) {}
                        else if(id==297||id==271||id==535||id==449||id==428) roundTrip(id,type,input);
                        else if(id==1570) sparseTest(type,input,expected);
                        else if(id==843){Master master=new Master((String)input.get(0),(String[])convert(input.get(1),String[].class),num(input.get(2)));Object solver=make(type,new Object[0]);method(type,"findSecretWord").invoke(solver,convert(input.get(1),String[].class),master);check(master.found,"Secret word not found");}
                        else if(id==470){Object solver=make(type,new Object[0]);for(int k=0;k<num(input.get(0));k++){int a=num(method(type,"rand10").invoke(solver));check(a>=1&&a<=10,"rand10 outside range");}}
                        else if(id==489) robotTest(type,input);
                        else if(id==341) nestedTest(type,input,expected);
                        else if(system) design(id,type,input,expected);
                        else normal(id,type,method,input,expected);
                    } catch(Throwable ex){
                        Throwable cause=ex instanceof InvocationTargetException?((InvocationTargetException)ex).getTargetException():ex;
                        throw new AssertionError("LT "+id+" "+type.getSimpleName()+" case "+index+": "+cause,cause);
                    }
                    checks++;
                }
            }
            if(checks==0)throw new AssertionError("No executable checks");
            System.out.println("PASS LT_"+String.format("%04d",id)+" variants="+variants.length+" cases="+examples.size()+" checks="+checks);
        }catch(Throwable ex){throw ex instanceof RuntimeException?(RuntimeException)ex:new RuntimeException(ex);}
    }
    private static Object make(Class<?> t,Object[] args)throws Exception{
        for(Constructor<?> c:t.getDeclaredConstructors())if(c.getParameterTypes().length==args.length){c.setAccessible(true);return c.newInstance(args);}
        throw new NoSuchMethodException(t.getName()+" constructor "+args.length);
    }
    private static Method method(Class<?> c,String name)throws Exception{
        for(Method m:c.getDeclaredMethods())if(m.getName().equals(name)&&Modifier.isPublic(m.getModifiers())){m.setAccessible(true);return m;}
        for(Method m:c.getDeclaredMethods())if(m.getName().equals(name)){m.setAccessible(true);return m;}
        throw new NoSuchMethodException(c.getName()+"."+name);
    }
    private static int num(Object x){return ((Number)x).intValue();}
    @SuppressWarnings("unchecked") private static List<Object> list(Object x){return (List<Object>)x;}

    private static Object convert(Object x,Type type){
        if(type instanceof ParameterizedType){
            ParameterizedType p=(ParameterizedType)type;Class<?> raw=(Class<?>)p.getRawType();
            if(List.class.isAssignableFrom(raw)||Collection.class.isAssignableFrom(raw)){
                List<Object> a=new ArrayList<>();for(Object v:list(x))a.add(convert(v,p.getActualTypeArguments()[0]));return a;
            }
            if(Iterator.class.isAssignableFrom(raw)){List<Object>a=new ArrayList<>();for(Object v:list(x))a.add(convert(v,p.getActualTypeArguments()[0]));return a.iterator();}
            type=raw;
        }
        if(!(type instanceof Class))return x;
        Class<?> c=(Class<?>)type;
        if(x==null)return null;
        if(c==int.class||c==Integer.class)return num(x);
        if(c==long.class||c==Long.class)return ((Number)x).longValue();
        if(c==double.class||c==Double.class)return ((Number)x).doubleValue();
        if(c==float.class||c==Float.class)return ((Number)x).floatValue();
        if(c==boolean.class||c==Boolean.class)return x;
        if(c==char.class||c==Character.class)return String.valueOf(x).charAt(0);
        if(c==String.class)return String.valueOf(x);
        if(c.isArray()){
            List<Object>a=x instanceof String?chars((String)x):list(x);Object out=Array.newInstance(c.getComponentType(),a.size());for(int i=0;i<a.size();i++)Array.set(out,i,convert(a.get(i),c.getComponentType()));return out;
        }
        if(c==Employee.class){List<Object>a=list(x);Employee e=new Employee();e.id=num(a.get(0));e.importance=num(a.get(1));e.subordinates=new ArrayList<>();for(Object n:list(a.get(2)))e.subordinates.add(num(n));return e;}
        if(c==Interval.class)return new Interval(num(list(x).get(0)),num(list(x).get(1)));
        if(c==TreeNode.class)return tree(list(x));
        if(c==ListNode.class)return chain(list(x));
        if(c==NestedInteger.class)return new NestedValue(x);
        if(c==Node.class)return nodeTree(list(x));
        if(List.class.isAssignableFrom(c))return new ArrayList<>(list(x));
        return x;
    }
    private static List<Object> chars(String s){List<Object>a=new ArrayList<>();for(char c:s.toCharArray())a.add(String.valueOf(c));return a;}
    private static TreeNode tree(List<Object>a){
        if(a.isEmpty()||a.get(0)==null)return null;TreeNode root=new TreeNode(num(a.get(0)));Queue<TreeNode>q=new ArrayDeque<>();q.offer(root);int i=1;
        while(!q.isEmpty()&&i<a.size()){TreeNode n=q.poll();Object v=a.get(i++);if(v!=null){n.left=new TreeNode(num(v));q.offer(n.left);}if(i<a.size()){v=a.get(i++);if(v!=null){n.right=new TreeNode(num(v));q.offer(n.right);}}}return root;
    }
    private static ListNode chain(List<Object>a){ListNode d=new ListNode(),t=d;for(Object x:a){t.next=new ListNode(num(x));t=t.next;}return d.next;}
    private static Node nodeTree(List<Object>a){
        if(a.isEmpty()||a.get(0)==null)return null;Node root=new Node(num(a.get(0)));Queue<Node>q=new ArrayDeque<>();q.offer(root);int i=1;
        while(!q.isEmpty()&&i<a.size()){Node n=q.poll();Object v=a.get(i++);if(v!=null){n.left=new Node(num(v));n.left.parent=n;q.offer(n.left);}if(i<a.size()){v=a.get(i++);if(v!=null){n.right=new Node(num(v));n.right.parent=n;q.offer(n.right);}}}return root;
    }
    private static TreeNode find(TreeNode r,int v){if(r==null||r.val==v)return r;TreeNode a=find(r.left,v);return a!=null?a:find(r.right,v);}
    private static Node find(Node r,int v){if(r==null||r.val==v)return r;Node a=find(r.left,v);return a!=null?a:find(r.right,v);}
    private static ListNode at(ListNode r,int i){while(i-->0&&r!=null)r=r.next;return r;}
    private static Node randomList(List<Object>a){
        Node[] ns=new Node[a.size()];for(int i=0;i<a.size();i++)ns[i]=new Node(num(list(a.get(i)).get(0)));
        for(int i=0;i<a.size();i++){if(i+1<a.size())ns[i].next=ns[i+1];Object r=list(a.get(i)).get(1);if(r!=null)ns[i].random=ns[num(r)];}return ns.length==0?null:ns[0];
    }
    private static Node graph(List<Object>a){
        if(a.isEmpty())return null;Node[]ns=new Node[a.size()];for(int i=0;i<ns.length;i++)ns[i]=new Node(i+1);
        for(int i=0;i<ns.length;i++)for(Object v:list(a.get(i)))ns[i].neighbors.add(ns[num(v)-1]);return ns[0];
    }
    private static Object canonical(Object x){
        if(x==null)return null;
        if(x instanceof TreeNode){List<Object>a=new ArrayList<>();Queue<TreeNode>q=new LinkedList<>();q.add((TreeNode)x);while(!q.isEmpty()){TreeNode n=q.poll();if(n==null)a.add(null);else{a.add(n.val);q.add(n.left);q.add(n.right);}}trim(a);return a;}
        if(x instanceof ListNode){List<Object>a=new ArrayList<>();Set<ListNode>seen=Collections.newSetFromMap(new IdentityHashMap<ListNode,Boolean>());ListNode n=(ListNode)x;while(n!=null&&seen.add(n)){a.add(n.val);n=n.next;}if(n!=null)throw new AssertionError("Unexpected cycle in returned list");return a;}
        if(x instanceof Interval)return Arrays.asList(((Interval)x).start,((Interval)x).end);
        if(x instanceof Character)return String.valueOf(x);
        if(x.getClass().isArray()){List<Object>a=new ArrayList<>();for(int i=0;i<Array.getLength(x);i++)a.add(canonical(Array.get(x,i)));return a;}
        if(x instanceof Iterable){List<Object>a=new ArrayList<>();for(Object v:(Iterable<?>)x)a.add(canonical(v));return a;}
        return x;
    }
    private static void trim(List<Object>a){while(!a.isEmpty()&&a.get(a.size()-1)==null)a.remove(a.size()-1);}
    private static boolean equal(Object a,Object b){
        a=canonical(a);b=canonical(b);if(a==null||b==null)return a==b;
        if(a instanceof Number&&b instanceof Number){if(!(a instanceof Float||a instanceof Double||b instanceof Float||b instanceof Double))return ((Number)a).longValue()==((Number)b).longValue();double x=((Number)a).doubleValue(),y=((Number)b).doubleValue();return Math.abs(x-y)<=1e-5*Math.max(1,Math.abs(y));}
        if(a instanceof List&&b instanceof List){List<Object>x=list(a),y=list(b);if(x.size()!=y.size())return false;for(int i=0;i<x.size();i++)if(!equal(x.get(i),y.get(i)))return false;return true;}
        return a.equals(b);
    }
    private static void check(boolean ok,String why){if(!ok)throw new AssertionError(why);}
    private static boolean in(int id,int... ids){for(int i:ids)if(i==id)return true;return false;}
    private static Object unordered(Object x,boolean inner){
        List<Object>a=new ArrayList<>(list(canonical(x)));if(inner)for(int i=0;i<a.size();i++)if(a.get(i) instanceof List)a.set(i,unordered(a.get(i),false));a.sort(Comparator.comparing(MiniJson::stringify));return a;
    }
    private static void normal(int id,Class<?>type,String name,List<Object> input,Object expected)throws Exception{
        Object solver=make(type,new Object[0]);Method m=method(type,name);Type[] ts=m.getGenericParameterTypes();Object[] args=new Object[ts.length];
        TreeNode root=null;ListNode originalHead=null;Object expectedIdentity=null;
        if(id==160){
            ListNode a=chain(list(input.get(1))),b=chain(list(input.get(2)));int sa=num(input.get(3)),sb=num(input.get(4));
            if(num(input.get(0))!=0){ListNode shared=at(a,sa);if(sb==0)b=shared;else at(b,sb-1).next=shared;expectedIdentity=shared;}args=new Object[]{a,b};
        }else if(id==141||id==142){
            ListNode h=chain(list(input.get(0)));int pos=num(input.get(1));if(h!=null&&pos>=0){ListNode tail=h;while(tail.next!=null)tail=tail.next;tail.next=at(h,pos);expectedIdentity=tail.next;}args=new Object[]{h};
        }else if(id==237){originalHead=chain(list(input.get(0)));ListNode n=originalHead;while(n.val!=num(input.get(1)))n=n.next;args=new Object[]{n};
        }else if(id==138){args=new Object[]{randomList(list(input.get(0)))};
        }else if(id==133){args=new Object[]{graph(list(input.get(0)))};
        }else if(id==1650){Node nr=nodeTree(list(input.get(0)));args=new Object[]{find(nr,num(input.get(1))),find(nr,num(input.get(2)))};
        }else if(id==430){args=new Object[]{multiLevel(list(input.get(0)))};
        }else if(id==708){Node h=null,last=null;for(Object v:list(input.get(0))){Node nd=new Node(num(v));if(h==null)h=nd;else last.next=nd;last=nd;}if(last!=null)last.next=h;args=new Object[]{h,num(input.get(1))};
        }else if(id==1676){root=tree(list(input.get(0)));List<Object>vals=list(input.get(1));TreeNode[]ns=new TreeNode[vals.size()];for(int k=0;k<ns.length;k++)ns[k]=find(root,num(vals.get(k)));args=new Object[]{root,ns};
        }else if(id==1095){args=new Object[]{num(input.get(1)),new MountainArray((int[])convert(input.get(0),int[].class))};
        }else if(id==277){Relation.graph=(int[][])convert(input.get(0),int[][].class);args=new Object[]{Relation.graph.length};
        }else if(id==1778){args=new Object[]{new GridMaster((int[][])convert(input.get(0),int[][].class))};
        }else if(id==278){VersionControl.firstBadVersion=num(input.get(1));args=new Object[]{num(input.get(0))};
        }else if(id==374){GuessGame.secret=num(input.get(1));args=new Object[]{num(input.get(0))};
        }else{
            for(int i=0;i<ts.length;i++){
                Object v=input.get(i);
                if(ts[i]==TreeNode.class&&v instanceof Number){args[i]=find(root,num(v));}
                else{args[i]=convert(v,ts[i]);if(args[i] instanceof TreeNode&&root==null)root=(TreeNode)args[i];}
            }
        }
        Object actual=m.invoke(solver,args);
        if(id==160||id==142){check(actual==expectedIdentity,"Wrong node identity");return;}
        if(id==138){check(equal(randomData((Node)actual),input.get(0)),"Random links mismatch");Set<Node>old=nodeChain((Node)args[0]);for(Node n:nodeChain((Node)actual))check(!old.contains(n),"Clone aliases original");return;}
        if(id==133){check(equal(graphData((Node)actual),input.get(0)),"Graph differs");check(actual==null||actual!=args[0],"Clone aliases input");return;}
        if(id==116||id==117){verifyNext((Node)actual);return;}
        if(id==427){int[][] a=(int[][])args[0],decoded=new int[a.length][a.length];paint((QuadNode)actual,decoded,0,0,a.length);check(equal(a,decoded),"Quadtree does not encode the grid");return;}
        if(id==708){Node h=(Node)actual;check(h!=null,"Inserted cycle is empty");List<Object>a=new ArrayList<>();Node c=h;int drops=0;do{check(c.next!=null,"Cycle link null");a.add(c.val);if(c.val>c.next.val)drops++;c=c.next;check(a.size()<=list(input.get(0)).size()+1,"Wrong cycle size");}while(c!=h);List<Object>want=new ArrayList<>(list(input.get(0)));want.add(input.get(1));check(drops<=1&&equal(unordered(a,false),unordered(want,false)),"Cycle insertion invalid");return;}
        if(id==426){Node h=(Node)actual;List<Object>vals=new ArrayList<>();if(h!=null){Node cur=h;do{check(cur.right!=null&&cur.left!=null&&cur.right.left==cur&&cur.left.right==cur,"Broken circular double links");vals.add(cur.val);cur=cur.right;check(vals.size()<=list(input.get(0)).size(),"Unexpected cycle");}while(cur!=h);}check(equal(vals,expected),"Circular sorted list differs");return;}
        if(id==791){String a=(String)actual,order=(String)input.get(0),original=(String)input.get(1);check(charCounts(a).equals(charCounts(original)),"Custom sort changed characters");int prev=-1;for(char c:a.toCharArray()){int pos=order.indexOf(c);if(pos>=0){check(pos>=prev,"Custom order violated");prev=pos;}}return;}
        if(id==430){check(equal(multiData((Node)actual),expected),"Flattened list differs");return;}
        if(id==237){check(equal(originalHead,expected),"Delete-node result differs");return;}
        if(in(id,235,236,1650,1676)){Object val=actual==null?null:actual instanceof TreeNode?((TreeNode)actual).val:((Node)actual).val;check(equal(val,expected),"Wrong ancestor");return;}
        if(in(id,108,109)){List<Object> sorted=new ArrayList<>();inorder((TreeNode)actual,sorted);check(equal(sorted,input.get(0)),"BST values mismatch");balanced((TreeNode)actual);return;}
        if(id==450){List<Object>before=new ArrayList<>();inorder(tree(list(input.get(0))),before);before.remove(Long.valueOf(num(input.get(1))));before.remove(Integer.valueOf(num(input.get(1))));List<Object>after=new ArrayList<>();inorder((TreeNode)actual,after);check(equal(before,after),"BST deletion values");return;}
        if(m.getReturnType()==void.class)actual=args[0];
        if(id==1){int[] a=(int[])actual;List<Object>n=list(input.get(0));check(a.length==2&&a[0]!=a[1]&&a[0]>=0&&a[1]>=0&&a[0]<n.size()&&a[1]<n.size()&&(long)num(n.get(a[0]))+num(n.get(a[1]))==num(input.get(1)),"Invalid pair");return;}
        if(id==5){String s=(String)actual,orig=(String)input.get(0);check(s.length()==String.valueOf(expected).length()&&orig.contains(s)&&new StringBuilder(s).reverse().toString().equals(s),"Not a longest palindrome");return;}
        if(id==162){int i=num(actual);List<Object>a=list(input.get(0));check(i>=0&&i<a.size()&&(i==0||num(a.get(i))>num(a.get(i-1)))&&(i+1==a.size()||num(a.get(i))>num(a.get(i+1))),"Not a peak");return;}
        if(id==210){topological((int[])actual,num(input.get(0)),list(input.get(1)),list(expected).isEmpty());return;}
        if(id==269){alien((String)actual,list(input.get(0)),String.valueOf(expected).isEmpty());return;}
        if(id==767){String a=(String)actual,s=(String)input.get(0);if(a.isEmpty()){check(String.valueOf(expected).isEmpty(),"Unexpected impossible");return;}check(charCounts(a).equals(charCounts(s)),"Wrong chars");for(int i=1;i<a.length();i++)check(a.charAt(i)!=a.charAt(i-1),"Equal adjacent chars");return;}
        if(id==451){String a=(String)actual,s=(String)input.get(0);Map<Character,Integer>cnt=charCounts(s);check(charCounts(a).equals(cnt),"Wrong frequency-sort chars");for(int i=1;i<a.length();i++)check(cnt.get(a.charAt(i-1))>=cnt.get(a.charAt(i)),"Frequency order");return;}
        if(in(id,26,27,80)){validatePrefix(id,args,input,num(actual),num(expected));return;}
        if(id==443){List<Object>before=list(input.get(0));StringBuilder b=new StringBuilder();for(int i=0;i<before.size();){int j=i+1;while(j<before.size()&&before.get(j).equals(before.get(i)))j++;b.append(before.get(i));if(j-i>1)b.append(j-i);i=j;}check(num(actual)==b.length(),"Compressed length");char[]a=(char[])args[0];for(int i=0;i<b.length();i++)check(a[i]==b.charAt(i),"Compressed prefix");return;}
        if(id==905){List<Object>a=list(canonical(actual));check(equal(unordered(a,false),unordered(input.get(0),false)),"Wrong elements");boolean odd=false;for(Object v:a){if((num(v)&1)==1)odd=true;else check(!odd,"Even after odd");}return;}
        if(id==114&&actual==null&&expected instanceof List&&list(expected).isEmpty())return;
        if(id==725){List<Object>a=list(canonical(actual));for(int k=0;k<a.size();k++)if(a.get(k)==null)a.set(k,new ArrayList<>());actual=a;}
        if(id==2099){int[]a=(int[])actual;List<Object>orig=list(input.get(0));int k=num(input.get(1));check(a.length==k,"Wrong subsequence length");int p=0;long sum=0;for(int v:a){while(p<orig.size()&&num(orig.get(p))!=v)p++;check(p<orig.size(),"Not a subsequence");p++;sum+=v;}int[]sorted=(int[])convert(input.get(0),int[].class);Arrays.sort(sorted);long best=0;for(int j=sorted.length-k;j<sorted.length;j++)best+=sorted[j];check(sum==best,"Subsequence sum not maximal");return;}
        if(id==932){int[]a=(int[])actual;int n=num(input.get(0));check(a.length==n,"Beautiful array size");int[]pos=new int[n+1];Arrays.fill(pos,-1);for(int k=0;k<n;k++){check(a[k]>=1&&a[k]<=n&&pos[a[k]]<0,"Not a permutation");pos[a[k]]=k;}for(int i=0;i<n;i++)for(int j=i+1;j<n;j++)if(((a[i]+a[j])&1)==0){int k=pos[(a[i]+a[j])/2];check(!(i<k&&k<j),"Arithmetic progression");}return;}
        if(id==1111){String seq=(String)input.get(0);int[]a=(int[])actual;check(a.length==seq.length(),"Split length");int[]depth=new int[2];int max=0,orig=0,origMax=0;for(int k=0;k<a.length;k++){check(a[k]==0||a[k]==1,"Invalid group");int delta=seq.charAt(k)=='('?1:-1;depth[a[k]]+=delta;orig+=delta;origMax=Math.max(origMax,orig);check(depth[a[k]]>=0,"Invalid parentheses group");max=Math.max(max,depth[a[k]]);}check(depth[0]==0&&depth[1]==0&&max<=(origMax+1)/2,"Split depth not optimal");return;}
        if(id==190)actual=Integer.toUnsignedLong(num(actual));
        if(id==368){List<Object>a=list(canonical(actual));check(a.size()==list(expected).size(),"Subset size");for(int i=0;i<a.size();i++){check(list(input.get(0)).contains(Long.valueOf(num(a.get(i)))),"Subset member");for(int j=0;j<i;j++)check(num(a.get(i))%num(a.get(j))==0||num(a.get(j))%num(a.get(i))==0,"Not divisible");}return;}
        if(in(id,15,18,39,40,49,77,78,90,216,249)){actual=unordered(actual,true);expected=unordered(expected,true);}
        else if(in(id,241,260,1520,3211,508,2150,1948,491,587,599,3289,967,472,2456,17,22,46,47,51,93,95,126,131,140,187,212,229,247,257,282,301,347,349,350,373,417,442,448,652,721,784,797,863,973,1110,1233)){actual=unordered(actual,false);expected=unordered(expected,false);}
        else if(id==2215){List<Object>a=list(canonical(actual)),e=list(expected);actual=Arrays.asList(unordered(a.get(0),false),unordered(a.get(1),false));expected=Arrays.asList(unordered(e.get(0),false),unordered(e.get(1),false));}
        if(actual==null&&expected instanceof List&&list(expected).isEmpty()&&(m.getReturnType()==ListNode.class||m.getReturnType()==TreeNode.class))return;
        if(id==776){List<Object>a=list(canonical(actual));for(int j=0;j<a.size();j++)if(a.get(j)==null)a.set(j,new ArrayList<>());actual=a;}
        if(in(id,1304,2178,742,969,2392,358,3669,280,1980,1203,411,1054,2028,984) && extraValid(id,input,actual,expected))return;
        check(equal(actual,expected),"expected="+MiniJson.stringify(expected)+" actual="+MiniJson.stringify(canonical(actual)));
    }

    private static List<Object> nodeLevel(Node root,boolean chars){
        List<Object> out=new ArrayList<>();ArrayDeque<Node> q=new ArrayDeque<>();if(root==null)return out;
        out.add(chars?String.valueOf((char)root.val):root.val);q.add(root);
        while(!q.isEmpty()){Node n=q.remove();for(Node v:new Node[]{n.left,n.right}){if(v==null)out.add(null);else{out.add(chars?String.valueOf((char)v.val):v.val);q.add(v);}}}
        while(!out.isEmpty()&&out.get(out.size()-1)==null)out.remove(out.size()-1);return out;
    }
    private static Node exprTree(List<Object> values){List<Object>a=new ArrayList<>();for(Object x:values)a.add(x==null?null:(int)x.toString().charAt(0));return nodeTree(a);}
    private static Object nestedData(NestedInteger n){if(n.isInteger())return n.getInteger();List<Object>out=new ArrayList<>();for(NestedInteger h:n.getList())out.add(nestedData(h));return out;}
    private static PolyNode poly(Object in){PolyNode d=new PolyNode(),tail=d;for(Object z:list(in)){List<Object>a=list(z);tail.next=new PolyNode(num(a.get(0)),num(a.get(1)));tail=tail.next;}return d.next;}
    private static RopeTreeNode rope(List<Object>a){if(a.isEmpty())return null;List<RopeTreeNode> nodes=new ArrayList<>();for(Object x:a){RopeTreeNode n=null;if(x!=null){n=new RopeTreeNode();if(x instanceof Number)n.len=num(x);else n.val=x.toString();}nodes.add(n);}int j=1;for(RopeTreeNode n:nodes){if(n==null)continue;if(j<nodes.size())n.left=nodes.get(j++);if(j<nodes.size())n.right=nodes.get(j++);}return nodes.get(0);}
    /** 用每道交互题的入口约定构造共享节点、公开 API 或只读数据源。 */
    private static boolean extendedPlatform(int id,Class<?>type,String name,List<Object>x,Object expected)throws Exception{
        if(!in(id,281,1237,1236,1634,2689,157,158,1628,1810,1612,1597,385,510,1602,285,1644,1660,1379,1666,589,429,559,1522,1490,1506,1485))return false;
        if(id==281){Object it=make(type,new Object[]{convert(x.get(0),new ArrayList<Integer>(){}.getClass().getGenericSuperclass()),convert(x.get(1),new ArrayList<Integer>(){}.getClass().getGenericSuperclass())});List<Object>a=new ArrayList<>();while((boolean)method(type,"hasNext").invoke(it))a.add(method(type,"next").invoke(it));check(equal(a,expected),"Iterator order");return true;}
        Object obj=make(type,new Object[0]);Method m=method(type,name);Object got=null;
        if(id==157||id==158){Reader4.source=(String)x.get(0);Reader4.cursor=0;List<Object> counts=new ArrayList<>();StringBuilder sb=new StringBuilder();
            for(Object size:id==157?Arrays.asList(x.get(1)):list(x.get(1))){int k=num(size);char[] buf=new char[Math.max(4,k)];int n=num(m.invoke(obj,buf,k));counts.add(n);sb.append(buf,0,n);}
            check(Reader4.source.startsWith(sb.toString()),"Buffered read content");got=id==157?counts.get(0):counts;
        }else if(id==1237){got=m.invoke(obj,new CustomFunction(num(x.get(0))),num(x.get(1)));check(equal(unordered(got,false),unordered(expected,false)),"CustomFunction pairs");return true;
        }else if(id==1236){List<Object>urls=list(x.get(0));Map<String,List<String>> links=new HashMap<>();for(Object edge:list(x.get(1))){List<Object>e=list(edge);links.computeIfAbsent((String)urls.get(num(e.get(0))),k->new ArrayList<>()).add((String)urls.get(num(e.get(1))));}HtmlParser parser=u->links.getOrDefault(u,Collections.emptyList());String start=x.get(2).toString();got=m.invoke(obj,start,parser);check(equal(unordered(got,false),unordered(expected,false)),"Crawled URLs");return true;
        }else if(id==1634){PolyNode v=(PolyNode)m.invoke(obj,poly(x.get(0)),poly(x.get(1)));List<Object> pairs=new ArrayList<>();for(;v!=null;v=v.next)pairs.add(Arrays.asList(v.coefficient,v.power));got=pairs;
        }else if(id==2689){got=String.valueOf(m.invoke(obj,rope(list(x.get(0))),num(x.get(1))));
        }else if(id==1628){Object expr=m.invoke(obj,new Object[]{convert(x.get(0),String[].class)});got=method(expr.getClass(),"evaluate").invoke(expr);
        }else if(id==1810){got=m.invoke(obj,new GridMaster((int[][])convert(x.get(0),int[][].class),num(x.get(1)),num(x.get(2)),num(x.get(3)),num(x.get(4))));
        }else if(id==1612){got=m.invoke(obj,exprTree(list(x.get(0))),exprTree(list(x.get(1))));
        }else if(id==1597){got=nodeLevel((Node)m.invoke(obj,x.get(0)),true);
        }else if(id==385){got=nestedData((NestedInteger)m.invoke(obj,x.get(0)));
        }else if(id==510){Node root=nodeTree(list(x.get(0)));Node a=(Node)m.invoke(obj,find(root,num(x.get(1))));got=a==null?null:a.val;
        }else if(id==1602||id==285){TreeNode t=tree(list(x.get(0)));TreeNode a=(TreeNode)m.invoke(obj,t,find(t,num(x.get(1))));got=a==null?null:a.val;
        }else if(id==1644){TreeNode t=tree(list(x.get(0))),a=find(t,num(x.get(1))),b=find(t,num(x.get(2)));TreeNode g=(TreeNode)m.invoke(obj,t,a==null?new TreeNode(num(x.get(1))):a,b==null?new TreeNode(num(x.get(2))):b);got=g==null?null:g.val;
        }else if(id==1660){TreeNode t=tree(list(x.get(0)));find(t,num(x.get(1))).right=find(t,num(x.get(2)));got=m.invoke(obj,t);
        }else if(id==1379){TreeNode t=tree(list(x.get(0))),clone=tree(list(x.get(0)));TreeNode goal=find(t,num(x.get(1)));check(m.invoke(obj,t,clone,goal)==find(clone,goal.val),"Clone node identity");return true;
        }else if(id==1666){Node t=nodeTree(list(x.get(0)));got=nodeLevel((Node)m.invoke(obj,t,find(t,num(x.get(1)))),false);
        }else if(id==1485){List<Object>raw=list(x.get(0)),vals=new ArrayList<>();for(Object a:raw)vals.add(a==null?null:list(a).get(0));Node root=nodeTree(vals);List<Node> nodes=new ArrayList<>();nodes.add(root);for(int k=0;k<nodes.size()&&nodes.size()<raw.size();k++){Node n=nodes.get(k);if(n!=null){nodes.add(n.left);nodes.add(n.right);}}for(int k=0;k<raw.size();k++)if(raw.get(k)!=null){Object to=list(raw.get(k)).get(1);nodes.get(k).random=to==null?null:nodes.get(num(to));}
            Object result=m.invoke(obj,root);List<Object>copied=new ArrayList<>();copied.add(result);for(int k=0;k<copied.size()&&copied.size()<raw.size();k++){Object n=copied.get(k);if(n!=null){copied.add(n.getClass().getField("left").get(n));copied.add(n.getClass().getField("right").get(n));}}
            List<Object> rep=new ArrayList<>();for(int k=0;k<raw.size();k++){Object n=copied.get(k);if(n==null){rep.add(null);continue;}check(!nodes.contains(n),"Shallow clone");Object rand=n.getClass().getField("random").get(n);rep.add(Arrays.asList(n.getClass().getField("val").get(n),rand==null?null:copied.indexOf(rand)));}got=rep;
        }else {Node r=nary(list(x.get(0)));if(id==1506){List<Node>all=new ArrayList<>();all.add(r);for(int k=0;k<all.size();k++)all.addAll(all.get(k).children);check(m.invoke(obj,all)==r,"N-ary root");return true;}
             got=m.invoke(obj,r);if(id==1490){check(got!=r&&equal(naryData((Node)got),naryData(r)),"N-ary clone");return true;}}
        check(equal(got,expected),"expected="+MiniJson.stringify(expected)+" actual="+MiniJson.stringify(canonical(got)));return true;
    }
    private static boolean extraValid(int id,List<Object>x,Object raw,Object e){
        Object g=canonical(raw);if(equal(g,e))return true;
        if(id==984){String a=(String)g;return a.length()==num(x.get(0))+num(x.get(1))&&a.chars().filter(c->c=='a').count()==num(x.get(0))&&!a.contains("aaa")&&!a.contains("bbb");}
        if(id==1980){String a=(String)g;return a.matches("[01]{"+list(x.get(0)).size()+"}")&&!list(x.get(0)).contains(a);}
        if(id==358){String a=(String)g;Map<Character,Integer>last=new HashMap<>();if(!charCounts(a).equals(charCounts((String)x.get(0))))return false;for(int j=0;j<a.length();j++){Integer k=last.put(a.charAt(j),j);if(k!=null&&j-k<num(x.get(1)))return false;}return true;}
        if(id==411){String a=(String)g,t=(String)x.get(0);if(!matchesAbbr(a,t))return false;for(Object w:list(x.get(1)))if(matchesAbbr(a,(String)w))return false;return a.replaceAll("[0-9]+","#").length()==e.toString().replaceAll("[0-9]+","#").length();}
        if(id==742){TreeNode root=tree(list(x.get(0)));Map<TreeNode,TreeNode>up=new HashMap<>();collectParents(root,null,up);Set<TreeNode>seen=new HashSet<>();List<TreeNode>front=Arrays.asList(find(root,num(x.get(1))));while(!front.isEmpty()){List<TreeNode>next=new ArrayList<>();Set<Integer>leaves=new HashSet<>();for(TreeNode n:front){if(!seen.add(n))continue;if(n.left==null&&n.right==null)leaves.add(n.val);for(TreeNode z:new TreeNode[]{n.left,n.right,up.get(n)})if(z!=null&&!seen.contains(z))next.add(z);}if(!leaves.isEmpty())return leaves.contains(num(g));front=next;}return false;}
        int[] a;if(id==2392){int n=num(x.get(0));int[][] grid=(int[][])raw;if(grid.length!=n)return false;int[][]p=new int[n+1][2];Set<Integer>seen=new HashSet<>();for(int r=0;r<n;r++){if(grid[r].length!=n)return false;for(int c=0;c<n;c++)if(grid[r][c]!=0){int v=grid[r][c];if(v<1||v>n||!seen.add(v))return false;p[v]=new int[]{r,c};}}if(seen.size()!=n)return false;for(int d=0;d<2;d++)for(Object o:list(x.get(d+1))){List<Object>z=list(o);if(p[num(z.get(0))][d]>=p[num(z.get(1))][d])return false;}return true;}
        a=(int[])convert(g,int[].class);Set<Integer>set=new HashSet<>();long sum=0;for(int n:a){set.add(n);sum+=n;}
        if(id==1304)return a.length==num(x.get(0))&&set.size()==a.length&&sum==0;
        if(id==2178)return a.length==list(e).size()&&sum==((Number)x.get(0)).longValue()&&set.size()==a.length&&Arrays.stream(a).allMatch(v->v>0&&(v&1)==0);
        if(id==2028)return a.length==num(x.get(2))&&Arrays.stream(a).allMatch(t->t>=1&&t<=6)&&sum+list(x.get(0)).stream().mapToInt(t->num(t)).sum()==num(x.get(1))*(a.length+list(x.get(0)).size());
        if(id==3669){long prod=1;for(int v:a){if(v<=0)return false;prod*=v;}int[] b=(int[])convert(e,int[].class);Arrays.sort(a);Arrays.sort(b);return a.length==num(x.get(1))&&prod==num(x.get(0))&&a[a.length-1]-a[0]==b[b.length-1]-b[0];}
        if(id==969){int[] b=(int[])convert(x.get(0),int[].class);if(a.length>b.length*10)return false;for(int k:a){if(k<1||k>b.length)return false;for(int l=0,r=k-1;l<r;l++,r--){int t=b[l];b[l]=b[r];b[r]=t;}}for(int k=1;k<b.length;k++)if(b[k-1]>b[k])return false;return true;}
        if(id==1203){int n=num(x.get(0));if(n!=a.length||set.size()!=n)return false;int[]pos=new int[n];for(int j=0;j<n;j++){if(a[j]<0||a[j]>=n)return false;pos[a[j]]=j;}Set<Integer>closed=new HashSet<>();int prev=Integer.MIN_VALUE;List<Object>groups=list(x.get(2)),deps=list(x.get(3));for(int v:a){for(Object dep:list(deps.get(v)))if(pos[num(dep)]>=pos[v])return false;int gg=num(groups.get(v));if(gg<0)gg=-1-v;if(gg!=prev){if(!closed.add(gg))return false;prev=gg;}}return true;}
        if(!equal(unordered(g,false),unordered(x.get(0),false)))return false;
        for(int j=1;j<a.length;j++){if(id==1054&&a[j]==a[j-1]||id==280&&((j%2==1&&a[j-1]>a[j])||(j%2==0&&a[j-1]<a[j])))return false;}return true;
    }
    private static boolean matchesAbbr(String a,String w){int i=0,j=0;while(i<a.length()){char c=a.charAt(i++);if(Character.isDigit(c)){if(c=='0')return false;int n=c-'0';while(i<a.length()&&Character.isDigit(a.charAt(i)))n=10*n+(a.charAt(i++)-'0');j+=n;}else if(j>=w.length()||w.charAt(j++)!=c)return false;}return j==w.length();}
    private static void collectParents(TreeNode n,TreeNode p,Map<TreeNode,TreeNode> m){if(n!=null){m.put(n,p);collectParents(n.left,n,m);collectParents(n.right,n,m);}}
    private static void validatePrefix(int id,Object[]args,List<Object>input,int size,int expected){
        check(size==expected,"Wrong returned length");List<Object>want=new ArrayList<>();Map<Integer,Integer>counts=new HashMap<>();for(Object o:list(input.get(0))){int n=num(o);if(id==27){if(n!=num(input.get(1)))want.add(n);}else{int k=counts.getOrDefault(n,0);if(k<(id==80?2:1))want.add(n);counts.put(n,k+1);}}
        int[]a=(int[])args[0];List<Object>got=new ArrayList<>();for(int i=0;i<size;i++)got.add(a[i]);check(equal(id==27?unordered(got,false):got,id==27?unordered(want,false):want),"Wrong modified prefix");
    }
    private static Map<Character,Integer>charCounts(String s){Map<Character,Integer>m=new HashMap<>();for(char c:s.toCharArray())m.put(c,m.getOrDefault(c,0)+1);return m;}
    private static void topological(int[]a,int n,List<Object>edges,boolean impossible){
        if(a.length==0){check(impossible,"Unexpected empty order");return;}check(a.length==n,"Missing courses");int[]pos=new int[n];Arrays.fill(pos,-1);for(int i=0;i<n;i++){check(a[i]>=0&&a[i]<n&&pos[a[i]]==-1,"Duplicate course");pos[a[i]]=i;}for(Object x:edges){List<Object>e=list(x);check(pos[num(e.get(1))]<pos[num(e.get(0))],"Prerequisite violated");}
    }
    private static void alien(String result,List<Object>words,boolean impossible){
        if(result.isEmpty()){check(impossible,"Unexpected empty alphabet");return;}Set<Character>chars=new HashSet<>();for(Object w:words)for(char c:((String)w).toCharArray())chars.add(c);check(result.length()==chars.size(),"Alphabet size");Map<Character,Integer>pos=new HashMap<>();for(int i=0;i<result.length();i++)pos.put(result.charAt(i),i);check(pos.keySet().equals(chars),"Alphabet members");for(int i=1;i<words.size();i++){String a=(String)words.get(i-1),b=(String)words.get(i);int j=0;while(j<Math.min(a.length(),b.length())&&a.charAt(j)==b.charAt(j))j++;if(j==Math.min(a.length(),b.length()))check(a.length()<=b.length(),"Invalid prefix");else check(pos.get(a.charAt(j))<pos.get(b.charAt(j)),"Invalid character order");}
    }
    private static void inorder(TreeNode n,List<Object>a){if(n!=null){inorder(n.left,a);a.add(n.val);inorder(n.right,a);}}
    private static int balanced(TreeNode n){if(n==null)return 0;int a=balanced(n.left),b=balanced(n.right);check(Math.abs(a-b)<=1,"Not balanced");return Math.max(a,b)+1;}
    private static Set<Node>nodeChain(Node n){Set<Node>s=Collections.newSetFromMap(new IdentityHashMap<Node,Boolean>());while(n!=null){check(s.add(n),"Unexpected cycle");n=n.next;}return s;}
    private static Object randomData(Node n){List<Node>a=new ArrayList<>();Map<Node,Integer>index=new IdentityHashMap<>();for(Node p=n;p!=null;p=p.next){index.put(p,a.size());a.add(p);}List<Object>out=new ArrayList<>();for(Node p:a)out.add(Arrays.asList(p.val,p.random==null?null:index.get(p.random)));return out;}
    private static Object graphData(Node root){if(root==null)return new ArrayList<>();Map<Integer,Node>ns=new TreeMap<>();Queue<Node>q=new ArrayDeque<>();q.offer(root);ns.put(root.val,root);while(!q.isEmpty())for(Node v:q.poll().neighbors)if(!ns.containsKey(v.val)){ns.put(v.val,v);q.offer(v);}List<Object>out=new ArrayList<>();for(Node n:ns.values()){List<Integer>a=new ArrayList<>();for(Node v:n.neighbors)a.add(v.val);Collections.sort(a);out.add(a);}return out;}
    private static void verifyNext(Node root){if(root==null)return;Queue<Node>q=new ArrayDeque<>();q.offer(root);while(!q.isEmpty()){Node prev=null;for(int k=q.size();k>0;k--){Node n=q.poll();if(prev!=null)check(prev.next==n,"Broken next link");prev=n;if(n.left!=null)q.offer(n.left);if(n.right!=null)q.offer(n.right);}check(prev.next==null,"Last next must be null");}}
    private static void paint(QuadNode n,int[][]a,int r,int c,int size){check(n!=null,"Missing quad node");if(n.isLeaf){for(int i=r;i<r+size;i++)for(int j=c;j<c+size;j++)a[i][j]=n.val?1:0;return;}int h=size/2;check(h>0,"Nonleaf at unit cell");paint(n.topLeft,a,r,c,h);paint(n.topRight,a,r,c+h,h);paint(n.bottomLeft,a,r+h,c,h);paint(n.bottomRight,a,r+h,c+h,h);}
    private static Node multiLevel(List<Object>a){
        if(a.isEmpty())return null;
        // LeetCode flat representation: next level starts after null; leading nulls select the parent.
        int i=0;Node head=null,tail=null;List<Node>level=new ArrayList<>();
        while(i<a.size()&&a.get(i)!=null){Node n=new Node(num(a.get(i++)));if(head==null)head=n;else{tail.next=n;n.prev=tail;}tail=n;level.add(n);}
        while(i<a.size()){i++;int offset=0;while(i<a.size()&&a.get(i)==null){offset++;i++;}if(i>=a.size())break;check(offset<level.size(),"Bad multilevel encoding");Node parent=level.get(offset);List<Node>nextLevel=new ArrayList<>();Node prev=null;while(i<a.size()&&a.get(i)!=null){Node n=new Node(num(a.get(i++)));if(prev==null)parent.child=n;else{prev.next=n;n.prev=prev;}prev=n;nextLevel.add(n);}level=nextLevel;}
        return head;
    }
    private static Object multiData(Node n){List<Object>a=new ArrayList<>();Node prev=null;Set<Node>s=new HashSet<>();while(n!=null){check(s.add(n)&&n.prev==prev&&n.child==null,"Invalid flattened pointers");a.add(n.val);prev=n;n=n.next;}return a;}
    private static void nestedTest(Class<?>type,List<Object>input,Object expected)throws Exception{
        List<NestedInteger>ns=new ArrayList<>();for(Object x:list(input.get(0)))ns.add(new NestedValue(x));Object obj=make(type,new Object[]{ns});List<Object>out=new ArrayList<>();while((Boolean)method(type,"hasNext").invoke(obj)){check((Boolean)method(type,"hasNext").invoke(obj),"hasNext must be idempotent");out.add(method(type,"next").invoke(obj));}check(equal(out,expected),"Nested iterator sequence");
    }
    private static void roundTrip(int id,Class<?>type,List<Object>input)throws Exception{
        Object codec=make(type,new Object[0]);if(id==428){Node r=nary(list(input.get(0)));Object encoded=method(type,"serialize").invoke(codec,r);Object decoded=method(type,"deserialize").invoke(codec,encoded);check(equal(naryData((Node)decoded),naryData(r)),"Nary tree round trip");}else if(id==297||id==449){TreeNode r=tree(list(input.get(0)));Object encoded=method(type,"serialize").invoke(codec,r);Object decoded=method(type,"deserialize").invoke(codec,encoded);check(equal(decoded,r),"Tree round trip");}else if(id==535){String u=(String)input.get(0);Object encoded=method(type,"encode").invoke(codec,u);check(equal(method(type,"decode").invoke(codec,encoded),u),"URL round trip");}else{Object encoded=method(type,"encode").invoke(codec,new ArrayList<>(list(input.get(0))));Object decoded=method(type,"decode").invoke(codec,encoded);check(equal(decoded,input.get(0)),"String round trip");}
    }
    private static Node nary(List<Object>a){if(a.isEmpty()||a.get(0)==null)return null;Node root=new Node(num(a.get(0)));Queue<Node>q=new ArrayDeque<>();q.offer(root);int i=1;if(i<a.size()&&a.get(i)==null)i++;while(!q.isEmpty()&&i<a.size()){Node p=q.poll();while(i<a.size()&&a.get(i)!=null){Node c=new Node(num(a.get(i++)));p.children.add(c);q.offer(c);}i++;}return root;}
    private static Object naryData(Node root){if(root==null)return null;List<Object>a=new ArrayList<>();a.add(root.val);List<Object>children=new ArrayList<>();for(Node c:root.children)children.add(naryData(c));a.add(children);return a;}
    private static void sparseTest(Class<?>type,List<Object>input,Object expected)throws Exception{
        Object a=make(type,new Object[]{convert(input.get(0),int[].class)}),b=make(type,new Object[]{convert(input.get(1),int[].class)});
        check(equal(method(type,"dotProduct").invoke(a,b),expected),"Sparse dot product");
    }
    private static void design(int id,Class<?>type,List<Object>input,Object expected)throws Exception{
        List<Object>ops=list(input.get(0)),allArgs=list(input.get(1));List<Object>expectedList=list(expected);List<Object>first=list(allArgs.get(0));Constructor<?>ctor=null;for(Constructor<?>c:type.getDeclaredConstructors())if(c.getParameterTypes().length==first.size()){ctor=c;break;}check(ctor!=null,"Constructor arity");Object[]args=new Object[first.size()];Type[]types=ctor.getGenericParameterTypes();for(int i=0;i<args.length;i++)args[i]=convert(first.get(i),types[i]);ctor.setAccessible(true);Object obj=ctor.newInstance(args);Map<Integer,Integer>present=new HashMap<>();
        for(int i=1;i<ops.size();i++){
            String op=(String)ops.get(i);Method m=method(type,op);List<Object>aa=list(allArgs.get(i));Object[]aa2=new Object[aa.size()];Type[]tt=m.getGenericParameterTypes();for(int k=0;k<aa.size();k++)aa2[k]=convert(aa.get(k),tt[k]);Object actual=m.invoke(obj,aa2);
            if(id==710&&op.equals("pick")){int r=num(actual);check(r>=0 && r<num(first.get(0)) && !list(first.get(1)).contains((long)r),"Blacklisted sample");continue;}
            if(id==497&&op.equals("pick")){int[] xy=(int[])actual;boolean legal=false;for(Object rect:list(first.get(0))){List<Object>b=list(rect);if(num(b.get(0))<=xy[0]&&xy[0]<=num(b.get(2))&&num(b.get(1))<=xy[1]&&xy[1]<=num(b.get(3)))legal=true;}check(legal,"Outside the sampled rectangles");continue;}
            if(id==384){if(op.equals("reset"))check(equal(actual,first.get(0)),"reset changed input");else check(equal(unordered(actual,false),unordered(first.get(0),false)),"shuffle not permutation");continue;}
            if(id==398){int idx=num(actual);List<Object>a=list(first.get(0));check(idx>=0&&idx<a.size()&&num(a.get(idx))==num(aa.get(0)),"pick invalid index");continue;}
            if(id==382){check(list(first.get(0)).contains(Long.valueOf(num(actual))),"getRandom not in list");continue;}
            if(in(id,380,381)){
                if(op.equals("insert")&&(id==381||Boolean.TRUE.equals(actual))){int v=num(aa.get(0));present.put(v,present.getOrDefault(v,0)+1);}
                if(op.equals("remove")&&Boolean.TRUE.equals(actual)){int v=num(aa.get(0));int count=present.get(v)-1;if(count==0)present.remove(v);else present.put(v,count);}
                if(op.equals("getRandom")){check(present.containsKey(num(actual)),"Random value outside current multiset");continue;}
            }
            if(id==528&&op.equals("pickIndex")){int r=num(actual);List<Object>w=list(first.get(0));check(r>=0&&r<w.size()&&num(w.get(r))>0,"Invalid weighted index");continue;}
            check(equal(actual,expectedList.get(i)),"Operation "+op+" expected="+MiniJson.stringify(expectedList.get(i))+" actual="+MiniJson.stringify(canonical(actual)));
        }
    }
    private static final class NestedValue extends NestedInteger{
        final Integer value;final List<NestedInteger>children;
        NestedValue(Object x){if(x instanceof Number){value=num(x);children=null;}else{value=null;children=new ArrayList<>();for(Object v:list(x))children.add(new NestedValue(v));}}
        public boolean isInteger(){return value!=null;}public Integer getInteger(){return value;}public List<NestedInteger>getList(){return children;}
    }
    private static void robotTest(Class<?>type,List<Object>input)throws Exception{
        int[][]room=(int[][])convert(input.get(0),int[][].class);int r=input.size()>1?num(input.get(1)):0,c=input.size()>2?num(input.get(2)):0;MockRobot robot=new MockRobot(room,r,c);method(type,"cleanRoom").invoke(make(type,new Object[0]),robot);check(robot.cleaned.equals(robot.reachable()),"Robot did not clean all reachable cells");
    }
    private static final class MockRobot implements Robot{
        final int[][]room;final int startR,startC;int r,c,dir;final Set<String>cleaned=new HashSet<>();final int[]dr={-1,0,1,0},dc={0,1,0,-1};
        MockRobot(int[][]room,int r,int c){this.room=room;this.r=r;this.c=c;startR=r;startC=c;}
        public boolean move(){int nr=r+dr[dir],nc=c+dc[dir];if(nr<0||nr>=room.length||nc<0||nc>=room[0].length||room[nr][nc]==0)return false;r=nr;c=nc;return true;}
        public void turnLeft(){dir=(dir+3)%4;}public void turnRight(){dir=(dir+1)%4;}public void clean(){cleaned.add(r+","+c);}
        Set<String>reachable(){Set<String>s=new HashSet<>();Queue<int[]>q=new ArrayDeque<>();q.offer(new int[]{startR,startC});s.add(startR+","+startC);while(!q.isEmpty()){int[]p=q.poll();for(int k=0;k<4;k++){int a=p[0]+dr[k],b=p[1]+dc[k];if(a>=0&&a<room.length&&b>=0&&b<room[0].length&&room[a][b]!=0&&s.add(a+","+b))q.offer(new int[]{a,b});}}return s;}
    }
}
