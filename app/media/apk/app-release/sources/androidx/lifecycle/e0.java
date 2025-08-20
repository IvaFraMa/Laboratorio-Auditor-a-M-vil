package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
/* loaded from: classes.dex */
public final class e0 extends Fragment {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int f266b = 0;

    /* renamed from: a  reason: collision with root package name */
    public a0 f267a;

    public final void a(k kVar) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            h4.i.f(activity, "activity");
            a.a.e(activity, kVar);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(k.ON_CREATE);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        a(k.ON_DESTROY);
        this.f267a = null;
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        a(k.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        a0 a0Var = this.f267a;
        if (a0Var != null) {
            a0Var.f250a.a();
        }
        a(k.ON_RESUME);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        a0 a0Var = this.f267a;
        if (a0Var != null) {
            b0 b0Var = a0Var.f250a;
            int i5 = b0Var.f254a + 1;
            b0Var.f254a = i5;
            if (i5 == 1 && b0Var.f256d) {
                b0Var.f258f.e(k.ON_START);
                b0Var.f256d = false;
            }
        }
        a(k.ON_START);
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        a(k.ON_STOP);
    }
}
