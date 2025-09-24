import java.util.Arrays;

public class bubble_sort{
    public static void main(String[] args){
        int[] a={56,55,2,3,1}; // initialization of array
        System.out.println(Arrays.toString(a)); //display an array before sort
        int b;
        int temp=0;
        b=a.length;
        for (int i=0;i<a.length-1;i++)
        {
            for(int j=0;j<a.length-1;j++)
            {
                if (a[j]>a[j+1]) //check the element is greater
                { // swap the number
                    temp=a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                }
                // System.out.println();
                // System.out.println(Arrays.toString(a));
            }
        }
        System.out.println(Arrays.toString(a)); //display an array after sort
    }   
}
