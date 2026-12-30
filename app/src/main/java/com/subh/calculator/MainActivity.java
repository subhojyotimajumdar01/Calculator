package com.subh.calculator;
import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import java.util.Locale;
public class MainActivity extends Activity {
    TextView tvDisplay, tvHistory;
    String current = "", operator = "";
    double first = 0;
    boolean isNew = true, hasFirst = false;
    @Override protected void onCreate(Bundle s) {
        super.onCreate(s);
        setContentView(R.layout.activity_main);
        tvDisplay = findViewById(R.id.tvDisplay);
        tvHistory = findViewById(R.id.tvHistory);
        int[] ids = {R.id.btn0,R.id.btn1,R.id.btn2,R.id.btn3,R.id.btn4,R.id.btn5,R.id.btn6,R.id.btn7,R.id.btn8,R.id.btn9,R.id.btnDot};
        for (int id : ids) findViewById(id).setOnClickListener(v -> {
            String t = ((Button) v).getText().toString();
            if (isNew) { current = ""; isNew = false; }
            if (t.equals(".")) {
                if (current.contains(".")) return;
                if (current.isEmpty()) current = "0";
            }
            if (current.equals("0") && !t.equals(".")) current = "";
            if (current.replace("-","").replace(".","").length() >= 12) return;
            current += t;
            tvDisplay.setText(current);
        });
        setOp(R.id.btnPlus, "+"); setOp(R.id.btnMinus, "-");
        setOp(R.id.btnMul, "X"); setOp(R.id.btnDiv, "/");
        findViewById(R.id.btnEqual).setOnClickListener(v -> calculate(true));
        findViewById(R.id.btnC).setOnClickListener(v -> clear());
        findViewById(R.id.btnBack).setOnClickListener(v -> {
            if (isNew || current.isEmpty()) return;
            current = current.substring(0, current.length() - 1);
            if (current.equals("-")) current = "";
            tvDisplay.setText(current.isEmpty() ? "0" : current);
        });
        findViewById(R.id.btnPercent).setOnClickListener(v -> {
            if (current.isEmpty()) return;
            current = format(parse(current) / 100);
            tvDisplay.setText(current); isNew = true;
        });
        findViewById(R.id.btnSqrt).setOnClickListener(v -> {
            if (current.isEmpty()) return;
            double val = parse(current);
            if (val < 0) { error("SQRT ERROR"); return; }
            tvHistory.setText("SQRT(" + format(val) + ")");
            current = format(Math.sqrt(val));
            tvDisplay.setText(current); isNew = true;
        });
    }
    void setOp(int id, String op) {
        findViewById(id).setOnClickListener(v -> {
            if (!current.isEmpty() && !isNew && hasFirst && !operator.isEmpty()) {
                if (!calculate(false)) return;
            } else if (!current.isEmpty()) {
                first = parse(current); hasFirst = true;
            } else if (!hasFirst) return;
            operator = op;
            tvHistory.setText(format(first) + " " + op);
            current = format(first); isNew = true;
        });
    }
    boolean calculate(boolean finish) {
        if (current.isEmpty() || operator.isEmpty() || !hasFirst) return false;
        double second = parse(current), res;
        switch (operator) {
            case "+": res = first + second; break;
            case "-": res = first - second; break;
            case "X": res = first * second; break;
            default:
                if (second == 0) { error("DIVIDE BY 0"); return false; }
                res = first / second;
        }
        if (finish) tvHistory.setText(format(first) + " " + operator + " " + format(second) + " =");
        first = res; current = format(res);
        tvDisplay.setText(current); isNew = true;
        if (finish) operator = "";
        return true;
    }
    double parse(String s) { try { return Double.parseDouble(s); } catch (Exception e) { return 0; } }
    String format(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) return "ERROR";
        if (d == (long) d && Math.abs(d) < 1e12) return String.valueOf((long) d);
        String s = String.format(Locale.US, "%.8f", d);
        return s.replaceAll("0+$", "").replaceAll("\\.$", "");
    }
    void clear() { current = ""; operator = ""; first = 0; hasFirst = false; isNew = true; tvDisplay.setText("0"); tvHistory.setText(""); }
    void error(String msg) { tvHistory.setText(msg); tvDisplay.setText("ERROR"); current = ""; operator = ""; hasFirst = false; isNew = true; }
}
