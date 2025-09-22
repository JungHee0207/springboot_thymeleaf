package day16;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StreamEx01 {

	public static void main(String[] args) {
		
		// Class 생성 Student (이름, 점수)
		List<Student> sd = new ArrayList<>();
		
		sd.add(new Student("홍길동", 100));
		sd.add(new Student("김길동", 100));
		sd.add(new Student("이길동", 67));
		sd.add(new Student("지길동", 98));
		sd.add(new Student("문길동", 96));
		sd.add(new Student("조길동", 78));
		sd.add(new Student("임길동", 86));
		sd.add(new Student("박길동", 46));
		sd.add(new Student("기길동", 85));
		sd.add(new Student("서길동", 60));
		
		// Student class List 생성 객체를 추가(10명)
		
		// 학생 출력 => 홍길동 : 56
		sd.stream().forEach(n->System.out.println(n.getName()+":"+n.getScore()));
		sd.stream().forEach(n->{
			String name = n.getName();
			int score = n.getScore();
			System.out.println(name+":"+score);
		});
		System.out.println("-------");
		// 점수합계 출력
		int sum = sd.stream()
				    .mapToInt(n->n.getScore())
				    .sum();
		System.out.println("점수 합계:"+sum);
		
		// 전체 인원수 출력
		long count = sd.stream().count();
		System.out.println("전체 학생 수:" + count);

		// 점수가 80점 이상인 학생의 인원수
		long cnt = sd.stream()
				     //.mapToInt(n->n.getScore())
				     .filter(n->n.getScore()>=80)
				     .count();
		System.out.println("점수 80점 이상 :"+cnt);
		
		System.out.println("--이름순 정렬--");
		// 정렬 : 이름순으로 가나다라 정렬
		sd.stream()
		  .sorted(new Comparator<Student>() {
			  public int compare1(Student o1, Student o2) {
					// name 기준으로 오름차순 정렬
					return o1.getName().compareTo(o2.getName());
				}

			@Override
			public int compare(Student o1, Student o2) {
				// TODO Auto-generated method stub
				return 0;
			}
		  }).forEach(n->System.out.println(n));
		
//		sd.stream().sorted(Comparator.comparing(n->n.getName()))
//				          .forEach(n->System.out.println(n.toString()));
		System.out.println("--점수순 정렬--");
		// 정렬 : 점수가 높은 순으로 정렬
		sd.stream().sorted(new Comparator<Student>() {
			@Override
			public int compare(Student o1, Student o2) {
				// TODO Auto-generated method stub
				return o2.getScore()-o1.getScore();
			}
		}).forEach(n->System.out.println(n));;
		
		System.out.println("--점수순 정렬1--");
		Comparator<Student> byScore=
				Comparator.comparing(Student::getScore).reversed().thenComparing(Student::getName);
		sd.sort(byScore);
		System.out.println(sd);
		
		// 클래스 구현용 : Comparable
		// 익명클래스용 : Comparator
		System.out.println("--Comparable구현-");
		sd.stream().sorted().forEach(System.out::println);
	}

}
/*
class Student {
	private String name;
	private int score;
	
	public Student() {}
	public Student(String name, int score) {
		super();
		this.name = name;
		this.score = score;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getScore() {
		return score;
	}
	public void setScore(int score) {
		this.score = score;
	}
	@Override
	public String toString() {
		return "Student [name=" + name + ", score=" + score + "]";
	}
	
	
	
}
*/
