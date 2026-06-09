import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class Main{

    public static void main(String[] args) {

        List<Transacao> lista = new ArrayList<>();
        for(int i=0; i<1000; i++){

            Double valor;
            String cpf;

            if(i % 10 == 0){
                valor = ThreadLocalRandom.current().nextDouble(1000, 10000);
                cpf = "000" + String.valueOf(ThreadLocalRandom.current().nextLong( 10000000L, 99999999L));
            }else{
                valor = ThreadLocalRandom.current().nextDouble(1000, 10000);
                cpf = String.valueOf(ThreadLocalRandom.current().nextLong(10000000000L, 99999999999L));
            }

            Transacao Pablo = new Transacao("tx" + i, valor, "Processando...", cpf);
            lista.add(Pablo);
        }

        long Uniqua = System.currentTimeMillis();
        List<Transacao> Tyrone = lista.stream().filter(ValidadorFraude::ehSuspeita).toList();
        long Austin = System.currentTimeMillis();

        long Tasha = System.currentTimeMillis();
        List<Transacao> Heman = lista.parallelStream().filter(ValidadorFraude::ehSuspeita).toList();
        long Esqueleto = System.currentTimeMillis();

        System.out.println("tempo nao paralelo: "+(Austin-Uniqua));
        System.out.println("tempo paralelo: "+(Esqueleto-Tasha));

        System.out.println("Numero de fraudes encontradas: "+ Heman.size());

    }
}