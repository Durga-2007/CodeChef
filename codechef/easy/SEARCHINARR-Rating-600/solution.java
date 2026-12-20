public static String solve(int N, int X, int[] A) {
        boolean found = false;
        
        for(int i=0;i<N;i++){
            if(A[i]==X){
                found = true;
            }
        }
        if(found){
            return "YES";
        }
        else{
            return "NO";
        }
}