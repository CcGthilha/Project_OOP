import java.awt.*;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;

public class Index {
    public static void main(String[] args) {
        Profile profile = new Profile();
        profile.setVisible(true);
    }
}
class Profile extends JFrame {
    JPanel panel = new JPanel();
    JPanel panel3 = new JPanel();

    // Button btngas = new Button("GasDrill");
    JLabel lblGasDrill = new JLabel("GasDrill", SwingConstants.CENTER);

    Button btnInto = new Button("Into the Depths");
    Button btnTeam = new Button("Team Info");

    //BackgroundPanel โหลดรูปภาพจาก path มาเป็นพื้นหลัง
    //part ต้องเป็นของเครื่องตัวเองเท่านั้นให้ใส่ใน part จริงจะเป็น \ ให้เปลี่ยนเป็น / ด้วยอย่าลืม!!! 133899453723706300 < คือชื่อของรูป ตามด้วย.นามสกุลของรูปนั้น
    BackgroundPanel panel2 = new BackgroundPanel("D:\\Project_OOP\\First_Project\\image\\mount.jpg");

    public Profile() {
        setExtendedState(JFrame.MAXIMIZED_BOTH);// run แล้วเปิดเต็มจอเลยไม่ต้องมีจอเล็ก
        setTitle("Index");
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Image icon = Toolkit.getDefaultToolkit().getImage("D:\\Project_OOP\\First_Project\\Image\\2201256.png");
        // ตั้งค่าไอคอนของโปรแกรม
        setIconImage(icon);

        // set panel ของชื่อโปรแกรม
        panel3.setOpaque(false);
        panel.setLayout(new FlowLayout());
        panel.setOpaque(false);//ให้มันโปร่งงงงงงใส

        // set ปุ่มเข้าหน้า main tame
        lblGasDrill.setOpaque(false);
        btnInto.setFont(new Font("Tahoma",Font.PLAIN,20));
        btnTeam.setFont(new Font("Tahoma",Font.PLAIN,20));
        btnInto.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnTeam.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        lblGasDrill.setFont(new Font("Tahoma", Font.BOLD, 150));
        btnInto.setPreferredSize(new Dimension(200, 60));
        btnTeam.setPreferredSize(new Dimension(200, 60));

        lblGasDrill.setForeground(new Color(0, 32, 96));
        btnInto.setBackground(new Color(0, 70, 140));
        btnTeam.setBackground(new Color(0, 70, 140));
        btnInto.setForeground(Color.white);
        btnTeam.setForeground(Color.white);

        btnTeam.addActionListener(e -> {
            dispose(); // ปิดหน้าหลัก
            Team.main(null); // เปิดหน้า team info
        });

        btnInto.addActionListener(e -> {
            dispose(); // ปิดหน้าหลัก
            Main.main(null); // เปิดหน้า main
        });

        panel2.setLayout(new BorderLayout());//กำหนดไว้จัดตำแหน่ง title & infoPanel_FlowLayout &

        panel.add(btnInto);
        panel.add(btnTeam);
        panel2.add(lblGasDrill, BorderLayout.CENTER);
        //add ข้อมูลทั้งหมดลง panelBackground
        panel2.add(panel, BorderLayout.SOUTH);
        setContentPane(panel2);

    }
    //new class
    public static class BackgroundPanel extends JPanel {
        private Image backgroundImage;//เก็บรูปที่ได้มาไว้ใน Image

        //ใช้ ImageIO.read() เพื่อโหลดรูปภาพจาก path ที่รับเข้ามา
        //try catch ดักจับ Exception
        public BackgroundPanel(String imagePath) {
            try {
                backgroundImage = ImageIO.read(new File(imagePath));
            } catch (IOException e) {
                System.out.println("Error loading image: " + e.getMessage());
            }
        }

        //
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);//บรรทัดนี้จะทำให้ Swing จะเรียก method นี้ทุกครั้งที่วาดหน้าจอ

            //ใช้ if เช็คว่า part ที่ใส่มามีรูปมั้ยถ้ามีให้ทำงานตาม method
            if (backgroundImage != null) {
                // วาดภาพพื้นหลังให้เต็ม panel โดยใช้ g.drawImage()
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);//getWidth(), getHeight() คือขนาด panel ปัจจุบัน
            }

        }
    }
}
