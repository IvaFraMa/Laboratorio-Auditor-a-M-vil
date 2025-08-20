package f3;

import android.view.View;
import android.view.ViewTreeObserver;
/* loaded from: classes.dex */
public final class a implements ViewTreeObserver.OnGlobalFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View.OnFocusChangeListener f1260a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f1261b;

    public a(View.OnFocusChangeListener onFocusChangeListener, View view) {
        this.f1260a = onFocusChangeListener;
        this.f1261b = view;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        o.c cVar = new o.c(14);
        View view3 = this.f1261b;
        this.f1260a.onFocusChange(view3, t0.a.T(view3, cVar));
    }
}
