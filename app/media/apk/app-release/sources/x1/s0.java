package x1;

import java.util.List;
/* loaded from: classes.dex */
public final class s0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3525a;

    /* renamed from: b  reason: collision with root package name */
    public final a2.o f3526b;
    public final b2.f c;

    /* renamed from: d  reason: collision with root package name */
    public final List f3527d;

    public /* synthetic */ s0(a2.o oVar, b2.f fVar, List list, int i5) {
        this.f3525a = i5;
        this.f3526b = oVar;
        this.c = fVar;
        this.f3527d = list;
    }

    public final b2.h a(a2.i iVar, b2.m mVar) {
        switch (this.f3525a) {
            case 0:
                b2.f fVar = this.c;
                if (fVar != null) {
                    return new b2.l(iVar, this.f3526b, fVar, mVar, this.f3527d);
                }
                return new b2.o(iVar, this.f3526b, mVar, this.f3527d);
            default:
                return new b2.l(iVar, this.f3526b, this.c, mVar, this.f3527d);
        }
    }
}
