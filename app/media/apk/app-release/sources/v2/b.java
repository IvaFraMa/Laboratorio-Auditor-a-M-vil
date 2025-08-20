package v2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final s2.a f3142a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3143b;
    public LinkedHashSet c;

    /* renamed from: d  reason: collision with root package name */
    public ArrayList f3144d;

    public b(double d6, double d7, double d8, double d9, int i5) {
        this(new s2.a(d6, d7, d8, d9), i5);
    }

    public final void a(double d6, double d7, a aVar) {
        int i5;
        ArrayList arrayList = this.f3144d;
        int i6 = 1;
        s2.a aVar2 = this.f3142a;
        if (arrayList != null) {
            double d8 = aVar2.f2640f;
            double d9 = aVar2.f2639e;
            if (d7 < d8) {
                if (d6 < d9) {
                    i6 = 0;
                }
            } else if (d6 < d9) {
                i6 = 2;
            } else {
                i6 = 3;
            }
            ((b) arrayList.get(i6)).a(d6, d7, aVar);
            return;
        }
        if (this.c == null) {
            this.c = new LinkedHashSet();
        }
        this.c.add(aVar);
        if (this.c.size() > 50 && (i5 = this.f3143b) < 40) {
            ArrayList arrayList2 = new ArrayList(4);
            this.f3144d = arrayList2;
            int i7 = 1 + i5;
            arrayList2.add(new b(aVar2.f2636a, aVar2.f2639e, aVar2.f2637b, aVar2.f2640f, i7));
            this.f3144d.add(new b(aVar2.f2639e, aVar2.c, aVar2.f2637b, aVar2.f2640f, i7));
            this.f3144d.add(new b(aVar2.f2636a, aVar2.f2639e, aVar2.f2640f, aVar2.f2638d, i7));
            this.f3144d.add(new b(aVar2.f2639e, aVar2.c, aVar2.f2640f, aVar2.f2638d, i7));
            LinkedHashSet<a> linkedHashSet = this.c;
            this.c = null;
            for (a aVar3 : linkedHashSet) {
                a(aVar3.a().f3106a, aVar3.a().f3107b, aVar3);
            }
        }
    }

    public final boolean b(double d6, double d7, p2.b bVar) {
        ArrayList arrayList = this.f3144d;
        int i5 = 0;
        if (arrayList == null) {
            LinkedHashSet linkedHashSet = this.c;
            if (linkedHashSet == null) {
                return false;
            }
            return linkedHashSet.remove(bVar);
        }
        s2.a aVar = this.f3142a;
        double d8 = aVar.f2640f;
        double d9 = aVar.f2639e;
        if (d7 >= d8) {
            i5 = d6 < d9 ? 2 : 3;
        } else if (d6 >= d9) {
            i5 = 1;
        }
        return ((b) arrayList.get(i5)).b(d6, d7, bVar);
    }

    public final void c(s2.a aVar, ArrayList arrayList) {
        s2.a aVar2 = this.f3142a;
        double d6 = aVar2.c;
        double d7 = aVar.f2636a;
        if (d7 < d6) {
            double d8 = aVar2.f2636a;
            double d9 = aVar.c;
            if (d8 < d9) {
                double d10 = aVar2.f2638d;
                double d11 = aVar.f2637b;
                if (d11 < d10) {
                    double d12 = aVar2.f2637b;
                    double d13 = aVar.f2638d;
                    if (d12 < d13) {
                        ArrayList arrayList2 = this.f3144d;
                        if (arrayList2 != null) {
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                ((b) it.next()).c(aVar, arrayList);
                            }
                            return;
                        }
                        LinkedHashSet<a> linkedHashSet = this.c;
                        if (linkedHashSet != null) {
                            if (d8 >= d7 && d6 <= d9 && d12 >= d11 && d10 <= d13) {
                                arrayList.addAll(linkedHashSet);
                                return;
                            }
                            for (a aVar3 : linkedHashSet) {
                                u2.a a6 = aVar3.a();
                                if (aVar.a(a6.f3106a, a6.f3107b)) {
                                    arrayList.add(aVar3);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public b(s2.a aVar, int i5) {
        this.f3144d = null;
        this.f3142a = aVar;
        this.f3143b = i5;
    }
}
