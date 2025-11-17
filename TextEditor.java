import java.util.Scanner;
import java.util.Stack;

public class TextEditor {

    private String text = "";
    private Stack<String> undoStack = new Stack<>();
    private Stack<String> redoStack = new Stack<>();

    // Fungsi write
    public void write(String newText) {
        undoStack.push(text);   // simpan state sebelum berubah
        redoStack.clear();      // setelah write, redo direset
        text += newText;        // tambahkan teks
    }

    // Fungsi undo
    public void undo() {
        if (undoStack.isEmpty()) {
            System.out.println("Tidak ada yang bisa di-undo.");
            return;
        }
        redoStack.push(text);   // simpan kondisi sekarang untuk redo
        text = undoStack.pop(); // kembali ke versi sebelumnya
    }

    // Fungsi redo
    public void redo() {
        if (redoStack.isEmpty()) {
            System.out.println("Tidak ada yang bisa di-redo.");
            return;
        }
        undoStack.push(text);   // simpan kondisi sekarang
        text = redoStack.pop(); // kembali ke versi yang lebih baru
    }

    // Fungsi show
    public void show() {
        System.out.println("Isi Text Editor:");
        if (text.isEmpty()) {
            System.out.println("(kosong)");
        } else {
            System.out.println(text);
        }
    }

    // Program utama
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n===== MENU TEXT EDITOR =====");
            System.out.println("1. Write");
            System.out.println("2. Undo");
            System.out.println("3. Redo");
            System.out.println("4. Show");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine(); // konsumsi newline

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan teks: ");
                    String teks = input.nextLine();
                    editor.write(teks);
                    break;

                case 2:
                    editor.undo();
                    break;

                case 3:
                    editor.redo();
                    break;

                case 4:
                    editor.show();
                    break;

                case 5:
                    System.out.println("Keluar...");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 5);

        input.close();
    }
}
