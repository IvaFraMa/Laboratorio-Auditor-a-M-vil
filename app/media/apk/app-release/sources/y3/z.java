package y3;

import java.io.IOException;
import m2.d0;
import q.c0;
/* loaded from: classes.dex */
public final class z {

    /* renamed from: a  reason: collision with root package name */
    public final y f4383a;

    /* renamed from: b  reason: collision with root package name */
    public final a4.b f4384b;
    public int c;

    /* renamed from: d  reason: collision with root package name */
    public final x f4385d;

    public z(y yVar, e eVar) {
        d0.j(yVar, "transport");
        this.f4383a = yVar;
        this.f4384b = eVar;
        this.c = 65535;
        this.f4385d = new x(this, 0, 65535, null);
    }

    public final void a(boolean z5, x xVar, e5.e eVar, boolean z6) {
        boolean z7;
        d0.j(eVar, "source");
        int min = Math.min(xVar.c, xVar.f4382g.f4385d.c);
        e5.e eVar2 = xVar.f4377a;
        if (eVar2.f1197d > 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        int i5 = (int) eVar.f1197d;
        if (!z7 && min >= i5) {
            xVar.b(i5, eVar, z5);
        } else {
            if (!z7 && min > 0) {
                xVar.b(min, eVar, false);
            }
            eVar2.s(eVar, (int) eVar.f1197d);
            xVar.f4381f = z5 | xVar.f4381f;
        }
        if (z6) {
            try {
                this.f4384b.flush();
            } catch (IOException e6) {
                throw new RuntimeException(e6);
            }
        }
    }

    public final boolean b(int i5) {
        if (i5 >= 0) {
            int i6 = i5 - this.c;
            this.c = i5;
            for (x xVar : ((o) this.f4383a).l()) {
                xVar.a(i6);
            }
            if (i6 <= 0) {
                return false;
            }
            return true;
        }
        throw new IllegalArgumentException(c0.c("Invalid initial window size: ", i5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.google.protobuf.j, java.lang.Object] */
    public final void c(x xVar, int i5) {
        if (xVar == 0) {
            this.f4385d.a(i5);
            d();
            return;
        }
        xVar.a(i5);
        ?? obj = new Object();
        xVar.c(Math.min(xVar.c, xVar.f4382g.f4385d.c), obj);
        if (obj.f686a > 0) {
            try {
                this.f4384b.flush();
            } catch (IOException e6) {
                throw new RuntimeException(e6);
            }
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxOverflowException: LoopRegionVisitor.assignOnlyInLoop endless recursion
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:56)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:30)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:18)
        */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.protobuf.j, java.lang.Object] */
    public final void d() {
        /*
            r13 = this;
            y3.y r0 = r13.f4383a
            y3.o r0 = (y3.o) r0
            y3.x[] r1 = r0.l()
            java.util.List r2 = java.util.Arrays.asList(r1)
            java.util.Collections.shuffle(r2)
            y3.x r2 = r13.f4385d
            int r2 = r2.c
            int r3 = r1.length
        L14:
            r4 = 0
            if (r3 <= 0) goto L68
            if (r2 <= 0) goto L68
            float r5 = (float) r2
            float r6 = (float) r3
            float r5 = r5 / r6
            double r5 = (double) r5
            double r5 = java.lang.Math.ceil(r5)
            int r5 = (int) r5
            r6 = 0
            r7 = 0
        L24:
            if (r7 >= r3) goto L66
            if (r2 <= 0) goto L66
            r8 = r1[r7]
            int r9 = r8.c
            e5.e r10 = r8.f4377a
            long r11 = r10.f1197d
            int r12 = (int) r11
            int r9 = java.lang.Math.min(r9, r12)
            int r9 = java.lang.Math.max(r4, r9)
            int r11 = r8.f4379d
            int r9 = r9 - r11
            int r9 = java.lang.Math.min(r9, r5)
            int r9 = java.lang.Math.min(r2, r9)
            if (r9 <= 0) goto L4c
            int r11 = r8.f4379d
            int r11 = r11 + r9
            r8.f4379d = r11
            int r2 = r2 - r9
        L4c:
            int r9 = r8.c
            long r10 = r10.f1197d
            int r11 = (int) r10
            int r9 = java.lang.Math.min(r9, r11)
            int r9 = java.lang.Math.max(r4, r9)
            int r10 = r8.f4379d
            int r9 = r9 - r10
            if (r9 <= 0) goto L63
            int r9 = r6 + 1
            r1[r6] = r8
            r6 = r9
        L63:
            int r7 = r7 + 1
            goto L24
        L66:
            r3 = r6
            goto L14
        L68:
            com.google.protobuf.j r1 = new com.google.protobuf.j
            r1.<init>()
            y3.x[] r0 = r0.l()
            int r2 = r0.length
            r3 = 0
        L73:
            if (r3 >= r2) goto L81
            r5 = r0[r3]
            int r6 = r5.f4379d
            r5.c(r6, r1)
            r5.f4379d = r4
            int r3 = r3 + 1
            goto L73
        L81:
            int r0 = r1.f686a
            if (r0 <= 0) goto L92
            a4.b r0 = r13.f4384b     // Catch: java.io.IOException -> L8b
            r0.flush()     // Catch: java.io.IOException -> L8b
            goto L92
        L8b:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        L92:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.z.d():void");
    }
}
