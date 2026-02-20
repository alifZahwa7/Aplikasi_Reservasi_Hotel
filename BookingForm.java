/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author alifz
 */

import javax.swing.table.DefaultTableModel;
import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.sql.*;
import java.util.Date; // Untuk memformat dan memvalidasi tanggal
import java.util.logging.Level;
import java.util.logging.Logger;

// Kelas abstrak untuk pemesanan
abstract class Booking {
    private String nama;
    private String kamar;
    private double hargaPerMalam;
    private String tglCheckin;
    private String tglCheckout;

    // Konstruktor kosong
    public Booking() {}

    // Konstruktor parameter
    public Booking(String nama, String kamar, double hargaPerMalam, String tglCheckin, String tglCheckout) {
        this.nama = nama;
        this.kamar = kamar;
        this.hargaPerMalam = hargaPerMalam;
        this.tglCheckin = tglCheckin;
        this.tglCheckout = tglCheckout;
    }

    // Getter dan setter (enkapsulasi)
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getKamar() {
        return kamar;
    }

    public void setKamar(String kamar) {
        this.kamar = kamar;
    }

    public double getHargaPerMalam() {
        return hargaPerMalam;
    }

    public void setHargaPerMalam(double hargaPerMalam) {
        this.hargaPerMalam = hargaPerMalam;
    }

    public String getTglCheckin() {
        return tglCheckin;
    }

    public void setTglCheckin(String tglCheckin) {
        this.tglCheckin = tglCheckin;
    }

    public String getTglCheckout() {
        return tglCheckout;
    }

    public void setTglCheckout(String tglCheckout) {
        this.tglCheckout = tglCheckout;
    }

    // Metode abstrak untuk menyimpan data ke database
    public abstract void saveToDatabase(Connection conn) throws SQLException;

    // Metode abstrak untuk menampilkan detail pemesanan
    public abstract void showBookingDetails();

    // Metode untuk menghitung jumlah tagihan (polimorfisme)
    public double calculateTotalBill() throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date checkin = sdf.parse(tglCheckin);
        Date checkout = sdf.parse(tglCheckout);
        
        long diffInMillies = checkout.getTime() - checkin.getTime();
        long diffInDays = diffInMillies / (1000 * 60 * 60 * 24);

        // Pastikan minimal 1 malam
        if (diffInDays <= 0) {
            throw new IllegalArgumentException("Tanggal check-out harus setelah tanggal check-in.");
        }

        System.out.println("Jumlah hari: " + diffInDays); // Debug log jumlah hari
        System.out.println("Harga per malam: " + hargaPerMalam); // Debug log harga per malam

        return diffInDays * hargaPerMalam;
    }
}

// Kelas PemesananCustomer yang mewarisi Booking (inheritance)
class PemesananCustomer extends Booking {

    public PemesananCustomer(String nama, String kamar, double hargaPerMalam, String tglCheckin, String tglCheckout) {
        super(nama, kamar, hargaPerMalam, tglCheckin, tglCheckout);
    }

    // Implementasi metode abstrak untuk menyimpan data ke database
    @Override
    public void saveToDatabase(Connection conn) throws SQLException {
        String query = "INSERT INTO tb_reservasi (nama, kamar, tglCheckin, tglCheckout, harga) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement pstmt = conn.prepareStatement(query);

        pstmt.setString(1, getNama());
        pstmt.setString(2, getKamar());
        pstmt.setString(3, getTglCheckin());
        pstmt.setString(4, getTglCheckout());
        try {
            pstmt.setDouble(5, calculateTotalBill());
        } catch (ParseException ex) {
            Logger.getLogger(PemesananCustomer.class.getName()).log(Level.SEVERE, null, ex);
        }

        pstmt.executeUpdate();
        pstmt.close();
    }

    // Implementasi metode abstrak untuk menampilkan detail pemesanan
    @Override
    public void showBookingDetails() {
        try {
            System.out.println("Nama: " + getNama());
            System.out.println("Kamar: " + getKamar());
            System.out.println("Tanggal Check-in: " + getTglCheckin());
            System.out.println("Tanggal Check-out: " + getTglCheckout());
            System.out.println("Total Tagihan: " + calculateTotalBill());
        } catch (ParseException e) {
            System.err.println("Error dalam menghitung tagihan: " + e.getMessage());
        }
    }
}

