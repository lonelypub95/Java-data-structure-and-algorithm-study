package DynamicArray;

public class TestDynamicArray {
      public static void main(String[] args) {
        dynamicArray array=new dynamicArray();
          for (int i = 0; i < 5; i++) {
              array.addLast(i);
          }
          array.forEach(element->{
              System.out.println(element);
          });
    }
}
