
public class Pilha implements TAD_Pilha {

    private int topo; // Topo da Pilha
    private int MAX; // Tamanho da Pilha
    private Object memo[]; // Elementos da Pilha (objeto genérico)

    // Método construtor que inicializa a Pilha no estado vazia
    public Pilha() {
        topo = -1;
        MAX = 30;
        memo = new Object[MAX];
    }

    public Pilha(int qtde) {
        topo = -1;
        MAX = qtde;
        memo = new Object[MAX];
    }

    public boolean isEmpty() {
        return (topo == -1);
    }

    public boolean isFull() {
        return (topo == MAX - 1);
    }

    public Object push(Object x) {
        if (!isFull()) {
            memo[++topo] = x;
            return x;
        } else {
            return null;
        }
    }

    public String toString() {
        if (!isEmpty()) {
            String msg = "";
            for (int i = 0; i <= topo; i++) {
                msg += "\n  " + memo[i].toString();

            }
            return ("P: [ " + msg + "\n]");
        } else {
            return "Pilha Vazia!";
        }
    }

    public Object pop() {
        if (!isEmpty()) {
            return memo[topo--];
        } else {
            return null;
        }
    }

    public Object top() {
        if (!isEmpty()) {
            return memo[topo];
        } else {
            return null;
        }
    }

    public void print() {
        if (!isEmpty()) {
            String msg = "";
            for (int i = 0; i <= topo; i++) {
                msg += memo[i].toString() + ", ";
            }
            System.out.println("P: [ " + msg + " ]");
        } else {
            System.out.println("Pilha Vazia!!");
        }
    }

}
