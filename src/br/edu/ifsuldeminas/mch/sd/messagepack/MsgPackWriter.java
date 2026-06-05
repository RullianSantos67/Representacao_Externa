package br.edu.ifsuldeminas.mch.sd.messagepack;

import br.edu.ifsuldeminas.mch.sd.pojos.Address;
import br.edu.ifsuldeminas.mch.sd.pojos.Person;
import org.msgpack.core.MessagePack;
import org.msgpack.core.MessagePacker;

import java.io.*;
import java.util.Date;

/**
 * Serializa Person em formato MessagePack usando a biblioteca msgpack-core.
 *
 * Layout:
 *   array[4]        <- Person: name, cpf, birthDay, address
 *     string name
 *     string cpf
 *     long   birthDay (ms desde epoch)
 *     array[6]      <- Address: patio, number, neighborhood, zipCode, city, state
 *       string patio
 *       int    number
 *       string neighborhood
 *       string zipCode
 *       string city
 *       string state
 */
public class MsgPackWriter {

    public static final String FILE_PATH = "person.msgpack";

    public static void write(Person person, String filePath) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(filePath);
             MessagePacker packer = MessagePack.newDefaultPacker(fos)) {

            writePerson(packer, person);
        }
    }

    private static void writePerson(MessagePacker packer, Person p) throws IOException {
        packer.packArrayHeader(4);
        packer.packString(p.getName());
        packer.packString(p.getCpf());
        packer.packLong(p.getBirthDay() != null ? p.getBirthDay().getTime() : 0L);
        writeAddress(packer, p.getAddress());
    }

    private static void writeAddress(MessagePacker packer, Address a) throws IOException {
        packer.packArrayHeader(6);
        packer.packString(a.getPatio());
        packer.packInt(a.getNumber());
        packer.packString(a.getNeighborhood());
        packer.packString(a.getZipCode());
        packer.packString(a.getCity());
        packer.packString(a.getState());
    }

    public static void main(String[] args) {
    	Address address = new Address("Rua Gabriel Junqueira", 20, "Centro", "37.120-000", "Paraguaçu", "MG");
        Person  person  = new Person("Rullian Santos", "133.311.256.45", new Date(), address);

        try {
            write(person, FILE_PATH);
            System.out.println("Objeto serializado com MessagePack: " + FILE_PATH);
        } catch (IOException e) {
            System.out.println("Erro na serialização MessagePack.");
            e.printStackTrace();
        }
    }
}
