public class Partition {
    private int size;
    private Process process;

    public Partition(int size) {
        this.size = size;
    }

    public boolean isFree(){
        return process == null;
    }
    public boolean allocate(Process p){
        if(isFree() && p.getSize() <= size){
            process = p;
            return true;
        }
        return false;
    }
    public void free(){
        process = null;
    }
    public void print(){
        if(process == null){
            System.out.println("[LIVRE] - " + size + "KB");
        }else {
            System.out.println(process.getName() + "(" + process.getSize() + "KB) em " + size + "KB");
        }
    }
}
