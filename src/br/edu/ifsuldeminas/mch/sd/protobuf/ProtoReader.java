package br.edu.ifsuldeminas.mch.sd.protobuf;

import br.edu.ifsuldeminas.mch.sd.pojos.Address;
import br.edu.ifsuldeminas.mch.sd.pojos.Person;
import com.google.protobuf.CodedInputStream;

import java.io.*;
import java.util.Date;

/**
 * Desserializa Person do Protocol Buffers wire format usando CodedInputStream.
 */
public class ProtoReader {

    public static Person read(String filePath) throws IOException {
        byte[] data;
        try (FileInputStream fis = new FileInputStream(filePath)) {
            data = fis.readAllBytes();
        }
        return decodePerson(data);
    }

    static Person decodePerson(byte[] data) throws IOException {
        CodedInputStream cis = CodedInputStream.newInstance(data);
        String  name     = null;
        String  cpf      = null;
        long    birthMs  = 0;
        Address address  = null;

        int tag;
        while ((tag = cis.readTag()) != 0) {
            int field = tag >>> 3;
            switch (field) {
                case 1: name    = cis.readString();    break;
                case 2: cpf     = cis.readString();    break;
                case 3: birthMs = cis.readInt64();     break;
                case 4: address = decodeAddress(cis.readByteArray()); break;
                default: cis.skipField(tag);
            }
        }
        return new Person(name, cpf, new Date(birthMs), address);
    }

    static Address decodeAddress(byte[] data) throws IOException {
        CodedInputStream cis = CodedInputStream.newInstance(data);
        String patio        = null;
        int    number       = 0;
        String neighborhood = null;
        String zipCode      = null;
        String city         = null;
        String state        = null;

        int tag;
        while ((tag = cis.readTag()) != 0) {
            int field = tag >>> 3;
            switch (field) {
                case 1: patio        = cis.readString(); break;
                case 2: number       = cis.readInt32();  break;
                case 3: neighborhood = cis.readString(); break;
                case 4: zipCode      = cis.readString(); break;
                case 5: city         = cis.readString(); break;
                case 6: state        = cis.readString(); break;
                default: cis.skipField(tag);
            }
        }
        return new Address(patio, number, neighborhood, zipCode, city, state);
    }

    public static void main(String[] args) {
        try {
            Person person = read(ProtoWriter.FILE_PATH);
            System.out.println("Objeto desserializado com Protobuf:");
            System.out.println(person);
            System.out.println(person.getAddress());
        } catch (IOException e) {
            System.out.println("Erro na desserialização Protobuf.");
            e.printStackTrace();
        }
    }
}
