import javax.swing.*;
import java.awt.*;
import java.util.HashMap;

/**
 * Kamus Mini (Inggris -> Indonesia)
 * Tugas Struktur Data - Pertemuan 12 (HashMap)
 */
public class KamusMini extends JFrame {

    /** Exception khusus jika kata tidak ditemukan (get(k) == null). */
    static class KataTidakAdaException extends Exception {
        KataTidakAdaException(String kata) {
            super("Kata tidak ada di kamus: \"" + kata + "\"");
        }
    }

    private final HashMap<String, String> kamus = new HashMap<>();
    private final JTextField tfKata = new JTextField(16);
    private final JTextField tfTerjemahan = new JTextField(16);

    public KamusMini() {
        super("Kamus Mini");
        isiKamus();
        buildUI();
    }

    // ---------- Pencarian memakai HashMap.get() ----------
    private String cari(String kata) throws KataTidakAdaException {
        String hasil = kamus.get(kata.trim().toLowerCase()); // O(1)
        if (hasil == null) {
            throw new KataTidakAdaException(kata.trim());
        }
        return hasil;
    }

    private void terjemahkan() {
        String input = tfKata.getText();
        if (input.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Masukkan kata terlebih dahulu.",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            tfTerjemahan.setText(cari(input));
        } catch (KataTidakAdaException e) {
            tfTerjemahan.setText("");
            JOptionPane.showMessageDialog(this, "Kata tidak ada di kamus",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
        }
    }

    // ---------- Tampilan ----------
    private void buildUI() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        JPanel root = new JPanel(new GridBagLayout());
        root.setBackground(new Color(0xC3CBDA));
        root.setBorder(BorderFactory.createEmptyBorder(20, 24, 16, 24));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 6, 8, 6);
        c.fill = GridBagConstraints.HORIZONTAL;

        JLabel judul = new JLabel("Kamus Mini", SwingConstants.CENTER);
        judul.setFont(new Font("SansSerif", Font.PLAIN, 24));
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2;
        root.add(judul, c);

        c.gridwidth = 1; c.gridy = 1; c.gridx = 0;
        root.add(new JLabel("Kata"), c);
        c.gridx = 1;
        root.add(tfKata, c);

        tfTerjemahan.setEditable(false);
        c.gridy = 2; c.gridx = 0;
        root.add(new JLabel("Terjemahan"), c);
        c.gridx = 1;
        root.add(tfTerjemahan, c);

        JButton btn = new JButton("Terjemahkan");
        c.gridy = 3; c.gridx = 1; c.fill = GridBagConstraints.NONE;
        c.anchor = GridBagConstraints.WEST;
        root.add(btn, c);

        JLabel footer = new JLabel("Kamus: " + kamus.size() + " kosakata | Copyright by UMM 2026",
                SwingConstants.CENTER);
        footer.setFont(new Font("SansSerif", Font.PLAIN, 11));
        c.gridy = 4; c.gridx = 0; c.gridwidth = 2; c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(30, 6, 0, 6);
        root.add(footer, c);

        btn.addActionListener(e -> terjemahkan());
        tfKata.addActionListener(e -> terjemahkan()); // tekan Enter

        setContentPane(root);
        pack();
        setMinimumSize(new Dimension(380, 300));
        setLocationRelativeTo(null);
    }

    // ---------- Data kosakata (Inggris -> Indonesia) ----------
    private void isiKamus() {
        String[][] data = {
            // benda & alam
            {"apple","apel"},{"book","buku"},{"water","air"},{"fire","api"},{"house","rumah"},
            {"car","mobil"},{"cat","kucing"},{"dog","anjing"},{"bird","burung"},{"fish","ikan"},
            {"sun","matahari"},{"moon","bulan"},{"star","bintang"},{"sky","langit"},{"earth","bumi"},
            {"tree","pohon"},{"flower","bunga"},{"river","sungai"},{"mountain","gunung"},{"sea","laut"},
            {"rain","hujan"},{"wind","angin"},{"cloud","awan"},{"road","jalan"},
            // orang
            {"school","sekolah"},{"teacher","guru"},{"student","siswa"},{"friend","teman"},
            {"family","keluarga"},{"mother","ibu"},{"father","ayah"},{"brother","saudara laki-laki"},
            {"sister","saudara perempuan"},{"child","anak"},{"man","pria"},{"woman","wanita"},
            {"boy","anak laki-laki"},{"girl","anak perempuan"},
            // makanan
            {"food","makanan"},{"rice","nasi"},{"bread","roti"},{"milk","susu"},{"egg","telur"},
            {"meat","daging"},{"chicken","ayam"},{"vegetable","sayur"},{"fruit","buah"},
            {"sugar","gula"},{"salt","garam"},{"coffee","kopi"},{"tea","teh"},
            // tempat & perabot
            {"table","meja"},{"chair","kursi"},{"door","pintu"},{"window","jendela"},{"bed","tempat tidur"},
            {"room","kamar"},{"kitchen","dapur"},{"garden","kebun"},{"city","kota"},{"village","desa"},
            {"country","negara"},{"market","pasar"},{"hospital","rumah sakit"},
            // teknologi
            {"computer","komputer"},{"phone","telepon"},{"keyboard","papan ketik"},{"mouse","tetikus"},
            {"screen","layar"},{"network","jaringan"},{"software","perangkat lunak"},
            {"hardware","perangkat keras"},{"file","berkas"},{"password","kata sandi"},{"email","surel"},
            {"word","kata"},{"language","bahasa"},{"number","angka"},
            // waktu
            {"time","waktu"},{"day","hari"},{"night","malam"},{"morning","pagi"},{"afternoon","siang"},
            {"evening","sore"},{"week","minggu"},{"month","bulan"},{"year","tahun"},{"today","hari ini"},
            {"tomorrow","besok"},{"yesterday","kemarin"},
            // sifat
            {"big","besar"},{"small","kecil"},{"long","panjang"},{"short","pendek"},{"tall","tinggi"},
            {"new","baru"},{"old","tua"},{"good","baik"},{"bad","buruk"},{"beautiful","cantik"},
            {"ugly","jelek"},{"hot","panas"},{"cold","dingin"},{"fast","cepat"},{"slow","lambat"},
            {"happy","senang"},{"sad","sedih"},{"angry","marah"},{"tired","lelah"},{"hungry","lapar"},
            {"thirsty","haus"},{"easy","mudah"},{"difficult","sulit"},
            // warna
            {"red","merah"},{"blue","biru"},{"green","hijau"},{"yellow","kuning"},{"black","hitam"},
            {"white","putih"},
            // kata kerja
            {"eat","makan"},{"drink","minum"},{"sleep","tidur"},{"walk","berjalan"},{"run","berlari"},
            {"read","membaca"},{"write","menulis"},{"speak","berbicara"},{"listen","mendengarkan"},
            {"see","melihat"},{"buy","membeli"},{"sell","menjual"},{"open","membuka"},{"close","menutup"},
            {"learn","belajar"},{"teach","mengajar"},{"love","cinta"},{"help","bantuan"}
        };
        for (String[] p : data) {
            kamus.put(p[0], p[1]);   // put(key, value)
        }
        System.out.println("Jumlah kosakata: " + kamus.size());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KamusMini().setVisible(true));
    }
}
