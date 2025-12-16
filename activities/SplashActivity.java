package rased.vpn.app.activities;

import android.os.Bundle;
import com.mxtunnel.pro.R;
import defpackage.AbstractActivityC0432a2;
import defpackage.CountDownTimerC0905ix;

/* loaded from: classes2.dex */
public class SplashActivity extends AbstractActivityC0432a2 {
    @Override // androidx.fragment.app.q, defpackage.AbstractActivityC0237Oa, defpackage.AbstractActivityC0221Na, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.splash);
        new CountDownTimerC0905ix(this, 3000L).start();
    }
}