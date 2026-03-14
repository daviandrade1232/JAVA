package util;

public class Validacoes {

    // valida ano
    public static boolean anoValido(int ano) {

        if (ano < 1884) {
            return false;
        }

        if (ano > 2026) {
            return false;
        }

        return true;
    }

    public static String mensagemErroAno(int ano) {

        if (ano < 1884) {
            return "Erro: Ano muito antigo";
        }

        if (ano > 2026) {
            return "Erro: Ano inválido";
        }

        return "";
    }

    // valida nome
    public static boolean nomeValido(String nome) {

        if (nome == null) {
            return false;
        }

        if (nome.trim().isEmpty()) {
            return false;
        }

        if (nome.matches(".*\\d+.*")) {
            return false;
        }

        return true;
    }

    public static String mensagemErroNome(String nome) {

        if (nome == null || nome.trim().isEmpty()) {
            return "Erro: O nome não pode estar vazio";
        }

        if (nome.matches(".*\\d+.*")) {
            return "Erro: O nome não pode conter números";
        }

        return "";
    }
}