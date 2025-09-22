package day14;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetEx01 {

	public static void main(String[] args) {
		/*
		 * set에 1~45까지 중복되지 않은 숫자 6자리 생성 => 출력
		 * 
		 */
		Set<Integer> set = new HashSet<Integer>();
		
		while(set.size() <6) {
			int num = (int)(Math.random() * 46) +1;
			set.add(num);
			
			System.out.println(set);
		}
		
		System.out.println(set);
		System.out.println("-------------");
		
		TreeSet<Integer> treeSet = new TreeSet<>();
		
		while(treeSet.size() <6) {
			int num = (int)(Math.random() * 46) +1;
			treeSet.add(num);
		}
		
		System.out.println(treeSet);
		
		// first() : 가장 앞에 있는 값 / last() : 가장 뒤에 있는 값
		System.out.println(treeSet.first());
		System.out.println(treeSet.last());
		
		// headSet(값) / tailSet(값) : 기준값의 앞쪽/ 뒷쪽 값을 출력
		System.out.println(treeSet.headSet(20));
		System.out.println(treeSet.tailSet(20));
		
		// subSet(start, end) : 범위안의 값을 출력(끝 값은 미포함)
		System.out.println(treeSet.subSet(10, 20));
	}

}
