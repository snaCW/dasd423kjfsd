package rased.vpn.app.service;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.util.Log;
import defpackage.AbstractC1306qa;
import defpackage.AbstractC1362re;
import defpackage.AbstractC1400sF;
import defpackage.BinderC0411Yo;
import defpackage.C0379Wo;
import defpackage.C0672eb;
import defpackage.C0921jC;
import defpackage.C0974kC;
import defpackage.Ez;
import defpackage.I6;
import defpackage.InterfaceC0395Xo;
import defpackage.InterfaceC0557cK;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import org.lsposed.lsparanoid.Deobfuscator$MHRTUNNELVPN$app;

/* loaded from: classes2.dex */
public class InjectorService extends Service implements Runnable, Handler.Callback {
    public static boolean s;
    public Thread a;
    public Handler b;
    public C0672eb c;
    public ServerSocket d;
    public Socket e;
    public Socket f;
    public int m = 0;
    public InterfaceC0395Xo n;
    public HttpsURLConnection o;
    public I6 p;
    public SSLSocket q;
    public int r;

    static {
        Deobfuscator$MHRTUNNELVPN$app.getString(-61029773402333L);
        s = false;
    }

    public static String a(String str, String str2, String str3) {
        while (str.contains(str2)) {
            Matcher matcher = Pattern.compile(Deobfuscator$MHRTUNNELVPN$app.getString(-60136420204765L)).matcher(str);
            if (matcher.find()) {
                int iIntValue = Integer.valueOf(matcher.group(1)).intValue();
                String string = Deobfuscator$MHRTUNNELVPN$app.getString(-60222319550685L);
                for (int i = 0; i < iIntValue; i++) {
                    string = ((Object) string) + str3;
                }
                StringBuilder sbO = AbstractC1400sF.o(str2);
                sbO.append(String.valueOf(iIntValue));
                sbO.append(Deobfuscator$MHRTUNNELVPN$app.getString(-60226614517981L));
                str = str.replace(sbO.toString(), string);
            }
        }
        return str;
    }

    public static boolean c(String str, OutputStream outputStream) throws InterruptedException, IOException {
        if (!str.contains(Deobfuscator$MHRTUNNELVPN$app.getString(-59075563282653L))) {
            return true;
        }
        for (String str2 : str.split(Pattern.quote(Deobfuscator$MHRTUNNELVPN$app.getString(-59109923021021L)))) {
            if (c(str2, outputStream)) {
                outputStream.write(str2.getBytes());
                outputStream.flush();
                Thread.sleep(1000L);
            }
        }
        return false;
    }

    public static String h(String str) {
        if (str.contains(Deobfuscator$MHRTUNNELVPN$app.getString(-59887312101597L))) {
            str = a(str, Deobfuscator$MHRTUNNELVPN$app.getString(-59908786938077L), Deobfuscator$MHRTUNNELVPN$app.getString(-59930261774557L));
        }
        if (str.contains(Deobfuscator$MHRTUNNELVPN$app.getString(-59938851709149L))) {
            str = a(str, Deobfuscator$MHRTUNNELVPN$app.getString(-59960326545629L), Deobfuscator$MHRTUNNELVPN$app.getString(-59981801382109L));
        }
        if (str.contains(Deobfuscator$MHRTUNNELVPN$app.getString(-59990391316701L))) {
            str = a(str, Deobfuscator$MHRTUNNELVPN$app.getString(-60020456087773L), Deobfuscator$MHRTUNNELVPN$app.getString(-60050520858845L));
        }
        return str.contains(Deobfuscator$MHRTUNNELVPN$app.getString(-60063405760733L)) ? a(str, Deobfuscator$MHRTUNNELVPN$app.getString(-60093470531805L), Deobfuscator$MHRTUNNELVPN$app.getString(-60123535302877L)) : str;
    }

