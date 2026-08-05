package binarysearch;

public class BinarySearch {
    public static void main() {
        int a[]={1,2,3,4,4,4,5,6};
        int num=rightMost(a,4);
        System.out.println(num);
    }
    //二分查找1
    public static int binarySearch(int arr[],int target)
    {
        int i=0,j=arr.length-1;
        while(i<=j)
        {
            int mid=(i+j)>>1;
            if(arr[mid]<target)
            {
                i=mid+1;
            }else if(target<arr[mid])
            {
                j=mid-1;
            }else{
                return mid;
            }
        }
        return -1;
    }
    //二分查找2
    public static int binarySearch2(int arr[],int target)
    {
        int i=0,j=arr.length;
        while(i<j)
        {
            int mid=(i+j)>>1;
            if(arr[mid]<target)
            {
                i=mid+1;
            }else if(target<arr[mid])
            {
                j=mid;
            }else{
                return mid;
            }
        }
        return -1;
    }
    //二分查找3
    public static int binarySearch3(int []a,int frontIndex,int toIndex,int key)
    {
        int i=frontIndex;
        int j=toIndex-1;
        int mid;
        while(i<=j)
        {
            mid=(i+j)>>1;
            int midKey=a[mid];
            if(midKey<key){
                i=mid+1;
            }else if(key<midKey)
            {
                j=mid-1;
            }else{
                return mid;
            }
        }
        return -(i+1);
    }
    //二分查找平衡版
    public static int binarySearch4(int []a,int target)
    {
        int i=0,j=a.length;
        while(j-i>1)
        {
            int mid=(i+j)>>1;
            if(target<a[mid])
            {
                j=mid;
            }else{
                i=mid;
            }
        }
        return a[i]==target?i:-1;
    }
    //二分查找leftmost
    public static int leftMost(int []a,int target)
    {
        int i=0,j=a.length-1;
        int candidate=-1;
        int mid;
        while(i<=j)
        {
      mid=(i+j)>>>1;
            if(a[mid]<target)
            {
                i=mid+1;
            }else if(target<a[mid])
            {
                j=mid-1;
            }else{
                candidate=mid;
                j=mid-1;
            }
        }
        return candidate;
    }
    //二分查找rightmost
    public static int rightMost(int []a,int target)
    {
        int i=0,j=a.length-1;
        int candidate=-1;
        int mid;
        while(i<=j)
        {
            mid=(i+j)>>>1;
            if(a[mid]<target)
            {
                i=mid+1;
            }else if(target<a[mid])
            {
                j=mid-1;
            }else{
                candidate=mid;
                i=mid+1;
            }
        }
        return candidate;
    }
    //二分查找leftmost简化版
    public static int leftMost2(int []a,int target)
    {
        int i=0,j=a.length-1;
        while(i<=j)
        {
            int mid=(i+j)>>>1;
            if(a[mid]<=target)
            {
                j=mid-1;
            }else{
                i=mid+1;
            }
        }
        return i;
    }
    //二分查找rightmost简化版
    public static int rightMost2(int []a,int target)
    {
        int i=0,j=a.length-1;
        while(i<=j)
        {
            int mid=(i+j)>>>1;
            if(a[mid]<target)
            {
                j=mid-1;
            }else{
                i=mid+1;
            }
        }
        return i-1;
    }
    }

