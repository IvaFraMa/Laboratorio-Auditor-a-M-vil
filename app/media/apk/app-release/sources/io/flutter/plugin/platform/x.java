package io.flutter.plugin.platform;

import android.view.View;
/* loaded from: classes.dex */
public final class x implements View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f1705a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f1706b;

    public x(z0.n nVar, n nVar2) {
        this.f1705a = nVar;
        this.f1706b = nVar2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        q.i iVar = new q.i(6, this);
        View view2 = this.f1705a;
        view2.getViewTreeObserver().addOnDrawListener(new y(view2, iVar));
        view2.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
