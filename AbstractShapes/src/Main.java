import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner keyBoard = new Scanner(System.in);
        System.out.println("Calculating Area of Rectangle: ");
        System.out.print("Enter Width:");
        float w = keyBoard.nextFloat();
        System.out.print("Enter height: ");
        float h = keyBoard.nextFloat();

        Rectangle rct = new Rectangle(w, h);
        rct.draw();
        System.out.println("Area: "+rct.calculateArea());

        System.out.println("Calculating Area of Circle: ");
        System.out.print("Enter radius:");
        float r = keyBoard.nextFloat();

        Circle cr = new Circle(r) {
            @Override
            public void lineColor(String color) {
                System.out.println("Line color set to: " + color);
            }
        };
        cr.draw();
        System.out.println("Area: "+cr.calculateArea());

    }
}