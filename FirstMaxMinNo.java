package StudyOpedia;

public class FirstMaxMinNo {
    public static void main(String []args){
//        int[]a={1,2,3,4,5,6};
//        int n=a.length,m=n/2;
//        for(int i=0;i<n;i++){
//            if(i<=m){
//                for(int j=i+1;j<n;j++){
//                    if(a[i]<a[j]){
//                        int t=a[i];
//                        a[i]=a[j];
//                        a[j]=t;
//                    }
//                }
//
//            }
//            else {
//                for (int j = i + 1; j < n; j++) {
//                    if (a[i] > a[j]) {
//                        int t = a[i];
//                        a[i] = a[j];
//                        a[j] = t;
//                    }
//                }
//            }
//        }
//        for(int i=0;i<=m;i++){
//            System.out.print(a[i]+" ");
//           if(m+1+i<n) System.out.print(a[m+1+i] +" ");
//        }
//    }
//
//    }

        int[]a={1,2,3,4,5,6,7,8,9};
        int i=0, n=a.length;
        while(i<n){
            for(int j=i+1;j<n;j++){
                if(a[i]<a[j]){
                    a[i]+=a[j];
                    a[j]=a[i]- a[j];
                    a[i]-=a[j];
//                    int t=a[i];
//                    a[i]=a[j];
//                    a[j]=t;

                }
            }
            i++;
            for(int j=i+1;j<n;j++){
                if(a[i]>a[j]){
                    int t=a[i];
                    a[i]=a[j];
                    a[j]=t;
                }
            }
            i++;
        }
        for(int p:a){
            System.out.print(p+", ");
        }

    }

}
