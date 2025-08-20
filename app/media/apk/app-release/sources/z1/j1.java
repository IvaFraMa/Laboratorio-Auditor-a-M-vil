package z1;

import java.util.Objects;
/* loaded from: classes.dex */
public final class j1 {

    /* renamed from: a  reason: collision with root package name */
    public final x1.o0 f4493a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4494b;
    public final long c;

    /* renamed from: d  reason: collision with root package name */
    public final k0 f4495d;

    /* renamed from: e  reason: collision with root package name */
    public final a2.q f4496e;

    /* renamed from: f  reason: collision with root package name */
    public final a2.q f4497f;

    /* renamed from: g  reason: collision with root package name */
    public final com.google.protobuf.n f4498g;

    /* renamed from: h  reason: collision with root package name */
    public final Integer f4499h;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public j1(x1.o0 r11, int r12, long r13, z1.k0 r15) {
        /*
            r10 = this;
            a2.q r7 = a2.q.f52d
            com.google.protobuf.m r8 = d2.m0.f954u
            r9 = 0
            r0 = r10
            r1 = r11
            r2 = r12
            r3 = r13
            r5 = r15
            r6 = r7
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z1.j1.<init>(x1.o0, int, long, z1.k0):void");
    }

    public final j1 a(com.google.protobuf.n nVar, a2.q qVar) {
        return new j1(this.f4493a, this.f4494b, this.c, this.f4495d, qVar, this.f4497f, nVar, null);
    }

    public final j1 b(long j5) {
        return new j1(this.f4493a, this.f4494b, j5, this.f4495d, this.f4496e, this.f4497f, this.f4498g, this.f4499h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j1.class != obj.getClass()) {
            return false;
        }
        j1 j1Var = (j1) obj;
        return this.f4493a.equals(j1Var.f4493a) && this.f4494b == j1Var.f4494b && this.c == j1Var.c && this.f4495d.equals(j1Var.f4495d) && this.f4496e.equals(j1Var.f4496e) && this.f4497f.equals(j1Var.f4497f) && this.f4498g.equals(j1Var.f4498g) && Objects.equals(this.f4499h, j1Var.f4499h);
    }

    public final int hashCode() {
        int hashCode = this.f4495d.hashCode();
        int hashCode2 = this.f4496e.c.hashCode();
        int hashCode3 = this.f4497f.c.hashCode();
        int hashCode4 = this.f4498g.hashCode();
        return Objects.hashCode(this.f4499h) + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + (((((this.f4493a.hashCode() * 31) + this.f4494b) * 31) + ((int) this.c)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TargetData{target=" + this.f4493a + ", targetId=" + this.f4494b + ", sequenceNumber=" + this.c + ", purpose=" + this.f4495d + ", snapshotVersion=" + this.f4496e + ", lastLimboFreeSnapshotVersion=" + this.f4497f + ", resumeToken=" + this.f4498g + ", expectedCount=" + this.f4499h + '}';
    }

    public j1(x1.o0 o0Var, int i5, long j5, k0 k0Var, a2.q qVar, a2.q qVar2, com.google.protobuf.n nVar, Integer num) {
        o0Var.getClass();
        this.f4493a = o0Var;
        this.f4494b = i5;
        this.c = j5;
        this.f4497f = qVar2;
        this.f4495d = k0Var;
        qVar.getClass();
        this.f4496e = qVar;
        nVar.getClass();
        this.f4498g = nVar;
        this.f4499h = num;
    }
}
