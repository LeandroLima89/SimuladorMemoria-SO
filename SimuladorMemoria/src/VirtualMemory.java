import java.util.HashMap;
import java.util.Map;

public class VirtualMemory {
    private static final int PAGE_SIZE = 100;
    private Map<Integer, String> pages = new HashMap<>();

    public void allocate(String processName, int size){
        int numPages = (int) Math.ceil((double) size / PAGE_SIZE);
        for (int i = 0; i < numPages; i++){
            pages.put(pages.size(), processName);
        }
        System.out.println(processName + " dividido em " + numPages + " páginas.");
    }
    public void showPages(){
        System.out.println("\n ===== MEMÓRIA VIRTUAL ====");
        pages.forEach((k, v) -> System.out.println("Página " + k + " Valor = " + v));
    }
}
