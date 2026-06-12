package br.edu.ifsuldeminas.mch.sd.protobuf;

import br.edu.ifsuldeminas.mch.sd.pojos.Address;
import br.edu.ifsuldeminas.mch.sd.pojos.Person;
import com.google.protobuf.CodedOutputStream;

import java.io.*;
import java.util.Date;

public class ProtoWriter {

    public static final String FILE_PATH = "person.proto.bin";

    public static void write(Person person, String filePath) throws IOException {
        byte[] personBytes = encodePerson(person);
        try (FileOutputStream fos = new FileOutputStream(filePath)) {
            fos.write(personBytes);
        }
    }

    static byte[] encodePerson(Person p) throws IOException {
        byte[] addrBytes = encodeAddress(p.getAddress());
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        CodedOutputStream cos = CodedOutputStream.newInstance(baos);
        cos.writeString(1, p.getName());
        cos.writeString(2, p.getCpf());
        cos.writeInt64(3, p.getBirthDay() != null ? p.getBirthDay().getTime() : 0L);
        cos.writeByteArray(4, addrBytes);
        cos.flush();
        return baos.toByteArray();
    }

    static byte[] encodeAddress(Address a) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        CodedOutputStream cos = CodedOutputStream.newInstance(baos);
        cos.writeString(1, a.getPatio());
        cos.writeInt32(2, a.getNumber());
        cos.writeString(3, a.getNeighborhood());
        cos.writeString(4, a.getZipCode());
        cos.writeString(5, a.getCity());
        cos.writeString(6, a.getState());
        cos.flush();
        return baos.toByteArray();
    }

    public static void main(String[] args) {
        
        Address address1 = new Address("Rua Gabriel Junqueira", 20, "Centro", "37.120-000", "Paraguaçu", "MG");
        Person person1 = new Person("Rullian Santos", "133.311.256.45", new Date(), address1);

        
        Address address2 = new Address("Rua Água Limpa de Cima", 0, "Água Limpa", "37727-000", "Silvianópolis", "MG");
        Person person2 = new Person("Carlos Eduardo de Souza Oliveira", "165.192.776-65", new Date(), address2);

        try {
            write(person1, "person1.proto.bin");
            System.out.println("Serializado: person1.proto.bin");

            write(person2, "person2.proto.bin");
            System.out.println("Serializado: person2.proto.bin");
        } catch (IOException e) {
            System.out.println("Erro na serialização Protobuf.");
            e.printStackTrace();
        }
    }
}