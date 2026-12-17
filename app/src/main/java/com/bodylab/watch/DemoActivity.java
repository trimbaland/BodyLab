package com.bodylab.watch;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import android.graphics.Typeface;

/** Public simulation only. No permissions, no sensor or personal data. */
public final class DemoActivity extends Activity {
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final int mint = Color.rgb(111,230,190);
    private TextView status, result;
    private ProgressBar progress;
    private Button start, cancel;
    private Spinner scenarios;
    private int step, chosen;
    private final int[] codes = {0,4,7,8,9,10,11,14,17,99};
    private final String[] labels = {"Successful test","Wrist contact (4)","Upper button (7)","Lower button (8)","Both buttons (9)","Loose strap (10)","Dry skin (11)","Hands touching (14)","Unstable reading (17)","Unknown status (99)"};
    private final Runnable tick = new Runnable(){
        @Override public void run() {
            step++;
            progress.setProgress(step*20);
            if(step<5){status.setText("SIMULATING  "+step*20+"%");handler.postDelayed(this,450);return;}
            int code=codes[chosen];
            if(code==0){
                status.setText("SIMULATED SUCCESS");
                result.setText("Example values only\n20.1% body fat\n35.0 kg skeletal muscle\nNot a real measurement");
            }else{
                status.setText("SIMULATED ERROR "+code);
                result.setText(Diagnostics.advice(code));
            }
            start.setEnabled(true);cancel.setEnabled(false);scenarios.setEnabled(true);
        }
    };
    @Override protected void onCreate(Bundle saved){
        super.onCreate(saved);
        ScrollView scroll=new ScrollView(this);scroll.setFillViewport(true);
        LinearLayout root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL);root.setPadding(dp(30),dp(22),dp(30),dp(30));root.setBackgroundColor(Color.rgb(8,15,17));scroll.addView(root);setContentView(scroll);
        TextView title=label(root,"BODYLAB",23);title.setTextColor(mint);title.setTypeface(null,Typeface.BOLD);
        label(root,"DEMO • no sensor access",12);
        status=label(root,"Ready for simulation",16);
        scenarios=new Spinner(this);
        ArrayAdapter<String> adapter=new ArrayAdapter<>(this,android.R.layout.simple_spinner_item,labels);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);scenarios.setAdapter(adapter);
        root.addView(scenarios,new LinearLayout.LayoutParams(-1,-2));
        start=new Button(this);start.setText("Run simulation");root.addView(start);
        progress=new ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal);progress.setMax(100);root.addView(progress,new LinearLayout.LayoutParams(-1,dp(10)));
        result=label(root,"Choose a test scenario.",14);
        cancel=new Button(this);cancel.setText("Cancel");root.addView(cancel);cancel.setEnabled(false);
        label(root,"This app never measures body composition or stores health data.",11);
        start.setOnClickListener(v->{handler.removeCallbacks(tick);step=0;chosen=scenarios.getSelectedItemPosition();progress.setProgress(0);result.setText("Simulating sensor events…");status.setText("SIMULATING  0%");start.setEnabled(false);cancel.setEnabled(true);scenarios.setEnabled(false);handler.postDelayed(tick,450);});
        cancel.setOnClickListener(v->reset("Simulation cancelled"));
    }
    private void reset(String message){handler.removeCallbacks(tick);progress.setProgress(0);status.setText(message);result.setText("Choose a test scenario.");start.setEnabled(true);cancel.setEnabled(false);scenarios.setEnabled(true);}
    @Override protected void onStop(){reset("Simulation stopped");super.onStop();}
    private int dp(int n){return Math.round(n*getResources().getDisplayMetrics().density);}
    private TextView label(LinearLayout root,String s,int size){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setGravity(Gravity.CENTER);t.setTextColor(Color.WHITE);t.setPadding(0,dp(4),0,dp(4));root.addView(t,new LinearLayout.LayoutParams(-1,-2));return t;}
}
