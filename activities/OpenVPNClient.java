package rased.vpn.app.activities;

import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.Signature;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.VpnService;
import android.os.Build;
import android.os.CountDownTimer;
import android.os.Environment;
import android.os.Handler;
import android.os.SystemClock;
import android.security.KeyChain;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.internal.consent_sdk.zza;
import com.google.android.gms.internal.consent_sdk.zzj;
import com.mxtunnel.pro.R;
import defpackage.AbstractC0610dJ;
import defpackage.AbstractC1362re;
import defpackage.AbstractC1777zL;
import defpackage.Ax;
import defpackage.Bz;
import defpackage.C0013Aa;
import defpackage.C0357Vi;
import defpackage.C0500bG;
import defpackage.C0538c1;
import defpackage.C0587cx;
import defpackage.C0592d1;
import defpackage.C0640dx;
import defpackage.C0672eb;
import defpackage.C0854hx;
import defpackage.C0963k1;
import defpackage.C1084mG;
import defpackage.C1122n1;
import defpackage.C1140nJ;
import defpackage.C1257pe;
import defpackage.C1382ry;
import defpackage.C1593vx;
import defpackage.C1620wN;
import defpackage.C1661xB;
import defpackage.C1759z3;
import defpackage.C1805zx;
import defpackage.CN;
import defpackage.CountDownTimerC0905ix;
import defpackage.D2;
import defpackage.DialogC0054Cj;
import defpackage.DialogInterfaceOnClickListenerC0694ex;
import defpackage.DialogInterfaceOnClickListenerC1223ox;
import defpackage.Dx;
import defpackage.EnumC1064lx;
import defpackage.Ex;
import defpackage.InterfaceC0235No;
import defpackage.InterfaceC1087mJ;
import defpackage.InterfaceC1242pF;
import defpackage.InterfaceC1424sn;
import defpackage.InterfaceC1514uN;
import defpackage.InterfaceC1530un;
import defpackage.InterfaceC1567vN;
import defpackage.Kz;
import defpackage.M7;
import defpackage.N2;
import defpackage.P0;
import defpackage.Q0;
import defpackage.RunnableC0196Lh;
import defpackage.RunnableC1703y0;
import defpackage.Uw;
import defpackage.Vw;
import defpackage.W4;
import defpackage.WC;
import defpackage.Ww;
import defpackage.XC;
import defpackage.Zw;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.lsposed.lsparanoid.Deobfuscator$MHRTUNNELVPN$app;
import rased.vpn.app.service.InjectorService;
import rased.vpn.app.service.OpenVPNService;
import rased.vpn.app.service.PsiphonDNSService;
import rased.vpn.app.service.SocksDNSService;
import rased.vpn.app.service.XRayDNSService;
import rased.vpn.app.service.vpn.TunnelManagerHelper;
import rased.vpn.app.service.vpn.TunnelVpnManagerPsi;
import rased.vpn.app.service.vpn.VpnUtils;
import rased.vpn.app.service.vpn.logger.ConnectionStatus;
import rased.vpn.app.service.vpn.logger.SkStatus;
import rased.vpn.app.view.CircleProgressBar;
import xyz.hasnat.sweettoast.SweetToast;

/* loaded from: classes2.dex */
public class OpenVPNClient extends a implements View.OnClickListener, View.OnTouchListener, AdapterView.OnItemSelectedListener, TextView.OnEditorActionListener, InterfaceC1424sn, RadioGroup.OnCheckedChangeListener, InterfaceC1530un, InterfaceC0235No, InterfaceC1087mJ, TunnelVpnManagerPsi.SocksListener, SkStatus.StateListener, InterfaceC1242pF, Kz, InterfaceC1567vN, InterfaceC1514uN {
    public static final String O0;
    public static final String P0;
    public boolean A;
    public String A0;
    public TextView B;
    public boolean B0;
    public ScrollView C;
    public boolean C0;
    public EditText D;
    public Process D0;
    public View E;
    public File E0;
    public CheckBox F;
    public boolean F0;
    public EditText G;
    public boolean G0;
    public View H;
    public CheckBox H0;
    public CheckBox I;
    public XC I0;
    public View J;
    public WC J0;
    public C1382ry K;
    public ArrayList K0;
    public View L;
    public C0538c1 L0;
    public Spinner M;
    public zzj M0;
    public ProgressBar N;
    public final Q0 N0;
    public View O;
    public Spinner P;
    public D2 Q;
    public EditText R;
    public View S;
    public Spinner T;
    public int U;
    public View V;
    public View W;
    public final Handler X;
    public final Zw Y;
    public ImageView Z;
    public TextView a0;
    public View[] b0;
    public TextView[] c0;
    public final Handler d0;
    public final Zw e0;
    public EditText f0;
    public View g0;
    public C0672eb h0;
    public C1382ry i0;
    public boolean j0;
    public View k0;
    public View l0;
    public String m;
    public C0592d1 m0;
    public View n;
    public ArrayList n0;
    public TextView o;
    public int o0;
    public TextView p;
    public TextView p0;
    public TextView q;
    public TextView q0;
    public View r;
    public EditText r0;
    public Button s;
    public EditText s0;
    public Button t;
    public Spinner t0;
    public View u;
    public CircleProgressBar u0;
    public EnumC1064lx v;
    public AdView v0;
    public TextView w;
    public InterstitialAd w0;
    public TextView x;
    public String x0;
    public EnumC1064lx y;
    public String y0;
    public View z;
    public CountDownTimer z0;

    static {
        Deobfuscator$MHRTUNNELVPN$app.getString(-47449086812381L);
        Deobfuscator$MHRTUNNELVPN$app.getString(-47509216354525L);
        Deobfuscator$MHRTUNNELVPN$app.getString(-47552166027485L);
        Deobfuscator$MHRTUNNELVPN$app.getString(-47608000602333L);
        O0 = Deobfuscator$MHRTUNNELVPN$app.getString(-47663835177181L);
        P0 = Deobfuscator$MHRTUNNELVPN$app.getString(-47736849621213L);
    }

    public OpenVPNClient() {
        EnumC1064lx enumC1064lx = EnumC1064lx.a;
        this.v = enumC1064lx;
        this.y = enumC1064lx;
        this.A = false;
        this.U = 0;
        this.X = new Handler();
        this.Y = new Zw(this, 0);
        this.d0 = new Handler();
        this.e0 = new Zw(this, 1);
        this.B0 = false;
        this.C0 = false;
        this.F0 = false;
        this.G0 = false;
        this.N0 = registerForActivityResult(new P0(1), new C0013Aa(this, 9));
    }

    public static Inet4Address D(InetAddress[] inetAddressArr) {
        for (InetAddress inetAddress : inetAddressArr) {
            if (inetAddress instanceof Inet4Address) {
                return (Inet4Address) inetAddress;
            }
        }
        return null;
    }

    public static String E(MenuItem menuItem) {
        Intent intent;
        if (menuItem == null || (intent = menuItem.getIntent()) == null) {
            return null;
        }
        return intent.getStringExtra(Deobfuscator$MHRTUNNELVPN$app.getString(-41831269589213L));
    }

