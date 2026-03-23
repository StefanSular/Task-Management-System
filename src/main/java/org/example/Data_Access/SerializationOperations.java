package org.example.Data_Access;

import java.io.*;
import java.text.ParseException;

public class  SerializationOperations {
// public static void main(String[] args) throws
//         ParseException, IOException,
//            ClassNotFoundException {
//     User user = new User();
//         FileOutputStream fileOutputStream = new
//                FileOutputStream("john_doe_output.txt");
//         ObjectOutputStream objectOutputStream = new
//                ObjectOutputStream(fileOutputStream);
//         objectOutputStream.writeObject(user);
//         objectOutputStream.flush();
//         objectOutputStream.close();
//
//         FileInputStream fileInputStream = new FileInputStream
//                ("john_doe_input.txt");
//         ObjectInputStream objectInputStream = new
//                ObjectInputStream(fileInputStream);
//         User restoredUser = (User) objectInputStream.
//                readObject(); objectInputStream.close();
//         System.out.println(restoredUser.toString());
//         }

    public static void serializeData(Object data, String fileName) throws IOException {
        try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(fileName))) {
            objectOutputStream.writeObject(data);
            objectOutputStream.flush();
        }
    }

    public static Object deserializeData(String fileName) throws IOException, ClassNotFoundException {
        try (ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(fileName))) {
            return objectInputStream.readObject();
        }
    }
}
