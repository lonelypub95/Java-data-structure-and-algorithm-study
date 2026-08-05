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
        if(index>=0&&index<size)
        {
            System.arraycopy(array,index,array,index+1,size-index);
        }
        array[index]=element;
        size++;
    }
}
