import java.util.Random;
import java.util.Scanner;

public class RandomPasswordGenerator {
   public RandomPasswordGenerator() {
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      Random var2 = new Random();
      String var3 = "abcdefghijklmnopqrstuvwxyz";
      String var4 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
      String var5 = "0123456789";
      String var6 = "@#$%&*!?";
      String var7 = "";
      System.out.print("Enter password length: ");
      int var8 = var1.nextInt();
      System.out.print("Include uppercase letters? (Y/N): ");
      char var9 = var1.next().charAt(0);
      if (var9 == 'Y' || var9 == 'y') {
         var7 = var7 + var4;
      }

      System.out.print("Include lowercase letters? (Y/N): ");
      char var10 = var1.next().charAt(0);
      if (var10 == 'Y' || var10 == 'y') {
         var7 = var7 + var3;
      }

      System.out.print("Include numbers? (Y/N): ");
      char var11 = var1.next().charAt(0);
      if (var11 == 'Y' || var11 == 'y') {
         var7 = var7 + var5;
      }

      System.out.print("Include special characters? (Y/N): ");
      char var12 = var1.next().charAt(0);
      if (var12 == 'Y' || var12 == 'y') {
         var7 = var7 + var6;
      }

      if (var7.isEmpty()) {
         System.out.println("Please select at least one character type.");
      } else {
         String var13 = "";

         for(int var14 = 0; var14 < var8; ++var14) {
            int var15 = var2.nextInt(var7.length());
            var13 = var13 + var7.charAt(var15);
         }

         System.out.println("Generated Password: " + var13);
      }

      var1.close();
   }
}
