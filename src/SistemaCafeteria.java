import java.util.Scanner;

// Classe que representa um pedido
class Pedido {
    int id;
    String descricao;

    public Pedido(int id, String descricao) {
        this.id = id;
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return "Pedido [ID=" + id + ", Descrição=" + descricao + "]";
    }
}

// Nó genérico para a lista simplesmente ligada
class No {
    Pedido pedido;
    No proximo;

    public No(Pedido pedido) {
        this.pedido = pedido;
        this.proximo = null;
    }
}

// Implementação da Fila
class FilaPedidos {
    private No inicio, fim;

    public void enqueue(Pedido pedido) {
        No novo = new No(pedido);
        if (fim == null) {
            inicio = fim = novo;
        } else {
            fim.proximo = novo;
            fim = novo;
        }
    }

    public Pedido dequeue() {
        if (inicio == null) return null;
        Pedido p = inicio.pedido;
        inicio = inicio.proximo;
        if (inicio == null) fim = null;
        return p;
    }

    public void printQueue() {
        if (inicio == null) {
            System.out.println("Nenhum pedido pendente.");
            return;
        }
        No atual = inicio;
        System.out.println("Pedidos Pendentes:");
        while (atual != null) {
            System.out.println(atual.pedido);
            atual = atual.proximo;
        }
    }

    public boolean isEmpty() {
        return inicio == null;
    }
}

// Implementação da Pilha
class PilhaCancelados {
    private No topo;

    public void push(Pedido pedido) {
        No novo = new No(pedido);
        novo.proximo = topo;
        topo = novo;
    }

    public Pedido pop() {
        if (topo == null) return null;
        Pedido p = topo.pedido;
        topo = topo.proximo;
        return p;
    }

    public void printStack() {
        if (topo == null) {
            System.out.println("Nenhum pedido cancelado.");
            return;
        }
        No atual = topo;
        System.out.println("Pedidos Cancelados:");
        while (atual != null) {
            System.out.println(atual.pedido);
            atual = atual.proximo;
        }
    }

    public boolean isEmpty() {
        return topo == null;
    }
}

// Classe principal que gerencia as operações
public class SistemaCafeteria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FilaPedidos fila = new FilaPedidos();
        PilhaCancelados pilha = new PilhaCancelados();
        int contador = 1;
        int opcao;

        do {
            System.out.println("\n=== Sistema de Pedidos - Cafeteria ===");
            System.out.println("1. Adicionar novo pedido");
            System.out.println("2. Atender pedido");
            System.out.println("3. Cancelar pedido");
            System.out.println("4. Restaurar pedido cancelado");
            System.out.println("5. Imprimir pedidos pendentes");
            System.out.println("6. Imprimir pedidos cancelados");
            System.out.println("7. Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Descrição do pedido: ");
                    String desc = sc.nextLine();
                    fila.enqueue(new Pedido(contador++, desc));
                    break;
                case 2:
                    Pedido atendido = fila.dequeue();
                    if (atendido == null)
                        System.out.println("Nenhum pedido pendente.");
                    else
                        System.out.println("Pedido atendido: " + atendido);
                    break;
                case 3:
                    Pedido cancelado = fila.dequeue();
                    if (cancelado == null)
                        System.out.println("Nenhum pedido pendente para cancelar.");
                    else {
                        pilha.push(cancelado);
                        System.out.println("Pedido cancelado: " + cancelado);
                    }
                    break;
                case 4:
                    Pedido restaurado = pilha.pop();
                    if (restaurado == null)
                        System.out.println("Nenhum pedido cancelado para restaurar.");
                    else {
                        fila.enqueue(restaurado);
                        System.out.println("Pedido restaurado: " + restaurado);
                    }
                    break;
                case 5:
                    fila.printQueue();
                    break;
                case 6:
                    pilha.printStack();
                    break;
                case 7:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 7);
        sc.close();
    }
}
