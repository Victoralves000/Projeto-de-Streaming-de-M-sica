public class PlaylistInteligente extends Playlist {
    public PlaylistInteligente(String nome) {
        super(nome);
    }

    @Override
    public void tocarPlaylist() {
        System.out.println("🤖 Tocando playlist inteligente com recomendações automáticas...");
    }
}