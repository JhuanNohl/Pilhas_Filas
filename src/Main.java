public class Main {
    public static void main(String[] args) {

        // TESTE NAVEGADOR
        Navegador nav = new Navegador();
        nav.acessar("google.com");
        nav.acessar("youtube.com");
        nav.voltar();
        nav.avancar();
        nav.mostrarPagina();

        // TESTE SENHAS
        SistemaSenhas sistema = new SistemaSenhas();
        sistema.gerarSenha();
        sistema.gerarSenha();
        sistema.chamarProximo();
        sistema.mostrarHistorico();
    }
}