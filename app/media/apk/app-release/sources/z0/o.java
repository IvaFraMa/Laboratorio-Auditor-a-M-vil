package z0;

import android.content.Context;
import android.os.Looper;
/* loaded from: classes.dex */
public abstract class o {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f4401a = false;

    /* renamed from: b  reason: collision with root package name */
    public static int f4402b = 1;
    public static String c;

    /* renamed from: d  reason: collision with root package name */
    public static int f4403d;

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0068, code lost:
        if (r3 == null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String b() {
        /*
            java.lang.String r0 = "/proc/"
            java.lang.String r1 = z0.o.c
            if (r1 != 0) goto L6d
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 28
            if (r1 < r2) goto L13
            java.lang.String r0 = a3.k.l()
            z0.o.c = r0
            goto L6d
        L13:
            int r1 = z0.o.f4403d
            if (r1 != 0) goto L1d
            int r1 = android.os.Process.myPid()
            z0.o.f4403d = r1
        L1d:
            r2 = 0
            if (r1 > 0) goto L21
            goto L6b
        L21:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L58 java.io.IOException -> L5a
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L58 java.io.IOException -> L5a
            r3.append(r1)     // Catch: java.lang.Throwable -> L58 java.io.IOException -> L5a
            java.lang.String r0 = "/cmdline"
            r3.append(r0)     // Catch: java.lang.Throwable -> L58 java.io.IOException -> L5a
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L58 java.io.IOException -> L5a
            android.os.StrictMode$ThreadPolicy r1 = android.os.StrictMode.allowThreadDiskReads()     // Catch: java.lang.Throwable -> L58 java.io.IOException -> L5a
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L5c
            java.io.FileReader r4 = new java.io.FileReader     // Catch: java.lang.Throwable -> L5c
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L5c
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L5c
            android.os.StrictMode.setThreadPolicy(r1)     // Catch: java.lang.Throwable -> L58 java.io.IOException -> L5a
            java.lang.String r0 = r3.readLine()     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L54
            t0.a.k(r0)     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L54
            java.lang.String r2 = r0.trim()     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L54
        L4e:
            r3.close()     // Catch: java.io.IOException -> L6b
            goto L6b
        L52:
            r0 = move-exception
            goto L56
        L54:
            goto L68
        L56:
            r2 = r3
            goto L61
        L58:
            r0 = move-exception
            goto L61
        L5a:
            goto L67
        L5c:
            r0 = move-exception
            android.os.StrictMode.setThreadPolicy(r1)     // Catch: java.lang.Throwable -> L58 java.io.IOException -> L5a
            throw r0     // Catch: java.lang.Throwable -> L58 java.io.IOException -> L5a
        L61:
            if (r2 == 0) goto L66
            r2.close()     // Catch: java.io.IOException -> L66
        L66:
            throw r0
        L67:
            r3 = r2
        L68:
            if (r3 == 0) goto L6b
            goto L4e
        L6b:
            z0.o.c = r2
        L6d:
            java.lang.String r0 = z0.o.c
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.o.b():java.lang.String");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:19|(1:21)(1:47)|22|23|(1:(10:26|(1:(1:29))|30|31|(1:33)|34|35|(1:37)|38|39)(2:44|45))|46|30|31|(0)|34|35|(0)|38|39) */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006d, code lost:
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0084, code lost:
        android.util.Log.e("o", "Failed to retrieve renderer type or log initialization.", r6);
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006a A[Catch: all -> 0x0023, RemoteException -> 0x006d, TryCatch #2 {RemoteException -> 0x006d, blocks: (B:33:0x0057, B:35:0x006a, B:38:0x006f), top: B:63:0x0057, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009e A[Catch: all -> 0x0023, TRY_LEAVE, TryCatch #1 {, blocks: (B:6:0x0007, B:9:0x001d, B:15:0x0028, B:16:0x002c, B:18:0x0032, B:23:0x0045, B:26:0x004c, B:33:0x0057, B:35:0x006a, B:38:0x006f, B:41:0x008b, B:43:0x009e, B:40:0x0084, B:32:0x0056, B:21:0x003d, B:48:0x00a7, B:49:0x00ae, B:50:0x00af, B:51:0x00b4, B:53:0x00b6, B:56:0x00ba, B:57:0x00bf), top: B:62:0x0005, inners: #0, #2, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized int c(android.content.Context r6, int r7, a3.e0 r8) {
        /*
            java.lang.Class<z0.o> r0 = z0.o.class
            monitor-enter(r0)
            java.lang.String r1 = "Context is null"
            if (r6 == 0) goto Lba
            java.lang.String r1 = "o"
            java.lang.String r2 = o3.e0.u(r7)     // Catch: java.lang.Throwable -> L23
            java.lang.String r3 = "preferredRenderer: "
            java.lang.String r2 = r3.concat(r2)     // Catch: java.lang.Throwable -> L23
            android.util.Log.d(r1, r2)     // Catch: java.lang.Throwable -> L23
            boolean r1 = z0.o.f4401a     // Catch: java.lang.Throwable -> L23
            r2 = 0
            if (r1 == 0) goto L28
            if (r8 == 0) goto L26
            int r6 = z0.o.f4402b     // Catch: java.lang.Throwable -> L23
            r8.b(r6)     // Catch: java.lang.Throwable -> L23
            goto L26
        L23:
            r6 = move-exception
            goto Lc0
        L26:
            monitor-exit(r0)
            return r2
        L28:
            a1.n r1 = h4.i.E(r6, r7)     // Catch: java.lang.Throwable -> L23 l0.f -> Lb5
            a1.h r3 = r1.e()     // Catch: java.lang.Throwable -> L23 android.os.RemoteException -> La5
            if (r3 == 0) goto La7
            t0.a.f2914g = r3     // Catch: java.lang.Throwable -> L23 android.os.RemoteException -> La5
            y0.s r3 = r1.g()     // Catch: java.lang.Throwable -> L23 android.os.RemoteException -> La5
            y0.s r4 = t0.a.f2915h     // Catch: java.lang.Throwable -> L23 android.os.RemoteException -> La5
            if (r4 == 0) goto L3d
            goto L44
        L3d:
            java.lang.String r4 = "delegate must not be null"
            t0.a.j(r3, r4)     // Catch: java.lang.Throwable -> L23 android.os.RemoteException -> La5
            t0.a.f2915h = r3     // Catch: java.lang.Throwable -> L23 android.os.RemoteException -> La5
        L44:
            r3 = 1
            z0.o.f4401a = r3     // Catch: java.lang.Throwable -> L23
            r4 = 2
            if (r7 == 0) goto L51
            if (r7 == 0) goto L55
            int r7 = r7 - r3
            if (r7 == 0) goto L57
            if (r7 == r3) goto L53
        L51:
            r3 = 0
            goto L57
        L53:
            r3 = 2
            goto L57
        L55:
            r6 = 0
            throw r6     // Catch: java.lang.Throwable -> L23
        L57:
            android.os.Parcel r7 = r1.c()     // Catch: java.lang.Throwable -> L23 android.os.RemoteException -> L6d
            r5 = 9
            android.os.Parcel r7 = r1.b(r7, r5)     // Catch: java.lang.Throwable -> L23 android.os.RemoteException -> L6d
            int r5 = r7.readInt()     // Catch: java.lang.Throwable -> L23 android.os.RemoteException -> L6d
            r7.recycle()     // Catch: java.lang.Throwable -> L23 android.os.RemoteException -> L6d
            if (r5 != r4) goto L6f
            z0.o.f4402b = r4     // Catch: java.lang.Throwable -> L23 android.os.RemoteException -> L6d
            goto L6f
        L6d:
            r6 = move-exception
            goto L84
        L6f:
            u0.b r7 = new u0.b     // Catch: java.lang.Throwable -> L23 android.os.RemoteException -> L6d
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L23 android.os.RemoteException -> L6d
            android.os.Parcel r6 = r1.c()     // Catch: java.lang.Throwable -> L23 android.os.RemoteException -> L6d
            y0.p.d(r6, r7)     // Catch: java.lang.Throwable -> L23 android.os.RemoteException -> L6d
            r6.writeInt(r3)     // Catch: java.lang.Throwable -> L23 android.os.RemoteException -> L6d
            r7 = 10
            r1.d(r6, r7)     // Catch: java.lang.Throwable -> L23 android.os.RemoteException -> L6d
            goto L8b
        L84:
            java.lang.String r7 = "o"
            java.lang.String r1 = "Failed to retrieve renderer type or log initialization."
            android.util.Log.e(r7, r1, r6)     // Catch: java.lang.Throwable -> L23
        L8b:
            java.lang.String r6 = "o"
            int r7 = z0.o.f4402b     // Catch: java.lang.Throwable -> L23
            java.lang.String r7 = o3.e0.u(r7)     // Catch: java.lang.Throwable -> L23
            java.lang.String r1 = "loadedRenderer: "
            java.lang.String r7 = r1.concat(r7)     // Catch: java.lang.Throwable -> L23
            android.util.Log.d(r6, r7)     // Catch: java.lang.Throwable -> L23
            if (r8 == 0) goto La3
            int r6 = z0.o.f4402b     // Catch: java.lang.Throwable -> L23
            r8.b(r6)     // Catch: java.lang.Throwable -> L23
        La3:
            monitor-exit(r0)
            return r2
        La5:
            r6 = move-exception
            goto Laf
        La7:
            java.lang.NullPointerException r6 = new java.lang.NullPointerException     // Catch: java.lang.Throwable -> L23 android.os.RemoteException -> La5
            java.lang.String r7 = "null reference"
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L23 android.os.RemoteException -> La5
            throw r6     // Catch: java.lang.Throwable -> L23 android.os.RemoteException -> La5
        Laf:
            g4.h r7 = new g4.h     // Catch: java.lang.Throwable -> L23
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L23
            throw r7     // Catch: java.lang.Throwable -> L23
        Lb5:
            r6 = move-exception
            int r6 = r6.c     // Catch: java.lang.Throwable -> L23
            monitor-exit(r0)
            return r6
        Lba:
            java.lang.NullPointerException r6 = new java.lang.NullPointerException     // Catch: java.lang.Throwable -> L23
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L23
            throw r6     // Catch: java.lang.Throwable -> L23
        Lc0:
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.o.c(android.content.Context, int, a3.e0):int");
    }

    public abstract com.google.android.gms.common.internal.a a(Context context, Looper looper, o0.e eVar, m0.a aVar, m0.f fVar, m0.g gVar);
}
