package j3;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
/* loaded from: classes.dex */
public final class s implements p {

    /* renamed from: b  reason: collision with root package name */
    public static final s f1847b = new s(r.f1845a);

    /* renamed from: a  reason: collision with root package name */
    public final r f1848a;

    public s(r rVar) {
        this.f1848a = rVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.ByteArrayOutputStream, j3.q] */
    @Override // j3.p
    public final ByteBuffer b(m mVar) {
        ?? byteArrayOutputStream = new ByteArrayOutputStream();
        r rVar = this.f1848a;
        rVar.k(byteArrayOutputStream, mVar.f1844b);
        rVar.k(byteArrayOutputStream, mVar.c);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(byteArrayOutputStream.size());
        allocateDirect.put(byteArrayOutputStream.a(), 0, byteArrayOutputStream.size());
        return allocateDirect;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.OutputStream, java.io.ByteArrayOutputStream, j3.q] */
    @Override // j3.p
    public final ByteBuffer d(Object obj) {
        ?? byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(0);
        this.f1848a.k(byteArrayOutputStream, obj);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(byteArrayOutputStream.size());
        allocateDirect.put(byteArrayOutputStream.a(), 0, byteArrayOutputStream.size());
        return allocateDirect;
    }

    @Override // j3.p
    public final m e(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.nativeOrder());
        r rVar = this.f1848a;
        Object e6 = rVar.e(byteBuffer);
        Object e7 = rVar.e(byteBuffer);
        if (!(e6 instanceof String) || byteBuffer.hasRemaining()) {
            throw new IllegalArgumentException("Method call corrupted");
        }
        return new m(0, e7, (String) e6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0010, code lost:
        if (r0 == 1) goto L8;
     */
    @Override // j3.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(java.nio.ByteBuffer r5) {
        /*
            r4 = this;
            java.nio.ByteOrder r0 = java.nio.ByteOrder.nativeOrder()
            r5.order(r0)
            byte r0 = r5.get()
            j3.r r1 = r4.f1848a
            if (r0 == 0) goto L13
            r2 = 1
            if (r0 != r2) goto L44
            goto L1e
        L13:
            java.lang.Object r0 = r1.e(r5)
            boolean r2 = r5.hasRemaining()
            if (r2 != 0) goto L1e
            return r0
        L1e:
            java.lang.Object r0 = r1.e(r5)
            java.lang.Object r2 = r1.e(r5)
            java.lang.Object r1 = r1.e(r5)
            boolean r3 = r0 instanceof java.lang.String
            if (r3 == 0) goto L44
            if (r2 == 0) goto L34
            boolean r3 = r2 instanceof java.lang.String
            if (r3 == 0) goto L44
        L34:
            boolean r5 = r5.hasRemaining()
            if (r5 != 0) goto L44
            j3.j r5 = new j3.j
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r2 = (java.lang.String) r2
            r5.<init>(r0, r2, r1)
            throw r5
        L44:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Envelope corrupted"
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: j3.s.f(java.nio.ByteBuffer):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.OutputStream, java.io.ByteArrayOutputStream, j3.q] */
    @Override // j3.p
    public final ByteBuffer g(String str, String str2) {
        ?? byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(1);
        r rVar = this.f1848a;
        rVar.k(byteArrayOutputStream, "error");
        rVar.k(byteArrayOutputStream, str);
        rVar.k(byteArrayOutputStream, null);
        rVar.k(byteArrayOutputStream, str2);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(byteArrayOutputStream.size());
        allocateDirect.put(byteArrayOutputStream.a(), 0, byteArrayOutputStream.size());
        return allocateDirect;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.OutputStream, java.io.ByteArrayOutputStream, j3.q] */
    @Override // j3.p
    public final ByteBuffer h(String str, String str2, Object obj) {
        ?? byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(1);
        r rVar = this.f1848a;
        rVar.k(byteArrayOutputStream, str);
        rVar.k(byteArrayOutputStream, str2);
        if (obj instanceof Throwable) {
            rVar.k(byteArrayOutputStream, Log.getStackTraceString((Throwable) obj));
        } else {
            rVar.k(byteArrayOutputStream, obj);
        }
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(byteArrayOutputStream.size());
        allocateDirect.put(byteArrayOutputStream.a(), 0, byteArrayOutputStream.size());
        return allocateDirect;
    }
}
