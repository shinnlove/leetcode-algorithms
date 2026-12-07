package com.shinnlove.springall.algorithm.leetcode.support;
import java.util.*;
public class Master {
 private final String secret;private final Set<String> words;private final int limit;
 public int calls;public boolean found;
 public Master(String secret,String[] words,int limit){this.secret=secret;this.words=new HashSet<>(Arrays.asList(words));this.limit=limit;}
 public int guess(String word){if(++calls>limit)throw new AssertionError("Master call limit exceeded");if(!words.contains(word))return -1;int same=0;for(int i=0;i<secret.length();i++)if(word.charAt(i)==secret.charAt(i))same++;if(same==secret.length())found=true;return same;}
}
