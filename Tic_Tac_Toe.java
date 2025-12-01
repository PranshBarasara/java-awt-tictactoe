import java.awt.*;
import java.awt.event.*;
public class Tic_Tac_Toe extends Frame implements ActionListener{
    
    Label l1;
    Button box[][] = new Button[3][3];
    Button resetb = new Button("Reset");
    int count=0;
    String s1,s2,s3;
    char currentPlayer = 'O';

    Tic_Tac_Toe()
    {
        setTitle("Tic tak tok");
        setVisible(true);
        setSize(360, 420);
        setLayout(new BorderLayout(10, 10));

        s1 = new String("  O's Turn");
        s2 = new String("  X's Turn");
        s3 = new String("Game Over!");
        
        

        Font f = new Font("Dialog",Font.BOLD,20);
        Panel top = new Panel();
        top.setLayout(new FlowLayout());
        top.setBackground(Color.DARK_GRAY);
        l1 = new Label("  O's Turn  ");
        l1.setFont(f);
        l1.setForeground(Color.WHITE);
        top.add(l1);
        add(top,BorderLayout.NORTH);

        Panel bottom = new Panel();
        bottom.setLayout(new FlowLayout());
        bottom.setBackground(Color.DARK_GRAY);
        resetb.addActionListener(e -> reset());
        bottom.add(resetb);
        add(bottom,BorderLayout.SOUTH);


        Panel grid = new Panel(new GridLayout(3, 3, 6, 6));
        Font button = new Font("Monospaced", Font.BOLD, 48);
        for(int r=0;r<3;r++)
        {
            for(int c=0;c<3;c++)
            {
                Button B = new Button("");
                B.setFont(button);
                B.addActionListener(this);
                box[r][c] = B;
                grid.add(B);
            }
        }
        add(grid, BorderLayout.CENTER);
        
        addWindowListener(new WindowAdapter() {    
            public void windowClosing(WindowEvent e)
            {                                                            
                dispose();
            }
        });
    }

    public void reset()
    {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                box[r][c].setLabel("");
                box[r][c].setBackground(null);
                box[r][c].setEnabled(true);
            }
        }
        count = 0;
        currentPlayer = 'O';
        l1.setText(s1);
    }

    public boolean Win()
    {
        for(int r=0;r<3;r++)
        {
            String x = box[r][0].getLabel();
            String y = box[r][1].getLabel();
            String z = box[r][2].getLabel();
            if(!x.isEmpty() && x.equals(y) && y.equals(z))
            {
                box[r][0].setBackground(Color.GREEN);
                box[r][1].setBackground(Color.GREEN);
                box[r][2].setBackground(Color.GREEN);
                return true;
            }
        }

        for(int r=0;r<3;r++)
        {
            String x = box[0][r].getLabel();
            String y = box[1][r].getLabel();
            String z = box[2][r].getLabel();
            if(!x.isEmpty() && x.equals(y) && y.equals(z))
            {
                box[0][r].setBackground(Color.GREEN);
                box[1][r].setBackground(Color.GREEN);
                box[2][r].setBackground(Color.GREEN);
                return true;
            
            }
        }

        if(!box[0][0].getLabel().isEmpty() && box[0][0].getLabel().equals(box[1][1].getLabel())
          && box[1][1].getLabel().equals(box[2][2].getLabel()))
          {
                box[0][0].setBackground(Color.GREEN);
                box[1][1].setBackground(Color.GREEN);
                box[2][2].setBackground(Color.GREEN);
                return true;
          }
          
        if(!box[0][2].getLabel().isEmpty() && box[0][2].getLabel().equals(box[1][1].getLabel())
          && box[1][1].getLabel().equals(box[2][0].getLabel()))
          {
                box[0][2].setBackground(Color.GREEN);
                box[1][1].setBackground(Color.GREEN);
                box[2][0].setBackground(Color.GREEN);
                return true;
          }
        return false;
    }

    public void actionPerformed(ActionEvent e)
    {
        Button n = (Button) e.getSource();
        if (!n.getLabel().isEmpty() || Win()) return; 
        else
        {
            count++;
            if(count%2 == 0)
            {
                currentPlayer = 'X';
                l1.setText(s1);
            }
            else
            {
                currentPlayer = 'O';
                l1.setText(s2);
            }
            n.setLabel(String.valueOf(currentPlayer));
        }

        if(Win())
        {
            l1.setText(currentPlayer + " is Winner! ");
            return;
        }
        if(count==9)
        {
            l1.setText(s3);
            return;
        }
        

    }

    public static void main(String[] args) {
        Tic_Tac_Toe tic = new Tic_Tac_Toe();
    }
}

