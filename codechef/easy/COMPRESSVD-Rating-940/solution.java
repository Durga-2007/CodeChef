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

            int count = 1;

            for(int i = 1; i < N; i++)
            {
                if(A[i] != A[i - 1])
                {
                    count++;
                }
            }

            System.out.println(count);
        }
    }
}
