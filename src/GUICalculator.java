import java.awt.*;
import java.awt.event.*;

public class GUICalculator extends Frame implements ActionListener {

    TextField t1, t2, t3;
    Button add, sub, mul, div, equal, reset;

    int num1, num2, result;
    String operator;

    GUICalculator() {

        setTitle("GUI Calculator");
        setSize(400,300);
        setLayout(null);

        Label l1 = new Label("First Number");
        Label l2 = new Label("Second Number");
        Label l3 = new Label("Result");

        l1.setBounds(50,50,100,20);
        l2.setBounds(50,90,100,20);
        l3.setBounds(50,130,100,20);

        t1 = new TextField();
        t2 = new TextField();
        t3 = new TextField();

        t1.setBounds(180,50,120,20);
        t2.setBounds(180,90,120,20);
        t3.setBounds(180,130,120,20);

        add = new Button("+");
        sub = new Button("-");
        mul = new Button("*");
        div = new Button("/");
        equal = new Button("=");
        reset = new Button("Reset");

        add.setBounds(50,180,40,30);
        sub.setBounds(100,180,40,30);
        mul.setBounds(150,180,40,30);
        div.setBounds(200,180,40,30);
        equal.setBounds(250,180,40,30);
        reset.setBounds(150,220,60,30);

        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);
        equal.addActionListener(this);
        reset.addActionListener(this);

        add(l1); add(l2); add(l3);
        add(t1); add(t2); add(t3);

        add(add); add(sub); add(mul);
        add(div); add(equal); add(reset);

        setVisible(true);

        addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent e){
                dispose();
            }
        });
    }

    public void actionPerformed(ActionEvent e) {

        if(e.getSource()==add){
            num1 = Integer.parseInt(t1.getText());
            num2 = Integer.parseInt(t2.getText());
            operator = "+";
        }

        if(e.getSource()==sub){
            num1 = Integer.parseInt(t1.getText());
            num2 = Integer.parseInt(t2.getText());
            operator = "-";
        }

        if(e.getSource()==mul){
            num1 = Integer.parseInt(t1.getText());
            num2 = Integer.parseInt(t2.getText());
            operator = "*";
        }

        if(e.getSource()==div){
            num1 = Integer.parseInt(t1.getText());
            num2 = Integer.parseInt(t2.getText());
            operator = "/";
        }

        if(e.getSource()==equal){

            if(operator.equals("+"))
                result = num1 + num2;

            if(operator.equals("-"))
                result = num1 - num2;

            if(operator.equals("*"))
                result = num1 * num2;

            if(operator.equals("/"))
                result = num1 / num2;

            t3.setText(String.valueOf(result));
        }

        if(e.getSource()==reset){
            t1.setText("");
            t2.setText("");
            t3.setText("");
        }
    }

    public static void main(String args[]) {
        new GUICalculator();
    }
}