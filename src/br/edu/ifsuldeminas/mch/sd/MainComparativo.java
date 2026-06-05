package br.edu.ifsuldeminas.mch.sd;

import br.edu.ifsuldeminas.mch.sd.avro.AvroReader;
import br.edu.ifsuldeminas.mch.sd.avro.AvroWriter;
import br.edu.ifsuldeminas.mch.sd.messagepack.MsgPackReader;
import br.edu.ifsuldeminas.mch.sd.messagepack.MsgPackWriter;
import br.edu.ifsuldeminas.mch.sd.pojos.Address;
import br.edu.ifsuldeminas.mch.sd.pojos.Person;
import br.edu.ifsuldeminas.mch.sd.protobuf.ProtoReader;
import br.edu.ifsuldeminas.mch.sd.protobuf.ProtoWriter;

import java.io.File;
import java.util.Date;

/**
 * Executa os três formatos em sequência e compara os tamanhos de arquivo gerados.
 */
public class MainComparativo {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║  COMPARATIVO: Protobuf  x  Avro  x  MessagePack  ║");
        System.out.println("╚══════════════════════════════════════════════════╝\n");

        Address address  = new Address("Rua Gabriel Junqueira", 20, "Centro", "37.120-000", "Paraguaçu", "MG");
        Person  original = new Person("Rullian Santos", "133.311.256.45", new Date(), address);

        // --- Protobuf ---
        System.out.println("--- Protocol Buffers ---");
        try {
            ProtoWriter.write(original, ProtoWriter.FILE_PATH);
            Person p = ProtoReader.read(ProtoWriter.FILE_PATH);
            long   s = new File(ProtoWriter.FILE_PATH).length();
            System.out.println("  Arquivo   : " + ProtoWriter.FILE_PATH + " (" + s + " bytes)");
            System.out.println("  Recuperado: " + p.getName() + " | " + p.getAddress());
        } catch (Exception e) { System.out.println("  [ERRO] " + e.getMessage()); }

        // --- Avro ---
        System.out.println("\n--- Apache Avro ---");
        try {
            AvroWriter.write(original, AvroWriter.FILE_PATH);
            Person p = AvroReader.read(AvroWriter.FILE_PATH);
            long   s = new File(AvroWriter.FILE_PATH).length();
            System.out.println("  Arquivo   : " + AvroWriter.FILE_PATH + " (" + s + " bytes)");
            System.out.println("  Recuperado: " + p.getName() + " | " + p.getAddress());
        } catch (Exception e) { System.out.println("  [ERRO] " + e.getMessage()); }

        // --- MessagePack ---
        System.out.println("\n--- MessagePack ---");
        try {
            MsgPackWriter.write(original, MsgPackWriter.FILE_PATH);
            Person p = MsgPackReader.read(MsgPackWriter.FILE_PATH);
            long   s = new File(MsgPackWriter.FILE_PATH).length();
            System.out.println("  Arquivo   : " + MsgPackWriter.FILE_PATH + " (" + s + " bytes)");
            System.out.println("  Recuperado: " + p.getName() + " | " + p.getAddress());
        } catch (Exception e) { System.out.println("  [ERRO] " + e.getMessage()); }

        System.out.println("\n╔══════════════════════════════════════════════════╗");
        System.out.println("║              Comparativo concluído.               ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
    }
}
