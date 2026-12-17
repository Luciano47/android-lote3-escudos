import com.luciano.escudos.Escudos;
public class Testar100 {
    static int ok=0,total=0;
    static void c(boolean v){ total++; if(v) ok++; else System.out.println("FALHOU #"+total); }
    public static void main(String[] a){
        // 1 Logs 10
        c(Escudos.logSuspeito("senha errada",0));
        c(Escudos.logSuspeito("acesso negado",0));
        c(Escudos.logSuspeito("port scan detectado",0));
        c(Escudos.logSuspeito("union select *",0));
        c(Escudos.logSuspeito("../etc/passwd",0));
        c(Escudos.logSuspeito("root login",0));
        c(Escudos.logSuspeito("ok",5));
        c(Escudos.logSuspeito("ok",9));
        c(!Escudos.logSuspeito("login ok",0));
        c(!Escudos.logSuspeito("backup feito",2));
        // 2 Senha vazada 10
        c(Escudos.senhaVazada("1234567890"));
        c(Escudos.senhaVazada("senha12345"));
        c(Escudos.senhaVazada("qwerty12345"));
        c(Escudos.senhaVazada("admin12345"));
        c(Escudos.senhaVazada("curta"));
        c(Escudos.senhaVazada(null));
        c(Escudos.senhaVazada("luciano2026!"));
        c(!Escudos.senhaVazada("Tr7!kQ9#mZ2x"));
        c(!Escudos.senhaVazada("Fortaleza#2026x"));
        c(!Escudos.senhaVazada("Mosca!Imune99"));
        // 3 Cofre senhas 10
        c(Escudos.cofreSenhasAbrir(true,true,0));
        c(Escudos.cofreSenhasAbrir(true,true,2));
        c(!Escudos.cofreSenhasAbrir(true,true,3));
        c(!Escudos.cofreSenhasAbrir(false,true,0));
        c(!Escudos.cofreSenhasAbrir(true,false,0));
        c(!Escudos.cofreSenhasAbrir(false,false,9));
        c(Escudos.cofreSenhasAbrir(true,true,1));
        c(!Escudos.cofreSenhasAbrir(true,true,10));
        c(!Escudos.cofreSenhasAbrir(false,true,1));
        c(!Escudos.cofreSenhasAbrir(true,false,2));
        // 4 Vite 10
        c(!Escudos.viteRisco("atual",false,"servidor ok"));
        c(Escudos.viteRisco("atual",true,""));
        c(Escudos.viteRisco("vulneravel",false,""));
        c(Escudos.viteRisco("antiga",false,""));
        c(Escudos.viteRisco(null,false,""));
        c(Escudos.viteRisco("",false,""));
        c(Escudos.viteRisco("atual",false,"backdoor no log"));
        c(Escudos.viteRisco("atual",false,"eval( codigo"));
        c(!Escudos.viteRisco("6.0",false,"pronto"));
        c(Escudos.viteRisco("atual",false,"shell aberta"));
        // 5 Mosca Internet 10
        c(Escudos.paginaProtegida(true,true));
        c(!Escudos.paginaProtegida(true,false));
        c(!Escudos.paginaProtegida(false,true));
        c(!Escudos.paginaProtegida(false,false));
        c(Escudos.paginaProtegida(true,true)==true);
        c(Escudos.paginaProtegida(false,true)==false);
        c(Escudos.sha256("mosca").length()==64);
        Escudos.Mosca m=new Escudos.Mosca("pagina");
        c(m.integro("pagina"));
        c(!m.integro("pagina mexida"));
        c(m.ovoArmadilha("pagina mexida") && m.anomalias()==1);
        // 6 Drone 10
        c(Escudos.dronePermitir(true,true,"decolar"));
        c(Escudos.dronePermitir(true,true,"pousar"));
        c(Escudos.dronePermitir(true,true,"voltar"));
        c(Escudos.dronePermitir(true,true,"pairar"));
        c(Escudos.dronePermitir(true,true,"foto"));
        c(!Escudos.dronePermitir(false,true,"decolar"));
        c(!Escudos.dronePermitir(true,false,"decolar"));
        c(!Escudos.dronePermitir(false,false,"pousar"));
        c(!Escudos.dronePermitir(true,true,"invadir"));
        c(!Escudos.dronePermitir(true,true,""));
        // 7 Interacao 10
        c(Escudos.interacaoNova(37,38));
        c(!Escudos.interacaoNova(37,37));
        c(!Escudos.interacaoNova(37,36));
        c(Escudos.interacaoNova(0,1));
        c(!Escudos.interacaoNova(0,0));
        c(Escudos.interacaoNova(1,10));
        c(!Escudos.interacaoNova(10,1));
        c(Escudos.interacaoNova(128,129));
        c(!Escudos.interacaoNova(129,128));
        c(Escudos.interacaoNova(5,6));
        // 8 PHP 10
        c(Escudos.phpRisco("echo $_GET['x']"));
        c(Escudos.phpRisco("$a = $_POST['a']"));
        c(Escudos.phpRisco("eval($codigo)"));
        c(Escudos.phpRisco("shell_exec($cmd)"));
        c(Escudos.phpRisco("union select senha"));
        c(Escudos.phpRisco("md5($senha)"));
        c(!Escudos.phpRisco("htmlspecialchars($nome)"));
        c(!Escudos.phpRisco("password_hash($s, PASSWORD_DEFAULT)"));
        c(!Escudos.phpRisco("prepare com parametro"));
        c(!Escudos.phpRisco(""));
        // 9 Banco 10
        c(Escudos.bancoSeguro(true,true,true));
        c(!Escudos.bancoSeguro(false,true,true));
        c(!Escudos.bancoSeguro(true,false,true));
        c(!Escudos.bancoSeguro(true,true,false));
        c(!Escudos.bancoSeguro(false,false,false));
        c(Escudos.bancoSeguro(true,true,true)==true);
        c(!Escudos.bancoSeguro(false,false,true));
        c(!Escudos.bancoSeguro(false,true,false));
        c(!Escudos.bancoSeguro(true,false,false));
        c(Escudos.bancoSeguro(true,true,true)!=false);
        // 10 Impulsiona 10
        c(Escudos.divulgacaoLegitima("titulo forte"));
        c(Escudos.divulgacaoLegitima("descricao com capitulo"));
        c(Escudos.divulgacaoLegitima("shorts de divulgacao"));
        c(Escudos.divulgacaoLegitima("tag certa"));
        c(!Escudos.divulgacaoLegitima("bot de views"));
        c(!Escudos.divulgacaoLegitima("view falsa"));
        c(!Escudos.divulgacaoLegitima("like falso"));
        c(!Escudos.divulgacaoLegitima("comprar inscrito"));
        c(!Escudos.divulgacaoLegitima("nada"));
        c(Escudos.programas().length==11);
        System.out.println(ok+"/"+total);
        if(ok!=100||total!=100) System.exit(1);
    }
}
