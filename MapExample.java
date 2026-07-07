import java.util.HashMap;

public class MapExample {
    public static void main(String[] args) {
        HashMap<String,Integer> mark = new HashMap<>();
        mark.put("Rajendra", 75);
        mark.put("Taj", 35);
        mark.put("Raj", 75);
        mark.put("Var", 65);
        System.out.println(mark);
        mark.get("Taj");
        mark.remove("Raj");
        System.out.println(mark);
        mark.containsKey("Raj");
        mark.containsValue("75");
        System.out.println(mark.size());
        System.out.println(mark.isEmpty());
        mark.clear();
        System.out.println(mark);
    
        LinkedHashMap<String,Integer> lhmark = new LinkedHashMap<>();
        lhmark.put("Rajendra", 75);
        lhmark.put("Taj", 35);
        lhmark.put("Raj", 75);
        lhmark.put("Var", 65);
        System.out.println(lhmark);
        lhmark.get("Taj");
        lhmark.remove("Raj");
        System.out.println(lhmark);
        System.out.println(lhmark.containsKey("Raj"));
        System.out.println(lhmark.containsValue("75"));
        System.out.println(lhmark.size());
        System.out.println(lhmark.isEmpty());
        lhmark.clear();
        System.out.println(lhmark);
    }   
}
