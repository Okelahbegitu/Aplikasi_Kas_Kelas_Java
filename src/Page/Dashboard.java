/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package Page;

import APIClass.ApiService;
import APIClass.MothlyData;
import APIClass.ReqModel.*;
import APIClass.ReqModel.SiswaReq.Data;
import APIClass.RetrofitClient;
import Component.SiswaCardDashboard;
import java.awt.BorderLayout;
import java.util.ArrayList;
import java.util.List;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JDialog;
import org.knowm.xchart.CategoryChart;
import org.knowm.xchart.CategoryChartBuilder;
import org.knowm.xchart.XChartPanel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 *
 * @author lenov
 */
public class Dashboard extends javax.swing.JPanel {

    ApiService service = RetrofitClient.getClient().create(ApiService.class);
    private Callback<PostSiswa> Callback;

    /**
     * Creates new form Dashboard
     */
    public Dashboard() {
        initComponents();
        loadCard();
        loadChart();
        INISNSiswa.setModel(new DefaultComboBoxModel<SiswaList>());
    }
    
    public void reload(){
        loadCard();
        loadChart();
    }

    public void loadChart() {
        service.GetMothly().enqueue(new Callback<MothlyModel>() {

            @Override
            public void onResponse(Call<MothlyModel> call, Response<MothlyModel> response) {

                javax.swing.SwingUtilities.invokeLater(() -> {

                    // 1. Buat chart
                    CategoryChart chart = new CategoryChartBuilder()
                            .width(800).height(600)
                            .title("Laporan Keuangan")
                            .xAxisTitle("Bulan")
                            .yAxisTitle("Jumlah")
                            .build();
                    chart.getStyler().setYAxisDecimalPattern("Rp #,###");
                    // 2. Dummy data (sementara)

                    List<Integer> minggu = new ArrayList<>();
                    List<Integer> pemasukan = new ArrayList<>();
                    List<Integer> pengeluaran = new ArrayList<>();

                    for (MothlyData item : response.body().getData()) {
                        minggu.add(item.getMinggu());
                        pemasukan.add(item.getPemasukan());
                        pengeluaran.add(item.getPengeluaran());

                    }

                    chart.addSeries("Pendapatan",
                            minggu,
                            pemasukan
                    );

                    chart.addSeries("Pengeluaran",
                            minggu,
                            pengeluaran);

                    // 3. Styling
                    chart.getStyler().setAvailableSpaceFill(0.7);
                    chart.getStyler().setOverlapped(false);

                    // 4. Bungkus ke panel
                    XChartPanel<CategoryChart> chartWrapper = new XChartPanel<>(chart);

                    // 5. Masukkan ke UI
                    DataChartPanel.setLayout(new BorderLayout());
                    DataChartPanel.removeAll();
                    DataChartPanel.add(chartWrapper, BorderLayout.CENTER);

                    DataChartPanel.revalidate();
                    DataChartPanel.repaint();

                    // 6. Set Statistik
                    LSaldo.setText("Rp " + response.body().getSaldo());
                    LPengeluaran.setText("Rp " + response.body().getTotalPengeluaran());
                    LPemasukan.setText("Rp " + response.body().getTotalPemasukan());
                    LSiswa.setText(response.body().getTotalSiswa());

                });
            }

            @Override
            public void onFailure(Call<MothlyModel> call, Throwable t) {
                System.out.println("Error: " + t.getMessage());
            }
        });
    }