    public final void b(String str, Socket socket) throws InterruptedException, IOException {
        int i = 0;
        OutputStream outputStream = socket.getOutputStream();
        if (str.contains(Deobfuscator$MHRTUNNELVPN$app.getString(-58276699365597L))) {
            Random random = new Random();
            String[] strArrSplit = str.split(Pattern.quote(Deobfuscator$MHRTUNNELVPN$app.getString(-58315354071261L)));
            str = strArrSplit[random.nextInt(strArrSplit.length)];
        }
        if (str.contains(Deobfuscator$MHRTUNNELVPN$app.getString(-58354008776925L))) {
            String[] strArrSplit2 = str.split(Pattern.quote(Deobfuscator$MHRTUNNELVPN$app.getString(-58392663482589L)));
            int i2 = this.m;
            String str2 = strArrSplit2[i2];
            int i3 = i2 + 1;
            this.m = i3;
            if (i3 > strArrSplit2.length - 1) {
                this.m = 0;
            }
            str = str2;
        }
        j(String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-58465677926621L), C0672eb.h(str.replace(Deobfuscator$MHRTUNNELVPN$app.getString(-58431318188253L), Deobfuscator$MHRTUNNELVPN$app.getString(-58444203090141L)))));
        j(Deobfuscator$MHRTUNNELVPN$app.getString(-58517217534173L));
        if (str.contains(Deobfuscator$MHRTUNNELVPN$app.getString(-58560167207133L))) {
            String[] strArrSplit3 = str.split(Pattern.quote(Deobfuscator$MHRTUNNELVPN$app.getString(-58620296749277L)));
            int length = strArrSplit3.length;
            while (i < length) {
                String str3 = strArrSplit3[i];
                if (c(str3, outputStream)) {
                    outputStream.write(str3.getBytes());
                    outputStream.flush();
                    Thread.sleep(1500L);
                }
                i++;
            }
            return;
        }
        if (str.contains(Deobfuscator$MHRTUNNELVPN$app.getString(-58680426291421L))) {
            String[] strArrSplit4 = str.split(Pattern.quote(Deobfuscator$MHRTUNNELVPN$app.getString(-58749145768157L)));
            int length2 = strArrSplit4.length;
            while (i < length2) {
                String str4 = strArrSplit4[i];
                if (c(str4, outputStream)) {
                    outputStream.write(str4.getBytes());
                    outputStream.flush();
                    Thread.sleep(0L);
                }
                i++;
            }
            return;
        }
        if (str.contains(Deobfuscator$MHRTUNNELVPN$app.getString(-58817865244893L))) {
            String[] strArrSplit5 = str.split(Pattern.quote(Deobfuscator$MHRTUNNELVPN$app.getString(-58886584721629L)));
            int length3 = strArrSplit5.length;
            while (i < length3) {
                String str5 = strArrSplit5[i];
                if (c(str5, outputStream)) {
                    outputStream.write(str5.getBytes());
                    outputStream.flush();
                    Thread.sleep(0L);
                }
                i++;
            }
            return;
        }
        if (!str.contains(Deobfuscator$MHRTUNNELVPN$app.getString(-58955304198365L))) {
            if (c(str, outputStream)) {
                outputStream.write(str.getBytes());
                outputStream.flush();
                return;
            }
            return;
        }
        String[] strArrSplit6 = str.split(Pattern.quote(Deobfuscator$MHRTUNNELVPN$app.getString(-59015433740509L)));
        int length4 = strArrSplit6.length;
        while (i < length4) {
            String str6 = strArrSplit6[i];
            if (c(str6, outputStream)) {
                outputStream.write(str6.getBytes());
                outputStream.flush();
                Thread.sleep(1500L);
            }
            i++;
        }
    }

    public final String d(String str) {
        if (str != null) {
            try {
                if (!str.equals(Deobfuscator$MHRTUNNELVPN$app.getString(-59144282759389L))) {
                    String str2 = str.split(Deobfuscator$MHRTUNNELVPN$app.getString(-59148577726685L))[0];
                    String[] strArrSplit = str2.split(Deobfuscator$MHRTUNNELVPN$app.getString(-59161462628573L));
                    String[] strArrSplit2 = strArrSplit[1].split(Deobfuscator$MHRTUNNELVPN$app.getString(-59170052563165L));
                    String str3 = strArrSplit2[0];
                    String str4 = strArrSplit2[1];
                    C0672eb c0672eb = this.c;
                    c0672eb.getClass();
                    return h(c0672eb.a.getString(Deobfuscator$MHRTUNNELVPN$app.getString(-180133511487709L), Deobfuscator$MHRTUNNELVPN$app.getString(-180189346062557L)).replace(Deobfuscator$MHRTUNNELVPN$app.getString(-59178642497757L), this.c.d()).replace(Deobfuscator$MHRTUNNELVPN$app.getString(-59200117334237L), str).replace(Deobfuscator$MHRTUNNELVPN$app.getString(-59247361974493L), str2).replace(Deobfuscator$MHRTUNNELVPN$app.getString(-59273131778269L), strArrSplit[0]).replace(Deobfuscator$MHRTUNNELVPN$app.getString(-59311786483933L), strArrSplit[1]).replace(Deobfuscator$MHRTUNNELVPN$app.getString(-59363326091485L), str3).replace(Deobfuscator$MHRTUNNELVPN$app.getString(-59393390862557L), str4).replace(Deobfuscator$MHRTUNNELVPN$app.getString(-59423455633629L), strArrSplit[2]).replace(Deobfuscator$MHRTUNNELVPN$app.getString(-59470700273885L), Deobfuscator$MHRTUNNELVPN$app.getString(-59492175110365L)).replace(Deobfuscator$MHRTUNNELVPN$app.getString(-59500765044957L), Deobfuscator$MHRTUNNELVPN$app.getString(-59522239881437L)).replace(Deobfuscator$MHRTUNNELVPN$app.getString(-59530829816029L), Deobfuscator$MHRTUNNELVPN$app.getString(-59560894587101L)).replace(Deobfuscator$MHRTUNNELVPN$app.getString(-59573779488989L), Deobfuscator$MHRTUNNELVPN$app.getString(-59603844260061L)).replace(Deobfuscator$MHRTUNNELVPN$app.getString(-59616729161949L), Deobfuscator$MHRTUNNELVPN$app.getString(-59629614063837L)).replace(Deobfuscator$MHRTUNNELVPN$app.getString(-59638203998429L), Deobfuscator$MHRTUNNELVPN$app.getString(-59651088900317L)));
                }
            } catch (Exception e) {
                k(Deobfuscator$MHRTUNNELVPN$app.getString(-59659678834909L), e.toString());
            }
        }
        k(Deobfuscator$MHRTUNNELVPN$app.getString(-59719808377053L), Deobfuscator$MHRTUNNELVPN$app.getString(-59779937919197L));
        return null;
    }

    public final void e() throws NoSuchAlgorithmException, IOException, KeyManagementException {
        String strD = this.c.f().equals(Deobfuscator$MHRTUNNELVPN$app.getString(-58143555379421L)) ? this.c.d() : this.c.f();
        C0974kC c0974kC = new C0974kC();
        c0974kC.b = this;
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        c0974kC.a = sSLContext;
        sSLContext.init(null, new TrustManager[]{new C0921jC()}, new SecureRandom());
        URL url = new URL(Deobfuscator$MHRTUNNELVPN$app.getString(-58165030215901L) + strD);
        String host = url.getHost();
        if (url.getPort() > 0) {
            StringBuilder sbO = AbstractC1400sF.o(host);
            sbO.append(Deobfuscator$MHRTUNNELVPN$app.getString(-58203684921565L));
            sbO.append(url.getPort());
            host = sbO.toString();
        }
        if (!url.getPath().equals(Deobfuscator$MHRTUNNELVPN$app.getString(-58212274856157L))) {
            StringBuilder sbO2 = AbstractC1400sF.o(host);
            sbO2.append(url.getPath());
            host = sbO2.toString();
        }
        j(Deobfuscator$MHRTUNNELVPN$app.getString(-58220864790749L) + C0672eb.h(host));
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection(new Proxy(Proxy.Type.HTTP, this.p.a.getLocalSocketAddress()));
        this.o = httpsURLConnection;
        httpsURLConnection.setHostnameVerifier(new C0379Wo());
        this.o.setSSLSocketFactory(c0974kC);
        this.o.connect();
    }

    public final void f(int i, String str) throws IOException {
        Socket socket = new Socket();
        this.f = socket;
        int i2 = this.r;
        if (i2 == 3 || i2 == 5) {
            socket.bind(new InetSocketAddress(0));
        }
        this.f.connect(new InetSocketAddress(str, i));
        i(this.f);
    }

    public final boolean g() throws IOException, NumberFormatException {
        String strD;
        Socket socket;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.e.getInputStream()));
            StringBuffer stringBuffer = new StringBuffer();
            String line = bufferedReader.readLine();
            if (line != null && line.length() > 0) {
                stringBuffer.append(line);
                stringBuffer.append(Deobfuscator$MHRTUNNELVPN$app.getString(-56631726891229L));
                if (stringBuffer.toString().equals(Deobfuscator$MHRTUNNELVPN$app.getString(-56644611793117L))) {
                    k(Deobfuscator$MHRTUNNELVPN$app.getString(-56648906760413L), Deobfuscator$MHRTUNNELVPN$app.getString(-56700446367965L));
                    return false;
                }
                String string = Deobfuscator$MHRTUNNELVPN$app.getString(-56885129961693L);
                C0672eb c0672eb = this.c;
                c0672eb.getClass();
                k(string, c0672eb.a.getString(Deobfuscator$MHRTUNNELVPN$app.getString(-178750532018397L), Deobfuscator$MHRTUNNELVPN$app.getString(-178840726331613L)));
                String string2 = Deobfuscator$MHRTUNNELVPN$app.getString(-56953849438429L);
                C0672eb c0672eb2 = this.c;
                c0672eb2.getClass();
                k(string2, c0672eb2.a.getString(Deobfuscator$MHRTUNNELVPN$app.getString(-178561553457373L), Deobfuscator$MHRTUNNELVPN$app.getString(-178656042737885L)));
                j(String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-57580914663645L), new String[]{Deobfuscator$MHRTUNNELVPN$app.getString(-57026863882461L), Deobfuscator$MHRTUNNELVPN$app.getString(-57095583359197L), Deobfuscator$MHRTUNNELVPN$app.getString(-57207252508893L), Deobfuscator$MHRTUNNELVPN$app.getString(-57263087083741L), Deobfuscator$MHRTUNNELVPN$app.getString(-57310331723997L), Deobfuscator$MHRTUNNELVPN$app.getString(-57439180742877L), Deobfuscator$MHRTUNNELVPN$app.getString(-57512195186909L)}[this.r]));
                int i = this.r;
                if (i == 2) {
                    strD = d(stringBuffer.toString());
                    if (strD == null) {
                        return false;
                    }
                    String strC = this.c.c();
                    C0672eb c0672eb3 = this.c;
                    c0672eb3.getClass();
                    int i2 = Integer.parseInt(c0672eb3.a.getString(Deobfuscator$MHRTUNNELVPN$app.getString(-180245180637405L), Deobfuscator$MHRTUNNELVPN$app.getString(-180292425277661L)));
                    String str = strC + Deobfuscator$MHRTUNNELVPN$app.getString(-57688288846045L) + i2;
                    k(Deobfuscator$MHRTUNNELVPN$app.getString(-57696878780637L), Deobfuscator$MHRTUNNELVPN$app.getString(-57761303290077L) + str);
                    f(i2, strC);
                    if (!strD.equals(Deobfuscator$MHRTUNNELVPN$app.getString(-57825727799517L))) {
                        socket = this.f;
                        b(strD, socket);
                    }
                } else if (i == 3) {
                    String strD2 = this.c.d();
                    C0672eb c0672eb4 = this.c;
                    c0672eb4.getClass();
                    f(Integer.parseInt(c0672eb4.a.getString(Deobfuscator$MHRTUNNELVPN$app.getString(-179768439267549L), Deobfuscator$MHRTUNNELVPN$app.getString(-179807093973213L))), strD2);
                    e();
                    OutputStream outputStream = this.e.getOutputStream();
                    outputStream.write(Deobfuscator$MHRTUNNELVPN$app.getString(-60681881051357L).getBytes());
                    outputStream.flush();
                } else if (i == 5) {
                    strD = d(stringBuffer.toString());
                    if (strD == null) {
                        return false;
                    }
                    String str2 = stringBuffer.toString().split(Deobfuscator$MHRTUNNELVPN$app.getString(-57830022766813L))[0].split(Deobfuscator$MHRTUNNELVPN$app.getString(-57842907668701L))[1];
                    j(Deobfuscator$MHRTUNNELVPN$app.getString(-57868677472477L) + C0672eb.h(str2.split(Deobfuscator$MHRTUNNELVPN$app.getString(-57851497603293L))[0]) + Deobfuscator$MHRTUNNELVPN$app.getString(-57933101981917L) + C0672eb.h(String.valueOf(Integer.parseInt(str2.split(Deobfuscator$MHRTUNNELVPN$app.getString(-57860087537885L))[1]))));
                    String strC2 = this.c.c();
                    C0672eb c0672eb5 = this.c;
                    c0672eb5.getClass();
                    int i3 = Integer.parseInt(c0672eb5.a.getString(Deobfuscator$MHRTUNNELVPN$app.getString(-180245180637405L), Deobfuscator$MHRTUNNELVPN$app.getString(-180292425277661L)));
                    String str3 = strC2 + Deobfuscator$MHRTUNNELVPN$app.getString(-57941691916509L) + i3;
                    k(Deobfuscator$MHRTUNNELVPN$app.getString(-57950281851101L), Deobfuscator$MHRTUNNELVPN$app.getString(-58014706360541L) + C0672eb.h(str3));
                    f(i3, strC2);
                    e();
                    if (!strD.equals(Deobfuscator$MHRTUNNELVPN$app.getString(-58079130869981L))) {
                        socket = this.q;
                        b(strD, socket);
                    }
                }
                return this.q != null ? !this.e.isClosed() && this.f.isConnected() && this.q.isConnected() : !this.e.isClosed() && this.f.isConnected();
            }
        } catch (Exception e) {
            k(Deobfuscator$MHRTUNNELVPN$app.getString(-58083425837277L), e.toString());
        }
        return false;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            String str = (String) message.obj;
            OpenVPNService openVPNService = AbstractC1306qa.H;
            if (openVPNService != null) {
                openVPNService.l(str);
            }
            Log.i(Deobfuscator$MHRTUNNELVPN$app.getString(-60991118696669L), str);
        } else if (i == 2) {
            this.n.d();
        }
        return true;
    }

    public final void i(Socket socket) {
        InterfaceC0557cK interfaceC0557cK = AbstractC1306qa.G;
        if (interfaceC0557cK != null ? ((OpenVPNService) interfaceC0557cK).protect(socket) : false) {
            j(Deobfuscator$MHRTUNNELVPN$app.getString(-60853679743197L));
        }
    }

    public final void j(String str) {
        Handler handler = this.b;
        if (handler == null) {
            return;
        }
        handler.sendMessage(handler.obtainMessage(1, str));
    }

    public final void k(String str, String str2) {
        j(String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-60930989154525L), str, str2));
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return new BinderC0411Yo(this);
    }

    @Override // android.app.Service
    public final void onCreate() {
        this.b = new Handler(this);
        AbstractC1362re.i(getApplicationContext());
        super.onCreate();
    }

    @Override // android.app.Service
    public final void onStart(Intent intent, int i) {
        if (intent == null) {
            return;
        }
        if (intent.getAction().equals(Deobfuscator$MHRTUNNELVPN$app.getString(-56275244605661L))) {
            this.a = new Thread(this, Deobfuscator$MHRTUNNELVPN$app.getString(-56301014409437L));
            C0672eb c0672ebA = C0672eb.a(this);
            this.c = c0672ebA;
            this.r = c0672ebA.g();
            j(Deobfuscator$MHRTUNNELVPN$app.getString(-56365438918877L));
            s = true;
            Thread thread = this.a;
            if (thread != null) {
                thread.interrupt();
            }
            this.a.start();
        }
        super.onStart(intent, i);
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        Ez ez;
        try {
            j(String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-60235204452573L), Integer.toString(7878)));
            j(Deobfuscator$MHRTUNNELVPN$app.getString(-60351168569565L));
            this.d = new ServerSocket(7878);
            int i = this.r;
            if (i == 3 || i == 5) {
                I6 i6 = this.p;
                if (i6 != null) {
                    ServerSocket serverSocket = i6.a;
                    if (serverSocket != null) {
                        serverSocket.close();
                    }
                    Socket socket = i6.b;
                    if (socket != null) {
                        socket.close();
                    }
                    i6.c = false;
                    i6.interrupt();
                }
                I6 i62 = new I6();
                i62.c = true;
                this.p = i62;
                i62.start();
            }
            this.b.sendEmptyMessage(2);
            while (s) {
                Socket socketAccept = this.d.accept();
                this.e = socketAccept;
                if (socketAccept != null && !socketAccept.isClosed() && g()) {
                    this.e.setKeepAlive(true);
                    SSLSocket sSLSocket = this.q;
                    if (sSLSocket == null || !sSLSocket.isConnected()) {
                        Socket socket2 = this.f;
                        if (socket2 != null && socket2.isConnected()) {
                            this.f.setKeepAlive(true);
                            i(this.f);
                            Socket socket3 = this.e;
                            Socket socket4 = this.f;
                            String string = Deobfuscator$MHRTUNNELVPN$app.getString(-60548737065181L);
                            String string2 = Deobfuscator$MHRTUNNELVPN$app.getString(-60574506868957L);
                            new Ez(socket3, socket4, true, string, string2).start();
                            ez = new Ez(socket4, socket3, false, string, string2);
                        }
                    } else {
                        this.q.setKeepAlive(true);
                        this.f.setKeepAlive(true);
                        i(this.q);
                        Socket socket5 = this.e;
                        SSLSocket sSLSocket2 = this.q;
                        String string3 = Deobfuscator$MHRTUNNELVPN$app.getString(-60497197457629L);
                        String string4 = Deobfuscator$MHRTUNNELVPN$app.getString(-60522967261405L);
                        new Ez(socket5, sSLSocket2, true, string3, string4).start();
                        ez = new Ez(sSLSocket2, socket5, false, string3, string4);
                    }
                    ez.start();
                }
            }
        } catch (Exception e) {
            j(String.format(Deobfuscator$MHRTUNNELVPN$app.getString(-60961053925597L), Deobfuscator$MHRTUNNELVPN$app.getString(-60600276672733L), e.getMessage()));
        }
    }
}