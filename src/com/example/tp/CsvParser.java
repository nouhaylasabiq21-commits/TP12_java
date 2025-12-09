package com.example.tp;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class CsvParser {

	public static List<Record> readCsv(String path) throws IOException {
		List<Record> records = new ArrayList<>();

		List<String> lines = Files.readAllLines(Path.of(path));

		for (int i = 1; i < lines.size(); i++) {
			String[] parts = lines.get(i).split(";");

			int id = Integer.parseInt(parts[0]);
			String name = parts[1];
			double score = Double.parseDouble(parts[2]);

			records.add(new Record(id, name, score));
		}

		return records;
	}

	public static void writeCsv(List<Record> records, String path) throws IOException {
		try (BufferedWriter bw = Files.newBufferedWriter(Path.of(path))) {
			bw.write("id,name,score");
			bw.newLine();

			for (Record r : records) {
				bw.write(r.getId() + ";" + r.getName() + ";" + r.getScore());
				bw.newLine();
			}
		}
	}
}
