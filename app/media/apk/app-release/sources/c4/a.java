package c4;

import com.google.protobuf.g0;
import com.google.protobuf.o1;
import com.google.protobuf.s;
import com.google.protobuf.u;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.logging.Logger;
import v3.b0;
import v3.q0;
/* loaded from: classes.dex */
public final class a extends InputStream implements b0, q0 {
    public com.google.protobuf.b c;

    /* renamed from: d  reason: collision with root package name */
    public final o1 f513d;

    /* renamed from: e  reason: collision with root package name */
    public ByteArrayInputStream f514e;

    public a(com.google.protobuf.b bVar, o1 o1Var) {
        this.c = bVar;
        this.f513d = o1Var;
    }

    @Override // java.io.InputStream
    public final int available() {
        com.google.protobuf.b bVar = this.c;
        if (bVar != null) {
            return ((g0) bVar).c(null);
        }
        ByteArrayInputStream byteArrayInputStream = this.f514e;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.available();
        }
        return 0;
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.c != null) {
            this.f514e = new ByteArrayInputStream(this.c.d());
            this.c = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.f514e;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read();
        }
        return -1;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i5, int i6) {
        com.google.protobuf.b bVar = this.c;
        if (bVar != null) {
            int c = ((g0) bVar).c(null);
            if (c == 0) {
                this.c = null;
                this.f514e = null;
                return -1;
            } else if (i6 >= c) {
                Logger logger = u.f792d;
                s sVar = new s(bArr, i5, c);
                this.c.e(sVar);
                if (sVar.K0() == 0) {
                    this.c = null;
                    this.f514e = null;
                    return c;
                }
                throw new IllegalStateException("Did not write as much data as expected.");
            } else {
                this.f514e = new ByteArrayInputStream(this.c.d());
                this.c = null;
            }
        }
        ByteArrayInputStream byteArrayInputStream = this.f514e;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read(bArr, i5, i6);
        }
        return -1;
    }
}
