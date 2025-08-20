package a2;

import e2.s;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public abstract class e implements Comparable {
    public final List c;

    public e(List list) {
        this.c = list;
    }

    public final e a(e eVar) {
        ArrayList arrayList = new ArrayList(this.c);
        arrayList.addAll(eVar.c);
        return e(arrayList);
    }

    public final e b(String str) {
        ArrayList arrayList = new ArrayList(this.c);
        arrayList.add(str);
        return e(arrayList);
    }

    public abstract String c();

    @Override // java.lang.Comparable
    /* renamed from: d */
    public final int compareTo(e eVar) {
        boolean z5;
        boolean z6;
        int size = this.c.size();
        int size2 = eVar.c.size();
        for (int i5 = 0; i5 < size && i5 < size2; i5++) {
            String g5 = g(i5);
            String g6 = eVar.g(i5);
            int i6 = 1;
            if (g5.startsWith("__id") && g5.endsWith("__")) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (g6.startsWith("__id") && g6.endsWith("__")) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z5 && !z6) {
                i6 = -1;
            } else if (z5 || !z6) {
                if (z5 && z6) {
                    i6 = Long.compare(Long.parseLong(g5.substring(4, g5.length() - 2)), Long.parseLong(g6.substring(4, g6.length() - 2)));
                } else {
                    i6 = s.f(g5, g6);
                }
            }
            if (i6 != 0) {
                return i6;
            }
        }
        return s.d(size, size2);
    }

    public abstract e e(List list);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && compareTo((e) obj) == 0;
    }

    public final String f() {
        List list = this.c;
        return (String) list.get(list.size() - 1);
    }

    public final String g(int i5) {
        return (String) this.c.get(i5);
    }

    public final boolean h() {
        if (this.c.size() == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((getClass().hashCode() + 37) * 37);
    }

    public final boolean i(e eVar) {
        List list = this.c;
        if (list.size() > eVar.c.size()) {
            return false;
        }
        for (int i5 = 0; i5 < list.size(); i5++) {
            if (!g(i5).equals(eVar.g(i5))) {
                return false;
            }
        }
        return true;
    }

    public final e j() {
        boolean z5;
        List list = this.c;
        int size = list.size();
        if (size >= 5) {
            z5 = true;
        } else {
            z5 = false;
        }
        z3.d.x("Can't call popFirst with count > length() (%d > %d)", z5, 5, Integer.valueOf(size));
        return new e(list.subList(5, size));
    }

    public final e k() {
        List list = this.c;
        return e(list.subList(0, list.size() - 1));
    }

    public final String toString() {
        return c();
    }
}
