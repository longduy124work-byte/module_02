//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Lớp phương trình bậc 2 ax2 + bx + c = 0;
        Equation eq = new Equation(1,2,3);
//        eq.setEquation(3.2, 4.5, 7);
//        eq.setEquation(2.2, 4.2, 7.6);
//        eq.getEquation();
        System.out.println(eq.getDiscriminant());
        System.out.println(eq.getRoot1());
        System.out.println(eq.getRoot2());

    }

   public static class Equation {
        private double a; //final: hằng
        private double b;
        private double c;

        // hàm khởi tạo
       public Equation(double a, double b, double c) {
           this.a = a;
           this.b = b;
           this.c = c;
       }

       public void getEquation() {
           System.out.printf("Hàm số hiện tại: %.1fx^2 + %.1fx + %.1f = 0\n", a,b,c); //mặc định của printf là 6 chữ số thập phân
       }

       public void setEquation(double a, double b, double c) {
           this.a = a;
           this.b = b;
           this.c = c;
           System.out.printf("Your equation is: %.1fx^2 + %.1fx + %.1f = 0\n", a,b,c);
       }
       public double getA() {
           return this.a;
       }
       public double getB() {
           return this.b;
       }
       public double getC() {
           return this.c;
       }

       public double getDiscriminant() {
           return Math.pow(b,2)-4*a*c;
       }

       public double getRoot1() {
           double delta = Math.pow(b, 2) - 4 * a * c;
           if (delta < 0) {
               return Double.NaN;
           }

           return (-b + Math.sqrt(delta)) / (2 * a);
       }

       public double getRoot2() {
               double delta = Math.pow(b,2)-4*a*c;
               if(delta<0) {
                   return Double.NaN;
               }

               return (-b-Math.sqrt(delta))/(2*a);

       }

    }
}