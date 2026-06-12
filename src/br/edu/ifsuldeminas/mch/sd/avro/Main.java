package br.edu.ifsuldeminas.mch.sd.avro;

import br.edu.ifsuldeminas.mch.sd.pojos.Address;
import br.edu.ifsuldeminas.mch.sd.pojos.Person;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Main {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  AVRO - Teste de Serialização          ");
        System.out.println("========================================");

        // ── Aluno 1 - Rullian Santos ──────────────────────────
        Address address1 = new Address("Rua Gabriel Junqueira", 20, "Centro", "37.120-000", "Paraguaçu", "MG");
        Person  original1 = new Person("Rullian Santos", "133.311.256.45", new Date(), address1);

        testarCiclo(original1, "person1.avro");

        // ── Aluno 2 - Carlos Eduardo ──────────────────────────
        Date nascimento;
        try { nascimento = new SimpleDateFormat("dd/MM/yyyy").parse("14/01/2004"); }
        catch (Exception e) { nascimento = new Date(); }

        Address address2 = new Address("Rua Água Limpa de Cima", 0, "Água Limpa", "37727-000", "Silvianópolis", "MG");
        Person  original2 = new Person("Carlos Eduardo de Souza Oliveira", "165.192.776-65", nascimento, address2);

        testarCiclo(original2, "person2.avro");
    }

    private static void testarCiclo(Person original, String filePath) {
        System.out.println("\n-- Serializando: " + original.getName() + " --");

        try {
            AvroWriter.write(original, filePath);
            File f = new File(filePath);
            System.out.println("Arquivo gerado : " + f.getAbsolutePath());
            System.out.println("Tamanho        : " + f.length() + " bytes");
        } catch (Exception e) {
            System.out.println("[ERRO] Serialização falhou.");
            e.printStackTrace();
            return;
        }

        try {
            Person recovered = AvroReader.read(filePath);
            System.out.println("\nDados recuperados:");
            System.out.println(recovered);
            System.out.println(recovered.getAddress());
            System.out.println("[OK] Ciclo concluído com sucesso.");
        } catch (Exception e) {
            System.out.println("[ERRO] Desserialização falhou.");
            e.printStackTrace();
        }
    }
}