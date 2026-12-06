package src.DSA.DSALearn.Patterns;
public class pattern01 {
    public static void solidSquire (int n) {
       for(int i =0; i<=n; i++){
            for(int j = 0; j<=n; j++){
                System.out.print("*");
            }
            System.out.println("*");
        }
    }
    public pattern01() {
    } 
    }
    public static void main(String[] args) {
        pattern(7);
}
// output is :
// *****
// *****
// *****
// *****
// *****
