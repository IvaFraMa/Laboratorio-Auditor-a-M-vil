package androidx.lifecycle;

import android.app.Activity;
/* loaded from: classes.dex */
public final class y extends f {
    final /* synthetic */ b0 this$0;

    public y(b0 b0Var) {
        this.this$0 = b0Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
        h4.i.g(activity, "activity");
        this.this$0.a();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity) {
        h4.i.g(activity, "activity");
        b0 b0Var = this.this$0;
        int i5 = b0Var.f254a + 1;
        b0Var.f254a = i5;
        if (i5 == 1 && b0Var.f256d) {
            b0Var.f258f.e(k.ON_START);
            b0Var.f256d = false;
        }
    }
}
