import java.util.Scanner;
public class Traversal {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[][]=new int[n][n];
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                a[i][j]=sc.nextInt();
            }
        }


        // Row wise Traversal


        // for(int i=0;i<n;i++)
        // {
        //     for(int j=0;j<n;j++)
        //     {
        //        System.out.print(a[i][j]+" ");
        //     }
        //     System.out.println();
        // }

        // System.out.println();
        // System.out.println();
        // System.out.println();
        // System.out.println();
        
        
        
        // // Cloumn wise Travesral

        // for(int i=0;i<n;i++)
        // {
        //     for(int j=0;j<n;j++)
        //     {
        //        System.out.print(a[j][i]+" ");
        //     }
        //     System.out.println();
        // }
        // System.out.println();
        // System.out.println();
        // System.out.println();
        // System.out.println();

        // // Diagonal Traversal:
        // // Primary diagonal

        // for(int i=0;i<n;i++)
        // {
        //     for(int j=0;j<n;j++)
        //     {
        //         if(i==j){
        //        System.out.print(a[i][j]+" ");
        //     }}
        //     System.out.println();
        // }
        // System.out.println();
        // System.out.println();
        // System.out.println();
        // System.out.println();

        // // secondary diagonal
        
        // for(int i=0;i<n;i++)
        // {
        //     for(int j=0;j<n;j++)
        //     {
        //         if(i+j==n-1){
        //        System.out.print(a[i][j]+" ");
        //     }}
        //     System.out.println();
        // }
        // System.out.println();
        // System.out.println();
        // System.out.println();
        // System.out.println();

        // // Boudary Traversal

        // for(int i=0;i<n;i++)
        // {
        //     for(int j=0;j<n;j++)
        //     {
        //         if(i==0){
        //        System.out.print(a[i][j]+" ");
        //     }}
        // }
        // for(int i=1;i<n;i++)
        // {
        //     for(int j=0;j<n;j++)
        //     {
        //         if(j==n-1){
        //        System.out.print(a[i][j]+" ");
        //     }}
        // }
        // for(int i=n-1;i>=2;i--)
        // {
        //     for(int j=n-1;j>=0;j--)
        //     {
        //         if(i!=j){
        //        System.out.print(a[i][j]+" ");
        //     }}
        // }
        // for(int i=1;i<n;i++)
        // {
        //     for(int j=0;j<n;j++)
        //     {
        //         if(i==1 && j==0){
        //        System.out.print(a[i][j]+" ");
        //     }}
        // }
        // System.out.println();
        // System.out.println();
        // System.out.println();
        // System.out.println();

        // //Zig-Zag Traversal
        // for(int i=0;i<n;i++)
        // {
        //     if(i%2==0)
        //     {
        //         for(int j=0;j<n;j++)
        //         {
        //             System.out.print(a[i][j]+" ");
        //         }
                
        //     }
        //     else{
        //         for(int j=n-1;j>=0;j--)
        //         {
        //             System.out.print(a[i][j]+" ");
        //         }
        //     }
            
        // }
        // System.out.println();
        // System.out.println();
        // System.out.println();
        // System.out.println();

        // Spiral Traversal
        int top = 0, bottom = n - 1;
        int left = 0, right = n - 1;
        while (top <= bottom && left <= right)
        {
            for (int i = left; i <= right; i++)
            {
                System.out.print(a[top][i] + " ");
            }
            top++;
            for (int i = top; i <= bottom; i++)
            {
                System.out.print(a[i][right] + " ");
            }
            right--;
            for (int i = right; i >= left; i--)
            {
                System.out.print(a[bottom][i] + " ");
            }
            bottom--;
            for (int i = bottom; i >= top; i--) 
            {
                System.out.print(a[i][left] + " ");
            }
            left++;
            
        }
        sc.close();
    }
}