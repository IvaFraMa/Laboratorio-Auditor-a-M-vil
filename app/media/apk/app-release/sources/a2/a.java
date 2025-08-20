package a2;

import java.util.ArrayList;
import java.util.List;
import q.c0;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: e  reason: collision with root package name */
    public static final c f23e = new c(0, b.f28f);

    /* renamed from: f  reason: collision with root package name */
    public static final z1.c f24f = new z1.c(7);

    /* renamed from: a  reason: collision with root package name */
    public final int f25a;

    /* renamed from: b  reason: collision with root package name */
    public final String f26b;
    public final List c;

    /* renamed from: d  reason: collision with root package name */
    public final c f27d;

    public a(int i5, String str, List list, c cVar) {
        this.f25a = i5;
        if (str != null) {
            this.f26b = str;
            if (list != null) {
                this.c = list;
                if (cVar != null) {
                    this.f27d = cVar;
                    return;
                }
                throw new NullPointerException("Null indexState");
            }
            throw new NullPointerException("Null segments");
        }
        throw new NullPointerException("Null collectionGroup");
    }

    public final d a() {
        for (d dVar : this.c) {
            if (c0.b(dVar.f34d, 3)) {
                return dVar;
            }
        }
        return null;
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList();
        for (d dVar : this.c) {
            if (!c0.b(dVar.f34d, 3)) {
                arrayList.add(dVar);
            }
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f25a == aVar.f25a && this.f26b.equals(aVar.f26b) && this.c.equals(aVar.c) && this.f27d.equals(aVar.f27d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f27d.hashCode() ^ ((((((this.f25a ^ 1000003) * 1000003) ^ this.f26b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public final String toString() {
        return "FieldIndex{indexId=" + this.f25a + ", collectionGroup=" + this.f26b + ", segments=" + this.c + ", indexState=" + this.f27d + "}";
    }
}
