class bs{
    public static int find(int arr[],int target){
        int left=0;
        int right=arr.length-1;

        while(left<=right){
            int mid=(left+right )/2;
            int midnum=arr[mid];

            if(target == midnum){
                return  mid;   // answer throw by mid
            }

            if(target>midnum){
                left=mid+1;
            }else{
                right=mid-1;
            }
        }
        return -1;
    }
}

public class Binary_search {
    public static void main(String[] args){
        int arr[]={1,2,3,4,5,6,7};
        int target=3;

        int res=bs.find(arr,target);
        if(res>-1){
            System.out.println("element at index of :" + res);
        }else{
            System.out.println("element not found");
        }

    }
}
