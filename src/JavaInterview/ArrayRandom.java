package JavaInterview;

public class ArrayRandom {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int high = 100;
        int low = 10;

        while (high >= low) {
            System.out.print(high);

            if (high != low) {
                System.out.print(", " + low);
            }

            high -= 10;
            low += 10;

            if (high >= low) {
                System.out.print(", ");
            }
        }
    }

}
