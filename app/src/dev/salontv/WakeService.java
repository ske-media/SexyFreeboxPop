package dev.salontv;

import android.app.*;
import android.content.*;
import android.os.IBinder;
import android.provider.Settings;

/**
 * Brings the Salon home back when the Player sleeps and wakes; otherwise Android resumes the last app.
 * Android 10 only allows this from the background when "display over other apps" is granted.
 */
public final class WakeService extends Service {
    static final String WAKE="wake";
    private final BroadcastReceiver screen=new BroadcastReceiver(){
        @Override public void onReceive(Context context,Intent intent){
            if(!Settings.canDrawOverlays(context))return;
            startActivity(new Intent(context,HomeActivity.class).putExtra(WAKE,true).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK|Intent.FLAG_ACTIVITY_NO_ANIMATION));
        }
    };
    static void start(Context context){context.startForegroundService(new Intent(context,WakeService.class));}
    @Override public void onCreate(){
        super.onCreate();
        NotificationChannel channel=new NotificationChannel("wake","Accueil à l’allumage",NotificationManager.IMPORTANCE_MIN);
        getSystemService(NotificationManager.class).createNotificationChannel(channel);
        startForeground(1,new Notification.Builder(this,"wake").setSmallIcon(android.R.drawable.ic_menu_today).setContentTitle("Salon").setContentText("Affiche l’accueil à l’allumage").build());
        IntentFilter filter=new IntentFilter(Intent.ACTION_SCREEN_OFF);filter.addAction(Intent.ACTION_SCREEN_ON);registerReceiver(screen,filter);
    }
    @Override public int onStartCommand(Intent intent,int flags,int id){return START_STICKY;}
    @Override public void onDestroy(){unregisterReceiver(screen);super.onDestroy();}
    @Override public IBinder onBind(Intent intent){return null;}
}
