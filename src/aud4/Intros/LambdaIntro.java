package aud4.Intros;


interface Operation {
    //lambda can only be used if there is only one method in the interface
    //functional interface
    double execute(int a, int b);
}

//class Addition implements Operation {
//    int a, b;
//
//    public Addition(int a, int b) {
//        this.a = a;
//        this.b = b;
//    }
//
//    @Override
//    public int execute(int a, int b) {
//        return a + b;
//    }
//}

public class LambdaIntro {
    public static void main(String[] args) {

        Operation addition = (a, b) -> a + b;

        Operation subtraction = (a, b) -> a - b;

        Operation multiplication = new Operation() {
            @Override
            public double execute(int a, int b) {
                return a * b;
            }
        };

        Operation division = (a, b) -> (float) a / b;


        int a = 5, b = 7;
        System.out.println(addition.execute(a, b));
        System.out.println(division.execute(a, b));
        System.out.println(multiplication.execute(a, b));
        System.out.println(subtraction.execute(a, b));
    }
}
