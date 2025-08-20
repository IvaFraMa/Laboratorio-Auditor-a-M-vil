package io.flutter.plugin.platform;

import android.view.View;
import android.view.ViewTreeObserver;
/* loaded from: classes.dex */
public final class i implements ViewTreeObserver.OnGlobalFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View.OnFocusChangeListener f1654a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ j f1655b;

    public i(j jVar, View.OnFocusChangeListener onFocusChangeListener) {
        this.f1655b = jVar;
        this.f1654a = onFocusChangeListener;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        o.c cVar = new o.c(14);
        j jVar = this.f1655b;
        this.f1654a.onFocusChange(jVar, t0.a.T(jVar, cVar));
    }
}
