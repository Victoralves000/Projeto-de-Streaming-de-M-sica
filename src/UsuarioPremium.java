public class UsuarioPremium extends Usuario {
    private final String plano;

    public UsuarioPremium(String nome, String plano) {
        super(nome);
        this.plano = plano;
    }

    @Override
    public void reproduzirMusica(Musica musica) {
        System.out.println("[" + this.plano + "] Reproduzindo em ALTA QUALIDADE sem anúncios: " + musica.getTitulo());
    }

    public String getPlano() {
        return plano;
    }
}