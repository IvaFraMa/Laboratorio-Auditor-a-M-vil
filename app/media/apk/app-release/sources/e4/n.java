package e4;

import m2.d0;
/* loaded from: classes.dex */
public final class n implements u {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1146a;

    /* renamed from: b  reason: collision with root package name */
    public final o f1147b;
    public final v3.f c;

    public n(o oVar, v3.f fVar, int i5) {
        this.f1146a = i5;
        if (i5 != 1) {
            this.f1147b = oVar;
            this.c = fVar;
            return;
        }
        d0.d("success rate ejection config is null", oVar.f1151e != null);
        this.f1147b = oVar;
        this.c = fVar;
    }
}