    public void loadCard() {

        service.GetAllSiswaKas().enqueue(new Callback<List<SiswaKasDataReq>>() {

            @Override
            public void onResponse(Call<List<SiswaKasDataReq>> call, Response<List<SiswaKasDataReq>> response) {

                CardContainer.setLayout(new BoxLayout(CardContainer, BoxLayout.Y_AXIS));

                if (response.isSuccessful() && response.body() != null) {

                    List<SiswaKasDataReq> list = response.body();

                    for (SiswaKasDataReq item : list) {
                        SiswaCardDashboard card = new SiswaCardDashboard(item.getNamaSiswa(), Integer.parseInt(item.getSisaBayar()), Integer.parseInt(item.getTotalBayar()));
                        CardContainer.add(card);
                        CardContainer.add(Box.createVerticalStrut(10));
                    }

                } else {
                    System.out.println("Gagal: " + response.code());
                }
                CardContainer.revalidate();
                CardContainer.repaint();

            }

            @Override
            public void onFailure(Call<List<SiswaKasDataReq>> call, Throwable t) {
                System.out.println("Error: " + t.getMessage());
            }
        });
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        MenuPopup = new javax.swing.JDialog();
        AddPengeluaran = new javax.swing.JButton();
        AddPemasukan = new javax.swing.JButton();
        AddSiswa = new javax.swing.JButton();
        AddPemasukabPopup = new javax.swing.JDialog();
        jLabel4 = new javax.swing.JLabel();
        INominal = new javax.swing.JTextField();
        INISNSiswa = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        SimpanPemasukan = new javax.swing.JButton();
        AddSiswaPopup = new javax.swing.JDialog();
        jLabel6 = new javax.swing.JLabel();
        INISN = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        INama = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        IGender = new javax.swing.JComboBox<>();
        ITanggalLahir = new com.github.lgooddatepicker.components.DatePicker();
        jLabel10 = new javax.swing.JLabel();
        CatatSiswa = new javax.swing.JButton();
        jLayeredPane1 = new javax.swing.JLayeredPane();
        DashboardPanel = new javax.swing.JPanel();
        Main = new javax.swing.JPanel();
        DataChartPanel = new javax.swing.JPanel();
        StatsPanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        LSaldo = new javax.swing.JLabel();
        LSiswa = new javax.swing.JLabel();
        LPengeluaran = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        LPemasukan = new javax.swing.JLabel();
        Scrol = new javax.swing.JScrollPane();
        CardContainer = new javax.swing.JPanel();
        AddFloatBtn = new javax.swing.JButton();

        MenuPopup.setResizable(false);
        MenuPopup.setSize(new java.awt.Dimension(649, 188));
        MenuPopup.setType(java.awt.Window.Type.POPUP);

        AddPengeluaran.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        AddPengeluaran.setText("Pengeluaran");

        AddPemasukan.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        AddPemasukan.setText("Pemasukan");
        AddPemasukan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddPemasukanActionPerformed(evt);
            }
        });

        AddSiswa.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        AddSiswa.setText("Siswa");
        AddSiswa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddSiswaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout MenuPopupLayout = new javax.swing.GroupLayout(MenuPopup.getContentPane());
        MenuPopup.getContentPane().setLayout(MenuPopupLayout);
        MenuPopupLayout.setHorizontalGroup(
            MenuPopupLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(MenuPopupLayout.createSequentialGroup()
                .addGap(59, 59, 59)
                .addComponent(AddPemasukan, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(AddPengeluaran, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(AddSiswa, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(59, Short.MAX_VALUE))
        );
        MenuPopupLayout.setVerticalGroup(
            MenuPopupLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, MenuPopupLayout.createSequentialGroup()
                .addContainerGap(61, Short.MAX_VALUE)
                .addGroup(MenuPopupLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(AddPemasukan, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(AddPengeluaran, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(AddSiswa, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(61, 61, 61))
        );

        AddPemasukabPopup.setResizable(false);
        AddPemasukabPopup.setSize(new java.awt.Dimension(400, 300));
        AddPemasukabPopup.setType(java.awt.Window.Type.POPUP);
        AddPemasukabPopup.addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                AddPemasukabPopupWindowActivated(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI Emoji", 0, 24)); // NOI18N
        jLabel4.setText("Nama Siswa");

        INominal.setFont(new java.awt.Font("Segoe UI Emoji", 0, 18)); // NOI18N

        INISNSiswa.setFont(new java.awt.Font("Segoe UI Emoji", 0, 18)); // NOI18N

        jLabel5.setFont(new java.awt.Font("Segoe UI Emoji", 0, 24)); // NOI18N
        jLabel5.setText("Nominal");

        SimpanPemasukan.setText("Simpan 💾");
        SimpanPemasukan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SimpanPemasukanActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout AddPemasukabPopupLayout = new javax.swing.GroupLayout(AddPemasukabPopup.getContentPane());
        AddPemasukabPopup.getContentPane().setLayout(AddPemasukabPopupLayout);
        AddPemasukabPopupLayout.setHorizontalGroup(
            AddPemasukabPopupLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(AddPemasukabPopupLayout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(AddPemasukabPopupLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addComponent(INominal, javax.swing.GroupLayout.PREFERRED_SIZE, 292, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(INISNSiswa, javax.swing.GroupLayout.PREFERRED_SIZE, 292, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addContainerGap(73, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, AddPemasukabPopupLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(SimpanPemasukan, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18))
        );
        AddPemasukabPopupLayout.setVerticalGroup(
            AddPemasukabPopupLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(AddPemasukabPopupLayout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(INISNSiswa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(INominal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 66, Short.MAX_VALUE)
                .addComponent(SimpanPemasukan, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );

        AddSiswaPopup.setResizable(false);
        AddSiswaPopup.setSize(new java.awt.Dimension(384, 402));
        AddSiswaPopup.setType(java.awt.Window.Type.POPUP);
        AddSiswaPopup.addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                AddSiswaPopupWindowActivated(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Segoe UI Emoji", 0, 24)); // NOI18N
        jLabel6.setText("NISN");

        INISN.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N

        jLabel8.setFont(new java.awt.Font("Segoe UI Emoji", 0, 24)); // NOI18N
        jLabel8.setText("Nama");

        INama.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N

        jLabel9.setFont(new java.awt.Font("Segoe UI Emoji", 0, 24)); // NOI18N
        jLabel9.setText("Gender");

        IGender.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        IGender.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "laki-laki", "perempuan" }));
        IGender.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                IGenderActionPerformed(evt);
            }
        });

        ITanggalLahir.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        jLabel10.setFont(new java.awt.Font("Segoe UI Emoji", 0, 24)); // NOI18N
        jLabel10.setText("Tanggal Lahir");

        CatatSiswa.setBackground(new java.awt.Color(124, 58, 237));
        CatatSiswa.setFont(new java.awt.Font("Segoe UI Variable", 1, 18)); // NOI18N
        CatatSiswa.setText("Catat");
        CatatSiswa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CatatSiswaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout AddSiswaPopupLayout = new javax.swing.GroupLayout(AddSiswaPopup.getContentPane());
        AddSiswaPopup.getContentPane().setLayout(AddSiswaPopupLayout);
        AddSiswaPopupLayout.setHorizontalGroup(
            AddSiswaPopupLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(AddSiswaPopupLayout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(AddSiswaPopupLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel10)
                    .addGroup(AddSiswaPopupLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(ITanggalLahir, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(AddSiswaPopupLayout.createSequentialGroup()
                            .addGroup(AddSiswaPopupLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel8)
                                .addComponent(INama, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(AddSiswaPopupLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel9)
                                .addComponent(IGender, 0, 153, Short.MAX_VALUE))))
                    .addGroup(AddSiswaPopupLayout.createSequentialGroup()
                        .addGap(83, 83, 83)
                        .addComponent(CatatSiswa, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(INISN, javax.swing.GroupLayout.PREFERRED_SIZE, 312, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addContainerGap(37, Short.MAX_VALUE))
        );
        AddSiswaPopupLayout.setVerticalGroup(
            AddSiswaPopupLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(AddSiswaPopupLayout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(INISN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(AddSiswaPopupLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(jLabel8))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(AddSiswaPopupLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(INama)
                    .addComponent(IGender, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ITanggalLahir, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 27, Short.MAX_VALUE)
                .addComponent(CatatSiswa, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35))
        );

        setLayout(new java.awt.BorderLayout());

        DashboardPanel.setLayout(new java.awt.BorderLayout());

        Main.setLayout(new java.awt.GridBagLayout());

        DataChartPanel.setBackground(new java.awt.Color(124, 255, 255));
        DataChartPanel.setForeground(new java.awt.Color(51, 51, 51));

        javax.swing.GroupLayout DataChartPanelLayout = new javax.swing.GroupLayout(DataChartPanel);
        DataChartPanel.setLayout(DataChartPanelLayout);
        DataChartPanelLayout.setHorizontalGroup(
            DataChartPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 643, Short.MAX_VALUE)
        );
        DataChartPanelLayout.setVerticalGroup(
            DataChartPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 326, Short.MAX_VALUE)
        );

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 4;
        gridBagConstraints.gridheight = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weightx = 0.5;
        gridBagConstraints.weighty = 0.8;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        Main.add(DataChartPanel, gridBagConstraints);

        StatsPanel.setBackground(new java.awt.Color(124, 255, 255));
        StatsPanel.setForeground(new java.awt.Color(51, 51, 51));
        StatsPanel.setLayout(new java.awt.GridBagLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI Emoji", 1, 24)); // NOI18N
        jLabel1.setText("Saldo:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 0, 0);
        StatsPanel.add(jLabel1, gridBagConstraints);

        jLabel2.setFont(new java.awt.Font("Segoe UI Emoji", 1, 24)); // NOI18N
        jLabel2.setText("Siswa bayar:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 0, 0);
        StatsPanel.add(jLabel2, gridBagConstraints);

        jLabel3.setFont(new java.awt.Font("Segoe UI Emoji", 1, 24)); // NOI18N
        jLabel3.setText("Pengeluaran:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 0, 0);
        StatsPanel.add(jLabel3, gridBagConstraints);

        LSaldo.setFont(new java.awt.Font("Segoe UI Emoji", 0, 18)); // NOI18N
        LSaldo.setText("jLabel4");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        StatsPanel.add(LSaldo, gridBagConstraints);

        LSiswa.setFont(new java.awt.Font("Segoe UI Emoji", 0, 18)); // NOI18N
        LSiswa.setText("jLabel4");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        StatsPanel.add(LSiswa, gridBagConstraints);

        LPengeluaran.setFont(new java.awt.Font("Segoe UI Emoji", 0, 18)); // NOI18N
        LPengeluaran.setText("jLabel4");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        StatsPanel.add(LPengeluaran, gridBagConstraints);

        jLabel7.setFont(new java.awt.Font("Segoe UI Emoji", 1, 24)); // NOI18N
        jLabel7.setText("Pemasukan:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 0, 0);
        StatsPanel.add(jLabel7, gridBagConstraints);

        LPemasukan.setFont(new java.awt.Font("Segoe UI Emoji", 0, 18)); // NOI18N
        LPemasukan.setText("jLabel4");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        StatsPanel.add(LPemasukan, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.gridwidth = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 0.5;
        gridBagConstraints.weighty = 0.2;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        Main.add(StatsPanel, gridBagConstraints);

        Scrol.setBackground(new java.awt.Color(124, 255, 255));
        Scrol.setAutoscrolls(true);
        Scrol.setViewportView(CardContainer);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 4;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridheight = 5;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weightx = 0.5;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        Main.add(Scrol, gridBagConstraints);

        DashboardPanel.add(Main, java.awt.BorderLayout.CENTER);

        AddFloatBtn.setFont(new java.awt.Font("Segoe UI Emoji", 1, 36)); // NOI18N
        AddFloatBtn.setText("+");
        AddFloatBtn.setToolTipText("Buat Data");
        AddFloatBtn.setMargin(new java.awt.Insets(0, 0, 0, 0));
        AddFloatBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddFloatBtnActionPerformed(evt);
            }
        });

        jLayeredPane1.setLayer(DashboardPanel, javax.swing.JLayeredPane.DEFAULT_LAYER);
        jLayeredPane1.setLayer(AddFloatBtn, javax.swing.JLayeredPane.DEFAULT_LAYER);

        javax.swing.GroupLayout jLayeredPane1Layout = new javax.swing.GroupLayout(jLayeredPane1);
        jLayeredPane1.setLayout(jLayeredPane1Layout);
        jLayeredPane1Layout.setHorizontalGroup(
            jLayeredPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jLayeredPane1Layout.createSequentialGroup()
                .addContainerGap(720, Short.MAX_VALUE)
                .addComponent(AddFloatBtn)
                .addContainerGap())
            .addGroup(jLayeredPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jLayeredPane1Layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(DashboardPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 756, Short.MAX_VALUE)
                    .addContainerGap()))
        );
        jLayeredPane1Layout.setVerticalGroup(
            jLayeredPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jLayeredPane1Layout.createSequentialGroup()
                .addContainerGap(386, Short.MAX_VALUE)
                .addComponent(AddFloatBtn)
                .addContainerGap())
            .addGroup(jLayeredPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jLayeredPane1Layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(DashboardPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 422, Short.MAX_VALUE)
                    .addContainerGap()))
        );

        add(jLayeredPane1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void AddSiswaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddSiswaActionPerformed
        // TODO add your handling code here:
        AddSiswaPopup.show();
    }//GEN-LAST:event_AddSiswaActionPerformed

    private void SimpanPemasukanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SimpanPemasukanActionPerformed
        // TODO add your handling code here:
        SiswaList selected = (SiswaList) INISNSiswa.getSelectedItem();
        String nominal = INominal.getText();
        String nisn = selected.getNisn();
        PemasukanPost data = new PemasukanPost(nisn, nominal);

        service.PostPemasukan(data).enqueue(new Callback<Responses>() {

            @Override
            public void onResponse(Call<Responses> call, Response<Responses> response) {
                if (response.isSuccessful()) {
                    System.out.println("Berhasil kirim data!");
                } else {
                    System.out.println("Gagal: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<Responses> call, Throwable t) {
                System.out.println("Error: " + t.getMessage());
            }
        });

    }//GEN-LAST:event_SimpanPemasukanActionPerformed

    private void AddPemasukanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddPemasukanActionPerformed
        // TODO add your handling code here:
        AddPemasukabPopup.show();
    }//GEN-LAST:event_AddPemasukanActionPerformed

    private void AddFloatBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddFloatBtnActionPerformed
        // TODO add your handling code here:
        MenuPopup.show();
    }//GEN-LAST:event_AddFloatBtnActionPerformed

    private void AddPemasukabPopupWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_AddPemasukabPopupWindowActivated
        // TODO add your handling code here:
        service.GetSiswa().enqueue(new Callback<SiswaReq>() {

            @Override
            public void onResponse(Call<SiswaReq> call, Response<SiswaReq> response) {

                if (response.isSuccessful() && response.body() != null) {

                    // 🔥 clear dulu biar tidak dobel
                    INISNSiswa.removeAllItems();

                    for (Data data : response.body().data) {
                        INISNSiswa.addItem(new SiswaList(data.getNisn(), data.getNama())
                        );
                    }

                } else {
                    System.out.println("Gagal: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<SiswaReq> call, Throwable t) {
                System.out.println("Error: " + t.getMessage());
            }
        });
    }//GEN-LAST:event_AddPemasukabPopupWindowActivated

    private void AddSiswaPopupWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_AddSiswaPopupWindowActivated
        // TODO add your handling code here:
    }//GEN-LAST:event_AddSiswaPopupWindowActivated

    private void IGenderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IGenderActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_IGenderActionPerformed

    private void CatatSiswaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CatatSiswaActionPerformed
        // TODO add your handling code here:
        String NISN = INISN.getText();
        String Nama = INama.getText();
        String Gender = IGender.getSelectedItem().toString();
        String TanggalLahir = ITanggalLahir.getDate().toString();
        
        service.PostSiswa(new PostSiswa(NISN, Nama, Gender, TanggalLahir)).enqueue(new Callback<Responses>() {
            @Override
            public void onResponse(Call<Responses> call, Response<Responses> rspns) {
                System.out.println("Berhasil");
            }

            @Override
            public void onFailure(Call<Responses> call, Throwable thrwbl) {
                System.err.println("Gagal");
            }
        });
    }//GEN-LAST:event_CatatSiswaActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AddFloatBtn;
    private javax.swing.JDialog AddPemasukabPopup;
    private javax.swing.JButton AddPemasukan;
    private javax.swing.JButton AddPengeluaran;
    private javax.swing.JButton AddSiswa;
    private javax.swing.JDialog AddSiswaPopup;
    private javax.swing.JPanel CardContainer;
    private javax.swing.JButton CatatSiswa;
    private javax.swing.JPanel DashboardPanel;
    private javax.swing.JPanel DataChartPanel;
    private javax.swing.JComboBox<String> IGender;
    private javax.swing.JTextField INISN;
    private javax.swing.JComboBox<SiswaList> INISNSiswa;
    private javax.swing.JTextField INama;
    private javax.swing.JTextField INominal;
    private com.github.lgooddatepicker.components.DatePicker ITanggalLahir;
    private javax.swing.JLabel LPemasukan;
    private javax.swing.JLabel LPengeluaran;
    private javax.swing.JLabel LSaldo;
    private javax.swing.JLabel LSiswa;
    private javax.swing.JPanel Main;
    private javax.swing.JDialog MenuPopup;
    private javax.swing.JScrollPane Scrol;
    private javax.swing.JButton SimpanPemasukan;
    private javax.swing.JPanel StatsPanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLayeredPane jLayeredPane1;
    // End of variables declaration//GEN-END:variables

    class SiswaList {

        private String nisn;
        private String nama;

        public SiswaList(String nisn, String nama) { // 🔥 jangan private
            this.nisn = nisn;
            this.nama = nama;
        }

        public String getNisn() {
            return nisn;
        }

        public String getNama() {
            return nama;
        }

        @Override
        public String toString() {
            return nama;
        }
    }

}
