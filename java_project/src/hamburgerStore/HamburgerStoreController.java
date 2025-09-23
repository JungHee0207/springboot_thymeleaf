package hamburgerStore;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class HamburgerStoreController {
   
   public void mainMenu() throws IOException {
      
      Scanner scan = new Scanner(System.in);
      
      List<Ingredient> ingredientList = new ArrayList<>();
      
      Manager manager = new Manager();
      Customer customer = new Customer();
      
      String filePath = "ingredient.txt";  // 재료 파일 경로
        // 데이터 로드
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(";");
               String name = data[0];      // 재료명
               int cost = Integer.parseInt(data[1]);         // 구매 원가
               int sale = Integer.parseInt(data[2]);         // 판매가
               int count = Integer.parseInt(data[3]);         // 재고
               int saleCount = Integer.parseInt(data[4]);      // 판매 갯수
               int kind = Integer.parseInt(data[5]);         // 1.재료, 2.음료수
                Ingredient ingredient = new Ingredient(name, cost, sale, count, kind);
                ingredientList.add(ingredient);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
      
      while (true) {
         System.out.println("=====햄버거 키오스크=====");
         System.out.println("주문하기");
         String input = scan.nextLine();   
         
         if (input =="99") {   
            manager.managerMain(scan, ingredientList);
         } else {
            System.out.println("메뉴");
            for (int i = 0; i < ingredientList.size(); i++) {
               Ingredient ingredient = ingredientList.get(i);
               System.out.printf("%s : %d\n", ingredient.getName(), ingredient.getSale());
            }
            customer.customerMain(scan, ingredientList);
         }
      }
   }
}