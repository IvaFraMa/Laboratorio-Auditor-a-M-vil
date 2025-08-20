package v3;

import java.util.concurrent.atomic.AtomicReferenceArray;
/* loaded from: classes.dex */
public final class n1 {

    /* renamed from: a  reason: collision with root package name */
    public final m1 f3233a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3234b;
    public final String c;

    /* renamed from: d  reason: collision with root package name */
    public final l1 f3235d;

    /* renamed from: e  reason: collision with root package name */
    public final l1 f3236e;

    /* renamed from: f  reason: collision with root package name */
    public final Object f3237f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f3238g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f3239h;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f3240i;

    public n1(m1 m1Var, String str, l1 l1Var, l1 l1Var2, boolean z5) {
        String substring;
        new AtomicReferenceArray(2);
        m2.d0.j(m1Var, "type");
        this.f3233a = m1Var;
        m2.d0.j(str, "fullMethodName");
        this.f3234b = str;
        int lastIndexOf = str.lastIndexOf(47);
        if (lastIndexOf == -1) {
            substring = null;
        } else {
            substring = str.substring(0, lastIndexOf);
        }
        this.c = substring;
        m2.d0.j(l1Var, "requestMarshaller");
        this.f3235d = l1Var;
        m2.d0.j(l1Var2, "responseMarshaller");
        this.f3236e = l1Var2;
        this.f3237f = null;
        this.f3238g = false;
        this.f3239h = false;
        this.f3240i = z5;
    }

    public static String a(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        m2.d0.j(str, "fullServiceName");
        sb.append(str);
        sb.append("/");
        m2.d0.j(str2, "methodName");
        sb.append(str2);
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [v3.k1, java.lang.Object] */
    public static k1 b() {
        ?? obj = new Object();
        obj.f3220a = null;
        obj.f3221b = null;
        return obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005a A[Catch: IOException -> 0x004a, TryCatch #0 {IOException -> 0x004a, blocks: (B:11:0x0025, B:13:0x002a, B:17:0x0034, B:19:0x003e, B:21:0x0046, B:29:0x005a, B:32:0x0064, B:34:0x0068, B:35:0x006d, B:36:0x008d, B:26:0x004d, B:38:0x0090), top: B:61:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0068 A[Catch: IOException -> 0x004a, TryCatch #0 {IOException -> 0x004a, blocks: (B:11:0x0025, B:13:0x002a, B:17:0x0034, B:19:0x003e, B:21:0x0046, B:29:0x005a, B:32:0x0064, B:34:0x0068, B:35:0x006d, B:36:0x008d, B:26:0x004d, B:38:0x0090), top: B:61:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006d A[Catch: IOException -> 0x004a, TryCatch #0 {IOException -> 0x004a, blocks: (B:11:0x0025, B:13:0x002a, B:17:0x0034, B:19:0x003e, B:21:0x0046, B:29:0x005a, B:32:0x0064, B:34:0x0068, B:35:0x006d, B:36:0x008d, B:26:0x004d, B:38:0x0090), top: B:61:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c8 A[Catch: q0 -> 0x00dc, TryCatch #2 {q0 -> 0x00dc, blocks: (B:49:0x00b5, B:51:0x00c8, B:53:0x00cd, B:54:0x00db), top: B:64:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cd A[Catch: q0 -> 0x00dc, TryCatch #2 {q0 -> 0x00dc, blocks: (B:49:0x00b5, B:51:0x00c8, B:53:0x00cd, B:54:0x00db), top: B:64:0x00b5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.protobuf.b c(java.io.InputStream r8) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v3.n1.c(java.io.InputStream):com.google.protobuf.b");
    }

    public final c4.a d(Object obj) {
        c4.b bVar = (c4.b) this.f3235d;
        bVar.getClass();
        return new c4.a((com.google.protobuf.b) obj, bVar.f516a);
    }

    public final String toString() {
        g1.f C = m2.d0.C(this);
        C.b(this.f3234b, "fullMethodName");
        C.b(this.f3233a, "type");
        C.c("idempotent", this.f3238g);
        C.c("safe", this.f3239h);
        C.c("sampledToLocalTracing", this.f3240i);
        C.b(this.f3235d, "requestMarshaller");
        C.b(this.f3236e, "responseMarshaller");
        C.b(this.f3237f, "schemaDescriptor");
        C.f1346d = true;
        return C.toString();
    }
}
