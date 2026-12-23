import java.util.*;
public class Box{
    public <T extends Comparable<T>> T max(List<T> list){
        if(list==null){
            throw new IllegalArgumentException("List cannot be empty");
        }
        T max=list.get(0);
        for(T element:list){
            if(element.compareTo(max)>0){
                max=element;
            }
        }
        return max;
    }
    public void printElement(List<?> list){
        System.out.println(list);
    }
    public <T> void addElement(List<? super T> list,T element){
        list.add(element);
        printElement(list);
    }
}
