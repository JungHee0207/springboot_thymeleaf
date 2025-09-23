package hamburgerStore;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Customer {
   
   private FileWriter fw;
   private List<Ingredient> product; // 완성된 상품
   private int count; // 유저가 선택한 재료 개수
   private String menuPan = "\033[92m 메뉴를 선택하시오> \033[0m"; // 굳이 필요없음
   
   public void customerMain(Scanner scan, List<Ingredient> ingredientList) throws IOException {
      this.count = 0;
      String execution = "y";
      while (!execution.equals("n")) {
         product = new ArrayList<>();
         System.out.println(menuPan);
         String ingredient = scan.next();
         for (Ingredient i : ingredientList) {
            if (i.getName().equals(ingredient)) {
               product.add(i);
            }
         }
         System.out.println("계속 (y/n) > ");
         execution = scan.next();
         count++;
         if (execution.equals("n")) {
            fw = new FileWriter("hamburgurStore.txt", true);
            int sum = 0;
            for (int i = 0; i <= count; i++) {
               String data = String.valueOf(product.get(i));
               sum += product.get(i).getSale();
               fw.write(data);
            }
            fw.write("총합: " + sum);
            fw.close();
         }
         if (!execution.equals("y") && !execution.equals("n")) {
            System.out.println("잘못 선택");
         }
      }
   }
   
}