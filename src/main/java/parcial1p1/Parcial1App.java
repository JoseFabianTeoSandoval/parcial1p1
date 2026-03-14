package parcial1p1;

public class Parcial1App {
	
	public static int[] tribonacci(int[] signature, int n) {

        if (n == 0) {
            return new int[0];
        }

        int[] resultado = new int[n];

        for (int i = 0; i < n && i < 3; i++) {
            resultado[i] = signature[i];
        }

        for (int i = 3; i < n; i++) {
            resultado[i] = resultado[i-1] + resultado[i-2] + resultado[i-3];
        }

        return resultado;
    }

    public static void main(String[] args) {

        int[] signature = {0,0,1};
        int n = 9;

        int[] res = tribonacci(signature, n);

        for (int i = 0; i < res.length; i++) {
            System.out.print(res[i] + " ");
        }
    }
}
