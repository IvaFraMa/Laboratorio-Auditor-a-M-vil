package x3;

import java.lang.reflect.Array;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class k4 extends v3.w0 {

    /* renamed from: o  reason: collision with root package name */
    public static final Logger f3818o = Logger.getLogger(k4.class.getName());

    /* renamed from: f  reason: collision with root package name */
    public final v3.g0 f3819f;

    /* renamed from: h  reason: collision with root package name */
    public h2 f3821h;

    /* renamed from: k  reason: collision with root package name */
    public s3.h1 f3824k;

    /* renamed from: l  reason: collision with root package name */
    public v3.t f3825l;

    /* renamed from: m  reason: collision with root package name */
    public v3.t f3826m;

    /* renamed from: n  reason: collision with root package name */
    public final boolean f3827n;

    /* renamed from: g  reason: collision with root package name */
    public final HashMap f3820g = new HashMap();

    /* renamed from: i  reason: collision with root package name */
    public int f3822i = 0;

    /* renamed from: j  reason: collision with root package name */
    public boolean f3823j = true;

    public k4(v3.g0 g0Var) {
        boolean z5 = false;
        v3.t tVar = v3.t.f3272f;
        this.f3825l = tVar;
        this.f3826m = tVar;
        Logger logger = t1.f4027a;
        String str = System.getenv("GRPC_EXPERIMENTAL_XDS_DUALSTACK_ENDPOINTS");
        str = str == null ? System.getProperty("GRPC_EXPERIMENTAL_XDS_DUALSTACK_ENDPOINTS") : str;
        if (!x4.x.s(str) && Boolean.parseBoolean(str)) {
            z5 = true;
        }
        this.f3827n = z5;
        m2.d0.j(g0Var, "helper");
        this.f3819f = g0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0160, code lost:
        if (r8 == v3.t.f3271e) goto L53;
     */
    /* JADX WARN: Type inference failed for: r1v4, types: [h1.e, java.lang.Object, h1.c] */
    @Override // v3.w0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final v3.y1 a(v3.t0 r8) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.k4.a(v3.t0):v3.y1");
    }

    @Override // v3.w0
    public final void c(v3.y1 y1Var) {
        HashMap hashMap = this.f3820g;
        for (j4 j4Var : hashMap.values()) {
            j4Var.f3803a.p();
        }
        hashMap.clear();
        i(v3.t.f3271e, new i4(v3.s0.a(y1Var), 0));
    }

    @Override // v3.w0
    public final void e() {
        int i5;
        v3.f fVar;
        h2 h2Var = this.f3821h;
        if (h2Var != null && h2Var.c() && this.f3825l != v3.t.f3273g) {
            SocketAddress a6 = this.f3821h.a();
            HashMap hashMap = this.f3820g;
            boolean containsKey = hashMap.containsKey(a6);
            Logger logger = f3818o;
            if (containsKey) {
                fVar = ((j4) hashMap.get(a6)).f3803a;
            } else {
                h4 h4Var = new h4(this);
                v3.c cVar = v3.c.f3155b;
                Object[][] objArr = (Object[][]) Array.newInstance(Object.class, 0, 2);
                v3.c0[] c0VarArr = {new v3.c0(a6)};
                m2.d0.i("arraySize", 1);
                long j5 = 1 + 5 + 0;
                if (j5 > 2147483647L) {
                    i5 = Integer.MAX_VALUE;
                } else if (j5 < -2147483648L) {
                    i5 = Integer.MIN_VALUE;
                } else {
                    i5 = (int) j5;
                }
                ArrayList arrayList = new ArrayList(i5);
                Collections.addAll(arrayList, c0VarArr);
                m2.d0.d("addrs is empty", !arrayList.isEmpty());
                List unmodifiableList = Collections.unmodifiableList(new ArrayList(arrayList));
                j3.m mVar = v3.w0.c;
                int i6 = 0;
                while (true) {
                    if (i6 < objArr.length) {
                        if (mVar.equals(objArr[i6][0])) {
                            break;
                        }
                        i6++;
                    } else {
                        i6 = -1;
                        break;
                    }
                }
                if (i6 == -1) {
                    Object[][] objArr2 = (Object[][]) Array.newInstance(Object.class, objArr.length + 1, 2);
                    System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
                    i6 = objArr2.length - 1;
                    objArr = objArr2;
                }
                Object[] objArr3 = new Object[2];
                objArr3[0] = mVar;
                objArr3[1] = h4Var;
                objArr[i6] = objArr3;
                final v3.f j6 = this.f3819f.j(new v3.r0(unmodifiableList, cVar, objArr, 0));
                if (j6 != null) {
                    j4 j4Var = new j4(j6, h4Var);
                    h4Var.f3774b = j4Var;
                    hashMap.put(a6, j4Var);
                    if (j6.d().f3156a.get(v3.w0.f3301d) == null) {
                        h4Var.f3773a = v3.u.a(v3.t.f3270d);
                    }
                    j6.r(new v3.v0() { // from class: x3.g4
                        @Override // v3.v0
                        public final void a(v3.u uVar) {
                            v3.f fVar2;
                            int i7;
                            int i8;
                            k4 k4Var = k4.this;
                            k4Var.getClass();
                            v3.t tVar = uVar.f3279a;
                            HashMap hashMap2 = k4Var.f3820g;
                            v3.f fVar3 = j6;
                            j4 j4Var2 = (j4) hashMap2.get((SocketAddress) fVar3.b().f3158a.get(0));
                            if (j4Var2 != null && (fVar2 = j4Var2.f3803a) == fVar3 && tVar != v3.t.f3273g) {
                                v3.t tVar2 = v3.t.f3272f;
                                v3.g0 g0Var = k4Var.f3819f;
                                if (tVar == tVar2) {
                                    g0Var.r();
                                }
                                j4.a(j4Var2, tVar);
                                v3.t tVar3 = k4Var.f3825l;
                                v3.t tVar4 = v3.t.f3271e;
                                v3.t tVar5 = v3.t.c;
                                if (tVar3 == tVar4 || k4Var.f3826m == tVar4) {
                                    if (tVar != tVar5) {
                                        if (tVar == tVar2) {
                                            k4Var.e();
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                int ordinal = tVar.ordinal();
                                if (ordinal != 0) {
                                    if (ordinal != 1) {
                                        if (ordinal != 2) {
                                            if (ordinal == 3) {
                                                k4Var.f3821h.d();
                                                k4Var.f3825l = tVar2;
                                                k4Var.i(tVar2, new y2(k4Var, k4Var));
                                                return;
                                            }
                                            throw new IllegalArgumentException("Unsupported state:" + tVar);
                                        }
                                        if (k4Var.f3821h.c() && ((j4) hashMap2.get(k4Var.f3821h.a())).f3803a == fVar3 && k4Var.f3821h.b()) {
                                            k4Var.g();
                                            k4Var.e();
                                        }
                                        h2 h2Var2 = k4Var.f3821h;
                                        if (h2Var2 != null && !h2Var2.c()) {
                                            int size = hashMap2.size();
                                            List list = (List) k4Var.f3821h.f3770b;
                                            if (list != null) {
                                                i7 = list.size();
                                            } else {
                                                i7 = 0;
                                            }
                                            if (size >= i7) {
                                                for (j4 j4Var3 : hashMap2.values()) {
                                                    if (!j4Var3.f3805d) {
                                                        return;
                                                    }
                                                }
                                                k4Var.f3825l = tVar4;
                                                k4Var.i(tVar4, new i4(v3.s0.a(uVar.f3280b), 0));
                                                int i9 = k4Var.f3822i + 1;
                                                k4Var.f3822i = i9;
                                                List list2 = (List) k4Var.f3821h.f3770b;
                                                if (list2 != null) {
                                                    i8 = list2.size();
                                                } else {
                                                    i8 = 0;
                                                }
                                                if (i9 >= i8 || k4Var.f3823j) {
                                                    k4Var.f3823j = false;
                                                    k4Var.f3822i = 0;
                                                    g0Var.r();
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    k4Var.g();
                                    for (j4 j4Var4 : hashMap2.values()) {
                                        if (!j4Var4.f3803a.equals(fVar2)) {
                                            j4Var4.f3803a.p();
                                        }
                                    }
                                    hashMap2.clear();
                                    v3.t tVar6 = v3.t.f3270d;
                                    j4.a(j4Var2, tVar6);
                                    hashMap2.put((SocketAddress) fVar2.b().f3158a.get(0), j4Var2);
                                    k4Var.f3821h.e((SocketAddress) fVar3.b().f3158a.get(0));
                                    k4Var.f3825l = tVar6;
                                    k4Var.j(j4Var2);
                                    return;
                                }
                                k4Var.f3825l = tVar5;
                                k4Var.i(tVar5, new i4(v3.s0.f3266e, 0));
                            }
                        }
                    });
                    fVar = j6;
                } else {
                    logger.warning("Was not able to create subchannel for " + a6);
                    throw new IllegalStateException("Can't create subchannel");
                }
            }
            int ordinal = ((j4) hashMap.get(a6)).f3804b.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        if (ordinal == 3) {
                            fVar.o();
                            j4.a((j4) hashMap.get(a6), v3.t.c);
                        } else {
                            return;
                        }
                    } else {
                        this.f3821h.b();
                        e();
                        return;
                    }
                } else {
                    logger.warning("Requesting a connection even though we have a READY subchannel");
                    return;
                }
            } else if (!this.f3827n) {
                fVar.o();
                return;
            }
            h();
        }
    }

    @Override // v3.w0
    public final void f() {
        Level level = Level.FINE;
        HashMap hashMap = this.f3820g;
        f3818o.log(level, "Shutting down, currently have {} subchannels created", Integer.valueOf(hashMap.size()));
        v3.t tVar = v3.t.f3273g;
        this.f3825l = tVar;
        this.f3826m = tVar;
        g();
        for (j4 j4Var : hashMap.values()) {
            j4Var.f3803a.p();
        }
        hashMap.clear();
    }

    public final void g() {
        s3.h1 h1Var = this.f3824k;
        if (h1Var != null) {
            h1Var.a();
            this.f3824k = null;
        }
    }

    public final void h() {
        if (this.f3827n) {
            s3.h1 h1Var = this.f3824k;
            if (h1Var == null || !h1Var.d()) {
                v3.g0 g0Var = this.f3819f;
                this.f3824k = g0Var.n().c(new v0(8, this), 250L, TimeUnit.MILLISECONDS, g0Var.m());
            }
        }
    }

    public final void i(v3.t tVar, v3.u0 u0Var) {
        if (tVar == this.f3826m && (tVar == v3.t.f3272f || tVar == v3.t.c)) {
            return;
        }
        this.f3826m = tVar;
        this.f3819f.s(tVar, u0Var);
    }

    public final void j(j4 j4Var) {
        v3.t tVar = j4Var.f3804b;
        v3.t tVar2 = v3.t.f3270d;
        if (tVar != tVar2) {
            return;
        }
        v3.u uVar = j4Var.c.f3773a;
        v3.t tVar3 = uVar.f3279a;
        if (tVar3 == tVar2) {
            i(tVar2, new i4(v3.s0.b(j4Var.f3803a, null), 1));
            return;
        }
        v3.t tVar4 = v3.t.f3271e;
        if (tVar3 == tVar4) {
            i(tVar4, new i4(v3.s0.a(uVar.f3280b), 0));
        } else if (this.f3826m != tVar4) {
            i(tVar3, new i4(v3.s0.f3266e, 0));
        }
    }
}
