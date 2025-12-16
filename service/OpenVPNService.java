package rased.vpn.app.service;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.net.VpnService;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.SystemClock;
import android.util.Log;
import com.mxtunnel.pro.R;
import defpackage.AbstractC1306qa;
import defpackage.AbstractC1400sF;
import defpackage.Ax;
import defpackage.Bx;
import defpackage.Bz;
import defpackage.C0672eb;
import defpackage.C0699f1;
import defpackage.C0885ib;
import defpackage.C1257pe;
import defpackage.C1382ry;
import defpackage.C1593vx;
import defpackage.C1699xx;
import defpackage.C1805zx;
import defpackage.CN;
import defpackage.Cx;
import defpackage.D2;
import defpackage.Dx;
import defpackage.Ex;
import defpackage.Fx;
import defpackage.InterfaceC0557cK;
import defpackage.InterfaceC1276px;
import defpackage.M7;
import defpackage.RunnableC1329qx;
import defpackage.RunnableC1434sx;
import defpackage.XC;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Timer;
import java.util.TreeMap;
import net.openvpn.ovpn3.ClientAPI_Config;
import net.openvpn.ovpn3.ClientAPI_EvalConfig;
import net.openvpn.ovpn3.ClientAPI_MergeConfig;
import net.openvpn.ovpn3.ClientAPI_OpenVPNClient;
import net.openvpn.ovpn3.ClientAPI_Status;
import net.openvpn.ovpn3.ClientAPI_TransportStats;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.lsposed.lsparanoid.Deobfuscator$MHRTUNNELVPN$app;
import rased.vpn.app.activities.a;

/* loaded from: classes2.dex */
public class OpenVPNService extends VpnService implements InterfaceC0557cK, Handler.Callback, InterfaceC1276px {
    public static final /* synthetic */ int F = 0;
    public C0672eb A;
    public Timer B;
    public boolean C;
    public final boolean D;
    public final String[] E;
    public boolean a = false;
    public final ArrayDeque b = new ArrayDeque();
    public Dx c;
    public boolean d;
    public HashMap e;
    public C1805zx f;
    public C1805zx m;
    public final ArrayDeque n;
    public final Bx o;
    public C0699f1 p;
    public Handler q;
    public Notification.Builder r;
    public RunnableC1329qx s;
    public C1382ry t;
    public Ex u;
    public C1257pe v;
    public D2 w;
    public boolean x;
    public long y;
    public NotificationManager z;

    static {
        Deobfuscator$MHRTUNNELVPN$app.getString(-94607827722461L);
        Deobfuscator$MHRTUNNELVPN$app.getString(-94689432101085L);
        Deobfuscator$MHRTUNNELVPN$app.getString(-94788216348893L);
        Deobfuscator$MHRTUNNELVPN$app.getString(-94899885498589L);
        Deobfuscator$MHRTUNNELVPN$app.getString(-95041619419357L);
        Deobfuscator$MHRTUNNELVPN$app.getString(-95166173470941L);
        Deobfuscator$MHRTUNNELVPN$app.getString(-95307907391709L);
        Deobfuscator$MHRTUNNELVPN$app.getString(-95518360789213L);
        Deobfuscator$MHRTUNNELVPN$app.getString(-95660094709981L);
        Deobfuscator$MHRTUNNELVPN$app.getString(-95849073271005L);
        Deobfuscator$MHRTUNNELVPN$app.getString(-95926382682333L);
        System.loadLibrary(Deobfuscator$MHRTUNNELVPN$app.getString(-95990807191773L));
    }

