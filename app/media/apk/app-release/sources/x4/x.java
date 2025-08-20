package x4;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.firebase.firestore.FirebaseFirestore;
import java.io.File;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public abstract class x {
    public static boolean C(Parcel parcel, int i5) {
        U(parcel, i5, 4);
        return parcel.readInt() != 0;
    }

    public static byte D(Parcel parcel, int i5) {
        U(parcel, i5, 4);
        return (byte) parcel.readInt();
    }

    public static float E(Parcel parcel, int i5) {
        U(parcel, i5, 4);
        return parcel.readFloat();
    }

    public static Float F(Parcel parcel, int i5) {
        int I = I(parcel, i5);
        if (I == 0) {
            return null;
        }
        S(parcel, I);
        return Float.valueOf(parcel.readFloat());
    }

    public static IBinder G(Parcel parcel, int i5) {
        int I = I(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (I == 0) {
            return null;
        }
        IBinder readStrongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(dataPosition + I);
        return readStrongBinder;
    }

    public static int H(Parcel parcel, int i5) {
        U(parcel, i5, 4);
        return parcel.readInt();
    }

    public static int I(Parcel parcel, int i5) {
        return (i5 & (-65536)) != -65536 ? (char) (i5 >> 16) : parcel.readInt();
    }

    public static void J(Parcel parcel, int i5) {
        parcel.setDataPosition(parcel.dataPosition() + I(parcel, i5));
    }

    public static final String K(i4.e eVar) {
        String str;
        if (eVar instanceof c5.h) {
            return eVar.toString();
        }
        try {
            str = eVar + '@' + r(eVar);
        } catch (Throwable th) {
            str = t0.a.t(th);
        }
        Throwable a6 = g4.e.a(str);
        String str2 = str;
        if (a6 != null) {
            str2 = eVar.getClass().getName() + '@' + r(eVar);
        }
        return (String) str2;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [o3.u, java.lang.Object] */
    public static o3.u L(u1.i iVar, u1.p pVar) {
        o3.m mVar;
        int i5 = iVar.f3028a;
        int d6 = q.c0.d(i5);
        if (d6 != 0) {
            if (d6 != 1) {
                if (d6 == 2) {
                    mVar = o3.m.f2345f;
                } else {
                    throw new IllegalArgumentException("Unknown change type: ".concat(o3.e0.o(i5)));
                }
            } else {
                mVar = o3.m.f2344e;
            }
        } else {
            mVar = o3.m.f2343d;
        }
        Long valueOf = Long.valueOf(iVar.c);
        Long valueOf2 = Long.valueOf(iVar.f3030d);
        o3.w M = M(iVar.f3029b, pVar);
        ?? obj = new Object();
        obj.f2357a = mVar;
        obj.f2358b = M;
        if (valueOf != null) {
            obj.c = valueOf;
            if (valueOf2 != null) {
                obj.f2359d = valueOf2;
                return obj;
            }
            throw new IllegalStateException("Nonnull field \"newIndex\" is null.");
        }
        throw new IllegalStateException("Nonnull field \"oldIndex\" is null.");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, o3.w] */
    public static o3.w M(u1.q qVar, u1.p pVar) {
        o3.b0 O = O(qVar.f3083d);
        HashMap a6 = qVar.a(pVar);
        a2.i iVar = qVar.f3082b;
        iVar.getClass();
        String c = iVar.c.c();
        ?? obj = new Object();
        if (c != null) {
            obj.f2362a = c;
            obj.f2363b = a6;
            obj.c = O;
            return obj;
        }
        throw new IllegalStateException("Nonnull field \"path\" is null.");
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object, o3.a0] */
    public static o3.a0 N(u1.g1 g1Var, u1.p pVar) {
        o3.b0 O = O(g1Var.f3025h);
        List<u1.i> f6 = g1Var.f();
        ArrayList arrayList = new ArrayList(f6.size());
        for (u1.i iVar : f6) {
            arrayList.add(L(iVar, pVar));
        }
        ArrayList g5 = g1Var.g();
        ArrayList arrayList2 = new ArrayList(g5.size());
        Iterator it = g5.iterator();
        while (it.hasNext()) {
            arrayList2.add(M((u1.q) it.next(), pVar));
        }
        ?? obj = new Object();
        obj.f2306a = arrayList2;
        obj.f2307b = arrayList;
        obj.c = O;
        return obj;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, o3.b0] */
    public static o3.b0 O(u1.j1 j1Var) {
        Boolean valueOf = Boolean.valueOf(j1Var.f3046a);
        Boolean valueOf2 = Boolean.valueOf(j1Var.f3047b);
        ?? obj = new Object();
        if (valueOf != null) {
            obj.f2310a = valueOf;
            if (valueOf2 != null) {
                obj.f2311b = valueOf2;
                return obj;
            }
            throw new IllegalStateException("Nonnull field \"isFromCache\" is null.");
        }
        throw new IllegalStateException("Nonnull field \"hasPendingWrites\" is null.");
    }

    public static int P(Parcel parcel) {
        int readInt = parcel.readInt();
        int I = I(parcel, readInt);
        char c = (char) readInt;
        int dataPosition = parcel.dataPosition();
        if (c == 20293) {
            int i5 = I + dataPosition;
            if (i5 >= dataPosition && i5 <= parcel.dataSize()) {
                return i5;
            }
            throw new g4.h("Size read is invalid start=" + dataPosition + " end=" + i5, parcel);
        }
        throw new g4.h("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(readInt))), parcel);
    }

    public static Parcelable Q(String str, Bundle bundle) {
        ClassLoader classLoader = x.class.getClassLoader();
        t0.a.k(classLoader);
        bundle.setClassLoader(classLoader);
        Bundle bundle2 = bundle.getBundle("map_state");
        if (bundle2 == null) {
            return null;
        }
        bundle2.setClassLoader(classLoader);
        return bundle2.getParcelable(str);
    }

    public static Object R(f1.h hVar) {
        if (hVar.m()) {
            return hVar.j();
        }
        if (hVar.k()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(hVar.i());
    }

    public static void S(Parcel parcel, int i5) {
        if (i5 == 4) {
            return;
        }
        String hexString = Integer.toHexString(i5);
        throw new g4.h("Expected size 4 got " + i5 + " (0x" + hexString + ")", parcel);
    }

    public static void T(Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            return;
        }
        Parcelable Q = Q("MapOptions", bundle);
        if (Q != null) {
            V(bundle2, "MapOptions", Q);
        }
        Parcelable Q2 = Q("StreetViewPanoramaOptions", bundle);
        if (Q2 != null) {
            V(bundle2, "StreetViewPanoramaOptions", Q2);
        }
        Parcelable Q3 = Q("camera", bundle);
        if (Q3 != null) {
            V(bundle2, "camera", Q3);
        }
        if (bundle.containsKey("position")) {
            bundle2.putString("position", bundle.getString("position"));
        }
        if (bundle.containsKey("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT")) {
            bundle2.putBoolean("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT", bundle.getBoolean("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT", false));
        }
    }

    public static void U(Parcel parcel, int i5, int i6) {
        int I = I(parcel, i5);
        if (I == i6) {
            return;
        }
        String hexString = Integer.toHexString(I);
        StringBuilder sb = new StringBuilder("Expected size ");
        sb.append(i6);
        sb.append(" got ");
        sb.append(I);
        sb.append(" (0x");
        throw new g4.h(a2.l.o(sb, hexString, ")"), parcel);
    }

    public static void V(Bundle bundle, String str, Parcelable parcelable) {
        ClassLoader classLoader = x.class.getClassLoader();
        t0.a.k(classLoader);
        bundle.setClassLoader(classLoader);
        Bundle bundle2 = bundle.getBundle("map_state");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        bundle2.setClassLoader(classLoader);
        bundle2.putParcelable(str, parcelable);
        bundle.putBundle("map_state", bundle2);
    }

    public static Object a(f1.h hVar) {
        String name;
        if (Looper.getMainLooper() != Looper.myLooper()) {
            Looper myLooper = Looper.myLooper();
            if (myLooper != null && ((name = myLooper.getThread().getName()) == "GoogleApiHandler" || (name != null && name.equals("GoogleApiHandler")))) {
                throw new IllegalStateException("Must not be called on GoogleApiHandler thread.");
            }
            if (hVar != null) {
                if (hVar.l()) {
                    return R(hVar);
                }
                o.k kVar = new o.k();
                f1.o oVar = f1.j.f1236b;
                hVar.e(oVar, kVar);
                hVar.d(oVar, kVar);
                hVar.a(oVar, kVar);
                ((CountDownLatch) kVar.f2173b).await();
                return R(hVar);
            }
            throw new NullPointerException("Task must not be null");
        }
        throw new IllegalStateException("Must not be called on the main application thread");
    }

    public static f1.p b(Executor executor, Callable callable) {
        if (executor != null) {
            f1.p pVar = new f1.p();
            executor.execute(new q.o(pVar, callable));
            return pVar;
        }
        throw new NullPointerException("Executor must not be null");
    }

    public static Parcelable f(Parcel parcel, int i5, Parcelable.Creator creator) {
        int I = I(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (I == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(dataPosition + I);
        return parcelable;
    }

    public static String g(Parcel parcel, int i5) {
        int I = I(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (I == 0) {
            return null;
        }
        String readString = parcel.readString();
        parcel.setDataPosition(dataPosition + I);
        return readString;
    }

    public static Object[] h(Parcel parcel, int i5, Parcelable.Creator creator) {
        int I = I(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (I == 0) {
            return null;
        }
        Object[] createTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(dataPosition + I);
        return createTypedArray;
    }

    public static ArrayList i(Parcel parcel, int i5, Parcelable.Creator creator) {
        int I = I(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (I == 0) {
            return null;
        }
        ArrayList createTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(dataPosition + I);
        return createTypedArrayList;
    }

    public static boolean j(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return false;
        }
        boolean z5 = true;
        for (File file2 : listFiles) {
            z5 = j(file2) && z5;
        }
        return z5;
    }

    public static int k(int i5, int i6, RoundingMode roundingMode) {
        boolean z5;
        roundingMode.getClass();
        if (i6 != 0) {
            int i7 = i5 / i6;
            int i8 = i5 - (i6 * i7);
            if (i8 == 0) {
                return i7;
            }
            boolean z6 = true;
            int i9 = ((i5 ^ i6) >> 31) | 1;
            switch (j1.a.f1825a[roundingMode.ordinal()]) {
                case 1:
                    if (i8 == 0) {
                        return i7;
                    }
                    throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                case 2:
                    return i7;
                case 3:
                    if (i9 >= 0) {
                        return i7;
                    }
                    break;
                case 4:
                    break;
                case 5:
                    if (i9 <= 0) {
                        return i7;
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    int abs = Math.abs(i8);
                    int abs2 = abs - (Math.abs(i6) - abs);
                    if (abs2 == 0) {
                        if (roundingMode != RoundingMode.HALF_UP) {
                            if (roundingMode == RoundingMode.HALF_EVEN) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if ((i7 & 1) == 0) {
                                z6 = false;
                            }
                            if (!(z5 & z6)) {
                                return i7;
                            }
                        }
                    } else if (abs2 <= 0) {
                        return i7;
                    }
                    break;
                default:
                    throw new AssertionError();
            }
            return i7 + i9;
        }
        throw new ArithmeticException("/ by zero");
    }

    public static void l(Parcel parcel, int i5) {
        if (parcel.dataPosition() == i5) {
            return;
        }
        throw new g4.h(q.c0.c("Overread allowed size end=", i5), parcel);
    }

    public static boolean m(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static boolean n(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0085, code lost:
        if (r1.equals(">") == false) goto L5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static u1.c0 o(java.util.Map r8) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x4.x.o(java.util.Map):u1.c0");
    }

    public static f1.p p(Exception exc) {
        f1.p pVar = new f1.p();
        pVar.o(exc);
        return pVar;
    }

    public static f1.p q(v3.g gVar) {
        f1.p pVar = new f1.p();
        pVar.p(gVar);
        return pVar;
    }

    public static final String r(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static boolean s(String str) {
        int i5 = g1.g.f1347a;
        if (str != null && !str.isEmpty()) {
            return false;
        }
        return true;
    }

    public static String t(String str, Object... objArr) {
        int indexOf;
        String str2;
        String valueOf = String.valueOf(str);
        int i5 = 0;
        for (int i6 = 0; i6 < objArr.length; i6++) {
            Object obj = objArr[i6];
            if (obj == null) {
                str2 = "null";
            } else {
                try {
                    str2 = obj.toString();
                } catch (Exception e6) {
                    String str3 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + str3, (Throwable) e6);
                    str2 = "<" + str3 + " threw " + e6.getClass().getName() + ">";
                }
            }
            objArr[i6] = str2;
        }
        StringBuilder sb = new StringBuilder((objArr.length * 16) + valueOf.length());
        int i7 = 0;
        while (i5 < objArr.length && (indexOf = valueOf.indexOf("%s", i7)) != -1) {
            sb.append((CharSequence) valueOf, i7, indexOf);
            sb.append(objArr[i5]);
            i7 = indexOf + 2;
            i5++;
        }
        sb.append((CharSequence) valueOf, i7, valueOf.length());
        if (i5 < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i5]);
            for (int i8 = i5 + 1; i8 < objArr.length; i8++) {
                sb.append(", ");
                sb.append(objArr[i8]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int u(int i5, RoundingMode roundingMode) {
        boolean z5;
        if (i5 > 0) {
            boolean z6 = true;
            switch (j1.a.f1825a[roundingMode.ordinal()]) {
                case 1:
                    if (i5 > 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (((i5 - 1) & i5) != 0) {
                        z6 = false;
                    }
                    if (!(z5 & z6)) {
                        throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                    }
                    break;
                case 2:
                case 3:
                    break;
                case 4:
                case 5:
                    return 32 - Integer.numberOfLeadingZeros(i5 - 1);
                case 6:
                case 7:
                case 8:
                    int numberOfLeadingZeros = Integer.numberOfLeadingZeros(i5);
                    return (31 - numberOfLeadingZeros) + ((~(~(((-1257966797) >>> numberOfLeadingZeros) - i5))) >>> 31);
                default:
                    throw new AssertionError();
            }
            return 31 - Integer.numberOfLeadingZeros(i5);
        }
        throw new IllegalArgumentException("x (" + i5 + ") must be > 0");
    }

    public static ArrayList v(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(u1.t.b((String[]) ((List) it.next()).toArray(new String[0])));
        }
        return arrayList;
    }

    public static u1.q0 w(int i5) {
        if (i5 != 0) {
            int i6 = i5 - 1;
            if (i6 != 0) {
                if (i6 == 1) {
                    return u1.q0.f3084d;
                }
                throw new IllegalArgumentException("Unknown ListenSource value: ".concat(a2.l.D(i5)));
            }
            return u1.q0.c;
        }
        throw null;
    }

    public static u1.p x(int i5) {
        u1.p pVar = u1.p.c;
        if (i5 == 0) {
            return pVar;
        }
        if (i5 != 0) {
            int i6 = i5 - 1;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 == 2) {
                        return u1.p.f3079e;
                    }
                    throw new IllegalArgumentException("Unknown server timestamp behavior: ".concat(o3.e0.m(i5)));
                }
                return u1.p.f3078d;
            }
            return pVar;
        }
        throw null;
    }

    public static int y(int i5) {
        if (i5 != 0) {
            int i6 = i5 - 1;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 == 2) {
                        return 3;
                    }
                    throw new IllegalArgumentException("Unknown source: ".concat(o3.e0.n(i5)));
                }
                return 2;
            }
            return 1;
        }
        throw null;
    }

    public static u1.d1 z(FirebaseFirestore firebaseFirestore, String str, boolean z5, o3.z zVar) {
        u1.d1 b6;
        int i5;
        try {
            if (z5) {
                b6 = firebaseFirestore.c(str);
            } else {
                b6 = firebaseFirestore.b(str);
            }
            if (zVar == null) {
                return b6;
            }
            Map map = zVar.f2377i;
            if (map != null) {
                b6 = b6.j(o(map));
            }
            List<List> list = zVar.f2370a;
            Objects.requireNonNull(list);
            for (List list2 : list) {
                u1.t tVar = (u1.t) list2.get(0);
                String str2 = (String) list2.get(1);
                Object obj = list2.get(2);
                if ("==".equals(str2)) {
                    b6.getClass();
                    b6 = b6.j(new u1.b0(tVar, x1.o.f3486f, obj));
                } else if ("!=".equals(str2)) {
                    b6.getClass();
                    b6 = b6.j(new u1.b0(tVar, x1.o.f3487g, obj));
                } else if ("<".equals(str2)) {
                    b6.getClass();
                    b6 = b6.j(new u1.b0(tVar, x1.o.f3484d, obj));
                } else if ("<=".equals(str2)) {
                    b6.getClass();
                    b6 = b6.j(new u1.b0(tVar, x1.o.f3485e, obj));
                } else if (">".equals(str2)) {
                    b6.getClass();
                    b6 = b6.j(new u1.b0(tVar, x1.o.f3488h, obj));
                } else if (">=".equals(str2)) {
                    b6.getClass();
                    b6 = b6.j(new u1.b0(tVar, x1.o.f3489i, obj));
                } else if ("array-contains".equals(str2)) {
                    b6.getClass();
                    b6 = b6.j(new u1.b0(tVar, x1.o.f3490j, obj));
                } else if ("array-contains-any".equals(str2)) {
                    b6.getClass();
                    b6 = b6.j(new u1.b0(tVar, x1.o.f3491k, (List) obj));
                } else if ("in".equals(str2)) {
                    b6.getClass();
                    b6 = b6.j(new u1.b0(tVar, x1.o.f3492l, (List) obj));
                } else if ("not-in".equals(str2)) {
                    b6.getClass();
                    b6 = b6.j(new u1.b0(tVar, x1.o.f3493m, (List) obj));
                } else {
                    Log.w("FLTFirestoreMsgCodec", "An invalid query operator " + str2 + " was received but not handled.");
                }
            }
            Long l5 = zVar.c;
            if (l5 != null) {
                b6 = b6.d(l5.longValue());
            }
            Long l6 = zVar.f2372d;
            if (l6 != null) {
                b6 = b6.e(l6.longValue());
            }
            List<List> list3 = zVar.f2371b;
            if (list3 == null) {
                return b6;
            }
            for (List list4 : list3) {
                u1.t tVar2 = (u1.t) list4.get(0);
                if (((Boolean) list4.get(1)).booleanValue()) {
                    i5 = 2;
                } else {
                    i5 = 1;
                }
                b6 = b6.f(tVar2, i5);
            }
            List list5 = zVar.f2373e;
            if (list5 != null) {
                Object[] array = list5.toArray();
                Objects.requireNonNull(array);
                x1.f b7 = b6.b("startAt", true, array);
                x1.i0 i0Var = b6.f3008a;
                b6 = new u1.d1(new x1.i0(i0Var.f3442f, i0Var.f3443g, i0Var.f3441e, i0Var.f3438a, i0Var.f3444h, i0Var.f3445i, b7, i0Var.f3447k), b6.f3009b);
            }
            List list6 = zVar.f2374f;
            if (list6 != null) {
                Object[] array2 = list6.toArray();
                Objects.requireNonNull(array2);
                x1.f b8 = b6.b("startAfter", false, array2);
                x1.i0 i0Var2 = b6.f3008a;
                b6 = new u1.d1(new x1.i0(i0Var2.f3442f, i0Var2.f3443g, i0Var2.f3441e, i0Var2.f3438a, i0Var2.f3444h, i0Var2.f3445i, b8, i0Var2.f3447k), b6.f3009b);
            }
            List list7 = zVar.f2375g;
            if (list7 != null) {
                Object[] array3 = list7.toArray();
                Objects.requireNonNull(array3);
                x1.f b9 = b6.b("endAt", true, array3);
                x1.i0 i0Var3 = b6.f3008a;
                b6 = new u1.d1(new x1.i0(i0Var3.f3442f, i0Var3.f3443g, i0Var3.f3441e, i0Var3.f3438a, i0Var3.f3444h, i0Var3.f3445i, i0Var3.f3446j, b9), b6.f3009b);
            }
            List list8 = zVar.f2376h;
            if (list8 != null) {
                Object[] array4 = list8.toArray();
                Objects.requireNonNull(array4);
                x1.f b10 = b6.b("endBefore", false, array4);
                x1.i0 i0Var4 = b6.f3008a;
                return new u1.d1(new x1.i0(i0Var4.f3442f, i0Var4.f3443g, i0Var4.f3441e, i0Var4.f3438a, i0Var4.f3444h, i0Var4.f3445i, i0Var4.f3446j, b10), b6.f3009b);
            }
            return b6;
        } catch (Exception e6) {
            Log.e("FLTFirestoreMsgCodec", "An error occurred while parsing query arguments, this is most likely an error with this SDK.", e6);
            return null;
        }
    }

    public abstract void A(h.g gVar, h.g gVar2);

    public abstract void B(h.g gVar, Thread thread);

    public abstract boolean c(h.h hVar, h.d dVar);

    public abstract boolean d(h.h hVar, Object obj, Object obj2);

    public abstract boolean e(h.h hVar, h.g gVar, h.g gVar2);
}
