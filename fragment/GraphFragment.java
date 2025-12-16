package rased.vpn.app.fragment;

import android.app.Fragment;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.github.mikephil.charting.charts.LineChart;
import com.mxtunnel.pro.R;
import defpackage.AbstractC0450aK;
import defpackage.AbstractC0867i9;
import defpackage.C0446aG;
import defpackage.C0451aL;
import defpackage.C0474ar;
import defpackage.C0500bG;
import defpackage.C1250pN;
import defpackage.C1481tr;
import defpackage.C1525ui;
import defpackage.C1673xN;
import defpackage.C1693xr;
import defpackage.C1799zr;
import defpackage.W4;
import defpackage.ZF;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class GraphFragment extends Fragment {
    public LineChart a;
    public boolean b = false;
    public C0446aG c;
    public ArrayList d;
    public ArrayList e;
    public ArrayList f;
    public ArrayList m;

    public final void a() {
        ArrayList arrayList;
        float f;
        AbstractC0867i9 abstractC0867i9 = (C1693xr) this.a.getData();
        toString();
        if (abstractC0867i9 != null) {
            C0446aG c0446aG = this.c;
            synchronized (c0446aG) {
                c0446aG.d();
                ArrayList arrayList2 = c0446aG.e;
                arrayList = new ArrayList();
                for (int i = 0; i < arrayList2.size(); i++) {
                    arrayList.add(Long.valueOf(((ZF) arrayList2.get(i)).b));
                }
            }
            this.f = arrayList;
            this.m = this.c.c();
            this.d = new ArrayList();
            this.e = new ArrayList();
            float f2 = 0.0f;
            for (int i2 = 0; i2 < this.f.size(); i2++) {
                float fLongValue = ((Long) this.f.get(i2)).longValue() / 1024.0f;
                float fLongValue2 = ((Long) this.m.get(i2)).longValue() / 1024.0f;
                float f3 = i2;
                this.d.add(new C1525ui(f3, fLongValue));
                this.e.add(new C1525ui(f3, fLongValue2));
                if (f2 < fLongValue) {
                    f2 = fLongValue;
                }
                if (f2 < fLongValue2) {
                    f2 = fLongValue2;
                }
            }
            float f4 = 256.0f;
            if (f2 > 224.0f) {
                if (f2 > 256.0f) {
                    if (f2 <= 896.0f) {
                        f4 = 1024.0f;
                    } else {
                        f4 = 2048.0f;
                        f = (f2 >= 1024.0f && f2 >= 1792.0f) ? f2 < 3584.0f ? 4096.0f : f2 < 7168.0f ? 8192.0f : f2 < 14336.0f ? 16384.0f : 32768.0f : 512.0f;
                    }
                }
                f4 = f;
            }
            C1799zr c1799zr = new C1799zr("Download", this.e);
            c1799zr.z = 3;
            c1799zr.E = 0.2f;
            c1799zr.y = true;
            c1799zr.j = false;
            c1799zr.v = Color.parseColor("#FF0000");
            c1799zr.w = 5000;
            c1799zr.h(0.5f);
            c1799zr.f(0.5f);
            c1799zr.j = false;
            c1799zr.g(Color.parseColor("#0000FF"));
            c1799zr.e();
            c1799zr.B = 0;
            c1799zr.H = false;
            C1799zr c1799zr2 = new C1799zr("Upload", this.d);
            c1799zr2.z = 3;
            c1799zr2.E = 0.2f;
            c1799zr2.y = true;
            c1799zr2.j = false;
            c1799zr2.v = Color.parseColor("#0000FF");
            c1799zr2.w = 5000;
            c1799zr2.h(0.5f);
            c1799zr2.f(0.5f);
            c1799zr2.g(Color.parseColor("#FF0000"));
            c1799zr2.e();
            c1799zr2.B = 0;
            c1799zr2.r = Color.rgb(0, 102, 0);
            c1799zr2.j = false;
            c1799zr2.H = false;
            toString();
            C1481tr c1481tr = new C1481tr(f2);
            c1481tr.h = AbstractC0450aK.c(1.0f);
            c1481tr.l = new DashPathEffect(new float[]{10.0f, 10.0f}, 0.0f);
            c1481tr.m = 1;
            c1481tr.a();
            c1481tr.f = Color.parseColor("#428EAE");
            c1481tr.i = 0;
            Typeface typeface = Typeface.DEFAULT;
            c1481tr.d = typeface;
            C1250pN xAxis = this.a.getXAxis();
            xAxis.z = 2;
            xAxis.n = true;
            xAxis.o = true;
            xAxis.l = 2;
            xAxis.m = true;
            xAxis.a();
            xAxis.t = true;
            xAxis.w = 0.0f;
            xAxis.x = Math.abs(xAxis.v - 0.0f);
            xAxis.p = true;
            xAxis.d = typeface;
            xAxis.f = Color.parseColor("#428EAE");
            xAxis.a = false;
            xAxis.q = new DashPathEffect(new float[]{5.0f, 5.0f}, 1.0f);
            C1673xN axisLeft = this.a.getAxisLeft();
            axisLeft.getClass();
            axisLeft.l = 2;
            axisLeft.m = true;
            axisLeft.u = true;
            axisLeft.v = f4;
            axisLeft.x = Math.abs(f4 - axisLeft.w);
            axisLeft.t = true;
            axisLeft.w = 0.0f;
            axisLeft.x = Math.abs(axisLeft.v - 0.0f);
            axisLeft.q = new DashPathEffect(new float[]{5.0f, 5.0f}, 1.0f);
            axisLeft.r.clear();
            ArrayList arrayList3 = axisLeft.r;
            arrayList3.add(c1481tr);
            if (arrayList3.size() > 6) {
                Log.e("MPAndroiChart", "Warning! You have more than 6 LimitLines on your axis, do you really want that?");
            }
            axisLeft.s = true;
            axisLeft.f = Color.parseColor("#428EAE");
            axisLeft.a();
            axisLeft.a = false;
            this.a.getAxisRight().a = true;
            C1673xN axisRight = this.a.getAxisRight();
            axisRight.getClass();
            axisRight.l = 10;
            axisRight.m = true;
            float f5 = f4 / 1024.0f;
            axisRight.u = true;
            axisRight.v = f5;
            axisRight.x = Math.abs(f5 - axisRight.w);
            axisRight.t = true;
            axisRight.w = 0.0f;
            axisRight.x = Math.abs(axisRight.v - 0.0f);
            axisRight.q = new DashPathEffect(new float[]{5.0f, 5.0f}, 1.0f);
            axisRight.n = false;
            axisRight.a();
            axisRight.f = Color.parseColor("#428EAE");
            abstractC0867i9.g(0);
            abstractC0867i9.g(1);
            List list = abstractC0867i9.i;
            if (list != null) {
                list.clear();
            }
            abstractC0867i9.a();
            abstractC0867i9.b(c1799zr2);
            abstractC0867i9.i.add(c1799zr2);
            abstractC0867i9.b(c1799zr);
            abstractC0867i9.i.add(c1799zr);
            abstractC0867i9.a();
            C0474ar legend = this.a.getLegend();
            legend.a();
            legend.d = Typeface.SERIF;
            legend.f = 0;
            legend.h = 1;
            legend.i = 3;
            legend.j = 1;
            legend.k = false;
            legend.a = false;
            this.a.getDescription().a = false;
            this.a.setData(abstractC0867i9);
            this.a.getViewPortHandler().e(5.0f);
            C0451aL viewPortHandler = this.a.getViewPortHandler();
            viewPortHandler.f = 5.0f;
            viewPortHandler.c(viewPortHandler.a, viewPortHandler.b);
            this.a.d();
            this.a.invalidate();
        }
    }

    public final void b() {
        new DecimalFormat("#.##");
        this.f = new ArrayList();
        this.m = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        float f = 0.0f;
        for (int i = 0; i < this.f.size(); i++) {
            toString();
            float fLongValue = ((Long) this.f.get(i)).longValue() / 1024.0f;
            float fLongValue2 = ((Long) this.m.get(i)).longValue() / 1024.0f;
            float f2 = i;
            this.d.add(new C1525ui(f2, fLongValue));
            this.e.add(new C1525ui(f2, fLongValue2));
            if (f < fLongValue) {
                f = fLongValue;
            }
            if (f < fLongValue2) {
                f = fLongValue2;
            }
        }
        C1799zr c1799zr = new C1799zr("Download", this.d);
        c1799zr.h(0.0f);
        c1799zr.f(0.0f);
        c1799zr.j = false;
        c1799zr.g(-16711936);
        c1799zr.e();
        c1799zr.B = 0;
        C1799zr c1799zr2 = new C1799zr("Upload", this.e);
        c1799zr2.h(0.0f);
        c1799zr2.f(0.0f);
        c1799zr2.j = false;
        c1799zr2.g(-65536);
        c1799zr2.e();
        c1799zr2.B = 0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(c1799zr2);
        arrayList.add(c1799zr);
        toString();
        Color.rgb(237, 91, 91);
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        AbstractC0450aK.c(1.0f);
        new DashPathEffect(new float[]{10.0f, 10.0f}, 0.0f);
        AbstractC0450aK.c(6.0f);
        Typeface typeface = Typeface.DEFAULT;
        C1250pN xAxis = this.a.getXAxis();
        xAxis.z = 2;
        xAxis.h = -16711936;
        this.a.getAxisLeft().a = false;
        this.a.getAxisRight().a = false;
        LineChart lineChart = this.a;
        C1693xr c1693xr = new C1693xr();
        c1693xr.a = -3.4028235E38f;
        c1693xr.b = Float.MAX_VALUE;
        c1693xr.c = -3.4028235E38f;
        c1693xr.d = Float.MAX_VALUE;
        c1693xr.e = -3.4028235E38f;
        c1693xr.f = Float.MAX_VALUE;
        c1693xr.g = -3.4028235E38f;
        c1693xr.h = Float.MAX_VALUE;
        c1693xr.i = arrayList;
        c1693xr.a();
        lineChart.setData(c1693xr);
        this.a.setDrawGridBackground(true);
        this.a.setGridBackgroundColor(0);
        this.a.setTouchEnabled(false);
        this.a.getViewPortHandler().e(5.0f);
        C0451aL viewPortHandler = this.a.getViewPortHandler();
        viewPortHandler.f = 5.0f;
        viewPortHandler.c(viewPortHandler.a, viewPortHandler.b);
        this.a.getDescription().a = false;
        this.a.getLegend().a = false;
    }

    @Override // android.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.graph, viewGroup, false);
        this.a = (LineChart) viewInflate.findViewById(R.id.chart);
        this.c = C0500bG.q().p();
        try {
            b();
            this.b = true;
            new Thread(new W4(this, 14)).start();
        } catch (Exception unused) {
        }
        return viewInflate;
    }
}