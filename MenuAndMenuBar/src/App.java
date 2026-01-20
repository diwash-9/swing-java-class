
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

public class App {
    public static void main(String[] args) throws Exception {
            JMenu menu, subMenu;
            JMenuItem i1, i2, i3, i4,i5;
            JFrame f =new JFrame("Menu Example");

            JMenuBar mb = new JMenuBar();
            menu = new JMenu("Menu");
            subMenu = new JMenu("SubMenu");

            i1 = new JMenuItem("Item 1");
            i2 = new JMenuItem("Item 2");
            i3= new JMenuItem("Item 3");
            i4 = new JMenuItem("Item 4");
            i5 = new JMenuItem("Item 5");

            menu.add(i1);
            menu.add(i2);
            menu.add(i3);
            subMenu.add(i4);
            subMenu.add(i5);

            menu.add(subMenu);
            mb.add(menu);
            f.setJMenuBar(mb);
            f.setSize(500,500);
            f.setLayout(null);
            f.setVisible(true);
        }
}
