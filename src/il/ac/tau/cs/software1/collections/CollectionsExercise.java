package il.ac.tau.cs.software1.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Comparator;
import java.util.Collections;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Integer> res = new HashMap<>();
		Map<Character, Map<String, Integer>> count = new HashMap<>();
		for(Map<Character, Set<String>> dictionary : mapsList){
			for(Map.Entry<Character, Set<String>> part : dictionary.entrySet()){
				count.putIfAbsent(part.getKey(), new HashMap<String, Integer>());
				Map<String, Integer> map1 = count.get(part.getKey());

				for(String str : part.getValue()){
					map1.put(str, map1.getOrDefault(str, 0)+1);

				}
			}
		}
		for(Map.Entry<Character, Map<String, Integer>> entry : count.entrySet()){
			int max = -1;
			for(Map.Entry<String, Integer> entry2 : count.get(entry.getKey()).entrySet()){
				if(entry2.getValue() > max){
					max = entry2.getValue();
				}
			}
			res.put(entry.getKey(), max);
		}
		return res;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> res = new ArrayList<>(lst);
		Comparator<Integer> compare = new Comparator<Integer>(){
			@Override
			public int compare(Integer a, Integer b){
				if (a%p == b%p){
					return 0;
				}
				return Double.compare(Math.cos(a%p), Math.cos(b%p));
			}
		};
		Collections.sort(res, compare);
		return res;
	}
}
