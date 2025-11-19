import java.util.*;
import javax.xml.namespace.QName;


public class HeapsImplement {
    public static void Swap(ArrayList<Integer> list, int idx) {
        int tem = list.get(idx);
        int parent = (idx - 1) / 2;
        list.set(idx, list.get(parent));
        list.set(parent, tem);
    }
    public static void InsertInMinHeap(ArrayList<Integer> list, int num) {
        int idx = list.size();
        list.add(num);
        // if(idx < 0) 
        int i = 0;
        while(idx > 0) {
            i++;
            int parent = list.get((idx - 1) / 2);
            int child = list.get(idx);
            System.out.println(parent + " " + child);
            if(parent > child) Swap(list, idx); 
            idx = (idx - 1) / 2;
        }
        System.out.println("iteration = " + i);
    }
    public static ArrayList<Integer> ConvertToMinHeap(ArrayList<Integer>list) {
        ArrayList<Integer> heap = new ArrayList<>();
        for(int i = 0; i < list.size(); i++) {
            InsertInMinHeap(heap, list.get(i));
        }
        return heap;
    }
    public static int MinInHeap(ArrayList<Integer> list) {
        return list.get(0);
    }
    public static void main(String[] args) {
        // int[] arr = {5,7,9,10,11,12,15,16,18};
        int[] arr = {9,7,5,16,10,15,12,11,18};
        ArrayList<Integer> list = new ArrayList<>();
        for(int i : arr) {
            list.add(i);
        }
        // InsertInMinHeap(list, 8);
        // System.out.println((list));
        System.out.println(list);
        System.out.println(ConvertToMinHeap(list));
        // System.out.println(Math.log(10));
    }
}