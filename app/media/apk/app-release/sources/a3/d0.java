package a3;

import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
/* loaded from: classes.dex */
public final class d0 implements f0 {

    /* renamed from: a  reason: collision with root package name */
    public final j3.f f83a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f84b = new HashMap();
    public final HashMap c;

    /* renamed from: d  reason: collision with root package name */
    public final com.google.protobuf.j f85d;

    public d0(j3.f fVar) {
        HashMap hashMap = new HashMap();
        this.c = hashMap;
        this.f85d = new com.google.protobuf.j();
        this.f83a = fVar;
        h0 h0Var = k0.f109a;
        hashMap.put(4294967556L, new j0());
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x0195, code lost:
        r17 = r2;
        r8 = r3;
        r22 = r5;
        r23 = r14;
        r26 = r15;
        r15 = r0;
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01a1, code lost:
        if (r16 == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01a8, code lost:
        if (r5 >= ((a3.i0[]) r15.c).length) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01ac, code lost:
        if (r17[r5] == null) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01af, code lost:
        if (r10 == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01b1, code lost:
        r17[r5] = java.lang.Boolean.valueOf(r22[r5]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01ba, code lost:
        r17[r5] = java.lang.Boolean.TRUE;
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01bf, code lost:
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01c2, code lost:
        if (r10 != false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01c4, code lost:
        r17[0] = java.lang.Boolean.TRUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01ce, code lost:
        if (r5 >= ((a3.i0[]) r15.c).length) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01d2, code lost:
        if (r17[r5] == null) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01d5, code lost:
        r17[r5] = java.lang.Boolean.FALSE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01d9, code lost:
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01dc, code lost:
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01e2, code lost:
        if (r9 >= ((a3.i0[]) r15.c).length) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01ec, code lost:
        if (r22[r9] == r17[r9].booleanValue()) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01ee, code lost:
        r0 = ((a3.i0[]) r15.c)[r9];
        c(r17[r9].booleanValue(), java.lang.Long.valueOf(r0.f107b), java.lang.Long.valueOf(r0.f106a), r28.getEventTime());
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x020f, code lost:
        r9 = r9 + 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x021e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARN: Type inference failed for: r1v4, types: [a3.a0, java.lang.Object] */
    @Override // a3.f0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(final android.view.KeyEvent r28, a3.e0 r29) {
        /*
            Method dump skipped, instructions count: 900
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a3.d0.a(android.view.KeyEvent, a3.e0):void");
    }

    public final void b(a0 a0Var, final e0 e0Var) {
        j3.e eVar;
        int length;
        long j5;
        byte[] bArr = null;
        if (e0Var == null) {
            eVar = null;
        } else {
            eVar = new j3.e() { // from class: a3.b0
                @Override // j3.e
                public final void a(ByteBuffer byteBuffer) {
                    boolean z5;
                    Boolean bool = Boolean.FALSE;
                    if (byteBuffer != null) {
                        byteBuffer.rewind();
                        if (byteBuffer.capacity() != 0) {
                            if (byteBuffer.get() != 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            bool = Boolean.valueOf(z5);
                        }
                    } else {
                        Log.w("KeyEmbedderResponder", "A null reply was received when sending a key event to the framework.");
                    }
                    e0.this.a(bool.booleanValue());
                }
            };
        }
        try {
            String str = a0Var.f72g;
            if (str != null) {
                bArr = str.getBytes("UTF-8");
            }
            if (bArr == null) {
                length = 0;
            } else {
                length = bArr.length;
            }
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(length + 56);
            allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
            allocateDirect.putLong(length);
            allocateDirect.putLong(a0Var.f67a);
            allocateDirect.putLong(a2.l.l(a0Var.f68b));
            allocateDirect.putLong(a0Var.c);
            allocateDirect.putLong(a0Var.f69d);
            if (a0Var.f70e) {
                j5 = 1;
            } else {
                j5 = 0;
            }
            allocateDirect.putLong(j5);
            allocateDirect.putLong(a2.l.k(a0Var.f71f));
            if (bArr != null) {
                allocateDirect.put(bArr);
            }
            this.f83a.l("flutter/keydata", allocateDirect, eVar);
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError("UTF-8 not supported");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [a3.a0, java.lang.Object] */
    public final void c(boolean z5, Long l5, Long l6, long j5) {
        ?? obj = new Object();
        obj.f67a = j5;
        obj.f68b = z5 ? 1 : 2;
        obj.f69d = l5.longValue();
        obj.c = l6.longValue();
        obj.f72g = null;
        obj.f70e = true;
        obj.f71f = 1;
        if (l6.longValue() != 0 && l5.longValue() != 0) {
            if (!z5) {
                l5 = null;
            }
            d(l6, l5);
        }
        b(obj, null);
    }

    public final void d(Long l5, Long l6) {
        HashMap hashMap = this.f84b;
        if (l6 != null) {
            if (((Long) hashMap.put(l5, l6)) != null) {
                throw new AssertionError("The key was not empty");
            }
        } else if (((Long) hashMap.remove(l5)) == null) {
            throw new AssertionError("The key was empty");
        }
    }
}
