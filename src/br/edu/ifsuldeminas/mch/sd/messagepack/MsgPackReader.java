package br.edu.ifsuldeminas.mch.sd.messagepack;

import br.edu.ifsuldeminas.mch.sd.pojos.Address;
import br.edu.ifsuldeminas.mch.sd.pojos.Person;
import org.msgpack.core.MessagePack;
import org.msgpack.core.MessageUnpacker;

import java.io.*;
import java.util.Date;

/**
 * Desserializa Person do formato MessagePack usando a biblioteca msgpack-core.
 */
public class MsgPackReader {

    public static Person read(String filePath) throws IOException {
        try (FileInputStream fis = new FileInputStream(filePath);
             MessageUnpacker unpacker = MessagePack.newDefaultUnpacker(fis)) {

            return readPerson(unpacker);
        }
    }

    private static Person readPerson(MessageUnpacker unpacker) throws IOException {
        unpacker.unpackArrayHeader(); // 4
        String  name    = unpacker.unpackString();
        String  cpf     = unpacker.unpackString();
        long    birthMs = unpacker.unpackLong();
        Address address = readAddress(unpacker);
        return new Person(name, cpf, new Date(birthMs), address);
    }

    private static Address readAddress(MessageUnpacker unpacker) throws IOException {
        unpacker.unpackArrayHeader(); // 6
        String patio        = unpacker.unpackString();
        int    number       = unpacker.unpackInt();
        String neighborhood = unpacker.unpackString();
        String zipCode      = unpacker.unpackString();
        String city         = unpacker.unpackString();
        String state        = unpacker.unpackString();
        return new Address(patio, number, neighborhood, zipCode, city, state);
    }

    public static void main(String[] args) {
        try {
            Person person = read(MsgPackWriter.FILE_PATH);
            System.out.println("Objeto desserializado com MessagePack:");
            System.out.println(person);
            System.out.println(person.getAddress());
        } catch (IOException e) {
            System.out.println("Erro na desserialização MessagePack.");
            e.printStackTrace();
        }
    }
}
