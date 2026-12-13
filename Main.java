package src
import java.util.Random;
import java.util.Arrays;

public class Main() {
    public static void main(String[] args) {
        long[] e = {3 , 5, 7, 9, 11 , 13, 15 ,17};
        Random random = new Random();
        double[] x = new double[13];
        for (int i = 0; i< x.length; i++) {
            x[i]= -7 + random.nextDouble() * 16;
        }
        double[] [] result = new double[13][8];
        for (int i= 0; i <8 ; i++) {
            for (int j = 0 ; i <13 ; i++){
                if (e[i] == 11) {
                    result [i] [j] = Math.atan(
                            Math.sin(
                                    Math.cos(
                                            Math.cos(x[j])
                                    )
                            )
                    );
                } else if (e[i] == 3 || e[i] == 5 || e[i] == 9 || e[i] == 13) {
                  result [i] [j] = Math.pow(
                          Math.atan(Math.cos(x[j])) , 3
                          //تكمله من هنا اول
                  );
                  Math.sqrt(Math.pow(
                          (Math.PI / 2) * (2 * Math.PI + Math.abs(x[j])),
                          x[j] )
                  )

                }
            }
        }
    }

}