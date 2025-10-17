public class MergeSort {


public static void Divide(int arr[], int si, int ei){
if (si>=ei) {
    return;
    
}


int mid = si+(ei-si)/2;
// and (si+ei)/2 problem is si and ei are big values that coz space issue to be safe use above


Divide(arr, si, mid);
Divide(arr, mid+1, ei);

}





    public static void main(String[] args) {
        int arr[]={6,3,9,5,2,8};


        int n= arr.length;




    }
}
