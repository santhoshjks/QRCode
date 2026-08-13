import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;

import java.nio.file.Path;
import java.nio.file.Paths;

public class QrCodeGenerator {
    public static void main(String[] args) throws Exception {
        String url = "https://userauthentication-b9kr.onrender.com"; 
        int width = 300;
        int height = 300;
        String fileName = "qr-code.png";

        var bitMatrix = new MultiFormatWriter()
                .encode(url, BarcodeFormat.QR_CODE, width, height);

        Path path = Paths.get(fileName);
        MatrixToImageWriter.writeToPath(bitMatrix, "PNG", path);

        System.out.println("QR code saved to: " + path.toAbsolutePath());
    }
}