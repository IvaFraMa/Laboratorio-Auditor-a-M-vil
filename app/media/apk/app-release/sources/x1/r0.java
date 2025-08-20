package x1;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import z1.b1;
/* loaded from: classes.dex */
public final class r0 implements z1.g0 {

    /* renamed from: a  reason: collision with root package name */
    public int f3517a;

    /* renamed from: b  reason: collision with root package name */
    public Object f3518b;
    public Object c;

    /* renamed from: d  reason: collision with root package name */
    public Object f3519d;

    /* renamed from: e  reason: collision with root package name */
    public Object f3520e;

    /* renamed from: f  reason: collision with root package name */
    public Object f3521f;

    public r0(b1 b1Var, String str, List list, ArrayList arrayList, String str2) {
        this.f3517a = 0;
        this.f3518b = b1Var;
        this.c = str;
        this.f3520e = list;
        this.f3519d = str2;
        this.f3521f = arrayList.iterator();
    }

    @Override // z1.g0
    public final void a() {
        ArrayList arrayList = new ArrayList();
        b1 b1Var = (b1) this.f3518b;
        b1Var.x("SELECT uid FROM mutation_queues").L(new z1.p0(1, arrayList));
        this.f3517a = 0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            androidx.lifecycle.l0 x5 = b1Var.x("SELECT MAX(batch_id) FROM mutations WHERE uid = ?");
            x5.E((String) it.next());
            x5.L(new e2.i(this) { // from class: z1.x0

                /* renamed from: b  reason: collision with root package name */
                public final /* synthetic */ x1.r0 f4583b;

                {
                    this.f4583b = this;
                }

                @Override // e2.i
                public final void accept(Object obj) {
                    int i5 = r2;
                    x1.r0 r0Var = this.f4583b;
                    switch (i5) {
                        case 0:
                            r0Var.getClass();
                            byte[] blob = ((Cursor) obj).getBlob(0);
                            com.google.protobuf.m mVar = com.google.protobuf.n.f712d;
                            r0Var.f3521f = com.google.protobuf.n.k(blob, 0, blob.length);
                            return;
                        default:
                            r0Var.f3517a = Math.max(r0Var.f3517a, ((Cursor) obj).getInt(0));
                            return;
                    }
                }
            });
        }
        this.f3517a++;
        androidx.lifecycle.l0 x6 = b1Var.x("SELECT last_stream_token FROM mutation_queues WHERE uid = ?");
        x6.E((String) this.f3520e);
        if (x6.J(new e2.i(this) { // from class: z1.x0

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ x1.r0 f4583b;

            {
                this.f4583b = this;
            }

            @Override // e2.i
            public final void accept(Object obj) {
                int i5 = r2;
                x1.r0 r0Var = this.f4583b;
                switch (i5) {
                    case 0:
                        r0Var.getClass();
                        byte[] blob = ((Cursor) obj).getBlob(0);
                        com.google.protobuf.m mVar = com.google.protobuf.n.f712d;
                        r0Var.f3521f = com.google.protobuf.n.k(blob, 0, blob.length);
                        return;
                    default:
                        r0Var.f3517a = Math.max(r0Var.f3517a, ((Cursor) obj).getInt(0));
                        return;
                }
            }
        }) == 0) {
            p();
        }
    }

    @Override // z1.g0
    public final com.google.protobuf.n b() {
        return (com.google.protobuf.n) this.f3521f;
    }

    @Override // z1.g0
    public final void c() {
        b1 b1Var = (b1) this.f3518b;
        androidx.lifecycle.l0 x5 = b1Var.x("SELECT batch_id FROM mutations WHERE uid = ? LIMIT 1");
        String str = (String) this.f3520e;
        x5.E(str);
        Cursor X = x5.X();
        try {
            boolean z5 = !X.moveToFirst();
            X.close();
            if (!z5) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            androidx.lifecycle.l0 x6 = b1Var.x("SELECT path FROM document_mutations WHERE uid = ?");
            x6.E(str);
            x6.L(new z1.p0(2, arrayList));
            z3.d.x("Document leak -- detected dangling mutation references when queue is empty. Dangling keys: %s", arrayList.isEmpty(), arrayList);
        } catch (Throwable th) {
            if (X != null) {
                try {
                    X.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // z1.g0
    public final void d(b2.i iVar) {
        boolean z5;
        b1 b1Var = (b1) this.f3518b;
        SQLiteStatement compileStatement = b1Var.f4435k.compileStatement("DELETE FROM mutations WHERE uid = ? AND batch_id = ?");
        SQLiteStatement compileStatement2 = b1Var.f4435k.compileStatement("DELETE FROM document_mutations WHERE uid = ? AND path = ? AND batch_id = ?");
        int i5 = iVar.f411a;
        String str = (String) this.f3520e;
        Object[] objArr = {str, Integer.valueOf(i5)};
        b1Var.getClass();
        compileStatement.clearBindings();
        b1.t(compileStatement, objArr);
        if (compileStatement.executeUpdateDelete() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        z3.d.x("Mutation batch (%s, %d) did not exist", z5, str, Integer.valueOf(iVar.f411a));
        for (b2.h hVar : iVar.f413d) {
            a2.i iVar2 = hVar.f409a;
            Object[] objArr2 = {str, h4.i.k(iVar2.c), Integer.valueOf(i5)};
            b1Var.getClass();
            compileStatement2.clearBindings();
            b1.t(compileStatement2, objArr2);
            compileStatement2.executeUpdateDelete();
            b1Var.f4433i.j(iVar2);
        }
    }

    @Override // z1.g0
    public final b2.i e(int i5) {
        androidx.lifecycle.l0 x5 = ((b1) this.f3518b).x("SELECT batch_id, SUBSTR(mutations, 1, ?) FROM mutations WHERE uid = ? AND batch_id >= ? ORDER BY batch_id ASC LIMIT 1");
        x5.E(1000000, (String) this.f3520e, Integer.valueOf(i5 + 1));
        return (b2.i) x5.K(new p1.a(5, this));
    }

    @Override // z1.g0
    public final int f() {
        androidx.lifecycle.l0 x5 = ((b1) this.f3518b).x("SELECT IFNULL(MAX(batch_id), ?) FROM mutations WHERE uid = ?");
        x5.E(-1, (String) this.f3520e);
        return ((Integer) x5.K(new o.c(6))).intValue();
    }

    @Override // z1.g0
    public final void g(com.google.protobuf.n nVar) {
        nVar.getClass();
        this.f3521f = nVar;
        p();
    }

    @Override // z1.g0
    public final void h(b2.i iVar, com.google.protobuf.n nVar) {
        nVar.getClass();
        this.f3521f = nVar;
        p();
    }

    @Override // z1.g0
    public final List i() {
        ArrayList arrayList = new ArrayList();
        androidx.lifecycle.l0 x5 = ((b1) this.f3518b).x("SELECT batch_id, SUBSTR(mutations, 1, ?) FROM mutations WHERE uid = ? ORDER BY batch_id ASC");
        x5.E(1000000, (String) this.f3520e);
        x5.L(new z1.s0(this, 1, arrayList));
        return arrayList;
    }

    @Override // z1.g0
    public final b2.i j(l1.p pVar, ArrayList arrayList, List list) {
        int i5 = this.f3517a;
        this.f3517a = i5 + 1;
        b2.i iVar = new b2.i(i5, pVar, arrayList, list);
        c2.k z5 = ((l0.j) this.c).z(iVar);
        b1 b1Var = (b1) this.f3518b;
        String str = (String) this.f3520e;
        b1Var.w("INSERT INTO mutations (uid, batch_id, mutations) VALUES (?, ?, ?)", str, Integer.valueOf(i5), z5.d());
        HashSet hashSet = new HashSet();
        SQLiteStatement compileStatement = b1Var.f4435k.compileStatement("INSERT INTO document_mutations (uid, path, batch_id) VALUES (?, ?, ?)");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a2.i iVar2 = ((b2.h) it.next()).f409a;
            if (hashSet.add(iVar2)) {
                Object[] objArr = {str, h4.i.k(iVar2.c), Integer.valueOf(i5)};
                b1Var.getClass();
                compileStatement.clearBindings();
                b1.t(compileStatement, objArr);
                compileStatement.executeUpdateDelete();
                ((z1.h) this.f3519d).f(iVar2.d());
            }
        }
        return iVar;
    }

    @Override // z1.g0
    public final ArrayList k(Set set) {
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(h4.i.k(((a2.i) it.next()).c));
        }
        r0 r0Var = new r0((b1) this.f3518b, "SELECT DISTINCT dm.batch_id, SUBSTR(m.mutations, 1, ?) FROM document_mutations dm, mutations m WHERE dm.uid = ? AND dm.path IN (", Arrays.asList(1000000, (String) this.f3520e), arrayList, ") AND dm.uid = m.uid AND dm.batch_id = m.batch_id ORDER BY dm.batch_id");
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        while (((Iterator) r0Var.f3521f).hasNext()) {
            r0Var.o().L(new z1.r0(this, hashSet, arrayList2, 1));
        }
        if (r0Var.f3517a > 1) {
            Collections.sort(arrayList2, new z1.c(4));
        }
        return arrayList2;
    }

    @Override // z1.g0
    public final b2.i l(int i5) {
        androidx.lifecycle.l0 x5 = ((b1) this.f3518b).x("SELECT SUBSTR(mutations, 1, ?) FROM mutations WHERE uid = ? AND batch_id = ?");
        x5.E(1000000, (String) this.f3520e, Integer.valueOf(i5));
        Cursor X = x5.X();
        try {
            if (X.moveToFirst()) {
                b2.i m5 = m(i5, X.getBlob(0));
                X.close();
                return m5;
            }
            X.close();
            return null;
        } catch (Throwable th) {
            if (X != null) {
                try {
                    X.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final b2.i m(int i5, byte[] bArr) {
        com.google.protobuf.n g5;
        try {
            int length = bArr.length;
            Object obj = this.c;
            if (length < 1000000) {
                return ((l0.j) obj).v(c2.k.H(bArr));
            }
            ArrayList arrayList = new ArrayList();
            com.google.protobuf.m mVar = com.google.protobuf.n.f712d;
            arrayList.add(com.google.protobuf.n.k(bArr, 0, bArr.length));
            boolean z5 = true;
            while (z5) {
                androidx.lifecycle.l0 x5 = ((b1) this.f3518b).x("SELECT SUBSTR(mutations, ?, ?) FROM mutations WHERE uid = ? AND batch_id = ?");
                x5.E(Integer.valueOf((arrayList.size() * 1000000) + 1), 1000000, (String) this.f3520e, Integer.valueOf(i5));
                Cursor X = x5.X();
                if (X.moveToFirst()) {
                    byte[] blob = X.getBlob(0);
                    com.google.protobuf.m mVar2 = com.google.protobuf.n.f712d;
                    arrayList.add(com.google.protobuf.n.k(blob, 0, blob.length));
                    if (blob.length < 1000000) {
                        z5 = false;
                    }
                }
                X.close();
            }
            int size = arrayList.size();
            if (size == 0) {
                g5 = com.google.protobuf.n.f712d;
            } else {
                g5 = com.google.protobuf.n.g(arrayList.iterator(), size);
            }
            return ((l0.j) obj).v(c2.k.G(g5));
        } catch (com.google.protobuf.q0 e6) {
            z3.d.q("MutationBatch failed to parse: %s", e6);
            throw null;
        }
    }

    public final void n(f1.h hVar) {
        u1.i0 i0Var;
        if (this.f3517a > 0) {
            Exception i5 = hVar.i();
            if ((i5 instanceof u1.j0) && ((i0Var = ((u1.j0) i5).c) == u1.i0.f3038k || i0Var == u1.i0.f3036i || i0Var == u1.i0.f3037j || !d2.l.a(i0Var))) {
                this.f3517a--;
                ((e2.n) this.f3520e).a(new b.a(6, this));
                return;
            }
        }
        ((f1.i) this.f3521f).a(hVar.i());
    }

    public final androidx.lifecycle.l0 o() {
        this.f3517a++;
        List list = (List) this.f3520e;
        ArrayList arrayList = new ArrayList(list);
        for (int i5 = 0; ((Iterator) this.f3521f).hasNext() && i5 < 900 - list.size(); i5++) {
            arrayList.add(((Iterator) this.f3521f).next());
        }
        Object[] array = arrayList.toArray();
        androidx.lifecycle.l0 x5 = ((b1) this.f3518b).x(((String) this.c) + ((Object) e2.s.i("?", array.length, ", ")) + ((String) this.f3519d));
        x5.E(array);
        return x5;
    }

    public final void p() {
        ((b1) this.f3518b).w("INSERT OR REPLACE INTO mutation_queues (uid, last_acknowledged_batch_id, last_stream_token) VALUES (?, ?, ?)", (String) this.f3520e, -1, ((com.google.protobuf.n) this.f3521f).u());
    }

    public r0(b1 b1Var, ArrayList arrayList) {
        this.f3517a = 0;
        this.f3518b = b1Var;
        this.c = "SELECT contents, read_time_seconds, read_time_nanos FROM remote_documents WHERE path IN (";
        this.f3520e = Collections.emptyList();
        this.f3519d = ") ORDER BY path";
        this.f3521f = arrayList.iterator();
    }
}
