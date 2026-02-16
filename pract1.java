import java.util.*;

public class pract1 {
    private static void calculatemean(int[] data, int x) {
        int sum = 0;
        for (int n : data) {
            sum += n;
        }
        int mean = sum / x;
        System.out.printf("The mean rainfall over %d days is: %.2f%n", x, (double) mean);
    }

    private static void calculatemedian(int[] data,int n){
        int temp,i,j;
        for(i=0;i<n-1;i++){
            for(j=1;j<n;j++){
                if(data[i]>data[j]){
                    temp=data[i];
                    data[i]=data[j];
                    data[j]=temp;
                }
            }
        }
        if(n%2==0){
            System.out.println("The median is: "+ ((data[n / 2 - 1] + data[n / 2]) / 2.0) );
        }
        else{
            System.out.println("The median is: "+ data[(n/2)] );
        }
    }

    private static void calculatemode(int[] data, int x) {
        int maxcount = 0, currentdata, mode = 0, i, j;
        
        for (i = 0; i < x; i++) {
            currentdata = data[i];
            int count = -1; // Reset count for each new currentdata
            
            for (j = 0; j < x; j++) {
                if (currentdata == data[j]) {
                    count += 1;
                }
            }
            
            if (maxcount < count) {
                maxcount = count;
                mode = currentdata; // Update mode to currentdata
            }
        }
        
        System.out.println("The mode is " + mode);
    }
    


    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the number of days of rainfall");
        int n = s.nextInt();
        int[] amt = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.printf("Enter the rainfall on day %d:%n", i + 1);
            amt[i] = s.nextInt();
        }
        calculatemean(amt, n);
        calculatemedian(amt,n);
        calculatemode(amt,n);

        s.close();
    }
}