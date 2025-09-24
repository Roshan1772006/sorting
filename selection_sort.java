import java.util.Arrays;
public class selection_sort {
    public static void main(String[] args) {
        int[] b={6,5,8,9};
        System.out.println(Arrays.toString(b));
        int temp=0;
        int min = 0;
        for (int i = 0; i < b.length; i++) {
            for (int j = 0; j < b.length; j++) {
                min=b[i];
                if (min<b[j]) {
                    temp=b[j];
                    b[j]=b[i];
                    b[i]=temp;
                }
                System.out.println();
            System.out.println(Arrays.toString(b));
            }
            
        }
        System.out.println(Arrays.toString(b));
    }
}
