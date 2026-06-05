package br.edu.ifsuldeminas.mch.sd.protobuf;

import br.edu.ifsuldeminas.mch.sd.pojos.Address;
import br.edu.ifsuldeminas.mch.sd.pojos.Person;

import java.io.File;
import java.util.Date;

/**
 * Teste completo do ciclo serialização → desserialização com Protocol Buffers.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  PROTOBUF - Teste de Serialização      ");
        System.out.println("========================================");

        Address address  = new Address("Rua Gabriel Junqueira", 20, "Centro", "37.120-000", "Paraguaçu", "MG");
        Person  original = new Person("Rullian Santos", "133.311.256.45", new Date(), address);

        try {
            ProtoWriter.write(original, ProtoWriter.FILE_PATH);
            File f = new File(ProtoWriter.FILE_PATH);
            System.out.println("Arquivo gerado : " + f.getAbsolutePath());
            System.out.println("Tamanho        : " + f.length() + " bytes");
        } catch (Exception e) {
            System.out.println("[ERRO] Serialização falhou.");
            e.printStackTrace();
            return;
        }

        Person recovered;
        try {
            recovered = ProtoReader.read(ProtoWriter.FILE_PATH);
        } catch (Exception e) {
            System.out.println("[ERRO] Desserialização falhou.");
            e.printStackTrace();
            return;
        }

        System.out.println("\nDados recuperados:");
        System.out.println(recovered);
        System.out.println(recovered.getAddress());
        System.out.println("\n[OK] Ciclo Protobuf concluído com sucesso.");
    }
}
