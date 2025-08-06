import javax.swing.*;
import java.awt.*;
import java.io.*;
import javax.imageio.ImageIO;

public class Team {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Team Info");//อันนี้ไตเติ้ล
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);// run แล้วเปิดเต็มจอเลยไม่ต้องมีจอเล็ก
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//ปุ่มกากบาทในเฟรมเด้อจ่ะ

        Image icon = Toolkit.getDefaultToolkit().getImage("D:\\Project_OOP\\First_Project\\Image\\2201256.png");
        // ตั้งค่าไอคอนของโปรแกรม
        frame.setIconImage(icon);

        //BackgroundPanel โหลดรูปภาพจาก path มาเป็นพื้นหลัง
        //part ต้องเป็นของเครื่องตัวเองเท่านั้นให้ใส่ใน part จริงจะเป็น \ ให้เปลี่ยนเป็น / ด้วยอย่าลืม!!! 133899453723706300 < คือชื่อของรูป ตามด้วย.นามสกุลของรูปนั้น
        BackgroundPanel panel = new BackgroundPanel("D:\\Project_OOP\\First_Project\\Image\\S__15654915.jpg");
        panel.setLayout(new BorderLayout());//กำหนดไว้จัดตำแหน่ง title & infoPanel_FlowLayout &

        //แสดงข้อความในเฟรม & กำหนด font
        JLabel title = new JLabel("Team Info", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(title, BorderLayout.NORTH);//กำหนดตำแหน่งไว้ NORTH

        //สร้าง panel สำหรับปุ่มกลับ ใช้ FlowLayout ชิดซ้าย
        JPanel backButtonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        backButtonPanel.setOpaque(false); //*******อันนี้เพื่อในข้อความโปร่งใส่ ไม่ทึบจนบังรูปภาพ ถ้าคอมเม้นไว้จะได้การแสดงผลอีกแบบ********

        JButton backButton = new JButton("← HOME");
        backButton.setFont(new Font("Tahoma", Font.PLAIN, 14));

        backButton.addActionListener(e -> {
            frame.dispose(); // ปิดหน้านี้ #ทำให้หน้าต่างไม่ซ้อนกันหลายบาน
            Index.main(null);  // เปิดหน้าหลัก #คำสั่งแสดงหน้าเฟรมที่เราต้องการ
        });

        backButtonPanel.add(backButton); // เพิ่มปุ่มไปใน panel
        panel.add(backButtonPanel, BorderLayout.NORTH); // เพิ่ม panel นี้ในตำแหน่งบนสุด

        //Panel นี้สร้างขึ้นมาเพื่อให่้เรียงตัวหนังสือ รูปแบบ FlowLayout
        JPanel infoPanel_FlowLayout = new JPanel(new FlowLayout());
        //infoPanel_FlowLayout.setOpaque(false);//*******อันนี้เพื่อในข้อความโปร่งใส่ ไม่ทึบจนบังรูปภาพ ถ้าคอมเม้นไว้จะได้การแสดงผลอีกแบบ********

        //ข้อมูลนิสิต
        JLabel info1 = new JLabel("Chothip - Code: 67011212113      ");
        JLabel info2 = new JLabel("Bandasak - Code: 67011212041     ");
        JLabel info3 = new JLabel("Aphirak - Code: 67011212073");

        Font font = new Font("Arial", Font.BOLD, 16);//สร้าง Object font มาเก็บค่า font ที่กำหนด
        //set font ให้ info ทุกตัว
        info1.setFont(font);
        info2.setFont(font);
        info3.setFont(font);
        //add ข้อมูลนิสิตทุกคนใส่ใน infoPanel_FlowLayout
        infoPanel_FlowLayout.add(info1);
        infoPanel_FlowLayout.add(info2);
        infoPanel_FlowLayout.add(info3);
        //add ข้อมูลทั้งหมดลง panelBackground แบบ BorderLayout แล้วให้อยู่ด้านล่าง
        panel.add(infoPanel_FlowLayout, BorderLayout.SOUTH);

        frame.setContentPane(panel);//เอา panel ทั้งหมดยัดลงเฟรม รวมถึงรูปที่จะรับมาผ่าน part ด้วย
        frame.setVisible(true);


    }
}
//new class
class BackgroundPanel extends JPanel {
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
