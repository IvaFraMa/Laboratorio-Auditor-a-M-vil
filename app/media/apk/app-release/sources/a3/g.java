package a3;

import android.view.ViewTreeObserver;
/* loaded from: classes.dex */
public final class g implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f94a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ i f95b;

    public g(i iVar, w wVar) {
        this.f95b = iVar;
        this.f94a = wVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        i iVar = this.f95b;
        if (iVar.f101g && iVar.f99e != null) {
            this.f94a.getViewTreeObserver().removeOnPreDrawListener(this);
            iVar.f99e = null;
        }
        return iVar.f101g;
    }
}
