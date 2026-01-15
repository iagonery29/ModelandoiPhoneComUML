package equipamentos.iphone;

import equipamentos.navegador.NavegadorInternet;
import equipamentos.reprodutormusical.ReprodutorMusical;
import equipamentos.telefone.AparelhoTelefonico;

public class iPhone implements AparelhoTelefonico, ReprodutorMusical, NavegadorInternet {

    @Override
    public void atender() {
        // TODO Auto-generated method stub
        System.out.println("Atendendo por iPhone");
    }

    @Override
    public void iniciarCorreioVoz() {
        // TODO Auto-generated method stub
        System.out.println("Inciando correio de voz por iPhone");
    }

    @Override
    public void ligar(String numero) {
        // TODO Auto-generated method stub
        System.out.println("Ligando para " + numero + " por iPhone");
    }

    @Override
    public void pausar() {
        // TODO Auto-generated method stub
        System.out.println("Pausado reprodutor do iPhone");
    }

    @Override
    public void selecionarMusica(String musica) {
        // TODO Auto-generated method stub
        System.out.println("Selecionado " + musica + " em iPhone");
    }

    @Override
    public void tocar() {
        // TODO Auto-generated method stub
        System.out.println("Reprodutor do iPhone tocando");
    }

    @Override
    public void adicionarNovaAba() {
        // TODO Auto-generated method stub
        System.out.println("Nova aba adicionada em iPhone");
    }

    @Override
    public void atualizarPagina() {
        // TODO Auto-generated method stub
        System.out.println("Página de navegador iPhone atualizada");
    }

    @Override
    public void exibirPagina(String url) {
        // TODO Auto-generated method stub
        System.out.println("Exibindo página " + url + " em iPhone");
    }
    
}
