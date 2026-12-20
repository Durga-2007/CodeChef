import java.util.Scanner;

class Codechef
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        for(int t = 0; t < T; t++)
        {
            int N = sc.nextInt();

            int[] A = new int[N];

           
            for(int i = 0; i < N; i++)
            {
                A[i] = sc.nextInt();
            }

            int max = 0;
            int secondMax = 0;

            for(int i = 0; i < N; i++)
            {
                if(A[i] > max)
                {
                    secondMax = max;
                    max = A[i];
                }
                else if(A[i] != max && A[i] > secondMax)
                {
                    secondMax = A[i];
                }
            }

            System.out.println(max + secondMax);
        }
    }
}
