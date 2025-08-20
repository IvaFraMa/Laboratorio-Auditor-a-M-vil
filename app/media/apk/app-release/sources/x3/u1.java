package x3;

import java.io.Closeable;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import java.util.zip.ZipException;
/* loaded from: classes.dex */
public final class u1 implements Closeable {

    /* renamed from: g  reason: collision with root package name */
    public int f4054g;

    /* renamed from: h  reason: collision with root package name */
    public int f4055h;

    /* renamed from: i  reason: collision with root package name */
    public Inflater f4056i;

    /* renamed from: l  reason: collision with root package name */
    public int f4059l;

    /* renamed from: m  reason: collision with root package name */
    public int f4060m;

    /* renamed from: n  reason: collision with root package name */
    public long f4061n;
    public final o0 c = new o0();

    /* renamed from: d  reason: collision with root package name */
    public final CRC32 f4051d = new CRC32();

    /* renamed from: e  reason: collision with root package name */
    public final w f4052e = new w(this);

    /* renamed from: f  reason: collision with root package name */
    public final byte[] f4053f = new byte[512];

    /* renamed from: j  reason: collision with root package name */
    public int f4057j = 1;

    /* renamed from: k  reason: collision with root package name */
    public boolean f4058k = false;

    /* renamed from: o  reason: collision with root package name */
    public int f4062o = 0;
    public int p = 0;

    /* renamed from: q  reason: collision with root package name */
    public boolean f4063q = true;

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01d6, code lost:
        if (r4 == false) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01da, code lost:
        if (r16.f4057j != 1) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01e0, code lost:
        if (r7.g() >= 10) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01e3, code lost:
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01e4, code lost:
        r16.f4063q = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01e6, code lost:
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(byte[] r17, int r18, int r19) {
        /*
            Method dump skipped, instructions count: 512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.u1.a(byte[], int, int):int");
    }

    public final boolean b() {
        Inflater inflater = this.f4056i;
        w wVar = this.f4052e;
        if (inflater != null && wVar.g() <= 18) {
            this.f4056i.end();
            this.f4056i = null;
        }
        if (wVar.g() < 8) {
            return false;
        }
        CRC32 crc32 = this.f4051d;
        if (crc32.getValue() == (wVar.f() | (wVar.f() << 16)) && this.f4061n == (wVar.f() | (wVar.f() << 16))) {
            crc32.reset();
            this.f4057j = 1;
            return true;
        }
        throw new ZipException("Corrupt GZIP trailer");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f4058k) {
            return;
        }
        this.f4058k = true;
        this.c.close();
        Inflater inflater = this.f4056i;
        if (inflater != null) {
            inflater.end();
            this.f4056i = null;
        }
    }
}
