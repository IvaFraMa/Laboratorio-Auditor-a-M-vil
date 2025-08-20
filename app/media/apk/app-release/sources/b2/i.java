package b2;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final int f411a;

    /* renamed from: b  reason: collision with root package name */
    public final l1.p f412b;
    public final List c;

    /* renamed from: d  reason: collision with root package name */
    public final List f413d;

    public i(int i5, l1.p pVar, ArrayList arrayList, List list) {
        z3.d.x("Cannot create an empty mutation batch", !list.isEmpty(), new Object[0]);
        this.f411a = i5;
        this.f412b = pVar;
        this.c = arrayList;
        this.f413d = list;
    }

    public final f a(a2.n nVar, f fVar) {
        l1.p pVar;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            List list = this.c;
            int size = list.size();
            pVar = this.f412b;
            if (i6 >= size) {
                break;
            }
            h hVar = (h) list.get(i6);
            if (hVar.f409a.equals(nVar.f45b)) {
                fVar = hVar.a(nVar, fVar, pVar);
            }
            i6++;
        }
        while (true) {
            List list2 = this.f413d;
            if (i5 < list2.size()) {
                h hVar2 = (h) list2.get(i5);
                if (hVar2.f409a.equals(nVar.f45b)) {
                    fVar = hVar2.a(nVar, fVar, pVar);
                }
                i5++;
            } else {
                return fVar;
            }
        }
    }

    public final HashSet b() {
        HashSet hashSet = new HashSet();
        for (h hVar : this.f413d) {
            hashSet.add(hVar.f409a);
        }
        return hashSet;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        return this.f411a == iVar.f411a && this.f412b.equals(iVar.f412b) && this.c.equals(iVar.c) && this.f413d.equals(iVar.f413d);
    }

    public final int hashCode() {
        int hashCode = this.f412b.hashCode();
        int hashCode2 = this.c.hashCode();
        return this.f413d.hashCode() + ((hashCode2 + ((hashCode + (this.f411a * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "MutationBatch(batchId=" + this.f411a + ", localWriteTime=" + this.f412b + ", baseMutations=" + this.c + ", mutations=" + this.f413d + ')';
    }
}
