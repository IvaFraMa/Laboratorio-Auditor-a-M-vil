package v3;

import java.util.Arrays;
import java.util.List;
/* loaded from: classes.dex */
public final class r0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3257a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final List f3258b;
    public final c c;

    /* renamed from: d  reason: collision with root package name */
    public final Object[][] f3259d;

    public r0(List list, c cVar, Object[][] objArr) {
        m2.d0.j(list, "addresses are not set");
        this.f3258b = list;
        m2.d0.j(cVar, "attrs");
        this.c = cVar;
        m2.d0.j(objArr, "customOptions");
        this.f3259d = objArr;
    }

    public final Object a() {
        j3.m mVar = w0.c;
        int i5 = 0;
        while (true) {
            Object[][] objArr = this.f3259d;
            if (i5 >= objArr.length) {
                return null;
            }
            if (mVar.equals(objArr[i5][0])) {
                return this.f3259d[i5][1];
            }
            i5++;
        }
    }

    public final String toString() {
        switch (this.f3257a) {
            case 1:
                g1.f C = m2.d0.C(this);
                C.b(this.f3258b, "addrs");
                C.b(this.c, "attrs");
                C.b(Arrays.deepToString(this.f3259d), "customOptions");
                return C.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ r0(List list, c cVar, Object[][] objArr, int i5) {
        this(list, cVar, objArr);
    }
}
