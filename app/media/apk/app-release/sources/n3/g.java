package n3;

import java.util.ArrayList;
import java.util.List;
import m2.a2;
import m2.h2;
import o3.a0;
import o3.d0;
import o3.w;
import s3.z1;
/* loaded from: classes.dex */
public final class g implements n, d0, z1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2137a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f2138b;
    public final /* synthetic */ j3.c c;

    public /* synthetic */ g(ArrayList arrayList, j3.c cVar, int i5) {
        this.f2137a = i5;
        this.f2138b = arrayList;
        this.c = cVar;
    }

    public final void a(Object obj) {
        int i5 = this.f2137a;
        j3.c cVar = this.c;
        ArrayList arrayList = this.f2138b;
        switch (i5) {
            case 0:
                Void r5 = (Void) obj;
                c();
                return;
            case 1:
                Void r52 = (Void) obj;
                c();
                return;
            case 2:
                Void r53 = (Void) obj;
                c();
                return;
            case 3:
                arrayList.add(0, (m) obj);
                cVar.k(arrayList);
                return;
            case 4:
                List list = (List) obj;
                switch (i5) {
                    case 4:
                        arrayList.add(0, list);
                        cVar.k(arrayList);
                        return;
                    default:
                        arrayList.add(0, list);
                        cVar.k(arrayList);
                        return;
                }
            case 5:
                arrayList.add(0, (l) obj);
                cVar.k(arrayList);
                return;
            case 6:
                b((String) obj);
                return;
            case 7:
                b((String) obj);
                return;
            case 8:
                Void r54 = (Void) obj;
                c();
                return;
            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                w wVar = (w) obj;
                switch (i5) {
                    case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        arrayList.add(0, wVar);
                        cVar.k(arrayList);
                        return;
                    default:
                        arrayList.add(0, wVar);
                        cVar.k(arrayList);
                        return;
                }
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                Void r55 = (Void) obj;
                c();
                return;
            case 11:
                Void r56 = (Void) obj;
                c();
                return;
            case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                w wVar2 = (w) obj;
                switch (i5) {
                    case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        arrayList.add(0, wVar2);
                        cVar.k(arrayList);
                        return;
                    default:
                        arrayList.add(0, wVar2);
                        cVar.k(arrayList);
                        return;
                }
            case 13:
                Void r57 = (Void) obj;
                c();
                return;
            case 14:
                a0 a0Var = (a0) obj;
                switch (i5) {
                    case 14:
                        arrayList.add(0, a0Var);
                        cVar.k(arrayList);
                        return;
                    default:
                        arrayList.add(0, a0Var);
                        cVar.k(arrayList);
                        return;
                }
            case 15:
                List list2 = (List) obj;
                switch (i5) {
                    case 4:
                        arrayList.add(0, list2);
                        cVar.k(arrayList);
                        return;
                    default:
                        arrayList.add(0, list2);
                        cVar.k(arrayList);
                        return;
                }
            case 16:
                b((String) obj);
                return;
            case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                Void r58 = (Void) obj;
                c();
                return;
            case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                b((String) obj);
                return;
            case 19:
                b((String) obj);
                return;
            case 20:
                Void r59 = (Void) obj;
                c();
                return;
            case 21:
                a0 a0Var2 = (a0) obj;
                switch (i5) {
                    case 14:
                        arrayList.add(0, a0Var2);
                        cVar.k(arrayList);
                        return;
                    default:
                        arrayList.add(0, a0Var2);
                        cVar.k(arrayList);
                        return;
                }
            case 22:
                Void r510 = (Void) obj;
                c();
                return;
            case 23:
                Void r511 = (Void) obj;
                c();
                return;
            case 24:
                Void r512 = (Void) obj;
                c();
                return;
            case 25:
                Void r513 = (Void) obj;
                c();
                return;
            case 26:
                Void r514 = (Void) obj;
                c();
                return;
            case 27:
                Void r515 = (Void) obj;
                c();
                return;
            default:
                Void r516 = (Void) obj;
                c();
                return;
        }
    }

    public final void b(String str) {
        int i5 = this.f2137a;
        j3.c cVar = this.c;
        ArrayList arrayList = this.f2138b;
        switch (i5) {
            case 6:
                arrayList.add(0, str);
                cVar.k(arrayList);
                return;
            case 7:
                arrayList.add(0, str);
                cVar.k(arrayList);
                return;
            case 16:
                arrayList.add(0, str);
                cVar.k(arrayList);
                return;
            case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                arrayList.add(0, str);
                cVar.k(arrayList);
                return;
            default:
                arrayList.add(0, str);
                cVar.k(arrayList);
                return;
        }
    }

    public final void c() {
        int i5 = this.f2137a;
        j3.c cVar = this.c;
        ArrayList arrayList = this.f2138b;
        switch (i5) {
            case 0:
                arrayList.add(0, null);
                cVar.k(arrayList);
                return;
            case 1:
                arrayList.add(0, null);
                cVar.k(arrayList);
                return;
            case 2:
                arrayList.add(0, null);
                cVar.k(arrayList);
                return;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
            case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
            case 14:
            case 15:
            case 16:
            case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
            case 19:
            case 21:
            default:
                arrayList.add(0, null);
                cVar.k(arrayList);
                return;
            case 8:
                arrayList.add(0, null);
                cVar.k(arrayList);
                return;
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                arrayList.add(0, null);
                cVar.k(arrayList);
                return;
            case 11:
                arrayList.add(0, null);
                cVar.k(arrayList);
                return;
            case 13:
                arrayList.add(0, null);
                cVar.k(arrayList);
                return;
            case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                arrayList.add(0, null);
                cVar.k(arrayList);
                return;
            case 20:
                arrayList.add(0, null);
                cVar.k(arrayList);
                return;
            case 22:
                arrayList.add(0, null);
                cVar.k(arrayList);
                return;
            case 23:
                arrayList.add(0, null);
                cVar.k(arrayList);
                return;
            case 24:
                arrayList.add(0, null);
                cVar.k(arrayList);
                return;
            case 25:
                arrayList.add(0, null);
                cVar.k(arrayList);
                return;
            case 26:
                arrayList.add(0, null);
                cVar.k(arrayList);
                return;
            case 27:
                arrayList.add(0, null);
                cVar.k(arrayList);
                return;
        }
    }

    @Override // s3.z1
    public final void d() {
        ArrayList arrayList = this.f2138b;
        arrayList.add(0, null);
        this.c.k(arrayList);
    }

    @Override // s3.z1
    public final void e(Throwable th) {
        int i5 = this.f2137a;
        j3.c cVar = this.c;
        switch (i5) {
            case 0:
                cVar.k(z3.d.X((Exception) th));
                return;
            case 1:
                cVar.k(z3.d.X((Exception) th));
                return;
            case 2:
                cVar.k(z3.d.X((Exception) th));
                return;
            case 3:
                cVar.k(z3.d.X((Exception) th));
                return;
            case 4:
                cVar.k(z3.d.X((Exception) th));
                return;
            case 5:
                cVar.k(z3.d.X((Exception) th));
                return;
            case 6:
                cVar.k(h4.i.C(th));
                return;
            case 7:
                cVar.k(h4.i.C(th));
                return;
            case 8:
                cVar.k(h4.i.C(th));
                return;
            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                cVar.k(h4.i.C(th));
                return;
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                cVar.k(h4.i.C(th));
                return;
            case 11:
                cVar.k(h4.i.C(th));
                return;
            case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                cVar.k(h4.i.C(th));
                return;
            case 13:
                cVar.k(h4.i.C(th));
                return;
            case 14:
                cVar.k(h4.i.C(th));
                return;
            case 15:
                cVar.k(h4.i.C(th));
                return;
            case 16:
                cVar.k(h4.i.C(th));
                return;
            case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                cVar.k(h4.i.C(th));
                return;
            case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                cVar.k(h4.i.C(th));
                return;
            case 19:
                cVar.k(h4.i.C(th));
                return;
            case 20:
                cVar.k(h4.i.C(th));
                return;
            case 21:
                cVar.k(h4.i.C(th));
                return;
            case 22:
                cVar.k(h4.i.C(th));
                return;
            case 23:
                cVar.k(h4.i.C(th));
                return;
            case 24:
                cVar.k(h4.i.C(th));
                return;
            case 25:
                cVar.k(h4.i.C(th));
                return;
            case 26:
                cVar.k(h4.i.C(th));
                return;
            case 27:
                cVar.k(h4.i.C(th));
                return;
            case 28:
                cVar.k(h4.i.C(th));
                return;
            default:
                cVar.k(z3.d.Y(th));
                return;
        }
    }
}
