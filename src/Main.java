public class Main {
    public static void main(String[] args) {
        //Square mySquare = new Square();
        //System.out.println(mySquare.info());

        Square mySquare = new Square();
        String squareName = mySquare.getName();
        if (squareName.equals("cool square")) {
            System.out.println("It's a cool square!");
        } else {
            System.out.println("It's NOT a cool square!");
        }


    }
}
