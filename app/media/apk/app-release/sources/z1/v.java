package z1;

import java.io.IOException;
import java.io.InputStream;
import x3.f6;
import x3.p1;
/* loaded from: classes.dex */
public final class v implements h1, p1 {

    /* renamed from: a  reason: collision with root package name */
    public boolean f4569a;

    /* renamed from: b  reason: collision with root package name */
    public Object f4570b;
    public final Object c;

    /* renamed from: d  reason: collision with root package name */
    public Object f4571d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f4572e;

    public v(x3.c cVar, v3.j1 j1Var, f6 f6Var) {
        this.f4572e = cVar;
        m2.d0.j(j1Var, "headers");
        this.f4570b = j1Var;
        this.c = f6Var;
    }

    @Override // z1.h1
    public final void a() {
        if (((y) this.f4572e).f4586b.f3105a != -1) {
            g();
        }
    }

    @Override // x3.p1
    public final void b(int i5) {
    }

    @Override // x3.p1
    public final p1 c(v3.o oVar) {
        return this;
    }

    @Override // x3.p1
    public final void close() {
        boolean z5 = true;
        this.f4569a = true;
        if (((byte[]) this.f4571d) == null) {
            z5 = false;
        }
        m2.d0.n("Lack of request message. GET request is only supported for unary requests", z5);
        ((y3.l) ((x3.c) this.f4572e)).f4330o.v((v3.j1) this.f4570b, (byte[]) this.f4571d);
        this.f4571d = null;
        this.f4570b = null;
    }

    @Override // x3.p1
    public final boolean d() {
        return this.f4569a;
    }

    @Override // x3.p1
    public final void e(InputStream inputStream) {
        boolean z5;
        if (((byte[]) this.f4571d) == null) {
            z5 = true;
        } else {
            z5 = false;
        }
        m2.d0.n("writePayload should not be called multiple times", z5);
        try {
            this.f4571d = i1.g.b(inputStream);
            f6 f6Var = (f6) this.c;
            for (m2.d0 d0Var : f6Var.f3715a) {
                d0Var.w(0);
            }
            byte[] bArr = (byte[]) this.f4571d;
            long length = bArr.length;
            long length2 = bArr.length;
            for (m2.d0 d0Var2 : f6Var.f3715a) {
                d0Var2.x(0, length, length2);
            }
            long length3 = ((byte[]) this.f4571d).length;
            for (m2.d0 d0Var3 : f6Var.f3715a) {
                d0Var3.y(length3);
            }
            long length4 = ((byte[]) this.f4571d).length;
            for (m2.d0 d0Var4 : f6Var.f3715a) {
                d0Var4.z(length4);
            }
        } catch (IOException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // z1.h1
    public final void f() {
        Object obj = this.f4571d;
        if (((w0) obj) != null) {
            ((w0) obj).g();
        }
    }

    @Override // x3.p1
    public final void flush() {
    }

    public final void g() {
        long j5;
        if (this.f4569a) {
            j5 = y.f4584d;
        } else {
            j5 = y.c;
        }
        this.f4571d = ((e2.g) this.f4570b).b(e2.f.f1070i, j5, new b.a(8, this));
    }

    public v(y yVar, e2.g gVar, r rVar) {
        this.f4572e = yVar;
        this.f4569a = false;
        this.f4570b = gVar;
        this.c = rVar;
    }
}
