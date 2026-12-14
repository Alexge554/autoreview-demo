import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Optional;

class OrderPreview {
    // Preview of a sample order.
    boolean paid(String status) {
        return "PAID".equals(status);
    }

    int firstByte(String path) throws IOException {
        InputStream input = new FileInputStream(path);
        int value = input.read();
        return value;
    }

    String caption(Optional<String> label) {
        return label.get();
    }

    int optionalLimit(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException ignored) {}
        return 10;
    }
}
