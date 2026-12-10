import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.



        Scanner sc = new Scanner(System.in);

        System.out.println("Size: ");
        int a = sc.nextInt();
        int n[] = new int[a];

        for(int i = 0; i < a; i++) {
            System.out.println("elem index " + i + ": ");
            int elem;
            elem = sc.nextInt();
            n[i] = elem;
        }

        for (int i = 0; i < n.length - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n.length - 1 - i; j++) {
                if (n[j] > n[j + 1]) {
                    int temp = n[j];
                    n[j] = n[j + 1];
                    n[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }

        for (int i = 0; i < a; i++) {
            System.out.println(n[i]);
        }


//



//        String str = sc.nextLine();
//        System.out.println(str);

//        int a = sc.nextInt();
//        System.out.println(a);




//        int a = 5;
//        float b = 5.56f;
//        double c = 5.67;
//        char abc = 'a';
//        String name = "Tamyrlan";
//        boolean isActive = true;
//        isActive = false;
//
//        int score = 90;
//
//        int[] n = {12,13,14,15};
//
//        for(int i = 0; i < n.length; i++) {
//            System.out.println(n[i]);
//        }

//        for (int i = 0; i<5; i++) {
//            System.out.println(i);
//        }

//
//        if (score >= 90) {
//            System.out.println("A");
//        }
//        else if (score < 90 && score > 70) {
//            System.out.println("B");
//        }
//        else {
//            System.out.println("C");
//        }

        System.out.printf("Hello my name's Tamyrlan!");
    }
}