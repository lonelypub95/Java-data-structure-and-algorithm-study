package DynamicArray;

public class dynamicArray {
    int size=0;//逻辑大小
    int capacity=8;//容量
    int []array={};
    //朝尾部添加元素
    public void addLast(int element)
    {
        add(size,element);
    }
    //添加元素
    public void add(int index,int element)
    {
        if(isFull()==false)
        {
            return;
        }
        if(index>=0&&index<size)
        {
            System.arraycopy(array,index,array,index+1,size-index);
        }
        array[index]=element;
        size++;
    }
    //检查动态数组是否已经满了
    public boolean isFull()
    {
        return size==capacity?true:false;
    }

}
