package hamburgerStore;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Customer {

	private FileWriter fw;

	private Map<Ingredient, Integer> product; // 완성된 상품
	private Map<Ingredient, Integer> drink;
	private int iCount; // 유저가 선택한 재료 개수
	private int dCount; // 유저가 선택한 재료 개수
	private String menuPan = "\033[92m재료 이름을 입력> \033[0m"; // 굳이 필요없음

	public void customerMain(Scanner scan, List<Ingredient> ingredientList) throws IOException {
		product = new HashMap<>();
		drink = new HashMap<>();
		String execution = "n";
		while (!execution.equals("y")) {

			System.out.println(menuPan);
			String ingredient = scan.nextLine();
			boolean check = false;
			for (Ingredient i : ingredientList) {
				if (i.getName().equals(ingredient)) {
					if (i.getKind() == 1) {
						System.out.println("개수를 입력>");
						try {
							iCount = scan.nextInt();
							scan.nextLine();
							System.out.println();
							while (iCount < 0) {
								System.err.println("0보다 큰 수를 입력>");
								iCount = scan.nextInt();
								scan.nextLine();
								System.out.println();
							}
						} catch (Exception e) {
							// TODO: handle exception
							System.err.println("숫자만 입력하세요");
							System.out.println();
						}
						if ((i.getCount() - i.getSaleCount()) >= iCount) {
							product.put(i, iCount);
							i.setSaleCount(i.getSaleCount() + iCount);
						} else {
							System.out.println("재고가 부족합니다.");
							System.out.println();
						}
					} else {
						System.out.println("개수를 입력>");
						try {
							dCount = scan.nextInt();
							scan.nextLine();
							System.out.println();
							while (dCount < 0) {
								System.err.println("0보다 큰 수를 입력>");
								dCount = scan.nextInt();
								scan.nextLine();
								System.out.println();
							}
						} catch (Exception e) {
							// TODO: handle exception
							System.out.println("숫자만 입력하세요");
							System.out.println();
						}
						if ((i.getCount() - i.getSaleCount()) >= dCount) {
							drink.put(i, dCount);
							i.setSaleCount(i.getSaleCount() + dCount);
						} else {
							System.out.println("재고가 부족합니다.");
							System.out.println();
						}
					}
					check = true;
				}
			}
			if (check == false && !ingredient.equals("")) {
				System.out.println("해당 재료가 없습니다.");
				System.out.println();
			}

			System.out.println("결제하시겠습니까? (y) > ");
			execution = scan.nextLine();
			System.out.println();

			// 종료시 실행구문
			if (execution.toLowerCase().equals("y")) {
				// 파일에 영수증 담기
				if (product.size() != 0) {
					fw = new FileWriter("hamburgurStore.txt", true);
					
					System.out.println("=====구매 내역=====");
	
					int sum = 0; // 총 액;
					for (Ingredient i : product.keySet()) {
						String ing = i.getName() + " x " + product.get(i);
						sum += i.getSale() * product.get(i);
						fw.write(ing + "\n");
						System.out.println(ing + " = " + (i.getSale() * product.get(i)));
					}
					for (Ingredient i : drink.keySet()) {
						String dri = i.getName() + " x " + drink.get(i);
						sum += i.getSale() * drink.get(i);
						fw.write(dri + "\n");
						System.out.println(dri + " = " + (i.getSale() * drink.get(i)));
					}
					System.out.println("===================");
					fw.write("합계 : " + sum + "\n");
					LocalDateTime now = LocalDateTime.now();
					DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss\n\n");
					String formattedNow = now.format(formatter);
					fw.write("결제일 : " + formattedNow);
					fw.close();
					System.out.println("합계 = " + sum);
					System.out.println();
				} else {
					System.out.println("장바구니가 비어있습니다.");
				}
				break;
			}
		}
	}
	
}
