public class Logical {
    public static void main(String[]args) {
        int age = 22;
        boolean hasID = true;
        boolean hasParent = false;
        boolean isRaining = false;

  System.out.println(age >= 18 && hasID);   //true
  System.out.println(age >= 18 || hasParent); //true
  System.out.println(!isRaining);  //true
    }
}