package com.day2;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import com.google.common.collect.LinkedHashMultimap;

public class LearnJava {

//	Data Table
//	-------------

	public static void main(String[] args) {

//		1d without header

		List<String> li = new LinkedList<String>();
		li.add("mukesh");
		li.add("mukesh@gmail.com");
		li.add("998877665");

		System.out.println(li.get(1));

//		1d with header

		Map<String, String> map = new LinkedHashMap<String, String>();
		map.put("name", "mukesh");
		map.put("email", "mukesh@gmail.com");
		map.put("mobile", "9988776655");

		System.out.println(map.get("name"));

//		2d without header

		List<List<String>> li2 = new ArrayList<List<String>>();

		List<String> l1 = new ArrayList<String>();
		l1.add("mukesh");
		l1.add("mukesh@gmail.com");
		l1.add("998877665");

		List<String> l2 = new ArrayList<String>();
		l2.add("dinesh");
		l2.add("dinesh@gmail.com");
		l2.add("998877665");

		List<String> l3 = new ArrayList<String>();
		l3.add("sudha");
		l3.add("sudha@gmail.com");
		l3.add("998877665");

		li2.add(l1); // 0
		li2.add(l2); // 1
		li2.add(l3); // 2

//		System.out.println(li2.get(1).get(1));

		List<String> list = li2.get(2);
		String string = list.get(2);
		System.out.println(string);

//		2d with headers
		List<Map<String, String>> map2 = new LinkedList<Map<String, String>>();

		Map<String, String> m1 = new LinkedHashMap<String, String>();
		m1.put("name", "mukesh");
		m1.put("email", "mukesh@gmail.com");
		m1.put("mobile", "9988776655");

		Map<String, String> m2 = new LinkedHashMap<String, String>();
		m2.put("name", "dinesh");
		m2.put("email", "dinesh@gmail.com");
		m2.put("mobile", "9988776655");

		Map<String, String> m3 = new LinkedHashMap<String, String>();
		m3.put("name", "sudha");
		m3.put("email", "sudha@gmail.com");
		m3.put("mobile", "9988776655");

		map2.add(m1);
		map2.add(m2);
		map2.add(m3);

//		System.out.println(map2);

		System.out.println(map2.get(1).get("email"));

		Map<String, String> map3 = map2.get(1);
		String string2 = map3.get("email");
		System.out.println(string2);

	}

}
