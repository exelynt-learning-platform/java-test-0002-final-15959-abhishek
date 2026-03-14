

 public class Task2{
    public static void main(String[] args) {
        int i,j,n=5,k;
        for(i=0;i<n;i++){
            k=1;
            for(j=1;j<n*2;j++){
                if(j>=n-i && j<=n+i){
                    System.out.print(k);
                  k=  (j<n) ? k+1:k-1;
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        
    }
}
