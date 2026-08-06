package DynamicArray;

import java.util.Arrays;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.stream.IntStream;

public class dynamicArray implements Iterable<Integer> {
    int size=0;//逻辑大小
    int capacity=8;//容量
    int []array;
    //朝尾部添加元素
    public void addLast(int element)
    {
        add(size,element);
    }
    //添加元素
    public void add(int index,int element)
    {
        checkAndGrow();
        if(index>=0&&index<size)
        {
            System.arraycopy(array,index,array,index+1,size-index);
        }
        array[index]=element;
        size++;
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
    //数组扩容
    public void checkAndGrow()
    {
        if(size==0)
        {
            array=new int[capacity];
        }else if(size==capacity)
        {
            capacity+=capacity>>>1;
            int []newArray=new int[capacity];
            System.arraycopy(array,0,newArray,0,size);
            array=newArray;
        }
    }
}
