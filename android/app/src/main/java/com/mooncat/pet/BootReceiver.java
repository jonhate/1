package com.mooncat.pet;
import android.content.*;import android.provider.Settings;
public class BootReceiver extends BroadcastReceiver {public void onReceive(Context c,Intent i){if(Intent.ACTION_BOOT_COMPLETED.equals(i.getAction())&&Settings.canDrawOverlays(c)&&c.getSharedPreferences("pet",0).getBoolean("boot",false))c.startForegroundService(new Intent(c,PetService.class));}}
