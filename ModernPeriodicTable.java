import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.awt.*;
import javax.swing.event.*;
import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import javax.sound.sampled.*;
import java.io.*;
import java.util.*;
import java.util.concurrent.*;
//Compound Feature Background Color left
//l12 group and period feature left
public class ModernPeriodicTable_Mark_87 extends JFrame implements ActionListener{
    JButton[][] button=new JButton[18][9];
    String element="";
    int fj=0;
    char state=' ';    
    String mouseElemStorer="";
    int Ano;
    double rad=0,d=0,mpt=0,bpt=0;
    String discoverer="";
    int vvalency=72;
    String varvalency="";
    boolean natural=false,natureDetector=false;
    double Mno=0.0;
    String type="";
    String color="";
    int yr=0;
    String ions="";
    JButton[] labels=new JButton[9];

    String[] g={"1161","1093","1025","957","889","821","753","685","617","549","481","413","345","277","209","141","73","5"};
    String[] p={"665","582","499","416","333","250","167","84","1"};
    String[][] table={g,p};
    String ec="";
    String[] elem={"H","He","Li","Be","B","C","N","O","F","Ne","Na",
            "Mg","Al","Si","P","S","Cl","Ar","K","Ca","Sc","Ti","V","Cr",
            "Mn","Fe","Co","Ni","Cu","Zn","Ga","Ge","As","Se","Br","Kr",
            "Rb","Sr","Y","Zr","Nb","Mo","Tc","Ru","Rh","Pd","Ag","Cd",
            "In","Sn","Sb","Te","I","Xe","Cs","Ba","La","Ce","Pr","Nd","Pm",
            "Sm","Eu","Gd","Tb","Dy","Ho","Er","Tm","Yb","Lu","Hf","Ta","W","Re",
            "Os","Ir","Pt","Au","Hg","Tl","Pb","Bi","Po","At","Rn","Fr","Ra","Ac","Th",
            "Pa","U","Np","Pu","Am","Cm","Bk","Cf","Es","Fm","Md","No",
            "Lr","Rf","Db","Sg","Bh","Hs","Mt","Ds","Rg","Cn","Nh","Fl","Mc","Lv","Ts","Og"

        };

    JButton[][] buttons = new JButton[9][18];
    JFrame f=new JFrame(),f2=new JFrame(),f3=new JFrame(),f4=new JFrame(),f5=new JFrame(),f6=new JFrame(),f11=new JFrame(),f12=new JFrame(),f13=new JFrame(),f14=new JFrame(),f15=new JFrame(),f16=new JFrame();
    JButton[][] ionB=new JButton[3][2];
    JLabel l12=new JLabel("         1");
    JFrame f72=new JFrame();
    JButton b72=new JButton("Find");
    ModernPeriodicTable_Mark_87(){

        super("Modern Periodic Table");
        setLocation(120,0);
        setSize(1250,1950);
        setLayout(new GridLayout(9,18));

        f.setUndecorated(true);
        f.getContentPane().setBackground(new Color(93,63,211));
        f.setBounds(333,35,549,80);
        JLabel l=new JLabel();
        l.setFont(new Font("ALGERIAN",Font.BOLD,60));
        l.setForeground(Color.black);

        f.add(l);

        f2.setUndecorated(true);
        f2.setBounds(1085,612,275,90);
        f2.getContentPane().setBackground(Color.black);
        JLabel l2=new JLabel();
        l2.setForeground(new Color(255,204,51));
        l2.setFont(new Font("Baskerville Old Face",Font.BOLD,23));
        f2.add(l2);
        //f2.setVisible(true);

        //JFrame f3=new JFrame();
        f3.setUndecorated(true);

        f3.getContentPane().setBackground(new Color(255,204,51));
        f3.setBounds(1085,692,275,90);
        JLabel l3=new JLabel();
        l3.setForeground(Color.black);
        l3.setFont(new Font("Baskerville Old Face",Font.BOLD,23));
        f3.add(l3);
        //f3.setVisible(true);

        //JFrame f4=new JFrame();
        f4.setUndecorated(true);
        JLabel l4=new JLabel("                    Modern Periodic Table");
        l4.setForeground(Color.black);
        l4.setFont(new Font("Vivaldi",Font.BOLD,35));
        f4.add(l4);

        f4.getContentPane().setBackground(new Color(255,204,51));
        f4.setBounds(0,0,1900,35);

        f11.setUndecorated(true);
        f11.setBounds(0,0,134,35);
        JLabel l11=new JLabel();
        f11.getContentPane().setBackground(Color.black);
        l11.setFont(new Font("Vivaldi",Font.BOLD,19));
        f11.add(l11);
        l11.setForeground(Color.white);
        f12.setUndecorated(true);
        f12.setBounds(134,0,67,35);

        f12.getContentPane().setBackground(Color.black);
        l12.setForeground(Color.magenta);

        f12.add(l12);
        //JFrame f5=new JFrame();

        f5.setUndecorated(true);
        f5.setBounds(405,115,340,83);
        f5.getContentPane().setBackground(new Color(255,204,51));
        JLabel l5=new JLabel();
        l5.setForeground(Color.black);
        l5.setFont(new Font("Vivaldi",Font.BOLD,30));
        f5.add(l5);
        //f5.setVisible(true);
        f13.setUndecorated(true);
        f13.setBounds(1030,0,300,35);
        f13.getContentPane().setBackground(Color.black);
        JLabel l13=new JLabel();
        l13.setFont(new Font("Vivaldi",Font.BOLD,26));
        l13.setForeground(Color.white);
        f13.add(l13);
        //JFrame f6=new JFrame()
        f14.setUndecorated(true);
        f14.setBounds(535,0,800,35);

        f14.getContentPane().setBackground(Color.black);
        JLabel l14=new JLabel();
        l14.setFont(new Font("Ink Free",Font.BOLD,20));//
        l14.setForeground(Color.cyan);
        f14.add(l14);
        //
        f6.setUndecorated(true);

        f6.setBounds(1330,0,620,35);
        f6.getContentPane().setBackground(Color.white);
        JLabel l6=new JLabel("     X");
        l6.addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    f6.getContentPane().setBackground(Color.red);
                }

                public void mouseExited(MouseEvent e){
                    f6.getContentPane().setBackground(Color.white);
                }

