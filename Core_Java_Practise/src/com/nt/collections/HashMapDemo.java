package com.nt.collections;

import java.util.HashMap;
import java.util.HashSet;

public class HashMapDemo {

	public static void main(String[] args) {
		HashMap h = new HashMap();
		h.put("name", "swaraj");
		h.put("rollno",101);
		h.put("marks" ,75.62);
		h.put("age", 21);
		h.put(null, null);
		h.put(101, null);
		System.out.println(h);
	}
}
