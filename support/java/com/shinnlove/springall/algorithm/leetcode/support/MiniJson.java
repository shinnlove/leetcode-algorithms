package com.shinnlove.springall.algorithm.leetcode.support;

import java.util.*;

/** 本地样例读取器，不属于题目算法；无需第三方 JSON 依赖。 */
public final class MiniJson {
    private final String text;
    private int pos;
    private MiniJson(String text) { this.text=text; }
    public static Object parse(String text) { MiniJson p=new MiniJson(text); Object v=p.value();p.space();if(p.pos!=text.length())throw new IllegalArgumentException("Trailing JSON at "+p.pos);return v; }
    private void space(){while(pos<text.length()&&Character.isWhitespace(text.charAt(pos)))pos++;}
    private Object value(){
        space();char c=text.charAt(pos);
        if(c=='"')return string();
        if(c=='['){pos++;List<Object>a=new ArrayList<>();space();if(text.charAt(pos)==']'){pos++;return a;}while(true){a.add(value());space();char x=text.charAt(pos++);if(x==']')return a;if(x!=',')throw new IllegalArgumentException("array");}}
        if(c=='{'){pos++;Map<String,Object>m=new LinkedHashMap<>();space();if(text.charAt(pos)=='}'){pos++;return m;}while(true){space();String k=string();space();if(text.charAt(pos++)!=':')throw new IllegalArgumentException("object");m.put(k,value());space();char x=text.charAt(pos++);if(x=='}')return m;if(x!=',')throw new IllegalArgumentException("object separator");}}
        if(text.startsWith("true",pos)){pos+=4;return true;}
        if(text.startsWith("false",pos)){pos+=5;return false;}
        if(text.startsWith("null",pos)){pos+=4;return null;}
        int start=pos;while(pos<text.length()&&"-+0123456789.eE".indexOf(text.charAt(pos))>=0)pos++;
        String n=text.substring(start,pos);if(n.indexOf('.')>=0||n.indexOf('e')>=0||n.indexOf('E')>=0)return Double.valueOf(n);return Long.valueOf(n);
    }
    private String string(){
        if(text.charAt(pos++)!='"')throw new IllegalArgumentException("string");StringBuilder b=new StringBuilder();
        while(true){char c=text.charAt(pos++);if(c=='"')return b.toString();if(c!='\\'){b.append(c);continue;}c=text.charAt(pos++);switch(c){case 'n':b.append('\n');break;case 'r':b.append('\r');break;case 't':b.append('\t');break;case 'b':b.append('\b');break;case 'f':b.append('\f');break;case 'u':b.append((char)Integer.parseInt(text.substring(pos,pos+4),16));pos+=4;break;default:b.append(c);}}
    }
    public static String stringify(Object x){
        if(x==null)return "null";if(x instanceof String||x instanceof Character)return "\""+String.valueOf(x).replace("\\","\\\\").replace("\"","\\\"").replace("\n","\\n").replace("\r","\\r").replace("\t","\\t")+"\"";
        if(x instanceof Number||x instanceof Boolean)return String.valueOf(x);
        if(x instanceof Map){StringBuilder b=new StringBuilder("{");for(Object o:((Map<?,?>)x).entrySet()){Map.Entry<?,?>e=(Map.Entry<?,?>)o;if(b.length()>1)b.append(',');b.append(stringify(e.getKey())).append(':').append(stringify(e.getValue()));}return b.append('}').toString();}
        if(x instanceof Iterable){StringBuilder b=new StringBuilder("[");for(Object v:(Iterable<?>)x){if(b.length()>1)b.append(',');b.append(stringify(v));}return b.append(']').toString();}
        if(x.getClass().isArray()){List<Object>a=new ArrayList<>();for(int i=0;i<java.lang.reflect.Array.getLength(x);i++)a.add(java.lang.reflect.Array.get(x,i));return stringify(a);}
        return String.valueOf(x);
    }
}
