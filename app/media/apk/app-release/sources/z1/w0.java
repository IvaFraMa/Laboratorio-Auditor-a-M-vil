package z1;

import android.database.Cursor;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public final class w0 implements l0, t {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4575a;

    /* renamed from: b  reason: collision with root package name */
    public long f4576b;
    public final Object c;

    /* renamed from: d  reason: collision with root package name */
    public Object f4577d;

    /* renamed from: e  reason: collision with root package name */
    public Object f4578e;

    /* renamed from: f  reason: collision with root package name */
    public Object f4579f;

    public w0(e2.g gVar, e2.f fVar, long j5, Runnable runnable) {
        this.f4575a = 1;
        this.f4579f = gVar;
        this.c = fVar;
        this.f4576b = j5;
        this.f4577d = runnable;
    }

    @Override // z1.t
    public final void a(e2.i iVar) {
        ((b1) this.c).x("select sequence_number from target_documents group by path having COUNT(*) = 1 AND target_id = 0").L(new v0(iVar, 0));
    }

    @Override // z1.t
    public final long b() {
        Object obj = this.c;
        return ((Long) ((b1) obj).x("SELECT COUNT(*) FROM (SELECT sequence_number FROM target_documents GROUP BY path HAVING COUNT(*) = 1 AND target_id = 0)").K(new o.c(5))).longValue() + ((b1) obj).f4430f.f4482f;
    }

    @Override // z1.t
    public final int c(long j5, SparseArray sparseArray) {
        g1 g1Var = ((b1) this.c).f4430f;
        int[] iArr = new int[1];
        androidx.lifecycle.l0 x5 = g1Var.f4478a.x("SELECT target_id FROM targets WHERE last_listen_sequence_number <= ?");
        x5.E(Long.valueOf(j5));
        x5.L(new r0(g1Var, sparseArray, iArr, 4));
        g1Var.l();
        return iArr[0];
    }

    @Override // z1.t
    public final int d(long j5) {
        b1 b1Var;
        androidx.lifecycle.l0 x5;
        final int[] iArr = new int[1];
        final ArrayList arrayList = new ArrayList();
        final a2.p[] pVarArr = {a2.p.f51d};
        do {
            b1Var = (b1) this.c;
            x5 = b1Var.x("select path from target_documents group by path having COUNT(*) = 1 AND target_id = 0 AND sequence_number <= ? AND path > ? LIMIT ?");
            x5.E(Long.valueOf(j5), h4.i.k(pVarArr[0]), 100);
        } while (x5.L(new e2.i() { // from class: z1.u0
            @Override // e2.i
            public final void accept(Object obj) {
                w0 w0Var = w0.this;
                w0Var.getClass();
                a2.p i5 = h4.i.i(((Cursor) obj).getString(0));
                a2.i iVar = new a2.i(i5);
                if (!((f.e) w0Var.f4579f).o(iVar)) {
                    b1 b1Var2 = (b1) w0Var.c;
                    androidx.lifecycle.l0 x6 = b1Var2.x("SELECT 1 FROM document_mutations WHERE path = ?");
                    a2.p pVar = iVar.c;
                    x6.E(h4.i.k(pVar));
                    Cursor X = x6.X();
                    try {
                        boolean moveToFirst = X.moveToFirst();
                        X.close();
                        if (!moveToFirst) {
                            int[] iArr2 = iArr;
                            iArr2[0] = iArr2[0] + 1;
                            arrayList.add(iVar);
                            b1Var2.w("DELETE FROM target_documents WHERE path = ? AND target_id = 0", h4.i.k(pVar));
                        }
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
                pVarArr[0] = i5;
            }
        }) == 100);
        b1Var.f4432h.b(arrayList);
        return iArr[0];
    }

    @Override // z1.t
    public final void e(u uVar) {
        g1 g1Var = ((b1) this.c).f4430f;
        g1Var.f4478a.x("SELECT target_proto FROM targets").L(new s0(g1Var, 5, uVar));
    }

    @Override // z1.t
    public final long f() {
        b1 b1Var = (b1) this.c;
        return ((Long) b1Var.x("PRAGMA page_size").K(new o.c(7))).longValue() * ((Long) b1Var.x("PRAGMA page_count").K(new o.c(8))).longValue();
    }

    public final void g() {
        ((e2.g) this.f4579f).d();
        Object obj = this.f4578e;
        if (((ScheduledFuture) obj) != null) {
            ((ScheduledFuture) obj).cancel(false);
            h();
        }
    }

    public final void h() {
        boolean z5;
        if (((ScheduledFuture) this.f4578e) != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        z3.d.x("Caller should have verified scheduledFuture is non-null.", z5, new Object[0]);
        this.f4578e = null;
        z3.d.x("Delayed task not found.", ((e2.g) this.f4579f).f1076b.remove(this), new Object[0]);
    }

    public final void i(long j5) {
        ScheduledFuture<?> scheduledFuture;
        switch (this.f4575a) {
            case 0:
                this.f4577d = new u1.z0(j5);
                return;
            default:
                e2.e eVar = ((e2.g) this.f4579f).f1075a;
                b.a aVar = new b.a(13, this);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                synchronized (eVar) {
                    if (!eVar.f1062d) {
                        scheduledFuture = eVar.c.schedule(aVar, j5, timeUnit);
                    } else {
                        scheduledFuture = null;
                    }
                }
                this.f4578e = scheduledFuture;
                return;
        }
    }

    public final void j(a2.i iVar) {
        ((b1) this.c).w("INSERT OR REPLACE INTO target_documents (target_id, path, sequence_number) VALUES (0, ?, ?)", h4.i.k(iVar.c), Long.valueOf(n()));
    }

    @Override // z1.l0
    public final void k(j1 j1Var) {
        ((b1) this.c).f4430f.a(j1Var.b(n()));
    }

    @Override // z1.l0
    public final void l(a2.i iVar) {
        j(iVar);
    }

    @Override // z1.l0
    public final long n() {
        z3.d.x("Attempting to get a sequence number outside of a transaction", this.f4576b != -1, new Object[0]);
        return this.f4576b;
    }

    @Override // z1.l0
    public final void o(a2.i iVar) {
        j(iVar);
    }

    @Override // z1.l0
    public final void r() {
        z3.d.x("Committing a transaction without having started one", this.f4576b != -1, new Object[0]);
        this.f4576b = -1L;
    }

    @Override // z1.l0
    public final void t(a2.i iVar) {
        j(iVar);
    }

    @Override // z1.l0
    public final void u() {
        boolean z5;
        if (this.f4576b == -1) {
            z5 = true;
        } else {
            z5 = false;
        }
        z3.d.x("Starting a transaction without committing the previous one", z5, new Object[0]);
        u1.z0 z0Var = (u1.z0) this.f4577d;
        long j5 = z0Var.f3105a + 1;
        z0Var.f3105a = j5;
        this.f4576b = j5;
    }

    @Override // z1.l0
    public final void v(a2.i iVar) {
        j(iVar);
    }

    @Override // z1.l0
    public final void y(f.e eVar) {
        this.f4579f = eVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w0(e2.g gVar, e2.f fVar, long j5, Runnable runnable, int i5) {
        this(gVar, fVar, j5, runnable);
        this.f4575a = 1;
    }

    public w0(b1 b1Var, u1.z0 z0Var) {
        this.f4575a = 0;
        this.f4576b = -1L;
        this.c = b1Var;
        this.f4578e = new y(this, z0Var);
    }
}
