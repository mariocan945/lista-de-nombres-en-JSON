package com.ejercicios.json;

import com.google.gson.Gson;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        List<String> nombres = Arrays.asList("[\"Ana\",\"Luis\",\"Carlos\",\"Samuel\",\"Adara\",\"Kaylee\"]");

        Gson gson = new Gson();
        try (FileWriter fw = new FileWriter("nombres.json")) {
            gson.toJson(nombres, fw);
        }

        try (FileReader fr = new FileReader("nombres.json")) {
            List<?> lista = gson.fromJson(fr, List.class);
            System.out.println("Nombres: " + lista);
        }
    }
}
