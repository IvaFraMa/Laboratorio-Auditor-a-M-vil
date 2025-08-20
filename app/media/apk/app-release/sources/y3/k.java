package y3;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.logging.Level;
import java.util.logging.Logger;
import m2.d0;
import v3.e1;
import v3.j1;
import v3.o0;
import v3.y1;
import x3.f6;
import x3.j0;
import x3.k6;
import x3.s2;
import x3.t1;
import x3.v4;
import x3.w1;
import x3.w4;
/* loaded from: classes.dex */
public final class k extends w1 implements w {
    public boolean A;
    public boolean B;
    public boolean C;
    public int D;
    public int E;
    public final e F;
    public final z G;
    public final o H;
    public boolean I;
    public final f4.c J;
    public x K;
    public int L;
    public final /* synthetic */ l M;

    /* renamed from: w  reason: collision with root package name */
    public final int f4320w;

    /* renamed from: x  reason: collision with root package name */
    public final Object f4321x;

    /* renamed from: y  reason: collision with root package name */
    public ArrayList f4322y;

    /* renamed from: z  reason: collision with root package name */
    public final e5.e f4323z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v3, types: [e5.e, java.lang.Object] */
    public k(l lVar, int i5, f6 f6Var, Object obj, e eVar, z zVar, o oVar, int i6) {
        super(i5, f6Var, lVar.c);
        this.M = lVar;
        this.f4089t = g1.c.f1341b;
        this.f4323z = new Object();
        this.A = false;
        this.B = false;
        this.C = false;
        this.I = true;
        this.L = -1;
        d0.j(obj, "lock");
        this.f4321x = obj;
        this.F = eVar;
        this.G = zVar;
        this.H = oVar;
        this.D = i6;
        this.E = i6;
        this.f4320w = i6;
        f4.b.f1274a.getClass();
        this.J = f4.a.f1272a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v9, types: [java.lang.Object, v3.j1] */
    public static void m(k kVar, j1 j1Var, String str) {
        boolean z5;
        a4.c cVar;
        a4.c cVar2;
        l lVar = kVar.M;
        String str2 = lVar.f4328m;
        boolean z6 = lVar.f4331q;
        o oVar = kVar.H;
        if (oVar.B == null) {
            z5 = true;
        } else {
            z5 = false;
        }
        a4.c cVar3 = f.f4284a;
        d0.j(j1Var, "headers");
        d0.j(str, "defaultPath");
        d0.j(str2, "authority");
        j1Var.a(t1.f4034i);
        j1Var.a(t1.f4035j);
        e1 e1Var = t1.f4036k;
        j1Var.a(e1Var);
        ArrayList arrayList = new ArrayList(j1Var.f3212b + 7);
        if (z5) {
            cVar = f.f4285b;
        } else {
            cVar = f.f4284a;
        }
        arrayList.add(cVar);
        if (z6) {
            cVar2 = f.f4286d;
        } else {
            cVar2 = f.c;
        }
        arrayList.add(cVar2);
        arrayList.add(new a4.c(a4.c.f171h, str2));
        arrayList.add(new a4.c(a4.c.f169f, str));
        arrayList.add(new a4.c(e1Var.f3194a, lVar.f4326k));
        arrayList.add(f.f4287e);
        arrayList.add(f.f4288f);
        Logger logger = k6.f3829a;
        Charset charset = o0.f3241a;
        int i5 = j1Var.f3212b * 2;
        byte[][] bArr = new byte[i5];
        Object[] objArr = j1Var.f3211a;
        if (objArr instanceof byte[][]) {
            System.arraycopy(objArr, 0, bArr, 0, i5);
        } else {
            for (int i6 = 0; i6 < j1Var.f3212b; i6++) {
                int i7 = i6 * 2;
                bArr[i7] = j1Var.e(i6);
                int i8 = i7 + 1;
                Object obj = j1Var.f3211a[i8];
                if (obj instanceof byte[]) {
                    bArr[i8] = (byte[]) obj;
                } else {
                    a2.l.u(obj);
                    throw null;
                }
            }
        }
        int i9 = 0;
        for (int i10 = 0; i10 < i5; i10 += 2) {
            byte[] bArr2 = bArr[i10];
            byte[] bArr3 = bArr[i10 + 1];
            if (k6.a(bArr2, k6.f3830b)) {
                bArr[i9] = bArr2;
                bArr[i9 + 1] = o0.f3242b.c(bArr3).getBytes(g1.c.f1340a);
            } else {
                for (byte b6 : bArr3) {
                    if (b6 < 32 || b6 > 126) {
                        k6.f3829a.warning("Metadata key=" + new String(bArr2, g1.c.f1340a) + ", value=" + Arrays.toString(bArr3) + " contains invalid ASCII characters");
                        break;
                    }
                }
                bArr[i9] = bArr2;
                bArr[i9 + 1] = bArr3;
            }
            i9 += 2;
        }
        if (i9 != i5) {
            bArr = (byte[][]) Arrays.copyOfRange(bArr, 0, i9);
        }
        for (int i11 = 0; i11 < bArr.length; i11 += 2) {
            e5.h f6 = e5.h.f(bArr[i11]);
            byte[] bArr4 = f6.c;
            if (bArr4.length != 0 && bArr4[0] != 58) {
                arrayList.add(new a4.c(f6, e5.h.f(bArr[i11 + 1])));
            }
        }
        kVar.f4322y = arrayList;
        y1 y1Var = oVar.f4354v;
        if (y1Var != null) {
            lVar.f4329n.j(y1Var, j0.f3790f, true, new Object());
        } else if (oVar.f4347n.size() >= oVar.D) {
            oVar.E.add(lVar);
            if (!oVar.f4358z) {
                oVar.f4358z = true;
                s2 s2Var = oVar.G;
                if (s2Var != null) {
                    s2Var.b();
                }
            }
            if (lVar.f3632e) {
                oVar.P.i(lVar, true);
            }
        } else {
            oVar.w(lVar);
        }
    }

    public static void n(k kVar, e5.e eVar, boolean z5, boolean z6) {
        boolean z7;
        if (!kVar.C) {
            if (kVar.I) {
                kVar.f4323z.s(eVar, (int) eVar.f1197d);
                kVar.A |= z5;
                kVar.B |= z6;
                return;
            }
            if (kVar.L != -1) {
                z7 = true;
            } else {
                z7 = false;
            }
            d0.n("streamId should be set", z7);
            kVar.G.a(z5, kVar.K, eVar, z6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, v3.j1] */
    @Override // x3.x3
    public final void b(Throwable th) {
        o(new Object(), y1.d(th), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, v3.j1] */
    @Override // x3.x3
    public final void c(boolean z5) {
        int i5;
        y1 y1Var;
        boolean z6;
        a4.a aVar;
        boolean z7 = this.f3617o;
        j0 j0Var = j0.c;
        o oVar = this.H;
        if (!z7) {
            i5 = this.L;
            y1Var = null;
            z6 = false;
            aVar = a4.a.CANCEL;
        } else {
            i5 = this.L;
            y1Var = null;
            z6 = false;
            aVar = null;
        }
        oVar.k(i5, y1Var, j0Var, z6, aVar, null);
        d0.n("status should have been reported on deframer closed", this.p);
        this.f3615m = true;
        if (this.f3618q && z5) {
            i(new Object(), y1.f3323m.g("Encountered end-of-stream mid-frame"), true);
        }
        x3.a aVar2 = this.f3616n;
        if (aVar2 != null) {
            aVar2.run();
            this.f3616n = null;
        }
    }

    @Override // x3.x3
    public final void d(int i5) {
        int i6 = this.E - i5;
        this.E = i6;
        int i7 = this.f4320w;
        if (i6 <= i7 * 0.5f) {
            int i8 = i7 - i6;
            this.D += i8;
            this.E = i6 + i8;
            this.F.N(i8, this.L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o(j1 j1Var, y1 y1Var, boolean z5) {
        if (this.C) {
            return;
        }
        this.C = true;
        if (this.I) {
            o oVar = this.H;
            LinkedList linkedList = oVar.E;
            l lVar = this.M;
            linkedList.remove(lVar);
            oVar.q(lVar);
            this.f4322y = null;
            e5.e eVar = this.f4323z;
            eVar.l(eVar.f1197d);
            this.I = false;
            j1 j1Var2 = j1Var;
            if (j1Var == null) {
                j1Var2 = new Object();
            }
            i(j1Var2, y1Var, true);
            return;
        }
        this.H.k(this.L, y1Var, j0.c, z5, a4.a.CANCEL, j1Var);
    }

    public final x p() {
        x xVar;
        synchronized (this.f4321x) {
            xVar = this.K;
        }
        return xVar;
    }

    public final void q(Runnable runnable) {
        synchronized (this.f4321x) {
            runnable.run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object, v3.j1] */
    public final void r(int i5, e5.e eVar, boolean z5) {
        String str;
        y1 g5;
        j1 j1Var;
        long j5 = eVar.f1197d;
        int i6 = this.D - (((int) j5) + i5);
        this.D = i6;
        this.E -= i5;
        if (i6 < 0) {
            this.F.y(this.L, a4.a.FLOW_CONTROL_ERROR);
            this.H.k(this.L, y1.f3323m.g("Received data size exceeded our receiving window size"), j0.c, false, null, null);
            return;
        }
        s sVar = new s(eVar);
        y1 y1Var = this.f4087r;
        boolean z6 = false;
        if (y1Var != null) {
            Charset charset = this.f4089t;
            v4 v4Var = w4.f4092a;
            d0.j(charset, "charset");
            int i7 = (int) eVar.f1197d;
            byte[] bArr = new byte[i7];
            sVar.L(bArr, 0, i7);
            this.f4087r = y1Var.a("DATA-----------------------------\n".concat(new String(bArr, charset)));
            sVar.close();
            if (this.f4087r.f3327b.length() > 1000 || z5) {
                g5 = this.f4087r;
                j1Var = this.f4088s;
            } else {
                return;
            }
        } else if (!this.f4090u) {
            g5 = y1.f3323m.g("headers not received before payload");
            j1Var = new Object();
        } else {
            int i8 = (int) j5;
            try {
                if (this.p) {
                    x3.c.f3630i.log(Level.INFO, "Received data on closed stream");
                    sVar.close();
                } else {
                    try {
                        this.f3697a.b(sVar);
                    } catch (Throwable th) {
                        try {
                            b(th);
                        } catch (Throwable th2) {
                            th = th2;
                            if (z6) {
                                sVar.close();
                            }
                            throw th;
                        }
                    }
                }
                if (z5) {
                    y1 y1Var2 = y1.f3323m;
                    if (i8 > 0) {
                        str = "Received unexpected EOS on non-empty DATA frame from server";
                    } else {
                        str = "Received unexpected EOS on empty DATA frame from server";
                    }
                    this.f4087r = y1Var2.g(str);
                    ?? obj = new Object();
                    this.f4088s = obj;
                    i(obj, this.f4087r, false);
                    return;
                }
                return;
            } catch (Throwable th3) {
                th = th3;
                z6 = true;
            }
        }
        o(j1Var, g5, false);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a6  */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, v3.j1] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object, v3.j1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s(java.util.ArrayList r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.k.s(java.util.ArrayList, boolean):void");
    }
}
