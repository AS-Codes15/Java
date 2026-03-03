import java.util.ArrayList;
import java.util.List;
public class learnList {
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(1);

        //System.out.println(list);
        //System.out.println(list.size());

        //list.remove(1);
        list.remove(Integer.valueOf(1));
        System.out.println(list);

    }
}
