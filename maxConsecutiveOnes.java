import java.util.Scanner;
public class maxConsecutiveOnes {
    public static void main(String[] args) {
        Scanner jk=new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n=jk.nextInt();
        System.out.print("Enter the numbers: ");
        int[]nums=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=jk.nextInt();
        }
        int i=0;
        int maxlen=0;
        int curlen=0;
        while(i<nums.length){
            if(nums[i]==1){
                curlen++;
                maxlen=Math.max(curlen, maxlen);
            }
            else{
                curlen=0;
            }
            i++;
            
        }
        System.out.println("The maxlength is: "+maxlen);

    }
}
