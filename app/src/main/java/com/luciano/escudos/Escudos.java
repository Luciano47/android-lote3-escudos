package com.luciano.escudos;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;

/** Lote 3: mais 10 programas rodando no Android Studio.
 *  Logica pura em Java (sem Android), para testar 100/100 fora do aparelho.
 *  Mosca de Seguranca sempre ativa: vigia, alerta e bloqueia anomalia. */
public final class Escudos {
    private Escudos() {}

    public static final class Mosca {
        private final String assinatura;
        private int anomalias = 0;
        public Mosca(String conteudoProtegido) { this.assinatura = sha256(conteudoProtegido); }
        public boolean integro(String conteudoAtual) { return assinatura.equals(sha256(conteudoAtual)); }
        public boolean ovoArmadilha(String conteudoAtual) {
            if (integro(conteudoAtual)) return false;
            anomalias++; return true;
        }
        public int anomalias() { return anomalias; }
    }

    public static String sha256(String s) {
        try {
            byte[] h = MessageDigest.getInstance("SHA-256").digest(s.getBytes(StandardCharsets.UTF_8));
            StringBuilder b = new StringBuilder();
            for (byte x : h) b.append(String.format("%02x", x));
            return b.toString();
        } catch (Exception e) { throw new IllegalStateException(e); }
    }

    static boolean contem(String texto, String... sinais) {
        String t = texto == null ? "" : texto.toLowerCase(Locale.ROOT);
        for (String s : sinais) if (t.contains(s)) return true;
        return false;
    }

    // 1) Analisador de Logs
    public static boolean logSuspeito(String linha, int falhasSeguidas) {
        if (falhasSeguidas >= 5) return true;
        return contem(linha, "senha errada", "acesso negado", "port scan",
                "union select", "../", "root login", "shell");
    }

    // 2) Detector de Senha Vazada
    public static boolean senhaVazada(String senha) {
        if (senha == null || senha.length() < 10) return true;
        String s = senha.toLowerCase(Locale.ROOT);
        return s.equals("1234567890") || s.contains("senha") || s.contains("qwerty")
                || s.contains("admin") || s.contains("luciano");
    }

    // 3) Cofre de Senhas Fortaleza
    public static boolean cofreSenhasAbrir(boolean mestraCerta, boolean mestraForte, int erros) {
        return mestraCerta && mestraForte && erros < 3;
    }

    // 4) Escudo Vite
    public static boolean viteRisco(String versao, boolean hostExposto, String log) {
        if (hostExposto) return true;
        if (contem(log, "backdoor", "eval(", "shell")) return true;
        return versao == null || versao.isEmpty() || contem(versao, "vulneravel", "antiga");
    }

    // 5) Mosca Internet: so com Mosca instalada pelo dono da pagina
    public static boolean paginaProtegida(boolean moscaInstalada, boolean donoAutorizou) {
        return moscaInstalada && donoAutorizou;
    }

    // 6) Controle Drone: so o drone proprio, comando assinado
    public static boolean dronePermitir(boolean droneProprio, boolean comandoAssinado, String comando) {
        if (!droneProprio || !comandoAssinado) return false;
        return contem(comando, "decolar", "pousar", "voltar", "pairar", "foto");
    }

    // 7) Monitor Interacao GitHub
    public static boolean interacaoNova(int antes, int agora) {
        return agora > antes;
    }

    // 8) Seguranca PHP
    public static boolean phpRisco(String codigo) {
        return contem(codigo, "$_get[", "$_post[", "eval(", "shell_exec",
                "union select", "md5($senha", "echo $_");
    }

    // 9) Protecao Banco de Dados
    public static boolean bancoSeguro(boolean consultaParametrizada, boolean usuarioMinimo,
                                      boolean senhaForte) {
        return consultaParametrizada && usuarioMinimo && senhaForte;
    }

    // 10) Impulsiona YouTube: divulgacao legitima, nunca bots
    public static boolean divulgacaoLegitima(String metodo) {
        if (contem(metodo, "bot", "view falsa", "like falso", "comprar inscrito")) return false;
        return contem(metodo, "titulo", "descricao", "capitulo", "shorts", "tag");
    }

    public static String[] programas() {
        return new String[]{
            "1. Analisador de Logs","2. Detector de Senha Vazada",
            "3. Cofre de Senhas Fortaleza","4. Escudo Vite","5. Mosca Internet",
            "6. Controle Drone (so o proprio)","7. Monitor Interacao GitHub",
            "8. Seguranca PHP","9. Protecao Banco de Dados",
            "10. Impulsiona YouTube","Mosca Imune sempre ativa"};
    }

    public static String demonstracao() {
        StringBuilder b = new StringBuilder();
        for (String p : programas()) b.append(p).append("\n");
        b.append("\nLog suspeito? ").append(logSuspeito("senha errada", 6));
        b.append("\nSenha vazada? ").append(senhaVazada("senha12345"));
        b.append("\nVite exposto? ").append(viteRisco("atual", true, ""));
        b.append("\nDrone de outro? ").append(dronePermitir(false, true, "decolar"));
        b.append("\nBot no YouTube? ").append(divulgacaoLegitima("bot de views"));
        return b.toString();
    }
}
