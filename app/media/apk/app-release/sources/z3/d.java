package z3;

import android.app.Activity;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Build;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import b1.p;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.io.File;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import q.c0;
import s3.a1;
import s3.b1;
import s3.b2;
import s3.c1;
import s3.d2;
import s3.e1;
import s3.g1;
import s3.g2;
import s3.i1;
import s3.k0;
import s3.k1;
import s3.l0;
import s3.l1;
import s3.n0;
import s3.n1;
import s3.o;
import s3.o1;
import s3.q0;
import s3.r;
import s3.r1;
import s3.s;
import s3.s0;
import s3.s1;
import s3.u;
import s3.u0;
import s3.w;
import s3.w1;
import s3.x1;
import v3.q1;
import v3.y0;
import x1.h0;
import x4.d0;
import x4.e0;
import x4.m0;
import x4.o0;
import x4.p0;
import x4.r0;
import x4.t;
import x4.t0;
import x4.v0;
import x4.x0;
/* loaded from: classes.dex */
public abstract /* synthetic */ class d {

    /* renamed from: a  reason: collision with root package name */
    public static int f4620a = 2;

    public static String A(c1 c1Var, o oVar, AssetManager assetManager, float f6, v0.j jVar) {
        oVar.c(c1Var.f2662h.floatValue());
        oVar.a(c1Var.f2664j.floatValue());
        oVar.b(c1Var.f2665k.booleanValue());
        a1 a1Var = c1Var.f2661g;
        if (a1Var != null) {
            oVar.d(a1Var.f2646a.floatValue(), c1Var.f2661g.f2647b.floatValue());
        }
        oVar.k(c1Var.f2663i.floatValue());
        oVar.h(c1Var.f2666l.booleanValue());
        oVar.e(S(c1Var.f2657b, assetManager, f6, jVar));
        g1 g1Var = c1Var.c;
        if (g1Var != null) {
            Float f7 = null;
            if (c1Var.f2659e != null) {
                LatLng L = L(g1Var);
                Float valueOf = Float.valueOf(c1Var.f2659e.floatValue());
                Double d6 = c1Var.f2660f;
                if (d6 != null) {
                    f7 = Float.valueOf(d6.floatValue());
                }
                oVar.i(L, valueOf, f7);
            } else {
                throw new w("Invalid GroundOverlay", "Width is required when using a ground overlay with a position.", null);
            }
        } else {
            i1 i1Var = c1Var.f2658d;
            if (i1Var != null) {
                oVar.o(new LatLngBounds(L(i1Var.f2757b), L(i1Var.f2756a)));
            }
        }
        return c1Var.f2656a;
    }

    /* JADX WARN: Type inference failed for: r6v5, types: [t2.d, java.lang.Object] */
    public static String B(Map map, r rVar) {
        Object obj = map.get("data");
        int i5 = 0;
        if (obj != null) {
            List<List> list = (List) obj;
            ArrayList arrayList = new ArrayList(list.size());
            for (List list2 : list) {
                LatLng T = T(list2.get(i5));
                double doubleValue = ((Number) list2.get(1)).doubleValue();
                ?? obj2 = new Object();
                double sin = Math.sin(Math.toRadians(T.c));
                ArrayList arrayList2 = arrayList;
                obj2.f2935a = new u2.a(((T.f629d / 360.0d) + 0.5d) * 1.0d, (((Math.log((sin + 1.0d) / (1.0d - sin)) * 0.5d) / (-6.283185307179586d)) + 0.5d) * 1.0d);
                if (doubleValue >= 0.0d) {
                    obj2.f2936b = doubleValue;
                } else {
                    obj2.f2936b = 1.0d;
                }
                arrayList2.add(obj2);
                arrayList = arrayList2;
                i5 = 0;
            }
            rVar.c(arrayList);
        }
        Object obj3 = map.get("gradient");
        if (obj3 != null) {
            Map map2 = (Map) obj3;
            List list3 = (List) map2.get("colors");
            int[] iArr = new int[list3.size()];
            for (int i6 = 0; i6 < list3.size(); i6++) {
                iArr[i6] = ((Number) list3.get(i6)).intValue();
            }
            List list4 = (List) map2.get("startPoints");
            float[] fArr = new float[list4.size()];
            for (int i7 = 0; i7 < list4.size(); i7++) {
                fArr[i7] = ((Number) list4.get(i7)).floatValue();
            }
            rVar.a(new d2.b(iArr, fArr, ((Number) map2.get("colorMapSize")).intValue()));
        }
        Object obj4 = map.get("maxIntensity");
        if (obj4 != null) {
            rVar.i(((Number) obj4).doubleValue());
        }
        Object obj5 = map.get("opacity");
        if (obj5 != null) {
            rVar.k(((Number) obj5).doubleValue());
        }
        Object obj6 = map.get("radius");
        if (obj6 != null) {
            rVar.g(((Number) obj6).intValue());
        }
        String str = (String) map.get("heatmapId");
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("heatmapId was null");
    }

    public static void C(k1 k1Var, s3.l lVar) {
        Float valueOf;
        int i5;
        LatLngBounds latLngBounds;
        l0 l0Var = k1Var.f2769b;
        Float f6 = null;
        if (l0Var != null) {
            i1 i1Var = l0Var.f2786a;
            if (i1Var == null) {
                latLngBounds = null;
            } else {
                latLngBounds = new LatLngBounds(L(i1Var.f2757b), L(i1Var.f2756a));
            }
            lVar.i(latLngBounds);
        }
        Boolean bool = k1Var.f2768a;
        if (bool != null) {
            lVar.o(bool.booleanValue());
        }
        Boolean bool2 = k1Var.f2771e;
        if (bool2 != null) {
            lVar.r(bool2.booleanValue());
        }
        l1 l1Var = k1Var.c;
        if (l1Var != null) {
            int ordinal = l1Var.ordinal();
            if (ordinal != 0) {
                i5 = 2;
                if (ordinal != 2) {
                    i5 = 3;
                    if (ordinal != 3) {
                        i5 = 4;
                        if (ordinal != 4) {
                            i5 = 1;
                        }
                    }
                }
            } else {
                i5 = 0;
            }
            lVar.a(i5);
        }
        x1 x1Var = k1Var.f2770d;
        if (x1Var != null) {
            Double d6 = x1Var.f2898a;
            if (d6 == null) {
                valueOf = null;
            } else {
                valueOf = Float.valueOf(d6.floatValue());
            }
            Double d7 = x1Var.f2899b;
            if (d7 != null) {
                f6 = Float.valueOf(d7.floatValue());
            }
            lVar.D(valueOf, f6);
        }
        b1 b1Var = k1Var.f2780n;
        if (b1Var != null) {
            lVar.b(b1Var.f2652a.floatValue(), b1Var.c.floatValue(), b1Var.f2653b.floatValue(), b1Var.f2654d.floatValue());
        }
        Boolean bool3 = k1Var.f2772f;
        if (bool3 != null) {
            lVar.F(bool3.booleanValue());
        }
        Boolean bool4 = k1Var.f2773g;
        if (bool4 != null) {
            lVar.A(bool4.booleanValue());
        }
        Boolean bool5 = k1Var.f2774h;
        if (bool5 != null) {
            lVar.l(bool5.booleanValue());
        }
        Boolean bool6 = k1Var.f2775i;
        if (bool6 != null) {
            lVar.v(bool6.booleanValue());
        }
        Boolean bool7 = k1Var.f2777k;
        if (bool7 != null) {
            lVar.p(bool7.booleanValue());
        }
        Boolean bool8 = k1Var.f2783r;
        if (bool8 != null) {
            lVar.B(bool8.booleanValue());
        }
        Boolean bool9 = k1Var.f2778l;
        if (bool9 != null) {
            lVar.n(bool9.booleanValue());
        }
        Boolean bool10 = k1Var.f2776j;
        if (bool10 != null) {
            lVar.C(bool10.booleanValue());
        }
        Boolean bool11 = k1Var.f2779m;
        if (bool11 != null) {
            lVar.k(bool11.booleanValue());
        }
        Boolean bool12 = k1Var.f2781o;
        if (bool12 != null) {
            lVar.j(bool12.booleanValue());
        }
        Boolean bool13 = k1Var.p;
        if (bool13 != null) {
            lVar.E(bool13.booleanValue());
        }
        Boolean bool14 = k1Var.f2782q;
        if (bool14 != null) {
            lVar.c(bool14.booleanValue());
        }
        String str = k1Var.f2785t;
        if (str != null) {
            lVar.t(str);
        }
    }

    public static void D(n1 n1Var, u uVar, AssetManager assetManager, float f6, v0.j jVar) {
        uVar.e(n1Var.f2802a.floatValue());
        uVar.d(n1Var.f2803b.f2646a.floatValue(), n1Var.f2803b.f2647b.floatValue());
        uVar.c(n1Var.c.booleanValue());
        uVar.f(n1Var.f2804d.booleanValue());
        uVar.g(n1Var.f2805e.booleanValue());
        uVar.k(S(n1Var.f2806f, assetManager, f6, jVar));
        e1 e1Var = n1Var.f2807g;
        String str = e1Var.f2679a;
        if (str != null) {
            uVar.l(str, e1Var.f2680b);
        }
        a1 a1Var = e1Var.c;
        uVar.h(a1Var.f2646a.floatValue(), a1Var.f2647b.floatValue());
        uVar.j(T(n1Var.f2808h.a()));
        uVar.i(n1Var.f2809i.floatValue());
        uVar.b(n1Var.f2810j.booleanValue());
        uVar.a(n1Var.f2811k.floatValue());
    }

    public static String E(r1 r1Var, b2 b2Var) {
        b2Var.c(r1Var.f2835b.booleanValue());
        b2Var.e(r1Var.f2836d.booleanValue());
        b2Var.b(r1Var.f2839g.booleanValue());
        b2Var.g(r1Var.c.intValue());
        b2Var.d(r1Var.f2840h.intValue());
        b2Var.h((float) r1Var.f2841i.longValue());
        b2Var.a((float) r1Var.f2842j.longValue());
        b2Var.f(R(r1Var.f2837e));
        List<List> list = r1Var.f2838f;
        ArrayList arrayList = new ArrayList(list.size());
        for (List list2 : list) {
            arrayList.add(R(list2));
        }
        b2Var.k(arrayList);
        return r1Var.f2834a;
    }

    public static String F(s1 s1Var, d2 d2Var, AssetManager assetManager, float f6) {
        int i5;
        b1.h hVar;
        d2Var.c(s1Var.f2848b.booleanValue());
        d2Var.n(s1Var.c.intValue());
        d2Var.o(h(s1Var.f2854i, assetManager, f6));
        d2Var.j(h(s1Var.f2853h, assetManager, f6));
        d2Var.e(s1Var.f2849d.booleanValue());
        int ordinal = s1Var.f2850e.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                i5 = 0;
            } else {
                i5 = 2;
            }
        } else {
            i5 = 1;
        }
        d2Var.p(i5);
        d2Var.b(s1Var.f2855j.booleanValue());
        d2Var.q((float) s1Var.f2856k.longValue());
        d2Var.a((float) s1Var.f2857l.longValue());
        d2Var.f(R(s1Var.f2852g));
        List<o1> list = s1Var.f2851f;
        ArrayList arrayList = null;
        if (!list.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (o1 o1Var : list) {
                int ordinal2 = o1Var.f2815a.ordinal();
                if (ordinal2 != 0) {
                    if (ordinal2 != 1) {
                        if (ordinal2 == 2) {
                            hVar = new b1.h(o1Var.f2816b.floatValue(), 1);
                        }
                    } else {
                        hVar = new b1.h(o1Var.f2816b.floatValue(), 0);
                    }
                    arrayList2.add(hVar);
                } else {
                    arrayList2.add(new p(1, null));
                }
            }
            arrayList = arrayList2;
        }
        d2Var.i(arrayList);
        return s1Var.f2847a;
    }

    public static String G(w1 w1Var, g2 g2Var) {
        g2Var.j(w1Var.f2884b.booleanValue());
        g2Var.c(w1Var.c.floatValue());
        g2Var.a((float) w1Var.f2885d.longValue());
        g2Var.b(w1Var.f2886e.booleanValue());
        return w1Var.f2883a;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [x4.a1, c5.m] */
    public static d0 H(p0 p0Var, boolean z5, t0 t0Var, int i5) {
        t0 t0Var2;
        x4.l0 l0Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        x4.m mVar;
        Throwable th;
        boolean z6 = false;
        if ((i5 & 1) != 0) {
            z5 = false;
        }
        if ((i5 & 2) != 0) {
            z6 = true;
        }
        x0 x0Var = (x0) p0Var;
        x0Var.getClass();
        Throwable th2 = null;
        if (z5) {
            if (t0Var instanceof r0) {
                t0Var2 = (r0) t0Var;
            } else {
                t0Var2 = null;
            }
            if (t0Var2 == null) {
                t0Var2 = new o0(t0Var);
            }
        } else {
            t0Var2 = t0Var;
        }
        t0Var2.f4216f = x0Var;
        while (true) {
            Object A = x0Var.A();
            if (A instanceof e0) {
                e0 e0Var = (e0) A;
                if (e0Var.c) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = x0.c;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(x0Var, A, t0Var2)) {
                        if (atomicReferenceFieldUpdater2.get(x0Var) != A) {
                            break;
                        }
                    }
                    return t0Var2;
                }
                ?? mVar2 = new c5.m();
                if (e0Var.c) {
                    l0Var = mVar2;
                } else {
                    l0Var = new x4.l0(mVar2);
                }
                do {
                    atomicReferenceFieldUpdater = x0.c;
                    if (atomicReferenceFieldUpdater.compareAndSet(x0Var, e0Var, l0Var)) {
                        break;
                    }
                } while (atomicReferenceFieldUpdater.get(x0Var) == e0Var);
            } else if (A instanceof m0) {
                x4.a1 f6 = ((m0) A).f();
                if (f6 == null) {
                    h4.i.e(A, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    x0Var.L((t0) A);
                } else {
                    d0 d0Var = x4.b1.c;
                    if (z5 && (A instanceof v0)) {
                        synchronized (A) {
                            try {
                                th = ((v0) A).c();
                                if (th != null) {
                                    if ((t0Var instanceof x4.j) && !((v0) A).e()) {
                                    }
                                }
                                if (x0Var.l(A, f6, t0Var2)) {
                                    if (th != null) {
                                        d0Var = t0Var2;
                                    } else {
                                        return t0Var2;
                                    }
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    } else {
                        th = null;
                    }
                    if (th != null) {
                        if (z6) {
                            t0Var.h(th);
                        }
                        return d0Var;
                    } else if (x0Var.l(A, f6, t0Var2)) {
                        return t0Var2;
                    }
                }
            } else {
                if (z6) {
                    if (A instanceof x4.m) {
                        mVar = (x4.m) A;
                    } else {
                        mVar = null;
                    }
                    if (mVar != null) {
                        th2 = mVar.f4201a;
                    }
                    t0Var.h(th2);
                }
                return x4.b1.c;
            }
        }
    }

    public static boolean I() {
        return c0.d(f4620a) >= 0;
    }

    public static boolean J(int i5, Object obj) {
        int i6;
        if (!(obj instanceof g4.a)) {
            return false;
        }
        if (obj instanceof q4.f) {
            i6 = ((q4.f) obj).d();
        } else if (obj instanceof p4.a) {
            i6 = 0;
        } else if (obj instanceof p4.l) {
            i6 = 1;
        } else if (obj instanceof p4.p) {
            i6 = 2;
        } else if (obj instanceof z4.b) {
            i6 = 3;
        } else {
            i6 = -1;
        }
        if (i6 != i5) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, s3.i1] */
    public static i1 K(LatLngBounds latLngBounds) {
        g1 M = M(latLngBounds.f630d);
        g1 M2 = M(latLngBounds.c);
        ?? obj = new Object();
        obj.f2756a = M;
        obj.f2757b = M2;
        return obj;
    }

    public static LatLng L(g1 g1Var) {
        return new LatLng(g1Var.f2715a.doubleValue(), g1Var.f2716b.doubleValue());
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [s3.g1, java.lang.Object] */
    public static g1 M(LatLng latLng) {
        Double valueOf = Double.valueOf(latLng.c);
        Double valueOf2 = Double.valueOf(latLng.f629d);
        ?? obj = new Object();
        if (valueOf != null) {
            obj.f2715a = valueOf;
            if (valueOf2 != null) {
                obj.f2716b = valueOf2;
                return obj;
            }
            throw new IllegalStateException("Nonnull field \"longitude\" is null.");
        }
        throw new IllegalStateException("Nonnull field \"latitude\" is null.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.util.ArrayList] */
    public static List N(Class cls, List list, ClassLoader classLoader, v3.x0 x0Var) {
        boolean z5;
        ?? r8;
        boolean H;
        Object obj;
        try {
            Class.forName("android.app.Application", false, classLoader);
            z5 = true;
        } catch (Exception unused) {
            z5 = false;
        }
        if (z5) {
            r8 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Class cls2 = (Class) it.next();
                try {
                    obj = cls2.asSubclass(cls).getConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (ClassCastException unused2) {
                    obj = null;
                } catch (Throwable th) {
                    throw new ServiceConfigurationError(String.format("Provider %s could not be instantiated %s", cls2.getName(), th), th);
                }
                if (obj != null) {
                    r8.add(obj);
                }
            }
        } else {
            ServiceLoader load = ServiceLoader.load(cls, classLoader);
            if (!load.iterator().hasNext()) {
                r8 = ServiceLoader.load(cls);
            } else {
                r8 = load;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : r8) {
            switch (x0Var.f3306a) {
                case 1:
                    H = ((y0) obj2).H();
                    break;
                case 2:
                    H = ((v3.c1) obj2).b();
                    break;
                default:
                    H = ((q1) obj2).X();
                    break;
            }
            if (H) {
                arrayList.add(obj2);
            }
        }
        Collections.sort(arrayList, Collections.reverseOrder(new h0(2, x0Var)));
        return Collections.unmodifiableList(arrayList);
    }

    public static int O(int i5) {
        if (i5 < 0) {
            return i5;
        }
        if (i5 < 3) {
            return i5 + 1;
        }
        if (i5 < 1073741824) {
            return (int) ((i5 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static i4.j P(i4.h hVar, i4.i iVar) {
        h4.i.g(iVar, "key");
        return h4.i.b(hVar.getKey(), iVar) ? i4.k.c : hVar;
    }

    public static i4.j Q(i4.h hVar, i4.j jVar) {
        h4.i.g(jVar, "context");
        return h4.i.s(hVar, jVar);
    }

    public static ArrayList R(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            g1 g1Var = (g1) it.next();
            arrayList.add(new LatLng(g1Var.f2715a.doubleValue(), g1Var.f2716b.doubleValue()));
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0200, code lost:
        r10 = java.lang.Double.valueOf(r0.doubleValue() * r12).intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0141, code lost:
        r10 = java.lang.Double.valueOf(r3.doubleValue() * r12).intValue();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v21, types: [s3.g0] */
    /* JADX WARN: Type inference failed for: r10v35, types: [b1.b] */
    /* JADX WARN: Type inference failed for: r10v68 */
    /* JADX WARN: Type inference failed for: r10v69 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static b1.b S(s3.d0 r10, android.content.res.AssetManager r11, float r12, v0.j r13) {
        /*
            Method dump skipped, instructions count: 622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z3.d.S(s3.d0, android.content.res.AssetManager, float, v0.j):b1.b");
    }

    public static LatLng T(Object obj) {
        List list = (List) obj;
        return new LatLng(((Number) list.get(0)).doubleValue(), ((Number) list.get(1)).doubleValue());
    }

    public static Bitmap U(Bitmap bitmap, float f6) {
        return (Math.abs(f6 - 1.0f) <= 0.001f || f6 <= 0.0f) ? bitmap : V(bitmap, (int) (bitmap.getWidth() * f6), (int) (bitmap.getHeight() * f6));
    }

    public static Bitmap V(Bitmap bitmap, int i5, int i6) {
        return (i5 <= 0 || i6 <= 0) ? bitmap : (bitmap.getWidth() == i5 && bitmap.getHeight() == i6) ? bitmap : Bitmap.createScaledBitmap(bitmap, i5, i6, true);
    }

    public static void W(String str, String str2, Object... objArr) {
        p(2, str, str2, objArr);
    }

    public static ArrayList X(Exception exc) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(exc.toString());
        arrayList.add(exc.getClass().getSimpleName());
        arrayList.add("Cause: " + exc.getCause() + ", Stacktrace: " + Log.getStackTraceString(exc));
        return arrayList;
    }

    public static ArrayList Y(Throwable th) {
        Object obj;
        ArrayList arrayList = new ArrayList(3);
        if (th instanceof w) {
            w wVar = (w) th;
            arrayList.add(wVar.c);
            arrayList.add(wVar.getMessage());
            obj = wVar.f2881d;
        } else {
            arrayList.add(th.toString());
            arrayList.add(th.getClass().getSimpleName());
            obj = "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th);
        }
        arrayList.add(obj);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Type inference failed for: r0v2, types: [z4.n, i4.e, java.lang.Object, k4.c] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r5v6, types: [p4.a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(z4.p r4, q.f r5, i4.e r6) {
        /*
            boolean r0 = r6 instanceof z4.n
            if (r0 == 0) goto L13
            r0 = r6
            z4.n r0 = (z4.n) r0
            int r1 = r0.f4694h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4694h = r1
            goto L18
        L13:
            z4.n r0 = new z4.n
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f4693g
            j4.a r1 = j4.a.c
            int r2 = r0.f4694h
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            p4.a r5 = r0.f4692f
            t0.a.S(r6)     // Catch: java.lang.Throwable -> L29
            goto L68
        L29:
            r4 = move-exception
            goto L6e
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            t0.a.S(r6)
            i4.j r6 = r0.f1878d
            h4.i.d(r6)
            x4.t r2 = x4.t.f4215d
            i4.h r6 = r6.p(r2)
            if (r6 != r4) goto L72
            r0.getClass()     // Catch: java.lang.Throwable -> L29
            r0.f4692f = r5     // Catch: java.lang.Throwable -> L29
            r0.f4694h = r3     // Catch: java.lang.Throwable -> L29
            x4.e r6 = new x4.e     // Catch: java.lang.Throwable -> L29
            i4.e r0 = t0.a.D(r0)     // Catch: java.lang.Throwable -> L29
            r6.<init>(r3, r0)     // Catch: java.lang.Throwable -> L29
            r6.q()     // Catch: java.lang.Throwable -> L29
            q.g r0 = new q.g     // Catch: java.lang.Throwable -> L29
            r2 = 2
            r0.<init>(r2, r6)     // Catch: java.lang.Throwable -> L29
            z4.o r4 = (z4.o) r4     // Catch: java.lang.Throwable -> L29
            r4.c(r0)     // Catch: java.lang.Throwable -> L29
            java.lang.Object r4 = r6.p()     // Catch: java.lang.Throwable -> L29
            if (r4 != r1) goto L68
            return r1
        L68:
            r5.a()
            g4.i r4 = g4.i.f1357a
            return r4
        L6e:
            r5.a()
            throw r4
        L72:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "awaitClose() can only be invoked from the producer context"
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: z3.d.a(z4.p, q.f, i4.e):java.lang.Object");
    }

    public static void b(int i5, Object obj) {
        if (obj != null && !J(i5, obj)) {
            String c = c0.c("kotlin.jvm.functions.Function", i5);
            String name = obj.getClass().getName();
            ClassCastException classCastException = new ClassCastException(name + " cannot be cast to " + c);
            h4.i.w(d.class.getName(), classCastException);
            throw classCastException;
        }
    }

    public static void c(Activity activity, final u1.r0 r0Var) {
        if (activity != null) {
            activity.runOnUiThread(new q.b(activity, 13, new Runnable() { // from class: x1.a
                @Override // java.lang.Runnable
                public final void run() {
                    u1.r0.this.remove();
                }
            }));
        }
    }

    public static final void d(p4.l lVar, Object obj, i4.j jVar) {
        g4.h e6 = e(lVar, obj, null);
        if (e6 != null) {
            v(jVar, e6);
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [g4.h, java.lang.RuntimeException] */
    public static final g4.h e(p4.l lVar, Object obj, g4.h hVar) {
        try {
            lVar.h(obj);
        } catch (Throwable th) {
            if (hVar != null && hVar.getCause() != th) {
                h4.i.a(hVar, th);
            } else {
                return new RuntimeException("Exception in undelivered element handler for " + obj, th);
            }
        }
        return hVar;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, s3.k0] */
    public static k0 f(CameraPosition cameraPosition) {
        Double valueOf = Double.valueOf(cameraPosition.f628f);
        g1 M = M(cameraPosition.c);
        Double valueOf2 = Double.valueOf(cameraPosition.f627e);
        Double valueOf3 = Double.valueOf(cameraPosition.f626d);
        ?? obj = new Object();
        if (valueOf != null) {
            obj.f2765a = valueOf;
            obj.f2766b = M;
            if (valueOf2 != null) {
                obj.c = valueOf2;
                if (valueOf3 != null) {
                    obj.f2767d = valueOf3;
                    return obj;
                }
                throw new IllegalStateException("Nonnull field \"zoom\" is null.");
            }
            throw new IllegalStateException("Nonnull field \"tilt\" is null.");
        }
        throw new IllegalStateException("Nonnull field \"bearing\" is null.");
    }

    public static o.k g(s3.m0 m0Var, float f6) {
        Point point;
        Object obj = m0Var.f2789a;
        if (obj instanceof n0) {
            k0 k0Var = ((n0) obj).f2801a;
            CameraPosition cameraPosition = new CameraPosition(L(k0Var.f2766b), k0Var.f2767d.floatValue(), k0Var.c.floatValue(), k0Var.f2765a.floatValue());
            try {
                a1.h g02 = t0.a.g0();
                Parcel c = g02.c();
                y0.p.c(c, cameraPosition);
                Parcel b6 = g02.b(c, 7);
                u0.a b7 = u0.b.b(b6.readStrongBinder());
                b6.recycle();
                return new o.k(b7);
            } catch (RemoteException e6) {
                throw new RuntimeException(e6);
            }
        } else if (obj instanceof s3.o0) {
            LatLng L = L(((s3.o0) obj).f2814a);
            try {
                a1.h g03 = t0.a.g0();
                Parcel c6 = g03.c();
                y0.p.c(c6, L);
                Parcel b8 = g03.b(c6, 8);
                u0.a b9 = u0.b.b(b8.readStrongBinder());
                b8.recycle();
                return new o.k(b9);
            } catch (RemoteException e7) {
                throw new RuntimeException(e7);
            }
        } else if (obj instanceof q0) {
            q0 q0Var = (q0) obj;
            LatLng L2 = L(q0Var.f2828a);
            float floatValue = q0Var.f2829b.floatValue();
            try {
                a1.h g04 = t0.a.g0();
                Parcel c7 = g04.c();
                y0.p.c(c7, L2);
                c7.writeFloat(floatValue);
                Parcel b10 = g04.b(c7, 9);
                u0.a b11 = u0.b.b(b10.readStrongBinder());
                b10.recycle();
                return new o.k(b11);
            } catch (RemoteException e8) {
                throw new RuntimeException(e8);
            }
        } else if (obj instanceof s3.p0) {
            s3.p0 p0Var = (s3.p0) obj;
            i1 i1Var = p0Var.f2823a;
            LatLngBounds latLngBounds = new LatLngBounds(L(i1Var.f2757b), L(i1Var.f2756a));
            int doubleValue = (int) (p0Var.f2824b.doubleValue() * f6);
            try {
                a1.h g05 = t0.a.g0();
                Parcel c8 = g05.c();
                y0.p.c(c8, latLngBounds);
                c8.writeInt(doubleValue);
                Parcel b12 = g05.b(c8, 10);
                u0.a b13 = u0.b.b(b12.readStrongBinder());
                b12.recycle();
                return new o.k(b13);
            } catch (RemoteException e9) {
                throw new RuntimeException(e9);
            }
        } else if (obj instanceof s3.r0) {
            s3.r0 r0Var = (s3.r0) obj;
            float floatValue2 = r0Var.f2832a.floatValue() * f6;
            float floatValue3 = r0Var.f2833b.floatValue() * f6;
            try {
                a1.h g06 = t0.a.g0();
                Parcel c9 = g06.c();
                c9.writeFloat(floatValue2);
                c9.writeFloat(floatValue3);
                Parcel b14 = g06.b(c9, 3);
                u0.a b15 = u0.b.b(b14.readStrongBinder());
                b14.recycle();
                return new o.k(b15);
            } catch (RemoteException e10) {
                throw new RuntimeException(e10);
            }
        } else if (obj instanceof s3.t0) {
            s3.t0 t0Var = (s3.t0) obj;
            a1 a1Var = t0Var.f2861b;
            if (a1Var == null) {
                point = null;
            } else {
                double d6 = f6;
                point = new Point((int) (a1Var.f2646a.doubleValue() * d6), (int) (a1Var.f2647b.doubleValue() * d6));
            }
            if (point != null) {
                float floatValue4 = t0Var.f2860a.floatValue();
                try {
                    a1.h g07 = t0.a.g0();
                    int i5 = point.x;
                    int i6 = point.y;
                    Parcel c10 = g07.c();
                    c10.writeFloat(floatValue4);
                    c10.writeInt(i5);
                    c10.writeInt(i6);
                    Parcel b16 = g07.b(c10, 6);
                    u0.a b17 = u0.b.b(b16.readStrongBinder());
                    b16.recycle();
                    return new o.k(b17);
                } catch (RemoteException e11) {
                    throw new RuntimeException(e11);
                }
            }
            float floatValue5 = t0Var.f2860a.floatValue();
            try {
                a1.h g08 = t0.a.g0();
                Parcel c11 = g08.c();
                c11.writeFloat(floatValue5);
                Parcel b18 = g08.b(c11, 5);
                u0.a b19 = u0.b.b(b18.readStrongBinder());
                b18.recycle();
                return new o.k(b19);
            } catch (RemoteException e12) {
                throw new RuntimeException(e12);
            }
        } else if (obj instanceof u0) {
            float floatValue6 = ((u0) obj).f2865a.floatValue();
            try {
                a1.h g09 = t0.a.g0();
                Parcel c12 = g09.c();
                c12.writeFloat(floatValue6);
                Parcel b20 = g09.b(c12, 4);
                u0.a b21 = u0.b.b(b20.readStrongBinder());
                b20.recycle();
                return new o.k(b21);
            } catch (RemoteException e13) {
                throw new RuntimeException(e13);
            }
        } else if (obj instanceof s0) {
            if (((s0) obj).f2846a.booleanValue()) {
                try {
                    a1.h g010 = t0.a.g0();
                    Parcel b22 = g010.b(g010.c(), 2);
                    u0.a b23 = u0.b.b(b22.readStrongBinder());
                    b22.recycle();
                    return new o.k(b23);
                } catch (RemoteException e14) {
                    throw new RuntimeException(e14);
                }
            }
            try {
                a1.h g011 = t0.a.g0();
                Parcel b24 = g011.b(g011.c(), 1);
                u0.a b25 = u0.b.b(b24.readStrongBinder());
                b24.recycle();
                return new o.k(b25);
            } catch (RemoteException e15) {
                throw new RuntimeException(e15);
            }
        } else {
            throw new IllegalArgumentException("PlatformCameraUpdate's cameraUpdate field must be one of the PlatformCameraUpdate... case classes.");
        }
    }

    public static b1.d h(s3.v0 v0Var, AssetManager assetManager, float f6) {
        int ordinal = v0Var.f2876a.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        if (v0Var.c != null) {
                            return new b1.g(S(v0Var.f2877b, assetManager, f6, new v0.j(26, 0)), v0Var.c.floatValue());
                        }
                        throw new IllegalArgumentException("A Custom Cap must specify a refWidth value.");
                    }
                    throw new IllegalArgumentException("Unrecognized PlatformCap type: " + v0Var.f2876a);
                }
                return new b1.c(2);
            }
            return new b1.c(1);
        }
        return new b1.c(0);
    }

    public static void i(String str, boolean z5, Object... objArr) {
        if (!z5) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    public static void j(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [s3.y0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1, types: [b1.l, java.lang.Object] */
    public static s3.y0 k(String str, o2.a aVar) {
        int c = aVar.c();
        String[] strArr = new String[c];
        s[] sVarArr = (s[]) aVar.b().toArray(new s[c]);
        ?? obj = new Object();
        obj.f345a = Double.POSITIVE_INFINITY;
        obj.f346b = Double.NEGATIVE_INFINITY;
        obj.c = Double.NaN;
        obj.f347d = Double.NaN;
        for (int i5 = 0; i5 < c; i5++) {
            s sVar = sVarArr[i5];
            obj.b(sVar.f2843a.c);
            strArr[i5] = sVar.c;
        }
        g1 M = M(aVar.d());
        i1 K = K(obj.a());
        List asList = Arrays.asList(strArr);
        ?? obj2 = new Object();
        if (str != null) {
            obj2.f2902a = str;
            obj2.f2903b = M;
            obj2.c = K;
            if (asList != null) {
                obj2.f2904d = asList;
                return obj2;
            }
            throw new IllegalStateException("Nonnull field \"markerIds\" is null.");
        }
        throw new IllegalStateException("Nonnull field \"clusterManagerId\" is null.");
    }

    public static w l(String str) {
        return new w("channel-error", a2.l.n("Unable to establish connection on channel: ", str, "."), "");
    }

    public static void m(String str, String str2, Object... objArr) {
        p(1, str, str2, objArr);
    }

    public static void n(ArrayList arrayList) {
        boolean z5;
        boolean z6;
        HashMap hashMap = new HashMap(arrayList.size());
        Iterator it = arrayList.iterator();
        while (true) {
            int i5 = 0;
            if (it.hasNext()) {
                p1.c cVar = (p1.c) it.next();
                p1.j jVar = new p1.j(cVar);
                for (p1.u uVar : cVar.f2387b) {
                    if (cVar.f2389e == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean z7 = !z6;
                    p1.k kVar = new p1.k(uVar, z7);
                    if (!hashMap.containsKey(kVar)) {
                        hashMap.put(kVar, new HashSet());
                    }
                    Set set = (Set) hashMap.get(kVar);
                    if (!set.isEmpty() && !z7) {
                        throw new IllegalArgumentException(String.format("Multiple components provide %s.", uVar));
                    }
                    set.add(jVar);
                }
            } else {
                for (Set<p1.j> set2 : hashMap.values()) {
                    for (p1.j jVar2 : set2) {
                        for (p1.l lVar : jVar2.f2402a.c) {
                            if (lVar.c == 0) {
                                if (lVar.f2407b == 2) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                Set<p1.j> set3 = (Set) hashMap.get(new p1.k(lVar.f2406a, z5));
                                if (set3 != null) {
                                    for (p1.j jVar3 : set3) {
                                        jVar2.f2403b.add(jVar3);
                                        jVar3.c.add(jVar2);
                                    }
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                for (Set set4 : hashMap.values()) {
                    hashSet.addAll(set4);
                }
                HashSet hashSet2 = new HashSet();
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    p1.j jVar4 = (p1.j) it2.next();
                    if (jVar4.c.isEmpty()) {
                        hashSet2.add(jVar4);
                    }
                }
                while (!hashSet2.isEmpty()) {
                    p1.j jVar5 = (p1.j) hashSet2.iterator().next();
                    hashSet2.remove(jVar5);
                    i5++;
                    Iterator it3 = jVar5.f2403b.iterator();
                    while (it3.hasNext()) {
                        p1.j jVar6 = (p1.j) it3.next();
                        jVar6.c.remove(jVar5);
                        if (jVar6.c.isEmpty()) {
                            hashSet2.add(jVar6);
                        }
                    }
                }
                if (i5 == arrayList.size()) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it4 = hashSet.iterator();
                while (it4.hasNext()) {
                    p1.j jVar7 = (p1.j) it4.next();
                    if (!jVar7.c.isEmpty() && !jVar7.f2403b.isEmpty()) {
                        arrayList2.add(jVar7.f2402a);
                    }
                }
                throw new RuntimeException("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
            }
        }
    }

    public static int o(int i5, int i6, RoundingMode roundingMode) {
        if (i6 != 0) {
            int i7 = i5 / i6;
            int i8 = i5 - (i6 * i7);
            if (i8 == 0) {
                return i7;
            }
            int i9 = ((i5 ^ i6) >> 31) | 1;
            switch (y1.d.f4263a[roundingMode.ordinal()]) {
                case 1:
                case 2:
                    return i7;
                case 3:
                    break;
                case 4:
                    if (i9 <= 0) {
                        return i7;
                    }
                    break;
                case 5:
                    if (i9 >= 0) {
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
                            if (!((roundingMode == RoundingMode.HALF_EVEN) & ((i7 & 1) != 0))) {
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

    public static void p(int i5, String str, String str2, Object... objArr) {
        if (i5 == 0) {
            throw null;
        }
        int i6 = i5 - 1;
        if (i6 >= c0.d(f4620a)) {
            String str3 = String.format("(%s) [%s]: ", "25.1.3", str) + String.format(str2, objArr);
            if (i5 == 0) {
                throw null;
            }
            if (i6 == 0) {
                Log.i("Firestore", str3);
            } else if (i6 == 1) {
                Log.w("Firestore", str3);
            } else if (i6 == 2) {
                throw new IllegalStateException("Trying to log something on level NONE");
            }
        }
    }

    public static void q(String str, Object... objArr) {
        throw new AssertionError("INTERNAL ASSERTION FAILED: " + String.format(str, objArr));
    }

    public static Object r(i4.h hVar, Object obj, p4.p pVar) {
        h4.i.g(pVar, "operation");
        return pVar.g(obj, hVar);
    }

    public static i4.h s(i4.h hVar, i4.i iVar) {
        h4.i.g(iVar, "key");
        if (h4.i.b(hVar.getKey(), iVar)) {
            return hVar;
        }
        return null;
    }

    public static String t(Context context) {
        File dataDir;
        if (Build.VERSION.SDK_INT >= 24) {
            dataDir = context.getDataDir();
            return dataDir.getPath();
        }
        return context.getApplicationInfo().dataDir;
    }

    public static final x4.e u(i4.e eVar) {
        x4.e eVar2;
        x4.e eVar3;
        if (!(eVar instanceof c5.h)) {
            return new x4.e(1, eVar);
        }
        c5.h hVar = (c5.h) eVar;
        hVar.getClass();
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c5.h.f536j;
            Object obj = atomicReferenceFieldUpdater.get(hVar);
            eVar2 = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(hVar, c5.i.f542b);
                eVar3 = null;
                break;
            } else if (obj instanceof x4.e) {
                g1.d dVar = c5.i.f542b;
                while (!atomicReferenceFieldUpdater.compareAndSet(hVar, obj, dVar)) {
                    if (atomicReferenceFieldUpdater.get(hVar) != obj) {
                        break;
                    }
                }
                eVar3 = (x4.e) obj;
                break loop0;
            } else if (obj != c5.i.f542b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (eVar3 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = x4.e.f4179i;
            Object obj2 = atomicReferenceFieldUpdater2.get(eVar3);
            if ((obj2 instanceof x4.l) && ((x4.l) obj2).c != null) {
                eVar3.n();
            } else {
                x4.e.f4178h.set(eVar3, 536870911);
                atomicReferenceFieldUpdater2.set(eVar3, x4.b.f4173a);
                eVar2 = eVar3;
            }
            if (eVar2 != null) {
                return eVar2;
            }
        }
        return new x4.e(2, eVar);
    }

    public static final void v(i4.j jVar, Throwable th) {
        try {
            x4.u uVar = (x4.u) jVar.p(t.c);
            if (uVar != null) {
                ((y4.b) uVar).O(jVar, th);
            } else {
                w(jVar, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                h4.i.a(runtimeException, th);
                th = runtimeException;
            }
            w(jVar, th);
        }
    }

    public static final void w(i4.j jVar, Throwable th) {
        Throwable runtimeException;
        for (x4.u uVar : c5.f.f535a) {
            try {
                ((y4.b) uVar).O(jVar, th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    h4.i.a(runtimeException, th);
                }
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, runtimeException);
            }
        }
        try {
            h4.i.a(th, new c5.g(jVar));
        } catch (Throwable unused) {
        }
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }

    public static void x(String str, boolean z5, Object... objArr) {
        if (z5) {
            return;
        }
        q(str, objArr);
        throw null;
    }

    public static void y(Object obj, String str, Object... objArr) {
        if (obj != null) {
            return;
        }
        q(str, objArr);
        throw null;
    }

    public static String z(s3.x0 x0Var, s3.c cVar) {
        cVar.c(x0Var.f2890a.booleanValue());
        cVar.g(x0Var.f2891b.intValue());
        cVar.d(x0Var.c.intValue());
        cVar.h((float) x0Var.f2893e.longValue());
        cVar.a(x0Var.f2894f.floatValue());
        cVar.m(T(x0Var.f2895g.a()));
        cVar.l(x0Var.f2896h.doubleValue());
        cVar.b(x0Var.f2892d.booleanValue());
        return x0Var.f2897i;
    }
}
