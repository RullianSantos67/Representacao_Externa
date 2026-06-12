package br.edu.ifsuldeminas.mch.sd.avro;

import br.edu.ifsuldeminas.mch.sd.pojos.Address;
import br.edu.ifsuldeminas.mch.sd.pojos.Person;
import org.apache.avro.io.BinaryEncoder;
import org.apache.avro.io.EncoderFactory;

import java.io.*;
import java.util.Date;

/**
 * Serializa Person em Apache Avro Binary Encoding usando a biblioteca avro-java
 * (EncoderFactory / BinaryEncoder), sem Schema Registry.
 *
 * Os campos são escritos em ordem de definição, sem identificadores de campo
 * no stream — emissor e receptor precisam concordar com o schema previamente.
 *
 * Schema equivalente (Avro IDL / JSON):
 *   record Person  { string name; string cpf; long birthDay; Address address; }
 *   record Address { string patio; int number; string neighborhood;
 *                    string zipCode; string city; string state; }
 */
public class AvroWriter {

    public static final String FILE_PATH = "person.avro";

    public static void write(Person person, String filePath) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(filePath)) {
            BinaryEncoder encoder = EncoderFactory.get().binaryEncoder(fos, null);
            writePerson(encoder, person);
            encoder.flush();
        }
    }

    private static void writePerson(BinaryEncoder enc, Person p) throws IOException {
        enc.writeString(p.getName());
        enc.writeString(p.getCpf());
        enc.writeLong(p.getBirthDay() != null ? p.getBirthDay().getTime() : 0L);
        writeAddress(enc, p.getAddress());
    }

    private static void writeAddress(BinaryEncoder enc, Address a) throws IOException {
        enc.writeString(a.getPatio());
        enc.writeInt(a.getNumber());
        enc.writeString(a.getNeighborhood());
        enc.writeString(a.getZipCode());
        enc.writeString(a.getCity());
        enc.writeString(a.getState());
    }

    public static void main(String[] args) {
    	
    	    try {
    	        Address address1 = new Address(
    	                "Rua Gabriel Junqueira",
    	                20,
    	                "Centro",
    	                "37.120-000",
    	                "Paraguaçu",
    	                "MG"
    	        );

    	        Person person1 = new Person(
    	                "Rullian Santos",
    	                "133.311.256.45",
    	                new Date(),
    	                address1
    	        );

    	        write(person1, FILE_PATH);
    	        System.out.println("Objeto 1 serializado com Avro: " + FILE_PATH);

    	    } catch (IOException e) {
    	        System.out.println("Erro na serialização do objeto 1.");
    	        e.printStackTrace();
    	    }

    	    try {
    	        Address address2 = new Address(
    	                "Rua Água Limpa de Cima",
    	                0,
    	                "Água Limpa",
    	                "37727-000",
    	                "Silvianópolis",
    	                "MG"
    	        );

    	        Person person2 = new Person(
    	                "Carlos Eduardo de Souza Oliveira",
    	                "165.192.776-65",
    	                new Date(),
    	                address2
    	        );

    	        write(person2, FILE_PATH);
    	        System.out.println("Objeto 2 serializado com Avro: " + FILE_PATH);

    	    } catch (IOException e) {
    	        System.out.println("Erro na serialização do objeto 2.");
    	        e.printStackTrace();
    	    }
    	}
}
