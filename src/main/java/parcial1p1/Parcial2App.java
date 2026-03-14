package parcial1p1;

public class Parcial2App {
	
	public static int score(int[] numbers) {

	    int total = 0;

	    for (int i = 0; i < numbers.length; i++) {

	        int num = numbers[i];

	        if (num == 5) {
	            total += 6;
	        } 
	        else if (num % 2 == 0) {
	            total += 2;
	        } 
	        else {
	            total += 3;
	        }
	    }

	    return total;
	}

	public static void main(String[] args) {

	    int[] cad1 = {1,2,3,4,5};
	    int[] cad2 = {17,19,21};
	    int[] cad3 = {5,5,5};

	    System.out.println(score(cad1));
	    System.out.println(score(cad2));
	    System.out.println(score(cad3));
	}
	

}
