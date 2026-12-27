package com.subh.calculator;
import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
public class MainActivity extends Activity {
    TextView tvDisplay, tvHistory;
    String current = "", operator = "";
    double first = 0;
    boolean isNew = true;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tvDisplay = findViewById(R.id.tvDisplay);
        tvHistory = findViewById(R.id.tvHistory);
        int[] ids = {R.id.btn0,R.id.btn1,R.id.btn2,R.id.btn3,R.id.btn4,R.id.btn5,R.id.btn6,R.id.btn7,R.id.btn8,R.id.btn9,R.id.btnDot};
        for(int id: ids){
            findViewById(id).setOnClickListener(v -> {
                Button b = (Button) v;
                if(isNew){ current=""; isNew=false; }
                if(b.getText().toString().equals(".") && current.contains(".")) return;
                current += b.getText().toString();
                tvDisplay.setText(current);
            });
        }
        setOp(R.id.btnPlus, "+"); setOp(R.id.btnMinus, "-");
        setOp(R.id.btnMul, "X"); setOp(R.id.btnDiv, "/");
        findViewById(R.id.btnEqual).setOnClickListener(v -> calculate());
        findViewById(R.id.btnC).setOnClickListener(v -> { current=""; first=0; operator=""; tvDisplay.setText("0"); tvHistory.setText(""); });
        findViewById(R.id.btnBack).setOnClickListener(v -> { if(!current.isEmpty()){ current=current.substring(0,current.length()-1); tvDisplay.setText(current.isEmpty()?"0":current);} });
        findViewById(R.id.btnPercent).setOnClickListener(v -> { if(!current.isEmpty()){ double val=Double.parseDouble(current)/100; current=String.valueOf(val); tvDisplay.setText(current);} });
        findViewById(R.id.btnSqrt).setOnClickListener(v -> { if(!current.isEmpty()){ double val=Math.sqrt(Double.parseDouble(current)); tvHistory.setText("√"+current); current=String.valueOf(val); tvDisplay.setText(current); isNew=true;} });
    }
    void setOp(int id, String op){
        findViewById(id).setOnClickListener(v -> {
            if(!current.isEmpty()){ first=Double.parseDouble(current); operator=op; tvHistory.setText(current+" "+op); current=""; isNew=true; }
        });
    }
    void calculate(){
        if(current.isEmpty() || operator.isEmpty()) return;
        double second = Double.parseDouble(current); double res=0;
        if(operator.equals("+")) res=first+second;
        if(operator.equals("-")) res=first-second;
        if(operator.equals("X")) res=first*second;
        if(operator.equals("/")) res= second!=0 ? first/second : 0;
        tvHistory.setText(first+" "+operator+" "+second+" =");
        current = (res==(long)res) ? String.valueOf((long)res) : String.valueOf(res);
        tvDisplay.setText(current); isNew=true; operator="";
    }
}