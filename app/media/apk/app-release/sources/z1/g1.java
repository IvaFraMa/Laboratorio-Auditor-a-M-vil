package z1;

import android.database.sqlite.SQLiteStatement;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class g1 implements i1 {

    /* renamed from: a  reason: collision with root package name */
    public final b1 f4478a;

    /* renamed from: b  reason: collision with root package name */
    public final l0.j f4479b;
    public int c;

    /* renamed from: d  reason: collision with root package name */
    public long f4480d;

    /* renamed from: e  reason: collision with root package name */
    public a2.q f4481e = a2.q.f52d;

    /* renamed from: f  reason: collision with root package name */
    public long f4482f;

    public g1(b1 b1Var, l0.j jVar) {
        this.f4478a = b1Var;
        this.f4479b = jVar;
    }

    @Override // z1.i1
    public final void a(j1 j1Var) {
        boolean z5;
        k(j1Var);
        int i5 = this.c;
        int i6 = j1Var.f4494b;
        if (i6 > i5) {
            this.c = i6;
            z5 = true;
        } else {
            z5 = false;
        }
        long j5 = this.f4480d;
        long j6 = j1Var.c;
        if (j6 > j5) {
            this.f4480d = j6;
        } else if (!z5) {
            return;
        }
        l();
    }

    @Override // z1.i1
    public final void b(r1.g gVar, int i5) {
        b1 b1Var = this.f4478a;
        SQLiteStatement compileStatement = b1Var.f4435k.compileStatement("DELETE FROM target_documents WHERE target_id = ? AND path = ?");
        Iterator it = gVar.iterator();
        while (true) {
            r1.f fVar = (r1.f) it;
            if (fVar.hasNext()) {
                a2.i iVar = (a2.i) fVar.next();
                Object[] objArr = {Integer.valueOf(i5), h4.i.k(iVar.c)};
                compileStatement.clearBindings();
                b1.t(compileStatement, objArr);
                compileStatement.executeUpdateDelete();
                b1Var.f4433i.j(iVar);
            } else {
                return;
            }
        }
    }

    @Override // z1.i1
    public final r1.g c(int i5) {
        o.a0 a0Var = new o.a0();
        androidx.lifecycle.l0 x5 = this.f4478a.x("SELECT path FROM target_documents WHERE target_id = ?");
        x5.E(Integer.valueOf(i5));
        x5.L(new b0(6, a0Var));
        return (r1.g) a0Var.f2161b;
    }

    @Override // z1.i1
    public final a2.q d() {
        return this.f4481e;
    }

    @Override // z1.i1
    public final void e(r1.g gVar, int i5) {
        b1 b1Var = this.f4478a;
        SQLiteStatement compileStatement = b1Var.f4435k.compileStatement("INSERT OR IGNORE INTO target_documents (target_id, path) VALUES (?, ?)");
        Iterator it = gVar.iterator();
        while (true) {
            r1.f fVar = (r1.f) it;
            if (fVar.hasNext()) {
                a2.i iVar = (a2.i) fVar.next();
                Object[] objArr = {Integer.valueOf(i5), h4.i.k(iVar.c)};
                compileStatement.clearBindings();
                b1.t(compileStatement, objArr);
                compileStatement.executeUpdateDelete();
                b1Var.f4433i.j(iVar);
            } else {
                return;
            }
        }
    }

    @Override // z1.i1
    public final void f(a2.q qVar) {
        this.f4481e = qVar;
        l();
    }

    @Override // z1.i1
    public final void g(j1 j1Var) {
        k(j1Var);
        int i5 = this.c;
        int i6 = j1Var.f4494b;
        if (i6 > i5) {
            this.c = i6;
        }
        long j5 = this.f4480d;
        long j6 = j1Var.c;
        if (j6 > j5) {
            this.f4480d = j6;
        }
        this.f4482f++;
        l();
    }

    @Override // z1.i1
    public final void h(int i5) {
        this.f4478a.w("DELETE FROM target_documents WHERE target_id = ?", Integer.valueOf(i5));
    }

    @Override // z1.i1
    public final j1 i(x1.o0 o0Var) {
        String b6 = o0Var.b();
        l0.j jVar = new l0.j((a2.l) null);
        androidx.lifecycle.l0 x5 = this.f4478a.x("SELECT target_proto FROM targets WHERE canonical_id = ?");
        x5.E(b6);
        x5.L(new r0(this, o0Var, jVar, 3));
        return (j1) jVar.f1897b;
    }

    @Override // z1.i1
    public final int j() {
        return this.c;
    }

    public final void k(j1 j1Var) {
        String b6 = j1Var.f4493a.b();
        l1.p pVar = j1Var.f4496e.c;
        this.f4478a.w("INSERT OR REPLACE INTO targets (target_id, canonical_id, snapshot_version_seconds, snapshot_version_nanos, resume_token, last_listen_sequence_number, target_proto) VALUES (?, ?, ?, ?, ?, ?, ?)", Integer.valueOf(j1Var.f4494b), b6, Long.valueOf(pVar.c), Integer.valueOf(pVar.f1943d), j1Var.f4498g.u(), Long.valueOf(j1Var.c), this.f4479b.A(j1Var).d());
    }

    public final void l() {
        this.f4478a.w("UPDATE target_globals SET highest_target_id = ?, highest_listen_sequence_number = ?, last_remote_snapshot_version_seconds = ?, last_remote_snapshot_version_nanos = ?, target_count = ?", Integer.valueOf(this.c), Long.valueOf(this.f4480d), Long.valueOf(this.f4481e.c.c), Integer.valueOf(this.f4481e.c.f1943d), Long.valueOf(this.f4482f));
    }
}
