public class UsuarioFree extends Usuario {
    public UsuarioFree(String nome) {
        super(nome);
    }

    @Override
    public void reproduzirMusica(Musica musica) {
        System.out.println("🎵 Reproduzindo em QUALIDADE PADRÃO com anúncios: " + musica.getTitulo());
    }
}