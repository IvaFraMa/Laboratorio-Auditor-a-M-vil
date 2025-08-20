package b5;

import g4.i;
import k4.g;
import p4.p;
import x4.v;
/* loaded from: classes.dex */
public final class c extends g implements p {

    /* renamed from: g  reason: collision with root package name */
    public int f470g;

    /* renamed from: h  reason: collision with root package name */
    public /* synthetic */ Object f471h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ a5.d f472i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ e f473j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(i4.e eVar, a5.d dVar, e eVar2) {
        super(eVar);
        this.f472i = dVar;
        this.f473j = eVar2;
    }

    @Override // k4.a
    public final i4.e b(Object obj, i4.e eVar) {
        c cVar = new c(eVar, this.f472i, this.f473j);
        cVar.f471h = obj;
        return cVar;
    }

    @Override // p4.p
    public final Object g(Object obj, Object obj2) {
        return ((c) b((v) obj, (i4.e) obj2)).i(i.f1357a);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bb A[RETURN] */
    @Override // k4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(java.lang.Object r10) {
        /*
            r9 = this;
            j4.a r0 = j4.a.c
            int r1 = r9.f470g
            g4.i r2 = g4.i.f1357a
            r3 = 1
            if (r1 == 0) goto L18
            if (r1 != r3) goto L10
            t0.a.S(r10)
            goto Lbc
        L10:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L18:
            t0.a.S(r10)
            java.lang.Object r10 = r9.f471h
            x4.v r10 = (x4.v) r10
            b5.e r1 = r9.f473j
            int r4 = r1.f478b
            r5 = -3
            r6 = -2
            if (r4 != r5) goto L28
            r4 = -2
        L28:
            b5.d r5 = new b5.d
            r7 = 0
            r5.<init>(r1, r7)
            int r8 = r1.c
            if (r4 == r6) goto L75
            r6 = -1
            if (r4 == r6) goto L60
            if (r4 == 0) goto L51
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r6) goto L4a
            if (r8 != r3) goto L44
            z4.c r6 = new z4.c
            r6.<init>(r4, r7)
            goto L8a
        L44:
            z4.m r6 = new z4.m
            r6.<init>(r4, r8, r7)
            goto L8a
        L4a:
            z4.c r4 = new z4.c
            r4.<init>(r6, r7)
        L4f:
            r6 = r4
            goto L8a
        L51:
            if (r8 != r3) goto L5a
            z4.c r4 = new z4.c
            r6 = 0
            r4.<init>(r6, r7)
            goto L4f
        L5a:
            z4.m r4 = new z4.m
            r4.<init>(r3, r8, r7)
            goto L4f
        L60:
            if (r8 != r3) goto L69
            z4.m r6 = new z4.m
            r4 = 2
            r6.<init>(r3, r4, r7)
            goto L8a
        L69:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "CONFLATED capacity cannot be used with non-default onBufferOverflow"
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
        L75:
            if (r8 != r3) goto L84
            z4.c r4 = new z4.c
            z4.f r6 = z4.g.f4686b
            r6.getClass()
            int r6 = z4.f.f4685b
            r4.<init>(r6, r7)
            goto L4f
        L84:
            z4.m r4 = new z4.m
            r4.<init>(r3, r8, r7)
            goto L4f
        L8a:
            i4.j r10 = r10.i()
            i4.j r1 = r1.f477a
            i4.j r10 = h4.i.l(r10, r1, r3)
            d5.d r1 = x4.c0.f4176a
            if (r10 == r1) goto La4
            i4.f r4 = i4.f.c
            i4.h r4 = r10.p(r4)
            if (r4 != 0) goto La4
            i4.j r10 = r10.q(r1)
        La4:
            z4.o r1 = new z4.o
            r1.<init>(r10, r6)
            r10 = 3
            r1.Q(r10, r1, r5)
            r9.f470g = r3
            a5.d r10 = r9.f472i
            java.lang.Object r10 = t0.a.u(r10, r1, r3, r9)
            if (r10 != r0) goto Lb8
            goto Lb9
        Lb8:
            r10 = r2
        Lb9:
            if (r10 != r0) goto Lbc
            return r0
        Lbc:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: b5.c.i(java.lang.Object):java.lang.Object");
    }
}