    public OpenVPNService() {
        new SimpleDateFormat(Deobfuscator$MHRTUNNELVPN$app.getString(-68601800745181L));
        this.n = new ArrayDeque();
        this.o = new Bx(this);
        this.x = false;
        this.y = 0L;
        this.C = false;
        this.D = true;
        this.E = new String[]{Deobfuscator$MHRTUNNELVPN$app.getString(-68657635320029L), Deobfuscator$MHRTUNNELVPN$app.getString(-68777894404317L), Deobfuscator$MHRTUNNELVPN$app.getString(-68872383684829L), Deobfuscator$MHRTUNNELVPN$app.getString(-68996937736413L), Deobfuscator$MHRTUNNELVPN$app.getString(-69125786755293L), Deobfuscator$MHRTUNNELVPN$app.getString(-69224571003101L), Deobfuscator$MHRTUNNELVPN$app.getString(-69297585447133L), Deobfuscator$MHRTUNNELVPN$app.getString(-69357714989277L), Deobfuscator$MHRTUNNELVPN$app.getString(-69439319367901L), Deobfuscator$MHRTUNNELVPN$app.getString(-69555283484893L), Deobfuscator$MHRTUNNELVPN$app.getString(-69641182830813L), Deobfuscator$MHRTUNNELVPN$app.getString(-69731377144029L), Deobfuscator$MHRTUNNELVPN$app.getString(-69834456359133L), Deobfuscator$MHRTUNNELVPN$app.getString(-69928945639645L), Deobfuscator$MHRTUNNELVPN$app.getString(-70032024854749L), Deobfuscator$MHRTUNNELVPN$app.getString(-70113629233373L), Deobfuscator$MHRTUNNELVPN$app.getString(-70186643677405L), Deobfuscator$MHRTUNNELVPN$app.getString(-70298312827101L), Deobfuscator$MHRTUNNELVPN$app.getString(-70409981976797L), Deobfuscator$MHRTUNNELVPN$app.getString(-70500176290013L), Deobfuscator$MHRTUNNELVPN$app.getString(-70598960537821L), Deobfuscator$MHRTUNNELVPN$app.getString(-70654795112669L), Deobfuscator$MHRTUNNELVPN$app.getString(-70766464262365L), Deobfuscator$MHRTUNNELVPN$app.getString(-70873838444765L), Deobfuscator$MHRTUNNELVPN$app.getString(-70959737790685L), Deobfuscator$MHRTUNNELVPN$app.getString(-71062817005789L), Deobfuscator$MHRTUNNELVPN$app.getString(-71157306286301L), Deobfuscator$MHRTUNNELVPN$app.getString(-71277565370589L), Deobfuscator$MHRTUNNELVPN$app.getString(-71380644585693L), Deobfuscator$MHRTUNNELVPN$app.getString(-71470838898909L), Deobfuscator$MHRTUNNELVPN$app.getString(-71569623146717L), Deobfuscator$MHRTUNNELVPN$app.getString(-71659817459933L), Deobfuscator$MHRTUNNELVPN$app.getString(-71780076544221L), Deobfuscator$MHRTUNNELVPN$app.getString(-71831616151773L), Deobfuscator$MHRTUNNELVPN$app.getString(-71964760137949L), Deobfuscator$MHRTUNNELVPN$app.getString(-72115083993309L), Deobfuscator$MHRTUNNELVPN$app.getString(-72209573273821L), Deobfuscator$MHRTUNNELVPN$app.getString(-72316947456221L), Deobfuscator$MHRTUNNELVPN$app.getString(-72411436736733L), Deobfuscator$MHRTUNNELVPN$app.getString(-72493041115357L), Deobfuscator$MHRTUNNELVPN$app.getString(-72647659938013L), Deobfuscator$MHRTUNNELVPN$app.getString(-72772213989597L), Deobfuscator$MHRTUNNELVPN$app.getString(-72870998237405L), Deobfuscator$MHRTUNNELVPN$app.getString(-72982667387101L), Deobfuscator$MHRTUNNELVPN$app.getString(-73081451634909L), Deobfuscator$MHRTUNNELVPN$app.getString(-73210300653789L), Deobfuscator$MHRTUNNELVPN$app.getString(-73304789934301L), Deobfuscator$MHRTUNNELVPN$app.getString(-73420754051293L), Deobfuscator$MHRTUNNELVPN$app.getString(-73523833266397L), Deobfuscator$MHRTUNNELVPN$app.getString(-73652682285277L), Deobfuscator$MHRTUNNELVPN$app.getString(-73751466533085L), Deobfuscator$MHRTUNNELVPN$app.getString(-73867430650077L)};
    }

    public static String g(String str) {
        for (String str2 : str.split(Deobfuscator$MHRTUNNELVPN$app.getString(-81117335445725L))) {
            if (str2.toLowerCase().contains(Deobfuscator$MHRTUNNELVPN$app.getString(-81125925380317L))) {
                String[] strArrSplit = str2.split(Deobfuscator$MHRTUNNELVPN$app.getString(-81160285118685L));
                return strArrSplit.length >= 3 ? strArrSplit[2] : Deobfuscator$MHRTUNNELVPN$app.getString(-81168875053277L);
            }
        }
        return Deobfuscator$MHRTUNNELVPN$app.getString(-81190349889757L);
    }

