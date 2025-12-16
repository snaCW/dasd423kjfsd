package rased.vpn.app.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.util.Log;
import com.mxtunnel.pro.R;
import defpackage.AbstractC0620dc;
import defpackage.AbstractC1381rx;
import defpackage.C1652x2;
import defpackage.Fz;
import defpackage.Hz;
import defpackage.Iz;
import defpackage.Jz;
import defpackage.Kz;
import defpackage.W4;
import java.lang.reflect.InvocationTargetException;
import java.util.Date;
import rased.vpn.app.activities.OpenVPNClient;
import rased.vpn.app.core.MainReceiver;
import rased.vpn.app.service.vpn.PsiphonTunnelManagerThread;
import rased.vpn.app.service.vpn.logger.ConnectionStatus;
import rased.vpn.app.service.vpn.logger.SkStatus;

/* loaded from: classes2.dex */
public class PsiphonDNSService extends Service implements SkStatus.StateListener {
    public static long o;
    public static Thread p;
    public static PsiphonTunnelManagerThread q;
    public static Kz r;
    public static final String s = PsiphonDNSService.class.getName().concat("::restartservicebroadcast");
    public static final String t = PsiphonDNSService.class.getName().concat("::stopservicebroadcast");
    public NotificationManager a;
    public Handler b;
    public ConnectivityManager c;
    public Jz e;
    public String f;
    public final Fz d = new Fz(this, 0);
    public final Hz m = new Hz(0);
    public final C1652x2 n = new C1652x2(this, 3);

    public static String b() {
        long time = new Date().getTime();
        long j = o;
        long j2 = time - j;
        if (j == 0) {
            return "00:00:00";
        }
        return String.format("%02d:%02d:%02d", Long.valueOf((j2 / 3600000) % 24), Long.valueOf((j2 / 60000) % 60), Long.valueOf((j2 / 1000) % 60));
    }

    public final void a() {
        NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
        NotificationChannel notificationChannelD = AbstractC1381rx.d(getString(R.string.channel_name_background));
        notificationChannelD.setDescription(getString(R.string.channel_description_background));
        notificationChannelD.enableLights(false);
        notificationChannelD.setLightColor(R.color.primary_color);
        notificationManager.createNotificationChannel(notificationChannelD);
        NotificationChannel notificationChannelY = AbstractC1381rx.y(getString(R.string.channel_name_status));
        notificationChannelY.setDescription(getString(R.string.channel_description_status));
        notificationChannelY.enableLights(true);
        notificationChannelY.setLightColor(R.color.primary_color);
        notificationManager.createNotificationChannel(notificationChannelY);
        NotificationChannel notificationChannelB = AbstractC1381rx.B(getString(R.string.channel_name_userreq));
        notificationChannelB.setDescription(getString(R.string.channel_description_userreq));
        notificationChannelB.enableVibration(true);
        notificationChannelB.setLightColor(R.color.primary_color);
        notificationManager.createNotificationChannel(notificationChannelB);
    }

