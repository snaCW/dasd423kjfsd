package rased.vpn.app.activities;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.appopen.AppOpenAd;
import defpackage.AbstractC1362re;
import defpackage.C0681ek;
import defpackage.InterfaceC0130Hf;
import defpackage.InterfaceC1164nr;
import defpackage.Rw;
import defpackage.Sw;
import defpackage.XC;
import defpackage.Xy;
import org.lsposed.lsparanoid.Deobfuscator$MHRTUNNELVPN$app;

/* loaded from: classes2.dex */
public class OpenVPNApplication extends Application implements Application.ActivityLifecycleCallbacks, InterfaceC0130Hf {
    public static Context d;
    public Sw a;
    public Activity b;
    public XC c;

    @Override // defpackage.InterfaceC0130Hf
    public final /* synthetic */ void a(InterfaceC1164nr interfaceC1164nr) {
    }

    @Override // defpackage.InterfaceC0130Hf
    public final void b(InterfaceC1164nr interfaceC1164nr) {
        Sw sw = this.a;
        Activity activity = this.b;
        int i = Sw.e;
        C0681ek c0681ek = new C0681ek(21);
        if (sw.c) {
            return;
        }
        AppOpenAd appOpenAd = sw.a;
        if (appOpenAd != null) {
            appOpenAd.setFullScreenContentCallback(new Rw(sw, c0681ek, activity));
            sw.c = true;
            sw.a.show(activity);
        } else {
            long j = sw.d.c.getLong(Deobfuscator$MHRTUNNELVPN$app.getString(-14274759418077L), 0L);
            if (j != 0 && (j == 0 || System.currentTimeMillis() < j + 3600000)) {
                return;
            }
            sw.a(activity);
        }
    }

    @Override // defpackage.InterfaceC0130Hf
    public final /* synthetic */ void e(InterfaceC1164nr interfaceC1164nr) {
    }

    @Override // defpackage.InterfaceC0130Hf
    public final /* synthetic */ void f(InterfaceC1164nr interfaceC1164nr) {
    }

    @Override // defpackage.InterfaceC0130Hf
    public final void g(InterfaceC1164nr interfaceC1164nr) {
    }

    @Override // defpackage.InterfaceC0130Hf
    public final /* synthetic */ void h(InterfaceC1164nr interfaceC1164nr) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (this.a.c) {
            return;
        }
        this.b = activity;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application
    public final void onCreate() {
        super.onCreate();
        registerActivityLifecycleCallbacks(this);
        d = getApplicationContext();
        this.c = new XC(this);
        MobileAds.initialize(this);
        Xy.o.f.a(this);
        this.a = new Sw(this);
        AbstractC1362re.i(getApplicationContext());
    }
}