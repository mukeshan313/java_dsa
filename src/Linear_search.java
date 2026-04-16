
class ls{
    public static int find(int arr[],int target){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                return i;
            }
        }
        return -1;
    }
}

public class Linear_search {

    public static void main(String[] args){
        int arr[]={5,4,2,1,4,8,9,5};
        int target=4;
        int res=ls.find(arr,target);

        if(res>-1){
            System.out.println("find at index of:"+res);
        }else{
            System.out.println("element not found");
        }

    }
}