public class BookingForm extends javax.swing.JFrame {
    private JTextField txtnama, txtTanggal;
    private JButton btnAdd, btnDelete;
    private JTable table;
    private DefaultTableModel tableModel;
    private JFrame frame;
    private DefaultTableModel customerModel;
    private DefaultTableModel billingModel;
    private int customerCount = 0;
    
    // Koneksi ke database
    private Connection conn;

    BookingForm(String nama_tidak_boleh_kosong) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    private boolean isValidDate(String date) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            sdf.setLenient(false); // Format harus valid
            sdf.parse(date); // Coba parse tanggal
            return true; // Jika berhasil, tanggal valid
        } catch (ParseException e) {
            return false; // Jika gagal, tanggal tidak valid
        }
    }
    /**
     * Creates new form BookingForm
     */
    public BookingForm() {
        initComponents();
        loadTable();
        
    }

    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPopupMenu1 = new javax.swing.JPopupMenu();
        jPopupMenu2 = new javax.swing.JPopupMenu();
        jPopupMenu3 = new javax.swing.JPopupMenu();
        jPopupMenu4 = new javax.swing.JPopupMenu();
        jPanel18 = new javax.swing.JPanel();
        jPanel19 = new javax.swing.JPanel();
        jLabel30 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        btnlogout9 = new javax.swing.JLabel();
        btnrooms8 = new javax.swing.JLabel();
        btnbooking8 = new javax.swing.JLabel();
        btncustomer = new javax.swing.JLabel();
        btnback8 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        cmbKamar = new javax.swing.JComboBox<>();
        txtNama = new javax.swing.JTextField();
        btndelete = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        bookingtabel = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnadd = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        cmbHarga = new javax.swing.JComboBox<>();
        txtTglCheckin = new javax.swing.JTextField();
        txtTglCheckout = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel18.setBackground(new java.awt.Color(255, 255, 255));

        jPanel19.setBackground(new java.awt.Color(93, 132, 175));

        jLabel30.setFont(new java.awt.Font("STLiti", 1, 24)); // NOI18N
        jLabel30.setForeground(new java.awt.Color(255, 255, 255));
        jLabel30.setText("CLASSIE");

        jLabel31.setFont(new java.awt.Font("STLiti", 1, 24)); // NOI18N
        jLabel31.setForeground(new java.awt.Color(255, 255, 255));
        jLabel31.setText("HOTEL");

        btnlogout9.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btnlogout9.setForeground(new java.awt.Color(255, 255, 255));
        btnlogout9.setText("Logout");
        btnlogout9.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnlogout9MouseClicked(evt);
            }
        });

        btnrooms8.setFont(new java.awt.Font("Times New Roman", 1, 21)); // NOI18N
        btnrooms8.setForeground(new java.awt.Color(255, 255, 255));
        btnrooms8.setText("Rooms");
        btnrooms8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnrooms8MouseClicked(evt);
            }
        });

        btnbooking8.setFont(new java.awt.Font("Times New Roman", 1, 21)); // NOI18N
        btnbooking8.setForeground(new java.awt.Color(255, 255, 255));
        btnbooking8.setText("Booking");
        btnbooking8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnbooking8MouseClicked(evt);
            }
        });

        btncustomer.setFont(new java.awt.Font("Times New Roman", 1, 21)); // NOI18N
        btncustomer.setForeground(new java.awt.Color(255, 255, 255));
        btncustomer.setText("Customer");
        btncustomer.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btncustomerMouseClicked(evt);
            }
        });

        btnback8.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btnback8.setForeground(new java.awt.Color(255, 255, 255));
        btnback8.setText("Back");
        btnback8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnback8MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel19Layout = new javax.swing.GroupLayout(jPanel19);
        jPanel19.setLayout(jPanel19Layout);
        jPanel19Layout.setHorizontalGroup(
            jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel19Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel19Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel31))
                    .addGroup(jPanel19Layout.createSequentialGroup()
                        .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel30, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnbooking8)
                            .addComponent(btncustomer)
                            .addComponent(btnrooms8)
                            .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(btnback8, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnlogout9, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGap(0, 13, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel19Layout.setVerticalGroup(
            jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel19Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel30, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel31, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(125, 125, 125)
                .addComponent(btnrooms8)
                .addGap(33, 33, 33)
                .addComponent(btnbooking8)
                .addGap(34, 34, 34)
                .addComponent(btncustomer)
                .addGap(175, 175, 175)
                .addComponent(btnback8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnlogout9, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jLabel3.setBackground(new java.awt.Color(255, 153, 153));
        jLabel3.setFont(new java.awt.Font("STLiti", 0, 36)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(93, 132, 175));
        jLabel3.setText("Booking Rooms");

        jLabel5.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel5.setText("Tanggal Check-in");

        jLabel1.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel1.setText("Nama");

        cmbKamar.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        cmbKamar.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Standard", "Deluxe", "Presidental", " ", " " }));

        txtNama.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N

        btndelete.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        btndelete.setText("Delete");
        btndelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btndeleteActionPerformed(evt);
            }
        });

        bookingtabel.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID_Reservasi", "Nama", "Tipe Kamar", "Tagihan", "Tanggal Check-in", "Tanggal Check-out"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane1.setViewportView(bookingtabel);

        jLabel6.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel6.setText("Tanggal Check-out");

        jLabel2.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel2.setText("Tipe Kamar");

        btnadd.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        btnadd.setText("Add");
        btnadd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnaddActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel4.setText("Harga");

        cmbHarga.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        cmbHarga.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Rp. 100.000", "Rp. 500.000", "Rp. 5.000.000 ", " " }));

        txtTglCheckin.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        txtTglCheckin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTglCheckinActionPerformed(evt);
            }
        });

        txtTglCheckout.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        txtTglCheckout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTglCheckoutActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel18Layout = new javax.swing.GroupLayout(jPanel18);
        jPanel18.setLayout(jPanel18Layout);
        jPanel18Layout.setHorizontalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel18Layout.createSequentialGroup()
                .addComponent(jPanel19, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel18Layout.createSequentialGroup()
                        .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel18Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cmbHarga, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel18Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtTglCheckin, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel18Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtTglCheckout, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(jLabel1)
                                        .addComponent(jLabel2)
                                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel5)
                                        .addComponent(jLabel6)
                                        .addComponent(cmbKamar, 0, 195, Short.MAX_VALUE)
                                        .addComponent(txtNama)))))
                        .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel18Layout.createSequentialGroup()
                                .addGap(131, 131, 131)
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel18Layout.createSequentialGroup()
                                .addGap(525, 525, 525)
                                .addComponent(btnadd)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btndelete)))
                        .addGap(0, 55, Short.MAX_VALUE))
                    .addGroup(jPanel18Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 690, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16))))
        );
        jPanel18Layout.setVerticalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel19, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel18Layout.createSequentialGroup()
                .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel18Layout.createSequentialGroup()
                        .addGap(63, 63, 63)
                        .addComponent(jLabel1)
                        .addGap(0, 0, 0)
                        .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26)
                        .addComponent(jLabel2)
                        .addGap(0, 0, 0)
                        .addComponent(cmbKamar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26)
                        .addComponent(jLabel4)
                        .addGap(8, 8, 8)
                        .addComponent(cmbHarga, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(33, 33, 33)
                        .addComponent(jLabel5)
                        .addGap(0, 0, 0)
                        .addComponent(txtTglCheckin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(jLabel6)
                        .addGap(0, 0, 0)
                        .addComponent(txtTglCheckout, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel18Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(jLabel3)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btndelete)
                            .addComponent(btnadd))))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel18, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnlogout9MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnlogout9MouseClicked
        new LoginForm().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnlogout9MouseClicked

    private void btnrooms8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnrooms8MouseClicked
        btnrooms8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void btnroomsMouseClicked(java.awt.event.MouseEvent evt) {
                btnroomsMouseClicked(evt);
            }
        });
        new RoomsForm().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnrooms8MouseClicked

    private void btnbooking8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnbooking8MouseClicked
        btnbooking8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void btnbookingMouseClicked(java.awt.event.MouseEvent evt) {
                btnbookingMouseClicked(evt);
            }
        });
        new BookingForm().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnbooking8MouseClicked

    private void btnback8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnback8MouseClicked
        new WelcomeForm().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnback8MouseClicked

    private void btncustomerMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btncustomerMouseClicked
        btncustomer.addMouseListener(new java.awt.event.MouseAdapter() {
            public void btncustomerMouseClicked(java.awt.event.MouseEvent evt) {
                btncustomerMouseClicked(evt);
            }
        });
        new CustomerForm().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btncustomerMouseClicked

    private void btndeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btndeleteActionPerformed
        deleteCustomer();
    }//GEN-LAST:event_btndeleteActionPerformed

    private void btnaddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnaddActionPerformed
        addCustomerBooking();
    }//GEN-LAST:event_btnaddActionPerformed

    private void txtTglCheckoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTglCheckoutActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTglCheckoutActionPerformed

    private void txtTglCheckinActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTglCheckinActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTglCheckinActionPerformed

    private void loadTable() {
    // Header kolom untuk tabel
    String[] kolom = {"ID_Reservasi", "Nama", "Kamar", "Tgl Checkin", "Tgl Checkout", "Harga"};
    DefaultTableModel model = new DefaultTableModel(null, kolom);
    bookingtabel.setModel(model); // jTable1 adalah nama JTable Anda

    try {
        // Dapatkan koneksi ke database
        Connection conn = DatabaseConnection.connect();
        if (conn != null) {
            // Query untuk mengambil data dari tabel tb_reservasi
            String query = "SELECT * FROM tb_reservasi";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            // Iterasi hasil query
            while (rs.next()) {
                String id = rs.getString("ID_Reservasi");
                String nama = rs.getString("nama");
                String kamar = rs.getString("kamar");
                String tglCheckin = rs.getString("tglCheckin");
                String tglCheckout = rs.getString("tglCheckout");
                String harga = rs.getString("harga");

                // Tambahkan data ke model tabel
                String[] data = {id, nama, kamar, tglCheckin, tglCheckout, harga};
                model.addRow(data);
            }

            // Tutup koneksi
            rs.close();
            stmt.close();
            conn.close();
        } else {
            JOptionPane.showMessageDialog(this, "Koneksi database gagal.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Gagal memuat data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}
    
    private boolean isValidData() {
    // Cek apakah nama kosong
    if (txtNama.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Nama tidak boleh kosong.", "Error", JOptionPane.ERROR_MESSAGE);
        return false;
    }

    // Cek apakah kamar dipilih
    if (cmbKamar.getSelectedIndex() == 0) { // misalnya index 0 adalah pilihan default "Pilih Kamar"
        JOptionPane.showMessageDialog(this, "Pilih kamar.", "Error", JOptionPane.ERROR_MESSAGE);
        return false;
    }

    // Cek apakah tagihan dipilih
    if (cmbHarga.getSelectedIndex() == 0) {
        JOptionPane.showMessageDialog(this, "Pilih Harga.", "Error", JOptionPane.ERROR_MESSAGE);
        return false;
    }

    // Cek apakah Tanggal Check-in dan Check-out sudah dipilih
    if (txtTglCheckin.getText() == null) {
        JOptionPane.showMessageDialog(this, "Pilih tanggal check-in.", "Error", JOptionPane.ERROR_MESSAGE);
        return false;
    }

    if (txtTglCheckout.getText() == null) {
        JOptionPane.showMessageDialog(this, "Pilih tanggal check-out.", "Error", JOptionPane.ERROR_MESSAGE);
        return false;
    }

    return true; // Semua validasi lulus, data valid
}

    private void addCustomerBooking() {
        try {
            // Dapatkan koneksi ke database
            Connection conn = DatabaseConnection.connect();
            if (conn != null) {
                // Ambil input dari JTextField dan JComboBox
                String nama = txtNama.getText();
                String kamar = (String) cmbKamar.getSelectedItem();
                String harga = (String) cmbHarga.getSelectedItem();
                String tglCheckin = txtTglCheckin.getText(); // Tanggal check-in
                String tglCheckout = txtTglCheckout.getText(); // Anggap kosong jika tidak ada input untuk TglCheckout

                // Validasi input
                if (nama.isEmpty() || kamar.equals("Pilih Kamar") || harga.equals("Pilih Tagihan") || tglCheckin.isEmpty() || tglCheckout.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Semua field harus diisi dengan benar!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Validasi format tanggal
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                sdf.setLenient(false);  // Nonaktifkan mode lenient untuk validasi ketat
                java.sql.Date sqlTglCheckin = null;

                try {
                    Date dateBooking = sdf.parse(tglCheckin);  // Coba parse tanggal check-in
                    sqlTglCheckin = new java.sql.Date(dateBooking.getTime());
                } catch (ParseException e) {
                    JOptionPane.showMessageDialog(this, "Format tanggal salah! Gunakan format yyyy-MM-dd.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Menyimpan data ke database
                String query = "INSERT INTO tb_reservasi (nama, kamar, tglCheckin, tglCheckout, harga) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement pstmt = conn.prepareStatement(query);
                pstmt.setString(1, nama);
                pstmt.setString(2, kamar);
                pstmt.setDate(3, sqlTglCheckin);
                pstmt.setString(4, tglCheckout); // Kosongkan jika tidak ada tanggal keluar
                pstmt.setString(5, harga);

                // Eksekusi query
                int rowsInserted = pstmt.executeUpdate();
                if (rowsInserted > 0) {
                    JOptionPane.showMessageDialog(this, "Customer berhasil ditambahkan!");
                }

            // Menutup koneksi
                pstmt.close();
                conn.close();

            // Memperbarui data tabel setelah menambahkan customer baru
                loadTable();

                // Kosongkan input
                txtNama.setText("");
                cmbKamar.setSelectedItem("Pilih Kamar");
                cmbHarga.setSelectedItem("Pilih Harga");
                txtTglCheckin.setText("");  // Kosongkan field tanggal
                txtTglCheckout.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Koneksi database gagal. Customer tidak dapat disimpan.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menambahkan customer: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Gagal menambahkan customer: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteCustomer() {
    try {
        // Dapatkan koneksi ke database
        Connection conn = DatabaseConnection.connect();
        if (conn != null) {
            // Ambil baris yang dipilih di JTable
            int selectedRow = bookingtabel.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Pilih customer yang ingin dihapus!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Ambil ID donatur dari baris yang dipilih (misalnya ID ada di kolom pertama, sesuaikan dengan struktur tabel)
            String id_tamu = bookingtabel.getValueAt(selectedRow, 0).toString(); // Ganti indeks sesuai dengan struktur tabel

            // Konfirmasi penghapusan
            int confirm = JOptionPane.showConfirmDialog(this, "Anda yakin ingin menghapus customer dengan ID " + id_tamu + "?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.NO_OPTION) {
                return; // Batalkan jika memilih NO
            }

            // Query SQL untuk menghapus donatur berdasarkan ID
            String query = "DELETE FROM tb_reservasi WHERE ID_Reservasi = ?";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, id_tamu); // Set ID donatur yang dipilih untuk penghapusan

            // Eksekusi query
            int rowsDeleted = pstmt.executeUpdate();
            if (rowsDeleted > 0) {
                JOptionPane.showMessageDialog(this, "Customer berhasil dihapus!");
            }

            // Tutup koneksi
            pstmt.close();
            conn.close();

            // Perbarui JTable setelah data dihapus
            loadTable();  // Fungsi ini untuk memuat ulang data di JTable
        } else {
            JOptionPane.showMessageDialog(this, "Koneksi database gagal. Customer tidak dapat dihapus.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Gagal menghapus customer: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}
    
    // Contoh penggunaan
class Main {
    public static void main(String[] args) {
        try {
            // Contoh instansiasi objek pemesanan
            PemesananCustomer booking = new PemesananCustomer(
                "John Doe",
                "Suite Room",
                500000, // Harga per malam
                "2024-01-01",
                "2024-01-05"
            );

            // Tampilkan detail pemesanan
            booking.showBookingDetails();

            // Simpan ke database (contoh koneksi dummy)
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/db_hotel", "root", "password");
            booking.saveToDatabase(conn);

            System.out.println("Data pemesanan berhasil disimpan ke database.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(BookingForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(BookingForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(BookingForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(BookingForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new BookingForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable bookingtabel;
    private javax.swing.JButton btnadd;
    private javax.swing.JLabel btnback8;
    private javax.swing.JLabel btnbooking8;
    private javax.swing.JLabel btncustomer;
    private javax.swing.JButton btndelete;
    private javax.swing.JLabel btnlogout9;
    private javax.swing.JLabel btnrooms8;
    private javax.swing.JComboBox<String> cmbHarga;
    private javax.swing.JComboBox<String> cmbKamar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JPanel jPanel19;
    private javax.swing.JPopupMenu jPopupMenu1;
    private javax.swing.JPopupMenu jPopupMenu2;
    private javax.swing.JPopupMenu jPopupMenu3;
    private javax.swing.JPopupMenu jPopupMenu4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtTglCheckin;
    private javax.swing.JTextField txtTglCheckout;
    // End of variables declaration//GEN-END:variables
}
