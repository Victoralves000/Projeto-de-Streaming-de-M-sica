public class PlaylistNormal extends Playlist {
    public PlaylistNormal(String nome) {
        super(nome);
    }

    @Override
    public void tocarPlaylist() {
        System.out.println("▶ Tocando playlist normal...");
    }
}