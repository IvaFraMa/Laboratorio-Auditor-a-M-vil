package io.flutter.plugin.platform;

import android.os.Build;
/* loaded from: classes.dex */
public final class u implements io.flutter.view.o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v f1699a;

    public u(v vVar) {
        this.f1699a = vVar;
    }

    @Override // io.flutter.view.o
    public final void onTrimMemory(int i5) {
        if (i5 == 80 && Build.VERSION.SDK_INT >= 29) {
            this.f1699a.f1704f = true;
        }
    }
}