    public static String M(long j) {
        String string;
        float f;
        float f2 = j;
        if (f2 >= 1.0E12f) {
            string = Deobfuscator$MHRTUNNELVPN$app.getString(-32506895589597L);
            f = 1.0995116E12f;
        } else if (f2 >= 1.0E9f) {
            string = Deobfuscator$MHRTUNNELVPN$app.getString(-32519780491485L);
            f = 1.0737418E9f;
        } else if (f2 >= 1000000.0f) {
            string = Deobfuscator$MHRTUNNELVPN$app.getString(-32532665393373L);
            f = 1048576.0f;
        } else {
            if (f2 < 1000.0f) {
                return String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-32558435197149L), Float.valueOf(f2));
            }
            string = Deobfuscator$MHRTUNNELVPN$app.getString(-32545550295261L);
            f = 1024.0f;
        }
        return String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-32579910033629L), Float.valueOf(f2 / f), string);
    }

    public static boolean x(OpenVPNClient openVPNClient, String str, String str2) {
        openVPNClient.getClass();
        String[] strArrSplit = str.split(Deobfuscator$MHRTUNNELVPN$app.getString(-29964274950365L));
        String[] strArrSplit2 = str2.split(Deobfuscator$MHRTUNNELVPN$app.getString(-29977159852253L));
        int i = 0;
        while (i < strArrSplit.length && i < strArrSplit2.length && strArrSplit[i].equals(strArrSplit2[i])) {
            i++;
        }
        if (i >= strArrSplit.length || i >= strArrSplit2.length) {
            if (Integer.signum(strArrSplit.length - strArrSplit2.length) <= 0) {
                return false;
            }
        } else if (Integer.signum(Integer.valueOf(strArrSplit[i]).compareTo(Integer.valueOf(strArrSplit2[i]))) <= 0) {
            return false;
        }
        return true;
    }

    public final void A() {
        this.f0.setText(Deobfuscator$MHRTUNNELVPN$app.getString(-32786068463837L));
        this.G.setText(Deobfuscator$MHRTUNNELVPN$app.getString(-32790363431133L));
        this.D.setText(Deobfuscator$MHRTUNNELVPN$app.getString(-32794658398429L));
        this.R.setText(Deobfuscator$MHRTUNNELVPN$app.getString(-32798953365725L));
    }

    public final void B(boolean z) {
        if (z) {
            findViewById(R.id.graph_layout).setVisibility(8);
            this.t.setVisibility(8);
            this.s.setVisibility(0);
        } else {
            findViewById(R.id.graph_layout).setVisibility(0);
            this.t.setVisibility(0);
            this.s.setVisibility(8);
        }
        this.l0.setEnabled(z);
        this.k0.setEnabled(z);
        this.t0.setEnabled(z);
        this.M.setEnabled(z);
        this.H0.setEnabled(z);
    }

    public final String C() throws NoSuchAlgorithmException {
        StringBuilder sb = new StringBuilder();
        for (Signature signature : getApplicationContext().getPackageManager().getPackageInfo(getApplicationContext().getPackageName(), 64).signatures) {
            byte[] byteArray = signature.toByteArray();
            MessageDigest messageDigest = MessageDigest.getInstance(Deobfuscator$MHRTUNNELVPN$app.getString(-46499899039965L));
            messageDigest.update(byteArray);
            byte[] bArrDigest = messageDigest.digest();
            char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
            char[] cArr2 = new char[bArrDigest.length * 2];
            for (int i = 0; i < bArrDigest.length; i++) {
                byte b = bArrDigest[i];
                int i2 = i * 2;
                cArr2[i2] = cArr[(b & 255) >>> 4];
                cArr2[i2 + 1] = cArr[b & 15];
            }
            sb.append(new String(cArr2));
        }
        return sb.toString();
    }

    public final void F() throws JSONException, IOException {
        try {
            for (File file : getFilesDir().listFiles()) {
                if (file.getAbsolutePath().toLowerCase().endsWith(Deobfuscator$MHRTUNNELVPN$app.getString(-29362979528925L))) {
                    file.delete();
                }
            }
            JSONArray jSONArrayN = n();
            for (int i = 0; i < jSONArrayN.length(); i++) {
                String string = jSONArrayN.getJSONObject(i).getString(Deobfuscator$MHRTUNNELVPN$app.getString(-29388749332701L));
                String strR = CN.R(getApplicationContext(), Deobfuscator$MHRTUNNELVPN$app.getString(-29440288940253L));
                FileOutputStream fileOutputStream = new FileOutputStream(new File(getFilesDir(), String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-29491828547805L), URLEncoder.encode(string, Deobfuscator$MHRTUNNELVPN$app.getString(-29526188286173L)))));
                fileOutputStream.write(strR.getBytes());
                fileOutputStream.flush();
                fileOutputStream.close();
            }
        } catch (Exception e) {
            SweetToast.error(getApplicationContext(), Deobfuscator$MHRTUNNELVPN$app.getString(-29551958089949L) + e.getMessage());
        }
    }

    public final void G() {
        zza.zza(this).zzc().zzb(new Ww(this), new C0587cx(this));
    }

    public final void H() throws JSONException {
        JSONArray jSONArray;
        try {
            if (this.K0.size() > 0) {
                this.K0.clear();
            }
            try {
                jSONArray = m().getJSONArray(Deobfuscator$MHRTUNNELVPN$app.getString(-48810591445213L));
            } catch (Exception unused) {
                jSONArray = null;
            }
            JSONArray jSONArray2 = new JSONArray();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.getJSONObject(i));
            }
            Collections.sort(arrayList, new M7(4));
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                jSONArray2.put(arrayList.get(i2));
            }
            for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                this.K0.add(jSONArray2.getJSONObject(i3));
            }
            this.L0.notifyDataSetChanged();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Deobfuscator$MHRTUNNELVPN$app.getString(-27030812287197L), jSONArray2);
            this.y0 = XC.b(jSONObject.toString());
        } catch (Exception e) {
            SweetToast.error(getApplicationContext(), Deobfuscator$MHRTUNNELVPN$app.getString(-27090941829341L) + e.getMessage());
        }
    }

    public final void I(String str) throws JSONException {
        JSONArray jSONArray;
        try {
            if (this.n0.size() > 0) {
                this.n0.clear();
            }
            this.n0.add(Deobfuscator$MHRTUNNELVPN$app.getString(-28177568555229L));
            JSONArray jSONArrayN = n();
            JSONArray jSONArray2 = new JSONArray();
            ArrayList arrayList = new ArrayList();
            int i = 0;
            for (int i2 = 0; i2 < jSONArrayN.length(); i2++) {
                arrayList.add(jSONArrayN.getJSONObject(i2));
            }
            Collections.sort(arrayList, new M7(5));
            for (int i3 = 0; i3 < jSONArrayN.length(); i3++) {
                jSONArray2.put(arrayList.get(i3));
            }
            JSONArray jSONArray3 = new JSONArray();
            while (i < jSONArray2.length()) {
                JSONObject jSONObject = jSONArray2.getJSONObject(i);
                if (jSONObject.getString(Deobfuscator$MHRTUNNELVPN$app.getString(-28259172933853L)).equals(str)) {
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    String string = jSONObject.getString(Deobfuscator$MHRTUNNELVPN$app.getString(-28297827639517L));
                    String string2 = jSONObject.getString(Deobfuscator$MHRTUNNELVPN$app.getString(-28349367247069L));
                    String string3 = jSONObject.getString(Deobfuscator$MHRTUNNELVPN$app.getString(-28400906854621L));
                    String string4 = jSONObject.getString(Deobfuscator$MHRTUNNELVPN$app.getString(-28452446462173L));
                    String string5 = jSONObject.getString(Deobfuscator$MHRTUNNELVPN$app.getString(-28521165938909L));
                    String string6 = jSONObject.getString(Deobfuscator$MHRTUNNELVPN$app.getString(-28559820644573L));
                    String string7 = jSONObject.getString(Deobfuscator$MHRTUNNELVPN$app.getString(-28598475350237L));
                    String string8 = jSONObject.getString(Deobfuscator$MHRTUNNELVPN$app.getString(-28637130055901L));
                    jSONArray = jSONArray2;
                    String string9 = jSONObject.getString(Deobfuscator$MHRTUNNELVPN$app.getString(-28675784761565L));
                    jSONObject2.put(Deobfuscator$MHRTUNNELVPN$app.getString(-28727324369117L), string);
                    jSONObject3.put(Deobfuscator$MHRTUNNELVPN$app.getString(-28778863976669L), string);
                    jSONObject3.put(Deobfuscator$MHRTUNNELVPN$app.getString(-28830403584221L), string2);
                    jSONObject3.put(Deobfuscator$MHRTUNNELVPN$app.getString(-28881943191773L), string3);
                    jSONObject3.put(Deobfuscator$MHRTUNNELVPN$app.getString(-28933482799325L), string4);
                    jSONObject3.put(Deobfuscator$MHRTUNNELVPN$app.getString(-29002202276061L), string5);
                    jSONObject3.put(Deobfuscator$MHRTUNNELVPN$app.getString(-29040856981725L), string6);
                    jSONObject3.put(Deobfuscator$MHRTUNNELVPN$app.getString(-29079511687389L), string7);
                    jSONObject3.put(Deobfuscator$MHRTUNNELVPN$app.getString(-29118166393053L), string8);
                    jSONObject3.put(Deobfuscator$MHRTUNNELVPN$app.getString(-29156821098717L), string9);
                    jSONArray3.put(jSONObject3);
                    this.n0.add(string);
                } else {
                    jSONArray = jSONArray2;
                }
                i++;
                jSONArray2 = jSONArray;
            }
            this.m0.notifyDataSetChanged();
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(Deobfuscator$MHRTUNNELVPN$app.getString(-29208360706269L), jSONArray3);
            this.x0 = XC.b(jSONObject4.toString());
        } catch (Exception e) {
            SweetToast.error(getApplicationContext(), Deobfuscator$MHRTUNNELVPN$app.getString(-29264195281117L) + e.getMessage());
        }
    }

    public final void J() {
        AdView adView = new AdView(this);
        this.v0 = adView;
        adView.setAdSize(AdSize.BANNER);
        this.v0.setAdUnitId(Deobfuscator$MHRTUNNELVPN$app.getString(-24187543937245L));
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.adView);
        relativeLayout.setGravity(17);
        relativeLayout.removeAllViews();
        AdRequest adRequestBuild = new AdRequest.Builder().build();
        this.v0.setAdListener(new Uw(this, relativeLayout));
        this.v0.loadAd(adRequestBuild);
    }

    public final boolean K(boolean z) {
        Intent intent;
        String string;
        String stringExtra;
        if ((this.U & 3) == 3 && (stringExtra = (intent = getIntent()).getStringExtra((string = Deobfuscator$MHRTUNNELVPN$app.getString(-32103168663773L)))) != null) {
            Dx dx = null;
            this.m = null;
            Log.d(Deobfuscator$MHRTUNNELVPN$app.getString(-32279262322909L), String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-32339391865053L), stringExtra));
            intent.removeExtra(string);
            if (z) {
                OpenVPNService openVPNService = this.b;
                if (openVPNService != null) {
                    Dx dx2 = openVPNService.c;
                    if (dx2 != null) {
                        dx = dx2;
                    } else {
                        Ex exI = openVPNService.i();
                        if (exI.size() >= 1) {
                            dx = (Dx) exI.get(0);
                        }
                    }
                }
                if (!dx.g.equals(stringExtra)) {
                    this.m = stringExtra;
                    w(false);
                    CountDownTimer countDownTimer = this.z0;
                    if (countDownTimer != null) {
                        countDownTimer.cancel();
                    }
                }
            } else {
                Ex exR = r();
                if (exR != null && exR.b(stringExtra) != null) {
                    this.m = stringExtra;
                    return true;
                }
                p(u(R.string.profile_not_found), stringExtra, null);
            }
        }
        return false;
    }

    public final void L() {
        if (this.w0 == null) {
            InterstitialAd.load(this, Deobfuscator$MHRTUNNELVPN$app.getString(-43583616245981L), new AdRequest.Builder().build(), new C0854hx(this));
            this.B0 = false;
        }
    }

    public final void N(C1805zx c1805zx, boolean z, boolean z2, boolean z3) {
        String strU;
        int i;
        CircleProgressBar circleProgressBar;
        float f;
        String string;
        int i2 = 2;
        int i3 = c1805zx.b;
        Ax ax = c1805zx.j;
        if (ax != null && ((i3 & 16) != 0 || ax != this)) {
            i3 |= 131072;
        }
        if (!z && (i3 & 8) == 0 && c1805zx.g == null) {
            int i4 = c1805zx.i;
            if (i4 == R.string.core_thread_active) {
                f0(i3, null, true);
                B(false);
            } else if (i4 == R.string.core_thread_inactive) {
                f0(i3, null, false);
                B(true);
            }
        } else {
            f0(65536 | i3, c1805zx.g, z2);
        }
        int i5 = c1805zx.i;
        if (i5 == R.string.connected) {
            this.G0 = true;
        } else {
            this.G0 = false;
        }
        if (i5 == R.string.connected) {
            this.C.fullScroll(33);
            B(false);
            this.u0.setProgressWithAnimation(100.0f);
            this.u0.setColor(-16711936);
            J();
            if (this.F0) {
                S();
            }
            CountDownTimer countDownTimer = this.z0;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            this.j0 = false;
            z();
            SweetToast.success(getApplicationContext(), getString(R.string.connected_toast));
        } else {
            if (i5 == R.string.auth_failed) {
                e0();
                this.a0.setTextColor(-65536);
                this.a0.setText(getString(R.string.invalid));
            } else {
                if (i5 == R.string.connecting) {
                    circleProgressBar = this.u0;
                    f = 30.0f;
                } else if (i5 == R.string.get_config) {
                    circleProgressBar = this.u0;
                    f = 60.0f;
                } else if (i5 == R.string.assign_ip) {
                    circleProgressBar = this.u0;
                    f = 90.0f;
                } else if (i5 != R.string.disconnected) {
                    if (i5 == R.string.wait) {
                        this.z0 = new CountDownTimerC0905ix(this).start();
                    } else if (i5 == R.string.info_msg) {
                        if (c1805zx.d.startsWith(Deobfuscator$MHRTUNNELVPN$app.getString(-30999362068701L))) {
                            Intent intent = new Intent(Deobfuscator$MHRTUNNELVPN$app.getString(-31042311741661L), Uri.parse(c1805zx.d.substring(9)));
                            intent.putExtra(Deobfuscator$MHRTUNNELVPN$app.getString(-31158275858653L), getPackageName());
                            if (intent.resolveActivity(getPackageManager()) != null) {
                                startActivity(intent);
                            }
                        }
                    } else if (i5 == R.string.tap_not_supported) {
                        if (!z3) {
                            strU = u(R.string.tap_unsupported_title);
                            i = R.string.tap_unsupported_error;
                            p(strU, u(i), null);
                        }
                    } else if (i5 == R.string.tun_iface_create) {
                        if (!z3) {
                            strU = u(R.string.tun_ko_title);
                            i = R.string.tun_ko_error;
                            p(strU, u(i), null);
                        }
                    } else if (i5 == R.string.warn_msg) {
                        this.v = EnumC1064lx.d;
                        p(u(R.string.warning_title), c1805zx.d, new RunnableC1703y0(13, this, this));
                    }
                }
                circleProgressBar.setProgressWithAnimation(f);
                this.u0.setColor(-65536);
            }
            this.u0.setProgressWithAnimation(0.0f);
            this.u0.setColor(-65536);
        }
        if (c1805zx.f >= 1) {
            int i6 = c1805zx.c;
            if (i6 >= 0) {
                this.Z.setImageResource(i6);
            }
            int i7 = c1805zx.i;
            if (i7 == R.string.connected) {
                V(i7);
                string = Deobfuscator$MHRTUNNELVPN$app.getString(-31308599714013L);
            } else if (c1805zx.d.length() > 0) {
                W(String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-31351549386973L), u(c1805zx.i), c1805zx.d));
                string = getString(c1805zx.i);
            } else {
                V(c1805zx.i);
                this.A0 = getString(c1805zx.i);
                if (c1805zx.i == R.string.disconnected && this.h0.g() != 7) {
                    this.u0.setProgressWithAnimation(0.0f);
                    this.u0.setColor(-65536);
                }
            }
            this.A0 = string;
        }
        int i8 = c1805zx.h;
        if (i8 <= 0 || i8 >= 99) {
            this.N.setVisibility(8);
        } else {
            this.N.setVisibility(0);
            this.N.setProgress(i8);
        }
        U();
        if (c1805zx.i == R.string.connected) {
            EnumC1064lx enumC1064lx = this.y;
            EnumC1064lx enumC1064lx2 = EnumC1064lx.a;
            if (enumC1064lx != enumC1064lx2) {
                if (!this.K.d(Deobfuscator$MHRTUNNELVPN$app.getString(-31385909125341L))) {
                    this.y = enumC1064lx2;
                } else if (this.v == EnumC1064lx.d) {
                    this.v = this.y;
                } else {
                    new Handler().postDelayed(new Zw(this, i2), 1000L);
                }
            }
        }
    }

    public final void O() {
        Ex exR = r();
        Dx dxB = exR != null ? exR.b(P()) : null;
        C0587cx c0587cx = new C0587cx(this);
        new Handler();
        if (dxB != null && dxB.d && dxB.e == null) {
            c0587cx.a(Deobfuscator$MHRTUNNELVPN$app.getString(-53522170568925L));
        } else {
            c0587cx.a(null);
        }
    }

    public final String P() {
        Ex exR = r();
        if (((String) this.M.getSelectedItem()).contains(Deobfuscator$MHRTUNNELVPN$app.getString(-32635744608477L))) {
            try {
                return n().getJSONObject(this.o0).getString(Deobfuscator$MHRTUNNELVPN$app.getString(-32657219444957L));
            } catch (JSONException unused) {
            }
        }
        String str = (exR == null || exR.size() <= 0) ? null : exR.size() == 1 ? ((Dx) exR.get(0)).g : (String) this.M.getSelectedItem();
        return str == null ? Deobfuscator$MHRTUNNELVPN$app.getString(-32708759052509L) : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Q() {
        /*
            Method dump skipped, instructions count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rased.vpn.app.activities.OpenVPNClient.Q():void");
    }

    public final void R() {
        boolean zD = this.K.d(Deobfuscator$MHRTUNNELVPN$app.getString(-30943527493853L));
        this.V.setVisibility(!zD ? 8 : 0);
        this.w.setText(zD ? R.string.touch_less : R.string.touch_more);
    }

    public final void S() {
        if (this.w0 == null) {
            L();
            return;
        }
        if (!this.G0 || this.B0) {
            return;
        }
        long j = this.I0.getLong(Deobfuscator$MHRTUNNELVPN$app.getString(-43751119970525L), 0L);
        if (j != 0 && (j == 0 || System.currentTimeMillis() < j + 60000)) {
            return;
        }
        this.w0.show(this);
        this.B0 = true;
        this.F0 = false;
    }

    public final boolean T(int i, int i2, String str) {
        boolean z = str.length() > 0;
        TextView textView = (TextView) findViewById(i);
        View viewFindViewById = findViewById(i2);
        textView.setText(str);
        viewFindViewById.setVisibility(z ? 0 : 8);
        return z;
    }

    public final void U() {
        String string;
        int i;
        if (o()) {
            OpenVPNService openVPNService = this.b;
            C1593vx c1593vxH = openVPNService != null ? openVPNService.h() : null;
            TextView textView = this.B;
            int i2 = c1593vxH.d;
            if (i2 < 3600) {
                if (i2 >= 120) {
                    string = String.format(u(R.string.lpr_gt_n_min_ago), Integer.valueOf(i2 / 60));
                } else if (i2 >= 2) {
                    string = String.format(u(R.string.lpr_n_sec_ago), Integer.valueOf(i2));
                } else if (i2 == 1) {
                    i = R.string.lpr_1_sec_ago;
                } else if (i2 == 0) {
                    i = R.string.lpr_lt_1_sec_ago;
                } else {
                    string = Deobfuscator$MHRTUNNELVPN$app.getString(-32614269771997L);
                }
                textView.setText(string);
                TextView textView2 = this.x;
                StringBuilder sb = new StringBuilder();
                sb.append(getString(R.string.duration_three));
                int i3 = c1593vxH.c;
                sb.append(String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-53681084358877L), Integer.valueOf(i3 / 3600), Integer.valueOf((i3 / 60) % 60), Integer.valueOf(i3 % 60)));
                textView2.setText(sb.toString());
                this.o.setText(M(c1593vxH.a));
                this.p.setText(M(c1593vxH.b));
            }
            i = R.string.lpr_gt_1_hour_ago;
            string = u(i);
            textView.setText(string);
            TextView textView22 = this.x;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getString(R.string.duration_three));
            int i32 = c1593vxH.c;
            sb2.append(String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-53681084358877L), Integer.valueOf(i32 / 3600), Integer.valueOf((i32 / 60) % 60), Integer.valueOf(i32 % 60)));
            textView22.setText(sb2.toString());
            this.o.setText(M(c1593vxH.a));
            this.p.setText(M(c1593vxH.b));
        }
    }

    public final void V(int i) {
        this.a0.setVisibility(0);
        if (!getString(i).contains(Deobfuscator$MHRTUNNELVPN$app.getString(-32463945916637L))) {
            this.a0.setText(i);
        }
        if (i == R.string.auth_failed) {
            this.a0.setTextColor(-65536);
            this.a0.setText(getString(R.string.invalid));
        } else if (i == R.string.disconnected || i == R.string.auth_failed) {
            this.a0.setTextColor(-65536);
            this.a0.setText(getString(R.string.disconnected));
        } else if (i == R.string.connected) {
            this.a0.setText(getString(R.string.connected));
            this.a0.setTextColor(-16711936);
        }
    }

    public final void W(String str) {
        TextView textView;
        String string;
        int i;
        this.a0.setVisibility(0);
        if (!str.contains(Deobfuscator$MHRTUNNELVPN$app.getString(-32420996243677L))) {
            this.a0.setText(str);
        }
        if (str.equals(getString(R.string.auth_failed))) {
            this.a0.setTextColor(-65536);
            textView = this.a0;
            i = R.string.invalid;
        } else {
            if (str.equals(getString(R.string.disconnected)) || str.equals(getString(R.string.auth_failed))) {
                this.a0.setTextColor(-65536);
                textView = this.a0;
                string = getString(R.string.disconnected);
                textView.setText(string);
            }
            i = R.string.connected;
            if (!str.equals(getString(R.string.connected))) {
                return;
            }
            this.a0.setTextColor(-16711936);
            textView = this.a0;
        }
        string = getString(i);
        textView.setText(string);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x04f8 A[Catch: Exception -> 0x004b, TryCatch #1 {Exception -> 0x004b, blocks: (B:3:0x0002, B:5:0x003b, B:9:0x0052, B:11:0x00ed, B:13:0x00fc, B:14:0x0115, B:26:0x0258, B:28:0x02c0, B:30:0x02cf, B:32:0x02de, B:34:0x02ed, B:36:0x02fc, B:103:0x04df, B:105:0x04f8, B:106:0x0504, B:120:0x0565, B:122:0x058b, B:196:0x09ff, B:198:0x0a1b, B:199:0x0a24, B:202:0x0a2f, B:204:0x0a33, B:206:0x0a44, B:207:0x0a4d, B:222:0x0b14, B:224:0x0b18, B:226:0x0b29, B:227:0x0b32, B:235:0x0b84, B:237:0x0b8e, B:238:0x0ba6, B:240:0x0bac, B:241:0x0bb0, B:228:0x0b36, B:229:0x0b53, B:231:0x0b57, B:233:0x0b68, B:234:0x0b72, B:208:0x0a53, B:210:0x0a7e, B:211:0x0a83, B:212:0x0aa0, B:214:0x0aa4, B:216:0x0ab5, B:217:0x0abf, B:219:0x0adb, B:220:0x0b03, B:153:0x069c, B:155:0x06c5, B:157:0x06d4, B:159:0x06e3, B:160:0x06fc, B:191:0x09db, B:193:0x09ea, B:194:0x09f8, B:161:0x0701, B:163:0x0710, B:165:0x076e, B:166:0x0773, B:167:0x077e, B:169:0x078d, B:170:0x07a8, B:172:0x07b7, B:173:0x0814, B:175:0x0823, B:177:0x0832, B:178:0x0868, B:180:0x0877, B:182:0x08d6, B:183:0x08f3, B:184:0x090d, B:186:0x091c, B:187:0x0952, B:189:0x0961, B:190:0x09be, B:124:0x05b6, B:126:0x05d2, B:128:0x05f7, B:129:0x05fd, B:133:0x061c, B:142:0x0654, B:131:0x0602, B:134:0x0623, B:136:0x0632, B:137:0x0637, B:138:0x063b, B:140:0x064a, B:141:0x0650, B:143:0x0671, B:107:0x0508, B:109:0x050e, B:110:0x051b, B:112:0x0521, B:113:0x052e, B:115:0x0534, B:116:0x0541, B:118:0x0549, B:119:0x0556, B:39:0x030e, B:41:0x031d, B:43:0x032c, B:45:0x033b, B:47:0x034a, B:49:0x0359, B:52:0x036b, B:54:0x037a, B:56:0x0396, B:58:0x03a5, B:60:0x03b4, B:62:0x03c3, B:64:0x03d2, B:67:0x03e4, B:69:0x03f3, B:71:0x040f, B:73:0x041e, B:75:0x042d, B:77:0x043c, B:79:0x044b, B:82:0x045d, B:84:0x046c, B:87:0x047d, B:89:0x048c, B:92:0x049d, B:94:0x04ac, B:97:0x04bd, B:99:0x04cc, B:15:0x011a, B:17:0x0129, B:18:0x0185, B:19:0x018a, B:21:0x0199, B:22:0x01cf, B:24:0x01de, B:25:0x023b, B:8:0x004f), top: B:249:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0508 A[Catch: Exception -> 0x004b, TryCatch #1 {Exception -> 0x004b, blocks: (B:3:0x0002, B:5:0x003b, B:9:0x0052, B:11:0x00ed, B:13:0x00fc, B:14:0x0115, B:26:0x0258, B:28:0x02c0, B:30:0x02cf, B:32:0x02de, B:34:0x02ed, B:36:0x02fc, B:103:0x04df, B:105:0x04f8, B:106:0x0504, B:120:0x0565, B:122:0x058b, B:196:0x09ff, B:198:0x0a1b, B:199:0x0a24, B:202:0x0a2f, B:204:0x0a33, B:206:0x0a44, B:207:0x0a4d, B:222:0x0b14, B:224:0x0b18, B:226:0x0b29, B:227:0x0b32, B:235:0x0b84, B:237:0x0b8e, B:238:0x0ba6, B:240:0x0bac, B:241:0x0bb0, B:228:0x0b36, B:229:0x0b53, B:231:0x0b57, B:233:0x0b68, B:234:0x0b72, B:208:0x0a53, B:210:0x0a7e, B:211:0x0a83, B:212:0x0aa0, B:214:0x0aa4, B:216:0x0ab5, B:217:0x0abf, B:219:0x0adb, B:220:0x0b03, B:153:0x069c, B:155:0x06c5, B:157:0x06d4, B:159:0x06e3, B:160:0x06fc, B:191:0x09db, B:193:0x09ea, B:194:0x09f8, B:161:0x0701, B:163:0x0710, B:165:0x076e, B:166:0x0773, B:167:0x077e, B:169:0x078d, B:170:0x07a8, B:172:0x07b7, B:173:0x0814, B:175:0x0823, B:177:0x0832, B:178:0x0868, B:180:0x0877, B:182:0x08d6, B:183:0x08f3, B:184:0x090d, B:186:0x091c, B:187:0x0952, B:189:0x0961, B:190:0x09be, B:124:0x05b6, B:126:0x05d2, B:128:0x05f7, B:129:0x05fd, B:133:0x061c, B:142:0x0654, B:131:0x0602, B:134:0x0623, B:136:0x0632, B:137:0x0637, B:138:0x063b, B:140:0x064a, B:141:0x0650, B:143:0x0671, B:107:0x0508, B:109:0x050e, B:110:0x051b, B:112:0x0521, B:113:0x052e, B:115:0x0534, B:116:0x0541, B:118:0x0549, B:119:0x0556, B:39:0x030e, B:41:0x031d, B:43:0x032c, B:45:0x033b, B:47:0x034a, B:49:0x0359, B:52:0x036b, B:54:0x037a, B:56:0x0396, B:58:0x03a5, B:60:0x03b4, B:62:0x03c3, B:64:0x03d2, B:67:0x03e4, B:69:0x03f3, B:71:0x040f, B:73:0x041e, B:75:0x042d, B:77:0x043c, B:79:0x044b, B:82:0x045d, B:84:0x046c, B:87:0x047d, B:89:0x048c, B:92:0x049d, B:94:0x04ac, B:97:0x04bd, B:99:0x04cc, B:15:0x011a, B:17:0x0129, B:18:0x0185, B:19:0x018a, B:21:0x0199, B:22:0x01cf, B:24:0x01de, B:25:0x023b, B:8:0x004f), top: B:249:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x058b A[Catch: Exception -> 0x004b, TryCatch #1 {Exception -> 0x004b, blocks: (B:3:0x0002, B:5:0x003b, B:9:0x0052, B:11:0x00ed, B:13:0x00fc, B:14:0x0115, B:26:0x0258, B:28:0x02c0, B:30:0x02cf, B:32:0x02de, B:34:0x02ed, B:36:0x02fc, B:103:0x04df, B:105:0x04f8, B:106:0x0504, B:120:0x0565, B:122:0x058b, B:196:0x09ff, B:198:0x0a1b, B:199:0x0a24, B:202:0x0a2f, B:204:0x0a33, B:206:0x0a44, B:207:0x0a4d, B:222:0x0b14, B:224:0x0b18, B:226:0x0b29, B:227:0x0b32, B:235:0x0b84, B:237:0x0b8e, B:238:0x0ba6, B:240:0x0bac, B:241:0x0bb0, B:228:0x0b36, B:229:0x0b53, B:231:0x0b57, B:233:0x0b68, B:234:0x0b72, B:208:0x0a53, B:210:0x0a7e, B:211:0x0a83, B:212:0x0aa0, B:214:0x0aa4, B:216:0x0ab5, B:217:0x0abf, B:219:0x0adb, B:220:0x0b03, B:153:0x069c, B:155:0x06c5, B:157:0x06d4, B:159:0x06e3, B:160:0x06fc, B:191:0x09db, B:193:0x09ea, B:194:0x09f8, B:161:0x0701, B:163:0x0710, B:165:0x076e, B:166:0x0773, B:167:0x077e, B:169:0x078d, B:170:0x07a8, B:172:0x07b7, B:173:0x0814, B:175:0x0823, B:177:0x0832, B:178:0x0868, B:180:0x0877, B:182:0x08d6, B:183:0x08f3, B:184:0x090d, B:186:0x091c, B:187:0x0952, B:189:0x0961, B:190:0x09be, B:124:0x05b6, B:126:0x05d2, B:128:0x05f7, B:129:0x05fd, B:133:0x061c, B:142:0x0654, B:131:0x0602, B:134:0x0623, B:136:0x0632, B:137:0x0637, B:138:0x063b, B:140:0x064a, B:141:0x0650, B:143:0x0671, B:107:0x0508, B:109:0x050e, B:110:0x051b, B:112:0x0521, B:113:0x052e, B:115:0x0534, B:116:0x0541, B:118:0x0549, B:119:0x0556, B:39:0x030e, B:41:0x031d, B:43:0x032c, B:45:0x033b, B:47:0x034a, B:49:0x0359, B:52:0x036b, B:54:0x037a, B:56:0x0396, B:58:0x03a5, B:60:0x03b4, B:62:0x03c3, B:64:0x03d2, B:67:0x03e4, B:69:0x03f3, B:71:0x040f, B:73:0x041e, B:75:0x042d, B:77:0x043c, B:79:0x044b, B:82:0x045d, B:84:0x046c, B:87:0x047d, B:89:0x048c, B:92:0x049d, B:94:0x04ac, B:97:0x04bd, B:99:0x04cc, B:15:0x011a, B:17:0x0129, B:18:0x0185, B:19:0x018a, B:21:0x0199, B:22:0x01cf, B:24:0x01de, B:25:0x023b, B:8:0x004f), top: B:249:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x05b6 A[Catch: Exception -> 0x004b, TryCatch #1 {Exception -> 0x004b, blocks: (B:3:0x0002, B:5:0x003b, B:9:0x0052, B:11:0x00ed, B:13:0x00fc, B:14:0x0115, B:26:0x0258, B:28:0x02c0, B:30:0x02cf, B:32:0x02de, B:34:0x02ed, B:36:0x02fc, B:103:0x04df, B:105:0x04f8, B:106:0x0504, B:120:0x0565, B:122:0x058b, B:196:0x09ff, B:198:0x0a1b, B:199:0x0a24, B:202:0x0a2f, B:204:0x0a33, B:206:0x0a44, B:207:0x0a4d, B:222:0x0b14, B:224:0x0b18, B:226:0x0b29, B:227:0x0b32, B:235:0x0b84, B:237:0x0b8e, B:238:0x0ba6, B:240:0x0bac, B:241:0x0bb0, B:228:0x0b36, B:229:0x0b53, B:231:0x0b57, B:233:0x0b68, B:234:0x0b72, B:208:0x0a53, B:210:0x0a7e, B:211:0x0a83, B:212:0x0aa0, B:214:0x0aa4, B:216:0x0ab5, B:217:0x0abf, B:219:0x0adb, B:220:0x0b03, B:153:0x069c, B:155:0x06c5, B:157:0x06d4, B:159:0x06e3, B:160:0x06fc, B:191:0x09db, B:193:0x09ea, B:194:0x09f8, B:161:0x0701, B:163:0x0710, B:165:0x076e, B:166:0x0773, B:167:0x077e, B:169:0x078d, B:170:0x07a8, B:172:0x07b7, B:173:0x0814, B:175:0x0823, B:177:0x0832, B:178:0x0868, B:180:0x0877, B:182:0x08d6, B:183:0x08f3, B:184:0x090d, B:186:0x091c, B:187:0x0952, B:189:0x0961, B:190:0x09be, B:124:0x05b6, B:126:0x05d2, B:128:0x05f7, B:129:0x05fd, B:133:0x061c, B:142:0x0654, B:131:0x0602, B:134:0x0623, B:136:0x0632, B:137:0x0637, B:138:0x063b, B:140:0x064a, B:141:0x0650, B:143:0x0671, B:107:0x0508, B:109:0x050e, B:110:0x051b, B:112:0x0521, B:113:0x052e, B:115:0x0534, B:116:0x0541, B:118:0x0549, B:119:0x0556, B:39:0x030e, B:41:0x031d, B:43:0x032c, B:45:0x033b, B:47:0x034a, B:49:0x0359, B:52:0x036b, B:54:0x037a, B:56:0x0396, B:58:0x03a5, B:60:0x03b4, B:62:0x03c3, B:64:0x03d2, B:67:0x03e4, B:69:0x03f3, B:71:0x040f, B:73:0x041e, B:75:0x042d, B:77:0x043c, B:79:0x044b, B:82:0x045d, B:84:0x046c, B:87:0x047d, B:89:0x048c, B:92:0x049d, B:94:0x04ac, B:97:0x04bd, B:99:0x04cc, B:15:0x011a, B:17:0x0129, B:18:0x0185, B:19:0x018a, B:21:0x0199, B:22:0x01cf, B:24:0x01de, B:25:0x023b, B:8:0x004f), top: B:249:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x069c A[Catch: Exception -> 0x004b, TryCatch #1 {Exception -> 0x004b, blocks: (B:3:0x0002, B:5:0x003b, B:9:0x0052, B:11:0x00ed, B:13:0x00fc, B:14:0x0115, B:26:0x0258, B:28:0x02c0, B:30:0x02cf, B:32:0x02de, B:34:0x02ed, B:36:0x02fc, B:103:0x04df, B:105:0x04f8, B:106:0x0504, B:120:0x0565, B:122:0x058b, B:196:0x09ff, B:198:0x0a1b, B:199:0x0a24, B:202:0x0a2f, B:204:0x0a33, B:206:0x0a44, B:207:0x0a4d, B:222:0x0b14, B:224:0x0b18, B:226:0x0b29, B:227:0x0b32, B:235:0x0b84, B:237:0x0b8e, B:238:0x0ba6, B:240:0x0bac, B:241:0x0bb0, B:228:0x0b36, B:229:0x0b53, B:231:0x0b57, B:233:0x0b68, B:234:0x0b72, B:208:0x0a53, B:210:0x0a7e, B:211:0x0a83, B:212:0x0aa0, B:214:0x0aa4, B:216:0x0ab5, B:217:0x0abf, B:219:0x0adb, B:220:0x0b03, B:153:0x069c, B:155:0x06c5, B:157:0x06d4, B:159:0x06e3, B:160:0x06fc, B:191:0x09db, B:193:0x09ea, B:194:0x09f8, B:161:0x0701, B:163:0x0710, B:165:0x076e, B:166:0x0773, B:167:0x077e, B:169:0x078d, B:170:0x07a8, B:172:0x07b7, B:173:0x0814, B:175:0x0823, B:177:0x0832, B:178:0x0868, B:180:0x0877, B:182:0x08d6, B:183:0x08f3, B:184:0x090d, B:186:0x091c, B:187:0x0952, B:189:0x0961, B:190:0x09be, B:124:0x05b6, B:126:0x05d2, B:128:0x05f7, B:129:0x05fd, B:133:0x061c, B:142:0x0654, B:131:0x0602, B:134:0x0623, B:136:0x0632, B:137:0x0637, B:138:0x063b, B:140:0x064a, B:141:0x0650, B:143:0x0671, B:107:0x0508, B:109:0x050e, B:110:0x051b, B:112:0x0521, B:113:0x052e, B:115:0x0534, B:116:0x0541, B:118:0x0549, B:119:0x0556, B:39:0x030e, B:41:0x031d, B:43:0x032c, B:45:0x033b, B:47:0x034a, B:49:0x0359, B:52:0x036b, B:54:0x037a, B:56:0x0396, B:58:0x03a5, B:60:0x03b4, B:62:0x03c3, B:64:0x03d2, B:67:0x03e4, B:69:0x03f3, B:71:0x040f, B:73:0x041e, B:75:0x042d, B:77:0x043c, B:79:0x044b, B:82:0x045d, B:84:0x046c, B:87:0x047d, B:89:0x048c, B:92:0x049d, B:94:0x04ac, B:97:0x04bd, B:99:0x04cc, B:15:0x011a, B:17:0x0129, B:18:0x0185, B:19:0x018a, B:21:0x0199, B:22:0x01cf, B:24:0x01de, B:25:0x023b, B:8:0x004f), top: B:249:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x06c5 A[Catch: Exception -> 0x004b, TryCatch #1 {Exception -> 0x004b, blocks: (B:3:0x0002, B:5:0x003b, B:9:0x0052, B:11:0x00ed, B:13:0x00fc, B:14:0x0115, B:26:0x0258, B:28:0x02c0, B:30:0x02cf, B:32:0x02de, B:34:0x02ed, B:36:0x02fc, B:103:0x04df, B:105:0x04f8, B:106:0x0504, B:120:0x0565, B:122:0x058b, B:196:0x09ff, B:198:0x0a1b, B:199:0x0a24, B:202:0x0a2f, B:204:0x0a33, B:206:0x0a44, B:207:0x0a4d, B:222:0x0b14, B:224:0x0b18, B:226:0x0b29, B:227:0x0b32, B:235:0x0b84, B:237:0x0b8e, B:238:0x0ba6, B:240:0x0bac, B:241:0x0bb0, B:228:0x0b36, B:229:0x0b53, B:231:0x0b57, B:233:0x0b68, B:234:0x0b72, B:208:0x0a53, B:210:0x0a7e, B:211:0x0a83, B:212:0x0aa0, B:214:0x0aa4, B:216:0x0ab5, B:217:0x0abf, B:219:0x0adb, B:220:0x0b03, B:153:0x069c, B:155:0x06c5, B:157:0x06d4, B:159:0x06e3, B:160:0x06fc, B:191:0x09db, B:193:0x09ea, B:194:0x09f8, B:161:0x0701, B:163:0x0710, B:165:0x076e, B:166:0x0773, B:167:0x077e, B:169:0x078d, B:170:0x07a8, B:172:0x07b7, B:173:0x0814, B:175:0x0823, B:177:0x0832, B:178:0x0868, B:180:0x0877, B:182:0x08d6, B:183:0x08f3, B:184:0x090d, B:186:0x091c, B:187:0x0952, B:189:0x0961, B:190:0x09be, B:124:0x05b6, B:126:0x05d2, B:128:0x05f7, B:129:0x05fd, B:133:0x061c, B:142:0x0654, B:131:0x0602, B:134:0x0623, B:136:0x0632, B:137:0x0637, B:138:0x063b, B:140:0x064a, B:141:0x0650, B:143:0x0671, B:107:0x0508, B:109:0x050e, B:110:0x051b, B:112:0x0521, B:113:0x052e, B:115:0x0534, B:116:0x0541, B:118:0x0549, B:119:0x0556, B:39:0x030e, B:41:0x031d, B:43:0x032c, B:45:0x033b, B:47:0x034a, B:49:0x0359, B:52:0x036b, B:54:0x037a, B:56:0x0396, B:58:0x03a5, B:60:0x03b4, B:62:0x03c3, B:64:0x03d2, B:67:0x03e4, B:69:0x03f3, B:71:0x040f, B:73:0x041e, B:75:0x042d, B:77:0x043c, B:79:0x044b, B:82:0x045d, B:84:0x046c, B:87:0x047d, B:89:0x048c, B:92:0x049d, B:94:0x04ac, B:97:0x04bd, B:99:0x04cc, B:15:0x011a, B:17:0x0129, B:18:0x0185, B:19:0x018a, B:21:0x0199, B:22:0x01cf, B:24:0x01de, B:25:0x023b, B:8:0x004f), top: B:249:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0814 A[Catch: Exception -> 0x004b, TryCatch #1 {Exception -> 0x004b, blocks: (B:3:0x0002, B:5:0x003b, B:9:0x0052, B:11:0x00ed, B:13:0x00fc, B:14:0x0115, B:26:0x0258, B:28:0x02c0, B:30:0x02cf, B:32:0x02de, B:34:0x02ed, B:36:0x02fc, B:103:0x04df, B:105:0x04f8, B:106:0x0504, B:120:0x0565, B:122:0x058b, B:196:0x09ff, B:198:0x0a1b, B:199:0x0a24, B:202:0x0a2f, B:204:0x0a33, B:206:0x0a44, B:207:0x0a4d, B:222:0x0b14, B:224:0x0b18, B:226:0x0b29, B:227:0x0b32, B:235:0x0b84, B:237:0x0b8e, B:238:0x0ba6, B:240:0x0bac, B:241:0x0bb0, B:228:0x0b36, B:229:0x0b53, B:231:0x0b57, B:233:0x0b68, B:234:0x0b72, B:208:0x0a53, B:210:0x0a7e, B:211:0x0a83, B:212:0x0aa0, B:214:0x0aa4, B:216:0x0ab5, B:217:0x0abf, B:219:0x0adb, B:220:0x0b03, B:153:0x069c, B:155:0x06c5, B:157:0x06d4, B:159:0x06e3, B:160:0x06fc, B:191:0x09db, B:193:0x09ea, B:194:0x09f8, B:161:0x0701, B:163:0x0710, B:165:0x076e, B:166:0x0773, B:167:0x077e, B:169:0x078d, B:170:0x07a8, B:172:0x07b7, B:173:0x0814, B:175:0x0823, B:177:0x0832, B:178:0x0868, B:180:0x0877, B:182:0x08d6, B:183:0x08f3, B:184:0x090d, B:186:0x091c, B:187:0x0952, B:189:0x0961, B:190:0x09be, B:124:0x05b6, B:126:0x05d2, B:128:0x05f7, B:129:0x05fd, B:133:0x061c, B:142:0x0654, B:131:0x0602, B:134:0x0623, B:136:0x0632, B:137:0x0637, B:138:0x063b, B:140:0x064a, B:141:0x0650, B:143:0x0671, B:107:0x0508, B:109:0x050e, B:110:0x051b, B:112:0x0521, B:113:0x052e, B:115:0x0534, B:116:0x0541, B:118:0x0549, B:119:0x0556, B:39:0x030e, B:41:0x031d, B:43:0x032c, B:45:0x033b, B:47:0x034a, B:49:0x0359, B:52:0x036b, B:54:0x037a, B:56:0x0396, B:58:0x03a5, B:60:0x03b4, B:62:0x03c3, B:64:0x03d2, B:67:0x03e4, B:69:0x03f3, B:71:0x040f, B:73:0x041e, B:75:0x042d, B:77:0x043c, B:79:0x044b, B:82:0x045d, B:84:0x046c, B:87:0x047d, B:89:0x048c, B:92:0x049d, B:94:0x04ac, B:97:0x04bd, B:99:0x04cc, B:15:0x011a, B:17:0x0129, B:18:0x0185, B:19:0x018a, B:21:0x0199, B:22:0x01cf, B:24:0x01de, B:25:0x023b, B:8:0x004f), top: B:249:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x09ea A[Catch: Exception -> 0x004b, TryCatch #1 {Exception -> 0x004b, blocks: (B:3:0x0002, B:5:0x003b, B:9:0x0052, B:11:0x00ed, B:13:0x00fc, B:14:0x0115, B:26:0x0258, B:28:0x02c0, B:30:0x02cf, B:32:0x02de, B:34:0x02ed, B:36:0x02fc, B:103:0x04df, B:105:0x04f8, B:106:0x0504, B:120:0x0565, B:122:0x058b, B:196:0x09ff, B:198:0x0a1b, B:199:0x0a24, B:202:0x0a2f, B:204:0x0a33, B:206:0x0a44, B:207:0x0a4d, B:222:0x0b14, B:224:0x0b18, B:226:0x0b29, B:227:0x0b32, B:235:0x0b84, B:237:0x0b8e, B:238:0x0ba6, B:240:0x0bac, B:241:0x0bb0, B:228:0x0b36, B:229:0x0b53, B:231:0x0b57, B:233:0x0b68, B:234:0x0b72, B:208:0x0a53, B:210:0x0a7e, B:211:0x0a83, B:212:0x0aa0, B:214:0x0aa4, B:216:0x0ab5, B:217:0x0abf, B:219:0x0adb, B:220:0x0b03, B:153:0x069c, B:155:0x06c5, B:157:0x06d4, B:159:0x06e3, B:160:0x06fc, B:191:0x09db, B:193:0x09ea, B:194:0x09f8, B:161:0x0701, B:163:0x0710, B:165:0x076e, B:166:0x0773, B:167:0x077e, B:169:0x078d, B:170:0x07a8, B:172:0x07b7, B:173:0x0814, B:175:0x0823, B:177:0x0832, B:178:0x0868, B:180:0x0877, B:182:0x08d6, B:183:0x08f3, B:184:0x090d, B:186:0x091c, B:187:0x0952, B:189:0x0961, B:190:0x09be, B:124:0x05b6, B:126:0x05d2, B:128:0x05f7, B:129:0x05fd, B:133:0x061c, B:142:0x0654, B:131:0x0602, B:134:0x0623, B:136:0x0632, B:137:0x0637, B:138:0x063b, B:140:0x064a, B:141:0x0650, B:143:0x0671, B:107:0x0508, B:109:0x050e, B:110:0x051b, B:112:0x0521, B:113:0x052e, B:115:0x0534, B:116:0x0541, B:118:0x0549, B:119:0x0556, B:39:0x030e, B:41:0x031d, B:43:0x032c, B:45:0x033b, B:47:0x034a, B:49:0x0359, B:52:0x036b, B:54:0x037a, B:56:0x0396, B:58:0x03a5, B:60:0x03b4, B:62:0x03c3, B:64:0x03d2, B:67:0x03e4, B:69:0x03f3, B:71:0x040f, B:73:0x041e, B:75:0x042d, B:77:0x043c, B:79:0x044b, B:82:0x045d, B:84:0x046c, B:87:0x047d, B:89:0x048c, B:92:0x049d, B:94:0x04ac, B:97:0x04bd, B:99:0x04cc, B:15:0x011a, B:17:0x0129, B:18:0x0185, B:19:0x018a, B:21:0x0199, B:22:0x01cf, B:24:0x01de, B:25:0x023b, B:8:0x004f), top: B:249:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x09f8 A[Catch: Exception -> 0x004b, TryCatch #1 {Exception -> 0x004b, blocks: (B:3:0x0002, B:5:0x003b, B:9:0x0052, B:11:0x00ed, B:13:0x00fc, B:14:0x0115, B:26:0x0258, B:28:0x02c0, B:30:0x02cf, B:32:0x02de, B:34:0x02ed, B:36:0x02fc, B:103:0x04df, B:105:0x04f8, B:106:0x0504, B:120:0x0565, B:122:0x058b, B:196:0x09ff, B:198:0x0a1b, B:199:0x0a24, B:202:0x0a2f, B:204:0x0a33, B:206:0x0a44, B:207:0x0a4d, B:222:0x0b14, B:224:0x0b18, B:226:0x0b29, B:227:0x0b32, B:235:0x0b84, B:237:0x0b8e, B:238:0x0ba6, B:240:0x0bac, B:241:0x0bb0, B:228:0x0b36, B:229:0x0b53, B:231:0x0b57, B:233:0x0b68, B:234:0x0b72, B:208:0x0a53, B:210:0x0a7e, B:211:0x0a83, B:212:0x0aa0, B:214:0x0aa4, B:216:0x0ab5, B:217:0x0abf, B:219:0x0adb, B:220:0x0b03, B:153:0x069c, B:155:0x06c5, B:157:0x06d4, B:159:0x06e3, B:160:0x06fc, B:191:0x09db, B:193:0x09ea, B:194:0x09f8, B:161:0x0701, B:163:0x0710, B:165:0x076e, B:166:0x0773, B:167:0x077e, B:169:0x078d, B:170:0x07a8, B:172:0x07b7, B:173:0x0814, B:175:0x0823, B:177:0x0832, B:178:0x0868, B:180:0x0877, B:182:0x08d6, B:183:0x08f3, B:184:0x090d, B:186:0x091c, B:187:0x0952, B:189:0x0961, B:190:0x09be, B:124:0x05b6, B:126:0x05d2, B:128:0x05f7, B:129:0x05fd, B:133:0x061c, B:142:0x0654, B:131:0x0602, B:134:0x0623, B:136:0x0632, B:137:0x0637, B:138:0x063b, B:140:0x064a, B:141:0x0650, B:143:0x0671, B:107:0x0508, B:109:0x050e, B:110:0x051b, B:112:0x0521, B:113:0x052e, B:115:0x0534, B:116:0x0541, B:118:0x0549, B:119:0x0556, B:39:0x030e, B:41:0x031d, B:43:0x032c, B:45:0x033b, B:47:0x034a, B:49:0x0359, B:52:0x036b, B:54:0x037a, B:56:0x0396, B:58:0x03a5, B:60:0x03b4, B:62:0x03c3, B:64:0x03d2, B:67:0x03e4, B:69:0x03f3, B:71:0x040f, B:73:0x041e, B:75:0x042d, B:77:0x043c, B:79:0x044b, B:82:0x045d, B:84:0x046c, B:87:0x047d, B:89:0x048c, B:92:0x049d, B:94:0x04ac, B:97:0x04bd, B:99:0x04cc, B:15:0x011a, B:17:0x0129, B:18:0x0185, B:19:0x018a, B:21:0x0199, B:22:0x01cf, B:24:0x01de, B:25:0x023b, B:8:0x004f), top: B:249:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x09ff A[Catch: Exception -> 0x004b, TryCatch #1 {Exception -> 0x004b, blocks: (B:3:0x0002, B:5:0x003b, B:9:0x0052, B:11:0x00ed, B:13:0x00fc, B:14:0x0115, B:26:0x0258, B:28:0x02c0, B:30:0x02cf, B:32:0x02de, B:34:0x02ed, B:36:0x02fc, B:103:0x04df, B:105:0x04f8, B:106:0x0504, B:120:0x0565, B:122:0x058b, B:196:0x09ff, B:198:0x0a1b, B:199:0x0a24, B:202:0x0a2f, B:204:0x0a33, B:206:0x0a44, B:207:0x0a4d, B:222:0x0b14, B:224:0x0b18, B:226:0x0b29, B:227:0x0b32, B:235:0x0b84, B:237:0x0b8e, B:238:0x0ba6, B:240:0x0bac, B:241:0x0bb0, B:228:0x0b36, B:229:0x0b53, B:231:0x0b57, B:233:0x0b68, B:234:0x0b72, B:208:0x0a53, B:210:0x0a7e, B:211:0x0a83, B:212:0x0aa0, B:214:0x0aa4, B:216:0x0ab5, B:217:0x0abf, B:219:0x0adb, B:220:0x0b03, B:153:0x069c, B:155:0x06c5, B:157:0x06d4, B:159:0x06e3, B:160:0x06fc, B:191:0x09db, B:193:0x09ea, B:194:0x09f8, B:161:0x0701, B:163:0x0710, B:165:0x076e, B:166:0x0773, B:167:0x077e, B:169:0x078d, B:170:0x07a8, B:172:0x07b7, B:173:0x0814, B:175:0x0823, B:177:0x0832, B:178:0x0868, B:180:0x0877, B:182:0x08d6, B:183:0x08f3, B:184:0x090d, B:186:0x091c, B:187:0x0952, B:189:0x0961, B:190:0x09be, B:124:0x05b6, B:126:0x05d2, B:128:0x05f7, B:129:0x05fd, B:133:0x061c, B:142:0x0654, B:131:0x0602, B:134:0x0623, B:136:0x0632, B:137:0x0637, B:138:0x063b, B:140:0x064a, B:141:0x0650, B:143:0x0671, B:107:0x0508, B:109:0x050e, B:110:0x051b, B:112:0x0521, B:113:0x052e, B:115:0x0534, B:116:0x0541, B:118:0x0549, B:119:0x0556, B:39:0x030e, B:41:0x031d, B:43:0x032c, B:45:0x033b, B:47:0x034a, B:49:0x0359, B:52:0x036b, B:54:0x037a, B:56:0x0396, B:58:0x03a5, B:60:0x03b4, B:62:0x03c3, B:64:0x03d2, B:67:0x03e4, B:69:0x03f3, B:71:0x040f, B:73:0x041e, B:75:0x042d, B:77:0x043c, B:79:0x044b, B:82:0x045d, B:84:0x046c, B:87:0x047d, B:89:0x048c, B:92:0x049d, B:94:0x04ac, B:97:0x04bd, B:99:0x04cc, B:15:0x011a, B:17:0x0129, B:18:0x0185, B:19:0x018a, B:21:0x0199, B:22:0x01cf, B:24:0x01de, B:25:0x023b, B:8:0x004f), top: B:249:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0a2f A[Catch: Exception -> 0x004b, TryCatch #1 {Exception -> 0x004b, blocks: (B:3:0x0002, B:5:0x003b, B:9:0x0052, B:11:0x00ed, B:13:0x00fc, B:14:0x0115, B:26:0x0258, B:28:0x02c0, B:30:0x02cf, B:32:0x02de, B:34:0x02ed, B:36:0x02fc, B:103:0x04df, B:105:0x04f8, B:106:0x0504, B:120:0x0565, B:122:0x058b, B:196:0x09ff, B:198:0x0a1b, B:199:0x0a24, B:202:0x0a2f, B:204:0x0a33, B:206:0x0a44, B:207:0x0a4d, B:222:0x0b14, B:224:0x0b18, B:226:0x0b29, B:227:0x0b32, B:235:0x0b84, B:237:0x0b8e, B:238:0x0ba6, B:240:0x0bac, B:241:0x0bb0, B:228:0x0b36, B:229:0x0b53, B:231:0x0b57, B:233:0x0b68, B:234:0x0b72, B:208:0x0a53, B:210:0x0a7e, B:211:0x0a83, B:212:0x0aa0, B:214:0x0aa4, B:216:0x0ab5, B:217:0x0abf, B:219:0x0adb, B:220:0x0b03, B:153:0x069c, B:155:0x06c5, B:157:0x06d4, B:159:0x06e3, B:160:0x06fc, B:191:0x09db, B:193:0x09ea, B:194:0x09f8, B:161:0x0701, B:163:0x0710, B:165:0x076e, B:166:0x0773, B:167:0x077e, B:169:0x078d, B:170:0x07a8, B:172:0x07b7, B:173:0x0814, B:175:0x0823, B:177:0x0832, B:178:0x0868, B:180:0x0877, B:182:0x08d6, B:183:0x08f3, B:184:0x090d, B:186:0x091c, B:187:0x0952, B:189:0x0961, B:190:0x09be, B:124:0x05b6, B:126:0x05d2, B:128:0x05f7, B:129:0x05fd, B:133:0x061c, B:142:0x0654, B:131:0x0602, B:134:0x0623, B:136:0x0632, B:137:0x0637, B:138:0x063b, B:140:0x064a, B:141:0x0650, B:143:0x0671, B:107:0x0508, B:109:0x050e, B:110:0x051b, B:112:0x0521, B:113:0x052e, B:115:0x0534, B:116:0x0541, B:118:0x0549, B:119:0x0556, B:39:0x030e, B:41:0x031d, B:43:0x032c, B:45:0x033b, B:47:0x034a, B:49:0x0359, B:52:0x036b, B:54:0x037a, B:56:0x0396, B:58:0x03a5, B:60:0x03b4, B:62:0x03c3, B:64:0x03d2, B:67:0x03e4, B:69:0x03f3, B:71:0x040f, B:73:0x041e, B:75:0x042d, B:77:0x043c, B:79:0x044b, B:82:0x045d, B:84:0x046c, B:87:0x047d, B:89:0x048c, B:92:0x049d, B:94:0x04ac, B:97:0x04bd, B:99:0x04cc, B:15:0x011a, B:17:0x0129, B:18:0x0185, B:19:0x018a, B:21:0x0199, B:22:0x01cf, B:24:0x01de, B:25:0x023b, B:8:0x004f), top: B:249:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0a53 A[Catch: Exception -> 0x004b, TryCatch #1 {Exception -> 0x004b, blocks: (B:3:0x0002, B:5:0x003b, B:9:0x0052, B:11:0x00ed, B:13:0x00fc, B:14:0x0115, B:26:0x0258, B:28:0x02c0, B:30:0x02cf, B:32:0x02de, B:34:0x02ed, B:36:0x02fc, B:103:0x04df, B:105:0x04f8, B:106:0x0504, B:120:0x0565, B:122:0x058b, B:196:0x09ff, B:198:0x0a1b, B:199:0x0a24, B:202:0x0a2f, B:204:0x0a33, B:206:0x0a44, B:207:0x0a4d, B:222:0x0b14, B:224:0x0b18, B:226:0x0b29, B:227:0x0b32, B:235:0x0b84, B:237:0x0b8e, B:238:0x0ba6, B:240:0x0bac, B:241:0x0bb0, B:228:0x0b36, B:229:0x0b53, B:231:0x0b57, B:233:0x0b68, B:234:0x0b72, B:208:0x0a53, B:210:0x0a7e, B:211:0x0a83, B:212:0x0aa0, B:214:0x0aa4, B:216:0x0ab5, B:217:0x0abf, B:219:0x0adb, B:220:0x0b03, B:153:0x069c, B:155:0x06c5, B:157:0x06d4, B:159:0x06e3, B:160:0x06fc, B:191:0x09db, B:193:0x09ea, B:194:0x09f8, B:161:0x0701, B:163:0x0710, B:165:0x076e, B:166:0x0773, B:167:0x077e, B:169:0x078d, B:170:0x07a8, B:172:0x07b7, B:173:0x0814, B:175:0x0823, B:177:0x0832, B:178:0x0868, B:180:0x0877, B:182:0x08d6, B:183:0x08f3, B:184:0x090d, B:186:0x091c, B:187:0x0952, B:189:0x0961, B:190:0x09be, B:124:0x05b6, B:126:0x05d2, B:128:0x05f7, B:129:0x05fd, B:133:0x061c, B:142:0x0654, B:131:0x0602, B:134:0x0623, B:136:0x0632, B:137:0x0637, B:138:0x063b, B:140:0x064a, B:141:0x0650, B:143:0x0671, B:107:0x0508, B:109:0x050e, B:110:0x051b, B:112:0x0521, B:113:0x052e, B:115:0x0534, B:116:0x0541, B:118:0x0549, B:119:0x0556, B:39:0x030e, B:41:0x031d, B:43:0x032c, B:45:0x033b, B:47:0x034a, B:49:0x0359, B:52:0x036b, B:54:0x037a, B:56:0x0396, B:58:0x03a5, B:60:0x03b4, B:62:0x03c3, B:64:0x03d2, B:67:0x03e4, B:69:0x03f3, B:71:0x040f, B:73:0x041e, B:75:0x042d, B:77:0x043c, B:79:0x044b, B:82:0x045d, B:84:0x046c, B:87:0x047d, B:89:0x048c, B:92:0x049d, B:94:0x04ac, B:97:0x04bd, B:99:0x04cc, B:15:0x011a, B:17:0x0129, B:18:0x0185, B:19:0x018a, B:21:0x0199, B:22:0x01cf, B:24:0x01de, B:25:0x023b, B:8:0x004f), top: B:249:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0aa0 A[Catch: Exception -> 0x004b, TryCatch #1 {Exception -> 0x004b, blocks: (B:3:0x0002, B:5:0x003b, B:9:0x0052, B:11:0x00ed, B:13:0x00fc, B:14:0x0115, B:26:0x0258, B:28:0x02c0, B:30:0x02cf, B:32:0x02de, B:34:0x02ed, B:36:0x02fc, B:103:0x04df, B:105:0x04f8, B:106:0x0504, B:120:0x0565, B:122:0x058b, B:196:0x09ff, B:198:0x0a1b, B:199:0x0a24, B:202:0x0a2f, B:204:0x0a33, B:206:0x0a44, B:207:0x0a4d, B:222:0x0b14, B:224:0x0b18, B:226:0x0b29, B:227:0x0b32, B:235:0x0b84, B:237:0x0b8e, B:238:0x0ba6, B:240:0x0bac, B:241:0x0bb0, B:228:0x0b36, B:229:0x0b53, B:231:0x0b57, B:233:0x0b68, B:234:0x0b72, B:208:0x0a53, B:210:0x0a7e, B:211:0x0a83, B:212:0x0aa0, B:214:0x0aa4, B:216:0x0ab5, B:217:0x0abf, B:219:0x0adb, B:220:0x0b03, B:153:0x069c, B:155:0x06c5, B:157:0x06d4, B:159:0x06e3, B:160:0x06fc, B:191:0x09db, B:193:0x09ea, B:194:0x09f8, B:161:0x0701, B:163:0x0710, B:165:0x076e, B:166:0x0773, B:167:0x077e, B:169:0x078d, B:170:0x07a8, B:172:0x07b7, B:173:0x0814, B:175:0x0823, B:177:0x0832, B:178:0x0868, B:180:0x0877, B:182:0x08d6, B:183:0x08f3, B:184:0x090d, B:186:0x091c, B:187:0x0952, B:189:0x0961, B:190:0x09be, B:124:0x05b6, B:126:0x05d2, B:128:0x05f7, B:129:0x05fd, B:133:0x061c, B:142:0x0654, B:131:0x0602, B:134:0x0623, B:136:0x0632, B:137:0x0637, B:138:0x063b, B:140:0x064a, B:141:0x0650, B:143:0x0671, B:107:0x0508, B:109:0x050e, B:110:0x051b, B:112:0x0521, B:113:0x052e, B:115:0x0534, B:116:0x0541, B:118:0x0549, B:119:0x0556, B:39:0x030e, B:41:0x031d, B:43:0x032c, B:45:0x033b, B:47:0x034a, B:49:0x0359, B:52:0x036b, B:54:0x037a, B:56:0x0396, B:58:0x03a5, B:60:0x03b4, B:62:0x03c3, B:64:0x03d2, B:67:0x03e4, B:69:0x03f3, B:71:0x040f, B:73:0x041e, B:75:0x042d, B:77:0x043c, B:79:0x044b, B:82:0x045d, B:84:0x046c, B:87:0x047d, B:89:0x048c, B:92:0x049d, B:94:0x04ac, B:97:0x04bd, B:99:0x04cc, B:15:0x011a, B:17:0x0129, B:18:0x0185, B:19:0x018a, B:21:0x0199, B:22:0x01cf, B:24:0x01de, B:25:0x023b, B:8:0x004f), top: B:249:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0abf A[Catch: Exception -> 0x004b, TryCatch #1 {Exception -> 0x004b, blocks: (B:3:0x0002, B:5:0x003b, B:9:0x0052, B:11:0x00ed, B:13:0x00fc, B:14:0x0115, B:26:0x0258, B:28:0x02c0, B:30:0x02cf, B:32:0x02de, B:34:0x02ed, B:36:0x02fc, B:103:0x04df, B:105:0x04f8, B:106:0x0504, B:120:0x0565, B:122:0x058b, B:196:0x09ff, B:198:0x0a1b, B:199:0x0a24, B:202:0x0a2f, B:204:0x0a33, B:206:0x0a44, B:207:0x0a4d, B:222:0x0b14, B:224:0x0b18, B:226:0x0b29, B:227:0x0b32, B:235:0x0b84, B:237:0x0b8e, B:238:0x0ba6, B:240:0x0bac, B:241:0x0bb0, B:228:0x0b36, B:229:0x0b53, B:231:0x0b57, B:233:0x0b68, B:234:0x0b72, B:208:0x0a53, B:210:0x0a7e, B:211:0x0a83, B:212:0x0aa0, B:214:0x0aa4, B:216:0x0ab5, B:217:0x0abf, B:219:0x0adb, B:220:0x0b03, B:153:0x069c, B:155:0x06c5, B:157:0x06d4, B:159:0x06e3, B:160:0x06fc, B:191:0x09db, B:193:0x09ea, B:194:0x09f8, B:161:0x0701, B:163:0x0710, B:165:0x076e, B:166:0x0773, B:167:0x077e, B:169:0x078d, B:170:0x07a8, B:172:0x07b7, B:173:0x0814, B:175:0x0823, B:177:0x0832, B:178:0x0868, B:180:0x0877, B:182:0x08d6, B:183:0x08f3, B:184:0x090d, B:186:0x091c, B:187:0x0952, B:189:0x0961, B:190:0x09be, B:124:0x05b6, B:126:0x05d2, B:128:0x05f7, B:129:0x05fd, B:133:0x061c, B:142:0x0654, B:131:0x0602, B:134:0x0623, B:136:0x0632, B:137:0x0637, B:138:0x063b, B:140:0x064a, B:141:0x0650, B:143:0x0671, B:107:0x0508, B:109:0x050e, B:110:0x051b, B:112:0x0521, B:113:0x052e, B:115:0x0534, B:116:0x0541, B:118:0x0549, B:119:0x0556, B:39:0x030e, B:41:0x031d, B:43:0x032c, B:45:0x033b, B:47:0x034a, B:49:0x0359, B:52:0x036b, B:54:0x037a, B:56:0x0396, B:58:0x03a5, B:60:0x03b4, B:62:0x03c3, B:64:0x03d2, B:67:0x03e4, B:69:0x03f3, B:71:0x040f, B:73:0x041e, B:75:0x042d, B:77:0x043c, B:79:0x044b, B:82:0x045d, B:84:0x046c, B:87:0x047d, B:89:0x048c, B:92:0x049d, B:94:0x04ac, B:97:0x04bd, B:99:0x04cc, B:15:0x011a, B:17:0x0129, B:18:0x0185, B:19:0x018a, B:21:0x0199, B:22:0x01cf, B:24:0x01de, B:25:0x023b, B:8:0x004f), top: B:249:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0b14 A[Catch: Exception -> 0x004b, TryCatch #1 {Exception -> 0x004b, blocks: (B:3:0x0002, B:5:0x003b, B:9:0x0052, B:11:0x00ed, B:13:0x00fc, B:14:0x0115, B:26:0x0258, B:28:0x02c0, B:30:0x02cf, B:32:0x02de, B:34:0x02ed, B:36:0x02fc, B:103:0x04df, B:105:0x04f8, B:106:0x0504, B:120:0x0565, B:122:0x058b, B:196:0x09ff, B:198:0x0a1b, B:199:0x0a24, B:202:0x0a2f, B:204:0x0a33, B:206:0x0a44, B:207:0x0a4d, B:222:0x0b14, B:224:0x0b18, B:226:0x0b29, B:227:0x0b32, B:235:0x0b84, B:237:0x0b8e, B:238:0x0ba6, B:240:0x0bac, B:241:0x0bb0, B:228:0x0b36, B:229:0x0b53, B:231:0x0b57, B:233:0x0b68, B:234:0x0b72, B:208:0x0a53, B:210:0x0a7e, B:211:0x0a83, B:212:0x0aa0, B:214:0x0aa4, B:216:0x0ab5, B:217:0x0abf, B:219:0x0adb, B:220:0x0b03, B:153:0x069c, B:155:0x06c5, B:157:0x06d4, B:159:0x06e3, B:160:0x06fc, B:191:0x09db, B:193:0x09ea, B:194:0x09f8, B:161:0x0701, B:163:0x0710, B:165:0x076e, B:166:0x0773, B:167:0x077e, B:169:0x078d, B:170:0x07a8, B:172:0x07b7, B:173:0x0814, B:175:0x0823, B:177:0x0832, B:178:0x0868, B:180:0x0877, B:182:0x08d6, B:183:0x08f3, B:184:0x090d, B:186:0x091c, B:187:0x0952, B:189:0x0961, B:190:0x09be, B:124:0x05b6, B:126:0x05d2, B:128:0x05f7, B:129:0x05fd, B:133:0x061c, B:142:0x0654, B:131:0x0602, B:134:0x0623, B:136:0x0632, B:137:0x0637, B:138:0x063b, B:140:0x064a, B:141:0x0650, B:143:0x0671, B:107:0x0508, B:109:0x050e, B:110:0x051b, B:112:0x0521, B:113:0x052e, B:115:0x0534, B:116:0x0541, B:118:0x0549, B:119:0x0556, B:39:0x030e, B:41:0x031d, B:43:0x032c, B:45:0x033b, B:47:0x034a, B:49:0x0359, B:52:0x036b, B:54:0x037a, B:56:0x0396, B:58:0x03a5, B:60:0x03b4, B:62:0x03c3, B:64:0x03d2, B:67:0x03e4, B:69:0x03f3, B:71:0x040f, B:73:0x041e, B:75:0x042d, B:77:0x043c, B:79:0x044b, B:82:0x045d, B:84:0x046c, B:87:0x047d, B:89:0x048c, B:92:0x049d, B:94:0x04ac, B:97:0x04bd, B:99:0x04cc, B:15:0x011a, B:17:0x0129, B:18:0x0185, B:19:0x018a, B:21:0x0199, B:22:0x01cf, B:24:0x01de, B:25:0x023b, B:8:0x004f), top: B:249:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0b36 A[Catch: Exception -> 0x004b, TryCatch #1 {Exception -> 0x004b, blocks: (B:3:0x0002, B:5:0x003b, B:9:0x0052, B:11:0x00ed, B:13:0x00fc, B:14:0x0115, B:26:0x0258, B:28:0x02c0, B:30:0x02cf, B:32:0x02de, B:34:0x02ed, B:36:0x02fc, B:103:0x04df, B:105:0x04f8, B:106:0x0504, B:120:0x0565, B:122:0x058b, B:196:0x09ff, B:198:0x0a1b, B:199:0x0a24, B:202:0x0a2f, B:204:0x0a33, B:206:0x0a44, B:207:0x0a4d, B:222:0x0b14, B:224:0x0b18, B:226:0x0b29, B:227:0x0b32, B:235:0x0b84, B:237:0x0b8e, B:238:0x0ba6, B:240:0x0bac, B:241:0x0bb0, B:228:0x0b36, B:229:0x0b53, B:231:0x0b57, B:233:0x0b68, B:234:0x0b72, B:208:0x0a53, B:210:0x0a7e, B:211:0x0a83, B:212:0x0aa0, B:214:0x0aa4, B:216:0x0ab5, B:217:0x0abf, B:219:0x0adb, B:220:0x0b03, B:153:0x069c, B:155:0x06c5, B:157:0x06d4, B:159:0x06e3, B:160:0x06fc, B:191:0x09db, B:193:0x09ea, B:194:0x09f8, B:161:0x0701, B:163:0x0710, B:165:0x076e, B:166:0x0773, B:167:0x077e, B:169:0x078d, B:170:0x07a8, B:172:0x07b7, B:173:0x0814, B:175:0x0823, B:177:0x0832, B:178:0x0868, B:180:0x0877, B:182:0x08d6, B:183:0x08f3, B:184:0x090d, B:186:0x091c, B:187:0x0952, B:189:0x0961, B:190:0x09be, B:124:0x05b6, B:126:0x05d2, B:128:0x05f7, B:129:0x05fd, B:133:0x061c, B:142:0x0654, B:131:0x0602, B:134:0x0623, B:136:0x0632, B:137:0x0637, B:138:0x063b, B:140:0x064a, B:141:0x0650, B:143:0x0671, B:107:0x0508, B:109:0x050e, B:110:0x051b, B:112:0x0521, B:113:0x052e, B:115:0x0534, B:116:0x0541, B:118:0x0549, B:119:0x0556, B:39:0x030e, B:41:0x031d, B:43:0x032c, B:45:0x033b, B:47:0x034a, B:49:0x0359, B:52:0x036b, B:54:0x037a, B:56:0x0396, B:58:0x03a5, B:60:0x03b4, B:62:0x03c3, B:64:0x03d2, B:67:0x03e4, B:69:0x03f3, B:71:0x040f, B:73:0x041e, B:75:0x042d, B:77:0x043c, B:79:0x044b, B:82:0x045d, B:84:0x046c, B:87:0x047d, B:89:0x048c, B:92:0x049d, B:94:0x04ac, B:97:0x04bd, B:99:0x04cc, B:15:0x011a, B:17:0x0129, B:18:0x0185, B:19:0x018a, B:21:0x0199, B:22:0x01cf, B:24:0x01de, B:25:0x023b, B:8:0x004f), top: B:249:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0b53 A[Catch: Exception -> 0x004b, TryCatch #1 {Exception -> 0x004b, blocks: (B:3:0x0002, B:5:0x003b, B:9:0x0052, B:11:0x00ed, B:13:0x00fc, B:14:0x0115, B:26:0x0258, B:28:0x02c0, B:30:0x02cf, B:32:0x02de, B:34:0x02ed, B:36:0x02fc, B:103:0x04df, B:105:0x04f8, B:106:0x0504, B:120:0x0565, B:122:0x058b, B:196:0x09ff, B:198:0x0a1b, B:199:0x0a24, B:202:0x0a2f, B:204:0x0a33, B:206:0x0a44, B:207:0x0a4d, B:222:0x0b14, B:224:0x0b18, B:226:0x0b29, B:227:0x0b32, B:235:0x0b84, B:237:0x0b8e, B:238:0x0ba6, B:240:0x0bac, B:241:0x0bb0, B:228:0x0b36, B:229:0x0b53, B:231:0x0b57, B:233:0x0b68, B:234:0x0b72, B:208:0x0a53, B:210:0x0a7e, B:211:0x0a83, B:212:0x0aa0, B:214:0x0aa4, B:216:0x0ab5, B:217:0x0abf, B:219:0x0adb, B:220:0x0b03, B:153:0x069c, B:155:0x06c5, B:157:0x06d4, B:159:0x06e3, B:160:0x06fc, B:191:0x09db, B:193:0x09ea, B:194:0x09f8, B:161:0x0701, B:163:0x0710, B:165:0x076e, B:166:0x0773, B:167:0x077e, B:169:0x078d, B:170:0x07a8, B:172:0x07b7, B:173:0x0814, B:175:0x0823, B:177:0x0832, B:178:0x0868, B:180:0x0877, B:182:0x08d6, B:183:0x08f3, B:184:0x090d, B:186:0x091c, B:187:0x0952, B:189:0x0961, B:190:0x09be, B:124:0x05b6, B:126:0x05d2, B:128:0x05f7, B:129:0x05fd, B:133:0x061c, B:142:0x0654, B:131:0x0602, B:134:0x0623, B:136:0x0632, B:137:0x0637, B:138:0x063b, B:140:0x064a, B:141:0x0650, B:143:0x0671, B:107:0x0508, B:109:0x050e, B:110:0x051b, B:112:0x0521, B:113:0x052e, B:115:0x0534, B:116:0x0541, B:118:0x0549, B:119:0x0556, B:39:0x030e, B:41:0x031d, B:43:0x032c, B:45:0x033b, B:47:0x034a, B:49:0x0359, B:52:0x036b, B:54:0x037a, B:56:0x0396, B:58:0x03a5, B:60:0x03b4, B:62:0x03c3, B:64:0x03d2, B:67:0x03e4, B:69:0x03f3, B:71:0x040f, B:73:0x041e, B:75:0x042d, B:77:0x043c, B:79:0x044b, B:82:0x045d, B:84:0x046c, B:87:0x047d, B:89:0x048c, B:92:0x049d, B:94:0x04ac, B:97:0x04bd, B:99:0x04cc, B:15:0x011a, B:17:0x0129, B:18:0x0185, B:19:0x018a, B:21:0x0199, B:22:0x01cf, B:24:0x01de, B:25:0x023b, B:8:0x004f), top: B:249:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0b72 A[Catch: Exception -> 0x004b, TryCatch #1 {Exception -> 0x004b, blocks: (B:3:0x0002, B:5:0x003b, B:9:0x0052, B:11:0x00ed, B:13:0x00fc, B:14:0x0115, B:26:0x0258, B:28:0x02c0, B:30:0x02cf, B:32:0x02de, B:34:0x02ed, B:36:0x02fc, B:103:0x04df, B:105:0x04f8, B:106:0x0504, B:120:0x0565, B:122:0x058b, B:196:0x09ff, B:198:0x0a1b, B:199:0x0a24, B:202:0x0a2f, B:204:0x0a33, B:206:0x0a44, B:207:0x0a4d, B:222:0x0b14, B:224:0x0b18, B:226:0x0b29, B:227:0x0b32, B:235:0x0b84, B:237:0x0b8e, B:238:0x0ba6, B:240:0x0bac, B:241:0x0bb0, B:228:0x0b36, B:229:0x0b53, B:231:0x0b57, B:233:0x0b68, B:234:0x0b72, B:208:0x0a53, B:210:0x0a7e, B:211:0x0a83, B:212:0x0aa0, B:214:0x0aa4, B:216:0x0ab5, B:217:0x0abf, B:219:0x0adb, B:220:0x0b03, B:153:0x069c, B:155:0x06c5, B:157:0x06d4, B:159:0x06e3, B:160:0x06fc, B:191:0x09db, B:193:0x09ea, B:194:0x09f8, B:161:0x0701, B:163:0x0710, B:165:0x076e, B:166:0x0773, B:167:0x077e, B:169:0x078d, B:170:0x07a8, B:172:0x07b7, B:173:0x0814, B:175:0x0823, B:177:0x0832, B:178:0x0868, B:180:0x0877, B:182:0x08d6, B:183:0x08f3, B:184:0x090d, B:186:0x091c, B:187:0x0952, B:189:0x0961, B:190:0x09be, B:124:0x05b6, B:126:0x05d2, B:128:0x05f7, B:129:0x05fd, B:133:0x061c, B:142:0x0654, B:131:0x0602, B:134:0x0623, B:136:0x0632, B:137:0x0637, B:138:0x063b, B:140:0x064a, B:141:0x0650, B:143:0x0671, B:107:0x0508, B:109:0x050e, B:110:0x051b, B:112:0x0521, B:113:0x052e, B:115:0x0534, B:116:0x0541, B:118:0x0549, B:119:0x0556, B:39:0x030e, B:41:0x031d, B:43:0x032c, B:45:0x033b, B:47:0x034a, B:49:0x0359, B:52:0x036b, B:54:0x037a, B:56:0x0396, B:58:0x03a5, B:60:0x03b4, B:62:0x03c3, B:64:0x03d2, B:67:0x03e4, B:69:0x03f3, B:71:0x040f, B:73:0x041e, B:75:0x042d, B:77:0x043c, B:79:0x044b, B:82:0x045d, B:84:0x046c, B:87:0x047d, B:89:0x048c, B:92:0x049d, B:94:0x04ac, B:97:0x04bd, B:99:0x04cc, B:15:0x011a, B:17:0x0129, B:18:0x0185, B:19:0x018a, B:21:0x0199, B:22:0x01cf, B:24:0x01de, B:25:0x023b, B:8:0x004f), top: B:249:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0b8e A[Catch: Exception -> 0x004b, TryCatch #1 {Exception -> 0x004b, blocks: (B:3:0x0002, B:5:0x003b, B:9:0x0052, B:11:0x00ed, B:13:0x00fc, B:14:0x0115, B:26:0x0258, B:28:0x02c0, B:30:0x02cf, B:32:0x02de, B:34:0x02ed, B:36:0x02fc, B:103:0x04df, B:105:0x04f8, B:106:0x0504, B:120:0x0565, B:122:0x058b, B:196:0x09ff, B:198:0x0a1b, B:199:0x0a24, B:202:0x0a2f, B:204:0x0a33, B:206:0x0a44, B:207:0x0a4d, B:222:0x0b14, B:224:0x0b18, B:226:0x0b29, B:227:0x0b32, B:235:0x0b84, B:237:0x0b8e, B:238:0x0ba6, B:240:0x0bac, B:241:0x0bb0, B:228:0x0b36, B:229:0x0b53, B:231:0x0b57, B:233:0x0b68, B:234:0x0b72, B:208:0x0a53, B:210:0x0a7e, B:211:0x0a83, B:212:0x0aa0, B:214:0x0aa4, B:216:0x0ab5, B:217:0x0abf, B:219:0x0adb, B:220:0x0b03, B:153:0x069c, B:155:0x06c5, B:157:0x06d4, B:159:0x06e3, B:160:0x06fc, B:191:0x09db, B:193:0x09ea, B:194:0x09f8, B:161:0x0701, B:163:0x0710, B:165:0x076e, B:166:0x0773, B:167:0x077e, B:169:0x078d, B:170:0x07a8, B:172:0x07b7, B:173:0x0814, B:175:0x0823, B:177:0x0832, B:178:0x0868, B:180:0x0877, B:182:0x08d6, B:183:0x08f3, B:184:0x090d, B:186:0x091c, B:187:0x0952, B:189:0x0961, B:190:0x09be, B:124:0x05b6, B:126:0x05d2, B:128:0x05f7, B:129:0x05fd, B:133:0x061c, B:142:0x0654, B:131:0x0602, B:134:0x0623, B:136:0x0632, B:137:0x0637, B:138:0x063b, B:140:0x064a, B:141:0x0650, B:143:0x0671, B:107:0x0508, B:109:0x050e, B:110:0x051b, B:112:0x0521, B:113:0x052e, B:115:0x0534, B:116:0x0541, B:118:0x0549, B:119:0x0556, B:39:0x030e, B:41:0x031d, B:43:0x032c, B:45:0x033b, B:47:0x034a, B:49:0x0359, B:52:0x036b, B:54:0x037a, B:56:0x0396, B:58:0x03a5, B:60:0x03b4, B:62:0x03c3, B:64:0x03d2, B:67:0x03e4, B:69:0x03f3, B:71:0x040f, B:73:0x041e, B:75:0x042d, B:77:0x043c, B:79:0x044b, B:82:0x045d, B:84:0x046c, B:87:0x047d, B:89:0x048c, B:92:0x049d, B:94:0x04ac, B:97:0x04bd, B:99:0x04cc, B:15:0x011a, B:17:0x0129, B:18:0x0185, B:19:0x018a, B:21:0x0199, B:22:0x01cf, B:24:0x01de, B:25:0x023b, B:8:0x004f), top: B:249:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0ba6 A[Catch: Exception -> 0x004b, TryCatch #1 {Exception -> 0x004b, blocks: (B:3:0x0002, B:5:0x003b, B:9:0x0052, B:11:0x00ed, B:13:0x00fc, B:14:0x0115, B:26:0x0258, B:28:0x02c0, B:30:0x02cf, B:32:0x02de, B:34:0x02ed, B:36:0x02fc, B:103:0x04df, B:105:0x04f8, B:106:0x0504, B:120:0x0565, B:122:0x058b, B:196:0x09ff, B:198:0x0a1b, B:199:0x0a24, B:202:0x0a2f, B:204:0x0a33, B:206:0x0a44, B:207:0x0a4d, B:222:0x0b14, B:224:0x0b18, B:226:0x0b29, B:227:0x0b32, B:235:0x0b84, B:237:0x0b8e, B:238:0x0ba6, B:240:0x0bac, B:241:0x0bb0, B:228:0x0b36, B:229:0x0b53, B:231:0x0b57, B:233:0x0b68, B:234:0x0b72, B:208:0x0a53, B:210:0x0a7e, B:211:0x0a83, B:212:0x0aa0, B:214:0x0aa4, B:216:0x0ab5, B:217:0x0abf, B:219:0x0adb, B:220:0x0b03, B:153:0x069c, B:155:0x06c5, B:157:0x06d4, B:159:0x06e3, B:160:0x06fc, B:191:0x09db, B:193:0x09ea, B:194:0x09f8, B:161:0x0701, B:163:0x0710, B:165:0x076e, B:166:0x0773, B:167:0x077e, B:169:0x078d, B:170:0x07a8, B:172:0x07b7, B:173:0x0814, B:175:0x0823, B:177:0x0832, B:178:0x0868, B:180:0x0877, B:182:0x08d6, B:183:0x08f3, B:184:0x090d, B:186:0x091c, B:187:0x0952, B:189:0x0961, B:190:0x09be, B:124:0x05b6, B:126:0x05d2, B:128:0x05f7, B:129:0x05fd, B:133:0x061c, B:142:0x0654, B:131:0x0602, B:134:0x0623, B:136:0x0632, B:137:0x0637, B:138:0x063b, B:140:0x064a, B:141:0x0650, B:143:0x0671, B:107:0x0508, B:109:0x050e, B:110:0x051b, B:112:0x0521, B:113:0x052e, B:115:0x0534, B:116:0x0541, B:118:0x0549, B:119:0x0556, B:39:0x030e, B:41:0x031d, B:43:0x032c, B:45:0x033b, B:47:0x034a, B:49:0x0359, B:52:0x036b, B:54:0x037a, B:56:0x0396, B:58:0x03a5, B:60:0x03b4, B:62:0x03c3, B:64:0x03d2, B:67:0x03e4, B:69:0x03f3, B:71:0x040f, B:73:0x041e, B:75:0x042d, B:77:0x043c, B:79:0x044b, B:82:0x045d, B:84:0x046c, B:87:0x047d, B:89:0x048c, B:92:0x049d, B:94:0x04ac, B:97:0x04bd, B:99:0x04cc, B:15:0x011a, B:17:0x0129, B:18:0x0185, B:19:0x018a, B:21:0x0199, B:22:0x01cf, B:24:0x01de, B:25:0x023b, B:8:0x004f), top: B:249:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x030e A[Catch: Exception -> 0x004b, TryCatch #1 {Exception -> 0x004b, blocks: (B:3:0x0002, B:5:0x003b, B:9:0x0052, B:11:0x00ed, B:13:0x00fc, B:14:0x0115, B:26:0x0258, B:28:0x02c0, B:30:0x02cf, B:32:0x02de, B:34:0x02ed, B:36:0x02fc, B:103:0x04df, B:105:0x04f8, B:106:0x0504, B:120:0x0565, B:122:0x058b, B:196:0x09ff, B:198:0x0a1b, B:199:0x0a24, B:202:0x0a2f, B:204:0x0a33, B:206:0x0a44, B:207:0x0a4d, B:222:0x0b14, B:224:0x0b18, B:226:0x0b29, B:227:0x0b32, B:235:0x0b84, B:237:0x0b8e, B:238:0x0ba6, B:240:0x0bac, B:241:0x0bb0, B:228:0x0b36, B:229:0x0b53, B:231:0x0b57, B:233:0x0b68, B:234:0x0b72, B:208:0x0a53, B:210:0x0a7e, B:211:0x0a83, B:212:0x0aa0, B:214:0x0aa4, B:216:0x0ab5, B:217:0x0abf, B:219:0x0adb, B:220:0x0b03, B:153:0x069c, B:155:0x06c5, B:157:0x06d4, B:159:0x06e3, B:160:0x06fc, B:191:0x09db, B:193:0x09ea, B:194:0x09f8, B:161:0x0701, B:163:0x0710, B:165:0x076e, B:166:0x0773, B:167:0x077e, B:169:0x078d, B:170:0x07a8, B:172:0x07b7, B:173:0x0814, B:175:0x0823, B:177:0x0832, B:178:0x0868, B:180:0x0877, B:182:0x08d6, B:183:0x08f3, B:184:0x090d, B:186:0x091c, B:187:0x0952, B:189:0x0961, B:190:0x09be, B:124:0x05b6, B:126:0x05d2, B:128:0x05f7, B:129:0x05fd, B:133:0x061c, B:142:0x0654, B:131:0x0602, B:134:0x0623, B:136:0x0632, B:137:0x0637, B:138:0x063b, B:140:0x064a, B:141:0x0650, B:143:0x0671, B:107:0x0508, B:109:0x050e, B:110:0x051b, B:112:0x0521, B:113:0x052e, B:115:0x0534, B:116:0x0541, B:118:0x0549, B:119:0x0556, B:39:0x030e, B:41:0x031d, B:43:0x032c, B:45:0x033b, B:47:0x034a, B:49:0x0359, B:52:0x036b, B:54:0x037a, B:56:0x0396, B:58:0x03a5, B:60:0x03b4, B:62:0x03c3, B:64:0x03d2, B:67:0x03e4, B:69:0x03f3, B:71:0x040f, B:73:0x041e, B:75:0x042d, B:77:0x043c, B:79:0x044b, B:82:0x045d, B:84:0x046c, B:87:0x047d, B:89:0x048c, B:92:0x049d, B:94:0x04ac, B:97:0x04bd, B:99:0x04cc, B:15:0x011a, B:17:0x0129, B:18:0x0185, B:19:0x018a, B:21:0x0199, B:22:0x01cf, B:24:0x01de, B:25:0x023b, B:8:0x004f), top: B:249:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x036b A[Catch: Exception -> 0x004b, TryCatch #1 {Exception -> 0x004b, blocks: (B:3:0x0002, B:5:0x003b, B:9:0x0052, B:11:0x00ed, B:13:0x00fc, B:14:0x0115, B:26:0x0258, B:28:0x02c0, B:30:0x02cf, B:32:0x02de, B:34:0x02ed, B:36:0x02fc, B:103:0x04df, B:105:0x04f8, B:106:0x0504, B:120:0x0565, B:122:0x058b, B:196:0x09ff, B:198:0x0a1b, B:199:0x0a24, B:202:0x0a2f, B:204:0x0a33, B:206:0x0a44, B:207:0x0a4d, B:222:0x0b14, B:224:0x0b18, B:226:0x0b29, B:227:0x0b32, B:235:0x0b84, B:237:0x0b8e, B:238:0x0ba6, B:240:0x0bac, B:241:0x0bb0, B:228:0x0b36, B:229:0x0b53, B:231:0x0b57, B:233:0x0b68, B:234:0x0b72, B:208:0x0a53, B:210:0x0a7e, B:211:0x0a83, B:212:0x0aa0, B:214:0x0aa4, B:216:0x0ab5, B:217:0x0abf, B:219:0x0adb, B:220:0x0b03, B:153:0x069c, B:155:0x06c5, B:157:0x06d4, B:159:0x06e3, B:160:0x06fc, B:191:0x09db, B:193:0x09ea, B:194:0x09f8, B:161:0x0701, B:163:0x0710, B:165:0x076e, B:166:0x0773, B:167:0x077e, B:169:0x078d, B:170:0x07a8, B:172:0x07b7, B:173:0x0814, B:175:0x0823, B:177:0x0832, B:178:0x0868, B:180:0x0877, B:182:0x08d6, B:183:0x08f3, B:184:0x090d, B:186:0x091c, B:187:0x0952, B:189:0x0961, B:190:0x09be, B:124:0x05b6, B:126:0x05d2, B:128:0x05f7, B:129:0x05fd, B:133:0x061c, B:142:0x0654, B:131:0x0602, B:134:0x0623, B:136:0x0632, B:137:0x0637, B:138:0x063b, B:140:0x064a, B:141:0x0650, B:143:0x0671, B:107:0x0508, B:109:0x050e, B:110:0x051b, B:112:0x0521, B:113:0x052e, B:115:0x0534, B:116:0x0541, B:118:0x0549, B:119:0x0556, B:39:0x030e, B:41:0x031d, B:43:0x032c, B:45:0x033b, B:47:0x034a, B:49:0x0359, B:52:0x036b, B:54:0x037a, B:56:0x0396, B:58:0x03a5, B:60:0x03b4, B:62:0x03c3, B:64:0x03d2, B:67:0x03e4, B:69:0x03f3, B:71:0x040f, B:73:0x041e, B:75:0x042d, B:77:0x043c, B:79:0x044b, B:82:0x045d, B:84:0x046c, B:87:0x047d, B:89:0x048c, B:92:0x049d, B:94:0x04ac, B:97:0x04bd, B:99:0x04cc, B:15:0x011a, B:17:0x0129, B:18:0x0185, B:19:0x018a, B:21:0x0199, B:22:0x01cf, B:24:0x01de, B:25:0x023b, B:8:0x004f), top: B:249:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x03e4 A[Catch: Exception -> 0x004b, TryCatch #1 {Exception -> 0x004b, blocks: (B:3:0x0002, B:5:0x003b, B:9:0x0052, B:11:0x00ed, B:13:0x00fc, B:14:0x0115, B:26:0x0258, B:28:0x02c0, B:30:0x02cf, B:32:0x02de, B:34:0x02ed, B:36:0x02fc, B:103:0x04df, B:105:0x04f8, B:106:0x0504, B:120:0x0565, B:122:0x058b, B:196:0x09ff, B:198:0x0a1b, B:199:0x0a24, B:202:0x0a2f, B:204:0x0a33, B:206:0x0a44, B:207:0x0a4d, B:222:0x0b14, B:224:0x0b18, B:226:0x0b29, B:227:0x0b32, B:235:0x0b84, B:237:0x0b8e, B:238:0x0ba6, B:240:0x0bac, B:241:0x0bb0, B:228:0x0b36, B:229:0x0b53, B:231:0x0b57, B:233:0x0b68, B:234:0x0b72, B:208:0x0a53, B:210:0x0a7e, B:211:0x0a83, B:212:0x0aa0, B:214:0x0aa4, B:216:0x0ab5, B:217:0x0abf, B:219:0x0adb, B:220:0x0b03, B:153:0x069c, B:155:0x06c5, B:157:0x06d4, B:159:0x06e3, B:160:0x06fc, B:191:0x09db, B:193:0x09ea, B:194:0x09f8, B:161:0x0701, B:163:0x0710, B:165:0x076e, B:166:0x0773, B:167:0x077e, B:169:0x078d, B:170:0x07a8, B:172:0x07b7, B:173:0x0814, B:175:0x0823, B:177:0x0832, B:178:0x0868, B:180:0x0877, B:182:0x08d6, B:183:0x08f3, B:184:0x090d, B:186:0x091c, B:187:0x0952, B:189:0x0961, B:190:0x09be, B:124:0x05b6, B:126:0x05d2, B:128:0x05f7, B:129:0x05fd, B:133:0x061c, B:142:0x0654, B:131:0x0602, B:134:0x0623, B:136:0x0632, B:137:0x0637, B:138:0x063b, B:140:0x064a, B:141:0x0650, B:143:0x0671, B:107:0x0508, B:109:0x050e, B:110:0x051b, B:112:0x0521, B:113:0x052e, B:115:0x0534, B:116:0x0541, B:118:0x0549, B:119:0x0556, B:39:0x030e, B:41:0x031d, B:43:0x032c, B:45:0x033b, B:47:0x034a, B:49:0x0359, B:52:0x036b, B:54:0x037a, B:56:0x0396, B:58:0x03a5, B:60:0x03b4, B:62:0x03c3, B:64:0x03d2, B:67:0x03e4, B:69:0x03f3, B:71:0x040f, B:73:0x041e, B:75:0x042d, B:77:0x043c, B:79:0x044b, B:82:0x045d, B:84:0x046c, B:87:0x047d, B:89:0x048c, B:92:0x049d, B:94:0x04ac, B:97:0x04bd, B:99:0x04cc, B:15:0x011a, B:17:0x0129, B:18:0x0185, B:19:0x018a, B:21:0x0199, B:22:0x01cf, B:24:0x01de, B:25:0x023b, B:8:0x004f), top: B:249:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x045d A[Catch: Exception -> 0x004b, TryCatch #1 {Exception -> 0x004b, blocks: (B:3:0x0002, B:5:0x003b, B:9:0x0052, B:11:0x00ed, B:13:0x00fc, B:14:0x0115, B:26:0x0258, B:28:0x02c0, B:30:0x02cf, B:32:0x02de, B:34:0x02ed, B:36:0x02fc, B:103:0x04df, B:105:0x04f8, B:106:0x0504, B:120:0x0565, B:122:0x058b, B:196:0x09ff, B:198:0x0a1b, B:199:0x0a24, B:202:0x0a2f, B:204:0x0a33, B:206:0x0a44, B:207:0x0a4d, B:222:0x0b14, B:224:0x0b18, B:226:0x0b29, B:227:0x0b32, B:235:0x0b84, B:237:0x0b8e, B:238:0x0ba6, B:240:0x0bac, B:241:0x0bb0, B:228:0x0b36, B:229:0x0b53, B:231:0x0b57, B:233:0x0b68, B:234:0x0b72, B:208:0x0a53, B:210:0x0a7e, B:211:0x0a83, B:212:0x0aa0, B:214:0x0aa4, B:216:0x0ab5, B:217:0x0abf, B:219:0x0adb, B:220:0x0b03, B:153:0x069c, B:155:0x06c5, B:157:0x06d4, B:159:0x06e3, B:160:0x06fc, B:191:0x09db, B:193:0x09ea, B:194:0x09f8, B:161:0x0701, B:163:0x0710, B:165:0x076e, B:166:0x0773, B:167:0x077e, B:169:0x078d, B:170:0x07a8, B:172:0x07b7, B:173:0x0814, B:175:0x0823, B:177:0x0832, B:178:0x0868, B:180:0x0877, B:182:0x08d6, B:183:0x08f3, B:184:0x090d, B:186:0x091c, B:187:0x0952, B:189:0x0961, B:190:0x09be, B:124:0x05b6, B:126:0x05d2, B:128:0x05f7, B:129:0x05fd, B:133:0x061c, B:142:0x0654, B:131:0x0602, B:134:0x0623, B:136:0x0632, B:137:0x0637, B:138:0x063b, B:140:0x064a, B:141:0x0650, B:143:0x0671, B:107:0x0508, B:109:0x050e, B:110:0x051b, B:112:0x0521, B:113:0x052e, B:115:0x0534, B:116:0x0541, B:118:0x0549, B:119:0x0556, B:39:0x030e, B:41:0x031d, B:43:0x032c, B:45:0x033b, B:47:0x034a, B:49:0x0359, B:52:0x036b, B:54:0x037a, B:56:0x0396, B:58:0x03a5, B:60:0x03b4, B:62:0x03c3, B:64:0x03d2, B:67:0x03e4, B:69:0x03f3, B:71:0x040f, B:73:0x041e, B:75:0x042d, B:77:0x043c, B:79:0x044b, B:82:0x045d, B:84:0x046c, B:87:0x047d, B:89:0x048c, B:92:0x049d, B:94:0x04ac, B:97:0x04bd, B:99:0x04cc, B:15:0x011a, B:17:0x0129, B:18:0x0185, B:19:0x018a, B:21:0x0199, B:22:0x01cf, B:24:0x01de, B:25:0x023b, B:8:0x004f), top: B:249:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x047d A[Catch: Exception -> 0x004b, TryCatch #1 {Exception -> 0x004b, blocks: (B:3:0x0002, B:5:0x003b, B:9:0x0052, B:11:0x00ed, B:13:0x00fc, B:14:0x0115, B:26:0x0258, B:28:0x02c0, B:30:0x02cf, B:32:0x02de, B:34:0x02ed, B:36:0x02fc, B:103:0x04df, B:105:0x04f8, B:106:0x0504, B:120:0x0565, B:122:0x058b, B:196:0x09ff, B:198:0x0a1b, B:199:0x0a24, B:202:0x0a2f, B:204:0x0a33, B:206:0x0a44, B:207:0x0a4d, B:222:0x0b14, B:224:0x0b18, B:226:0x0b29, B:227:0x0b32, B:235:0x0b84, B:237:0x0b8e, B:238:0x0ba6, B:240:0x0bac, B:241:0x0bb0, B:228:0x0b36, B:229:0x0b53, B:231:0x0b57, B:233:0x0b68, B:234:0x0b72, B:208:0x0a53, B:210:0x0a7e, B:211:0x0a83, B:212:0x0aa0, B:214:0x0aa4, B:216:0x0ab5, B:217:0x0abf, B:219:0x0adb, B:220:0x0b03, B:153:0x069c, B:155:0x06c5, B:157:0x06d4, B:159:0x06e3, B:160:0x06fc, B:191:0x09db, B:193:0x09ea, B:194:0x09f8, B:161:0x0701, B:163:0x0710, B:165:0x076e, B:166:0x0773, B:167:0x077e, B:169:0x078d, B:170:0x07a8, B:172:0x07b7, B:173:0x0814, B:175:0x0823, B:177:0x0832, B:178:0x0868, B:180:0x0877, B:182:0x08d6, B:183:0x08f3, B:184:0x090d, B:186:0x091c, B:187:0x0952, B:189:0x0961, B:190:0x09be, B:124:0x05b6, B:126:0x05d2, B:128:0x05f7, B:129:0x05fd, B:133:0x061c, B:142:0x0654, B:131:0x0602, B:134:0x0623, B:136:0x0632, B:137:0x0637, B:138:0x063b, B:140:0x064a, B:141:0x0650, B:143:0x0671, B:107:0x0508, B:109:0x050e, B:110:0x051b, B:112:0x0521, B:113:0x052e, B:115:0x0534, B:116:0x0541, B:118:0x0549, B:119:0x0556, B:39:0x030e, B:41:0x031d, B:43:0x032c, B:45:0x033b, B:47:0x034a, B:49:0x0359, B:52:0x036b, B:54:0x037a, B:56:0x0396, B:58:0x03a5, B:60:0x03b4, B:62:0x03c3, B:64:0x03d2, B:67:0x03e4, B:69:0x03f3, B:71:0x040f, B:73:0x041e, B:75:0x042d, B:77:0x043c, B:79:0x044b, B:82:0x045d, B:84:0x046c, B:87:0x047d, B:89:0x048c, B:92:0x049d, B:94:0x04ac, B:97:0x04bd, B:99:0x04cc, B:15:0x011a, B:17:0x0129, B:18:0x0185, B:19:0x018a, B:21:0x0199, B:22:0x01cf, B:24:0x01de, B:25:0x023b, B:8:0x004f), top: B:249:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x049d A[Catch: Exception -> 0x004b, TryCatch #1 {Exception -> 0x004b, blocks: (B:3:0x0002, B:5:0x003b, B:9:0x0052, B:11:0x00ed, B:13:0x00fc, B:14:0x0115, B:26:0x0258, B:28:0x02c0, B:30:0x02cf, B:32:0x02de, B:34:0x02ed, B:36:0x02fc, B:103:0x04df, B:105:0x04f8, B:106:0x0504, B:120:0x0565, B:122:0x058b, B:196:0x09ff, B:198:0x0a1b, B:199:0x0a24, B:202:0x0a2f, B:204:0x0a33, B:206:0x0a44, B:207:0x0a4d, B:222:0x0b14, B:224:0x0b18, B:226:0x0b29, B:227:0x0b32, B:235:0x0b84, B:237:0x0b8e, B:238:0x0ba6, B:240:0x0bac, B:241:0x0bb0, B:228:0x0b36, B:229:0x0b53, B:231:0x0b57, B:233:0x0b68, B:234:0x0b72, B:208:0x0a53, B:210:0x0a7e, B:211:0x0a83, B:212:0x0aa0, B:214:0x0aa4, B:216:0x0ab5, B:217:0x0abf, B:219:0x0adb, B:220:0x0b03, B:153:0x069c, B:155:0x06c5, B:157:0x06d4, B:159:0x06e3, B:160:0x06fc, B:191:0x09db, B:193:0x09ea, B:194:0x09f8, B:161:0x0701, B:163:0x0710, B:165:0x076e, B:166:0x0773, B:167:0x077e, B:169:0x078d, B:170:0x07a8, B:172:0x07b7, B:173:0x0814, B:175:0x0823, B:177:0x0832, B:178:0x0868, B:180:0x0877, B:182:0x08d6, B:183:0x08f3, B:184:0x090d, B:186:0x091c, B:187:0x0952, B:189:0x0961, B:190:0x09be, B:124:0x05b6, B:126:0x05d2, B:128:0x05f7, B:129:0x05fd, B:133:0x061c, B:142:0x0654, B:131:0x0602, B:134:0x0623, B:136:0x0632, B:137:0x0637, B:138:0x063b, B:140:0x064a, B:141:0x0650, B:143:0x0671, B:107:0x0508, B:109:0x050e, B:110:0x051b, B:112:0x0521, B:113:0x052e, B:115:0x0534, B:116:0x0541, B:118:0x0549, B:119:0x0556, B:39:0x030e, B:41:0x031d, B:43:0x032c, B:45:0x033b, B:47:0x034a, B:49:0x0359, B:52:0x036b, B:54:0x037a, B:56:0x0396, B:58:0x03a5, B:60:0x03b4, B:62:0x03c3, B:64:0x03d2, B:67:0x03e4, B:69:0x03f3, B:71:0x040f, B:73:0x041e, B:75:0x042d, B:77:0x043c, B:79:0x044b, B:82:0x045d, B:84:0x046c, B:87:0x047d, B:89:0x048c, B:92:0x049d, B:94:0x04ac, B:97:0x04bd, B:99:0x04cc, B:15:0x011a, B:17:0x0129, B:18:0x0185, B:19:0x018a, B:21:0x0199, B:22:0x01cf, B:24:0x01de, B:25:0x023b, B:8:0x004f), top: B:249:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x04bd A[Catch: Exception -> 0x004b, TryCatch #1 {Exception -> 0x004b, blocks: (B:3:0x0002, B:5:0x003b, B:9:0x0052, B:11:0x00ed, B:13:0x00fc, B:14:0x0115, B:26:0x0258, B:28:0x02c0, B:30:0x02cf, B:32:0x02de, B:34:0x02ed, B:36:0x02fc, B:103:0x04df, B:105:0x04f8, B:106:0x0504, B:120:0x0565, B:122:0x058b, B:196:0x09ff, B:198:0x0a1b, B:199:0x0a24, B:202:0x0a2f, B:204:0x0a33, B:206:0x0a44, B:207:0x0a4d, B:222:0x0b14, B:224:0x0b18, B:226:0x0b29, B:227:0x0b32, B:235:0x0b84, B:237:0x0b8e, B:238:0x0ba6, B:240:0x0bac, B:241:0x0bb0, B:228:0x0b36, B:229:0x0b53, B:231:0x0b57, B:233:0x0b68, B:234:0x0b72, B:208:0x0a53, B:210:0x0a7e, B:211:0x0a83, B:212:0x0aa0, B:214:0x0aa4, B:216:0x0ab5, B:217:0x0abf, B:219:0x0adb, B:220:0x0b03, B:153:0x069c, B:155:0x06c5, B:157:0x06d4, B:159:0x06e3, B:160:0x06fc, B:191:0x09db, B:193:0x09ea, B:194:0x09f8, B:161:0x0701, B:163:0x0710, B:165:0x076e, B:166:0x0773, B:167:0x077e, B:169:0x078d, B:170:0x07a8, B:172:0x07b7, B:173:0x0814, B:175:0x0823, B:177:0x0832, B:178:0x0868, B:180:0x0877, B:182:0x08d6, B:183:0x08f3, B:184:0x090d, B:186:0x091c, B:187:0x0952, B:189:0x0961, B:190:0x09be, B:124:0x05b6, B:126:0x05d2, B:128:0x05f7, B:129:0x05fd, B:133:0x061c, B:142:0x0654, B:131:0x0602, B:134:0x0623, B:136:0x0632, B:137:0x0637, B:138:0x063b, B:140:0x064a, B:141:0x0650, B:143:0x0671, B:107:0x0508, B:109:0x050e, B:110:0x051b, B:112:0x0521, B:113:0x052e, B:115:0x0534, B:116:0x0541, B:118:0x0549, B:119:0x0556, B:39:0x030e, B:41:0x031d, B:43:0x032c, B:45:0x033b, B:47:0x034a, B:49:0x0359, B:52:0x036b, B:54:0x037a, B:56:0x0396, B:58:0x03a5, B:60:0x03b4, B:62:0x03c3, B:64:0x03d2, B:67:0x03e4, B:69:0x03f3, B:71:0x040f, B:73:0x041e, B:75:0x042d, B:77:0x043c, B:79:0x044b, B:82:0x045d, B:84:0x046c, B:87:0x047d, B:89:0x048c, B:92:0x049d, B:94:0x04ac, B:97:0x04bd, B:99:0x04cc, B:15:0x011a, B:17:0x0129, B:18:0x0185, B:19:0x018a, B:21:0x0199, B:22:0x01cf, B:24:0x01de, B:25:0x023b, B:8:0x004f), top: B:249:0x0002, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void X() throws org.json.JSONException, java.net.UnknownHostException {
        /*
            Method dump skipped, instructions count: 3036
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rased.vpn.app.activities.OpenVPNClient.X():void");
    }

    public final void Y() {
        try {
            this.a0.setText(getString(R.string.connecting));
            this.a0.setTextColor(-65536);
            Intent intentPrepare = VpnService.prepare(this);
            if (intentPrepare != null) {
                SkStatus.updateStateString(Deobfuscator$MHRTUNNELVPN$app.getString(-35126825640157L), Deobfuscator$MHRTUNNELVPN$app.getString(-35212724986077L), R.string.state_user_vpn_permission, ConnectionStatus.LEVEL_WAITING_FOR_USER_INPUT);
                try {
                    startActivityForResult(intentPrepare, 65);
                } catch (ActivityNotFoundException unused) {
                    SkStatus.logError(R.string.no_vpn_support_image);
                }
            } else {
                onActivityResult(65, -1, null);
            }
        } catch (Exception e) {
            Toast.makeText(this, e.toString(), 1).show();
        }
    }

    public final void Z() throws IOException {
        if (this.h0.k()) {
            try {
                StringBuilder sb = new StringBuilder();
                File fileG = AbstractC1362re.G(this, Deobfuscator$MHRTUNNELVPN$app.getString(-39984433651933L), new File(getFilesDir(), Deobfuscator$MHRTUNNELVPN$app.getString(-40027383324893L)));
                this.E0 = fileG;
                if (fileG == null) {
                    throw new IOException(Deobfuscator$MHRTUNNELVPN$app.getString(-40070332997853L));
                }
                Deobfuscator$MHRTUNNELVPN$app.getString(-40139052474589L);
                String str = Deobfuscator$MHRTUNNELVPN$app.getString(-40169117245661L) + this.h0.d();
                C0672eb c0672eb = this.h0;
                c0672eb.getClass();
                String string = c0672eb.a.getString(Deobfuscator$MHRTUNNELVPN$app.getString(-178329625223389L), Deobfuscator$MHRTUNNELVPN$app.getString(-178372574896349L));
                sb.append(this.E0.getCanonicalPath());
                sb.append(Deobfuscator$MHRTUNNELVPN$app.getString(-40190592082141L) + string + Deobfuscator$MHRTUNNELVPN$app.getString(-40220656853213L) + Deobfuscator$MHRTUNNELVPN$app.getString(-40280786395357L) + Deobfuscator$MHRTUNNELVPN$app.getString(-40310851166429L) + str + Deobfuscator$MHRTUNNELVPN$app.getString(-40319441101021L));
                this.D0 = Runtime.getRuntime().exec(sb.toString());
            } catch (IOException unused) {
                SweetToast.error(getApplicationContext(), Deobfuscator$MHRTUNNELVPN$app.getString(-40388160577757L));
            }
        }
    }

    public final void a0() {
        this.d0.removeCallbacks(this.e0);
        Intent intentPrepare = VpnService.prepare(this);
        if (intentPrepare == null) {
            Log.d(Deobfuscator$MHRTUNNELVPN$app.getString(-41066765410525L), Deobfuscator$MHRTUNNELVPN$app.getString(-41126894952669L));
            O();
            return;
        }
        try {
            Log.d(Deobfuscator$MHRTUNNELVPN$app.getString(-40632973713629L), Deobfuscator$MHRTUNNELVPN$app.getString(-40693103255773L));
            startActivityForResult(intentPrepare, 1);
        } catch (ActivityNotFoundException e) {
            Log.e(Deobfuscator$MHRTUNNELVPN$app.getString(-40834837176541L), Deobfuscator$MHRTUNNELVPN$app.getString(-40894966718685L), e);
            p(u(R.string.vpn_permission_dialog_missing_title), u(R.string.vpn_permission_dialog_missing_text), null);
        }
    }

    @Override // defpackage.InterfaceC1087mJ, rased.vpn.app.service.vpn.TunnelVpnManagerPsi.SocksListener, defpackage.InterfaceC1567vN
    public final void addStatus(String str) {
        runOnUiThread(new RunnableC1703y0(14, this, str));
    }

    @Override // rased.vpn.app.activities.a, defpackage.Ax
    public final void b(C1805zx c1805zx) {
        N(c1805zx, false, o(), false);
    }

    public final void b0() {
        C0500bG.q().p().g();
        InjectorService injectorService = this.d;
        if (injectorService != null && InjectorService.s) {
            injectorService.getClass();
            InjectorService.s = false;
            injectorService.j(Deobfuscator$MHRTUNNELVPN$app.getString(-56494287937757L));
            injectorService.m = 0;
            new Thread(new W4(injectorService, 15)).start();
            injectorService.stopForeground(true);
            injectorService.stopSelf();
        }
        c0();
    }

    @Override // rased.vpn.app.activities.a, defpackage.Ax
    public final PendingIntent c(int i) {
        return PendingIntent.getActivity(this, i, getIntent(), Build.VERSION.SDK_INT >= 31 ? 335544320 : 268435456);
    }

    public final void c0() {
        if (this.h0.j().booleanValue()) {
            TunnelManagerHelper.stopPsiphon(this);
        } else if (this.h0.l().booleanValue()) {
            TunnelManagerHelper.stopSocksHttp(this);
        } else if (this.h0.m().booleanValue()) {
            TunnelManagerHelper.stopXRay(this);
        }
        B(true);
        getApplicationContext().deleteFile(Deobfuscator$MHRTUNNELVPN$app.getString(-35217019953373L));
    }

    @Override // rased.vpn.app.activities.a, defpackage.InterfaceC0395Xo
    public final void d() {
        a0();
    }

    public final void d0() {
        if (this.h0.k()) {
            Process process = this.D0;
            if (process != null) {
                process.destroy();
            }
            try {
                File file = this.E0;
                if (file != null) {
                    VpnUtils.killProcess(file);
                }
            } catch (Exception unused) {
            }
            this.D0 = null;
            this.E0 = null;
        }
    }

    @Override // defpackage.InterfaceC1424sn
    public final void e(String str) {
    }

    public final void e0() {
        this.a0.setTextColor(-65536);
        W(getString(R.string.disconnected));
        d0();
        b0();
        w(true);
        CountDownTimer countDownTimer = this.z0;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    @Override // defpackage.InterfaceC1424sn
    public final void f() {
        this.k0.setEnabled(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0091 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0057 A[PHI: r7
      0x0057: PHI (r7v18 mx) = (r7v17 mx), (r7v26 mx), (r7v26 mx) binds: [B:20:0x0038, B:22:0x003e, B:27:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f0(int r13, java.lang.String r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 1001
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rased.vpn.app.activities.OpenVPNClient.f0(int, java.lang.String, boolean):void");
    }

    @Override // androidx.fragment.app.q, defpackage.AbstractActivityC0237Oa, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean z = false;
        Log.d(Deobfuscator$MHRTUNNELVPN$app.getString(-42570003964125L), String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-42630133506269L), Integer.valueOf(i), Integer.valueOf(i2)));
        if (i == 1) {
            if (i2 == -1) {
                O();
                return;
            }
            if (i2 != 0) {
                return;
            }
            EnumC1064lx enumC1064lx = this.y;
            EnumC1064lx enumC1064lx2 = EnumC1064lx.b;
            if (enumC1064lx == enumC1064lx2) {
                finish();
                return;
            } else {
                if (enumC1064lx == EnumC1064lx.c) {
                    this.y = enumC1064lx2;
                    a0();
                    return;
                }
                return;
            }
        }
        if (i != 2) {
            if (i == 3) {
                if (i2 == -1) {
                    String stringExtra = intent.getStringExtra(Deobfuscator$MHRTUNNELVPN$app.getString(-43029565464797L));
                    Log.d(Deobfuscator$MHRTUNNELVPN$app.getString(-43081105072349L), String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-43141234614493L), stringExtra));
                    try {
                        Intent intentCreateInstallIntent = KeyChain.createInstallIntent();
                        intentCreateInstallIntent.putExtra(Deobfuscator$MHRTUNNELVPN$app.getString(-53608069914845L), CN.T(stringExtra));
                        startActivity(intentCreateInstallIntent);
                        return;
                    } catch (IOException unused) {
                        p(null, String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-53638134685917L), stringExtra, getText(R.string.file_read_error)), null);
                        return;
                    }
                }
                return;
            }
            if (i != 65) {
                super.onActivityResult(i, i2, intent);
                return;
            }
            if (this.h0.j().booleanValue()) {
                TunnelManagerHelper.startPsiphon(this);
                return;
            } else if (this.h0.l().booleanValue()) {
                TunnelManagerHelper.startSocksHttp(this);
                return;
            } else {
                TunnelManagerHelper.startXRay(this);
                return;
            }
        }
        if (i2 == -1) {
            String stringExtra2 = intent.getStringExtra(Deobfuscator$MHRTUNNELVPN$app.getString(-42814817099997L));
            Log.d(Deobfuscator$MHRTUNNELVPN$app.getString(-42866356707549L), String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-42926486249693L), stringExtra2));
            try {
                File file = new File(stringExtra2);
                if (file.getPath().endsWith(Deobfuscator$MHRTUNNELVPN$app.getString(-43240018862301L))) {
                    N2 n2 = new N2(12, z);
                    n2.b = new HashMap();
                    n2.c = new HashMap();
                    n2.y(new InputStreamReader(new FileInputStream(stringExtra2)));
                    String name = file.getName();
                    String str = String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-43265788666077L), n2);
                    OpenVPNService openVPNService = this.b;
                    if (openVPNService != null) {
                        openVPNService.a(name, str);
                    }
                }
            } catch (Exception e) {
                SweetToast.error(getApplicationContext(), Deobfuscator$MHRTUNNELVPN$app.getString(-43317328273629L) + e.getMessage());
            }
        }
    }

    @Override // defpackage.AbstractActivityC0237Oa, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public final void onCheckedChanged(RadioGroup radioGroup, int i) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException, UnknownHostException {
        this.d0.removeCallbacks(this.e0);
        this.m = null;
        this.y = EnumC1064lx.a;
        int id = view.getId();
        if (id == R.id.connect) {
            this.o0 = new Random().nextInt(n().length());
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) getSystemService(Deobfuscator$MHRTUNNELVPN$app.getString(-188019071443165L))).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                SweetToast.error(getApplicationContext(), Deobfuscator$MHRTUNNELVPN$app.getString(-34714508779741L));
                return;
            }
            d0();
            b0();
            this.C0 = false;
            X();
            this.F0 = true;
            return;
        }
        if (id == R.id.disconnect) {
            d0();
            e0();
            if (this.h0.i().booleanValue()) {
                if (this.A0.equals(getString(R.string.connected))) {
                    S();
                }
            } else if (this.A0.equals(Deobfuscator$MHRTUNNELVPN$app.getString(-34817587994845L))) {
                this.G0 = true;
                S();
            }
            this.F0 = false;
        }
    }

    @Override // android.app.Activity
    public final boolean onContextItemSelected(MenuItem menuItem) {
        Dx dxB;
        Log.d(Deobfuscator$MHRTUNNELVPN$app.getString(-41947233706205L), Deobfuscator$MHRTUNNELVPN$app.getString(-42007363248349L));
        int itemId = menuItem.getItemId();
        if (itemId == R.string.profile_context_cancel || itemId == R.string.proxy_context_cancel) {
            return true;
        }
        if (itemId == R.string.profile_context_forget_creds) {
            Ex exR = r();
            if (exR == null || (dxB = exR.b(E(menuItem))) == null) {
                return true;
            }
            D2 d2 = this.Q;
            String string = Deobfuscator$MHRTUNNELVPN$app.getString(-42123327365341L);
            String str = dxB.g;
            d2.p(string, str);
            this.Q.p(Deobfuscator$MHRTUNNELVPN$app.getString(-42136212267229L), str);
            if (dxB.e != null) {
                dxB.e = null;
                dxB.n.t.c(str, Deobfuscator$MHRTUNNELVPN$app.getString(-62666155942109L));
            }
            f0(65536, null, o());
            return true;
        }
        if (itemId == R.string.profile_context_menu_change_profile) {
            this.M.performClick();
            return true;
        }
        if (itemId == R.string.profile_context_menu_create_shortcut) {
            String strE = E(menuItem);
            if (strE == null) {
                return true;
            }
            View viewInflate = getLayoutInflater().inflate(R.layout.create_shortcut_dialog, (ViewGroup) null);
            EditText editText = (EditText) viewInflate.findViewById(R.id.shortcut_name);
            editText.setText(strE);
            editText.selectAll();
            DialogInterfaceOnClickListenerC0694ex dialogInterfaceOnClickListenerC0694ex = new DialogInterfaceOnClickListenerC0694ex(this, strE, editText, 0);
            C1122n1 c1122n1 = new C1122n1(this);
            C0963k1 c0963k1 = (C0963k1) c1122n1.c;
            c0963k1.e = c0963k1.a.getText(R.string.create_shortcut_title);
            c0963k1.r = viewInflate;
            c1122n1.f(R.string.create_shortcut_yes, dialogInterfaceOnClickListenerC0694ex);
            c0963k1.j = c0963k1.a.getText(R.string.create_shortcut_cancel);
            c0963k1.k = dialogInterfaceOnClickListenerC0694ex;
            c1122n1.g();
            return true;
        }
        if (itemId == R.string.profile_context_menu_delete) {
            String strE2 = E(menuItem);
            if (strE2 == null) {
                return true;
            }
            DialogInterfaceOnClickListenerC1223ox dialogInterfaceOnClickListenerC1223ox = new DialogInterfaceOnClickListenerC1223ox(this, strE2);
            C1122n1 c1122n12 = new C1122n1(this);
            C0963k1 c0963k12 = (C0963k1) c1122n12.c;
            c0963k12.e = c0963k12.a.getText(R.string.delete_profile_confirm_title);
            c0963k12.g = strE2;
            c1122n12.f(R.string.delete_profile_confirm_yes, dialogInterfaceOnClickListenerC1223ox);
            c0963k12.j = c0963k12.a.getText(R.string.delete_profile_confirm_cancel);
            c0963k12.k = dialogInterfaceOnClickListenerC1223ox;
            c1122n12.g();
            return true;
        }
        if (itemId == R.string.profile_context_menu_rename) {
            String strE3 = E(menuItem);
            if (strE3 == null) {
                return true;
            }
            View viewInflate2 = getLayoutInflater().inflate(R.layout.rename_profile_dialog, (ViewGroup) null);
            EditText editText2 = (EditText) viewInflate2.findViewById(R.id.rename_profile_name);
            editText2.setText(strE3);
            editText2.selectAll();
            DialogInterfaceOnClickListenerC0694ex dialogInterfaceOnClickListenerC0694ex2 = new DialogInterfaceOnClickListenerC0694ex(this, strE3, editText2, 1);
            C1122n1 c1122n13 = new C1122n1(this);
            C0963k1 c0963k13 = (C0963k1) c1122n13.c;
            c0963k13.e = c0963k13.a.getText(R.string.rename_profile_title);
            c0963k13.r = viewInflate2;
            c1122n13.f(R.string.rename_profile_yes, dialogInterfaceOnClickListenerC0694ex2);
            c0963k13.j = c0963k13.a.getText(R.string.rename_profile_cancel);
            c0963k13.k = dialogInterfaceOnClickListenerC0694ex2;
            c1122n13.g();
            return true;
        }
        if (itemId == R.string.proxy_context_change_proxy) {
            this.P.performClick();
            return true;
        }
        if (itemId == R.string.proxy_context_delete) {
            String strE4 = E(menuItem);
            OpenVPNService openVPNService = this.b;
            DialogInterfaceOnClickListenerC0694ex dialogInterfaceOnClickListenerC0694ex3 = new DialogInterfaceOnClickListenerC0694ex(this, openVPNService != null ? openVPNService.v : null, strE4);
            C1122n1 c1122n14 = new C1122n1(this);
            C0963k1 c0963k14 = (C0963k1) c1122n14.c;
            c0963k14.e = c0963k14.a.getText(R.string.proxy_delete_confirm_title);
            c0963k14.g = strE4;
            c1122n14.f(R.string.proxy_delete_confirm_yes, dialogInterfaceOnClickListenerC0694ex3);
            c0963k14.j = c0963k14.a.getText(R.string.proxy_delete_confirm_cancel);
            c0963k14.k = dialogInterfaceOnClickListenerC0694ex3;
            c1122n14.g();
            return true;
        }
        if (itemId != R.string.proxy_context_forget_creds) {
            return false;
        }
        String strE5 = E(menuItem);
        OpenVPNService openVPNService2 = this.b;
        C1257pe c1257pe = openVPNService2 != null ? openVPNService2.v : null;
        if (c1257pe == null) {
            return true;
        }
        Bz bz = c1257pe.b(strE5) ? null : (Bz) ((TreeMap) c1257pe.e).get(strE5);
        if (bz != null) {
            bz.g = "";
            bz.d = "";
            c1257pe.a = true;
        }
        c1257pe.e();
        return true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(104:0|2|(1:4)|5|(1:7)|8|(1:10)|11|(1:13)|14|195|15|(2:16|(2:213|18)(2:19|(1:214)(1:215)))|(1:25)|26|(1:28)|29|(1:31)|32|207|33|(2:34|(2:216|36)(2:37|(1:217)(1:218)))|(1:43)|44|(1:46)|47|(1:49)|50|197|51|(2:52|(2:219|54)(2:55|(1:220)(1:221)))|(1:61)|62|(1:64)|65|(1:67)|68|209|69|(2:70|(2:222|72)(2:73|(1:223)(1:224)))|(1:79)|80|(1:82)|83|(1:85)|86|(1:88)|89|(1:91)|92|(1:94)|95|(1:97)|98|(1:100)|101|(1:103)|104|(1:106)|107|(1:109)|110|(1:112)|113|(1:115)(1:117)|116|118|203|119|(1:121)|124|(2:127|125)|225|128|(2:131|129)|226|132|(3:135|136|133)|227|138|199|139|205|142|145|211|146|149|201|150|153|(13:159|(1:161)|162|191|163|166|(4:168|193|169|172)|173|(1:175)|176|(2:181|(1:183)(1:184))|185|186)(1:157)|158|162|191|163|166|(0)|173|(0)|176|(3:178|181|(0)(0))|185|186) */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0921, code lost:
    
        r14 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00e0, code lost:
    
        r14 = r10.signatures[0].toByteArray();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0178, code lost:
    
        r14 = r10.signatures[0].toByteArray();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0211, code lost:
    
        r14 = r10.signatures[0].toByteArray();
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x02ba, code lost:
    
        r14 = r5.signatures[0].toByteArray();
     */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0931  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x096b  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x09f7  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0a06  */
    @Override // rased.vpn.app.activities.a, androidx.fragment.app.q, defpackage.AbstractActivityC0237Oa, defpackage.AbstractActivityC0221Na, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onCreate(android.os.Bundle r14) throws org.json.JSONException, android.content.pm.PackageManager.NameNotFoundException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 2620
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rased.vpn.app.activities.OpenVPNClient.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        return true;
    }

    @Override // defpackage.AbstractActivityC0432a2, androidx.fragment.app.q, android.app.Activity
    public final void onDestroy() {
        SkStatus.removeStateListener(this);
        this.X.removeCallbacks(this.Y);
        k();
        if (this.d != null) {
            unbindService(this.e);
            this.d = null;
        }
        Log.d(Deobfuscator$MHRTUNNELVPN$app.getString(-31948549841117L), Deobfuscator$MHRTUNNELVPN$app.getString(-32008679383261L));
        super.onDestroy();
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        return true;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) throws JSONException {
        this.d0.removeCallbacks(this.e0);
        int id = adapterView.getId();
        try {
            if (id != R.id.profile) {
                if (id == R.id.proxy) {
                    OpenVPNService openVPNService = this.b;
                    C1257pe c1257pe = openVPNService != null ? openVPNService.v : null;
                    if (c1257pe == null) {
                        return;
                    }
                    ArrayAdapter arrayAdapter = (ArrayAdapter) this.P.getAdapter();
                    c1257pe.f(arrayAdapter != null ? (String) arrayAdapter.getItem(i) : null);
                    c1257pe.e();
                } else if (id == R.id.server) {
                    ArrayAdapter arrayAdapter2 = (ArrayAdapter) this.T.getAdapter();
                    this.K.k((String) this.M.getSelectedItem(), Deobfuscator$MHRTUNNELVPN$app.getString(-41427542663389L), arrayAdapter2 != null ? (String) arrayAdapter2.getItem(i) : null);
                } else {
                    if (id != R.id.network_spin) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject(XC.a(this.y0)).getJSONArray(Deobfuscator$MHRTUNNELVPN$app.getString(-41457607434461L)).getJSONObject(this.t0.getSelectedItemPosition());
                    I(jSONObject.getString(Deobfuscator$MHRTUNNELVPN$app.getString(-41517736976605L)));
                    F();
                    WC wc = this.J0;
                    wc.putString(P0, jSONObject.getString(Deobfuscator$MHRTUNNELVPN$app.getString(-41556391682269L)));
                    wc.apply();
                    C0672eb c0672eb = this.h0;
                    String string = jSONObject.getString(Deobfuscator$MHRTUNNELVPN$app.getString(-41616521224413L));
                    WC wc2 = c0672eb.b;
                    wc2.putString(Deobfuscator$MHRTUNNELVPN$app.getString(-178845021298909L), string);
                    wc2.apply();
                    C0672eb c0672eb2 = this.h0;
                    String string2 = jSONObject.getString(Deobfuscator$MHRTUNNELVPN$app.getString(-41650880962781L));
                    WC wc3 = c0672eb2.b;
                    wc3.putString(Deobfuscator$MHRTUNNELVPN$app.getString(-178986755219677L), string2);
                    wc3.apply();
                    C0672eb c0672eb3 = this.h0;
                    String string3 = jSONObject.getString(Deobfuscator$MHRTUNNELVPN$app.getString(-41689535668445L));
                    WC wc4 = c0672eb3.b;
                    wc4.putString(Deobfuscator$MHRTUNNELVPN$app.getString(-181976052457693L), string3);
                    wc4.apply();
                    C0672eb c0672eb4 = this.h0;
                    int selectedItemPosition = this.t0.getSelectedItemPosition();
                    WC wc5 = c0672eb4.b;
                    wc5.putInt(Deobfuscator$MHRTUNNELVPN$app.getString(-179446316720349L), selectedItemPosition);
                    wc5.apply();
                }
                l(true);
                return;
            }
            f0(327680, null, o());
            String str = (String) this.n0.get(i);
            WC wc6 = this.J0;
            wc6.putString(O0, str);
            wc6.apply();
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.AbstractActivityC0237Oa, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Log.d(Deobfuscator$MHRTUNNELVPN$app.getString(-30569865339101L), String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-30629994881245L), intent.toString()));
        setIntent(intent);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.menu_update) {
            this.j0 = true;
            SweetToast.info(getApplicationContext(), Deobfuscator$MHRTUNNELVPN$app.getString(-30870513049821L));
            z();
            return true;
        }
        if (itemId != R.id.menu_clear_data) {
            return super.onOptionsItemSelected(menuItem);
        }
        C1122n1 c1122n1 = new C1122n1(this, R.style.MyDialogTheme);
        String string = Deobfuscator$MHRTUNNELVPN$app.getString(-34860537667805L);
        C0963k1 c0963k1 = (C0963k1) c1122n1.c;
        c0963k1.e = string;
        c0963k1.g = Deobfuscator$MHRTUNNELVPN$app.getString(-34907782308061L);
        String string2 = Deobfuscator$MHRTUNNELVPN$app.getString(-35083875967197L);
        Vw vw = new Vw(this, 3);
        c0963k1.h = string2;
        c0963k1.i = vw;
        c0963k1.j = Deobfuscator$MHRTUNNELVPN$app.getString(-35096760869085L);
        c0963k1.k = null;
        c1122n1.g();
        return true;
    }

    @Override // androidx.fragment.app.q, defpackage.AbstractActivityC0237Oa, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (iArr.length != 0) {
            int i2 = 0;
            if (i == 2 || i == 3) {
                while (i2 < iArr.length) {
                    if (strArr[i2].equals(Deobfuscator$MHRTUNNELVPN$app.getString(-34186227802333L)) && iArr[i2] == 0) {
                        if (i == 2) {
                            s(2, R.string.select_profile);
                        } else if (i == 3) {
                            s(3, R.string.select_pkcs12);
                        }
                    }
                    i2++;
                }
                return;
            }
            if (i != 99) {
                if (i != 530) {
                    return;
                }
                SweetToast.error(getApplicationContext(), Deobfuscator$MHRTUNNELVPN$app.getString(-33855515320541L));
                return;
            }
            if (iArr.length > 0) {
                int length = iArr.length;
                while (i2 < length) {
                    if (iArr[i2] == 0) {
                        C1759z3 c1759z3 = new C1759z3(8);
                        c1759z3.b = new File("/mnt");
                        c1759z3.c = new File("/mnt");
                        c1759z3.d = new File("/mnt");
                        c1759z3.b = Environment.getExternalStorageDirectory();
                        DialogC0054Cj dialogC0054Cj = new DialogC0054Cj(this);
                        dialogC0054Cj.r = null;
                        dialogC0054Cj.s = null;
                        dialogC0054Cj.t = null;
                        dialogC0054Cj.a = this;
                        dialogC0054Cj.f = c1759z3;
                        dialogC0054Cj.o = new C0357Vi(c1759z3);
                        dialogC0054Cj.n = new ArrayList();
                        dialogC0054Cj.setTitle(Deobfuscator$MHRTUNNELVPN$app.getString(-29990044754141L));
                        dialogC0054Cj.m = new Ww(this);
                        String string = Deobfuscator$MHRTUNNELVPN$app.getString(-30071649132765L);
                        if (string != null) {
                            dialogC0054Cj.s = string;
                        } else {
                            dialogC0054Cj.s = null;
                        }
                        String string2 = Deobfuscator$MHRTUNNELVPN$app.getString(-30101713903837L);
                        if (string2 != null) {
                            dialogC0054Cj.t = string2;
                        } else {
                            dialogC0054Cj.t = null;
                        }
                        dialogC0054Cj.show();
                    } else {
                        SweetToast.error(getApplicationContext(), Deobfuscator$MHRTUNNELVPN$app.getString(-33967184470237L));
                    }
                    i2++;
                }
            }
        }
    }

    @Override // androidx.fragment.app.q, android.app.Activity
    public final void onResume() {
        J();
        L();
        SkStatus.addStateListener(this);
        C1140nJ.w = this;
        C1620wN.q = this;
        TunnelVpnManagerPsi.setSocksListener(this);
        SocksDNSService.s = this;
        PsiphonDNSService.r = this;
        XRayDNSService.s = this;
        this.j0 = false;
        z();
        super.onResume();
    }

    @Override // defpackage.AbstractActivityC0432a2, androidx.fragment.app.q, android.app.Activity
    public final void onStart() {
        super.onStart();
        Log.d(Deobfuscator$MHRTUNNELVPN$app.getString(-31832585724125L), Deobfuscator$MHRTUNNELVPN$app.getString(-31892715266269L));
        this.U |= 2;
        if (this.y == EnumC1064lx.b) {
            this.y = EnumC1064lx.c;
        }
        boolean zO = o();
        if (zO) {
            this.X.removeCallbacks(this.Y);
            this.X.postDelayed(this.Y, 1000L);
        }
        if (K(zO)) {
            f0(65536, null, zO);
        }
    }

    @Override // defpackage.AbstractActivityC0432a2, androidx.fragment.app.q, android.app.Activity
    public final void onStop() {
        Log.d(Deobfuscator$MHRTUNNELVPN$app.getString(-31660787032285L), Deobfuscator$MHRTUNNELVPN$app.getString(-31720916574429L));
        this.X.removeCallbacks(this.Y);
        super.onStop();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (view.getId() != R.id.conn_details_boxed || motionEvent.getAction() != 0) {
            return false;
        }
        this.K.i(Deobfuscator$MHRTUNNELVPN$app.getString(-41371708088541L), !this.K.d(Deobfuscator$MHRTUNNELVPN$app.getString(-41315873513693L)));
        R();
        return true;
    }

    @Override // rased.vpn.app.activities.a
    public final void q() {
        C1805zx c1805zx;
        C1805zx c1805zx2;
        Log.d(Deobfuscator$MHRTUNNELVPN$app.getString(-30745958998237L), Deobfuscator$MHRTUNNELVPN$app.getString(-30806088540381L));
        this.U |= 1;
        K(o());
        boolean zO = o();
        OpenVPNService openVPNService = this.b;
        C1805zx c1805zx3 = null;
        C1805zx c1805zx4 = (openVPNService == null || (c1805zx2 = openVPNService.f) == null || (c1805zx2.a != 0 && SystemClock.elapsedRealtime() > c1805zx2.a)) ? null : openVPNService.f;
        boolean z = false;
        if (c1805zx4 == null) {
            Ex exR = r();
            if ((exR != null ? exR.size() : 0) > 0) {
                c1805zx4 = new C1805zx();
                c1805zx4.b = 2;
                c1805zx4.i = R.string.disconnected;
                c1805zx4.c = 2131230899;
                c1805zx4.e = Deobfuscator$MHRTUNNELVPN$app.getString(-61523694641373L);
                c1805zx4.d = Deobfuscator$MHRTUNNELVPN$app.getString(-61579529216221L);
                N(c1805zx4, true, zO, true);
            } else {
                this.a0.setVisibility(8);
                f0(65536, null, zO);
                this.N.setVisibility(8);
            }
        } else {
            N(c1805zx4, true, zO, true);
        }
        OpenVPNService openVPNService2 = this.b;
        if (openVPNService2 != null && (c1805zx = openVPNService2.m) != null) {
            if (c1805zx.a != 0 && SystemClock.elapsedRealtime() > c1805zx.a) {
                z = true;
            }
            if (!z) {
                c1805zx3 = openVPNService2.m;
            }
        }
        if (c1805zx3 != null) {
            N(c1805zx3, true, zO, true);
        }
    }

    @Override // defpackage.InterfaceC1087mJ, rased.vpn.app.service.vpn.TunnelVpnManagerPsi.SocksListener, defpackage.InterfaceC1567vN
    public final void startSocksOpenVPN() {
        runOnUiThread(new RunnableC0196Lh(1));
    }

    @Override // defpackage.InterfaceC1087mJ, rased.vpn.app.service.vpn.TunnelVpnManagerPsi.SocksListener, defpackage.InterfaceC1567vN
    public final void stopSocksOpenVPN() {
        runOnUiThread(new Zw(this, 3));
    }

    @Override // rased.vpn.app.service.vpn.logger.SkStatus.StateListener
    public final void updateState(String str, String str2, int i, ConnectionStatus connectionStatus, Intent intent) {
        runOnUiThread(new Zw(this, 5));
    }

    @Override // rased.vpn.app.activities.a
    public final void v(String str) {
        super.v(str);
    }

    public final void y() {
        C1122n1 c1122n1 = new C1122n1(this, R.style.MyDialogTheme);
        String string = Deobfuscator$MHRTUNNELVPN$app.getString(-46830611521757L);
        C0963k1 c0963k1 = (C0963k1) c1122n1.c;
        c0963k1.e = string;
        c0963k1.g = Deobfuscator$MHRTUNNELVPN$app.getString(-46890741063901L);
        c0963k1.n = false;
        String string2 = Deobfuscator$MHRTUNNELVPN$app.getString(-47195683741917L);
        Vw vw = new Vw(this, 4);
        c0963k1.h = string2;
        c0963k1.i = vw;
        c1122n1.g();
    }

    public final void z() {
        C1084mG c1084mG = new C1084mG(Deobfuscator$MHRTUNNELVPN$app.getString(-29616382599389L), new C0587cx(this), new C0640dx(this));
        C1661xB c1661xBQ = AbstractC0610dJ.Q(this);
        c1084mG.m = c1661xBQ;
        synchronized (c1661xBQ.c) {
            c1661xBQ.c.add(c1084mG);
        }
        c1084mG.f = Integer.valueOf(c1661xBQ.a.incrementAndGet());
        c1084mG.a("add-to-queue");
        if (!c1084mG.n) {
            c1661xBQ.e.add(c1084mG);
            return;
        }
        synchronized (c1661xBQ.b) {
            try {
                String strD = c1084mG.d();
                if (c1661xBQ.b.containsKey(strD)) {
                    Queue linkedList = (Queue) c1661xBQ.b.get(strD);
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                    }
                    linkedList.add(c1084mG);
                    c1661xBQ.b.put(strD, linkedList);
                    if (AbstractC1777zL.a) {
                        AbstractC1777zL.d("Request for cacheKey=%s is in flight, putting on hold.", strD);
                    }
                } else {
                    c1661xBQ.b.put(strD, null);
                    c1661xBQ.d.add(c1084mG);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}