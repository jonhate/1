package com.mooncat.pet;
import android.app.*;import android.os.*;import android.content.*;import android.net.Uri;import android.provider.Settings;import android.widget.*;
public class MainActivity extends Activity {
 public void onCreate(Bundle b){super.onCreate(b); LinearLayout l=new LinearLayout(this);l.setOrientation(1);l.setPadding(32,48,32,32);setContentView(l);TextView t=new TextView(this);t.setText("看月的猫 · 离线桌宠\n先授权悬浮窗，再启动。长按小猫可隐藏。");t.setTextSize(20);l.addView(t);
 button(l,"授权悬浮窗",()->startActivity(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,Uri.parse("package:"+getPackageName()))));
 button(l,"启动桌宠",()->{if(!Settings.canDrawOverlays(this)){Toast.makeText(this,"请先授权悬浮窗",0).show();return;}startForegroundService(new Intent(this,PetService.class));});
 button(l,"停止桌宠",()->stopService(new Intent(this,PetService.class)));
 Switch s=new Switch(this);s.setText("开机自启");s.setChecked(getSharedPreferences("pet",0).getBoolean("boot",false));s.setOnCheckedChangeListener((v,c)->getSharedPreferences("pet",0).edit().putBoolean("boot",c).apply());l.addView(s);}
 void button(LinearLayout l,String text,Runnable r){Button b=new Button(this);b.setText(text);b.setOnClickListener(v->r.run());l.addView(b);}
}
