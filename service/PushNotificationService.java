package rased.vpn.app.service;

import android.app.Notification;
import android.app.NotificationManager;
import android.os.Bundle;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.mxtunnel.pro.R;
import defpackage.AbstractC1381rx;
import defpackage.C0747fw;
import defpackage.C0763gB;
import defpackage.C0957jw;
import defpackage.C1417sg;
import defpackage.ServiceConnectionC0904iw;
import defpackage.Us;

/* loaded from: classes2.dex */
public class PushNotificationService extends FirebaseMessagingService {
    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void c(C0763gB c0763gB) {
        if (c0763gB.b == null) {
            Bundle bundle = c0763gB.a;
            if (Us.L(bundle)) {
                c0763gB.b = new C1417sg(new Us(bundle));
            }
        }
        C1417sg c1417sg = c0763gB.b;
        String str = c1417sg.a;
        if (c1417sg == null) {
            Bundle bundle2 = c0763gB.a;
            if (Us.L(bundle2)) {
                c0763gB.b = new C1417sg(new Us(bundle2));
            }
        }
        String str2 = c0763gB.b.b;
        ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(AbstractC1381rx.c());
        Notification.Builder autoCancel = AbstractC1381rx.b(this).setContentTitle(str).setContentText(str2).setSmallIcon(R.drawable.ic_app_icon_small).setAutoCancel(true);
        C0957jw c0957jw = new C0957jw(this);
        Notification notificationBuild = autoCancel.build();
        Bundle bundle3 = notificationBuild.extras;
        if (bundle3 == null || !bundle3.getBoolean("android.support.useSideChannel")) {
            c0957jw.b.notify(null, 1, notificationBuild);
            return;
        }
        C0747fw c0747fw = new C0747fw(getPackageName(), notificationBuild);
        synchronized (C0957jw.f) {
            try {
                if (C0957jw.g == null) {
                    C0957jw.g = new ServiceConnectionC0904iw(getApplicationContext());
                }
                C0957jw.g.b.obtainMessage(0, c0747fw).sendToTarget();
            } catch (Throwable th) {
                throw th;
            }
        }
        c0957jw.b.cancel(null, 1);
    }
}