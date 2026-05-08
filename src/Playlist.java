import java.util.ArrayList;
import java.util.List;

public abstract class Playlist {
    private String nome;
    protected List<Musica> musicas;

    public Playlist(String nome) {
        this.nome = nome;
        this.musicas = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void adicionarMusica(Musica musica) {
        musicas.add(musica);
    }

    public List<Musica> getMusicas() {
        return musicas;
    }

    // Método polimórfico
    public abstract void tocarPlaylist();
}