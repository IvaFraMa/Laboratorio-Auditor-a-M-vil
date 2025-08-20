package s3;

import java.util.ArrayList;
/* loaded from: classes.dex */
public final class y implements y1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2900a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f2901b;
    public final /* synthetic */ j3.c c;

    public /* synthetic */ y(ArrayList arrayList, f.e eVar, int i5) {
        this.f2900a = i5;
        this.f2901b = arrayList;
        this.c = eVar;
    }

    @Override // s3.y1
    public final void a(w wVar) {
        int i5 = this.f2900a;
        j3.c cVar = this.c;
        switch (i5) {
            case 0:
                cVar.k(z3.d.Y(wVar));
                return;
            default:
                cVar.k(z3.d.Y(wVar));
                return;
        }
    }

    @Override // s3.y1
    public final void b(Object obj) {
        int i5 = this.f2900a;
        j3.c cVar = this.c;
        ArrayList arrayList = this.f2901b;
        switch (i5) {
            case 0:
                arrayList.add(0, (byte[]) obj);
                cVar.k(arrayList);
                return;
            default:
                arrayList.add(0, (t1) obj);
                cVar.k(arrayList);
                return;
        }
    }
}
