import java.util.Arrays;
public class Insertion_sort {
    public static void main(String[] args) {
        int[] a={56,9,2,7,1};
        int temp =0;
        System.out.println(Arrays.toString(a));
        for(int i=0; i<a.length;i++)
        {
            for (int j = 0; j < a.length; j++) {
                if(a[i]>a[j]){
                    temp=a[j];
                    a[j]=a[i];
                    a[i]=temp;
                }
                System.out.println(Arrays.toString(a));
            }
        }
    }
}