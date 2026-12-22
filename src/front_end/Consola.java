package front_end;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Consola {

    private final Scanner scanner = new Scanner(System.in);

    public void escrever(String mensagem) {
        System.out.println(mensagem);
    }

    public void escreverErro(String mensagem) {
        System.err.println(mensagem); //aparece em vermelho
    }

    //escreve mensagem na consola e depois lê o que a pessoa escreveu
    public String lerString(String mensagem) {
        escrever(mensagem);
        return scanner.nextLine();
    }

    public int lerInteiro(String mensagem) {
        Integer numero = null;
        String texto;

        do {
            escrever(mensagem);
            texto = scanner.nextLine(); //vou ler na consola um texto

            try { //tenta
                numero = Integer.valueOf(texto); //método valueOf - recebe string e transforma em inteiro
            } catch (NumberFormatException e) { //tratamento do erro, se o erro for deste tipo faz....
                escreverErro(texto + " não é um número inteiro válido."); //...chamar a função e passar esta mensagem
            }

        } while (numero == null); //até o valor seja válido

        return numero;
    }

    //serve para fazer os menus
    public int lerInteiro(String[] opcoes) { //recebe array com texto e imprime-lo
        Integer numero = null;
        String texto = "";

        do {
            escrever("Selecione uma das seguintes opcões:");
            for (int i = 0; i < opcoes.length; i++) {
                escrever((i + 1) + " - " + opcoes[i]);
            }

            try {
                texto = scanner.nextLine();
                numero = Integer.valueOf(texto);
            } catch (NumberFormatException e) {
                escreverErro(texto + " não é uma opção válida");
            }

            if (numero == null || numero <= 0 || numero > opcoes.length) {
                numero = null;
                escreverErro(texto + " não é uma opção válida");
            }

        } while (numero == null);

        return numero;
    }

    public double lerDecimal(String mensagem) { //ler decimal
        Double numero = null;
        String texto;

        do {
            escrever(mensagem);
            texto = scanner.nextLine();

            try {
                numero = Double.valueOf(texto);
            } catch (NumberFormatException e) {
                escreverErro(texto + " não é um número decimal válido.");
            }
        } while (numero == null);

        return numero;
    }
    
    public LocalDate lerData(String mensagem){ //lê data no formato aaaa-mm-dd
        LocalDate data = null;
        
        do{
            escrever(mensagem);
            String texto = scanner.nextLine();
            try{
                data = LocalDate.parse(texto);
            } catch(DateTimeParseException e){
                escreverErro(texto + " não é uma data válida (use aaaa-mm-dd).");
            }
        } while (data == null);
        
        return data;
    }
}
