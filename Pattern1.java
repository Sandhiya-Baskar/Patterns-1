import java.util.Scanner;

class Pattern1 {
	
	static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) throws Exception {
		
		System.out.print("Enter Number : ");
        int n= sc.nextInt();
		
		
         for (int i=0 ; i<n ; i++)
         {
             //box1
             for (int j=0; j<n ; j++)
             {
                 if(i==n/2 ||  j==0 )
                 
                     System.out.print("* ");
                 else
                     System.out.print("  ");
             }
             System.out.print("   ");
			 
			 
            //box2
             for (int j=0; j<n ; j++)
             {
                 if(j==0 ||  j==n/2 || j==n-1)
                 
                     System.out.print("* ");
                 else
                     System.out.print("  ");
             }
             
             System.out.print("   ");
			 
			 
             //box3
             for (int j=0; j<n ; j++)
             {
                 if(i==0 || i== n-1 || j==0 || j==n-1 || i==n/2)
                 
                     System.out.print("* ");
                 else
                     System.out.print("  ");
             }
			 
			 System.out.print("   ");
			 
			 
			 //box4
             for (int j=0; j<n ; j++)
             {
                 if(i==0 || i==n-1 || i==n/2 || j==i || i+j==n-1 )
                 
                     System.out.print("* ");
                 else
                     System.out.print("  ");
             }
             System.out.println();
         }
        
    }
}
