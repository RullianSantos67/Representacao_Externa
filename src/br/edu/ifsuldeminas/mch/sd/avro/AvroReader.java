package br.edu.ifsuldeminas.mch.sd.avro;

import br.edu.ifsuldeminas.mch.sd.pojos.Address;
import br.edu.ifsuldeminas.mch.sd.pojos.Person;
import org.apache.avro.io.BinaryDecoder;
import org.apache.avro.io.DecoderFactory;

import java.io.*;
import java.util.Date;

/**
 * Desserializa Person do Apache Avro Binary Encoding usando DecoderFactory.
 * Lê os campos na mesma ordem do schema definido no AvroWriter.
 */
public class AvroReader {

    public static Person read(String filePath) throws IOException {
        try (FileInputStream fis = new FileInputStream(filePath)) {
            BinaryDecoder decoder = DecoderFactory.get().binaryDecoder(fis, null);
            return readPerson(decoder);
        }
    }

    private static Person readPerson(BinaryDecoder dec) throws IOException {
        String  name    = dec.readString(null).toString();
        String  cpf     = dec.readString(null).toString();
        long    birthMs = dec.readLong();
        Address address = readAddress(dec);
        return new Person(name, cpf, new Date(birthMs), address);
    }

    private static Address readAddress(BinaryDecoder dec) throws IOException {
        String patio        = dec.readString(null).toString();
        int    number       = dec.readInt();
        String neighborhood = dec.readString(null).toString();
        String zipCode      = dec.readString(null).toString();
        String city         = dec.readString(null).toString();
        String state        = dec.readString(null).toString();
        return new Address(patio, number, neighborhood, zipCode, city, state);
    }

    public static void main(String[] args) {
        try {
            Person person = read(AvroWriter.FILE_PATH);
            System.out.println("Objeto desserializado com Avro:");
            System.out.println(person);
            System.out.println(person.getAddress());
        } catch (IOException e) {
            System.out.println("Erro na desserialização Avro.");
            e.printStackTrace();
        }
    }
}
