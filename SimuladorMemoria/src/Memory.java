import java.util.ArrayList;
import java.util.List;

public class Memory {
    private List<Partition> partitions = new ArrayList<>();
    private List<Process> swap = new ArrayList<>();

    public Memory() {
        partitions.add(new Partition(100));
        partitions.add(new Partition(200));
        partitions.add(new Partition(300));
    }
    public void allocate(Process p){
        for (Partition part : partitions){
            if (part.allocate(p)){
                System.out.println("Processo " + p.getName() + "alocado.");
                return;
            }
        }
        System.out.println("Sem espaço! Indo para SWAP...");
        swap.add(p);
    }
    public void free(String name){
        for (Partition part : partitions){
            if (!part.isFree() && part.allocate(new Process(name, 0))){
                part.free();
                System.out.println("Processo removido");
                return;
            }
        }
        System.out.println("Processo não encontrado");
    }

    public void showMemory(){
        System.out.println("\n=== MEMÓRIA RAM ===");
        for (Partition p : partitions){
            p.print();
        }
        System.out.println("\n=== SWAP (DISCO) ===");
        for (Process p : swap){
            System.out.println(p.getName() + " (" + p.getSize() + "KB");
        }
    }
}
