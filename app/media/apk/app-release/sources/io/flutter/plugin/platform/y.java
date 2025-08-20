package io.flutter.plugin.platform;

import android.view.View;
import android.view.ViewTreeObserver;
/* loaded from: classes.dex */
public final class y implements ViewTreeObserver.OnDrawListener {

    /* renamed from: a  reason: collision with root package name */
    public final View f1707a;

    /* renamed from: b  reason: collision with root package name */
    public Runnable f1708b;

    public y(View view, q.i iVar) {
        this.f1707a = view;
        this.f1708b = iVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        Runnable runnable = this.f1708b;
        if (runnable == null) {
            return;
        }
        runnable.run();
        this.f1708b = null;
        this.f1707a.post(new q.i(7, this));
    }
}
