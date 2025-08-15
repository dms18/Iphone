import interfaces.navegador;
import interfaces.reprodutorMusica;
import interfaces.telefone;

public class Iphone implements reprodutorMusica, navegador, telefone {


    public void exibirPagina(String url) {
        System.out.println("Exibindo a seguinte página: "+url);
    }

    public void adicionarNovaAba() {
        System.out.println("Adicionando nova aba");
    }

    public void atualizarPagina() {
        System.out.println("Atualizando a pagina web");
    }

    public void tocar() {
        System.out.println("Tocando musica");
    }

    public void pausar() {
        System.out.println("Pausando musica");
    }

    public void selecionarMusica(String musica) {
        System.out.println("Selecionando a musica: "+musica);
    }

    public void ligar(String numero) {
        System.out.println("Ligando para o numero: "+numero);
    }

    public void atender() {
        System.out.println("Atendendo ligação");
    }

    public void iniciarCorreioVoz() {
        System.out.println("Iniciando correio de voz");
    }
}