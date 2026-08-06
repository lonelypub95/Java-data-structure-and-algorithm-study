package DynamicArray;

import java.util.Arrays;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.stream.IntStream;

public class dynamicArray implements Iterable<Integer> {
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
    public void foreach(Consumer<Integer>consumer)
    {
        for (int i = 0; i < array.length; i++) {
            consumer.accept(array[i]);
        }
    }
    //迭代器遍历数组
    @Override
   public Iterator<Integer>iterator(){
        return new Iterator<Integer>() {
            int i=0;
            @Override
            public boolean hasNext() {
                return i<size;
            }

            @Override
            public Integer next() {
                return array[i++];
            }
        };

   }
   //strem流遍历
    public IntStream foreach3()
    {
        return IntStream.of(Arrays.copyOfRange(array,0,size));
    }
    //删除元素
    public int remove(int index)
    {
        int removed=array[index];
        if(index<size-1) {
            System.arraycopy(array, index + 1, array, index, size - index - 1);
        }
        size--;
        return removed;
    }
}