    public final void c() {
        String message;
        try {
            NetworkInfo activeNetworkInfo = this.c.getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                message = "not connected";
            } else {
                String subtypeName = activeNetworkInfo.getSubtypeName();
                String str = "";
                if (subtypeName == null) {
                    subtypeName = "";
                }
                String extraInfo = activeNetworkInfo.getExtraInfo();
                if (extraInfo != null) {
                    str = extraInfo;
                }
                message = String.format("%2$s %4$s to %1$s %3$s", activeNetworkInfo.getTypeName(), activeNetworkInfo.getDetailedState(), str, subtypeName);
            }
        } catch (Exception e) {
            message = e.getMessage();
        }
        SkStatus.logInfo(message);
    }

    public final void d(String str, String str2, String str3, ConnectionStatus connectionStatus) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int i = Iz.a[connectionStatus.ordinal()] != 1 ? R.drawable.ic_connecting : R.drawable.ic_connected;
        NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 26 && i2 < 28) {
            new Notification.Builder(this);
        } else {
            a();
            AbstractC1381rx.q(this);
        }
        Notification.Builder ongoing = new Notification.Builder(this).setContentTitle(getString(R.string.app)).setOnlyAlertOnce(true).setOngoing(true);
        Intent intent = new Intent(this, (Class<?>) MainReceiver.class);
        intent.setAction("sshTunnelServiceRestsrt");
        ongoing.addAction(R.drawable.ic_duration, getString(R.string.reconnect), PendingIntent.getBroadcast(this, 0, intent, 335544320));
        ongoing.setCategory("service");
        ongoing.setLocalOnly(true);
        int i3 = str3.equals("openvpn_bg") ? -2 : str3.equals("openvpn_userreq") ? 2 : 0;
        ongoing.setSmallIcon(i);
        ongoing.setContentText(str);
        ongoing.setContentIntent(PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) OpenVPNClient.class), 201326592));
        if (i3 != 0) {
            try {
                ongoing.getClass().getMethod("setPriority", Integer.TYPE).invoke(ongoing, Integer.valueOf(i3));
                ongoing.getClass().getMethod("setUsesChronometer", Boolean.TYPE).invoke(ongoing, Boolean.TRUE);
            } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException e) {
                SkStatus.logException(e);
            }
        }
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 26) {
            ongoing.setChannelId(str3);
        }
        if (str2 != null && !str2.equals("")) {
            ongoing.setTicker(str2);
        }
        Notification notificationBuild = ongoing.build();
        int iHashCode = str3.hashCode();
        notificationManager.notify(iHashCode, notificationBuild);
        if (i4 >= 34) {
            startForeground(iHashCode, notificationBuild, 1073741824);
        } else {
            startForeground(iHashCode, notificationBuild);
        }
        String str4 = this.f;
        if (str4 != null && !str3.equals(str4)) {
            notificationManager.cancel(this.f.hashCode());
        }
        this.f = str3;
    }

    public final void e() {
        q = new PsiphonTunnelManagerThread(this.b, this);
        o = new Date().getTime();
        Thread thread = new Thread(q);
        p = thread;
        thread.start();
        SkStatus.logInfo(R.string.tunnel_start, new Object[0]);
    }

    public final synchronized void f() {
        try {
            o = 0L;
            PsiphonTunnelManagerThread psiphonTunnelManagerThread = q;
            if (psiphonTunnelManagerThread != null) {
                psiphonTunnelManagerThread.stopAll();
                c();
                Thread thread = p;
                if (thread != null) {
                    thread.interrupt();
                    SkStatus.logInfo(R.string.tunnel_stop, new Object[0]);
                }
                q = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.d;
    }

    @Override // android.app.Service
    public final void onCreate() {
        Log.i("PsiphonDNSService", "onCreate");
        super.onCreate();
        this.b = new Handler();
        this.c = (ConnectivityManager) getSystemService("connectivity");
        if (this.a == null) {
            this.a = (NotificationManager) getSystemService("notification");
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        Log.i("PsiphonDNSService", "onDestroy");
        super.onDestroy();
        f();
        Jz jz = this.e;
        if (jz != null) {
            jz.b = true;
        }
        try {
            unregisterReceiver(this.n);
        } catch (IllegalArgumentException unused) {
        }
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                this.c.unregisterNetworkCallback(this.m);
            }
        } catch (IllegalArgumentException unused2) {
        }
        SkStatus.removeStateListener(this);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Log.i("PsiphonDNSService", "onStartCommand");
        if (Build.VERSION.SDK_INT >= 24) {
            this.c.registerDefaultNetworkCallback(this.m);
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(t);
        intentFilter.addAction(s);
        AbstractC0620dc.registerReceiver(this, this.n, intentFilter, 2);
        SkStatus.addStateListener(this);
        Jz jz = new Jz(0);
        jz.b = false;
        jz.c = 1000L;
        this.e = jz;
        new Thread(this.e, "Status Poller").start();
        if (intent != null && "com.mxtunnel.pro.vpn:startTunnel".equals(intent.getAction())) {
            return 2;
        }
        String string = getString(SkStatus.getLocalizedState(SkStatus.getLastState()));
        d(string, string, "openvpn_newstat", ConnectionStatus.LEVEL_START);
        new Thread(new W4(this, 19)).start();
        return 2;
    }

    @Override // rased.vpn.app.service.vpn.logger.SkStatus.StateListener
    public final void updateState(String str, String str2, int i, ConnectionStatus connectionStatus, Intent intent) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (p == null) {
            return;
        }
        String str3 = connectionStatus == ConnectionStatus.LEVEL_CONNECTED ? "openvpn_userreq" : "openvpn_newstat";
        String string = getString(SkStatus.getLocalizedState(SkStatus.getLastState()));
        d(string, string, str3, connectionStatus);
    }
}