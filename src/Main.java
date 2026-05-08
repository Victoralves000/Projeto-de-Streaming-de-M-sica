import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Musica> bancoMusicas = new ArrayList<>();
        List<Usuario> bancoUsuarios = new ArrayList<>();
        List<Playlist> bancoPlaylists = new ArrayList<>();

        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n========== MENU SPOTIFY CLONE ==========");
            System.out.println("1. Cadastrar Música");
            System.out.println("2. Cadastrar Usuário");
            System.out.println("3. Criar Playlist");
            System.out.println("4. Visualizar Tudo (Relatório)");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            
            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número válido.");
                continue;
            }

            switch (opcao) {
                case 1: // Cadastrar Música
                    System.out.println("\n--- Cadastro de Música ---");
                    System.out.print("Título: ");
                    String titulo = scanner.nextLine();
                    System.out.print("Artista: ");
                    String artista = scanner.nextLine();
                    System.out.print("Duração (segundos): ");
                    int duracao = Integer.parseInt(scanner.nextLine());
                    System.out.print("Gênero: ");
                    String genero = scanner.nextLine();
                    
                    bancoMusicas.add(new Musica(titulo, artista, duracao, genero));
                    System.out.println("✔ Música cadastrada com sucesso!");
                    break;

                case 2: // Cadastrar Usuário
                    System.out.println("\n--- Cadastro de Usuário ---");
                    System.out.print("Nome: ");
                    String nomeU = scanner.nextLine();
                    System.out.print("Tipo (1-Free, 2-Premium): ");
                    int tipoU = Integer.parseInt(scanner.nextLine());

                    if (tipoU == 2) {
                        System.out.print("Nome do Plano: ");
                        String plano = scanner.nextLine();
                        bancoUsuarios.add(new UsuarioPremium(nomeU, plano));
                    } else {
                        bancoUsuarios.add(new UsuarioFree(nomeU));
                    }
                    System.out.println("✔ Usuário cadastrado!");
                    break;

                case 3: // Criar Playlist
                    if (bancoMusicas.isEmpty()) {
                        System.out.println("❌ Erro: Cadastre ao menos uma música primeiro.");
                        break;
                    }
                    System.out.println("\n--- Criar Playlist ---");
                    System.out.print("Nome da Playlist: ");
                    String nomeP = scanner.nextLine();
                    System.out.print("Tipo (1-Normal, 2-Inteligente): ");
                    int tipoP = Integer.parseInt(scanner.nextLine());

                    Playlist novaP = (tipoP == 2) ? new PlaylistInteligente(nomeP) : new PlaylistNormal(nomeP);
                    
                    System.out.println("Músicas disponíveis:");
                    for (int i = 0; i < bancoMusicas.size(); i++) {
                        System.out.println(i + ". " + bancoMusicas.get(i).getTitulo());
                    }
                    System.out.print("Digite os índices das músicas separados por vírgula (ex: 0,1,2): ");
                    String[] indices = scanner.nextLine().split(",");
                    for (String idx : indices) {
                        novaP.adicionarMusica(bancoMusicas.get(Integer.parseInt(idx.trim())));
                    }
                    
                    bancoPlaylists.add(novaP);
                    System.out.println("✔ Playlist criada!");
                    break;

                case 4: // Visualizar Tudo
                    System.out.println("\n========== RELATÓRIO GERAL ==========");
                    System.out.println("--- USUÁRIOS ---");
                    for (Usuario u : bancoUsuarios) {
                        System.out.println("- " + u.getNome() + " (" + u.getClass().getSimpleName() + ")");
                    }

                    System.out.println("\n--- PLAYLISTS ---");
                    for (Playlist p : bancoPlaylists) {
                        System.out.println("\nPlaylist: " + p.getNome());
                        p.tocarPlaylist(); // Polimorfismo
                        for (Musica m : p.getMusicas()) {
                            System.out.println("  -> " + m.toString());
                        }
                    }
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }
        scanner.close();
    }
}