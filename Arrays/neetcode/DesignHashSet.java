package com.takeyouforward.Arrays.neetcode;

import java.util.ArrayList;
import java.util.List;

public class DesignHashSet {
    public static void main(String[] args) {
        MyHashSet obj = new MyHashSet();
        obj.add(10);
        obj.add(20);
        obj.remove(10);
        obj.contains(10);
        System.out.println(obj.toString());
    }
}

class MyHashSet {
    private List<Integer> data;
    public MyHashSet(){
        data = new ArrayList<>();
    }

    public void add(int key) {
        if (!data.contains(key)){
            data.add(key);
        }
    }
    public void remove(int key){
        data.remove(Integer.valueOf(key));
    }

    public boolean contains(int key){
        return data.contains(key);
    }
}
