package t0;

import a1.h;
import a2.l;
import a2.r;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowMetrics;
import c5.d;
import c5.x;
import com.google.protobuf.f2;
import e5.n;
import h4.i;
import i4.e;
import i4.f;
import i4.g;
import i4.j;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.logging.Logger;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import k4.c;
import m2.h2;
import m2.k0;
import o.m;
import o.o;
import o.v;
import o3.d0;
import p1.u;
import q.c0;
import u1.j0;
import x1.b0;
import x1.p;
import x1.q;
import y0.s;
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static Context f2909a;

    /* renamed from: b  reason: collision with root package name */
    public static Boolean f2910b;
    public static long c;

    /* renamed from: d  reason: collision with root package name */
    public static Method f2911d;

    /* renamed from: e  reason: collision with root package name */
    public static Method f2912e;

    /* renamed from: f  reason: collision with root package name */
    public static Method f2913f;

    /* renamed from: g  reason: collision with root package name */
    public static h f2914g;

    /* renamed from: h  reason: collision with root package name */
    public static s f2915h;

    public static h2 A(h2 h2Var) {
        h2 z5 = h2Var.N().z("__previous_value__");
        return I(z5) ? A(z5) : z5;
    }

    public static final x B(Object obj) {
        if (obj != d.f530a) {
            i.e(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
            return (x) obj;
        }
        throw new IllegalStateException("Does not contain segment".toString());
    }

    public static void C(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    public static e D(e eVar) {
        c cVar;
        e eVar2;
        i.g(eVar, "<this>");
        if (eVar instanceof c) {
            cVar = (c) eVar;
        } else {
            cVar = null;
        }
        if (cVar != null) {
            e eVar3 = cVar.f1879e;
            if (eVar3 == null) {
                j jVar = cVar.f1878d;
                i.d(jVar);
                g gVar = (g) jVar.p(f.c);
                if (gVar != null) {
                    eVar2 = new c5.h((x4.s) gVar, cVar);
                } else {
                    eVar2 = cVar;
                }
                cVar.f1879e = eVar2;
                return eVar2;
            }
            return eVar3;
        }
        return eVar;
    }

    public static final boolean E(AssertionError assertionError) {
        String message;
        Logger logger = e5.i.f1201a;
        if (assertionError.getCause() == null || (message = assertionError.getMessage()) == null || w4.d.J(message, "getsockname failed", false, 2) < 0) {
            return false;
        }
        return true;
    }

    public static final boolean F(Object obj) {
        if (obj == d.f530a) {
            return true;
        }
        return false;
    }

    public static boolean G(q qVar) {
        if (!(qVar instanceof p) && !H(qVar)) {
            if (qVar instanceof x1.h) {
                x1.h hVar = (x1.h) qVar;
                if (hVar.f3429b == 2) {
                    for (q qVar2 : Collections.unmodifiableList(hVar.f3428a)) {
                        if ((qVar2 instanceof p) || H(qVar2)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static boolean H(q qVar) {
        if (qVar instanceof x1.h) {
            x1.h hVar = (x1.h) qVar;
            Iterator it = hVar.f3428a.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((q) it.next()) instanceof x1.h) {
                        break;
                    }
                } else if (hVar.e()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean I(h2 h2Var) {
        h2 z5 = h2Var == null ? null : h2Var.N().z("__type__");
        return z5 != null && "server_timestamp".equals(z5.P());
    }

    public static final Object J(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static byte[] K(InputStream inputStream, int i5) {
        byte[] bArr = new byte[i5];
        int i6 = 0;
        while (i6 < i5) {
            int read = inputStream.read(bArr, i6, i5 - i6);
            if (read >= 0) {
                i6 += read;
            } else {
                throw new IllegalStateException(c0.c("Not enough bytes to read: ", i5));
            }
        }
        return bArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
        if (r0.finished() == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0062, code lost:
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006a, code lost:
        throw new java.lang.IllegalStateException("Inflater did not finish");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] L(java.io.FileInputStream r8, int r9, int r10) {
        /*
            java.util.zip.Inflater r0 = new java.util.zip.Inflater
            r0.<init>()
            byte[] r1 = new byte[r10]     // Catch: java.lang.Throwable -> L2e
            r2 = 2048(0x800, float:2.87E-42)
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L2e
            r3 = 0
            r4 = 0
            r5 = 0
        Le:
            boolean r6 = r0.finished()     // Catch: java.lang.Throwable -> L2e
            if (r6 != 0) goto L57
            boolean r6 = r0.needsDictionary()     // Catch: java.lang.Throwable -> L2e
            if (r6 != 0) goto L57
            if (r4 >= r9) goto L57
            int r6 = r8.read(r2)     // Catch: java.lang.Throwable -> L2e
            if (r6 < 0) goto L3b
            r0.setInput(r2, r3, r6)     // Catch: java.lang.Throwable -> L2e
            int r7 = r10 - r5
            int r7 = r0.inflate(r1, r5, r7)     // Catch: java.lang.Throwable -> L2e java.util.zip.DataFormatException -> L30
            int r5 = r5 + r7
            int r4 = r4 + r6
            goto Le
        L2e:
            r8 = move-exception
            goto L8a
        L30:
            r8 = move-exception
            java.lang.String r8 = r8.getMessage()     // Catch: java.lang.Throwable -> L2e
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2e
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L2e
            throw r9     // Catch: java.lang.Throwable -> L2e
        L3b:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2e
            r8.<init>()     // Catch: java.lang.Throwable -> L2e
            java.lang.String r10 = "Invalid zip data. Stream ended after $totalBytesRead bytes. Expected "
            r8.append(r10)     // Catch: java.lang.Throwable -> L2e
            r8.append(r9)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r9 = " bytes"
            r8.append(r9)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L2e
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2e
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L2e
            throw r9     // Catch: java.lang.Throwable -> L2e
        L57:
            if (r4 != r9) goto L6b
            boolean r8 = r0.finished()     // Catch: java.lang.Throwable -> L2e
            if (r8 == 0) goto L63
            r0.end()
            return r1
        L63:
            java.lang.String r8 = "Inflater did not finish"
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2e
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L2e
            throw r9     // Catch: java.lang.Throwable -> L2e
        L6b:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2e
            r8.<init>()     // Catch: java.lang.Throwable -> L2e
            java.lang.String r10 = "Didn't read enough bytes during decompression. expected="
            r8.append(r10)     // Catch: java.lang.Throwable -> L2e
            r8.append(r9)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r9 = " actual="
            r8.append(r9)     // Catch: java.lang.Throwable -> L2e
            r8.append(r4)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L2e
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2e
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L2e
            throw r9     // Catch: java.lang.Throwable -> L2e
        L8a:
            r0.end()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: t0.a.L(java.io.FileInputStream, int, int):byte[]");
    }

    public static long M(InputStream inputStream, int i5) {
        byte[] K = K(inputStream, i5);
        long j5 = 0;
        for (int i6 = 0; i6 < i5; i6++) {
            j5 += (K[i6] & 255) << (i6 * 8);
        }
        return j5;
    }

    public static final int N(n nVar, int i5) {
        int i6;
        i.g(nVar, "<this>");
        int i7 = i5 + 1;
        int length = nVar.f1214g.length;
        int[] iArr = nVar.f1215h;
        i.g(iArr, "<this>");
        int i8 = length - 1;
        int i9 = 0;
        while (true) {
            if (i9 <= i8) {
                i6 = (i9 + i8) >>> 1;
                int i10 = iArr[i6];
                if (i10 < i7) {
                    i9 = i6 + 1;
                } else if (i10 <= i7) {
                    break;
                } else {
                    i8 = i6 - 1;
                }
            } else {
                i6 = (-i9) - 1;
                break;
            }
        }
        if (i6 < 0) {
            return ~i6;
        }
        return i6;
    }

    public static void O(d0 d0Var, Exception exc) {
        n3.g gVar = (n3.g) d0Var;
        gVar.e(new o3.s("firebase_firestore", exc.getMessage(), s(exc)));
    }

    public static final e5.b P(Socket socket) {
        Logger logger = e5.i.f1201a;
        e5.p pVar = new e5.p(socket);
        OutputStream outputStream = socket.getOutputStream();
        i.f(outputStream, "getOutputStream()");
        return new e5.b(pVar, new e5.b(outputStream, pVar));
    }

    public static int Q(int i5) {
        return (int) (Integer.rotateLeft((int) (i5 * (-862048943)), 15) * 461845907);
    }

    public static final e5.c R(Socket socket) {
        Logger logger = e5.i.f1201a;
        e5.p pVar = new e5.p(socket);
        InputStream inputStream = socket.getInputStream();
        i.f(inputStream, "getInputStream()");
        return new e5.c(pVar, new e5.c(inputStream, pVar));
    }

    public static final void S(Object obj) {
        if (obj instanceof g4.d) {
            throw ((g4.d) obj).c;
        }
    }

    public static boolean T(View view, u3.b bVar) {
        if (view == null) {
            return false;
        }
        if (bVar.f(view)) {
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                if (T(viewGroup.getChildAt(i5), bVar)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String U(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }

    public static void V(Object obj, String str, boolean z5) {
        if (z5) {
            return;
        }
        throw new RuntimeException(x4.x.t(str, obj));
    }

    public static void W(Parcel parcel, int i5, Float f6) {
        if (f6 == null) {
            return;
        }
        i0(parcel, i5, 4);
        parcel.writeFloat(f6.floatValue());
    }

    public static void X(Parcel parcel, int i5, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int f02 = f0(parcel, i5);
        parcel.writeStrongBinder(iBinder);
        h0(parcel, f02);
    }

    public static void Y(h2 h2Var, y1.b bVar) {
        long j5;
        long j6;
        double M;
        int i5;
        switch (c0.d(h2Var.R())) {
            case 0:
                j5 = 5;
                bVar.I(j5);
                return;
            case 1:
                bVar.I(10);
                if (h2Var.H()) {
                    j6 = 1;
                } else {
                    j6 = 0;
                }
                bVar.I(j6);
                return;
            case 2:
                bVar.I(15);
                M = h2Var.M();
                bVar.G(M);
                return;
            case 3:
                M = h2Var.K();
                if (Double.isNaN(M)) {
                    i5 = 13;
                    j5 = i5;
                    bVar.I(j5);
                    return;
                }
                bVar.I(15);
                if (M == -0.0d) {
                    M = 0.0d;
                }
                bVar.G(M);
                return;
            case 4:
                f2 Q = h2Var.Q();
                bVar.I(20);
                bVar.I(Q.z());
                j6 = Q.y();
                bVar.I(j6);
                return;
            case 5:
                String P = h2Var.P();
                bVar.I(25);
                bVar.J(P);
                bVar.I(2L);
                return;
            case 6:
                bVar.I(30);
                bVar.F(h2Var.I());
                bVar.I(2L);
                return;
            case 7:
                String O = h2Var.O();
                bVar.I(37);
                a2.p l5 = a2.p.l(O);
                int size = l5.c.size();
                for (int i6 = 5; i6 < size; i6++) {
                    String g5 = l5.g(i6);
                    bVar.I(60);
                    bVar.J(g5);
                }
                return;
            case 8:
                y2.b L = h2Var.L();
                bVar.I(45);
                bVar.G(L.y());
                M = L.z();
                bVar.G(M);
                return;
            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                m2.e G = h2Var.G();
                bVar.I(50);
                for (h2 h2Var2 : G.a()) {
                    Y(h2Var2, bVar);
                }
                bVar.I(2L);
                return;
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                h2 h2Var3 = r.f53a;
                if (r.f55d.equals(h2Var.N().y().get("__type__"))) {
                    i5 = Integer.MAX_VALUE;
                    j5 = i5;
                    bVar.I(j5);
                    return;
                }
                boolean j7 = r.j(h2Var);
                k0 N = h2Var.N();
                if (j7) {
                    Map y5 = N.y();
                    bVar.I(53);
                    int A = ((h2) y5.get("value")).G().A();
                    bVar.I(15);
                    bVar.I(A);
                    bVar.I(25);
                    bVar.J("value");
                    Y((h2) y5.get("value"), bVar);
                    return;
                }
                bVar.I(55);
                for (Map.Entry entry : N.y().entrySet()) {
                    bVar.I(25);
                    bVar.J((String) entry.getKey());
                    Y((h2) entry.getValue(), bVar);
                }
                bVar.I(2L);
                return;
            default:
                throw new IllegalArgumentException("unknown index value type ".concat(l.B(h2Var.R())));
        }
    }

    public static void Z(Parcel parcel, int i5, Parcelable parcelable, int i6) {
        if (parcelable == null) {
            return;
        }
        int f02 = f0(parcel, i5);
        parcelable.writeToParcel(parcel, i6);
        h0(parcel, f02);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v7, types: [x1.q] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v9, types: [x1.h] */
    public static q a(q qVar) {
        int i5;
        d(qVar);
        if (qVar instanceof p) {
            return qVar;
        }
        x1.h hVar = (x1.h) qVar;
        List<q> unmodifiableList = Collections.unmodifiableList(hVar.f3428a);
        if (unmodifiableList.size() == 1) {
            return a((q) unmodifiableList.get(0));
        }
        Iterator it = hVar.f3428a.iterator();
        while (it.hasNext()) {
            if (((q) it.next()) instanceof x1.h) {
                ArrayList arrayList = new ArrayList();
                for (q qVar2 : unmodifiableList) {
                    arrayList.add(a(qVar2));
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (true) {
                    boolean hasNext = it2.hasNext();
                    i5 = hVar.f3429b;
                    if (!hasNext) {
                        break;
                    }
                    ?? r42 = (q) it2.next();
                    if (!(r42 instanceof p)) {
                        if (r42 instanceof x1.h) {
                            r42 = (x1.h) r42;
                            if (c0.b(r42.f3429b, i5)) {
                                arrayList2.addAll(Collections.unmodifiableList(r42.f3428a));
                            }
                        }
                    }
                    arrayList2.add(r42);
                }
                if (arrayList2.size() == 1) {
                    return (q) arrayList2.get(0);
                }
                return new x1.h(arrayList2, i5);
            }
        }
        return hVar;
    }

    public static void a0(Parcel parcel, int i5, String str) {
        if (str == null) {
            return;
        }
        int f02 = f0(parcel, i5);
        parcel.writeString(str);
        h0(parcel, f02);
    }

    public static x1.h b(p pVar, x1.h hVar) {
        boolean e6 = hVar.e();
        ArrayList arrayList = hVar.f3428a;
        if (e6) {
            List singletonList = Collections.singletonList(pVar);
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList2.addAll(singletonList);
            return new x1.h(arrayList2, hVar.f3429b);
        }
        ArrayList arrayList3 = new ArrayList();
        for (q qVar : Collections.unmodifiableList(arrayList)) {
            arrayList3.add(c(pVar, qVar));
        }
        return new x1.h(arrayList3, 2);
    }

    public static void b0(Parcel parcel, int i5, Parcelable[] parcelableArr, int i6) {
        if (parcelableArr == null) {
            return;
        }
        int f02 = f0(parcel, i5);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int dataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int dataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i6);
                int dataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(dataPosition);
                parcel.writeInt(dataPosition3 - dataPosition2);
                parcel.setDataPosition(dataPosition3);
            }
        }
        h0(parcel, f02);
    }

    public static q c(q qVar, q qVar2) {
        x1.h hVar;
        x1.h hVar2;
        x1.h hVar3;
        d(qVar);
        d(qVar2);
        boolean z5 = qVar instanceof p;
        boolean z6 = true;
        if (z5 && (qVar2 instanceof p)) {
            hVar3 = new x1.h(Arrays.asList((p) qVar, (p) qVar2), 1);
        } else if (z5 && (qVar2 instanceof x1.h)) {
            hVar3 = b((p) qVar, (x1.h) qVar2);
        } else if ((qVar instanceof x1.h) && (qVar2 instanceof p)) {
            hVar3 = b((p) qVar2, (x1.h) qVar);
        } else {
            x1.h hVar4 = (x1.h) qVar;
            x1.h hVar5 = (x1.h) qVar2;
            z3.d.x("Found an empty composite filter", (Collections.unmodifiableList(hVar4.f3428a).isEmpty() || Collections.unmodifiableList(hVar5.f3428a).isEmpty()) ? false : false, new Object[0]);
            boolean e6 = hVar4.e();
            int i5 = hVar4.f3429b;
            if (e6 && hVar5.e()) {
                List unmodifiableList = Collections.unmodifiableList(hVar5.f3428a);
                ArrayList arrayList = new ArrayList(hVar4.f3428a);
                arrayList.addAll(unmodifiableList);
                hVar2 = new x1.h(arrayList, i5);
            } else {
                if (i5 == 2) {
                    hVar = hVar4;
                } else {
                    hVar = hVar5;
                }
                if (i5 == 2) {
                    hVar4 = hVar5;
                }
                ArrayList arrayList2 = new ArrayList();
                for (q qVar3 : Collections.unmodifiableList(hVar.f3428a)) {
                    arrayList2.add(c(qVar3, hVar4));
                }
                hVar2 = new x1.h(arrayList2, 2);
            }
            hVar3 = hVar2;
        }
        return a(hVar3);
    }

    public static void c0(Parcel parcel, int i5, List list) {
        if (list == null) {
            return;
        }
        int f02 = f0(parcel, i5);
        int size = list.size();
        parcel.writeInt(size);
        for (int i6 = 0; i6 < size; i6++) {
            Parcelable parcelable = (Parcelable) list.get(i6);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int dataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int dataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int dataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(dataPosition);
                parcel.writeInt(dataPosition3 - dataPosition2);
                parcel.setDataPosition(dataPosition3);
            }
        }
        h0(parcel, f02);
    }

    public static void d(q qVar) {
        z3.d.x("Only field filters and composite filters are accepted.", (qVar instanceof p) || (qVar instanceof x1.h), new Object[0]);
    }

    public static void d0(ByteArrayOutputStream byteArrayOutputStream, long j5, int i5) {
        byte[] bArr = new byte[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            bArr[i6] = (byte) ((j5 >> (i6 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void e(Context context, b3.c cVar) {
        Rect rect;
        o lVar;
        v b6;
        Object systemService;
        WindowMetrics maximumWindowMetrics;
        Activity y5 = y(context);
        if (y5 != null) {
            int i5 = d0.q.f860a;
            d0.r.f861a.getClass();
            d0.s sVar = d0.s.f862b;
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 30) {
                systemService = y5.getSystemService(WindowManager.class);
                maximumWindowMetrics = ((WindowManager) systemService).getMaximumWindowMetrics();
                rect = maximumWindowMetrics.getBounds();
                i.f(rect, "wm.maximumWindowMetrics.bounds");
            } else {
                Object systemService2 = y5.getSystemService("window");
                i.e(systemService2, "null cannot be cast to non-null type android.view.WindowManager");
                Display defaultDisplay = ((WindowManager) systemService2).getDefaultDisplay();
                i.f(defaultDisplay, "display");
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                rect = new Rect(0, 0, point.x, point.y);
            }
            if (i6 >= 30) {
                if (i6 >= 30) {
                    b6 = h0.a.f1376a.a(y5);
                } else {
                    throw new Exception("Incompatible SDK version");
                }
            } else {
                if (i6 >= 30) {
                    lVar = new o.n();
                } else if (i6 >= 29) {
                    lVar = new m();
                } else {
                    lVar = new o.l();
                }
                b6 = lVar.b();
                i.f(b6, "{\n            WindowInse…ilder().build()\n        }");
            }
            int i7 = rect.left;
            int i8 = rect.top;
            int i9 = rect.right;
            int i10 = rect.bottom;
            if (i7 <= i9) {
                if (i8 <= i10) {
                    i.g(b6, "_windowInsetsCompat");
                    float f6 = context.getResources().getDisplayMetrics().density;
                    cVar.f424a.updateDisplayMetrics(0, new Rect(i7, i8, i9, i10).width(), new Rect(i7, i8, i9, i10).height(), f6);
                    return;
                }
                throw new IllegalArgumentException(("top must be less than or equal to bottom, top: " + i8 + ", bottom: " + i10).toString());
            }
            throw new IllegalArgumentException(("Left must be less than or equal to right, left: " + i7 + ", right: " + i9).toString());
        }
    }

    public static void e0(ByteArrayOutputStream byteArrayOutputStream, int i5) {
        d0(byteArrayOutputStream, i5, 2);
    }

    public static void f(String str, boolean z5) {
        if (!z5) {
            throw new IllegalArgumentException(String.valueOf(str));
        }
    }

    public static int f0(Parcel parcel, int i5) {
        parcel.writeInt(i5 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static void g(w0.e eVar) {
        Looper myLooper = Looper.myLooper();
        if (myLooper != eVar.getLooper()) {
            String name = myLooper != null ? myLooper.getThread().getName() : "null current looper";
            String name2 = eVar.getLooper().getThread().getName();
            throw new IllegalStateException("Must be called on " + name2 + " thread, but got " + name + ".");
        }
    }

    public static h g0() {
        h hVar = f2914g;
        j(hVar, "CameraUpdateFactory is not initialized");
        return hVar;
    }

    public static void h(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Given String is empty or null");
        }
    }

    public static void h0(Parcel parcel, int i5) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i5 - 4);
        parcel.writeInt(dataPosition - i5);
        parcel.setDataPosition(dataPosition);
    }

    public static void i(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void i0(Parcel parcel, int i5, int i6) {
        parcel.writeInt(i5 | (i6 << 16));
    }

    public static void j(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void k(Object obj) {
        if (obj == null) {
            throw new NullPointerException("null reference");
        }
    }

    public static void l(String str, boolean z5) {
        if (!z5) {
            throw new IllegalStateException(String.valueOf(str));
        }
    }

    public static byte[] n(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            deflaterOutputStream.write(bArr);
            deflaterOutputStream.close();
            deflater.end();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
    }

    public static q o(q qVar) {
        boolean z5;
        d(qVar);
        if (qVar instanceof p) {
            return qVar;
        }
        x1.h hVar = (x1.h) qVar;
        if (Collections.unmodifiableList(hVar.f3428a).size() == 1) {
            return o((q) qVar.b().get(0));
        }
        ArrayList arrayList = new ArrayList();
        for (q qVar2 : Collections.unmodifiableList(hVar.f3428a)) {
            arrayList.add(o(qVar2));
        }
        q a6 = a(new x1.h(arrayList, hVar.f3429b));
        if (G(a6)) {
            return a6;
        }
        z3.d.x("field filters are already in DNF form.", a6 instanceof x1.h, new Object[0]);
        x1.h hVar2 = (x1.h) a6;
        z3.d.x("Disjunction of filters all of which are already in DNF form is itself in DNF form.", hVar2.e(), new Object[0]);
        ArrayList arrayList2 = hVar2.f3428a;
        if (Collections.unmodifiableList(arrayList2).size() > 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        z3.d.x("Single-filter composite filters are already in DNF form.", z5, new Object[0]);
        q qVar3 = (q) Collections.unmodifiableList(arrayList2).get(0);
        for (int i5 = 1; i5 < Collections.unmodifiableList(arrayList2).size(); i5++) {
            qVar3 = c(qVar3, (q) Collections.unmodifiableList(arrayList2).get(i5));
        }
        return qVar3;
    }

    public static q p(q qVar) {
        d(qVar);
        ArrayList arrayList = new ArrayList();
        if (qVar instanceof p) {
            if (qVar instanceof b0) {
                b0 b0Var = (b0) qVar;
                for (h2 h2Var : b0Var.f3503b.G().a()) {
                    x1.o oVar = x1.o.f3486f;
                    arrayList.add(p.e(b0Var.c, oVar, h2Var));
                }
                return new x1.h(arrayList, 2);
            }
            return qVar;
        }
        x1.h hVar = (x1.h) qVar;
        for (q qVar2 : Collections.unmodifiableList(hVar.f3428a)) {
            arrayList.add(p(qVar2));
        }
        return new x1.h(arrayList, hVar.f3429b);
    }

    public static p1.c q(String str, String str2) {
        Class[] clsArr;
        j2.a aVar = new j2.a(str, str2);
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(u.a(j2.a.class));
        for (Class cls : new Class[0]) {
            if (cls != null) {
                hashSet.add(u.a(cls));
            } else {
                throw new NullPointerException("Null interface");
            }
        }
        return new p1.c(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 1, new p1.a(0, aVar), hashSet3);
    }

    public static e r(Object obj, e eVar, p4.p pVar) {
        i.g(eVar, "completion");
        return ((k4.a) pVar).b(obj, eVar);
    }

    public static HashMap s(Exception exc) {
        o3.a aVar;
        HashMap hashMap = new HashMap();
        if (exc == null) {
            return hashMap;
        }
        if (exc instanceof j0) {
            aVar = new o3.a((j0) exc, exc.getCause());
        } else if (exc.getCause() == null || !(exc.getCause() instanceof j0)) {
            aVar = null;
        } else {
            aVar = new o3.a((j0) exc.getCause(), exc.getCause().getCause() != null ? exc.getCause().getCause() : exc.getCause());
        }
        if (aVar != null) {
            hashMap.put("code", aVar.c);
            hashMap.put("message", aVar.f2305d);
        }
        if (hashMap.containsKey("code")) {
            String str = (String) hashMap.get("code");
            Objects.requireNonNull(str);
            if (str.equals("unknown")) {
                Log.e("FLTFirebaseFirestore", "An unknown error occurred", exc);
            }
        }
        return hashMap;
    }

    public static final g4.d t(Throwable th) {
        i.g(th, "exception");
        return new g4.d(th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0065 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0072 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x002f, B:24:0x0055, B:28:0x006a, B:30:0x0072, B:32:0x0078, B:34:0x007e, B:37:0x008f, B:39:0x0097, B:40:0x009e, B:41:0x00a0, B:42:0x00a1, B:43:0x00ac, B:20:0x0048, B:23:0x004f), top: B:58:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ad  */
    /* JADX WARN: Type inference failed for: r0v2, types: [i4.e, a5.e] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r9v4, types: [z4.q] */
    /* JADX WARN: Type inference failed for: r9v6, types: [z4.q] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x008c -> B:14:0x0032). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object u(a5.d r8, z4.o r9, boolean r10, i4.e r11) {
        /*
            Method dump skipped, instructions count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t0.a.u(a5.d, z4.o, boolean, i4.e):java.lang.Object");
    }

    public static b1.b v(String str) {
        if (str != null) {
            try {
                s sVar = f2915h;
                j(sVar, "IBitmapDescriptorFactory is not initialized");
                y0.q qVar = (y0.q) sVar;
                Parcel c6 = qVar.c();
                c6.writeString(str);
                Parcel b6 = qVar.b(c6, 2);
                u0.a b7 = u0.b.b(b6.readStrongBinder());
                b6.recycle();
                return new b1.b(b7);
            } catch (RemoteException e6) {
                throw new RuntimeException(e6);
            }
        }
        throw new NullPointerException("assetName must not be null");
    }

    public static b1.b w(Bitmap bitmap) {
        if (bitmap != null) {
            try {
                s sVar = f2915h;
                j(sVar, "IBitmapDescriptorFactory is not initialized");
                y0.q qVar = (y0.q) sVar;
                Parcel c6 = qVar.c();
                y0.p.c(c6, bitmap);
                Parcel b6 = qVar.b(c6, 6);
                u0.a b7 = u0.b.b(b6.readStrongBinder());
                b6.recycle();
                return new b1.b(b7);
            } catch (RemoteException e6) {
                throw new RuntimeException(e6);
            }
        }
        throw new NullPointerException("image must not be null");
    }

    public static p1.c x(String str, o.c cVar) {
        Class[] clsArr;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(u.a(j2.a.class));
        for (Class cls : new Class[0]) {
            if (cls != null) {
                hashSet.add(u.a(cls));
            } else {
                throw new NullPointerException("Null interface");
            }
        }
        p1.l lVar = new p1.l(Context.class, 1, 0);
        if (!hashSet.contains(lVar.f2406a)) {
            hashSet2.add(lVar);
            return new p1.c(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 1, new j2.d(0, cVar, str), hashSet3);
        }
        throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
    }

    public static Activity y(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return y(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static f2 z(h2 h2Var) {
        return h2Var.N().A("__local_write_time__").Q();
    }

    public abstract void m(m2.d0 d0Var);
}
