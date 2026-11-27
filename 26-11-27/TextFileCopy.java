package filecopy;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;

public class TextFileCopy {

	public static void main(String[] args) {
		copyTextFile();
	}

	public static void copyTextFile() {
		String source = "test.txt";
		String target = "test_copied.txt";

		try (Reader fr = new FileReader(source);
		     Writer fw = new FileWriter(target);
		) {
			char[] dataArr = new char[128];
			while (true) {
				int result = fr.read(dataArr);
				if (result == -1) break;
				fw.write(dataArr, 0, result);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}