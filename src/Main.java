import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;

public class Main extends JFrame {

    //JPanel
    JPanel panel1 = new JPanel(new GridLayout(10,20));
    JPanel panel2 = new JPanel(new BorderLayout());
    JPanel panel3 = new JPanel(new FlowLayout());
    JPanel panel4 = new JPanel(new FlowLayout(FlowLayout.LEFT));
    JPanel mainpanel = new JPanel(new BorderLayout());

    //ScrollBar
    JScrollPane scroll = new JScrollPane(panel1,
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
            JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

    //Style font
    Font style1 = new Font("Tahoma",Font.PLAIN,16);
    Font style2 = new Font("Tahoma",Font.PLAIN,14);
    Font style3 = new Font("Tahoma",Font.BOLD,50);
    Font style4 = new Font("Tahoma",Font.BOLD,30);
    Font style5 = new Font("Tahoma",Font.BOLD,16);

    //JLabel หัวเฟรมข้างบนๆๆ
    JLabel name = new JLabel("GasDrill");

    //TextFile input file dept.txt
    JTextField input = new JTextField("Input file Base Horizon ");

    //Button select เพื่อเปิด File Explorer && calculate
    JButton select = new JButton("Select");
    JButton ok = new JButton("Calculate");

    //TextFile2 ใส่ค่า fluid
    JTextField input2 = new JTextField("EX.2500");

    //Recalculate คำนวณใหม่
    JButton recalculate = new JButton("Recalculate");

    //JPanel ช่องสีสามสี แดง เขว เหลิง
    JPanel legendPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

    //ช่องสีแดง เขว เหลือง กับรายละเอียดของแต่ละสี
    JLabel redBox = new JLabel();
    JLabel greenBox = new JLabel();
    JLabel yellowBox = new JLabel();
    JLabel redLabel = new JLabel(" Gas absent ");
    JLabel greenLabel = new JLabel(" Gas volume exceeding 50% ");
    JLabel yellowLabel = new JLabel(" Gas volume below 50% ");

    //Gas Volume total
    JLabel gastotel = new JLabel(" Gas volume total : 0.0 m³");

    //Panel แสดงข้อมูลรายละเอียดคุณหลุม ---
    JPanel wellInfoPanel = new JPanel();

    // ตัวอย่าง Label ข้อมูลหลุม
    JLabel wellLabel1 = new JLabel("Hole number : ");
    JLabel wellLabel2 = new JLabel("Top Horizon : ");
    JLabel wellLabel3 = new JLabel("Base Horizon : ");
    JLabel wellLabel4 = new JLabel("Fluid Contact : ");
    JLabel wellLabel5 = new JLabel("Gas % : ");

    public Main(){
        setExtendedState(JFrame.MAXIMIZED_BOTH); // run แล้วเปิดเต็มจอเลยไม่ต้องมีจอเล็ก
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Image icon = Toolkit.getDefaultToolkit().getImage("D:\\Project_OOP\\First_Project\\Image\\2201256.png");
        // ตั้งค่าไอคอนของโปรแกรม
        setIconImage(icon);

        panel4.setBackground(new Color(0, 32, 96));
        panel4.setPreferredSize(new Dimension(230,100));

        panel3.setBackground(new Color(25, 25, 112));
        panel3.setPreferredSize(new Dimension(300,100));

        mainpanel.setBackground(new Color(0, 32, 96));
        mainpanel.setPreferredSize(new Dimension(300,130));

        //AreaGas
        for (int i = 1; i <= 200; i++) {
            JButton area = new JButton("<html>0.0 m³<br>\n0%<html>"); //swing สามารถใช้ร่วมกับ html ได้ <br>คือให้ 0% ขึ้นบรรทัดใหม่
            area.setBackground(new Color(230, 90, 100));
            area.setPreferredSize(new Dimension(150,150));
            area.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            panel1.add(area);
        }

        // เซ็ทค่า scroll bar แล้ว add
        scroll.setPreferredSize(new Dimension(800, 400));
        panel2.add(scroll, BorderLayout.CENTER);

        // set ค่าชื่อโปรแกรมข้างบนๆๆๆ
        name.setForeground(Color.WHITE);
        name.setFont(style3);
        panel4.add(name);

        // set ค่าช่องแสดง path ของ file ที่รับเข้ามา
        input.setPreferredSize(new Dimension(300,30));
        input.setFont(style2);
        JLabel txt = new JLabel("Input Base Horizon : ");
        txt.setForeground(Color.WHITE);
        txt.setFont(style1);
        panel3.add(txt);
        panel3.add(input);

        // set ค่าปุ่มการคำนวณ
        select.setFont(style2);
        select.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        ok.setFont(style2);
        ok.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        //ตั้งค่าเมื่อคลิกปุ่ม select
        select.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                //ใช้ JFileChooser เพื่อเปิด file explorer
                JFileChooser fileChooser = new JFileChooser();

                // ตั้งค่าโฟลเดอร์เริ่มต้นที่จะเข้าไปจ๊ะเอ๋
                fileChooser.setCurrentDirectory(new File("D:\\Project_OOP\\First_Project"));
                // ตั้งค่า เลือกได้เฉพาะไฟล์ text
                fileChooser.setFileFilter(new javax.swing.filechooser.FileFilter() {
                    @Override
                    public boolean accept(File f) {
                        return f.isDirectory() || f.getName().toLowerCase().endsWith(".txt")
                                || f.getName().toLowerCase().endsWith(".dat");
                    }

                    @Override
                    public String getDescription() {
                        return "Text Files (*.txt, *.dat)";
                    }
                });

                int result = fileChooser.showOpenDialog(null);
                if (result == JFileChooser.APPROVE_OPTION) {
                    File selectedFile = fileChooser.getSelectedFile();
                    input.setText(selectedFile.getAbsolutePath()); //แสดง path ของไฟล์ที่รับเข้ามาในช่อง input
                }
            }
        });
        ok.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                
            }
        });
        panel3.add(select);
        panel3.add(ok);

        // set ค่าช่องใส่ค่า fluid ใหม่
        input2.setPreferredSize(new Dimension(100,30));
        input2.setFont(style2);
        JLabel txt2 = new JLabel("Fluid contact (m) : ");
        txt2.setFont(style1);
        txt2.setForeground(Color.WHITE);
        panel3.add(txt2);
        panel3.add(input2);

        // set ค่าปุ่มการคำนวณใหม่อีกครั้ง
        recalculate.setFont(style2);
        recalculate.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        panel3.add(recalculate);

        //พื้นหลังช่องข้างบนตรงกลาง
        legendPanel.setBackground(new Color(25, 25, 112));

        // set ค่าช่องสีแดงเขวเหลือง
        redBox.setOpaque(true);
        redBox.setBackground(new Color(230, 90, 100));
        redBox.setPreferredSize(new Dimension(15, 15));
        redLabel.setForeground(Color.WHITE);
        redLabel.setFont(style2);
        greenBox.setOpaque(true);
        greenBox.setBackground(new Color(90, 190, 110));
        greenBox.setPreferredSize(new Dimension(15, 15));
        greenLabel.setForeground(Color.WHITE);
        greenLabel.setFont(style2);
        yellowBox.setOpaque(true);
        yellowBox.setBackground(new Color(245, 225, 110));
        yellowBox.setPreferredSize(new Dimension(15, 15));
        yellowLabel.setForeground(Color.WHITE);
        yellowLabel.setFont(style2);

        // Addมันเข้าlegendPanel
        legendPanel.add(redBox);
        legendPanel.add(redLabel);
        legendPanel.add(greenBox);
        legendPanel.add(greenLabel);
        legendPanel.add(yellowBox);
        legendPanel.add(yellowLabel);

        // gas total
        gastotel.setForeground(Color.WHITE); // set color font
        gastotel.setFont(style4);
        legendPanel.add(gastotel); //add เข้า panel

        //set color พื้นหลังช่องแสดงรายละเอียดแต่ละหลุม
        wellInfoPanel.setLayout(new BoxLayout(wellInfoPanel, BoxLayout.Y_AXIS)); // BoxLayout.Y_AXIS คือ set ให้เรียงจากบนลงล่าง
        wellInfoPanel.setBackground(new Color(0, 32, 96));
        wellInfoPanel.setPreferredSize(new Dimension(260, 100));

        // set style font && set color font
        wellLabel1.setFont(style5);
        wellLabel2.setFont(style5);
        wellLabel3.setFont(style5);
        wellLabel4.setFont(style5);
        wellLabel5.setFont(style5);
        wellLabel1.setForeground(Color.WHITE);
        wellLabel2.setForeground(Color.WHITE);
        wellLabel3.setForeground(Color.WHITE);
        wellLabel4.setForeground(Color.WHITE);
        wellLabel5.setForeground(Color.WHITE);

        // เพิ่มเข้า panel
        wellInfoPanel.add(wellLabel1);
        wellInfoPanel.add(wellLabel2);
        wellInfoPanel.add(wellLabel3);
        wellInfoPanel.add(wellLabel4);
        wellInfoPanel.add(Box.createVerticalStrut(10)); // เว้นระยะห่างแนวตั้ง 10 px
        wellInfoPanel.add(wellLabel5);

        //Add
        panel3.add(legendPanel, BorderLayout.SOUTH);
        mainpanel.add(panel3);
        mainpanel.add(panel4, BorderLayout.WEST);
        mainpanel.add(wellInfoPanel, BorderLayout.EAST);
        panel2.add(mainpanel, BorderLayout.NORTH);
        add(panel2);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Main frame = new Main();
            frame.setVisible(true);
        });
    }
}
