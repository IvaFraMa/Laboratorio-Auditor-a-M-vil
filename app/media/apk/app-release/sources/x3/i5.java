package x3;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public final class i5 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f3781a;

    /* renamed from: b  reason: collision with root package name */
    public final List f3782b;
    public final Collection c;

    /* renamed from: d  reason: collision with root package name */
    public final Collection f3783d;

    /* renamed from: e  reason: collision with root package name */
    public final int f3784e;

    /* renamed from: f  reason: collision with root package name */
    public final m5 f3785f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f3786g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f3787h;

    public i5(List list, Collection collection, Collection collection2, m5 m5Var, boolean z5, boolean z6, boolean z7, int i5) {
        this.f3782b = list;
        m2.d0.j(collection, "drainedSubstreams");
        this.c = collection;
        this.f3785f = m5Var;
        this.f3783d = collection2;
        this.f3786g = z5;
        this.f3781a = z6;
        this.f3787h = z7;
        this.f3784e = i5;
        boolean z8 = false;
        m2.d0.n("passThrough should imply buffer is null", !z6 || list == null);
        m2.d0.n("passThrough should imply winningSubstream != null", (z6 && m5Var == null) ? false : true);
        m2.d0.n("passThrough should imply winningSubstream is drained", !z6 || (collection.size() == 1 && collection.contains(m5Var)) || (collection.size() == 0 && m5Var.f3881b));
        m2.d0.n("cancelled should imply committed", (z5 && m5Var == null) ? true : true);
    }

    public final i5 a(m5 m5Var) {
        Collection unmodifiableCollection;
        m2.d0.n("hedging frozen", !this.f3787h);
        m2.d0.n("already committed", this.f3785f == null);
        Collection collection = this.f3783d;
        if (collection == null) {
            unmodifiableCollection = Collections.singleton(m5Var);
        } else {
            ArrayList arrayList = new ArrayList(collection);
            arrayList.add(m5Var);
            unmodifiableCollection = Collections.unmodifiableCollection(arrayList);
        }
        return new i5(this.f3782b, this.c, unmodifiableCollection, this.f3785f, this.f3786g, this.f3781a, this.f3787h, this.f3784e + 1);
    }

    public final i5 b(m5 m5Var) {
        ArrayList arrayList = new ArrayList(this.f3783d);
        arrayList.remove(m5Var);
        return new i5(this.f3782b, this.c, Collections.unmodifiableCollection(arrayList), this.f3785f, this.f3786g, this.f3781a, this.f3787h, this.f3784e);
    }

    public final i5 c(m5 m5Var, m5 m5Var2) {
        ArrayList arrayList = new ArrayList(this.f3783d);
        arrayList.remove(m5Var);
        arrayList.add(m5Var2);
        return new i5(this.f3782b, this.c, Collections.unmodifiableCollection(arrayList), this.f3785f, this.f3786g, this.f3781a, this.f3787h, this.f3784e);
    }

    public final i5 d(m5 m5Var) {
        m5Var.f3881b = true;
        Collection collection = this.c;
        if (collection.contains(m5Var)) {
            ArrayList arrayList = new ArrayList(collection);
            arrayList.remove(m5Var);
            return new i5(this.f3782b, Collections.unmodifiableCollection(arrayList), this.f3783d, this.f3785f, this.f3786g, this.f3781a, this.f3787h, this.f3784e);
        }
        return this;
    }

    public final i5 e(m5 m5Var) {
        List list;
        m2.d0.n("Already passThrough", !this.f3781a);
        boolean z5 = m5Var.f3881b;
        Collection collection = this.c;
        if (!z5) {
            if (collection.isEmpty()) {
                collection = Collections.singletonList(m5Var);
            } else {
                ArrayList arrayList = new ArrayList(collection);
                arrayList.add(m5Var);
                collection = Collections.unmodifiableCollection(arrayList);
            }
        }
        Collection collection2 = collection;
        m5 m5Var2 = this.f3785f;
        boolean z6 = m5Var2 != null;
        if (z6) {
            m2.d0.n("Another RPC attempt has already committed", m5Var2 == m5Var);
            list = null;
        } else {
            list = this.f3782b;
        }
        return new i5(list, collection2, this.f3783d, this.f3785f, this.f3786g, z6, this.f3787h, this.f3784e);
    }
}
