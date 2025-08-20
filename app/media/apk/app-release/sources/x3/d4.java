package x3;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class d4 implements p1 {

    /* renamed from: a  reason: collision with root package name */
    public final c4 f3655a;
    public y3.v c;

    /* renamed from: g  reason: collision with root package name */
    public final l1.b f3660g;

    /* renamed from: h  reason: collision with root package name */
    public final f6 f3661h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f3662i;

    /* renamed from: j  reason: collision with root package name */
    public int f3663j;

    /* renamed from: l  reason: collision with root package name */
    public long f3665l;

    /* renamed from: b  reason: collision with root package name */
    public int f3656b = -1;

    /* renamed from: d  reason: collision with root package name */
    public v3.o f3657d = v3.n.f3229a;

    /* renamed from: e  reason: collision with root package name */
    public final b4 f3658e = new b4(this);

    /* renamed from: f  reason: collision with root package name */
    public final ByteBuffer f3659f = ByteBuffer.allocate(5);

    /* renamed from: k  reason: collision with root package name */
    public int f3664k = -1;

    public d4(c4 c4Var, l1.b bVar, f6 f6Var) {
        m2.d0.j(c4Var, "sink");
        this.f3655a = c4Var;
        this.f3660g = bVar;
        this.f3661h = f6Var;
    }

    public static int i(InputStream inputStream, OutputStream outputStream) {
        long j5 = 0;
        boolean z5 = false;
        if (inputStream instanceof v3.b0) {
            c4.a aVar = (c4.a) ((v3.b0) inputStream);
            com.google.protobuf.b bVar = aVar.c;
            if (bVar != null) {
                int c = ((com.google.protobuf.g0) bVar).c(null);
                com.google.protobuf.b bVar2 = aVar.c;
                bVar2.getClass();
                int c6 = ((com.google.protobuf.g0) bVar2).c(null);
                Logger logger = com.google.protobuf.u.f792d;
                if (c6 > 4096) {
                    c6 = 4096;
                }
                com.google.protobuf.t tVar = new com.google.protobuf.t(outputStream, c6);
                bVar2.e(tVar);
                if (tVar.f788h > 0) {
                    tVar.P0();
                }
                aVar.c = null;
                return c;
            }
            ByteArrayInputStream byteArrayInputStream = aVar.f514e;
            if (byteArrayInputStream == null) {
                return 0;
            }
            com.google.protobuf.x xVar = c4.c.f518a;
            m2.d0.j(outputStream, "outputStream cannot be null!");
            byte[] bArr = new byte[8192];
            while (true) {
                int read = byteArrayInputStream.read(bArr);
                if (read == -1) {
                    int i5 = (int) j5;
                    aVar.f514e = null;
                    return i5;
                }
                outputStream.write(bArr, 0, read);
                j5 += read;
            }
        } else {
            int i6 = i1.g.f1462a;
            inputStream.getClass();
            outputStream.getClass();
            byte[] bArr2 = new byte[8192];
            while (true) {
                int read2 = inputStream.read(bArr2);
                if (read2 == -1) {
                    break;
                }
                outputStream.write(bArr2, 0, read2);
                j5 += read2;
            }
            if (j5 <= 2147483647L) {
                z5 = true;
            }
            m2.d0.f(z5, "Message size overflow: %s", j5);
            return (int) j5;
        }
    }

    public final void a(boolean z5, boolean z6) {
        y3.v vVar = this.c;
        this.c = null;
        ((c) this.f3655a).y(vVar, z5, z6, this.f3663j);
        this.f3663j = 0;
    }

    @Override // x3.p1
    public final void b(int i5) {
        m2.d0.n("max size already set", this.f3656b == -1);
        this.f3656b = i5;
    }

    @Override // x3.p1
    public final p1 c(v3.o oVar) {
        m2.d0.j(oVar, "Can't pass an empty compressor");
        this.f3657d = oVar;
        return this;
    }

    @Override // x3.p1
    public final void close() {
        if (!this.f3662i) {
            this.f3662i = true;
            y3.v vVar = this.c;
            if (vVar != null && vVar.c == 0) {
                this.c = null;
            }
            a(true, true);
        }
    }

    @Override // x3.p1
    public final boolean d() {
        return this.f3662i;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0081 A[LOOP:1: B:34:0x007f->B:35:0x0081, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f A[LOOP:2: B:37:0x008d->B:38:0x008f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a1 A[LOOP:3: B:40:0x009f->B:41:0x00a1, LOOP_END] */
    @Override // x3.p1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(java.io.InputStream r14) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.d4.e(java.io.InputStream):void");
    }

    public final void f(a4 a4Var, boolean z5) {
        ArrayList arrayList = a4Var.c;
        Iterator it = arrayList.iterator();
        int i5 = 0;
        while (it.hasNext()) {
            i5 += ((y3.v) it.next()).c;
        }
        int i6 = this.f3656b;
        if (i6 >= 0 && i5 > i6) {
            throw new v3.a2(v3.y1.f3321k.g(String.format(Locale.US, "message too large %d > %d", Integer.valueOf(i5), Integer.valueOf(this.f3656b))));
        }
        ByteBuffer byteBuffer = this.f3659f;
        byteBuffer.clear();
        byteBuffer.put(z5 ? (byte) 1 : (byte) 0).putInt(i5);
        this.f3660g.getClass();
        y3.v a6 = l1.b.a(5);
        a6.a(byteBuffer.array(), 0, byteBuffer.position());
        if (i5 == 0) {
            this.c = a6;
            return;
        }
        c cVar = (c) this.f3655a;
        cVar.y(a6, false, false, this.f3663j - 1);
        this.f3663j = 1;
        for (int i7 = 0; i7 < arrayList.size() - 1; i7++) {
            cVar.y((y3.v) arrayList.get(i7), false, false, 0);
        }
        this.c = (y3.v) arrayList.get(arrayList.size() - 1);
        this.f3665l = i5;
    }

    @Override // x3.p1
    public final void flush() {
        y3.v vVar = this.c;
        if (vVar != null && vVar.c > 0) {
            a(false, true);
        }
    }

    public final int g(InputStream inputStream) {
        a4 a4Var = new a4(this);
        OutputStream c = this.f3657d.c(a4Var);
        try {
            int i5 = i(inputStream, c);
            c.close();
            int i6 = this.f3656b;
            if (i6 >= 0 && i5 > i6) {
                throw new v3.a2(v3.y1.f3321k.g(String.format(Locale.US, "message too large %d > %d", Integer.valueOf(i5), Integer.valueOf(this.f3656b))));
            }
            f(a4Var, true);
            return i5;
        } catch (Throwable th) {
            c.close();
            throw th;
        }
    }

    public final void h(byte[] bArr, int i5, int i6) {
        while (i6 > 0) {
            y3.v vVar = this.c;
            if (vVar != null && vVar.f4376b == 0) {
                a(false, false);
            }
            if (this.c == null) {
                this.f3660g.getClass();
                this.c = l1.b.a(i6);
            }
            int min = Math.min(i6, this.c.f4376b);
            this.c.a(bArr, i5, min);
            i5 += min;
            i6 -= min;
        }
    }

    public final int j(InputStream inputStream, int i5) {
        if (i5 != -1) {
            this.f3665l = i5;
            int i6 = this.f3656b;
            if (i6 >= 0 && i5 > i6) {
                throw new v3.a2(v3.y1.f3321k.g(String.format(Locale.US, "message too large %d > %d", Integer.valueOf(i5), Integer.valueOf(this.f3656b))));
            }
            ByteBuffer byteBuffer = this.f3659f;
            byteBuffer.clear();
            byteBuffer.put((byte) 0).putInt(i5);
            if (this.c == null) {
                int position = byteBuffer.position() + i5;
                this.f3660g.getClass();
                this.c = l1.b.a(position);
            }
            h(byteBuffer.array(), 0, byteBuffer.position());
            return i(inputStream, this.f3658e);
        }
        a4 a4Var = new a4(this);
        int i7 = i(inputStream, a4Var);
        f(a4Var, false);
        return i7;
    }
}