    public static String n(long j) {
        String string;
        float f;
        float f2 = j;
        if (f2 >= 1.0E12f) {
            string = Deobfuscator$MHRTUNNELVPN$app.getString(-84201121964253L);
            f = 1.0995116E12f;
        } else if (f2 >= 1.0E9f) {
            string = Deobfuscator$MHRTUNNELVPN$app.getString(-84214006866141L);
            f = 1.0737418E9f;
        } else if (f2 >= 1000000.0f) {
            string = Deobfuscator$MHRTUNNELVPN$app.getString(-84226891768029L);
            f = 1048576.0f;
        } else {
            if (f2 < 1000.0f) {
                return String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-84252661571805L), Float.valueOf(f2));
            }
            string = Deobfuscator$MHRTUNNELVPN$app.getString(-84239776669917L);
            f = 1024.0f;
        }
        return String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-84274136408285L), Float.valueOf(f2 / f), string);
    }

    public final void a(String str, String str2) {
        ClientAPI_Config clientAPI_Config = new ClientAPI_Config();
        clientAPI_Config.setContent(str2);
        ClientAPI_EvalConfig clientAPI_EvalConfigEval_config_static = ClientAPI_OpenVPNClient.eval_config_static(clientAPI_Config);
        if (clientAPI_EvalConfigEval_config_static.getError()) {
            e(1, Deobfuscator$MHRTUNNELVPN$app.getString(-76989871874269L), String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-77075771220189L), str, clientAPI_EvalConfigEval_config_static.getMessage()));
        }
        Dx dx = new Dx(this, Deobfuscator$MHRTUNNELVPN$app.getString(-77110130958557L), str, false, clientAPI_EvalConfigEval_config_static);
        try {
            CN.m0(this, dx.b(), str2);
            String str3 = dx.g;
            this.w.p(Deobfuscator$MHRTUNNELVPN$app.getString(-77148785664221L), str3);
            this.w.p(Deobfuscator$MHRTUNNELVPN$app.getString(-77170260500701L), str3);
            m();
            f(0, Deobfuscator$MHRTUNNELVPN$app.getString(-77183145402589L), str3, str3, null);
        } catch (IOException unused) {
            e(1, Deobfuscator$MHRTUNNELVPN$app.getString(-77281929650397L), str);
        }
    }

    public final void b(a aVar) {
        ArrayDeque arrayDeque = this.b;
        arrayDeque.remove(aVar);
        arrayDeque.addFirst(aVar);
        Log.d(Deobfuscator$MHRTUNNELVPN$app.getString(-84759467712733L), String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-84823892222173L), Integer.valueOf(arrayDeque.size())));
    }

    public final void c(String str, Intent intent, boolean z) throws InterruptedException {
        if (!this.a) {
            d(str, intent, z);
            return;
        }
        this.C = false;
        p();
        new Handler().postDelayed(new RunnableC1434sx(this, str, intent, z), 2000L);
    }

    /* JADX WARN: Type inference failed for: r17v14 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v7 */
    public final boolean d(String str, Intent intent, boolean z) {
        boolean z2;
        boolean z3;
        Fx fx;
        ?? r17;
        Dx dx;
        boolean z4;
        String string;
        String strReplace;
        String strG;
        String strE;
        String strReplace2;
        String str2;
        boolean z5;
        StringBuilder sbO = AbstractC1400sF.o(str);
        sbO.append(Deobfuscator$MHRTUNNELVPN$app.getString(-79639866695901L));
        String stringExtra = intent.getStringExtra(sbO.toString());
        StringBuilder sbO2 = AbstractC1400sF.o(str);
        sbO2.append(Deobfuscator$MHRTUNNELVPN$app.getString(-79678521401565L));
        String stringExtra2 = intent.getStringExtra(sbO2.toString());
        StringBuilder sbO3 = AbstractC1400sF.o(str);
        sbO3.append(Deobfuscator$MHRTUNNELVPN$app.getString(-79734355976413L));
        String stringExtra3 = intent.getStringExtra(sbO3.toString());
        StringBuilder sbO4 = AbstractC1400sF.o(str);
        sbO4.append(Deobfuscator$MHRTUNNELVPN$app.getString(-79785895583965L));
        String stringExtra4 = intent.getStringExtra(sbO4.toString());
        StringBuilder sbO5 = AbstractC1400sF.o(str);
        sbO5.append(Deobfuscator$MHRTUNNELVPN$app.getString(-79854615060701L));
        String stringExtra5 = intent.getStringExtra(sbO5.toString());
        StringBuilder sbO6 = AbstractC1400sF.o(str);
        sbO6.append(Deobfuscator$MHRTUNNELVPN$app.getString(-79923334537437L));
        intent.getBooleanExtra(sbO6.toString(), false);
        String stringExtra6 = intent.getStringExtra(str + Deobfuscator$MHRTUNNELVPN$app.getString(-80035003687133L));
        StringBuilder sbO7 = AbstractC1400sF.o(str);
        sbO7.append(Deobfuscator$MHRTUNNELVPN$app.getString(-80069363425501L));
        String stringExtra7 = intent.getStringExtra(sbO7.toString());
        StringBuilder sbO8 = AbstractC1400sF.o(str);
        sbO8.append(Deobfuscator$MHRTUNNELVPN$app.getString(-80099428196573L));
        String stringExtra8 = intent.getStringExtra(sbO8.toString());
        StringBuilder sbO9 = AbstractC1400sF.o(str);
        sbO9.append(Deobfuscator$MHRTUNNELVPN$app.getString(-80125198000349L));
        String stringExtra9 = intent.getStringExtra(sbO9.toString());
        StringBuilder sbO10 = AbstractC1400sF.o(str);
        sbO10.append(Deobfuscator$MHRTUNNELVPN$app.getString(-80185327542493L));
        String strU = CN.u(intent.getStringExtra(sbO10.toString()));
        StringBuilder sbO11 = AbstractC1400sF.o(str);
        sbO11.append(Deobfuscator$MHRTUNNELVPN$app.getString(-80228277215453L));
        String strU2 = CN.u(intent.getStringExtra(sbO11.toString()));
        StringBuilder sbO12 = AbstractC1400sF.o(str);
        sbO12.append(Deobfuscator$MHRTUNNELVPN$app.getString(-80271226888413L));
        boolean booleanExtra = intent.getBooleanExtra(sbO12.toString(), false);
        StringBuilder sbO13 = AbstractC1400sF.o(str);
        sbO13.append(Deobfuscator$MHRTUNNELVPN$app.getString(-80339946365149L));
        String stringExtra10 = intent.getStringExtra(sbO13.toString());
        StringBuilder sbO14 = AbstractC1400sF.o(str);
        sbO14.append(Deobfuscator$MHRTUNNELVPN$app.getString(-80395780939997L));
        String stringExtra11 = intent.getStringExtra(sbO14.toString());
        StringBuilder sbO15 = AbstractC1400sF.o(str);
        sbO15.append(Deobfuscator$MHRTUNNELVPN$app.getString(-80438730612957L));
        String stringExtra12 = intent.getStringExtra(sbO15.toString());
        StringBuilder sbO16 = AbstractC1400sF.o(str);
        sbO16.append(Deobfuscator$MHRTUNNELVPN$app.getString(-80490270220509L));
        String stringExtra13 = intent.getStringExtra(sbO16.toString());
        i();
        Dx dxB = this.u.b(stringExtra);
        if (dxB != null) {
            z2 = true;
        } else {
            z2 = true;
            e(1, Deobfuscator$MHRTUNNELVPN$app.getString(-79145945456861L), stringExtra);
            dxB = null;
        }
        if (dxB == null) {
            return false;
        }
        if (stringExtra3 != null) {
            Fx fxC = dxB.c(z2);
            C1257pe c1257pe = this.v;
            fxC.getClass();
            if (z) {
                z3 = booleanExtra;
            } else {
                Bz bz = c1257pe.b(stringExtra3) ? null : (Bz) ((TreeMap) c1257pe.e).get(stringExtra3);
                if (bz != null) {
                    fxC.d = bz;
                    fxC.c = intent;
                    z3 = booleanExtra;
                    fxC.a = SystemClock.elapsedRealtime() + 120000;
                    if (!fxC.b) {
                        if (stringExtra4 == null || stringExtra5 == null) {
                            fxC.f = bz.g;
                            fxC.e = bz.d;
                        } else {
                            fxC.f = stringExtra4;
                            fxC.e = stringExtra5;
                        }
                    }
                } else {
                    z3 = booleanExtra;
                    fxC.d = null;
                    fxC.c = null;
                    fxC.a = 0L;
                    fxC.b = false;
                    fxC.f = null;
                    fxC.e = null;
                }
            }
            fx = fxC;
        } else {
            z3 = booleanExtra;
            dxB.j = null;
            fx = null;
        }
        String strB = dxB.b();
        String strE2 = this.A.e();
        try {
            String strR = CN.R(getApplicationContext(), Deobfuscator$MHRTUNNELVPN$app.getString(-80567579631837L));
            int iG = this.A.g();
            if (iG == 3 || iG == 5) {
                C0672eb c0672eb = this.A;
                try {
                    c0672eb.getClass();
                    strE2 = String.valueOf(Integer.parseInt(c0672eb.a.getString(Deobfuscator$MHRTUNNELVPN$app.getString(-179768439267549L), Deobfuscator$MHRTUNNELVPN$app.getString(-179807093973213L))));
                } catch (IOException unused) {
                    dx = dxB;
                    z4 = false;
                    dxB = dx;
                    r17 = z4;
                    Object[] objArr = new Object[2];
                    objArr[r17] = dxB.f;
                    objArr[1] = strB;
                    e(1, Deobfuscator$MHRTUNNELVPN$app.getString(-80941241786589L), String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-81018551197917L), objArr));
                    return r17;
                }
            }
            String strReplace3 = strR.replace(g(strR), strE2);
            String[] strArrSplit = strReplace3.split(Deobfuscator$MHRTUNNELVPN$app.getString(-81044321001693L));
            int length = strArrSplit.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    string = Deobfuscator$MHRTUNNELVPN$app.getString(-81095860609245L);
                    break;
                }
                String str3 = strArrSplit[i];
                String[] strArr = strArrSplit;
                if (str3.toLowerCase().contains(Deobfuscator$MHRTUNNELVPN$app.getString(-81052910936285L))) {
                    string = str3.split(Deobfuscator$MHRTUNNELVPN$app.getString(-81087270674653L))[1];
                    break;
                }
                i++;
                strArrSplit = strArr;
            }
            C0672eb c0672eb2 = this.A;
            c0672eb2.getClass();
            boolean z6 = false;
            try {
                if (c0672eb2.a.getBoolean(Deobfuscator$MHRTUNNELVPN$app.getString(-178003207708893L), false) && this.A.g() == 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.A.d());
                    sb.append(Deobfuscator$MHRTUNNELVPN$app.getString(-80619119239389L));
                    sb.append(this.A.e());
                    sb.append(Deobfuscator$MHRTUNNELVPN$app.getString(-80627709173981L));
                    C0672eb c0672eb3 = this.A;
                    c0672eb3.getClass();
                    sb.append(c0672eb3.a.getString(Deobfuscator$MHRTUNNELVPN$app.getString(-178329625223389L), Deobfuscator$MHRTUNNELVPN$app.getString(-178372574896349L)));
                    String strReplace4 = strReplace3.replace(string, sb.toString());
                    String strReplace5 = strReplace4.replace(g(strReplace4), this.A.e());
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(strReplace5);
                    String string2 = Deobfuscator$MHRTUNNELVPN$app.getString(-80636299108573L);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(Deobfuscator$MHRTUNNELVPN$app.getString(-80743673290973L));
                    sb3.append(this.A.c());
                    sb3.append(Deobfuscator$MHRTUNNELVPN$app.getString(-80747968258269L));
                    C0672eb c0672eb4 = this.A;
                    c0672eb4.getClass();
                    sb3.append(c0672eb4.a.getString(Deobfuscator$MHRTUNNELVPN$app.getString(-180245180637405L), Deobfuscator$MHRTUNNELVPN$app.getString(-180292425277661L)));
                    sb3.append(Deobfuscator$MHRTUNNELVPN$app.getString(-80756558192861L));
                    sb2.append(String.format(string2, sb3.toString()));
                    strReplace2 = sb2.toString();
                } else {
                    if (this.A.g() == 6) {
                        strReplace = strReplace3.replace(string, this.A.d());
                        strG = g(strReplace);
                        C0672eb c0672eb5 = this.A;
                        c0672eb5.getClass();
                        strE = c0672eb5.a.getString(Deobfuscator$MHRTUNNELVPN$app.getString(-179991777566941L), Deobfuscator$MHRTUNNELVPN$app.getString(-180030432272605L));
                    } else {
                        strReplace = strReplace3.replace(string, this.A.d());
                        strG = g(strReplace);
                        strE = this.A.e();
                    }
                    strReplace2 = strReplace.replace(strG, strE);
                }
                str2 = strReplace2;
                String string3 = Deobfuscator$MHRTUNNELVPN$app.getString(-80765148127453L);
                Object[] objArr2 = new Object[1];
                z6 = false;
                objArr2[0] = Integer.valueOf(str2.length());
                try {
                    Log.d(string3, String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-80829572636893L), objArr2));
                    z5 = z3;
                    dx = dxB;
                    z4 = false;
                } catch (IOException unused2) {
                    r17 = 0;
                    Object[] objArr3 = new Object[2];
                    objArr3[r17] = dxB.f;
                    objArr3[1] = strB;
                    e(1, Deobfuscator$MHRTUNNELVPN$app.getString(-80941241786589L), String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-81018551197917L), objArr3));
                    return r17;
                }
            } catch (IOException unused3) {
                dx = dxB;
                z4 = z6;
            }
        } catch (IOException unused4) {
            r17 = 0;
        }
        try {
            return o(dxB, str2, stringExtra2, fx, stringExtra6, stringExtra7, stringExtra8, stringExtra9, strU, strU2, z5, stringExtra10, stringExtra11, stringExtra12, stringExtra13);
        } catch (IOException unused5) {
            dxB = dx;
            r17 = z4;
            Object[] objArr32 = new Object[2];
            objArr32[r17] = dxB.f;
            objArr32[1] = strB;
            e(1, Deobfuscator$MHRTUNNELVPN$app.getString(-80941241786589L), String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-81018551197917L), objArr32));
            return r17;
        }
    }

    public final void e(int i, String str, String str2) {
        f(i, str, str2, null, null);
    }

    public final void f(int i, String str, String str2, String str3, Ax ax) {
        C1699xx c1699xx = (C1699xx) this.e.get(str);
        C1805zx c1805zx = new C1805zx();
        int i2 = i | 2;
        c1805zx.b = i2;
        if (c1699xx != null) {
            c1805zx.h = c1699xx.d;
            c1805zx.f = c1699xx.c;
            c1805zx.i = c1699xx.e;
            c1805zx.c = c1699xx.b;
            c1805zx.j = ax;
            c1805zx.b = i2 | c1699xx.a;
        } else {
            c1805zx.i = R.string.unknown;
            if (this.a) {
                this.s.reconnect(1);
            }
        }
        c1805zx.e = str;
        if (str2 != null) {
            c1805zx.d = str2;
        } else {
            c1805zx.d = Deobfuscator$MHRTUNNELVPN$app.getString(-86589123780829L);
        }
        if ((c1805zx.b & 4) != 0) {
            c1805zx.a = SystemClock.elapsedRealtime() + 60000;
        }
        c1805zx.g = str3;
        Handler handler = this.q;
        handler.sendMessage(handler.obtainMessage(1, c1805zx));
    }

    public final C1593vx h() {
        C1593vx c1593vx = new C1593vx();
        ClientAPI_TransportStats clientAPI_TransportStatsTransport_stats = this.s.transport_stats();
        c1593vx.d = -1;
        if (this.a) {
            int iElapsedRealtime = ((int) (SystemClock.elapsedRealtime() - this.y)) / 1000;
            c1593vx.c = iElapsedRealtime;
            if (iElapsedRealtime < 0) {
                c1593vx.c = 0;
            }
            c1593vx.a = clientAPI_TransportStatsTransport_stats.getBytesIn();
            c1593vx.b = clientAPI_TransportStatsTransport_stats.getBytesOut();
            int lastPacketReceived = clientAPI_TransportStatsTransport_stats.getLastPacketReceived();
            if (lastPacketReceived >= 0) {
                c1593vx.d = lastPacketReceived >> 10;
            }
        } else {
            c1593vx.c = 0;
            c1593vx.a = 0L;
            c1593vx.b = 0L;
        }
        return c1593vx;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00da A[PHI: r7
      0x00da: PHI (r7v27 Dx) = (r7v22 Dx), (r7v28 Dx) binds: [B:51:0x0120, B:29:0x00d8] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean handleMessage(android.os.Message r19) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 801
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rased.vpn.app.service.OpenVPNService.handleMessage(android.os.Message):boolean");
    }

    public final Ex i() {
        if (this.u == null) {
            m();
        }
        return this.u;
    }

    public final boolean j(String str, String str2, boolean z) {
        if (AbstractC1306qa.B(str2)) {
            if ((str2 != null ? new File(str2).getParent() : null) == null) {
                if (z) {
                    ClientAPI_MergeConfig clientAPI_MergeConfigMerge_config_string_static = ClientAPI_OpenVPNClient.merge_config_string_static(str);
                    String str3 = Deobfuscator$MHRTUNNELVPN$app.getString(-76379986518237L) + clientAPI_MergeConfigMerge_config_string_static.getStatus();
                    if (!str3.equals(Deobfuscator$MHRTUNNELVPN$app.getString(-76418641223901L))) {
                        e(1, str3, clientAPI_MergeConfigMerge_config_string_static.getErrorText());
                        return false;
                    }
                    str = clientAPI_MergeConfigMerge_config_string_static.getProfileContent();
                }
                ClientAPI_Config clientAPI_Config = new ClientAPI_Config();
                clientAPI_Config.setContent(str);
                ClientAPI_EvalConfig clientAPI_EvalConfigEval_config_static = ClientAPI_OpenVPNClient.eval_config_static(clientAPI_Config);
                if (clientAPI_EvalConfigEval_config_static.getError()) {
                    e(1, Deobfuscator$MHRTUNNELVPN$app.getString(-76513130504413L), String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-76599029850333L), str2, clientAPI_EvalConfigEval_config_static.getMessage()));
                    return false;
                }
                Dx dx = new Dx(this, Deobfuscator$MHRTUNNELVPN$app.getString(-76633389588701L), str2, false, clientAPI_EvalConfigEval_config_static);
                try {
                    CN.m0(this, dx.b(), str);
                    String str4 = dx.g;
                    this.w.p(Deobfuscator$MHRTUNNELVPN$app.getString(-76672044294365L), str4);
                    this.w.p(Deobfuscator$MHRTUNNELVPN$app.getString(-76693519130845L), str4);
                    m();
                    f(0, Deobfuscator$MHRTUNNELVPN$app.getString(-76706404032733L), str4, str4, null);
                    return true;
                } catch (IOException unused) {
                    e(1, Deobfuscator$MHRTUNNELVPN$app.getString(-76805188280541L), str2);
                    return false;
                }
            }
        }
        e(1, Deobfuscator$MHRTUNNELVPN$app.getString(-76891087626461L), str2);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x013d A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k(defpackage.Cx r6) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rased.vpn.app.service.OpenVPNService.k(Cx):void");
    }

    public final void l(String str) {
        Cx cx = new Cx();
        cx.a = str;
        k(cx);
    }

    public final void m() {
        Ex ex = new Ex(this);
        try {
            Ex.a(ex, Deobfuscator$MHRTUNNELVPN$app.getString(-85171784573149L));
            Ex.a(ex, Deobfuscator$MHRTUNNELVPN$app.getString(-85206144311517L));
            Collections.sort(ex, new M7(6));
        } catch (IOException unused) {
        }
        Log.d(Deobfuscator$MHRTUNNELVPN$app.getString(-85244799017181L), Deobfuscator$MHRTUNNELVPN$app.getString(-85309223526621L));
        Iterator<E> it = ex.iterator();
        while (it.hasNext()) {
            Log.d(Deobfuscator$MHRTUNNELVPN$app.getString(-85412302741725L), String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-85476727251165L), ((Dx) it.next()).toString()));
        }
        this.u = ex;
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x00f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0208  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean o(defpackage.Dx r21, java.lang.String r22, java.lang.String r23, defpackage.Fx r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, boolean r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, java.lang.String r35) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1010
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rased.vpn.app.service.OpenVPNService.o(Dx, java.lang.String, java.lang.String, Fx, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String):boolean");
    }

    @Override // android.net.VpnService, android.app.Service
    public final IBinder onBind(Intent intent) {
        if (intent == null || !intent.getAction().equals(Deobfuscator$MHRTUNNELVPN$app.getString(-84308496146653L))) {
            Log.d(Deobfuscator$MHRTUNNELVPN$app.getString(-84407280394461L), String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-84471704903901L), intent));
            return super.onBind(intent);
        }
        Log.d(Deobfuscator$MHRTUNNELVPN$app.getString(-84596258955485L), String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-84660683464925L), intent));
        return this.o;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        Log.d(Deobfuscator$MHRTUNNELVPN$app.getString(-74365646856413L), Deobfuscator$MHRTUNNELVPN$app.getString(-74430071365853L));
        this.q = new Handler(this);
        this.z = (NotificationManager) getSystemService(Deobfuscator$MHRTUNNELVPN$app.getString(-74558920384733L));
        HashMap map = new HashMap();
        this.e = map;
        map.put(Deobfuscator$MHRTUNNELVPN$app.getString(-90776716894429L), new C1699xx(R.string.reconnecting, 2131230886, 20, 2, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-90832551469277L), new C1699xx(R.string.resolve, 2131230886, 30, 1, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-90866911207645L), new C1699xx(R.string.wait_proxy, 2131230886, 40, 1, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-90914155847901L), new C1699xx(R.string.wait, 2131230886, 50, 1, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-90935630684381L), new C1699xx(R.string.connecting, 2131230886, 60, 1, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-90982875324637L), new C1699xx(R.string.get_config, 2131230886, 70, 1, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-91030119964893L), new C1699xx(R.string.assign_ip, 2131230886, 80, 1, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-91073069637853L), new C1699xx(R.string.add_routes, 2131230886, 90, 1, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-91120314278109L), new C1699xx(R.string.connected, 2131230885, 100, 3, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-91163263951069L), new C1699xx(R.string.disconnected, 2131230899, 0, 2, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-91219098525917L), new C1699xx(R.string.auth_failed, 2131230904, 0, 3, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-91270638133469L), new C1699xx(R.string.pem_password_fail, 2131230904, 0, 3, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-91347947544797L), new C1699xx(R.string.cert_verify_fail, 2131230904, 0, 3, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-91420961988829L), new C1699xx(R.string.tls_version_min, 2131230904, 0, 3, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-91489681465565L), new C1699xx(R.string.dynamic_challenge, 2131230904, 0, 2, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-91566990876893L), new C1699xx(R.string.tun_setup_failed, 2131230904, 0, 3, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-91640005320925L), new C1699xx(R.string.tun_iface_create, 2131230904, 0, 3, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-91713019764957L), new C1699xx(R.string.tap_not_supported, 2131230904, 0, 3, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-91790329176285L), new C1699xx(R.string.profile_not_found, 2131230904, 0, 3, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-91867638587613L), new C1699xx(R.string.config_file_parse_error, 2131230904, 0, 3, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-91970717802717L), new C1699xx(R.string.need_creds_error, 2131230904, 0, 3, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-92043732246749L), new C1699xx(R.string.creds_error, 2131230904, 0, 3, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-92095271854301L), new C1699xx(R.string.connection_timeout, 2131230904, 0, 3, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-92176876232925L), new C1699xx(R.string.inactive_timeout, 2131230904, 0, 3, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-92249890676957L), new C1699xx(R.string.info_msg, 2131231177, 0, 0, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-92271365513437L), new C1699xx(R.string.warn_msg, 2131231177, 0, 0, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-92292840349917L), new C1699xx(R.string.proxy_need_creds, 2131230904, 0, 3, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-92365854793949L), new C1699xx(R.string.proxy_error, 2131230904, 0, 3, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-92417394401501L), new C1699xx(R.string.proxy_context_expired, 2131230904, 0, 3, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-92511883682013L), new C1699xx(R.string.epki_error, 2131230904, 0, 3, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-92559128322269L), new C1699xx(R.string.epki_invalid_alias, 2131230904, 0, 0, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-92640732700893L), new C1699xx(R.string.pause, 2131231171, 0, 3, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-92666502504669L), new C1699xx(R.string.resume, 2131230886, 0, 2, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-92696567275741L), new C1699xx(R.string.core_thread_active, 2131230886, 10, 1, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-92778171654365L), new C1699xx(R.string.core_thread_inactive, -1, 0, 0, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-92868365967581L), new C1699xx(R.string.core_thread_error, 2131230904, 0, 3, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-92945675378909L), new C1699xx(R.string.core_thread_abandoned, 2131230904, 0, 3, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-93040164659421L), new C1699xx(R.string.client_halt, 2131230904, 0, 3, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-93091704266973L), new C1699xx(R.string.client_restart, 2131230886, 0, 2, 0));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-93156128776413L), new C1699xx(R.string.profile_import_success, 2131231177, 0, 2, 44));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-93254913024221L), new C1699xx(R.string.profile_delete_success, 2131230890, 0, 2, 12));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-93353697272029L), new C1699xx(R.string.profile_delete_failed, 2131230904, 0, 2, 4));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-93448186552541L), new C1699xx(R.string.profile_parse_error, 2131230904, 0, 3, 4));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-93534085898461L), new C1699xx(R.string.profile_conflict, 2131230904, 0, 3, 4));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-93607100342493L), new C1699xx(R.string.profile_write_error, 2131230904, 0, 3, 4));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-93692999688413L), new C1699xx(R.string.profile_filename_error, 2131230904, 0, 3, 4));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-93791783936221L), new C1699xx(R.string.profile_rename_success, 2131231177, 0, 2, 12));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-93890568184029L), new C1699xx(R.string.profile_rename_failed, 2131230904, 0, 2, 4));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-93985057464541L), new C1699xx(R.string.profile_merge_exception, 2131230904, 0, 2, 4));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-94088136679645L), new C1699xx(R.string.profile_merge_ovpn_ext_fail, 2131230904, 0, 2, 4));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-94208395763933L), new C1699xx(R.string.profile_merge_ovpn_file_fail, 2131230904, 0, 2, 4));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-94332949815517L), new C1699xx(R.string.profile_merge_ref_fail, 2131230904, 0, 2, 4));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-94431734063325L), new C1699xx(R.string.profile_merge_multiple_ref_fail, 2131230904, 0, 2, 4));
        this.e.put(Deobfuscator$MHRTUNNELVPN$app.getString(-94569173016797L), new C1699xx(R.string.ui_reset, 2131231177, 0, 0, 8));
        C0699f1 c0699f1 = new C0699f1();
        c0699f1.e = this;
        c0699f1.c = null;
        c0699f1.b = this;
        Deobfuscator$MHRTUNNELVPN$app.getString(-61107082813661L);
        c0699f1.d = c0699f1.q();
        this.p = c0699f1;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(Deobfuscator$MHRTUNNELVPN$app.getString(-73927560192221L));
        intentFilter.addAction(Deobfuscator$MHRTUNNELVPN$app.getString(-74086473982173L));
        intentFilter.addAction(Deobfuscator$MHRTUNNELVPN$app.getString(-74223912935645L));
        C0699f1 c0699f12 = this.p;
        ConnectivityManager connectivityManagerR = c0699f12.r();
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(15).build();
        C0885ib c0885ib = new C0885ib(c0699f12, 0);
        c0699f12.a = c0885ib;
        connectivityManagerR.registerNetworkCallback(networkRequestBuild, c0885ib);
        this.t = new C1382ry(new XC(this));
        this.w = new D2(new XC(this));
        Log.i("JellyBeanHack", String.format("Build.VERSION.SDK_INT=%d", Integer.valueOf(Build.VERSION.SDK_INT)));
        C1257pe c1257pe = new C1257pe(getResources().getString(R.string.proxy_none));
        this.v = c1257pe;
        String string = Deobfuscator$MHRTUNNELVPN$app.getString(-74614754959581L);
        c1257pe.c = this;
        c1257pe.b = string;
        C1257pe c1257pe2 = this.v;
        c1257pe2.getClass();
        try {
            if (((String) c1257pe2.b) != null) {
                Context context = (Context) c1257pe2.c;
                String str = (String) c1257pe2.b;
                C1257pe c1257peG = C1257pe.g((String) c1257pe2.f, (JSONObject) new JSONTokener(CN.Y(context.openFileInput(str), str)).nextValue());
                c1257pe2.e = (TreeMap) c1257peG.e;
                c1257pe2.d = (String) c1257peG.d;
                c1257pe2.a = false;
            }
        } catch (IOException unused) {
            Log.d("ProxyList", "ProxyList.load: no proxy file present");
        } catch (Exception e) {
            Log.e("ProxyList", "ProxyList.load", e);
        }
    }

    @Override // android.app.Service
    public final void onDestroy() throws InterruptedException {
        Log.d(Deobfuscator$MHRTUNNELVPN$app.getString(-86267001233629L), Deobfuscator$MHRTUNNELVPN$app.getString(-86331425743069L));
        this.x = true;
        p();
        C0699f1 c0699f1 = this.p;
        c0699f1.r().unregisterNetworkCallback((C0885ib) c0699f1.a);
        super.onDestroy();
    }

    @Override // android.net.VpnService
    public final void onRevoke() throws InterruptedException {
        Log.d(Deobfuscator$MHRTUNNELVPN$app.getString(-86430209990877L), Deobfuscator$MHRTUNNELVPN$app.getString(-86494634500317L));
        p();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0145  */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int onStartCommand(android.content.Intent r10, int r11, int r12) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 1164
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rased.vpn.app.service.OpenVPNService.onStartCommand(android.content.Intent, int, int):int");
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        Log.d(Deobfuscator$MHRTUNNELVPN$app.getString(-86065137770717L), String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-86129562280157L), intent.toString()));
        return super.onUnbind(intent);
    }

    public final void p() throws InterruptedException {
        if (this.a) {
            this.s.stop();
            RunnableC1329qx runnableC1329qx = this.s;
            Thread thread = runnableC1329qx.c;
            if (thread != null) {
                try {
                    thread.join(5000L);
                } catch (InterruptedException unused) {
                }
                if (thread.isAlive()) {
                    ClientAPI_Status clientAPI_Status = new ClientAPI_Status();
                    clientAPI_Status.setError(true);
                    clientAPI_Status.setMessage("CORE_THREAD_ABANDONED");
                    runnableC1329qx.a(clientAPI_Status);
                }
            }
            Log.d(Deobfuscator$MHRTUNNELVPN$app.getString(-85880454176989L), Deobfuscator$MHRTUNNELVPN$app.getString(-85944878686429L));
        }
    }
}