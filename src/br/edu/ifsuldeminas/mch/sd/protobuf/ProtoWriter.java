package br.edu.ifsuldeminas.mch.sd.protobuf;

import br.edu.ifsuldeminas.mch.sd.pojos.Address;
import br.edu.ifsuldeminas.mch.sd.pojos.Person;
import com.google.protobuf.CodedOutputStream;

import java.io.*;
import java.util.Date;

/**
 * Serializa Person em Protocol Buffers wire format usando a biblioteca
 * protobuf-java (CodedOutputStream), sem geração de código pelo protoc.
 *
 * Schema equivalente (.proto):
 *
 *   message Address {
 *     string patio = 1;  int32 number = 2;  string neighborhood = 3;
 *     string zipCode = 4;  string city = 5;  string state = 6;
 *   }
 *   message Person {
 *     string name = 1;  string cpf = 2;
 *     int64 birthDay = 3;  Address address = 4;
 *   }
 */
public class ProtoWriter {

    public static final String FILE_PATH = "person.proto.bin";

    public static void write(Person person, String filePath) throws IOException {
        byte[] personBytes = encodePerson(person);
        try (FileOutputStream fos = new FileOutputStream(filePath)) {
            fos.write(personBytes);
        }
    }

    static byte[] encodePerson(Person p) throws IOException {
        // Serializa Address em buffer separado para calcular o tamanho (campo embutido)
        byte[] addrBytes = encodeAddress(p.getAddress());

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        CodedOutputStream cos = CodedOutputStream.newInstance(baos);

        cos.writeString(1, p.getName());
        cos.writeString(2, p.getCpf());
        cos.writeInt64(3, p.getBirthDay() != null ? p.getBirthDay().getTime() : 0L);
        // Campo 4: Address como sub-message (wire type LEN, tag = writeByteArray)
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
    	Address address = new Address("Rua Gabriel Junqueira", 20, "Centro", "37.120-000", "Paraguaçu", "MG");
        Person  person  = new Person("Rullian Santos", "133.311.256.45", new Date(), address);

        try {
            write(person, FILE_PATH);
            System.out.println("Objeto serializado com Protobuf: " + FILE_PATH);
        } catch (IOException e) {
            System.out.println("Erro na serialização Protobuf.");
            e.printStackTrace();
        }
    }
}
