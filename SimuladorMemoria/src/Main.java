import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Memory memory = new Memory();
        VirtualMemory vm = new VirtualMemory();

        while (true){
            System.out.println("\n1 - Criar Processo");
            System.out.println("\n2 - Mostrar Memória");
            System.out.println("\n3 - Memória Virtual");
            System.out.println("\n0 - Sair");

            int op = sc.nextInt();

            switch (op){
                case 1:
                    System.out.println("\nNome: ");
                    String name = sc.next();

                    System.out.println("\nTamanho: ");
                    int size = sc.nextInt();
                    Process p = new Process(name, size);
                    memory.allocate(p);
                    vm.allocate(name, size);
                    break;
                case 2:
                    memory.showMemory();
                    break;
                case 3:
                    vm.showPages();
                    break;
                case 0:
                    return;
            }
        }
    }
}