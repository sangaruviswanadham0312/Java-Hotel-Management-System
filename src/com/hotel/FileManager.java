package com.hotel;

import java.io.*;

class FileManager {

    static void saveData(Object data) throws IOException {

        try(ObjectOutputStream oos =
                new ObjectOutputStream(
                new FileOutputStream("hotel-data.tmp"))) {
            oos.writeObject(data);
        }
        java.nio.file.Files.move(
                new File("hotel-data.tmp").toPath(),
                new File("hotel-data.dat").toPath(),
                java.nio.file.StandardCopyOption.REPLACE_EXISTING
        );
    }
    static Object loadData()
            throws IOException, ClassNotFoundException {
        File file = new File("hotel-data.dat");
        if(!file.exists()) {
            return null;
        }
        try(ObjectInputStream ois = new ObjectInputStream( new FileInputStream(file))) {
            return ois.readObject();
        }
    }
}