                public void mouseClicked(MouseEvent e){
                    JOptionPane.showMessageDialog(null,"Are you sure you want to exit??");
                    System.exit(0);
                }
            });
        f6.add(l6);
        //f6.setVisible(true);
        JFrame f9=new JFrame();
        JLabel l9=new JLabel("...");
        l9.setFont(new Font("ALGERIAN",Font.BOLD,30));
        f9.add(l9);
        f9.setUndecorated(true);
        ////f9.setVisible(true);
        f9.setBounds(1284,617,75,90);
        l9.addMouseListener(new MouseAdapter(){
                public void mouseClicked(MouseEvent e){

                }

            });
        f15.setUndecorated(true);
        f15.getContentPane().setBackground(Color.black);
        f15.setBounds(7,614,122,164);
        f15.setLayout(new GridLayout(3,2));

        f16.setUndecorated(true);
        f16.getContentPane().setBackground(Color.black);
        f16.setBounds(7,580,122,44);
        JLabel l16=new JLabel("Has compunds with:");
        l16.setFont(new Font("Baskerville Old Face",Font.ITALIC,12));
        l16.setForeground(Color.magenta);
        f16.add(l16);
        for(int i=0;i<3;i++){
            for(int j=0;j<2;j++){
                ionB[i][j]=new JButton();
                ionB[i][j].addActionListener(this);
                ionB[i][j].setForeground(Color.magenta);
                ionB[i][j].setBackground(Color.black);
                //ionB[i][j].setText("NO3");
                ionB[i][j].setFont(new Font("Baskerville Old Face",Font.PLAIN,11));
                ionB[i][j].setFocusable(false);
                f15.add(ionB[i][j]);

            }
        }
        for (int i=0; i < buttons.length; i++) {
            for (int j=0; j < buttons[i].length; j++) {
                buttons[i][j] = new JButton();
                buttons[i][j].setForeground(Color.black);
                buttons[i][j].addActionListener(this);
                buttons[i][j].setFocusable(false);
                add(buttons[i][j]);
            }
        }
        buttons[0][0].setText(elem[0]);
        buttons[0][17].setText(elem[1]);
        buttons[1][0].setText(elem[2]);
        buttons[1][1].setText(elem[3]);
        buttons[1][12].setText(elem[4]);
        buttons[1][13].setText(elem[5]);
        buttons[1][14].setText(elem[6]);
        buttons[1][15].setText(elem[7]);
        buttons[1][16].setText(elem[8]);
        buttons[1][17].setText(elem[9]);
        buttons[2][0].setText(elem[10]);
        buttons[2][1].setText(elem[11]);
        buttons[2][12].setText(elem[12]);
        buttons[2][13].setText(elem[13]);
        buttons[2][14].setText(elem[14]);
        buttons[2][15].setText(elem[15]);
        buttons[2][16].setText(elem[16]);
        buttons[2][17].setText(elem[17]);
        buttons[3][0].setText(elem[18]);
        buttons[3][1].setText(elem[19]);
        buttons[3][2].setText(elem[20]);
        buttons[3][3].setText(elem[21]);
        buttons[3][4].setText(elem[22]);
        buttons[3][5].setText(elem[23]);
        buttons[3][6].setText(elem[24]);
        buttons[3][7].setText(elem[25]);
        buttons[3][8].setText(elem[26]);
        buttons[3][9].setText(elem[27]);
        buttons[3][10].setText(elem[28]);
        buttons[3][11].setText(elem[29]);
        buttons[3][12].setText(elem[30]);
        buttons[3][13].setText(elem[31]);
        buttons[3][14].setText(elem[32]);
        buttons[3][15].setText(elem[33]);
        buttons[3][16].setText(elem[34]);
        buttons[3][17].setText(elem[35]);
        buttons[4][0].setText(elem[36]);
        buttons[4][1].setText(elem[37]);
        buttons[4][2].setText(elem[38]);
        buttons[4][3].setText(elem[39]);
        buttons[4][4].setText(elem[40]);
        buttons[4][5].setText(elem[41]);
        buttons[4][6].setText(elem[42]);
        buttons[4][7].setText(elem[43]);
        buttons[4][8].setText(elem[44]);
        buttons[4][9].setText(elem[45]);
        buttons[4][10].setText(elem[46]);
        buttons[4][11].setText(elem[47]);
        buttons[4][12].setText(elem[48]);
        buttons[4][13].setText(elem[49]);
        buttons[4][14].setText(elem[50]);
        buttons[4][15].setText(elem[51]);
        buttons[4][16].setText(elem[52]);
        buttons[4][17].setText(elem[53]);
        buttons[5][0].setText(elem[54]);
        buttons[5][1].setText(elem[55]);
        buttons[5][2].setText(elem[56]);

        fj=75;
        buttons[5][3].setText(elem[71]);
        buttons[5][4].setText(elem[72]);
        buttons[5][5].setText(elem[73]);
        buttons[5][6].setText(elem[74]);
        buttons[5][7].setText(elem[fj]);
        buttons[5][8].setText(elem[++fj]);
        buttons[5][9].setText(elem[++fj]);
        buttons[5][10].setText(elem[++fj]);
        buttons[5][11].setText(elem[++fj]);
        buttons[5][12].setText(elem[++fj]); 
        buttons[5][13].setText(elem[++fj]);
        buttons[5][14].setText(elem[++fj]);
        buttons[5][15].setText(elem[++fj]);
        buttons[5][16].setText(elem[++fj]);
        //fj=70;
        buttons[5][17].setText(elem[++fj]);
        buttons[6][0].setText(elem[++fj]);
        buttons[6][1].setText(elem[++fj]);

        buttons[6][2].setText(elem[++fj]);
        fj=102;
        buttons[6][3].setText(elem[++fj]);
        buttons[6][4].setText(elem[++fj]);
        buttons[6][5].setText(elem[++fj]);
        buttons[6][6].setText(elem[++fj]);
        buttons[6][7].setText(elem[++fj]);
        buttons[6][8].setText(elem[++fj]);
        buttons[6][9].setText(elem[++fj]);
        buttons[6][10].setText(elem[++fj]);
        buttons[6][11].setText(elem[++fj]);
        buttons[6][12].setText(elem[++fj]);
        buttons[6][13].setText(elem[++fj]);
        buttons[6][14].setText(elem[++fj]);
        buttons[6][15].setText(elem[++fj]);
        buttons[6][16].setText(elem[++fj]);

        buttons[6][16].setText(elem[116]);
        buttons[6][17].setText(elem[117]);
        fj=56;
        buttons[7][0].setText(elem[++fj]);
        buttons[7][1].setText(elem[++fj]);
        buttons[7][2].setText(elem[++fj]);
        buttons[7][3].setText(elem[++fj]);
        buttons[7][4].setText(elem[++fj]);
        buttons[7][5].setText(elem[++fj]);
        buttons[7][6].setText(elem[++fj]);
        buttons[7][7].setText(elem[++fj]);
        buttons[7][8].setText(elem[++fj]);
        buttons[7][9].setText(elem[++fj]);
        buttons[7][10].setText(elem[++fj]);
        buttons[7][11].setText(elem[++fj]);

        buttons[7][12].setText(elem[++fj]);
        buttons[7][13].setText(elem[++fj]);
        fj=88;
        buttons[7][14].setText("");
        buttons[7][15].setText("");
        buttons[7][16].setText("");
        buttons[7][17].setText("");
        buttons[8][0].setText(elem[++fj]);
        buttons[8][1].setText(elem[++fj]);
        buttons[8][2].setText(elem[++fj]);
        buttons[8][3].setText(elem[++fj]);
        buttons[8][4].setText(elem[++fj]);
        buttons[8][5].setText(elem[++fj]);
        buttons[8][6].setText(elem[++fj]);
        buttons[8][7].setText(elem[++fj]);
        buttons[8][8].setText(elem[++fj]);
        buttons[8][9].setText(elem[++fj]);
        buttons[8][10].setText(elem[++fj]);
        buttons[8][11].setText(elem[++fj]);
        buttons[8][12].setText(elem[++fj]);
        buttons[8][13].setText(elem[++fj]);

        buttons[0][1].setText("2");
        buttons[0][1].setBackground(Color.black);
        buttons[0][1].setForeground(Color.magenta);

        buttons[2][2].setText("3");
        buttons[2][2].setBackground(Color.black);
        buttons[2][2].setForeground(buttons[0][1].getForeground());
        buttons[2][2].addActionListener(this);
        buttons[2][3].setText("4");
        buttons[2][3].setBackground(Color.black);
        buttons[2][3].setForeground(buttons[0][1].getForeground());
        buttons[2][3].addActionListener(this);
        buttons[2][4].setText("5");
        buttons[2][4].setBackground(Color.black);
        buttons[2][4].setForeground(buttons[0][1].getForeground());
        buttons[2][4].addActionListener(this);
        buttons[2][5].setText("6");
        buttons[2][5].setBackground(Color.black);
        buttons[2][5].setForeground(buttons[0][1].getForeground());
        buttons[2][5].addActionListener(this);
        buttons[2][6].setText("7");
        buttons[2][6].setBackground(Color.black);
        buttons[2][6].setForeground(buttons[0][1].getForeground());
        buttons[2][6].addActionListener(this);
        buttons[2][7].setText("8");
        buttons[2][7].setBackground(Color.black);
        buttons[2][7].setForeground(buttons[0][1].getForeground());
        buttons[2][7].addActionListener(this);
        buttons[2][8].setText("9");
        buttons[2][8].setBackground(Color.black);
        buttons[2][8].setForeground(buttons[0][1].getForeground());
        buttons[2][8].addActionListener(this);
        buttons[2][9].setText("10");
        buttons[2][9].setBackground(Color.black);
        buttons[2][9].setForeground(buttons[0][1].getForeground());
        buttons[2][9].addActionListener(this);
        buttons[2][10].setText("11");
        buttons[2][10].setBackground(Color.black);
        buttons[2][10].setForeground(buttons[0][1].getForeground());
        buttons[2][10].addActionListener(this);
        buttons[2][11].setText("12");
        buttons[2][11].setBackground(Color.black);
        buttons[2][11].setForeground(buttons[0][1].getForeground());
        buttons[2][11].addActionListener(this);
        buttons[0][12].setText("13");
        buttons[0][12].setBackground(Color.black);
        buttons[0][12].setForeground(buttons[0][1].getForeground());
        buttons[0][12].addActionListener(this);
        buttons[0][13].setText("14");
        buttons[0][13].setBackground(Color.black);
        buttons[0][13].setForeground(buttons[0][1].getForeground());
        buttons[0][13].addActionListener(this);
        buttons[0][14].setText("15");
        buttons[0][14].setBackground(Color.black);
        buttons[0][14].setForeground(buttons[0][1].getForeground());
        buttons[0][14].addActionListener(this);
        buttons[0][15].setText("16");
        buttons[0][15].setBackground(Color.black);
        buttons[0][15].setForeground(buttons[0][1].getForeground());
        buttons[0][15].addActionListener(this);
        buttons[0][16].setText("17");
        buttons[0][16].setBackground(Color.black);
        buttons[0][16].setForeground(buttons[0][1].getForeground());
        buttons[0][16].addActionListener(this);

        b72.setFont(new Font("Baskerville Old Face",Font.PLAIN,15));
        b72.setBackground(Color.white);
        b72.setFocusable(false);
        b72.addActionListener(this);
        f72.setUndecorated(true);
        f72.setBounds(746,116,67,83);
        f72.add(b72);

        //buttons[1][9].setText("Find");

        for (int i=0; i < buttons.length; i++) {
            for (int j=0; j < buttons[i].length; j++) {

                switch(buttons[i][j].getText()){
                    case ("H"):
                    case ("C"):
                    case ("N"):
                    case ("O"):
                    case ("P"):
                    case ("S"):
                    case ("Se"):{
                            buttons[i][j].setBackground(new Color(0,0,204));
                            buttons[i][j].setOpaque(true);
                        }
                        break;
                    case ("Be"):
                    case ("Mg"):
                    case ("Ca"):
                    case ("Sr"):
                    case ("Ba"):
                    case ("Ra"):{
                            buttons[i][j].setBackground(Color.pink);
                            buttons[i][j].setOpaque(true);

                        }
                        break;
                    case ("Li"):
                    case ("Na"): 
                    case ("K"):
                    case ("Rb"):
                    case ("Cs"):
                    case ("Fr"):{
                            buttons[i][j].setBackground(new Color(102,0,153));
                            buttons[i][j].setOpaque(true);
                        }
                        break;
                    case ("Al"):
                    case ("Ga"):
                    case ("In"):
                    case ("Sn"):
                    case ("Tl"):
                    case ("Pb"):
                    case ("Bi"):{

                            buttons[i][j].setBackground(Color.orange);
                            buttons[i][j].setOpaque(true);
                        }
                        break;
                    case ("F"):
                    case ("Cl"):
                    case ("Br"):
                    case ("I"):
                    case ("At"):{
                            buttons[i][j].setBackground(Color.red);
                            buttons[i][j].setOpaque(true);
                        }
                        break;
                    case ("Nh"):
                    case ("La"):
                    case ("Fl"):
                    case ("Mc"):
                    case ("Lv"):
                    case ("Ac"):
                    case ("Ts"):
                    case ("Og"):{buttons[i][j].setBackground(Color.cyan);
                            buttons[i][j].setOpaque(true);}

                        break;
                    case ("B"):
                    case ("Si"):
                    case ("Ge"):
                    case ("As"):
                    case ("Sb"):
                    case ("Te"):
                    case ("Po"):{
                            buttons[i][j].setBackground(Color.yellow);
                            buttons[i][j].setOpaque(true);
                        }
                        break;

                    case ("Ce"):
                    case ("Pr"):
                    case ("Nd"):
                    case ("Pm"):
                    case ("Sm"):
                    case ("Eu"):
                    case ("Gd"):
                    case ("Tb"):
                    case ("Dy"):
                    case ("Ho"):
                    case ("Er"):
                    case ("Tm"):
                    case ("Yb"):
                    case ("Lu"):{
                            buttons[i][j].setBackground(Color.magenta);
                            buttons[i][j].setOpaque(true);

                        }

                        break;

                    case ("Th"):
                    case ("Pa"):
                    case ("U"):
                    case ("Np"):
                    case ("Pu"):
                    case ("Am"):
                    case ("Cm"):
                    case ("Bk"):
                    case ("Ef"):
                    case ("Fm"):
                    case ("Md"):
                    case ("Cf"):
                    case ("Es"):
                    case ("No"):
                    case ("Lr"):{
                            buttons[i][j].setBackground(new Color(150,150,150));
                            buttons[i][j].setOpaque(true);
                        }
                        break;
                    case (""):{buttons[i][j].setEnabled(false);
                            buttons[i][j].setBackground(Color.darkGray);
                            buttons[i][j].setOpaque(true);}break;

                    case ("He"):
                    case ("Ne"):
                    case ("Ar"):
                    case ("Kr"):
                    case ("Xe"):
                    case ("Rn"):{
                            buttons[i][j].setBackground(new Color(0,255,51));
                            buttons[i][j].setOpaque(true);
                        }
                        break;
                    default:{
                            buttons[i][j].setBackground(Color.cyan);
                            buttons[i][j].setOpaque(true);
                        }

                }

                buttons[i][j].addMouseListener(new MouseAdapter()

                    {
                        public void mouseEntered(MouseEvent e){
                            String switcher=String.valueOf(e.getSource());
                            String originalElement="";
                            for(String word:switcher.split(",")){
                                for(int i=0;i<elem.length;i++){
                                    if(("text="+elem[i]).equals(word)){
                                        originalElement=elem[i];
                                        Ano=i;
                                    }
                                }
                            }
                            switch(originalElement){
                                case ("H"):element="Hydrogen";break;
                                case ("He"):element="Helium";break;
                                case ("Li"):element="Lithium";break;
                                case ("Be"):element="Beriliyum";break;
                                case ("B"):element="Boron";break;
                                case ("C"):element="Carbon";break;
                                case ("N"):element="Nitrogen";break;
                                case ("O"):element="Oxygen";break;
                                case ("F"):element="Fluorine";break;
                                case ("Ne"):element="Neon";break;
                                case ("Na"):element="Sodium";break;
                                case ("Mg"):element="Magnesium";break;
                                case ("Al"):element="Aluminium";break;
                                case ("Si"):element="Silicon";break;
                                case ("P"):element="Phosphorous";break;
                                case ("S"):element="Sulphur";break;
                                case ("Cl"):element="Chlorine";break;
                                case ("Ar"):element="Argon";break;
                                case ("K"):element="Potassium";break;
                                case ("Ca"):element="Calcium";break;
                                case ("Sc"):element="Scandium";break;
                                case ("Ti"):element="Titanium";break;
                                case ("V"):element="Vanadium";break;
                                case ("Cr"):element="Chromium";break;
                                case ("Mn"):element="Manganese";break;
                                case ("Fe"):element="Iron";break;
                                case ("Co"):element="Cobalt";break;
                                case ("Ni"):element="Nickel";break;
                                case ("Cu"):element="Copper";break;
                                case ("Zn"):element="Zinc";break;
                                case ("Ga"):element="Gallium";break;
                                case ("Ge"):element="Germanium";break;
                                case ("As"):element="Arsenic";break;
                                case ("Se"):element="Selenium";break;
                                case ("Br"):element="Bromine";break;
                                case ("Kr"):element="Krypton";break;
                                case ("Rb"):element="Rubdium";break;
                                case ("Sr"):element="Strontium";break;
                                case ("Y"):element="Yttrium";break;
                                case ("Zr"):element="Zirconium";break;
                                case ("Nb"):element="Niobium";break;
                                case ("Mo"):element="Molybdenum";break;
                                case ("Tc"):element="Technetium";break;
                                case ("Ru"):element="Ruthenium";break;
                                case ("Rh"):element="Rhodium";break;
                                case ("Pd"):element="Palladium";break;
                                case ("Ag"):element="Silver";break;
                                case ("Cd"):element="Cadmium";break;
                                case ("In"):element="Indium";break;
                                case ("Sn"):element="Tin";break;
                                case ("Sb"):element="Antimony";break;
                                case ("Te"):element="Tellurium";break;
                                case ("I"):element="Iodine";break;
                                case ("Xe"):element="Xenon";break;
                                case ("Cs"):element="Caesum";break;
                                case ("Ba"):element="Barium";break;
                                case ("La"):element="Lanthanum";break;
                                case ("Ce"):element="Cerium";break;
                                case ("Pr"):element="Praseodymium";break;
                                case ("Nd"):element="Neodymium";break;
                                case ("Pm"):element="Promethium";break;
                                case ("Sm"):element="Samarium";break;
                                case ("Eu"):element="Europium";break;
                                case ("Gd"):element="Gadolinium";break;
                                case ("Tb"):element="Terbium";break;
                                case ("Dy"):element="Dysprosium";break;
                                case ("Ho"):element="Holmium";break;
                                case ("Er"):element="Erbium";break;
                                case ("Tm"):element="Thulium";break;
                                case ("Yb"):element="Ytterbium";break;
                                case ("Lu"):element="Lutetium";break;
                                case ("Hf"):element="Hafnium";break;
                                case ("Ta"):element="Tantalum";break;
                                case ("W"):element="Tungsten";break;
                                case ("Re"):element="Rhenium";break;
                                case ("Os"):element="Osmium";break;
                                case ("Ir"):element="Iridium";break;
                                case ("Pt"):element="Platinum";break;
                                case ("Au"):element="Gold";break;
                                case ("Hg"):element="Mercury";break;
                                case ("Tl"):element="Thallium";break;
                                case ("Pb"):element="Lead";break;
                                case ("Bi"):element="Bismuth";break;
                                case ("At"):element="Astatine";break;
                                case ("Rn"):element="Radon";break;
                                case ("Fr"):element="Francium";break;
                                case ("Ra"):element="Radium";break;
                                case ("Ac"):element="Actinium";break;
                                case ("Th"):element="Thorium";break;
                                case ("Pa"):element="Protactinium";break;
                                case ("U"):element="Uranium";break;
                                case ("Np"):element="Neptunium";break;
                                case ("Pu"):element="Plutonium";break;
                                case ("Am"):element="Americum";break;
                                case ("Cm"):element="Curium";break;
                                case ("Bk"):element="Berklium";break;
                                case ("Cf"):element="californium";break;
                                case ("Es"):element="Einsteinium";break;
                                case ("Fm"):element="Fermium";break;
                                case ("Md"):element="Mendelevium";break;
                                case ("No"):element="Nobelium";break;
                                case ("Lr"):element="Lawrencium";break;
                                case ("Rf"):element="Rutherfordium";break;
                                case ("Db"):element="Dubnium";break;
                                case ("Mt"):element="Meitnerium";break;
                                case ("Ds"):element="Darmstadium";break;
                                case ("Rg"):element="Roentgenium";break;
                                case ("Cn"):element="Copernicum";break;
                                case ("Nh"):element="Nihonium";break;
                                case ("Fl"):element="Flevornium";break;
                                case ("Mc"):element="Moscovium";break;
                                case ("Lv"):element="Livermorium";break;
                                case ("Ts"):element="Tennessine";break;
                                case ("Og"):element="Oganesson";break;
                                case ("Sg"):element="Seaborgium";break;
                                case ("Bh"):element="Bohrium";break;
                                case ("Hs"):element="Hassium";break;
                                case ("Po"):element="Polonium";break;
                            }

                            //for (int j=0; j < buttons[i].length; j++) {            
                            switch(originalElement){
                                case ("H"):
                                case ("C"):
                                case ("N"):
                                case ("O"):
                                case ("P"):
                                case ("S"):
                                case ("Se"):{
                                        type="Non-metal";
                                    }
                                    break;
                                case ("Be"):
                                case ("Mg"):
                                case ("Ca"):
                                case ("Sr"):
                                case ("Ba"):
                                case ("Ra"):{
                                        type="Alkaline Earth Metal";

                                    }
                                    break;
                                case ("Li"):
                                case ("Na"): 
                                case ("K"):
                                case ("Rb"):
                                case ("Cs"):
                                case ("Fr"):{
                                        type="Alkali Metal";
                                    }
                                    break;
                                case ("Al"):
                                case ("Ga"):
                                case ("In"):
                                case ("Sn"):
                                case ("Tl"):
                                case ("Pb"):
                                case ("Bi"):{
                                        type="Weak Metal";

                                    }
                                    break;
                                case ("F"):
                                case ("Cl"):
                                case ("Br"):
                                case ("I"):
                                case ("At"):{
                                        type="Halogen";
                                    }
                                    break;
                                case ("Nh"):
                                case ("La"):
                                case ("Fl"):
                                case ("Mc"):
                                case ("Lv"):
                                case ("Ac"):
                                case ("Ts"):
                                case ("Og"):{
                                        type="Transition Element";
                                    }

                                    break;
                                case ("B"):
                                case ("Si"):
                                case ("Ge"):
                                case ("As"):
                                case ("Sb"):
                                case ("Te"):
                                case ("Po"):{
                                        type="Metalloid";
                                    }
                                    break;

                                case ("Ce"):
                                case ("Pr"):
                                case ("Nd"):
                                case ("Pm"):
                                case ("Sm"):
                                case ("Eu"):
                                case ("Gd"):
                                case ("Tb"):
                                case ("Dy"):
                                case ("Ho"):
                                case ("Er"):
                                case ("Tm"):
                                case ("Yb"):
                                case ("Lu"):{
                                        type="Lanthanide(rare earth) element";

                                    }

                                    break;

                                case ("Th"):
                                case ("Pa"):
                                case ("U"):
                                case ("Np"):
                                case ("Pu"):
                                case ("Am"):
                                case ("Cm"):
                                case ("Bk"):
                                case ("Ef"):
                                case ("Fm"):
                                case ("Md"):
                                case ("Cf"):
                                case ("Es"):
                                case ("No"):
                                case ("Lr"):{
                                        type="Actinide(radioactive) element";
                                    }
                                    break;
                                case (""):{}break;

                                case ("He"):
                                case ("Ne"):
                                case ("Ar"):
                                case ("Kr"):
                                case ("Xe"):
                                case ("Rn"):{
                                        type="Nobel Gas";
                                    }
                                    break;
                                default:{
                                        type="Transition element";
                                    }

                            }
                            switch(Ano+1){
                                case 1:ec="1";break;
                                case 2:ec="2";break;
                                case 3:ec="2,1";break;
                                case 4:ec="2,2";break;
                                case 5:ec="2,3";break;

                                case 6:ec="2,4";break;
                                case 7:ec="2,5";break;
                                case 8:ec="2,6";break;
                                case 9:ec="2,7";break;
                                case 10:ec="2,8";break;

                                case 11:ec="2,8,1";break;
                                case 12:ec="2,8,2";break;
                                case 13:ec="2,8,3";break;
                                case 14:ec="2,8,4";break;
                                case 15:ec="2,8,5";break;

                                case 16:ec="2,8,6";break;
                                case 17:ec="2,8,7";break;
                                case 18:ec="2,8,8";break;
                                case 19:ec="2,8,8,1";break;
                                case 20:ec="2,8,8,2";break;

                                case 21:ec="2,8,8,3";break;
                                case 22:ec="2,8,8,4";break;
                                case 23:ec="2,8,8,5";break;
                                case 24:ec="2,8,8,6";break;
                                case 25:ec="2,8,8,7";break;

                                case 26:ec="2,8,14,2";break;
                                case 27:ec="2,8,15,2";break;
                                case 28:ec="2,8,16,2";break;
                                case 29:ec="2,8,18,1";break;
                                case 30:ec="2,8,18,2";break;

                                case 31:ec="2,8,18,3";break;
                                case 32:ec="2,8,18,4";break;
                                case 33:ec="2,8,18,5";break;
                                case 34:ec="2,8,18,6";break;
                                case 35:ec="2,8,18,7";break;

                                case 36:ec="2,8,18,8";break;
                                case 37:ec="2,8,18,8,1";break;
                                case 38:ec="2,8,18,8,2";break;
                                case 39:ec="2,8,18,8,3";break;
                                case 40:ec="2,8,18,8,4";;break;

                                case 41:ec="2,8,18,8,5";break;
                                case 42:ec="2,8,18,8,6";break;
                                case 43:ec="2,8,18,8,7";break;
                                case 44:ec="2,8,18,15,1";break;
                                case 45:ec="2,8,18,16,1";break;

                                case 46:ec="2,8,18,17,1";break;
                                case 47:ec="2,8,18,18,1";break;
                                case 48:ec="2,8,18,18,2";break;
                                case 49:ec="2,8,18,18,3";break;
                                case 50:ec="2,8,18,18,4";;break;

                                case 51:ec="2,8,18,18,5";break;
                                case 52:ec="2,8,18,18,6";break;
                                case 53:ec="2,8,18,18,7";break;
                                case 54:ec="2,8,18,18,8";break;
                                case 55:ec="2,8,18,18,8,1";break;

                                case 56:ec="2,8,18,18,8,2";break;
                                case 57:ec="2,8,18,18,8,3";break;
                                case 58:ec="2,8,18,18,8,4";break;
                                case 59:ec="2,8,18,18,8,5";break;
                                case 60:ec="2,8,18,18,8,6";;break;

                                case 61:ec="2,8,18,18,8,7";break;
                                case 62:ec="2,8,18,24,8,2";break;
                                case 63:ec="2,8,18,25,8,2";break;
                                case 64:ec="2,8,18,26,8,2";break;
                                case 65:ec="2,8,18,27,8,2";break;

                                case 66:ec="2,8,18,28,8,2";break;

                                case 67:ec="2,8,18,29,8,2";break;
                                case 68:ec="2,8,18,30,8,2";break;
                                case 69:ec="2,8,18,31,8,2";break;

                                case 70:ec="2,8,18,32,8,2";;break;

                                case 71:ec="2,8,18,32,9,2";break;
                                case 72:ec="2,8,18,32,10,2";break;
                                case 73:ec="2,8,18,32,11,2";break;
                                case 74:ec="2,8,18,32,12,2";break;
                                case 75:ec="2,8,18,32,13,2";break;

                                case 76:ec="2,8,18,32,14,2";break;
                                case 77:ec="2,8,18,32,15,2";break;
                                case 78:ec="2,8,18,32,16,2";break;
                                case 79:ec="2,8,18,32,17,2";break;
                                case 80:ec="2,8,18,32,18,2";;break;

                                case 81:ec="2,8,18,32,18,3";break;
                                case 82:ec="2,8,18,32,18,4";break;
                                case 83:ec="2,8,18,32,18,5";break;
                                case 84:ec="2,8,18,32,18,6";break;
                                case 85:ec="2,8,18,32,18,7";break;

                                case 86:ec="2,8,18,32,18,8";break;
                                case 87:ec="2,8,18,32,18,8,1";break;
                                case 88:ec="2,8,18,32,18,8,2";break;
                                case 89:ec="2,8,18,32,18,8,3";break;
                                case 90:ec="2,8,18,32,18,8,4";;break;

                                case 91:ec="2,8,18,32,18,8,5";break;
                                case 92:ec="2,8,18,32,18,8,6";break;
                                case 93:ec="2,8,18,32,18,8,7";break;
                                case 94:ec="2,8,18,32,18,8,1";break;
                                case 95:ec="2,8,18,32,22,9,2";break;

                                case 96:ec="2,8,18,32,25,8,2";break;
                                case 97:ec="2,8,18,32,25,9,2";break;
                                case 98:ec="2,8,18,32,28,8,2";break;
                                case 99:ec="2,8,18,32,29,8,2";break;
                                case 100:ec="2,8,18,32,30,8,2";;break;

                                case 101:ec="2,8,18,32,31,8,2";break;
                                case 102:ec="2,8,18,32,32,8,2";break;
                                case 103:ec="2,8,18,32,32,9,2";break;
                                case 104:ec="2,8,18,32,32,10,2";break;
                                case 105:ec="2,8,18,32,32,11,2";break;

                                case 106:ec="2,8,18,32,32,12,2";break;
                                case 107:ec="2,8,18,32,32,13,2";break;
                                case 108:ec="2,8,18,32,32,14,2";break;
                                case 109:ec="2,8,18,32,32,15,2";break;
                                case 110:ec="2,8,18,32,32,16,2";;break;

                                case 111:ec="2,8,18,32,32,17,2";break;
                                case 112:ec="2,8,18,32,32,18,2";break;
                                case 113:ec="2,8,18,32,32,18,3";break;
                                case 114:ec="2,8,18,32,32,18,4";break;
                                case 115:ec="2,8,18,32,32,18,5";;break;

                                case 116:ec="2,8,18,32,32,18,6";break;
                                case 117:ec="2,8,18,32,32,18,7";break;
                                case 118:ec="2,8,18,32,32,18,8";break;

                            }
                            switch(Ano+1){
                                case 1:varvalency= "1";break;
                                case 2:varvalency="0";break;
                                case 3:varvalency="1";break;
                                case 4:varvalency="2";break;
                                case 5:varvalency="3";break;

                                case 6:varvalency="-4";break;
                                case 7:varvalency="-3";break;
                                case 8:varvalency="-2";;break;
                                case 9:varvalency="-1";;break;
                                case 10:varvalency="0";break;

                                case 11:varvalency="1";break;
                                case 12:varvalency="2";break;
                                case 13:varvalency="3";break;
                                case 14:varvalency="4";break;
                                case 15:varvalency="-3";break;

                                case 16:varvalency="-2";break;
                                case 17:varvalency="-1";break;
                                case 18:varvalency="0";break;
                                case 19:varvalency="1";break;
                                case 20:varvalency="2";break;

                                case 21:varvalency="3";break;
                                case 22:varvalency="2,3,4";break;
                                case 23:varvalency="2,3,5,4";break;
                                case 24:varvalency="2,3,4,5,6";break;
                                case 25:varvalency="2,3,4,5,6,7";break;

                                case 26:varvalency="2,3,4,6";break;
                                case 27:varvalency="2,3,4";break;
                                case 28:varvalency="2,3";;break;
                                case 29:varvalency="1,2";;break;
                                case 30:varvalency="2";break;

                                case 31:varvalency="1,2,3";break;
                                case 32:varvalency="1,2,3,4";break;
                                case 33:varvalency="-3,2,3,5";break;
                                case 34:varvalency="2";break;
                                case 35:varvalency="-1";break;

                                case 36:varvalency="0";break;
                                case 37:varvalency="1";break;
                                case 38:varvalency="2";break;
                                case 39:varvalency="3";break;
                                case 40:varvalency="1,2,3,4";break;

                                case 41:varvalency= "1";break;
                                case 42:varvalency="6,4";break;
                                case 43:varvalency="4,7";break;
                                case 44:varvalency="8,7,6,5";break;
                                case 45:varvalency="6,5,4,3,2";break;

                                case 46:varvalency="4,2";break;
                                case 47:varvalency="3,2,1";break;
                                case 48:varvalency="3,2,1";break;
                                case 49:varvalency="2,1";break;
                                case 50:varvalency="3,2,1";break;

                                case 51:varvalency="4,2";break;
                                case 52:varvalency="6,5,2,4,1";break;
                                case 53:varvalency="-1";break;
                                case 54:varvalency="0";break;
                                case 55:varvalency="1";break;

                                case 56:varvalency="2";break;
                                case 57:varvalency="2,3";break;
                                case 58:varvalency="2,3,4";break;
                                case 59:varvalency="4,3,2";break;
                                case 60:varvalency="4,3,2";break;

                                case 61:varvalency="3";break;
                                case 62:varvalency="2,3";break;
                                case 63:varvalency="2,3";break;
                                case 64:varvalency="1,2,3";break;
                                case 65:varvalency="1,3,4";break;

                                case 66:varvalency="4,3,2";break;
                                case 67:varvalency="2,3";break;
                                case 68:varvalency="3";break;
                                case 69:varvalency="2,3";;break;
                                case 70:varvalency="2,3";break;

                                case 71:varvalency= "3";break;
                                case 72:varvalency="1,2,3,4";break;
                                case 73:varvalency="5,4,3,2,1,-1,-3";break;
                                case 74:varvalency="6,5,4,3,2,1,-1,-2,-4";break;
                                case 75:varvalency="7,6,5,4,3,2,1,-1,-3";break;

                                case 76:varvalency="8,7,6,5,4,3,2,1,-2";break;
                                case 77:varvalency="6,5,4,3,2,1,-1";break;
                                case 78:varvalency="6,5,4,2";break;
                                case 79:varvalency="-2";break;
                                case 80:varvalency="1,2";break;

                                case 81:varvalency= "1,3";break;
                                case 82:varvalency="2,4";break;
                                case 83:varvalency="1,3,5";break;
                                case 84:varvalency="6,4,2";break;
                                case 85:varvalency="-1";break;

                                case 86:varvalency="0";break;
                                case 87:varvalency="3,4,5";break;
                                case 88:varvalency="2,3,4,5,6";break;
                                case 89:varvalency="2,3,4";break;
                                case 90:varvalency="2,3,4,5";break;

                                case 91:varvalency="5,3,4";break;
                                case 92:varvalency="6,5,4,3,2";break;
                                case 93:varvalency="7,6,5,4,3,2";break;
                                case 94:varvalency="7,6,5,4,3,2";break;
                                case 95:varvalency="6,5,4,3,2";break;

                                case 96:varvalency="5,4,3,2";break;
                                case 97:varvalency="4,3,2";break;
                                case 98:varvalency="5,4,3,2";break;
                                case 99:varvalency="4,3,2";break;
                                case 100:varvalency="4,3,2";break;

                                case 101:varvalency="1,3,2";break;
                                case 102:varvalency="4,3";;break;
                                case 103:varvalency="2,3";break;
                                case 104:varvalency="4,3";break;
                                case 105:varvalency="5,4";break;

                                case 106:varvalency="6,5,4";break;
                                case 107:varvalency="7,6,5,4,3";break;
                                case 108:varvalency="8,7,4,3,2";break;
                                case 109:varvalency="6,5,4,3,2,1";break;
                                case 110:varvalency="6,5,4,3,2,1";break;

                                case 111:varvalency="3,-1";;break;
                                case 112:varvalency="1,2";break;
                                case 113:varvalency="2";break;
                                case 114:varvalency="2";break;
                                case 115:varvalency="1,3";break;

                                case 116:varvalency="2,3,4";;break;
                                case 117:varvalency="unkonwn";break;
                                case 118:varvalency="0";break;
                            }
                            switch(Ano+1){
                                case 1:Mno=1;break;
                                case 2:Mno=4;break;
                                case 3:Mno=7;break;
                                case 4:Mno=9;break;
                                case 5:Mno=11;break;

                                case 6:Mno=12;break;
                                case 7:Mno=14;break;
                                case 8:Mno=16;break;
                                case 9:Mno=19;break;
                                case 10:Mno=20;break;

                                case 11:Mno=23;break;
                                case 12:Mno=24;break;
                                case 13:Mno=27;break;
                                case 14:Mno=28;break;
                                case 15:Mno=31;break;

                                case 16:Mno=32;break;
                                case 17:Mno=35.5;break;
                                case 18:Mno=40;break;
                                case 19:Mno=39;break;
                                case 20:Mno=40;break;

                                case 21:Mno=45;break;
                                case 22:Mno=48;break;
                                case 23:Mno=51;break;
                                case 24:Mno=52;break;
                                case 25:Mno=55;break;

                                case 26:Mno=56;break;
                                case 27:Mno=59;break;
                                case 28:Mno=59;break;
                                case 29:Mno=63.5;break;
                                case 30:Mno=65;break;

                                case 31:Mno=70;break;
                                case 32:Mno=73;break;
                                case 33:Mno=75;break;
                                case 34:Mno=79;break;
                                case 35:Mno=80;break;

                                case 36:Mno=84;break;
                                case 37:Mno=85.5;break;
                                case 38:Mno=88;break;
                                case 39:Mno=89;break;
                                case 40:Mno=91;break;

                                case 41:Mno=93;break;
                                case 42:Mno=96;break;
                                case 43:Mno=99;break;
                                case 44:Mno=101;break;
                                case 45:Mno=103;break;

                                case 46:Mno=106.5;break;
                                case 47:Mno=108;break;
                                case 48:Mno=112.5;break;
                                case 49:Mno=115;break;
                                case 50:Mno=119;break;

                                case 51:Mno=122;break;
                                case 52:Mno=128;break;
                                case 53:Mno=127;break;
                                case 54:Mno=131;break;
                                case 55:Mno=133;break;

                                case 56:Mno=137;break;
                                case 57:Mno=139;break;
                                case 58:Mno=140;break;
                                case 59:Mno=141;break;
                                case 60:Mno=144;break;

                                case 61:Mno=145;break;
                                case 62:Mno=150.5;break;
                                case 63:Mno=152;break;
                                case 64:Mno=157;break;
                                case 65:Mno=159;break;

                                case 66:Mno=162.5;break;
                                case 67:Mno=165;break;
                                case 68:Mno=167;break;
                                case 69:Mno=169;break;
                                case 70:Mno=173;break;

                                case 71:Mno=175;break;
                                case 72:Mno=178.5;break;
                                case 73:Mno=181;break;
                                case 74:Mno=184;break;
                                case 75:Mno=186;break;

                                case 76:Mno=186;break;
                                case 77:Mno=192;break;
                                case 78:Mno=195;break;
                                case 79:Mno=197;break;
                                case 80:Mno=201;break;

                                case 81:Mno=204;break;
                                case 82:Mno=207;break;
                                case 83:Mno=208.9;break;
                                case 84:Mno=209;break;
                                case 85:Mno=210;break;

                                case 86:Mno=222;break;
                                case 87:Mno=223;break;
                                case 88:Mno=226;break;
                                case 89:Mno=227;break;
                                case 90:Mno=232;break;

                                case 91:Mno=231;break;
                                case 92:Mno=238;break;
                                case 93:Mno=237;break;
                                case 94:Mno=244;break;
                                case 95:Mno=243;break;

                                case 96:Mno=247;break;
                                case 97:Mno=247;break;
                                case 98:Mno=251;break;
                                case 99:Mno=254;break;
                                case 100:Mno=257;break;

                                case 101:Mno=258;break;
                                case 102:Mno=259;break;
                                case 103:Mno=260;break;
                                case 104:Mno=261;break;
                                case 105:Mno=262;break;

                                case 106:Mno=266;break;
                                case 107:Mno=264;break;
                                case 108:Mno=269;break;

                                case 109:Mno=268;break;
                                case 110:Mno=269;break;
                                case 111:Mno=272;break;
                                case 112:Mno=277;break;
                                case 113:Mno=0;break;

                                case 114:Mno=289;break;
                                case 115:Mno=0;break;
                                case 116:Mno=298;break;
                                case 117:Mno=0;break;
                                case 118:Mno=0;break;
                            }
                            switch(originalElement){
                                case ("Ac"):
                                case ("Sb"):
                                case ("Al"):
                                case ("Ar"):
                                case ("As"):
                                case ("At"):
                                case ("Ba"):
                                case ("Be"):
                                case ("Bi"):
                                case ("B"):
                                case ("Br"):
                                case ("Cd"):
                                case ("C"):
                                case ("Ce"):
                                case ("Cs"):
                                case ("Cl"):
                                case ("Cr"):
                                case ("Co"):
                                case ("Cu"):
                                case ("Dy"):
                                case ("Er"):
                                case ("Eu"):
                                case ("F"):
                                case ("Fr"):
                                case ("Gd"):
                                case ("Ge"):
                                case ("Au"):
                                case ("Hf"):
                                case ("H"):
                                case ("In"):
                                case ("I"):
                                case ("Ir"):    
                                case ("Fe"):
                                case ("Kr"):
                                case ("La"):
                                case ("Pb"):
                                case ("Li"):
                                case ("Lu"):
                                case ("Mg"):
                                case ("Mn"):
                                case ("Hg"):
                                case ("Mo"):
                                case ("Nd"):
                                case ("Ne"):
                                case ("Ni"):
                                case ("Nb"):
                                case ("N"):
                                case ("Os"):
                                case ("O"):
                                case ("Pd"):
                                case ("P"):
                                case ("Pt"):
                                case ("Po"):
                                case ("Pm"):
                                case ("Pa"):
                                case ("Ra"):
                                case ("Rn"):
                                case ("Re"):
                                case ("Rh"):
                                case ("Rb"):
                                case ("Ru"):
                                case ("Sm"):
                                case ("Sc"):
                                case ("Se"):
                                case ("Si"):
                                case ("K"):
                                case ("Ag"):
                                case ("Na"):
                                case ("Sr"):
                                case ("S"):
                                case ("Ta"):
                                case ("Te"):
                                case ("Tb"):
                                case ("Th"):
                                case ("Tl"):
                                case ("Sh"):
                                case ("Ti"):
                                case ("W"):
                                case ("U"):
                                case ("V"):
                                case ("Xe"):
                                case ("Yb"):
                                case ("Y"):
                                case ("Zn"):
                                    case("Sn"):
                                case ("Ca"):
                                case ("He"):
                                case ("Zr"):{buttons[0][11].setText("N");
                                        natural=true;
                                        buttons[0][11].setBackground(new Color(40,139,34));
                                        buttons[0][11].setFont(new Font("ALGERIAN",Font.BOLD,20));
                                    }break;
                                default:{
                                        natural=false;
                                        buttons[0][11].setText("A");
                                        buttons[0][11].setBackground(new Color(139,69,19));
                                        buttons[0][11].setFont(new Font("ALGERIAN",Font.BOLD,20));
                                    }
                            }
                            switch(originalElement){
                                case ("H"):
                                case ("He"):
                                case ("N"):
                                case ("O"):
                                case ("F"):
                                case ("Ne"):
                                case ("P"):
                                case ("Ar"):
                                case ("Kr"):
                                case ("Xe"):
                                case ("Rn"):color="Colourless";break;
                                case ("Be"):
                                case ("Zn"):
                                case ("Os"):
                                case ("I"):
                                case ("Pb"):color="Slate Gray";break;
                                case ("B"):
                                case ("C"):color="Black";break;
                                case ("Si"):
                                case ("Fe"):
                                case ("Co"):
                                case ("Ni"):
                                case ("Se"):
                                case ("Nb"):
                                case ("Mo"):
                                case ("Hf"):
                                case ("Ta"):
                                case ("W"):
                                case ("Re"):
                                case ("Bi"):color="Gray";break;
                                case ("S"):
                                case ("Cl"):color="Yellow";break;
                                case ("Au"):color="Golden";break;
                                case ("Cu"):color="Copper";break;
                                case ("Br"):color="Red";break;
                                case ("Pt"):color="Platinum";break;
                                default:{
                                        if((Ano+1)<97){
                                            color="Silver";
                                        }
                                        else{
                                            color="Not Identified";
                                        }
                                    }
                            }
                            switch(color){
                                case ("Not Identified"):{f.getContentPane().setBackground(new Color(93,63,211));l.setForeground(Color.black);
                                        f2.getContentPane().setBackground(Color.black);l2.setForeground(new Color(93,63,211));
                                        f3.getContentPane().setBackground(new Color(93,63,211));l3.setForeground(Color.black);
                                        f4.getContentPane().setBackground(Color.black);l4.setForeground(new Color(93,63,211));
                                        f5.getContentPane().setBackground(Color.black);l5.setForeground(new Color(93,63,211));
                                        f11.getContentPane().setBackground(Color.black);l11.setForeground(new Color(93,63,211));
                                        f13.getContentPane().setBackground(Color.black);l13.setForeground(new Color(93,63,211));
                                        f14.getContentPane().setBackground(Color.black);l14.setForeground(new Color(93,63,211));
                                        //f6.getContentPane().setBackground(new Color(93,63,211));l6.setForeground(new Color(93,63,211));
                                        buttons[0][1].setForeground(new Color(93,63,211));
                                        buttons[2][2].setForeground(new Color(93,63,211));
                                        buttons[2][3].setForeground(new Color(93,63,211));
                                        buttons[2][4].setForeground(new Color(93,63,211));
                                        buttons[2][5].setForeground(new Color(93,63,211));
                                        buttons[2][6].setForeground(new Color(93,63,211));
                                        buttons[2][7].setForeground(new Color(93,63,211));
                                        buttons[2][8].setForeground(new Color(93,63,211));
                                        buttons[2][9].setForeground(new Color(93,63,211));
                                        buttons[2][10].setForeground(new Color(93,63,211));
                                        buttons[2][11].setForeground(new Color(93,63,211));
                                        buttons[0][12].setForeground(new Color(93,63,211));
                                        buttons[0][13].setForeground(new Color(93,63,211));
                                        buttons[0][14].setForeground(new Color(93,63,211));
                                        buttons[0][15].setForeground(new Color(93,63,211));
                                        buttons[0][16].setForeground(new Color(93,63,211));

                                        buttons[1][2].setForeground(new Color(93,63,211));
                                        buttons[1][3].setForeground(new Color(93,63,211));
                                        buttons[1][10].setForeground(new Color(93,63,211));
                                        buttons[1][11].setForeground(new Color(93,63,211));
                                        l12.setForeground(new Color(93,63,211));

                                        for(int i=0;i<9;i++){
                                            labels[i].setForeground(new Color(93,63,211));
                                        }

                                        for(int i=0;i<3;i++){
                                            for(int j=0;j<2;j++){
                                                ionB[i][j].setForeground(new Color(93,63,211));

                                            }
                                        }
                                        l16.setForeground(new Color(93,63,211));
                                    }break;
                                case ("Silver"):{
                                        f.getContentPane().setBackground(new Color(192,192,192));l.setForeground(Color.black);
                                        f2.getContentPane().setBackground(Color.black);l2.setForeground(new Color(192,192,192));
                                        f3.getContentPane().setBackground(new Color(192,192,192));l3.setForeground(Color.black);
                                        f4.getContentPane().setBackground(Color.black);l4.setForeground(new Color(192,192,192));
                                        f5.getContentPane().setBackground(Color.black);l5.setForeground(new Color(192,192,192));
                                        f11.getContentPane().setBackground(Color.black);l11.setForeground(new Color(192,192,192));
                                        f13.getContentPane().setBackground(Color.black);l13.setForeground(new Color(192,192,192));
                                        f14.getContentPane().setBackground(Color.black);l14.setForeground(new Color(192,192,192));
                                        //f6.getContentPane().setBackground(new Color(192,192,192));l6.setForeground(Color.black);

                                        //f.getContentPane().setBackground(new Color(192,192,192));l.setForeground(Color.black);
                                        buttons[0][1].setForeground(new Color(192,192,192));
                                        buttons[2][2].setForeground(new Color(192,192,192));
                                        buttons[2][3].setForeground(new Color(192,192,192));
                                        buttons[2][4].setForeground(new Color(192,192,192));
                                        buttons[2][5].setForeground(new Color(192,192,192));
                                        buttons[2][6].setForeground(new Color(192,192,192));
                                        buttons[2][7].setForeground(new Color(192,192,192));
                                        buttons[2][8].setForeground(new Color(192,192,192));
                                        buttons[2][9].setForeground(new Color(192,192,192));
                                        buttons[2][10].setForeground(new Color(192,192,192));
                                        buttons[2][11].setForeground(new Color(192,192,192));
                                        buttons[0][12].setForeground(new Color(192,192,192));
                                        buttons[0][13].setForeground(new Color(192,192,192));
                                        buttons[0][14].setForeground(new Color(192,192,192));
                                        buttons[0][15].setForeground(new Color(192,192,192));
                                        buttons[0][16].setForeground(new Color(192,192,192));

                                        buttons[1][2].setForeground(new Color(192,192,192));
                                        buttons[1][3].setForeground(new Color(192,192,192));
                                        buttons[1][10].setForeground(new Color(192,192,192));
                                        buttons[1][11].setForeground(new Color(192,192,192));
                                        l12.setForeground(new Color(192,192,192));

                                        for(int i=0;i<9;i++){
                                            labels[i].setForeground(new Color(192,192,192));
                                        }for(int i=0;i<3;i++){
                                            for(int j=0;j<2;j++){
                                                ionB[i][j].setForeground(new Color(192,192,192));

                                            }
                                        }
                                        l16.setForeground(new Color(192,192,192));
                                    }break;
                                case ("Golden"):{
                                        f.getContentPane().setBackground(new Color(255,204,51));l.setForeground(Color.black);
                                        f2.getContentPane().setBackground(Color.black);l2.setForeground(new Color(255,204,51));
                                        f3.getContentPane().setBackground(new Color(255,204,51));l3.setForeground(Color.black);
                                        f4.getContentPane().setBackground(Color.black);l4.setForeground(new Color(255,204,51));
                                        f5.getContentPane().setBackground(Color.black);l5.setForeground(new Color(255,204,51));
                                        f11.getContentPane().setBackground(Color.black);l11.setForeground(new Color(255,204,51));
                                        f13.getContentPane().setBackground(Color.black);l13.setForeground(new Color(255,204,51));
                                        f14.getContentPane().setBackground(Color.black);l14.setForeground(new Color(255,204,51));
                                        //f6.getContentPane().setBackground(new Color(255,204,51));l6.setForeground(Color.black);
                                        //f.getContentPane().setBackground(new Color(255,204,51));l.setForeground(Color.black);}

                                        buttons[0][1].setForeground(new Color(255,204,51));
                                        buttons[2][2].setForeground(new Color(255,204,51));
                                        buttons[2][3].setForeground(new Color(255,204,51));
                                        buttons[2][4].setForeground(new Color(255,204,51));
                                        buttons[2][5].setForeground(new Color(255,204,51));
                                        buttons[2][6].setForeground(new Color(255,204,51));
                                        buttons[2][7].setForeground(new Color(255,204,51));
                                        buttons[2][8].setForeground(new Color(255,204,51));
                                        buttons[2][9].setForeground(new Color(255,204,51));
                                        buttons[2][10].setForeground(new Color(255,204,51));
                                        buttons[2][11].setForeground(new Color(255,204,51));
                                        buttons[0][12].setForeground(new Color(255,204,51));
                                        buttons[0][13].setForeground(new Color(255,204,51));
                                        buttons[0][14].setForeground(new Color(255,204,51));
                                        buttons[0][15].setForeground(new Color(255,204,51));
                                        buttons[0][16].setForeground(new Color(255,204,51));

                                        buttons[1][2].setForeground(new Color(255,204,51));
                                        buttons[1][3].setForeground(new Color(255,204,51));
                                        buttons[1][10].setForeground(new Color(255,204,51));
                                        buttons[1][11].setForeground(new Color(255,204,51));

                                        l12.setForeground(new Color(255,204,51));

                                        for(int i=0;i<9;i++){
                                            labels[i].setForeground(new Color(255,204,51));
                                        }

                                        for(int i=0;i<3;i++){
                                            for(int j=0;j<2;j++){
                                                ionB[i][j].setForeground(new Color(255,204,51));

                                            }
                                        }
                                        l16.setForeground(new Color(255,204,51));
                                    }break;
                                case ("Yellow"):{
                                        f.getContentPane().setBackground(Color.yellow);l.setForeground(Color.black);
                                        f2.getContentPane().setBackground(Color.black);l2.setForeground(Color.yellow);
                                        f3.getContentPane().setBackground(Color.yellow);l3.setForeground(Color.black);
                                        f4.getContentPane().setBackground(Color.black);l4.setForeground(Color.yellow);
                                        f5.getContentPane().setBackground(Color.black);l5.setForeground(Color.yellow);
                                        f11.getContentPane().setBackground(Color.black);l11.setForeground(Color.yellow);
                                        f13.getContentPane().setBackground(Color.black);l13.setForeground(Color.yellow);
                                        f14.getContentPane().setBackground(Color.black);l14.setForeground(Color.yellow);

                                        buttons[0][1].setForeground(Color.yellow);
                                        buttons[2][2].setForeground(Color.yellow);
                                        buttons[2][3].setForeground(Color.yellow);
                                        buttons[2][4].setForeground(Color.yellow);
                                        buttons[2][5].setForeground(Color.yellow);
                                        buttons[2][6].setForeground(Color.yellow);
                                        buttons[2][7].setForeground(Color.yellow);
                                        buttons[2][8].setForeground(Color.yellow);
                                        buttons[2][9].setForeground(Color.yellow);
                                        buttons[2][10].setForeground(Color.yellow);
                                        buttons[2][11].setForeground(Color.yellow);
                                        buttons[0][12].setForeground(Color.yellow);
                                        buttons[0][13].setForeground(Color.yellow);
                                        buttons[0][14].setForeground(Color.yellow);
                                        buttons[0][15].setForeground(Color.yellow);
                                        buttons[0][16].setForeground(Color.yellow);
                                        //f.getContentPane().setBackground(Color.yellow);l.setForeground(Color.black);
                                        buttons[1][2].setForeground(Color.yellow);
                                        buttons[1][3].setForeground(Color.yellow);
                                        buttons[1][10].setForeground(Color.yellow);
                                        buttons[1][11].setForeground(Color.yellow);
                                        l12.setForeground(Color.yellow);

                                        for(int i=0;i<9;i++){
                                            labels[i].setForeground(Color.yellow);
                                        }
                                        for(int i=0;i<3;i++){
                                            for(int j=0;j<2;j++){
                                                ionB[i][j].setForeground(Color.yellow);

                                            }
                                        }
                                        l16.setForeground(Color.yellow);
                                    }break;
                                case ("Gray"):{//f.getContentPane().setBackground(new Color(128,128,128));l.setForeground(Color.black);
                                        f.getContentPane().setBackground(new Color(128,128,128));l.setForeground(Color.black);
                                        f2.getContentPane().setBackground(Color.black);l2.setForeground(new Color(128,128,128));
                                        f3.getContentPane().setBackground(new Color(128,128,128));l3.setForeground(Color.black);
                                        f4.getContentPane().setBackground(Color.black);l4.setForeground(new Color(128,128,128));
                                        f5.getContentPane().setBackground(Color.black);l5.setForeground(new Color(128,128,128));
                                        f11.getContentPane().setBackground(Color.black);l11.setForeground(new Color(128,128,128));
                                        f13.getContentPane().setBackground(Color.black);l13.setForeground(new Color(128,128,128));
                                        f14.getContentPane().setBackground(Color.black);l14.setForeground(new Color(128,128,128));

                                        buttons[0][1].setForeground(new Color(128,128,128));
                                        buttons[2][2].setForeground(new Color(128,128,128));
                                        buttons[2][3].setForeground(new Color(128,128,128));
                                        buttons[2][4].setForeground(new Color(128,128,128));
                                        buttons[2][5].setForeground(new Color(128,128,128));
                                        buttons[2][6].setForeground(new Color(128,128,128));
                                        buttons[2][7].setForeground(new Color(128,128,128));
                                        buttons[2][8].setForeground(new Color(128,128,128));
                                        buttons[2][9].setForeground(new Color(128,128,128));
                                        buttons[2][10].setForeground(new Color(128,128,128));
                                        buttons[2][11].setForeground(new Color(128,128,128));
                                        buttons[0][12].setForeground(new Color(128,128,128));
                                        buttons[0][13].setForeground(new Color(128,128,128));
                                        buttons[0][14].setForeground(new Color(128,128,128));
                                        buttons[0][15].setForeground(new Color(128,128,128));
                                        buttons[0][16].setForeground(new Color(128,128,128));

                                        buttons[1][2].setForeground(new Color(128,128,128));
                                        buttons[1][3].setForeground(new Color(128,128,128));
                                        buttons[1][10].setForeground(new Color(128,128,128));
                                        buttons[1][11].setForeground(new Color(128,128,128));

                                        l12.setForeground(new Color(128,128,128));

                                        for(int i=0;i<9;i++){
                                            labels[i].setForeground(new Color(128,128,128));
                                        }
                                        for(int i=0;i<3;i++){
                                            for(int j=0;j<2;j++){
                                                ionB[i][j].setForeground(new Color(128,128,128));

                                            }
                                        }
                                        l16.setForeground(new Color(128,128,128));

                                    }break;
                                case ("Black"):{f.getContentPane().setBackground(Color.black);l.setForeground(Color.white);
                                        f2.getContentPane().setBackground(Color.white);l2.setForeground(Color.black);
                                        f3.getContentPane().setBackground(Color.black);l3.setForeground(Color.white);
                                        f4.getContentPane().setBackground(Color.white);l4.setForeground(Color.black);
                                        f5.getContentPane().setBackground(Color.white);l5.setForeground(Color.black);
                                        f11.getContentPane().setBackground(Color.white);l11.setForeground(Color.black);
                                        f13.getContentPane().setBackground(Color.white);l13.setForeground(Color.black);
                                        f14.getContentPane().setBackground(Color.white);l14.setForeground(Color.black);

                                        buttons[0][1].setForeground(Color.white);
                                        buttons[2][2].setForeground(Color.white);
                                        buttons[2][3].setForeground(Color.white);
                                        buttons[2][4].setForeground(Color.white);
                                        buttons[2][5].setForeground(Color.white);
                                        buttons[2][6].setForeground(Color.white);
                                        buttons[2][7].setForeground(Color.white);
                                        buttons[2][8].setForeground(Color.white);
                                        buttons[2][9].setForeground(Color.white);
                                        buttons[2][10].setForeground(Color.white);
                                        buttons[2][11].setForeground(Color.white);
                                        buttons[0][12].setForeground(Color.white);
                                        buttons[0][13].setForeground(Color.white);
                                        buttons[0][14].setForeground(Color.white);
                                        buttons[0][15].setForeground(Color.white);
                                        buttons[0][16].setForeground(Color.white);

                                        buttons[1][2].setForeground(Color.white);
                                        buttons[1][3].setForeground(Color.white);
                                        buttons[1][10].setForeground(Color.white);
                                        buttons[1][11].setForeground(Color.white);
                                        l12.setForeground(Color.white);
                                        for(int i=0;i<9;i++){
                                            labels[i].setForeground(Color.white);
                                        }
                                        for(int i=0;i<3;i++){
                                            for(int j=0;j<2;j++){
                                                ionB[i][j].setForeground(Color.white);

                                            }
                                        }
                                        l16.setForeground(Color.white);
                                    }break;
                                case ("Slate Gray"):{//f.getContentPane().setBackground(new Color(112,128,144));l.setForeground(Color.black);
                                        f.getContentPane().setBackground(new Color(112,128,144));l.setForeground(Color.black);
                                        f2.getContentPane().setBackground(Color.black);l2.setForeground(new Color(112,128,144));
                                        f3.getContentPane().setBackground(new Color(112,128,144));l3.setForeground(Color.black);
                                        f4.getContentPane().setBackground(Color.black);l4.setForeground(new Color(112,128,144));
                                        f5.getContentPane().setBackground(Color.black);l5.setForeground(new Color(112,128,144));
                                        f11.getContentPane().setBackground(Color.black);l11.setForeground(new Color(112,128,144));
                                        f13.getContentPane().setBackground(Color.black);l13.setForeground(new Color(112,128,144));
                                        f14.getContentPane().setBackground(Color.black);l14.setForeground(new Color(112,128,144));

                                        buttons[0][1].setForeground(new Color(112,128,144));
                                        buttons[2][2].setForeground(new Color(112,128,144));
                                        buttons[2][3].setForeground(new Color(112,128,144));
                                        buttons[2][4].setForeground(new Color(112,128,144));
                                        buttons[2][5].setForeground(new Color(112,128,144));
                                        buttons[2][6].setForeground(new Color(112,128,144));
                                        buttons[2][7].setForeground(new Color(112,128,144));
                                        buttons[2][8].setForeground(new Color(112,128,144));
                                        buttons[2][9].setForeground(new Color(112,128,144));
                                        buttons[2][10].setForeground(new Color(112,128,144));
                                        buttons[2][11].setForeground(new Color(112,128,144));
                                        buttons[0][12].setForeground(new Color(112,128,144));
                                        buttons[0][13].setForeground(new Color(112,128,144));
                                        buttons[0][14].setForeground(new Color(112,128,144));
                                        buttons[0][15].setForeground(new Color(112,128,144));
                                        buttons[0][16].setForeground(new Color(112,128,144));

                                        buttons[1][2].setForeground(new Color(112,128,144));
                                        buttons[1][3].setForeground(new Color(112,128,144));
                                        buttons[1][10].setForeground(new Color(112,128,144));
                                        buttons[1][11].setForeground(new Color(112,128,144));
                                        l12.setForeground(new Color(112,128,144));

                                        for(int i=0;i<9;i++){
                                            labels[i].setForeground(new Color(112,128,144));
                                        }

                                        for(int i=0;i<3;i++){
                                            for(int j=0;j<2;j++){
                                                ionB[i][j].setForeground(new Color(112,128,144));

                                            }
                                        }
                                        l16.setForeground(new Color(112,128,144));
                                    }break;
                                case ("Colourless"):{//f.getContentPane().setBackground(Color.white);l.setForeground(Color.black);
                                        f.getContentPane().setBackground(Color.white);l.setForeground(Color.black);
                                        f2.getContentPane().setBackground(Color.black);l2.setForeground(Color.white);
                                        f3.getContentPane().setBackground(Color.white);l3.setForeground(Color.black);
                                        f4.getContentPane().setBackground(Color.black);l4.setForeground(Color.white);
                                        f5.getContentPane().setBackground(Color.black);l5.setForeground(Color.white);  
                                        f11.getContentPane().setBackground(Color.black);l11.setForeground(Color.white);
                                        f13.getContentPane().setBackground(Color.black);l13.setForeground(Color.white);
                                        f14.getContentPane().setBackground(Color.black);l14.setForeground(Color.white);

                                        buttons[0][1].setForeground(Color.white);
                                        buttons[2][2].setForeground(Color.white);
                                        buttons[2][3].setForeground(Color.white);
                                        buttons[2][4].setForeground(Color.white);
                                        buttons[2][5].setForeground(Color.white);
                                        buttons[2][6].setForeground(Color.white);
                                        buttons[2][7].setForeground(Color.white);
                                        buttons[2][8].setForeground(Color.white);
                                        buttons[2][9].setForeground(Color.white);
                                        buttons[2][10].setForeground(Color.white);
                                        buttons[2][11].setForeground(Color.white);
                                        buttons[0][12].setForeground(Color.white);
                                        buttons[0][13].setForeground(Color.white);
                                        buttons[0][14].setForeground(Color.white);
                                        buttons[0][15].setForeground(Color.white);
                                        buttons[0][16].setForeground(Color.white);

                                        buttons[1][2].setForeground(Color.white);
                                        buttons[1][3].setForeground(Color.white);
                                        buttons[1][10].setForeground(Color.white);
                                        buttons[1][11].setForeground(Color.white);
                                        l12.setForeground(Color.white);
                                        for(int i=0;i<9;i++){
                                            labels[i].setForeground(Color.white);
                                        }
                                        for(int i=0;i<3;i++){
                                            for(int j=0;j<2;j++){
                                                ionB[i][j].setForeground(Color.white);

                                            }
                                        }
                                        l16.setForeground(Color.white);
                                    }break;
                                case ("Copper"):{//f.getContentPane().setBackground(new Color(184,115,51));l.setForeground(Color.white);
                                        f.getContentPane().setBackground(new Color(184,115,51));l.setForeground(Color.black);
                                        f2.getContentPane().setBackground(Color.black);l2.setForeground(new Color(184,115,51));
                                        f3.getContentPane().setBackground(new Color(184,115,51));l3.setForeground(Color.black);
                                        f4.getContentPane().setBackground(Color.black);l4.setForeground(new Color(184,115,51));
                                        f5.getContentPane().setBackground(Color.black);l5.setForeground(new Color(184,115,51));
                                        f11.getContentPane().setBackground(Color.black);l11.setForeground(new Color(184,115,51));
                                        f13.getContentPane().setBackground(Color.black);l13.setForeground(new Color(184,115,51));
                                        f14.getContentPane().setBackground(Color.black);l14.setForeground(new Color(184,115,51));

                                        buttons[0][1].setForeground(new Color(184,115,51));
                                        buttons[2][2].setForeground(new Color(184,115,51));
                                        buttons[2][3].setForeground(new Color(184,115,51));
                                        buttons[2][4].setForeground(new Color(184,115,51));
                                        buttons[2][5].setForeground(new Color(184,115,51));
                                        buttons[2][6].setForeground(new Color(184,115,51));
                                        buttons[2][7].setForeground(new Color(184,115,51));
                                        buttons[2][8].setForeground(new Color(184,115,51));
                                        buttons[2][9].setForeground(new Color(184,115,51));
                                        buttons[2][10].setForeground(new Color(184,115,51));
                                        buttons[2][11].setForeground(new Color(184,115,51));
                                        buttons[0][12].setForeground(new Color(184,115,51));
                                        buttons[0][13].setForeground(new Color(184,115,51));
                                        buttons[0][14].setForeground(new Color(184,115,51));
                                        buttons[0][15].setForeground(new Color(184,115,51));
                                        buttons[0][16].setForeground(new Color(184,115,51));

                                        buttons[1][2].setForeground(new Color(184,115,51));
                                        buttons[1][3].setForeground(new Color(184,115,51));
                                        buttons[1][10].setForeground(new Color(184,115,51));
                                        buttons[1][11].setForeground(new Color(184,115,51));
                                        l12.setForeground(new Color(184,115,51));

                                        for(int i=0;i<9;i++){
                                            labels[i].setForeground(new Color(184,115,51));
                                        }
                                        for(int i=0;i<3;i++){
                                            for(int j=0;j<2;j++){
                                                ionB[i][j].setForeground(new Color(184,115,51));

                                            }
                                        }
                                        l16.setForeground(new Color(184,115,51));
                                    }break;
                                case ("Red"):{//f.getContentPane().setBackground(Color.red);l.setForeground(Color.black);
                                        f.getContentPane().setBackground(Color.red);l.setForeground(Color.black);
                                        f2.getContentPane().setBackground(Color.black);l2.setForeground(Color.red);
                                        f3.getContentPane().setBackground(Color.red);l3.setForeground(Color.black);
                                        f4.getContentPane().setBackground(Color.black);l4.setForeground(Color.red);
                                        f5.getContentPane().setBackground(Color.black);l5.setForeground(Color.red);
                                        f11.getContentPane().setBackground(Color.black);l11.setForeground(Color.red);
                                        f13.getContentPane().setBackground(Color.black);l13.setForeground(Color.red);
                                        f14.getContentPane().setBackground(Color.black);l14.setForeground(Color.red);

                                        buttons[0][1].setForeground(Color.red);
                                        buttons[2][2].setForeground(Color.red);
                                        buttons[2][3].setForeground(Color.red);
                                        buttons[2][4].setForeground(Color.red);
                                        buttons[2][5].setForeground(Color.red);
                                        buttons[2][6].setForeground(Color.red);
                                        buttons[2][7].setForeground(Color.red);
                                        buttons[2][8].setForeground(Color.red);
                                        buttons[2][9].setForeground(Color.red);
                                        buttons[2][10].setForeground(Color.red);
                                        buttons[2][11].setForeground(Color.red);
                                        buttons[0][12].setForeground(Color.red);
                                        buttons[0][13].setForeground(Color.red);
                                        buttons[0][14].setForeground(Color.red);
                                        buttons[0][15].setForeground(Color.red);
                                        buttons[0][16].setForeground(Color.red);

                                        buttons[1][2].setForeground(Color.red);
                                        buttons[1][3].setForeground(Color.red);
                                        buttons[1][10].setForeground(Color.red);
                                        buttons[1][11].setForeground(Color.red);
                                        l12.setForeground(Color.red);

                                        for(int i=0;i<9;i++){
                                            labels[i].setForeground(Color.red);
                                        }
                                        for(int i=0;i<3;i++){
                                            for(int j=0;j<2;j++){
                                                ionB[i][j].setForeground(Color.red);

                                            }
                                        }
                                        l16.setForeground(Color.red);
                                    }break;
                                case ("Platinum"):{//f.getContentPane().setBackground(new Color(184,115,51));l.setForeground(Color.white);
                                        f.getContentPane().setBackground(new Color(229,228,226));l.setForeground(Color.black);
                                        f2.getContentPane().setBackground(Color.black);l2.setForeground(new Color(229,228,226));
                                        f3.getContentPane().setBackground(new Color(229,228,226));l3.setForeground(Color.black);
                                        f4.getContentPane().setBackground(Color.black);l4.setForeground(new Color(229,228,226));
                                        f5.getContentPane().setBackground(Color.black);l5.setForeground(new Color(229,228,226));
                                        f11.getContentPane().setBackground(Color.black);l11.setForeground(new Color(229,228,226));
                                        f13.getContentPane().setBackground(Color.black);l13.setForeground(new Color(229,228,226));
                                        f14.getContentPane().setBackground(Color.black);l14.setForeground(new Color(229,228,226));

                                        buttons[0][1].setForeground(new Color(229,228,226));
                                        buttons[2][2].setForeground(new Color(229,228,226));
                                        buttons[2][3].setForeground(new Color(229,228,226));
                                        buttons[2][4].setForeground(new Color(229,228,226));
                                        buttons[2][5].setForeground(new Color(229,228,226));
                                        buttons[2][6].setForeground(new Color(229,228,226));
                                        buttons[2][7].setForeground(new Color(229,228,226));
                                        buttons[2][8].setForeground(new Color(229,228,226));
                                        buttons[2][9].setForeground(new Color(229,228,226));
                                        buttons[2][10].setForeground(new Color(229,228,226));
                                        buttons[2][11].setForeground(new Color(229,228,226));
                                        buttons[0][12].setForeground(new Color(229,228,226));
                                        buttons[0][13].setForeground(new Color(229,228,226));
                                        buttons[0][14].setForeground(new Color(229,228,226));
                                        buttons[0][15].setForeground(new Color(229,228,226));
                                        buttons[0][16].setForeground(new Color(229,228,226));

                                        buttons[1][2].setForeground(new Color(229,228,226));
                                        buttons[1][3].setForeground(new Color(229,228,226));
                                        buttons[1][10].setForeground(new Color(229,228,226));
                                        buttons[1][11].setForeground(new Color(229,228,226));
                                        l12.setForeground(new Color(229,228,226));
                                        for(int i=0;i<9;i++){
                                            labels[i].setForeground(new Color(229,228,226));
                                        }
                                        for(int i=0;i<3;i++){
                                            for(int j=0;j<2;j++){
                                                ionB[i][j].setForeground(new Color(229,228,226));

                                            }
                                        }
                                        l16.setForeground(new Color(229,228,226));
                                    }break;
                            }
                            switch(Ano+1){
                                case 1:rad=53;break;
                                case 2:rad=31;break;
                                case 3:rad=167;break;
                                case 4:rad=112;break;
                                case 5:rad=87;break;
                                case 6:rad=67;break;
                                case 7:rad=56;break;
                                case 8:rad=48;break;
                                case 9:rad=42;break;
                                case 10:rad=38;break;

                                case 11:rad=190;break;
                                case 12:rad=145;break;
                                case 13:rad=118;break;
                                case 14:rad=111;break;
                                case 15:rad=98;break;
                                case 16:rad=88;break;
                                case 17:rad=79;break;
                                case 18:rad=71;break;
                                case 19:rad=243;break;
                                case 20:rad=194;break;

                                case 21:rad=184;break;
                                case 22:rad=176;break;
                                case 23:rad=171;break;
                                case 24:rad=166;break;
                                case 25:rad=161;break;
                                case 26:rad=156;break;
                                case 27:rad=152;break;
                                case 28:rad=149;break;
                                case 29:rad=145;break;
                                case 30:rad=142;break;

                                case 31:rad=136;break;
                                case 32:rad=125;break;
                                case 33:rad=114;break;
                                case 34:rad=103;break;
                                case 35:rad=88;break;
                                case 36:rad=265;break;
                                case 37:rad=219;break;
                                case 38:rad=212;break;
                                case 39:rad=206;break;
                                case 40:rad=198;break;

                                case 41:rad=198;break;
                                case 42:rad=183;break;
                                case 43:rad=178;break;
                                case 44:rad=173;break;
                                case 45:rad=169;break;
                                case 46:rad=165;break;
                                case 47:rad=169;break;
                                case 48:rad=161;break;
                                case 49:rad=156;break;
                                case 50:rad=145;break;

                                case 51:rad=133;break;
                                case 52:rad=123;break;
                                case 53:rad=115;break;
                                case 54:rad=108;break;
                                case 55:rad=298;break;
                                case 56:rad=253;break;
                                case 57:rad=195;break;
                                case 58:rad=185;break;
                                case 59:rad=247;break;
                                case 60:rad=206;break;

                                case 61:rad=205;break;
                                case 62:rad=238;break;
                                case 63:rad=231;break;
                                case 64:rad=233;break;
                                case 65:rad=225;break;
                                case 66:rad=228;break;
                                case 67:rad=226;break;
                                case 68:rad=226;break;
                                case 69:rad=222;break;
                                case 70:rad=222;break;

                                case 71:rad=217;break;
                                case 72:rad=208;break;
                                case 73:rad=200;break;
                                case 74:rad=193;break;
                                case 75:rad=188;break;
                                case 76:rad=185;break;
                                case 77:rad=180;break;
                                case 78:rad=177;break;
                                case 79:rad=156;break;
                                case 80:rad=154;break;

                                case 81:rad=156;break;
                                case 82:rad=154;break;
                                case 83:rad=143;break;
                                case 84:rad=135;break;
                                case 85:rad=127;break;
                                case 86:rad=120;break;
                                    //case 87:rad=169;break;
                                    //case 88:rad=161;break;
                                case 89:rad=195;break;
                                case 90:rad=180;break;

                                case 91:rad=180;break;
                                case 92:rad=180;break;
                                case 93:rad=175;break;
                                case 94:rad=175;break;
                                case 95:rad=175;break;

                                default:rad=7200;

                            }
                            switch(Ano+1){
                                case 1:d=0.0899;break;
                                case 2:d=0.1785;break;
                                case 3:d=0.5350;break;
                                case 4:d=1.8480;break;
                                case 5:d=2.4600;break;
                                case 6:d=2.2600;break;
                                case 7:d=1.2510;break;
                                case 8:d=1.4290;break;
                                case 9:d=1.6960;break;
                                case 10:d=0.9000;break;

                                case 11:d=0.9680;break;
                                case 12:d=1.7380;break;
                                case 13:d=2.7000;break;
                                case 14:d=2.3300;break;
                                case 15:d=1.8230;break;
                                case 16:d=1.9600;break;
                                case 17:d=3.2140;break;
                                case 18:d=1.7840;break;
                                case 19:d=0.8560;break;
                                case 20:d=1.5500;break;

                                case 21:d=2.9850;break;
                                case 22:d=4.5070;break;
                                case 23:d=6.1100;break;
                                case 24:d=7.1900;break;
                                case 25:d=7.4700;break;
                                case 26:d=7.8740;break;
                                case 27:d=8.9000;break;
                                case 28:d=8.9080;break;
                                case 29:d=8.9600;break;
                                case 30:d=7.1400;break;

                                case 31:d=5.9040;break;
                                case 32:d=5.3230;break;
                                case 33:d=5.7270;break;
                                case 34:d=4.8190;break;
                                case 35:d=3.1200;break;
                                case 36:d=3.7500;break;
                                case 37:d=1.5320;break;
                                case 38:d=2.6300;break;
                                case 39:d=4.4720;break;
                                case 40:d=6.5110;break;

                                case 41:d=8.5700;break;
                                case 42:d=10.28;break;
                                case 43:d=11.5000;break;
                                case 44:d=12.3700;break;
                                case 45:d=12.4500;break;
                                case 46:d=12.0230;break;
                                case 47:d=10.4900;break;
                                case 48:d=8.6500;break;
                                case 49:d=7.31;break;
                                case 50:d=7.31;break;

                                case 51:d=6.6970;break;
                                case 52:d=6.2400;break;
                                case 53:d=4.9400;break;
                                case 54:d=5.9000;break;
                                case 55:d=1.8790;break;
                                case 56:d=3.5100;break;
                                case 57:d=6.1460;break;
                                case 58:d=6.6890;break;
                                case 59:d=6.6400;break;
                                case 60:d=7.0100;break;

                                case 61:d=7.2640;break;
                                case 62:d=7.3530;break;
                                case 63:d=7.3530;break;
                                case 64:d=5.2440;break;
                                case 65:d=7.9010;break;
                                case 66:d=8.2190;break;
                                case 67:d=8.5510;break;
                                case 68:d=8.7950;break;
                                case 69:d=9.0660;break;
                                case 70:d=9.3200;break;

                                case 71:d=6.5700;break;
                                case 72:d=9.8410;break;
                                case 73:d=13.3100;break;
                                case 74:d=16.6500;break;
                                case 75:d=19.2500;break;
                                case 76:d=21.0200;break;
                                case 77:d=22.5900;break;
                                case 78:d=22.5600;break;
                                case 79:d=19.3000;break;
                                case 80:d=13.5340;break;

                                case 81:d=13.5340;break;
                                case 82:d=11.8500;break;
                                case 83:d=11.3400;break;
                                case 84:d=9.7800;break;
                                case 85:d=9.1960;break;
                                case 86:d=9.1960;break;
                                    //case 87:d=1.2510;break;
                                case 88:d=5.0000;break;
                                case 89:d=10.0700;break;
                                case 90:d=11.7240;break;

                                case 91:d=15.3700;break;
                                case 92:d=19.0500;break;
                                case 93:d=20.4500;break;
                                case 94:d=19.8160;break;
                                case 95:d=13.6700;break;
                                case 96:d=13.5100;break;
                                case 97:d=14.7800;break;
                                case 98:d=15.1000;break;
                                default:d=72.0000;
                            }

                            switch(originalElement){
                                case ("Br"):
                                case ("Hg"):
                                case ("Fr"):
                                case ("Cs"):
                                case ("Ga"):
                                case ("Rb"):{
                                        state='L';
                                    }break;
                                case ("H"):
                                case ("He"):
                                case ("N"):
                                case ("O"):
                                case ("F"):
                                case ("Ne"):
                                case ("Cl"):
                                case ("Ar"):
                                case ("Kr"):
                                case ("Xe"):
                                    //case ("Hg"):
                                case ("Rn"):state='G';
                                    break;
                                default:state='S';

                            }
                            switch(Ano+1){
                                case 83:discoverer="Claude François Geoffroy";break;
                                case 15:discoverer="Hennig Brandt";break;
                                case 27:discoverer="George Brandt";break;
                                case 78:discoverer="Don Antonio de Ulloa";break;
                                case 28:discoverer="Baron Axel Fredrik Cronstedt";break;
                                case 1:discoverer="Henry Cavendish";break;
                                case 12:discoverer="Joseph Black";break;
                                case 7:discoverer="Rutheford";break;
                                case 8:discoverer="Joseph Priestly";break;
                                case 17:discoverer="Carl Wilhelm Scheele";break;
                                case 25:discoverer="Johan Gottlieb Gahn";break;
                                case 24:discoverer="Nicholas Louis Vauquelin";break;
                                case 42:discoverer="Peter J. Hjelm";break;
                                case 52:discoverer="Baron Franz Joseph Müller von Reichenstein in 1782";break;
                                case 74:discoverer="José and Fausto Elhuijar";break;
                                case 92:discoverer="Martin Heinrich Klaproth";break;
                                case 40:discoverer="Martin Heinrich Klaproth";break;
                                case 38:discoverer="Adair Crowford";break;
                                case 22:discoverer="William Gregor";break;
                                case 39:discoverer="Johan Gadolin";break;
                                case 4:discoverer="Nicholas Louis Vauquelin";break;
                                case 41:discoverer="Charles Hachett";break;
                                case 23:discoverer="Andrés Manuel del Río";break;
                                case 73:discoverer="Anders Ekberg";break;
                                case 58:discoverer="Jöns Jakob Berzelius";break;
                                case 77:discoverer="Smithson Tennant";break;
                                case 76:discoverer="Smithson Tennant";break;
                                case 46:discoverer="William Hyde Wollaston";break;
                                case 45:discoverer="William Hyde Wollaston";break;
                                case 11:discoverer="Sir Humphrey Davy";break;
                                case 19:discoverer="Sir Humphrey Davy";break;
                                case 20:discoverer="Sir Humphrey Davy";break;
                                case 56:discoverer="Sir Humphrey Davy";break;
                                case 5:discoverer="Sir Humphrey Davy";break;
                                case 44:discoverer="Jędrzej Śniadecki ";break;
                                case 53:discoverer="Bernard Courtois ";break;
                                case 48:discoverer="Friedrich Strohmeyer";break;
                                case 3:discoverer="Johan August Arfvedson";break;
                                case 34:discoverer="Jöns Jakob Berzelius";break;
                                case 14:discoverer="Jöns Jakob Berzelius";break;
                                case 13:discoverer="Hans Christian Ørsted";break;
                                case 35:discoverer="Antoine J. Balard";break;
                                case 90:discoverer="Jöns Jakob Berzelius";break;
                                case 57:discoverer="Carl Gustav Mosander";break;
                                case 68:discoverer="Carl Gustav Mosander";break;
                                case 65:discoverer="Carl Gustav Mosander";break;
                                case 55:discoverer="Robert Bunsen";break;
                                case 37:discoverer="Robert Bunsen";break;
                                case 81:discoverer="William Crookes";break;
                                case 49:discoverer="Ferdinand Reich";break;
                                case 2:discoverer="Pierre Jansenn";break;
                                case 31:discoverer="Paul Émile Lecoq de Boisbaudran";break;
                                case 21:discoverer="Lars Fredic Nilson";break;
                                case 69:discoverer="Per Teodor Cleve";break;
                                case 64:discoverer="Jean Charles Galissard de Marignac";break;
                                case 59:discoverer="Baron Carl Auer von Welsbach ";break;
                                case 60:discoverer="Baron Carl Auer von Welsbach ";break;
                                case 66:discoverer="Paul Émile Lecoq de Boisbaudran";break;
                                case 9:discoverer="Henry Moissan ";break;
                                case 32:discoverer="Clemens A. Winkler";break;
                                case 18:discoverer="John William Strutt";break;
                                case 36:discoverer="Sir William Ramsay and Morris Travers";break;
                                case 10:discoverer="Sir William Ramsay and Morris Travers";break;
                                case 88:discoverer="Marie Curie";break;
                                case 84:discoverer="Marie Curie";break;
                                case 54:discoverer="Sir William Ramsay and Morris Travers";break;
                                case 89:discoverer="André-Louis Debierne";break;
                                case 86:discoverer="Friederich Ernst Dorn";break;
                                case 63:discoverer="Eugène-Antole Demarçay";break;
                                case 71:discoverer="Georges Urbain";break;
                                case 91:discoverer="Otto Hahn";break;
                                case 72:discoverer="Dirk Coster and Georg von Hevesey";break;
                                case 75:discoverer="Walter Noddack";break;

                                case 43:discoverer="Carlo Perrier and Emilio Segrè";break;
                                case 87:discoverer="Marguerite Perey";break;
                                case 85:discoverer="Dale R.";break;
                                case 93:discoverer="Edwin M.";break;
                                case 94:discoverer="Glenn T. Seaborg";break;
                                case 95:discoverer="Glenn T. Seaborg";break;
                                case 96:discoverer="Glenn T. Seaborg";break;
                                case 61:discoverer="Jacob A. Marinsky";break;
                                case 97:discoverer="Stanley G.";break;
                                case 98:discoverer="Stanley G.";break;
                                case 99:discoverer="Stanley G.";break;
                                case 100:discoverer="Stanley G.";break;
                                case 101:discoverer="Stanley G.";break;
                                case 102:discoverer="Albert Ghiorso";break;
                                case 103:discoverer="Albert Ghiorso";break;
                                case 104:discoverer="Albert Ghiorso";break;
                                case 105:discoverer="Albert Ghiorso";break;
                                case 106:discoverer="Albert Ghiorso";break;
                                case 107:discoverer="Peter Armbruster";break;
                                case 108:discoverer="Peter Armbruster";break;
                                case 109:discoverer="Peter Armbruster";break;
                                case 110:discoverer="Jorge Rigo;";break;
                                case 111:discoverer="Peter Armbruster";break;
                                case 114:discoverer="Albert Ghiorso";break;
                                case 115:discoverer="Joint Institute for Nuclear Research";break;
                                case 116:discoverer="Joint Institute for Nuclear Research";break;
                                case 117:discoverer="Yuri Oganessian";break;
                                case 118:discoverer="Yuri Oganessian";break;
                                case 112:discoverer="Sigurd Hofmann";break;
                                case 113:discoverer="RIKEN";break;
                                default:{discoverer="by ancient people";yr=0;}

                            }
                            switch(Ano+1){
                                case 52:break;
                                case 83:yr=1753;break;
                                case 15:yr=1669;break;
                                case 27:yr=1735;break;
                                case 78:yr=1735;break;
                                case 28:yr=1751;break;
                                case 12:yr=1755;break;
                                case 1:yr=1766;break;
                                case 7:yr=1772;break;
                                case 8:yr=1774;break;
                                case 17:yr=1774;break;
                                case 25:yr=1774;break;
                                case 24:yr=1780;break;
                                case 42:yr=1781;break;

                                case 74:yr=1783;break;
                                case 92:yr=1789;break;
                                case 40:yr=1789;break;
                                case 38:yr=1790;break;
                                case 22:yr=1791;break;
                                case 39:yr=1794;break;
                                case 4:yr=1797;break;
                                case 41:yr=1801;break;
                                case 23:yr=1801;break;
                                case 73:yr=1802;break;
                                case 58:yr=1803;break;
                                case 77:yr=1803;break;
                                case 76:yr=1803;break;
                                case 46:yr=1803;break;
                                case 45:yr=1803;break;
                                case 11:yr=1807;break;
                                case 19:yr=1807;break;
                                case 20:yr=1808;break;
                                case 56:yr=1808;break;
                                case 5:yr=1808;break;
                                case 44:yr=1808;break;
                                case 53:yr=1811;break;
                                case 48:yr=1817;break;
                                case 3:yr=1817;break;
                                case 14:yr=1824;break;
                                case 13:yr=1825;break;
                                case 35:yr=1826;break;
                                case 90:yr=1829;break;
                                case 57:yr=1839;break;
                                case 68:yr=1842;break;
                                case 65:yr=1843;break;
                                case 55:yr=1860;break;
                                case 37:yr=1861;break;
                                case 81:yr=1861;break;
                                case 49:yr=1863;break;
                                case 2:yr=1868;break;
                                case 31:yr=1875;break;
                                case 67:yr=1878;break;
                                case 70:yr=1878;break;
                                case 62:yr=1879;break;
                                case 21:yr=1879;break;
                                case 69:yr=1879;break;
                                case 64:yr=1880;break;
                                case 59:yr=1885;break;
                                case 60:yr=1885;break;
                                case 66:yr=1886;break;
                                case 9:yr=1886;break;
                                case 32:yr=1886;break;
                                case 18:yr=1894;break;
                                case 36:yr=1898;break;
                                case 10:yr=1898;break;
                                case 88:yr=1898;break;
                                case 84:yr=1898;break;
                                case 54:yr=1898;break;
                                case 89:yr=1899;break;
                                case 86:yr=1900;break;
                                case 63:yr=1901;break;
                                case 71:yr=1907;break;
                                case 91:yr=1913;break;
                                case 72:yr=1923;break;
                                case 75:yr=1925;break;

                                case 43:yr=1937;break;
                                case 87:yr=1939;break;
                                case 85:yr=1940;break;
                                case 93:yr=1940;break;
                                case 94:yr=1940;break;
                                case 95:yr=1944;break;
                                case 96:yr=1944;break;
                                case 61:yr=1945;break;
                                case 97:yr=1949;break;
                                case 98:yr=1950;break;
                                case 99:yr=1952;break;
                                case 100:yr=1952;break;
                                case 101:yr=1955;break;
                                case 102:yr=1958;break;
                                case 103:yr=1961;break;
                                case 104:yr=1964;break;
                                case 105:yr=1967;break;
                                case 106:yr=1974;break;
                                case 107:yr=1981;break;
                                case 108:yr=1982;break;
                                case 109:yr=1982;break;
                                case 110:yr=1994;break;
                                case 111:yr=1998;break;
                                case 112:yr=2000;break;

                                case 113:yr=2016;break;
                                case 114:yr=2011;break;
                                case 115:yr=2003;break;
                                case 116:yr=2000;break;
                                case 117:yr=2010;break;
                                case 118:yr=2016;break;

                            }
                            switch(originalElement){
                                case ("H"):ions="SO4,NO3,CO3,OH,Cl2,PO4";break;
                                case ("Li"):ions="N,CO3,O2,Cl2,Br2,I2";break;
                                case ("Be"):ions="Cl2,F2,OH,SO4,I2,O2";break;
                                case ("B"):ions="H2,Na,O2,Re,C,N";break;
                                case ("C"):ions="H2,O2,Si,S,Cl,V";break;
                                case ("N"):ions="H2,O2,Li,Ca,V,Cr";break;
                                case ("O"):ions="H2,Li,C,N,Na,Mg";break;
                                case ("F"):ions="Ca,Na,H2,U,Sn,Be";break;

                                case ("Na"):ions="SO4,NO3,CO3,O2,Cl2,OH";break;
                                case ("Mg"):ions="SO4,NO3,CO3,O2,Cl2,OH";break;
                                case ("Al"):ions="SO4,NO3,CO3,O2,Cl2,OH";break;
                                case ("Si"):ions="O2,F2,Cl2,I2,Br2,C";break;
                                case ("P"):ions="O2,Na,Ca,H2,Ti,Y";break;
                                case ("S"):ions="O2,C,Ni,OH,Mn,H2";break;
                                case ("Cl"):ions="H2,O2,Li,Be,C,Na";break;

                                case ("K"):ions="SO4,NO3,CO3,Cl2,I2,Br2";break;
                                case ("Ca"):ions="SO4,NO3,CO3,O,Cl,PO4";break;
                                case ("Sc"):ions="O2,Cl2,OH,NO3,F2,S";break;
                                case ("Ti"):ions="O2,Cl2,H2,P,F2,S";break;
                                case ("V"):ions="O2,CL2,N,SO4,C,NO3";break;
                                case ("Cr"):ions="O2,OH,F,SO4,N,Cl2";break;
                                case ("Mn"):ions="O2,SO4,Cl2,S,Te,F2";break;
                                case ("Fe"):ions="Cl2,SO4,NO3,CO3,O2,OH";break;
                                case ("Co"):ions="Cl2,O2,NO3,CO3,S,I2";break;
                                case ("Ni"):ions="Cl2,SO4,O2,OH,CO3,S";break;
                                case ("Cu"):ions="SO4,NO3,CL2,OH,O2,CO3";break;
                                case ("Zn"):ions="OH,O2,SO4,NO3,CL2,CO3";break;
                                case ("Ga"):ions="CL2,O2,Se,NO3,S,H2";break;
                                case ("Ge"):ions="H2,Cl2,I2,S,Se,_";break;
                                case ("As"):ions="H2,O2,_,_,_,_";break;
                                case ("Se"):ions="O2,S,Zn,Cl2,Ga,Ge";break;
                                case ("Br"):ions="H2,K,Cl2,O2,Na,Ag";break;

                                case ("Rb"):ions="Cl2,OH,O2,I2,SO4,Br2";break;
                                case ("Sr"):ions="Cl2,CO3,O2,NO3,OH,S";break;
                                case ("Y"):ions="O2,Cl2,P,Br2,N,F2";break;
                                case ("Zr"):ions="O2,Cl2,N,C,NO3,_";break;
                                case ("Nb"):ions="Cl2,O2,F2,N,C,Br2";break;
                                case ("Mo"):ions="O2,S2,Cl2,Se,Te,Br2";break;
                                case ("Tc"):ions="F2,O2,Cl2,_,_,_";break;
                                case ("Ru"):ions="Cl2,O2,F2,Br2,I2,_";break;
                                case ("Pd"):ions="F2,O2,Cl2,I2,Br2,H2";break;
                                case ("Rh"):ions="F2,O2,Cl2,I2,Br2,NO3";break;
                                case ("Ag"):ions="I2,Br2,Cl2,NO3,F2";break;
                                case ("Cd"):ions="O2,S,SO4,Cl2,NO3,OH";break;
                                case ("In"):ions="Cl2,O2,SO3,OH,F2,Te";break;
                                case ("Sn"):ions="Cl2,O2,H2,I2,Br2,_";break;
                                case ("Sb"):ions="O2,Cl2,S,H2,F2,Se";break;
                                case ("Te"):ions="Sb,I2,O2,Cl2,Br2,H2";break;
                                case ("I"):ions="Ag,Sn,Pd,Ru,Rb,K";break;
                                case ("Cs"):ions="Cl2,I2,F2,H2,Br2,O2";break;
                                case ("Ba"):ions="Cl2,SO4,NO3,CO3,O2,Br2";break;
                                case ("La"):ions="O2,CO3,Cl2,OH,F2,C";break;
                                case ("Ce"):ions="O2,Cl2,NO3,CO3,Br2,F2";break;
                                case ("Pr"):ions="O2,CL2,F2,NO3,N,S";break;
                                case ("Nd"):ions="O2,F2,Cl2,NO3,OH,Br2";break;
                                case ("Pm"):ions="Cl2,O2,Br2,OH,F2,I2";break;
                                case ("Sm"):ions="Co,_,_,_,_,_";break;
                                case ("Eu"):ions="O2,OH,Cl2,I2,S,F2";break;
                                case ("Gd"):ions="Cl2,O2,NO3,OH,Br2,I2";break;
                                case ("Tb"):ions="O2,Cl2,F2,NO3,Br2,Si";break;
                                case ("Dy"):ions="O2,F2,NO3,Cl2,OH,I2";break;
                                case ("Ho"):ions="O2,Cl2,F2,P,SO4,I2";break;
                                case ("Er"):ions="O2,I2,F2,OH,Cl2,Br2";break;
                                case ("Tm"):ions="O2,Cl2,Br2,NO3,F2,SO4";break;
                                case ("Yb"):ions="_,_,_,_,_,_";break;
                                case ("Lu"):ions="Cl2,F2,O2,NO3,Br2";break;
                                case ("Hf"):ions="Cl2,S,C,O2,F2,Br2";break;
                                case ("Ta"):ions="Cl2,C,N,O2,Te,S";break;
                                case ("W"):ions="C,_,_,_,_,_";break;
                                case ("Re"):ions="O2,Cl2,S,F2,B2,Se";break;
                                case ("Os"):ions="O2,Cl2,F2,I2,Br2,SO3";break;
                                case ("Ir"):ions="Cl2,I2,O2,F2,S,OH";break;
                                case ("Pt"):ions="_,_,_,_,_,_";break;
                                case ("Au"):ions="Cl2,O2,_,_,_,_";break;
                                case ("Hg"):ions="O2,Cl2,S,_,_,_";break;
                                case ("Tl"):ions="SO4,Cl2,O2,I2,OH,NO3";break;
                                case ("Pb"):ions="SO4,CO3,Cl2,NO3,O2,OH";break;
                                case ("Bi"):ions="O2,Cl2,F2,NO3,OH,H2";break;
                                case ("Po"):ions="O2,Cl2,H2,I2,S,NO3";break;
                                case ("At"):ions="Br2,I2,H2,_,_,_";break;

                                case ("Fr"):ions="S,F2,Br2,P,Cl2,CO3";break;
                                case ("Ra"):ions="Cl2,SO4,Br2,NO3,F2,O2";break;
                                case ("Ac"):ions="O2,Cl2,Br2,S,I2,PO4";break;
                                case ("Th"):ions="O2,NO3,Cl2,F2,C,OH";break;
                                case ("Pa"):ions="Cl2,O2,Br2,_,_,_";break;
                                case ("U"):ions="O2,F2,SO4,Cl2,H2,C";break;
                                case ("Np"):ions="O2,F2,Cl2,As,_,_";break;
                                case ("Pu"):ions="O2,F2,NO3,N,H2,Cl2";break;
                                case ("Am"):ions="O2,Cl2,Br2,NO3,I2,F2";break;
                                case ("Cm"):ions="O2,OH,Cl2,NO3,Br2";break;
                                case ("Bk"):ions="Cl2,_,_,_,_,_";break;
                                case ("Cf"):ions="Cl2,Br2,O2,_,_,_";break;
                                case ("Es"):ions="Br2,I2,O2,_,_,_";break;
                                case ("Lr"):ions="OH,F2,_,_,_,_";break;
                                case ("Sg"):ions="O2,_,_,_,_,_";break;
                                case ("Bh"):ions="Br2,I2,H2,_,_,_";break;
                                case ("Ts"):ions="H2,_,_,_,_,_";break;
                                default:ions="_,_,_,_,_,_";

                            }

                            //new Color(192,192,192)
                            buttons[1][2].setText("Atm.=");
                            //buttons[1][2].setText("No.=");
                            buttons[1][3].setText(String.valueOf(Ano+1));
                            buttons[0][2].setEnabled(true);
                            buttons[1][2].setEnabled(true);
                            buttons[1][3].setEnabled(true);
                            buttons[1][10].setText("Wt.=");
                            ///buttons[1][10].setText("No.=");
                            if(Mno!=0){
                                buttons[1][11].setText(String.valueOf(Mno));

                            }
                            else{
                                buttons[1][11].setText("__");

                            }
                            buttons[1][9].setEnabled(true);
                            buttons[1][10].setEnabled(true);
                            buttons[1][11].setEnabled(true);
                            //[7][17].setEnabled(true);

                            //buttons[0][17].setForeground(new Color(255,204,51));
                            buttons[0][2].setForeground(new Color(255,204,51));
                            //buttons[1][2].setForeground(buttons[0][2].getForeground());
                            //buttons[1][3].setForeground(buttons[0][2].getForeground());
                            l.setText(element);
                            l2.setText("Elec.config: "+ec);
                            //if(valency!=72){
                            //varvalency=String.valueOf(valency);
                            //}
                            l3.setText("Valency:"+varvalency);
                            l5.setText(type);
                            switch(state){
                                case 'G':{buttons[0][2].setBackground(new Color(160,32,240));
                                        buttons[0][2].setFont(new Font("ALGERIAN",Font.BOLD,20));
                                        buttons[0][2].setForeground(Color.black);
                                    }
                                    break;
                                case 'L':{buttons[0][2].setBackground(new Color(0,255,255));
                                        buttons[0][2].setFont(new Font("ALGERIAN",Font.BOLD,20));
                                        buttons[0][2].setForeground(Color.black);
                                    }
                                    break;
                                default:{buttons[0][2].setBackground(Color.orange);
                                        buttons[0][2].setFont(new Font("ALGERIAN",Font.BOLD,20));
                                        buttons[0][2].setForeground(Color.black);}
                            }
                            buttons[0][2].setText(state+"");
                            if(rad!=7200)
                                l11.setText("Rad.:"+rad+" pm");
                            else
                                l11.setText("Rad.:NA ");
                            if(d!=72.0000){
                                l13.setText("  Density:"+d+" g/cc");

                            }   
                            else{
                                l13.setText("Density:Not Discovered");
                            }
                            mouseElemStorer=element;
                            natureDetector=natural;
                            if(yr!=0)
                                l14.setText("   Disc.:"+discoverer+" in "+yr);
                            else{
                                l14.setText("   Disc.:"+discoverer);
                            }
                            int counter=0;
                            for(String ion : ions.split(",")){
                                counter++;
                                if(counter==1){
                                    ionB[0][0].setText(ion);
                                }
                                if(counter==2){
                                    ionB[0][1].setText(ion);
                                }
                                if(counter==3){
                                    ionB[1][0].setText(ion);
                                }
                                if(counter==4){
                                    ionB[1][1].setText(ion);
                                }
                                if(counter==5){
                                    ionB[2][0].setText(ion);
                                }
                                if(counter==6){
                                    ionB[2][1].setText(ion);
                                }

                            }
                            counter=0;
                        }

                        public void mouseExited(MouseEvent e){
                            //l.setText("");                            
                        }
                    }
                );
            }
        }
        buttons[1][9].setBackground(Color.white);
        buttons[0][1].setBackground(Color.black);
        buttons[2][2].setBackground(Color.black);
        buttons[2][3].setBackground(Color.black);
        buttons[2][4].setBackground(Color.black);
        buttons[2][5].setBackground(Color.black);
        buttons[2][6].setBackground(Color.black);
        buttons[2][7].setBackground(Color.black);
        buttons[2][8].setBackground(Color.black);
        buttons[2][9].setBackground(Color.black);
        buttons[2][10].setBackground(Color.black);
        buttons[2][11].setBackground(Color.black);
        fj=12;
        buttons[0][fj].setBackground(Color.black);
        buttons[0][++fj].setBackground(Color.black);
        buttons[0][++fj].setBackground(Color.black);
        buttons[0][++fj].setBackground(Color.black);
        buttons[0][++fj].setBackground(Color.black);

        fj=3;
        buttons[0][fj].setBackground(Color.black);

        buttons[0][++fj].setBackground(Color.black);
        buttons[0][++fj].setBackground(Color.black);
        buttons[0][++fj].setBackground(Color.black);
        buttons[0][++fj].setBackground(Color.black);
        buttons[0][++fj].setBackground(Color.black);
        buttons[0][++fj].setBackground(Color.black);
        buttons[0][++fj].setBackground(Color.black);
        fj=4;
        buttons[1][fj].setBackground(Color.black);
        buttons[1][++fj].setBackground(Color.black);
        buttons[1][++fj].setBackground(Color.black);
        buttons[1][++fj].setBackground(Color.black);
        buttons[1][++fj].setBackground(Color.black);

        fj=3;
        buttons[0][fj].setForeground(new Color(255,204,51));

        buttons[0][++fj].setForeground(new Color(255,204,51));
        buttons[0][++fj].setForeground(new Color(255,204,51));
        buttons[0][++fj].setForeground(new Color(255,204,51));
        buttons[0][++fj].setForeground(new Color(255,204,51));
        buttons[0][++fj].setForeground(new Color(255,204,51));
        buttons[0][++fj].setForeground(new Color(255,204,51));
        buttons[0][++fj].setForeground(new Color(255,204,51));
        fj=4;
        buttons[1][fj].setForeground(new Color(255,204,51));
        buttons[1][++fj].setForeground(new Color(255,204,51));
        buttons[1][++fj].setForeground(new Color(255,204,51));
        buttons[1][++fj].setForeground(new Color(255,204,51));
        buttons[1][++fj].setForeground(new Color(255,204,51));

        fj=13;
        buttons[8][++fj].setBackground(new Color(255,204,51));
        buttons[8][++fj].setBackground(new Color(255,204,51));
        buttons[8][++fj].setBackground(new Color(255,204,51));
        buttons[8][++fj].setBackground(new Color(255,204,51));

        l12.addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    for(int i=0;i<9;i++){
                        buttons[i][0].setForeground(new Color(176,196,222));
                    }
                }

                public void mouseExited(MouseEvent e){
                    for(int i=0;i<9;i++){
                        buttons[i][0].setForeground(Color.black);
                    }
                }

            });
        buttons[0][1].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    for(int i=1;i<9;i++){
                        buttons[i][1].setForeground(new Color(176,196,222));
                    }
                }

                public void mouseExited(MouseEvent e){
                    for(int i=1;i<9;i++){
                        buttons[i][1].setForeground(Color.black);
                    }
                }
            });
        buttons[2][2].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    for(int i=3;i<9;i++){
                        buttons[i][2].setForeground(new Color(176,196,222));
                    }
                }

                public void mouseExited(MouseEvent e){
                    for(int i=3;i<9;i++){
                        buttons[i][2].setForeground(Color.black);
                    }
                }
            });
        buttons[2][3].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    for(int i=3;i<9;i++){
                        buttons[i][3].setForeground(new Color(176,196,222));
                    }
                }

                public void mouseExited(MouseEvent e){
                    for(int i=3;i<9;i++){
                        buttons[i][3].setForeground(Color.black);
                    }
                }
            });
        buttons[2][4].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    for(int i=3;i<9;i++){
                        buttons[i][4].setForeground(new Color(176,196,222));
                    }
                }

                public void mouseExited(MouseEvent e){
                    for(int i=3;i<9;i++){
                        buttons[i][4].setForeground(Color.black);
                    }
                }
            });
        buttons[2][5].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    for(int i=3;i<9;i++){
                        buttons[i][5].setForeground(new Color(176,196,222));
                    }
                }

                public void mouseExited(MouseEvent e){
                    for(int i=3;i<9;i++){
                        buttons[i][5].setForeground(Color.black);
                    }
                }
            });
        buttons[2][6].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    for(int i=3;i<9;i++){
                        buttons[i][6].setForeground(new Color(176,196,222));
                    }
                }

                public void mouseExited(MouseEvent e){
                    for(int i=3;i<9;i++){
                        buttons[i][6].setForeground(Color.black);
                    }
                }
            });
        buttons[2][7].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    for(int i=3;i<9;i++){
                        buttons[i][7].setForeground(new Color(176,196,222));
                    }
                }

                public void mouseExited(MouseEvent e){
                    for(int i=3;i<9;i++){
                        buttons[i][7].setForeground(Color.black);
                    }
                }
            });
        buttons[2][8].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    for(int i=3;i<9;i++){
                        buttons[i][8].setForeground(new Color(176,196,222));
                    }
                }

                public void mouseExited(MouseEvent e){
                    for(int i=3;i<9;i++){
                        buttons[i][8].setForeground(Color.black);
                    }
                }
            });
        buttons[2][9].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    for(int i=3;i<9;i++){
                        buttons[i][9].setForeground(new Color(176,196,222));
                    }
                }

                public void mouseExited(MouseEvent e){
                    for(int i=3;i<9;i++){
                        buttons[i][9].setForeground(Color.black);
                    }
                }
            });
        buttons[2][10].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    for(int i=3;i<9;i++){
                        buttons[i][10].setForeground(new Color(176,196,222));
                    }
                }

                public void mouseExited(MouseEvent e){
                    for(int i=3;i<9;i++){
                        buttons[i][10].setForeground(Color.black);
                    }
                }
            });
        buttons[2][11].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    for(int i=3;i<9;i++){
                        buttons[i][11].setForeground(new Color(176,196,222));
                    }
                }

                public void mouseExited(MouseEvent e){
                    for(int i=3;i<9;i++){
                        buttons[i][11].setForeground(Color.black);
                    }
                }
            });
        buttons[0][12].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    for(int i=1;i<9;i++){
                        buttons[i][12].setForeground(new Color(176,196,222));
                    }
                }

                public void mouseExited(MouseEvent e){
                    for(int i=1;i<9;i++){
                        buttons[i][12].setForeground(Color.black);
                    }
                }
            });
        buttons[0][13].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    for(int i=1;i<9;i++){
                        buttons[i][13].setForeground(new Color(176,196,222));
                    }
                }

                public void mouseExited(MouseEvent e){
                    for(int i=1;i<9;i++){
                        buttons[i][13].setForeground(Color.black);
                    }
                }
            });
        buttons[0][14].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    for(int i=1;i<9;i++){
                        buttons[i][14].setForeground(new Color(176,196,222));
                    }
                }

                public void mouseExited(MouseEvent e){
                    for(int i=1;i<9;i++){
                        buttons[i][14].setForeground(Color.black);
                    }
                }
            });
        buttons[0][15].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    for(int i=1;i<9;i++){
                        buttons[i][15].setForeground(new Color(176,196,222));
                    }
                }

                public void mouseExited(MouseEvent e){
                    for(int i=1;i<9;i++){
                        buttons[i][15].setForeground(Color.black);
                    }
                }
            });
        buttons[0][16].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    for(int i=1;i<9;i++){
                        buttons[i][16].setForeground(new Color(176,196,222));
                    }
                }

                public void mouseExited(MouseEvent e){
                    for(int i=1;i<9;i++){
                        buttons[i][16].setForeground(Color.black);
                    }
                }
            });
        buttons[0][0].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[0].setForeground(Color.green);  
                    l12.setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[0].setForeground(Color.magenta);  
                    l12.setForeground(Color.magenta);
                }
            });    
        buttons[1][0].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[1].setForeground(Color.green);  
                    l12.setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[1].setForeground(Color.magenta);  
                    l12.setForeground(Color.magenta);
                }
            }); 
        buttons[2][0].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[2].setForeground(Color.green);  
                    l12.setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[2].setForeground(Color.magenta);  
                    l12.setForeground(Color.magenta);
                }
            }); 
        buttons[3][0].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[3].setForeground(Color.green);  
                    l12.setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[3].setForeground(Color.magenta);  
                    l12.setForeground(Color.magenta);
                }
            }); 
        buttons[4][0].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[4].setForeground(Color.green);  
                    l12.setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[4].setForeground(Color.magenta);  
                    l12.setForeground(Color.magenta);
                }
            }); 
        buttons[5][0].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[5].setForeground(Color.green);  
                    l12.setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[5].setForeground(Color.magenta);  
                    l12.setForeground(Color.magenta);
                }
            }); 
        buttons[6][0].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[6].setForeground(Color.green);  
                    l12.setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[6].setForeground(Color.magenta);  
                    l12.setForeground(Color.magenta);
                }
            }); 
        buttons[7][0].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[7].setForeground(Color.green);  
                    l12.setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[7].setForeground(Color.magenta);  
                    l12.setForeground(Color.magenta);
                }
            }); 
        buttons[8][0].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[8].setForeground(Color.green);  
                    l12.setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[8].setForeground(Color.magenta);  
                    l12.setForeground(Color.magenta);
                }
            }); 

        buttons[1][1].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[1].setForeground(Color.green);  
                    buttons[0][1].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[1].setForeground(Color.magenta);  
                    buttons[0][1].setForeground(Color.magenta);
                }
            });
        buttons[2][1].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[2].setForeground(Color.green);  
                    buttons[0][1].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[2].setForeground(Color.magenta);  
                    buttons[0][1].setForeground(Color.magenta);
                }
            });
        buttons[3][1].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[3].setForeground(Color.green);  
                    buttons[0][1].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[3].setForeground(Color.magenta);  
                    buttons[0][1].setForeground(Color.magenta);
                }
            });
        buttons[4][1].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[4].setForeground(Color.green);  
                    buttons[0][1].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[4].setForeground(Color.magenta);  
                    buttons[0][1].setForeground(Color.magenta);
                }
            });
        buttons[5][1].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[5].setForeground(Color.green);  
                    buttons[0][1].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[5].setForeground(Color.magenta);  
                    buttons[0][1].setForeground(Color.magenta);
                }
            });
        buttons[6][1].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[6].setForeground(Color.green);  
                    buttons[0][1].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[6].setForeground(Color.magenta);  
                    buttons[0][1].setForeground(Color.magenta);
                }
            });
        buttons[7][1].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[7].setForeground(Color.green);  
                    buttons[0][1].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[7].setForeground(Color.magenta);  
                    buttons[0][1].setForeground(Color.magenta);
                }
            });
        buttons[8][1].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[8].setForeground(Color.green);  
                    buttons[0][1].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[8].setForeground(Color.magenta);  
                    buttons[0][1].setForeground(Color.magenta);
                }
            });
        buttons[3][2].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[3].setForeground(Color.green);  
                    buttons[2][2].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[3].setForeground(Color.magenta);  
                    buttons[2][2].setForeground(Color.magenta);
                }
            });
        buttons[4][2].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[4].setForeground(Color.green);  
                    buttons[2][2].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[4].setForeground(Color.magenta);  
                    buttons[2][2].setForeground(Color.magenta);
                }
            });
        buttons[5][2].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[5].setForeground(Color.green);  
                    buttons[2][2].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[5].setForeground(Color.magenta);  
                    buttons[2][2].setForeground(Color.magenta);
                }
            });
        buttons[6][2].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[6].setForeground(Color.green);  
                    buttons[2][2].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[6].setForeground(Color.magenta);  
                    buttons[2][2].setForeground(Color.magenta);
                }
            });
        buttons[7][2].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[7].setForeground(Color.green);  
                    buttons[2][2].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[7].setForeground(Color.magenta);  
                    buttons[2][2].setForeground(Color.magenta);
                }
            });
        buttons[8][2].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[8].setForeground(Color.green);  
                    buttons[2][2].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[8].setForeground(Color.magenta);  
                    buttons[2][2].setForeground(Color.magenta);
                }
            });
        buttons[3][3].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[3].setForeground(Color.green);  
                    buttons[2][3].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[3].setForeground(Color.magenta);  
                    buttons[2][3].setForeground(Color.magenta);
                }
            });
        buttons[4][3].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[4].setForeground(Color.green);  
                    buttons[2][3].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[4].setForeground(Color.magenta);  
                    buttons[2][3].setForeground(Color.magenta);
                }
            });
        buttons[5][3].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[5].setForeground(Color.green);  
                    buttons[2][3].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[5].setForeground(Color.magenta);  
                    buttons[2][3].setForeground(Color.magenta);
                }
            });
        buttons[6][3].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[6].setForeground(Color.green);  
                    buttons[2][3].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[6].setForeground(Color.magenta);  
                    buttons[2][3].setForeground(Color.magenta);
                }
            });
        buttons[7][3].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[7].setForeground(Color.green);  
                    buttons[2][3].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[7].setForeground(Color.magenta);  
                    buttons[2][3].setForeground(Color.magenta);
                }
            });
        buttons[8][3].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[8].setForeground(Color.green);  
                    buttons[2][3].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[8].setForeground(Color.magenta);  
                    buttons[2][3].setForeground(Color.magenta);
                }
            });
        buttons[3][4].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[3].setForeground(Color.green);  
                    buttons[2][4].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[3].setForeground(Color.magenta);  
                    buttons[2][4].setForeground(Color.magenta);
                }
            });
        buttons[4][4].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[4].setForeground(Color.green);  
                    buttons[2][4].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[4].setForeground(Color.magenta);  
                    buttons[2][4].setForeground(Color.magenta);
                }
            });
        buttons[5][4].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[5].setForeground(Color.green);  
                    buttons[2][4].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[5].setForeground(Color.magenta);  
                    buttons[2][4].setForeground(Color.magenta);
                }
            });
        buttons[6][4].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[6].setForeground(Color.green);  
                    buttons[2][4].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[6].setForeground(Color.magenta);  
                    buttons[2][4].setForeground(Color.magenta);
                }
            }); 
        buttons[7][4].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[7].setForeground(Color.green);  
                    buttons[2][4].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[7].setForeground(Color.magenta);  
                    buttons[2][4].setForeground(Color.magenta);
                }
            });
        buttons[8][4].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[8].setForeground(Color.green);  
                    buttons[2][4].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[8].setForeground(Color.magenta);  
                    buttons[2][4].setForeground(Color.magenta);
                }
            });
        buttons[3][5].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[3].setForeground(Color.green);  
                    buttons[2][5].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[3].setForeground(Color.magenta);  
                    buttons[2][5].setForeground(Color.magenta);
                }
            });
        buttons[4][5].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[4].setForeground(Color.green);  
                    buttons[2][5].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[4].setForeground(Color.magenta);  
                    buttons[2][5].setForeground(Color.magenta);
                }
            });
        buttons[5][5].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[5].setForeground(Color.green);  
                    buttons[2][5].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[5].setForeground(Color.magenta);  
                    buttons[2][5].setForeground(Color.magenta);
                }
            });
        buttons[6][5].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[6].setForeground(Color.green);  
                    buttons[2][5].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[6].setForeground(Color.magenta);  
                    buttons[2][5].setForeground(Color.magenta);
                }
            });
        buttons[7][5].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[7].setForeground(Color.green);  
                    buttons[2][5].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[7].setForeground(Color.magenta);  
                    buttons[2][5].setForeground(Color.magenta);
                }
            });
        buttons[8][5].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[8].setForeground(Color.green);  
                    buttons[2][5].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[8].setForeground(Color.magenta);  
                    buttons[2][5].setForeground(Color.magenta);
                }
            });
        buttons[3][6].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[3].setForeground(Color.green);  
                    buttons[2][6].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[3].setForeground(Color.magenta);  
                    buttons[2][6].setForeground(Color.magenta);
                }
            });
        buttons[4][6].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[4].setForeground(Color.green);  
                    buttons[2][6].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[4].setForeground(Color.magenta);  
                    buttons[2][6].setForeground(Color.magenta);
                }
            });
        buttons[5][6].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[5].setForeground(Color.green);  
                    buttons[2][6].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[5].setForeground(Color.magenta);  
                    buttons[2][6].setForeground(Color.magenta);
                }
            });
        buttons[6][6].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[6].setForeground(Color.green);  
                    buttons[2][6].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[6].setForeground(Color.magenta);  
                    buttons[2][6].setForeground(Color.magenta);
                }
            });
        buttons[7][6].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[7].setForeground(Color.green);  
                    buttons[2][6].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[7].setForeground(Color.magenta);  
                    buttons[2][6].setForeground(Color.magenta);
                }
            });
        buttons[8][6].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[8].setForeground(Color.green);  
                    buttons[2][6].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[8].setForeground(Color.magenta);  
                    buttons[2][6].setForeground(Color.magenta);
                }
            });
        buttons[3][7].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[3].setForeground(Color.green);  
                    buttons[2][7].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[3].setForeground(Color.magenta);  
                    buttons[2][7].setForeground(Color.magenta);
                }
            });
        buttons[4][7].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[4].setForeground(Color.green);  
                    buttons[2][7].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[4].setForeground(Color.magenta);  
                    buttons[2][7].setForeground(Color.magenta);
                }
            });
        buttons[5][7].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[5].setForeground(Color.green);  
                    buttons[2][7].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[5].setForeground(Color.magenta);  
                    buttons[2][7].setForeground(Color.magenta);
                }
            });
        buttons[6][7].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[6].setForeground(Color.green);  
                    buttons[2][7].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[6].setForeground(Color.magenta);  
                    buttons[2][7].setForeground(Color.magenta);
                }
            });
        buttons[7][7].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[7].setForeground(Color.green);  
                    buttons[2][7].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[7].setForeground(Color.magenta);  
                    buttons[2][7].setForeground(Color.magenta);
                }
            });
        buttons[8][7].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[8].setForeground(Color.green);  
                    buttons[2][7].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[8].setForeground(Color.magenta);  
                    buttons[2][7].setForeground(Color.magenta);
                }
            });
        buttons[3][8].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[3].setForeground(Color.green);  
                    buttons[2][8].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[3].setForeground(Color.magenta);  
                    buttons[2][8].setForeground(Color.magenta);
                }
            });
        buttons[4][8].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[4].setForeground(Color.green);  
                    buttons[2][8].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[4].setForeground(Color.magenta);  
                    buttons[2][8].setForeground(Color.magenta);
                }
            });
        buttons[5][8].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[5].setForeground(Color.green);  
                    buttons[2][8].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[5].setForeground(Color.magenta);  
                    buttons[2][8].setForeground(Color.magenta);
                }
            });
        buttons[6][8].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[6].setForeground(Color.green);  
                    buttons[2][8].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[6].setForeground(Color.magenta);  
                    buttons[2][8].setForeground(Color.magenta);
                }
            });
        buttons[7][8].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[7].setForeground(Color.green);  
                    buttons[2][8].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[7].setForeground(Color.magenta);  
                    buttons[2][8].setForeground(Color.magenta);
                }
            });
        buttons[8][8].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[8].setForeground(Color.green);  
                    buttons[2][8].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[8].setForeground(Color.magenta);  
                    buttons[2][8].setForeground(Color.magenta);
                }
            });
        buttons[3][9].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[3].setForeground(Color.green);  
                    buttons[2][9].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[3].setForeground(Color.magenta);  
                    buttons[2][9].setForeground(Color.magenta);
                }
            });
        buttons[4][9].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[4].setForeground(Color.green);  
                    buttons[2][9].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[4].setForeground(Color.magenta);  
                    buttons[2][9].setForeground(Color.magenta);
                }
            });
        buttons[5][9].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[5].setForeground(Color.green);  
                    buttons[2][9].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[5].setForeground(Color.magenta);  
                    buttons[2][9].setForeground(Color.magenta);
                }
            });
        buttons[6][9].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[6].setForeground(Color.green);  
                    buttons[2][9].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[6].setForeground(Color.magenta);  
                    buttons[2][9].setForeground(Color.magenta);
                }
            });
        buttons[7][9].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[7].setForeground(Color.green);  
                    buttons[2][9].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[7].setForeground(Color.magenta);  
                    buttons[2][9].setForeground(Color.magenta);
                }
            });
        buttons[8][9].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[8].setForeground(Color.green);  
                    buttons[2][9].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[8].setForeground(Color.magenta);  
                    buttons[2][9].setForeground(Color.magenta);
                }
            });
        buttons[3][10].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[3].setForeground(Color.green);  
                    buttons[2][10].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[3].setForeground(Color.magenta);  
                    buttons[2][10].setForeground(Color.magenta);
                }
            });
        buttons[4][10].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[4].setForeground(Color.green);  
                    buttons[2][10].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[4].setForeground(Color.magenta);  
                    buttons[2][10].setForeground(Color.magenta);
                }
            });
        buttons[5][10].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[5].setForeground(Color.green);  
                    buttons[2][10].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[5].setForeground(Color.magenta);  
                    buttons[2][10].setForeground(Color.magenta);
                }
            });
        buttons[6][10].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[6].setForeground(Color.green);  
                    buttons[2][10].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[6].setForeground(Color.magenta);  
                    buttons[2][10].setForeground(Color.magenta);
                }
            });
        buttons[7][10].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[7].setForeground(Color.green);  
                    buttons[2][10].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[7].setForeground(Color.magenta);  
                    buttons[2][10].setForeground(Color.magenta);
                }
            });
        buttons[8][10].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[8].setForeground(Color.green);  
                    buttons[2][10].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[8].setForeground(Color.magenta);  
                    buttons[2][10].setForeground(Color.magenta);
                }
            });
        buttons[3][11].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[3].setForeground(Color.green);  
                    buttons[2][11].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[3].setForeground(Color.magenta);  
                    buttons[2][11].setForeground(Color.magenta);
                }
            });
        buttons[4][11].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[4].setForeground(Color.green);  
                    buttons[2][11].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[4].setForeground(Color.magenta);  
                    buttons[2][11].setForeground(Color.magenta);
                }
            });
        buttons[5][11].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[5].setForeground(Color.green);  
                    buttons[2][11].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[5].setForeground(Color.magenta);  
                    buttons[2][11].setForeground(Color.magenta);
                }
            });
        buttons[6][11].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[6].setForeground(Color.green);  
                    buttons[2][11].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[6].setForeground(Color.magenta);  
                    buttons[2][11].setForeground(Color.magenta);
                }
            });
        buttons[7][11].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[7].setForeground(Color.green);  
                    buttons[2][11].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[7].setForeground(Color.magenta);  
                    buttons[2][11].setForeground(Color.magenta);
                }
            });
        buttons[8][11].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[8].setForeground(Color.green);  
                    buttons[2][11].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[8].setForeground(Color.magenta);  
                    buttons[2][11].setForeground(Color.magenta);
                }
            });
        buttons[1][12].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[1].setForeground(Color.green);  
                    buttons[0][12].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[1].setForeground(Color.magenta);  
                    buttons[0][12].setForeground(Color.magenta);
                }
            });
        buttons[2][12].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[2].setForeground(Color.green);  
                    buttons[0][12].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[2].setForeground(Color.magenta);  
                    buttons[0][12].setForeground(Color.magenta);
                }
            });        
        buttons[3][12].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[3].setForeground(Color.green);  
                    buttons[0][12].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[3].setForeground(Color.magenta);  
                    buttons[0][12].setForeground(Color.magenta);
                }
            });
        buttons[4][12].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[4].setForeground(Color.green);  
                    buttons[0][12].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[4].setForeground(Color.magenta);  
                    buttons[0][12].setForeground(Color.magenta);
                }
            });
        buttons[5][12].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[5].setForeground(Color.green);  
                    buttons[0][12].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[5].setForeground(Color.magenta);  
                    buttons[0][12].setForeground(Color.magenta);
                }
            });
        buttons[6][12].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[6].setForeground(Color.green);  
                    buttons[0][12].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[6].setForeground(Color.magenta);  
                    buttons[0][12].setForeground(Color.magenta);
                }
            });
        buttons[7][12].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[7].setForeground(Color.green);  
                    buttons[0][12].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[7].setForeground(Color.magenta);  
                    buttons[0][12].setForeground(Color.magenta);
                }
            });
        buttons[8][12].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[8].setForeground(Color.green);  
                    buttons[0][12].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[8].setForeground(Color.magenta);  
                    buttons[0][12].setForeground(Color.magenta);
                }
            });
        buttons[1][13].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[1].setForeground(Color.green);  
                    buttons[0][13].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[1].setForeground(Color.magenta);  
                    buttons[0][13].setForeground(Color.magenta);
                }
            });
        buttons[2][13].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[2].setForeground(Color.green);  
                    buttons[0][13].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[2].setForeground(Color.magenta);  
                    buttons[0][13].setForeground(Color.magenta);
                }
            });
        buttons[3][13].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[3].setForeground(Color.green);  
                    buttons[0][13].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[3].setForeground(Color.magenta);  
                    buttons[0][13].setForeground(Color.magenta);
                }
            });
        buttons[4][13].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[4].setForeground(Color.green);  
                    buttons[0][13].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[4].setForeground(Color.magenta);  
                    buttons[0][13].setForeground(Color.magenta);
                }
            });
        buttons[5][13].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[5].setForeground(Color.green);  
                    buttons[0][13].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[5].setForeground(Color.magenta);  
                    buttons[0][13].setForeground(Color.magenta);
                }
            });
        buttons[6][13].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[6].setForeground(Color.green);  
                    buttons[0][13].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[6].setForeground(Color.magenta);  
                    buttons[0][13].setForeground(Color.magenta);
                }
            });
        buttons[7][13].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[7].setForeground(Color.green);  
                    buttons[0][13].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[7].setForeground(Color.magenta);  
                    buttons[0][13].setForeground(Color.magenta);
                }
            });
        buttons[8][13].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[8].setForeground(Color.green);  
                    buttons[0][13].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[8].setForeground(Color.magenta);  
                    buttons[0][13].setForeground(Color.magenta);
                }
            });
        buttons[1][14].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[1].setForeground(Color.green);  
                    buttons[0][14].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[1].setForeground(Color.magenta);  
                    buttons[0][14].setForeground(Color.magenta);
                }
            });
        buttons[2][14].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[2].setForeground(Color.green);  
                    buttons[0][14].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[2].setForeground(Color.magenta);  
                    buttons[0][14].setForeground(Color.magenta);
                }
            });
        buttons[3][14].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[3].setForeground(Color.green);  
                    buttons[0][14].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[3].setForeground(Color.magenta);  
                    buttons[0][14].setForeground(Color.magenta);
                }
            });
        buttons[4][14].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[4].setForeground(Color.green);  
                    buttons[0][14].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[4].setForeground(Color.magenta);  
                    buttons[0][14].setForeground(Color.magenta);
                }
            });
        buttons[5][14].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[5].setForeground(Color.green);  
                    buttons[0][14].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[5].setForeground(Color.magenta);  
                    buttons[0][14].setForeground(Color.magenta);
                }
            });
        buttons[6][14].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[6].setForeground(Color.green);  
                    buttons[0][14].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[6].setForeground(Color.magenta);  
                    buttons[0][14].setForeground(Color.magenta);
                }
            });
        buttons[1][15].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[1].setForeground(Color.green);  
                    buttons[0][15].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[1].setForeground(Color.magenta);  
                    buttons[0][15].setForeground(Color.magenta);
                }
            });
        buttons[2][15].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[2].setForeground(Color.green);  
                    buttons[0][15].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[2].setForeground(Color.magenta);  
                    buttons[0][15].setForeground(Color.magenta);
                }
            });
        buttons[3][15].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[3].setForeground(Color.green);  
                    buttons[0][15].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[3].setForeground(Color.magenta);  
                    buttons[0][15].setForeground(Color.magenta);
                }
            });
        buttons[4][15].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[4].setForeground(Color.green);  
                    buttons[0][15].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[4].setForeground(Color.magenta);  
                    buttons[0][15].setForeground(Color.magenta);
                }
            });
        buttons[5][15].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[5].setForeground(Color.green);  
                    buttons[0][15].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[5].setForeground(Color.magenta);  
                    buttons[0][15].setForeground(Color.magenta);
                }
            });
        buttons[6][15].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[6].setForeground(Color.green);  
                    buttons[0][15].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[6].setForeground(Color.magenta);  
                    buttons[0][15].setForeground(Color.magenta);
                }
            });
        buttons[1][16].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[1].setForeground(Color.green);  
                    buttons[0][16].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[1].setForeground(Color.magenta);  
                    buttons[0][16].setForeground(Color.magenta);
                }
            });
        buttons[2][16].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[2].setForeground(Color.green);  
                    buttons[0][16].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[2].setForeground(Color.magenta);  
                    buttons[0][16].setForeground(Color.magenta);
                }
            });
        buttons[3][16].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[3].setForeground(Color.green);  
                    buttons[0][16].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[3].setForeground(Color.magenta);  
                    buttons[0][16].setForeground(Color.magenta);
                }
            });
        buttons[4][16].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[4].setForeground(Color.green);  
                    buttons[0][16].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[4].setForeground(Color.magenta);  
                    buttons[0][16].setForeground(Color.magenta);
                }
            });
        buttons[5][16].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[5].setForeground(Color.green);  
                    buttons[0][16].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[5].setForeground(Color.magenta);  
                    buttons[0][16].setForeground(Color.magenta);
                }
            });
        buttons[6][16].addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){
                    labels[6].setForeground(Color.green);  
                    buttons[0][16].setForeground(Color.green);
                }

                public void mouseExited(MouseEvent e){
                    labels[6].setForeground(Color.magenta);  
                    buttons[0][16].setForeground(Color.magenta);
                }
            });

        buttons[0][11].addActionListener(this);
        //setVisible(true);

        setterVisibler();
        setterVisibler2();
        //MouseEnteringDisplayer("");
    }

    public void setterVisibler(){
        Groups();
        setVisible(true);

    }

    public void setterVisibler2(){

        f.setVisible(true);
        f2.setVisible(true);
        f3.setVisible(true);
        f4.setVisible(true);
        f5.setVisible(true);
        f6.setVisible(true);
        f11.setVisible(true);
        f12.setVisible(true);
        f14.setVisible(true);
        f13.setVisible(true);
        f15.setVisible(true);
        f16.setVisible(true);
        f72.setVisible(true);
    }

    public void Groups(){
        JFrame f=new JFrame();

        //f.setUndecorated(true);
        for(int i=0;i<9;i++){
            labels[i]=new JButton(String.valueOf(i+1));

            //labels[i].setSize();
            labels[i].setBackground(Color.black);
            //labels[i].setForeground(Color.magenta);
            labels[i].setFocusable(false);
            f.add(labels[i]);
        }
        labels[0].addMouseListener(new MouseAdapter()
            {
                public void mouseEntered(MouseEvent e){
                    buttons[0][0].setForeground(new Color(176,196,222));
                    buttons[0][17].setForeground(new Color(176,196,222));
                }

                public void mouseExited(MouseEvent e){
                    buttons[0][0].setForeground(Color.black);
                    buttons[0][17].setForeground(Color.black);
                }
            }
        );
        labels[1].addMouseListener(new MouseAdapter()
            {
                public void mouseEntered(MouseEvent e){
                    buttons[1][0].setForeground(new Color(176,196,222));
                    buttons[1][1].setForeground(new Color(176,196,222));
                    buttons[1][12].setForeground(new Color(176,196,222));
                    buttons[1][13].setForeground(new Color(176,196,222));
                    buttons[1][14].setForeground(new Color(176,196,222));
                    buttons[1][15].setForeground(new Color(176,196,222));
                    buttons[1][16].setForeground(new Color(176,196,222));

                    buttons[1][17].setForeground(new Color(176,196,222));
                }

                public void mouseExited(MouseEvent e){
                    buttons[1][0].setForeground(Color.black);
                    buttons[1][1].setForeground(Color.black);
                    buttons[1][12].setForeground(Color.black);
                    buttons[1][13].setForeground(Color.black);
                    buttons[1][14].setForeground(Color.black);
                    buttons[1][15].setForeground(Color.black);
                    buttons[1][16].setForeground(Color.black);
                    buttons[1][17].setForeground(Color.black);
                }
            }

        );
        labels[2].addMouseListener(new MouseAdapter()
            {
                public void mouseEntered(MouseEvent e){
                    buttons[2][0].setForeground(new Color(176,196,222));
                    buttons[2][1].setForeground(new Color(176,196,222));
                    buttons[2][12].setForeground(new Color(176,196,222));
                    buttons[2][13].setForeground(new Color(176,196,222));
                    buttons[2][14].setForeground(new Color(176,196,222));
                    buttons[2][15].setForeground(new Color(176,196,222));
                    buttons[2][16].setForeground(new Color(176,196,222));

                    buttons[2][17].setForeground(new Color(176,196,222));
                }

                public void mouseExited(MouseEvent e){
                    buttons[2][0].setForeground(Color.black);
                    buttons[2][1].setForeground(Color.black);
                    buttons[2][12].setForeground(Color.black);
                    buttons[2][13].setForeground(Color.black);
                    buttons[2][14].setForeground(Color.black);
                    buttons[2][15].setForeground(Color.black);
                    buttons[2][16].setForeground(Color.black);
                    buttons[2][17].setForeground(Color.black);
                }
            }

        );
        labels[3].addMouseListener(new MouseAdapter()
            {
                public void mouseEntered(MouseEvent e){
                    buttons[3][0].setForeground(new Color(176,196,222));
                    buttons[3][1].setForeground(new Color(176,196,222));
                    buttons[3][2].setForeground(new Color(176,196,222));
                    buttons[3][3].setForeground(new Color(176,196,222));
                    buttons[3][4].setForeground(new Color(176,196,222));
                    buttons[3][5].setForeground(new Color(176,196,222));
                    buttons[3][6].setForeground(new Color(176,196,222));
                    buttons[3][7].setForeground(new Color(176,196,222));
                    buttons[3][8].setForeground(new Color(176,196,222));
                    buttons[3][9].setForeground(new Color(176,196,222));
                    buttons[3][10].setForeground(new Color(176,196,222));
                    buttons[3][11].setForeground(new Color(176,196,222));
                    buttons[3][12].setForeground(new Color(176,196,222));

                    buttons[3][13].setForeground(new Color(176,196,222));
                    buttons[3][14].setForeground(new Color(176,196,222));
                    buttons[3][15].setForeground(new Color(176,196,222));
                    buttons[3][16].setForeground(new Color(176,196,222));

                    buttons[3][17].setForeground(new Color(176,196,222));
                }

                public void mouseExited(MouseEvent e){
                    buttons[3][0].setForeground(Color.black);
                    buttons[3][1].setForeground(Color.black);

                    buttons[3][2].setForeground(Color.black);
                    buttons[3][3].setForeground(Color.black);
                    buttons[3][4].setForeground(Color.black);
                    buttons[3][5].setForeground(Color.black);
                    buttons[3][6].setForeground(Color.black);
                    buttons[3][7].setForeground(Color.black);
                    buttons[3][8].setForeground(Color.black);

                    buttons[3][9].setForeground(Color.black);
                    buttons[3][10].setForeground(Color.black);
                    buttons[3][11].setForeground(Color.black);
                    buttons[3][12].setForeground(Color.black);
                    buttons[3][13].setForeground(Color.black);
                    buttons[3][14].setForeground(Color.black);
                    buttons[3][15].setForeground(Color.black);

                    buttons[3][16].setForeground(Color.black);
                    buttons[3][17].setForeground(Color.black);

                }
            }

        );

        labels[4].addMouseListener(new MouseAdapter()
            {
                public void mouseEntered(MouseEvent e){
                    buttons[4][0].setForeground(new Color(176,196,222));
                    buttons[4][1].setForeground(new Color(176,196,222));
                    buttons[4][2].setForeground(new Color(176,196,222));
                    buttons[4][3].setForeground(new Color(176,196,222));
                    buttons[4][4].setForeground(new Color(176,196,222));
                    buttons[4][5].setForeground(new Color(176,196,222));
                    buttons[4][6].setForeground(new Color(176,196,222));
                    buttons[4][7].setForeground(new Color(176,196,222));
                    buttons[4][8].setForeground(new Color(176,196,222));
                    buttons[4][9].setForeground(new Color(176,196,222));
                    buttons[4][10].setForeground(new Color(176,196,222));
                    buttons[4][11].setForeground(new Color(176,196,222));
                    buttons[4][12].setForeground(new Color(176,196,222));

                    buttons[4][13].setForeground(new Color(176,196,222));
                    buttons[4][14].setForeground(new Color(176,196,222));
                    buttons[4][15].setForeground(new Color(176,196,222));
                    buttons[4][16].setForeground(new Color(176,196,222));

                    buttons[4][17].setForeground(new Color(176,196,222));
                }

                public void mouseExited(MouseEvent e){
                    buttons[4][0].setForeground(Color.black);
                    buttons[4][1].setForeground(Color.black);

                    buttons[4][2].setForeground(Color.black);
                    buttons[4][3].setForeground(Color.black);
                    buttons[4][4].setForeground(Color.black);
                    buttons[4][5].setForeground(Color.black);
                    buttons[4][6].setForeground(Color.black);
                    buttons[4][7].setForeground(Color.black);
                    buttons[4][8].setForeground(Color.black);

                    buttons[4][9].setForeground(Color.black);
                    buttons[4][10].setForeground(Color.black);
                    buttons[4][11].setForeground(Color.black);
                    buttons[4][12].setForeground(Color.black);
                    buttons[4][13].setForeground(Color.black);
                    buttons[4][14].setForeground(Color.black);
                    buttons[4][15].setForeground(Color.black);

                    buttons[4][16].setForeground(Color.black);
                    buttons[4][17].setForeground(Color.black);

                }
            }

        );

        labels[5].addMouseListener(new MouseAdapter()
            {
                public void mouseEntered(MouseEvent e){
                    buttons[5][0].setForeground(new Color(176,196,222));
                    buttons[5][1].setForeground(new Color(176,196,222));
                    buttons[5][2].setForeground(new Color(176,196,222));
                    buttons[5][3].setForeground(new Color(176,196,222));
                    buttons[5][4].setForeground(new Color(176,196,222));
                    buttons[5][5].setForeground(new Color(176,196,222));
                    buttons[5][6].setForeground(new Color(176,196,222));
                    buttons[5][7].setForeground(new Color(176,196,222));
                    buttons[5][8].setForeground(new Color(176,196,222));
                    buttons[5][9].setForeground(new Color(176,196,222));
                    buttons[5][10].setForeground(new Color(176,196,222));
                    buttons[5][11].setForeground(new Color(176,196,222));
                    buttons[5][12].setForeground(new Color(176,196,222));

                    buttons[5][13].setForeground(new Color(176,196,222));
                    buttons[5][14].setForeground(new Color(176,196,222));
                    buttons[5][15].setForeground(new Color(176,196,222));
                    buttons[5][16].setForeground(new Color(176,196,222));

                    buttons[5][17].setForeground(new Color(176,196,222));
                }

                public void mouseExited(MouseEvent e){
                    buttons[5][0].setForeground(Color.black);
                    buttons[5][1].setForeground(Color.black);

                    buttons[5][2].setForeground(Color.black);
                    buttons[5][3].setForeground(Color.black);
                    buttons[5][4].setForeground(Color.black);
                    buttons[5][5].setForeground(Color.black);
                    buttons[5][6].setForeground(Color.black);
                    buttons[5][7].setForeground(Color.black);
                    buttons[5][8].setForeground(Color.black);

                    buttons[5][9].setForeground(Color.black);
                    buttons[5][10].setForeground(Color.black);
                    buttons[5][11].setForeground(Color.black);
                    buttons[5][12].setForeground(Color.black);
                    buttons[5][13].setForeground(Color.black);
                    buttons[5][14].setForeground(Color.black);
                    buttons[5][15].setForeground(Color.black);

                    buttons[5][16].setForeground(Color.black);
                    buttons[5][17].setForeground(Color.black);

                }
            }

        );

        labels[6].addMouseListener(new MouseAdapter()
            {
                public void mouseEntered(MouseEvent e){
                    buttons[6][0].setForeground(new Color(176,196,222));
                    buttons[6][1].setForeground(new Color(176,196,222));
                    buttons[6][2].setForeground(new Color(176,196,222));
                    buttons[6][3].setForeground(new Color(176,196,222));
                    buttons[6][4].setForeground(new Color(176,196,222));
                    buttons[6][5].setForeground(new Color(176,196,222));
                    buttons[6][6].setForeground(new Color(176,196,222));
                    buttons[6][7].setForeground(new Color(176,196,222));
                    buttons[6][8].setForeground(new Color(176,196,222));
                    buttons[6][9].setForeground(new Color(176,196,222));
                    buttons[6][10].setForeground(new Color(176,196,222));
                    buttons[6][11].setForeground(new Color(176,196,222));
                    buttons[6][12].setForeground(new Color(176,196,222));

                    buttons[6][13].setForeground(new Color(176,196,222));
                    buttons[6][14].setForeground(new Color(176,196,222));
                    buttons[6][15].setForeground(new Color(176,196,222));
                    buttons[6][16].setForeground(new Color(176,196,222));

                    buttons[6][17].setForeground(new Color(176,196,222));
                }

                public void mouseExited(MouseEvent e){
                    buttons[6][0].setForeground(Color.black);
                    buttons[6][1].setForeground(Color.black);

                    buttons[6][2].setForeground(Color.black);
                    buttons[6][3].setForeground(Color.black);
                    buttons[6][4].setForeground(Color.black);
                    buttons[6][5].setForeground(Color.black);
                    buttons[6][6].setForeground(Color.black);
                    buttons[6][7].setForeground(Color.black);
                    buttons[6][8].setForeground(Color.black);

                    buttons[6][9].setForeground(Color.black);
                    buttons[6][10].setForeground(Color.black);
                    buttons[6][11].setForeground(Color.black);
                    buttons[6][12].setForeground(Color.black);
                    buttons[6][13].setForeground(Color.black);
                    buttons[6][14].setForeground(Color.black);
                    buttons[6][15].setForeground(Color.black);

                    buttons[6][16].setForeground(Color.black);
                    buttons[6][17].setForeground(Color.black);

                }
            }

        );
        labels[7].addMouseListener(new MouseAdapter()
            {
                public void mouseEntered(MouseEvent e){
                    buttons[7][0].setForeground(new Color(176,196,222));
                    buttons[7][1].setForeground(new Color(176,196,222));
                    buttons[7][2].setForeground(new Color(176,196,222));
                    buttons[7][3].setForeground(new Color(176,196,222));
                    buttons[7][4].setForeground(new Color(176,196,222));
                    buttons[7][5].setForeground(new Color(176,196,222));
                    buttons[7][6].setForeground(new Color(176,196,222));
                    buttons[7][7].setForeground(new Color(176,196,222));
                    buttons[7][8].setForeground(new Color(176,196,222));
                    buttons[7][9].setForeground(new Color(176,196,222));
                    buttons[7][10].setForeground(new Color(176,196,222));
                    buttons[7][11].setForeground(new Color(176,196,222));
                    buttons[7][12].setForeground(new Color(176,196,222));

                    buttons[7][13].setForeground(new Color(176,196,222));
                    buttons[7][14].setForeground(new Color(176,196,222));
                    buttons[7][15].setForeground(new Color(176,196,222));
                    buttons[7][16].setForeground(new Color(176,196,222));

                    buttons[7][17].setForeground(new Color(176,196,222));
                }

                public void mouseExited(MouseEvent e){
                    buttons[7][0].setForeground(Color.black);
                    buttons[7][1].setForeground(Color.black);

                    buttons[7][2].setForeground(Color.black);
                    buttons[7][3].setForeground(Color.black);
                    buttons[7][4].setForeground(Color.black);
                    buttons[7][5].setForeground(Color.black);
                    buttons[7][6].setForeground(Color.black);
                    buttons[7][7].setForeground(Color.black);
                    buttons[7][8].setForeground(Color.black);

                    buttons[7][9].setForeground(Color.black);
                    buttons[7][10].setForeground(Color.black);
                    buttons[7][11].setForeground(Color.black);
                    buttons[7][12].setForeground(Color.black);
                    buttons[7][13].setForeground(Color.black);
                    buttons[7][14].setForeground(Color.black);
                    buttons[7][15].setForeground(Color.black);

                    buttons[7][16].setForeground(Color.black);
                    buttons[7][17].setForeground(Color.black);

                }
            }

        );
        labels[8].addMouseListener(new MouseAdapter()
            {
                public void mouseEntered(MouseEvent e){
                    buttons[8][0].setForeground(new Color(176,196,222));
                    buttons[8][1].setForeground(new Color(176,196,222));
                    buttons[8][2].setForeground(new Color(176,196,222));
                    buttons[8][3].setForeground(new Color(176,196,222));
                    buttons[8][4].setForeground(new Color(176,196,222));
                    buttons[8][5].setForeground(new Color(176,196,222));
                    buttons[8][6].setForeground(new Color(176,196,222));
                    buttons[8][7].setForeground(new Color(176,196,222));
                    buttons[8][8].setForeground(new Color(176,196,222));
                    buttons[8][9].setForeground(new Color(176,196,222));
                    buttons[8][10].setForeground(new Color(176,196,222));
                    buttons[8][11].setForeground(new Color(176,196,222));
                    buttons[8][12].setForeground(new Color(176,196,222));

                    buttons[8][13].setForeground(new Color(176,196,222));
                    buttons[8][14].setForeground(new Color(176,196,222));
                    buttons[8][15].setForeground(new Color(176,196,222));
                    buttons[8][16].setForeground(new Color(176,196,222));

                    buttons[8][17].setForeground(new Color(176,196,222));
                }

                public void mouseExited(MouseEvent e){
                    buttons[8][0].setForeground(Color.black);
                    buttons[8][1].setForeground(Color.black);

                    buttons[8][2].setForeground(Color.black);
                    buttons[8][3].setForeground(Color.black);
                    buttons[8][4].setForeground(Color.black);
                    buttons[8][5].setForeground(Color.black);
                    buttons[8][6].setForeground(Color.black);
                    buttons[8][7].setForeground(Color.black);
                    buttons[8][8].setForeground(Color.black);

                    buttons[8][9].setForeground(Color.black);
                    buttons[8][10].setForeground(Color.black);
                    buttons[8][11].setForeground(Color.black);
                    buttons[8][12].setForeground(Color.black);
                    buttons[8][13].setForeground(Color.black);
                    buttons[8][14].setForeground(Color.black);
                    buttons[8][15].setForeground(Color.black);

                    buttons[8][16].setForeground(Color.black);
                    buttons[8][17].setForeground(Color.black);

                }
            }

        );
        labels[7].setText("L");
        labels[8].setText("A");
        f.setBounds(0,0,3,1950);
        f.setLayout(new GridLayout(9,0));
        f.setVisible(true);
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource()==buttons[8][14] || e.getSource()==buttons[8][15] || e.getSource()==buttons[8][16] ||e.getSource()==buttons[8][17]  ){
            JOptionPane.showMessageDialog(null,"Are you sure you want to exit this Application??");
            System.exit(0);
        }
        if(e.getSource()==buttons[0][11]){
            JFrame f8=new JFrame();
            JLabel l8=new JLabel();
            l8.setForeground(Color.white);
            l8.setFont(new Font("Comic Sans MS",Font.BOLD,25));

            f8.setUndecorated(true);
            f8.getContentPane().setBackground(Color.black);

            f8.setLocationRelativeTo(null);
            f8.setSize(500,500);
            f8.add(l8);
            f8.setVisible(true);

            if(natureDetector==true){
                l8.setText(mouseElemStorer+" is a naturally occuring element ,detected in stars, nebulas, and supernovae from their spectra. While pretty much the same elements are found on Earth compared to the rest of the universe");
            }   
            else{
                l8.setText(mouseElemStorer+" is an artificial or a synthetic element.It has been created by human manipulation of fundamental particles in a nuclear reactor, a particle accelerator, or the explosion of an atomic bomb");
            }
            try{Thread.sleep(7200);}catch(Exception eee){}
            f8.setVisible(false);
        }
        if(e.getSource()==b72){
            JFrame temp=new JFrame();
            temp.setLayout(new GridLayout(2,0));
            temp.setSize(130,80);
            temp.setLocationRelativeTo(null);
            JTextField tb=new JTextField();
            JButton ent=new JButton("Search!!!");
            ent.setFont(new Font("Baskerville Old Face",Font.ITALIC,15));
            ent.setBackground(Color.black);
            ent.setForeground(new Color(255,223,0));
            ent.setFocusable(false);
            ent.addMouseListener(new MouseAdapter(){
                    public void mouseClicked(MouseEvent aeee){
                        if(Character.isDigit(tb.getText().charAt(0))){
                            String elementName=elem[Integer.valueOf(tb.getText())-1];
                            for (int i=0; i < buttons.length; i++) {
                                for (int j=0; j < buttons[i].length; j++) {
                                    if(buttons[i][j].getText().equals(elementName)){
                                        buttons[i][j].setBackground(Color.white);

                                    }
                                }
                            }
                        }
                        int elemNo=0;

                        switch(tb.getText().toUpperCase()){
                            case ("HYDROGEN"):elemNo=1;break;
                            case ("HELIUM"):elemNo=2;break;   
                            case ("LITHIUM"):elemNo=3;break;   
                            case ("BERYLLIUM"):elemNo=4;break;
                            case ("BORON"):elemNo=5;break;
                            case ("CARBON"):elemNo=6;break;
                            case ("NITROGEN"):elemNo=7;break;
                            case ("OXYGEN"):elemNo=8;break;
                            case ("FLUORINE"):elemNo=9;break;
                            case ("NEON"):elemNo=10;break;
                            
                            case ("SODIUM"):elemNo=11;break;
                            case ("MAGNESIUM"):elemNo=12;break;
                            case ("ALUMINIUM"):elemNo=13;break;
                            case ("SILICON"):elemNo=14;break;
                            case ("PHOSPHOROUS"):elemNo=15;break;
                            case ("SULPHUR"):elemNo=16;break;
                            case ("CHLORINE"):elemNo=17;break;
                            case ("ARGON"):elemNo=18;break;
                            case ("POTASSIUM"):elemNo=19;break;
                            case ("CALCIUM"):elemNo=20;break;
                            
                            case ("SCANDIUM"):elemNo=21;break;
                            case ("TITANIUM"):elemNo=22;break;
                            case ("VANADIUM"):elemNo=23;break;
                            case ("CHROMIUM"):elemNo=24;break;
                            case ("MANGANESE"):elemNo=25;break;
                            case ("IRON"):elemNo=26;break;
                            case ("COBALT"):elemNo=27;break;
                            case ("NICKEL"):elemNo=28;break;
                            case ("COPPER"):elemNo=29;break;
                            case ("ZINC"):elemNo=30;break;
                            
                            case ("GALLIUM"):elemNo=31;break;
                            case ("GERMANIUM"):elemNo=32;break;
                            case ("ARSENIC"):elemNo=33;break;
                            case ("SELENIUM"):elemNo=34;break;
                            case ("BROMINE"):elemNo=35;break;
                            case ("KRYPTON"):elemNo=36;break;
                            case ("RUBIDIUM"):elemNo=37;break;
                            case ("STRONTIUM"):elemNo=38;break;
                            case ("YTTRIUM"):elemNo=39;break;
                            case ("ZICRONIUM"):elemNo=40;break;
                            
                            case ("NIOBIUM"):elemNo=41;break;
                            case ("MOLYBDENUM"):elemNo=42;break;
                            case ("TECHNETIUM"):elemNo=43;break;
                            case ("RUTHENIUM"):elemNo=44;break;
                            case ("RHODIUM"):elemNo=45;break;
                            case ("PALLADIUM"):elemNo=46;break;
                            case ("SILVER"):elemNo=47;break;
                            case ("CADMIUM"):elemNo=48;break;
                            case ("INDIUM"):elemNo=49;break;
                            case ("TIN"):elemNo=50;break;
                            
                            case ("ANTIMONY"):elemNo=51;break;
                            case ("TELLURIUM"):elemNo=52;break;
                            case ("IODINE"):elemNo=53;break;
                            case ("XENON"):elemNo=54;break;
                            case ("CAESIUM"):elemNo=55;break;
                            case ("BARIUM"):elemNo=56;break;
                            case ("LANTHANUM"):elemNo=57;break;
                            case ("CERIUM"):elemNo=58;break;
                            case ("PRASEODYMIUM"):elemNo=59;break;
                            case ("NEODYMIUM"):elemNo=60;break;
                            
                            case ("PROMETHIUM"):elemNo=61;break;
                            case ("SAMARIUM"):elemNo=62;break;
                            case ("EUROPIUM"):elemNo=63;break;
                            case ("GADALINIUM"):elemNo=64;break;
                            case ("TERBIUM"):elemNo=65;break;
                            case ("DYSPRASIUM"):elemNo=66;break;
                            case ("HALMIUM"):elemNo=67;break;
                            case ("ERBIUM"):elemNo=68;break;
                            case ("THULIUM"):elemNo=69;break;
                            case ("YTTERBIUM"):elemNo=70;break;
                            
                            case ("LUTETIUM"):elemNo=71;break;
                            case ("HAFNIUM"):elemNo=72;break;
                            case ("TANTALUM"):elemNo=73;break;
                            case ("TUNGSTEN"):elemNo=74;break;
                            case ("RHENIUM"):elemNo=75;break;
                            case ("OSMIUM"):elemNo=76;break;
                            case ("IRIDIUM"):elemNo=77;break;
                            case ("PLATINUM"):elemNo=78;break;
                            case ("GOLD"):elemNo=79;break;
                            case ("MERCURY"):elemNo=80;break;
                            
                            case ("THALLIUM"):elemNo=81;break;
                            case ("LEAD"):elemNo=82;break;
                            case ("BISMUTH"):elemNo=83;break;
                            case ("POLONIUM"):elemNo=84;break;
                            case ("ASTATINE"):elemNo=85;break;
                            case ("RADON"):elemNo=86;break;
                            case ("FRANCIUM"):elemNo=87;break;
                            case ("RADIUM"):elemNo=88;break;
                            case ("ACTINIUM"):elemNo=89;break;
                            case ("THORIUM"):elemNo=90;break;
                            
                            case ("PROTACTINIUM"):elemNo=91;break;
                            case ("URANIUM"):elemNo=92;break;
                            case ("NEPTUNIUM"):elemNo=93;break;
                            case ("PLUROMIUM"):elemNo=94;break;
                            case ("AMERICUM"):elemNo=95;break;
                            case ("CURIUM"):elemNo=96;break;
                            case ("BERKELIUM"):elemNo=97;break;
                            case ("CALIFORIUM"):elemNo=98;break;
                            case ("EINSTEINIUM"):elemNo=99;break;
                            case ("FERMIUM"):elemNo=100;break;
                            
                            case ("MENDELEVIUM"):elemNo=101;break;
                            case ("NOBELIUM"):elemNo=102;break;
                            case ("LAWRENCIUM"):elemNo=103;break;
                            case ("RUTHERFORDIUM"):elemNo=104;break;
                            case ("DUBNIUM"):elemNo=105;break;
                            case ("SEABORGIUM"):elemNo=106;break;
                            case ("BOHRIUM"):elemNo=107;break;
                            case ("HASSIUM"):elemNo=108;break;
                            case ("MEITNERIUM"):elemNo=109;break;
                            case ("DARMSTADTIUM"):elemNo=110;break;
                            
                            case ("ROENTGENIUM"):elemNo=111;break;
                            case ("COPERNICUM"):elemNo=112;break;
                            case ("NIHONIUM"):elemNo=113;break;
                            case ("FLEROVIUM"):elemNo=114;break;
                            case ("MOSCOVIUM"):elemNo=115;break;
                            case ("LIVERMORIUM"):elemNo=116;break;
                            case ("TENNESSINE"):elemNo=117;break;
                            case ("OGANESSON"):elemNo=118;break;
                            
                        }
                        String elementName=elem[elemNo-1];
                        for (int i=0; i < buttons.length; i++) {
                            for (int j=0; j < buttons[i].length; j++) {
                                if(buttons[i][j].getText().equals(elementName)){
                                    buttons[i][j].setBackground(Color.white);

                                }
                            }
                        }

                        /*for (int i=0; i < buttons.length; i++) {
                        for (int j=0; j < buttons[i].length; j++) {
                        if(buttons[i][j].equals(elem[elemNo-1])){
                        buttons[i][j].setBackground(Color.white);
                        }
                        }
                        }*/

                    }
                });
            temp.add(tb);
            temp.add(ent);
            temp.setVisible(true);
        }
        if(e.getSource()==buttons[0][1]){
            fj=0;
            buttons[1][1].setForeground(Color.white);
            buttons[2][1].setForeground(Color.white);
            buttons[3][1].setForeground(Color.white);
            buttons[4][1].setForeground(Color.white);
            buttons[5][1].setForeground(Color.white);
            buttons[6][1].setForeground(Color.white);
            buttons[7][1].setForeground(Color.white);
            buttons[8][1].setForeground(Color.white);
            try{Thread.sleep(4000);}catch(Exception eeee){}
            fj=0;
            buttons[1][1].setForeground(Color.black);
            buttons[2][1].setForeground(Color.black);
            buttons[3][1].setForeground(Color.black);
            buttons[4][1].setForeground(Color.black);
            buttons[5][1].setForeground(Color.black);
            buttons[6][1].setForeground(Color.black);
            buttons[7][1].setForeground(Color.black);
            buttons[8][1].setForeground(Color.black);
        }

        for (int i=0;i<buttons.length;i++) {
            for (int j=0;j<buttons[i].length;j++) {
                if(e.getSource()==buttons[i][j]){
                    switch(buttons[i][j].getText()){
                        case ("H"):element="Hydrogen";break;
                        case ("He"):element="Helium";break;
                        case ("Li"):element="Lithium";break;
                        case ("Be"):element="Beriliyum";break;
                        case ("B"):element="Boron";break;
                        case ("C"):element="Carbon";break;
                        case ("N"):element="Nitrogen";break;
                        case ("O"):element="Oxygen";break;
                        case ("F"):element="Fluorine";break;
                        case ("Ne"):element="Neon";break;
                        case ("Na"):element="Sodium";break;
                        case ("Mg"):element="Magnesium";break;
                        case ("Al"):element="Aluminium";break;
                        case ("Si"):element="Silicon";break;
                        case ("P"):element="Phosphorous";break;
                        case ("S"):element="Sulphur";break;
                        case ("Cl"):element="Chlorine";break;
                        case ("Ar"):element="Argon";break;
                        case ("K"):element="Potassium";break;
                        case ("Ca"):element="Calcium";break;
                        case ("Sc"):element="Scandium";break;
                        case ("Ti"):element="Titanium";break;
                        case ("V"):element="Vanadium";break;
                        case ("Cr"):element="Chromium";break;
                        case ("Mn"):element="Manganese";break;
                        case ("Fe"):element="Iron";break;
                        case ("Co"):element="Cobalt";break;
                        case ("Ni"):element="Nickel";break;
                        case ("Cu"):element="Copper";break;
                        case ("Ga"):element="Gallium";break;
                        case ("Ge"):element="Germanium";break;
                        case ("As"):element="Arsenic";break;
                        case ("Se"):element="Selenium";break;
                        case ("Br"):element="Bromine";break;
                        case ("Kr"):element="Krypton";break;
                        case ("Rb"):element="Rubdium";break;
                        case ("Sr"):element="Strontium";break;
                        case ("Y"):element="Yttrium";break;
                        case ("Zr"):element="Zirconium";break;
                        case ("Nb"):element="Niobium";break;
                        case ("Mo"):element="Molybdenum";break;
                        case ("Tc"):element="Technetium";break;
                        case ("Ru"):element="Ruthenium";break;
                        case ("Rh"):element="Rhodium";break;
                        case ("Pd"):element="Palladium";break;
                        case ("Ag"):element="Silver";break;
                        case ("Cd"):element="Cadmium";break;
                        case ("In"):element="Indium";break;
                        case ("Sn"):element="Tin";break;
                        case ("Sb"):element="Antimony";break;
                        case ("Te"):element="Tellurium";break;
                        case ("I"):element="Iodine";break;
                        case ("Xe"):element="Xenon";break;
                        case ("Cs"):element="Caesum";break;
                        case ("Ba"):element="Barium";break;
                        case ("La"):element="Lanthanum";break;
                        case ("Ce"):element="Cerium";break;
                        case ("Pr"):element="Praseodymium";break;
                        case ("Nd"):element="Neodymium";break;
                        case ("Pm"):element="Promethium";break;
                        case ("Sm"):element="Samarium";break;
                        case ("Eu"):element="Europium";break;
                        case ("Gd"):element="Gadolinium";break;
                        case ("Tb"):element="Terbium";break;
                        case ("Dy"):element="Dysprosium";break;
                        case ("Ho"):element="Holmium";break;
                        case ("Er"):element="Erbium";break;
                        case ("Tm"):element="Thulium";break;
                        case ("Yb"):element="Ytterbium";break;
                        case ("Lu"):element="Lutetium";break;
                        case ("Hf"):element="Hafnium";break;
                        case ("Ta"):element="Tantalum";break;
                        case ("W"):element="Tungsten";break;
                        case ("Re"):element="Rhenium";break;
                        case ("Os"):element="Osmium";break;
                        case ("Ir"):element="Iridium";break;
                        case ("Pt"):element="Platinum";break;
                        case ("Au"):element="Gold";break;
                        case ("Hg"):element="Mercury";break;
                        case ("Tl"):element="Thallium";break;
                        case ("Pb"):element="Lead";break;
                        case ("Bi"):element="Bismuth";break;
                        case ("At"):element="Astatine";break;
                        case ("Rn"):element="Radon";break;
                        case ("Fr"):element="Francium";break;
                        case ("Ra"):element="Radium";break;
                        case ("Ac"):element="Actinium";break;
                        case ("Th"):element="Thorium";break;
                        case ("Pa"):element="Protactinium";break;
                        case ("U"):element="Uranium";break;
                        case ("Np"):element="Neptunium";break;
                        case ("Pu"):element="Plutonium";break;
                        case ("Am"):element="Americum";break;
                        case ("Cm"):element="Curium";break;
                        case ("Bk"):element="Berklium";break;
                        case ("Cf"):element="Californium";break;
                        case ("Es"):element="Einsteinium";break;
                        case ("Fm"):element="Fermium";break;
                        case ("Md"):element="Mendelevium";break;
                        case ("No"):element="Nobelium";break;
                        case ("Lr"):element="Lawrencium";break;
                        case ("Rf"):element="Rutherfordium";break;
                        case ("Db"):element="Dubnium";break;
                        case ("Mt"):element="Meitnerium";break;
                        case ("Ds"):element="Darmstadium";break;
                        case ("Rg"):element="Roentgenium";break;
                        case ("Cn"):element="Copernicum";break;
                        case ("Nh"):element="Nihonium";break;
                        case ("Fl"):element="Flevornium";break;
                        case ("Mc"):element="Moscovium";break;
                        case ("Lv"):element="Livermorium";break;
                        case ("Ts"):element="Tennessine";break;
                        case ("Og"):element="Oganesson";break;
                        case ("Sg"):element="Seaborgium";break;
                        case ("Bh"):element="Bohrium";break;
                        case ("Hs"):element="Hassium";break;
                        case ("Po"):element="Polonium";break;
                    }
                    //if(e.getSource()!=buttons[0][1]){
                    if(e.getSource()!=buttons[1][9]){
                        try {
                            URI uri2=new URI("https://dictionary.cambridge.org/pronunciation/english/"+element);
                            URI uri= new URI("https://en.wikipedia.org/wiki/"+element+"#:~:text="+element+"%20(from%20Greek%3A%20%E1%BC%A5%CE%BB%CE%B9%CE%BF%CF%82%2C,group%20in%20the%20periodic%20table.");
                            //java.awt.Desktop.getDesktop().browse(uri2);
                            Desktop.getDesktop().browse(uri);
                            //System.out.println("Web page opened in browser");

                        } catch (Exception eeee) {

                            System.out.println("I cannot currently connect to the internet");
                        }
                    }

                    //WebViewerUsingFX f=new WebViewerUsingFX();
                    //f.main(buttons[i][j].getText());
                }
            }
        }

    }

    public static void main(String[] args){
        

        new ModernPeriodicTable_Mark_87();
    }
}
    