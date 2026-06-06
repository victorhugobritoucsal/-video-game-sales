import java.util.ArrayList;
import java.util.List;

public class GerenciadorDeJogos {
    
    private List<VideoGame> listaDeJogos;

    public GerenciadorDeJogos() {
        this.listaDeJogos = new ArrayList<>();
    }

    public void adicionar(VideoGame jogo) {
        listaDeJogos.add(jogo);
    }

    public VideoGame buscar(String nome) {
        for (VideoGame jogo : listaDeJogos) {
            if (jogo.getName().equalsIgnoreCase(nome)) {
                return jogo;
            }
        }
        return null;
    }

    public boolean remover(String nome) {
        VideoGame jogoParaRemover = buscar(nome);
        
        if (jogoParaRemover != null) {
            listaDeJogos.remove(jogoParaRemover);
            return true;
        }
        return false;
    }
}