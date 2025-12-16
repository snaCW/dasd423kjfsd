package rased.vpn.app.utils;

import defpackage.C0500bG;
import defpackage.C3;
import defpackage.EnumC0795gr;
import defpackage.InterfaceC1107mn;

/* loaded from: classes2.dex */
public class AppOpenManager_LifecycleAdapter implements InterfaceC1107mn {
    public AppOpenManager_LifecycleAdapter(C3 c3) {
    }

    @Override // defpackage.InterfaceC1107mn
    public final void a(EnumC0795gr enumC0795gr, boolean z, C0500bG c0500bG) {
        boolean z2 = c0500bG != null;
        if (!z && enumC0795gr == EnumC0795gr.ON_START) {
            if (!z2 || c0500bG.m("onStart")) {
                throw null;
            }
        }
    }
}