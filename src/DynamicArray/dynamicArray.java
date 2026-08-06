package DynamicArray;

import java.util.function.Consumer;

public class dynamicArray {
    int size=0;//逻辑大小
    int capacity=8;//容量
    int []array=new int[capacity];
    //朝尾部添加元素
    public void addLast(int element)
    {
        add(size,element);
    }
    //添加元素
    public void add(int index,int element)
    {
        if(isFull()==true)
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
    //根据数组的下标获取元素
    public int getIndex(int index)
    {
        return array[index];
    }
    //遍历数组
    public void forEach(Consumer<Integer>consumer)
    {
        for (int i = 0; i < array.length; i++) {
            consumer.accept(array[i]);
        }
    }
}
