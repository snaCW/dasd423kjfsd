package rased.vpn.app.activities;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.widget.Toast;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.mxtunnel.pro.R;
import defpackage.AbstractActivityC0432a2;
import defpackage.Ax;
import defpackage.C0963k1;
import defpackage.C1122n1;
import defpackage.C1805zx;
import defpackage.CN;
import defpackage.Cx;
import defpackage.Ex;
import defpackage.FN;
import defpackage.InterfaceC0395Xo;
import defpackage.RunnableC1703y0;
import defpackage.ServiceConnectionC1170nx;
import defpackage.Vw;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import org.json.JSONArray;
import org.json.JSONObject;
import org.lsposed.lsparanoid.Deobfuscator$MHRTUNNELVPN$app;
import rased.vpn.app.service.InjectorService;
import rased.vpn.app.service.OpenVPNService;

/* loaded from: classes2.dex */
public abstract class a extends AbstractActivityC0432a2 implements InterfaceC0395Xo, Ax {
    public static final /* synthetic */ int f = 0;
    public InjectorService d;
    public OpenVPNService b = null;
    public final ServiceConnectionC1170nx c = new ServiceConnectionC1170nx(this, 0);
    public final ServiceConnectionC1170nx e = new ServiceConnectionC1170nx(this, 1);

    static {
        Deobfuscator$MHRTUNNELVPN$app.getString(-56197935194333L);
    }

    public static String t(FileInputStream fileInputStream) throws IOException {
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
            char[] cArr = new char[UserVerificationMethods.USER_VERIFY_ALL];
            while (true) {
                int i = bufferedReader.read(cArr, 0, UserVerificationMethods.USER_VERIFY_ALL);
                if (i <= 0) {
                    break;
                }
                sb.append(cArr, 0, i);
            }
        } catch (Exception unused) {
        }
        return sb.toString();
    }

    public PendingIntent c(int i) {
        return null;
    }

    public void d() {
    }

    public final void k() {
        Log.d(Deobfuscator$MHRTUNNELVPN$app.getString(-48948030398685L), Deobfuscator$MHRTUNNELVPN$app.getString(-49025339810013L));
        OpenVPNService openVPNService = this.b;
        if (openVPNService != null) {
            ArrayDeque arrayDeque = openVPNService.b;
            arrayDeque.remove(this);
            Log.d(Deobfuscator$MHRTUNNELVPN$app.getString(-84965626142941L), String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-85030050652381L), Integer.valueOf(arrayDeque.size())));
            unbindService(this.c);
            this.b = null;
        }
    }

    public final void l(boolean z) {
        OpenVPNService openVPNService = this.b;
        if (openVPNService != null) {
            openVPNService.f(z ? 16 : 0, Deobfuscator$MHRTUNNELVPN$app.getString(-85743015223517L), null, null, this);
        }
    }

    public final JSONObject m() {
        File file = new File(getFilesDir().getAbsolutePath() + Deobfuscator$MHRTUNNELVPN$app.getString(-48634497786077L));
        try {
            return file.exists() ? new JSONObject(CN.u(t(new FileInputStream(file)))) : new JSONObject(CN.u(CN.R(getApplicationContext(), Deobfuscator$MHRTUNNELVPN$app.getString(-48681742426333L))));
        } catch (Exception e) {
            v(Deobfuscator$MHRTUNNELVPN$app.getString(-48724692099293L) + e.getMessage());
            return null;
        }
    }

    public final JSONArray n() {
        try {
            return m().getJSONArray(Deobfuscator$MHRTUNNELVPN$app.getString(-48754756870365L));
        } catch (Exception unused) {
            return null;
        }
    }

    public final boolean o() {
        OpenVPNService openVPNService = this.b;
        return openVPNService != null && openVPNService.a;
    }

    @Override // androidx.fragment.app.q, defpackage.AbstractActivityC0237Oa, defpackage.AbstractActivityC0221Na, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            FN.a(getApplicationContext());
        } catch (IOException unused) {
        }
    }

    public final void p(String str, String str2, RunnableC1703y0 runnableC1703y0) {
        C1122n1 c1122n1 = new C1122n1(this);
        C0963k1 c0963k1 = (C0963k1) c1122n1.c;
        c0963k1.g = str2;
        c1122n1.f(R.string.ok, new Vw(runnableC1703y0, 5));
        if (str != null) {
            c0963k1.e = str;
        }
        c1122n1.g();
    }

    public void q() {
    }

    public final Ex r() {
        OpenVPNService openVPNService = this.b;
        if (openVPNService != null) {
            return openVPNService.i();
        }
        return null;
    }

    public final void s(int i, int i2) {
        startActivityForResult(new Intent(this, (Class<?>) FileDialog.class).putExtra(Deobfuscator$MHRTUNNELVPN$app.getString(-53745508868317L), Environment.getExternalStorageDirectory().getAbsolutePath()).putExtra(Deobfuscator$MHRTUNNELVPN$app.getString(-53792753508573L), false).putExtra(Deobfuscator$MHRTUNNELVPN$app.getString(-53857178018013L), 1).putExtra(Deobfuscator$MHRTUNNELVPN$app.getString(-53921602527453L), false).putExtra(Deobfuscator$MHRTUNNELVPN$app.getString(-54024681742557L), u(i2)), i);
    }

    public final String u(int i) {
        return getResources().getString(i);
    }

    public void v(String str) {
        Toast.makeText(this, str, 1).show();
    }

    public final void w(boolean z) {
        Log.d(Deobfuscator$MHRTUNNELVPN$app.getString(-51576550383837L), Deobfuscator$MHRTUNNELVPN$app.getString(-51653859795165L));
        startService(new Intent(this, (Class<?>) OpenVPNService.class).setAction(Deobfuscator$MHRTUNNELVPN$app.getString(-51353212084445L)).putExtra(Deobfuscator$MHRTUNNELVPN$app.getString(-51477766136029L), z));
    }

    public void a(Cx cx) {
    }

    public void b(C1805zx c1805zx) {
    }
}