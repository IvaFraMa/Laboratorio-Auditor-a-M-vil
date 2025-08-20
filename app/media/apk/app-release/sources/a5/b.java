package a5;

import i4.j;
import p4.p;
/* loaded from: classes.dex */
public final class b extends b5.e {

    /* renamed from: d  reason: collision with root package name */
    public final p f210d;

    /* renamed from: e  reason: collision with root package name */
    public final p f211e;

    public b(p pVar, j jVar, int i5, int i6) {
        super(jVar, i5, i6);
        this.f210d = pVar;
        this.f211e = pVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0051 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0052  */
    @Override // b5.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(z4.p r6, i4.e r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof a5.a
            if (r0 == 0) goto L13
            r0 = r7
            a5.a r0 = (a5.a) r0
            int r1 = r0.f209i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f209i = r1
            goto L18
        L13:
            a5.a r0 = new a5.a
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f207g
            j4.a r1 = j4.a.c
            int r2 = r0.f209i
            g4.i r3 = g4.i.f1357a
            r4 = 1
            if (r2 == 0) goto L33
            if (r2 != r4) goto L2b
            z4.p r6 = r0.f206f
            t0.a.S(r7)
            goto L47
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            t0.a.S(r7)
            r0.f206f = r6
            r0.f209i = r4
            p4.p r7 = r5.f210d
            java.lang.Object r7 = r7.g(r6, r0)
            if (r7 != r1) goto L43
            goto L44
        L43:
            r7 = r3
        L44:
            if (r7 != r1) goto L47
            return r1
        L47:
            z4.o r6 = (z4.o) r6
            z4.g r6 = r6.f4695f
            boolean r6 = r6.k()
            if (r6 == 0) goto L52
            return r3
        L52:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: a5.b.b(z4.p, i4.e):java.lang.Object");
    }

    @Override // b5.e
    public final b5.e c(j jVar, int i5, int i6) {
        return new b(this.f211e, jVar, i5, i6);
    }

    @Override // b5.e
    /* renamed from: e */
    public final String toString() {
        return "block[" + this.f210d + "] -> " + super.toString();
    }
}
