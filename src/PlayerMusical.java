import java.util.Scanner;

// Classe que representa uma música
class Musica {
    String titulo;
    String artista;
    String album;
    int duracao; // em segundos

    public Musica(String titulo, String artista, String album, int duracao) {
        this.titulo = titulo;
        this.artista = artista;
        this.album = album;
        this.duracao = duracao;
    }

    @Override
    public String toString() {
        int minutos = duracao / 60;
        int segundos = duracao % 60;
        return String.format("🎵 %s - %s | Álbum: %s | Duração: %d:%02d",
                titulo, artista, album, minutos, segundos);
    }
}

// Nó da lista duplamente encadeada
class NoDuplo {
    Musica musica;
    NoDuplo anterior, proximo;

    public NoDuplo(Musica musica) {
        this.musica = musica;
        this.anterior = null;
        this.proximo = null;
    }
}

// Implementação da lista duplamente ligada
class ListaMusicas {
    private NoDuplo inicio;
    private NoDuplo fim;
    private NoDuplo atual; // música sendo tocada

    // Adiciona música no fim
    public void adicionarNoFim(Musica musica) {
        NoDuplo novo = new NoDuplo(musica);
        if (inicio == null) {
            inicio = fim = atual = novo;
        } else {
            fim.proximo = novo;
            novo.anterior = fim;
            fim = novo;
        }
    }

    // Adiciona música no início
    public void adicionarNoInicio(Musica musica) {
        NoDuplo novo = new NoDuplo(musica);
        if (inicio == null) {
            inicio = fim = atual = novo;
        } else {
            novo.proximo = inicio;
            inicio.anterior = novo;
            inicio = novo;
        }
    }

    // Adiciona música em posição específica
    public void adicionarNaPosicao(Musica musica, int pos) {
        if (inicio == null || pos <= 1) {
            adicionarNoInicio(musica);
            return;
        }
        NoDuplo aux = inicio;
        int contador = 1;
        while (aux.proximo != null && contador < pos - 1) {
            aux = aux.proximo;
            contador++;
        }
        NoDuplo novo = new NoDuplo(musica);
        novo.proximo = aux.proximo;
        novo.anterior = aux;
        if (aux.proximo != null)
            aux.proximo.anterior = novo;
        else
            fim = novo;
        aux.proximo = novo;
    }

    // Remove música por título
    public void removerPorTitulo(String titulo) {
        if (inicio == null) {
            System.out.println("Playlist vazia!");
            return;
        }
        NoDuplo aux = inicio;
        while (aux != null && !aux.musica.titulo.equalsIgnoreCase(titulo)) {
            aux = aux.proximo;
        }
        if (aux == null) {
            System.out.println("Música não encontrada!");
            return;
        }
        if (aux == inicio) inicio = aux.proximo;
        if (aux == fim) fim = aux.anterior;
        if (aux.anterior != null) aux.anterior.proximo = aux.proximo;
        if (aux.proximo != null) aux.proximo.anterior = aux.anterior;

        System.out.println("Música removida: " + aux.musica.titulo);

        if (atual == aux) atual = aux.proximo != null ? aux.proximo : aux.anterior;
    }

    // Listar músicas
    public void listarMusicas() {
        if (inicio == null) {
            System.out.println("Playlist vazia!");
            return;
        }
        NoDuplo aux = inicio;
        System.out.println("\n🎧 Playlist Atual:");
        while (aux != null) {
            System.out.println(aux.musica);
            aux = aux.proximo;
        }
    }

    // Tocar música atual
    public void tocarAtual() {
        if (atual == null) {
            System.out.println("Nenhuma música selecionada!");
            return;
        }
        System.out.println("\n▶ Tocando agora:");
        System.out.println(atual.musica);
    }

    // Próxima música
    public void proxima() {
        if (atual == null || atual.proximo == null) {
            System.out.println("Você já está na última música!");
            return;
        }
        atual = atual.proximo;
        tocarAtual();
    }

    // Música anterior
    public void anterior() {
        if (atual == null || atual.anterior == null) {
            System.out.println("Você já está na primeira música!");
            return;
        }
        atual = atual.anterior;
        tocarAtual();
    }

    // Ordenar playlist (por título ou artista)
    public void ordenarPor(String criterio) {
        if (inicio == null) return;

        boolean trocou;
        do {
            trocou = false;
            NoDuplo aux = inicio;

            while (aux.proximo != null) {
                boolean cond = false;

                if (criterio.equalsIgnoreCase("titulo"))
                    cond = aux.musica.titulo.compareToIgnoreCase(aux.proximo.musica.titulo) > 0;
                else if (criterio.equalsIgnoreCase("artista"))
                    cond = aux.musica.artista.compareToIgnoreCase(aux.proximo.musica.artista) > 0;

                if (cond) {
                    Musica temp = aux.musica;
                    aux.musica = aux.proximo.musica;
                    aux.proximo.musica = temp;
                    trocou = true;
                }
                aux = aux.proximo;
            }
        } while (trocou);

        System.out.println("Playlist ordenada por " + criterio + "!");
    }

    // Buscar música por título
    public void buscarPorTitulo(String titulo) {
        NoDuplo aux = inicio;
        while (aux != null) {
            if (aux.musica.titulo.equalsIgnoreCase(titulo)) {
                System.out.println("🎶 Música encontrada:\n" + aux.musica);
                atual = aux;
                return;
            }
            aux = aux.proximo;
        }
        System.out.println("Música não encontrada!");
    }
}

// Classe principal com menu
public class PlayerMusical {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaMusicas playlist = new ListaMusicas();
        int opcao;

        do {
            System.out.println("\n🎼 === Gerenciador de Músicas ===");
            System.out.println("1. Próxima música");
            System.out.println("2. Música anterior");
            System.out.println("3. Ordenar playlist");
            System.out.println("4. Tocar música atual");
            System.out.println("5. Adicionar música");
            System.out.println("6. Remover música");
            System.out.println("7. Listar músicas");
            System.out.println("8. Buscar música");
            System.out.println("9. Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> playlist.proxima();
                case 2 -> playlist.anterior();
                case 3 -> {
                    System.out.print("Ordenar por (titulo/artista): ");
                    String crit = sc.nextLine();
                    playlist.ordenarPor(crit);
                }
                case 4 -> playlist.tocarAtual();
                case 5 -> {
                    System.out.print("Título: ");
                    String titulo = sc.nextLine();
                    System.out.print("Artista: ");
                    String artista = sc.nextLine();
                    System.out.print("Álbum: ");
                    String album = sc.nextLine();
                    System.out.print("Duração (segundos): ");
                    int duracao = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Posição (0=início, -1=fim, ou número específico): ");
                    int pos = sc.nextInt();
                    sc.nextLine();

                    Musica nova = new Musica(titulo, artista, album, duracao);
                    if (pos == 0) playlist.adicionarNoInicio(nova);
                    else if (pos == -1) playlist.adicionarNoFim(nova);
                    else playlist.adicionarNaPosicao(nova, pos);
                    System.out.println("Música adicionada!");
                }
                case 6 -> {
                    System.out.print("Digite o título da música a remover: ");
                    String rem = sc.nextLine();
                    playlist.removerPorTitulo(rem);
                }
                case 7 -> playlist.listarMusicas();
                case 8 -> {
                    System.out.print("Digite o título da música a buscar: ");
                    String busca = sc.nextLine();
                    playlist.buscarPorTitulo(busca);
                }
                case 9 -> System.out.println("Encerrando o programa...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 9);
        sc.close();
    }
}
