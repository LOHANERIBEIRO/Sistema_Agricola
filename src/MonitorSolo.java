import java.util.ArrayList;
import java.util.Scanner;

public class MonitorSolo {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        // SIMULAÇÃO DO BANCO DE DADOS: Uma lista que vai guardar nossos objetos 'Solo'
        ArrayList<Solo> bancoDeDadosFake = new ArrayList<>();
        
        String continuar = "s";

        System.out.println("=== SISTEMA DE MONITORAMENTO AGRÍCOLA ===");

        // Laço de repetição: Permite cadastrar várias leituras até você decidir parar
        while (continuar.equalsIgnoreCase("s")) {
            
            System.out.print("\nIdentificação do Talhão/Área: ");
            String area = teclado.next();
            
            System.out.print("Digite a umidade atual do solo (%): ");
            double umidadeDigitada = teclado.nextDouble();

            // Criamos o objeto com os dados digitados
            Solo novoSolo = new Solo(umidadeDigitada, area);

            // COMANDO DE INSERÇÃO: Adicionamos o objeto dentro do nosso "banco de dados"
            bancoDeDadosFake.add(novoSolo);
            System.out.println("-> Dados enviados para o banco com sucesso!");

            System.out.print("\nDeseja registrar outra leitura? (s/n): ");
            continuar = teclado.next();
        }

        // --- HORA DO RELATÓRIO (Buscando dados do banco) ---
        System.out.println("\n=========================================");
        System.out.println("   HISTÓRICO DE LEITURAS SALVAS NO BANCO ");
        System.out.println("=========================================");
        
        // Esse laço passa por cada 'Solo' que guardamos dentro da nossa lista
        for (Solo s : bancoDeDadosFake) {
            System.out.print("Área: " + s.getLocalizacao() + " | Umidade: " + s.getUmidade() + "% -> ");
            
            if (s.getUmidade() < 40.0) {
                System.out.println("[⚠️ IRRIGAÇÃO NECESSÁRIA]");
            } else {
                System.out.println("[✅ SOLO ESTÁVEL]");
            }
        }

        System.out.println("\nTotal de registros armazenados: " + bancoDeDadosFake.size());
        teclado.close();
    }
}