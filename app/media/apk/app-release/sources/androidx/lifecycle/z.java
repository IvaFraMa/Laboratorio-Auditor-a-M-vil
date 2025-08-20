package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
/* loaded from: classes.dex */
public final class z extends f {
    final /* synthetic */ b0 this$0;

    public z(b0 b0Var) {
        this.this$0 = b0Var;
    }

    @Override // androidx.lifecycle.f, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        h4.i.g(activity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            int i5 = e0.f266b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            h4.i.e(findFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            ((e0) findFragmentByTag).f267a = this.this$0.f260h;
        }
    }

    @Override // androidx.lifecycle.f, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        h4.i.g(activity, "activity");
        b0 b0Var = this.this$0;
        int i5 = b0Var.f255b - 1;
        b0Var.f255b = i5;
        if (i5 == 0) {
            Handler handler = b0Var.f257e;
            h4.i.d(handler);
            handler.postDelayed(b0Var.f259g, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        h4.i.g(activity, "activity");
        x.a(activity, new y(this.this$0));
    }

    @Override // androidx.lifecycle.f, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        h4.i.g(activity, "activity");
        b0 b0Var = this.this$0;
        int i5 = b0Var.f254a - 1;
        b0Var.f254a = i5;
        if (i5 == 0 && b0Var.c) {
            b0Var.f258f.e(k.ON_STOP);
            b0Var.f256d = true;
        }
    }
}
