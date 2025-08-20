package o;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.lifecycle.l0;
import b1.b0;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.protobuf.e2;
import com.google.protobuf.f2;
import com.google.protobuf.g0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import m2.g2;
import m2.h2;
import m2.i0;
import m2.k0;
import o0.h0;
import u1.n1;
import u1.o0;
import v3.j1;
import v3.y1;
import x1.f0;
import x1.s0;
import x1.t0;
/* loaded from: classes.dex */
public final class a0 implements d2.a0, z0.e, j3.d, j3.n, b3.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2160a;

    /* renamed from: b  reason: collision with root package name */
    public Object f2161b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a0() {
        this(8);
        this.f2160a = 8;
    }

    public static h2 s(l1.p pVar) {
        g2 S = h2.S();
        e2 A = f2.A();
        A.f(pVar.c);
        A.d();
        f2.w((f2) A.f671d, (pVar.f1943d / 1000) * 1000);
        S.l(A);
        return (h2) S.b();
    }

    @Override // d2.a0
    public final void a(int i5) {
        ((f0) this.f2161b).e().a(i5);
    }

    @Override // d2.a0
    public final void b(o0.d dVar) {
        ((f0) this.f2161b).e().b(dVar);
    }

    @Override // d2.a0
    public final void c(o0.d dVar) {
        ((f0) this.f2161b).e().c(dVar);
    }

    @Override // d2.a0
    public final void d(int i5, y1 y1Var) {
        ((f0) this.f2161b).e().d(i5, y1Var);
    }

    @Override // d2.a0
    public final r1.g e(int i5) {
        return ((f0) this.f2161b).e().e(i5);
    }

    @Override // d2.a0
    public final void f(int i5, y1 y1Var) {
        ((f0) this.f2161b).e().f(i5, y1Var);
    }

    public final boolean g(a2.p pVar) {
        boolean z5 = true;
        if (pVar.c.size() % 2 != 1) {
            z5 = false;
        }
        z3.d.x("Expected a collection path.", z5, new Object[0]);
        String f6 = pVar.f();
        a2.p pVar2 = (a2.p) pVar.k();
        HashSet hashSet = (HashSet) ((HashMap) this.f2161b).get(f6);
        if (hashSet == null) {
            hashSet = new HashSet();
            ((HashMap) this.f2161b).put(f6, hashSet);
        }
        return hashSet.add(pVar2);
    }

    public final a2.o h(Map map, h0 h0Var) {
        if (!map.getClass().isArray()) {
            h2 o5 = o(e2.l.b(map, e2.k.f1084d), h0Var);
            if (o5.R() == 11) {
                return new a2.o(o5);
            }
            c cVar = e2.s.f1098a;
            throw new IllegalArgumentException("Invalid data. Data must be a Map<String, Object> or a suitable POJO object, but it was of type: ".concat(map.getClass().getName()));
        }
        throw new IllegalArgumentException("Invalid data. Data must be a Map<String, Object> or a suitable POJO object, but it was an array");
    }

    @Override // j3.d
    public final void i(ByteBuffer byteBuffer, c3.f fVar) {
        j3.t.f1850b.getClass();
        j3.t.b(byteBuffer);
        ((c3.b) this.f2161b).getClass();
        ((c3.b) this.f2161b).getClass();
    }

    public final h2 j(Object obj, h0 h0Var) {
        return o(e2.l.b(obj, e2.k.f1084d), h0Var);
    }

    public final String k(String str, String str2) {
        Context context = ((k3.a) this.f2161b).f1877b;
        if (str2 != null) {
            Locale a6 = k3.a.a(str2);
            Configuration configuration = new Configuration(((k3.a) this.f2161b).f1877b.getResources().getConfiguration());
            configuration.setLocale(a6);
            context = ((k3.a) this.f2161b).f1877b.createConfigurationContext(configuration);
        }
        int identifier = context.getResources().getIdentifier(str, "string", ((k3.a) this.f2161b).f1877b.getPackageName());
        if (identifier != 0) {
            return context.getResources().getString(identifier);
        }
        return null;
    }

    public final b0 l() {
        try {
            a1.k kVar = (a1.k) this.f2161b;
            Parcel b6 = kVar.b(kVar.c(), 3);
            b0 b0Var = (b0) y0.p.a(b6, b0.CREATOR);
            b6.recycle();
            return b0Var;
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final ArrayList m(List list) {
        l0 l0Var = new l0(t0.f3531f);
        ArrayList arrayList = new ArrayList(list.size());
        for (int i5 = 0; i5 < list.size(); i5++) {
            arrayList.add(j(list.get(i5), new h0((l0) l0Var.W().f2251d, null, true)));
        }
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0081, code lost:
        if (r10.equals("TextInput.hide") == false) goto L7;
     */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0322  */
    @Override // j3.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n(j3.m r43, i3.j r44) {
        /*
            Method dump skipped, instructions count: 2046
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.a0.n(j3.m, i3.j):void");
    }

    public final h2 o(Object obj, h0 h0Var) {
        g2 S;
        double doubleValue;
        long longValue;
        g0 b6;
        String name;
        b2.p kVar;
        g2 S2;
        a2.m mVar;
        boolean z5 = obj instanceof Map;
        Object obj2 = h0Var.f2251d;
        boolean z6 = true;
        if (z5) {
            Map map = (Map) obj;
            if (map.isEmpty()) {
                a2.m mVar2 = (a2.m) h0Var.f2252e;
                if (mVar2 != null && !mVar2.h()) {
                    h0Var.a((a2.m) h0Var.f2252e);
                }
                S2 = h2.S();
                S2.j(k0.w());
            } else {
                i0 B = k0.B();
                for (Map.Entry entry : map.entrySet()) {
                    if (entry.getKey() instanceof String) {
                        String str = (String) entry.getKey();
                        Object value = entry.getValue();
                        a2.m mVar3 = (a2.m) h0Var.f2252e;
                        if (mVar3 == null) {
                            mVar = null;
                        } else {
                            mVar = (a2.m) mVar3.b(str);
                        }
                        h0 h0Var2 = new h0((l0) obj2, mVar, false);
                        h0Var2.P(str);
                        h2 o5 = o(value, h0Var2);
                        if (o5 != null) {
                            B.f(o5, str);
                        }
                    } else {
                        throw h0Var.p(String.format("Non-String Map key (%s) is not allowed", entry.getValue()));
                    }
                }
                S2 = h2.S();
                S2.i(B);
            }
            return (h2) S2.b();
        } else if (obj instanceof u1.z) {
            u1.z zVar = (u1.z) obj;
            if (h0Var.q()) {
                Object obj3 = h0Var.f2252e;
                a2.m mVar4 = (a2.m) obj3;
                if (mVar4 != null) {
                    if (zVar instanceof u1.w) {
                        if (((t0) ((l0) obj2).f280a) == t0.f3529d) {
                            h0Var.a((a2.m) obj3);
                        } else if (((t0) ((l0) obj2).f280a) == t0.f3530e) {
                            if (((a2.m) obj3).c.size() <= 0) {
                                z6 = false;
                            }
                            z3.d.x("FieldValue.delete() at the top level should have already been handled.", z6, new Object[0]);
                            throw h0Var.p("FieldValue.delete() can only appear at the top level of your update data");
                        } else {
                            throw h0Var.p("FieldValue.delete() can only be used with update() and set() with SetOptions.merge()");
                        }
                    } else if (zVar instanceof u1.y) {
                        h0Var.b(mVar4, b2.n.f421a);
                    } else {
                        if (zVar instanceof u1.v) {
                            kVar = new b2.c(m(((u1.v) zVar).c));
                        } else if (zVar instanceof u1.u) {
                            kVar = new b2.c(m(((u1.u) zVar).c));
                        } else if (zVar instanceof u1.x) {
                            kVar = new b2.k(q(((u1.x) zVar).c, false));
                        } else {
                            Object[] objArr = new Object[1];
                            c cVar = e2.s.f1098a;
                            if (zVar == null) {
                                name = "null";
                            } else {
                                name = zVar.getClass().getName();
                            }
                            objArr[0] = name;
                            z3.d.q("Unknown FieldValue type: %s", objArr);
                            throw null;
                        }
                        h0Var.b((a2.m) h0Var.f2252e, kVar);
                    }
                    return null;
                }
                throw h0Var.p(String.format("%s() is not currently supported inside arrays", zVar.a()));
            }
            throw h0Var.p(String.format("%s() can only be used with set() and update()", zVar.a()));
        } else {
            a2.m mVar5 = (a2.m) h0Var.f2252e;
            if (mVar5 != null) {
                h0Var.a(mVar5);
            }
            if (obj instanceof List) {
                if (h0Var.c && ((t0) ((l0) obj2).f280a) != t0.f3532g) {
                    throw h0Var.p("Nested arrays are not supported");
                }
                m2.d B2 = m2.e.B();
                for (Object obj4 : (List) obj) {
                    h2 o6 = o(obj4, new h0((l0) obj2, null, true));
                    if (o6 == null) {
                        g2 S3 = h2.S();
                        S3.d();
                        h2.C((h2) S3.f671d);
                        o6 = (h2) S3.b();
                    }
                    B2.d();
                    m2.e.v((m2.e) B2.f671d, o6);
                }
                g2 S4 = h2.S();
                S4.f(B2);
                return (h2) S4.b();
            }
            if (obj == null) {
                g2 S5 = h2.S();
                S5.d();
                h2.C((h2) S5.f671d);
                b6 = S5.b();
            } else {
                if (obj instanceof Integer) {
                    S = h2.S();
                    longValue = ((Integer) obj).intValue();
                } else if (obj instanceof Long) {
                    S = h2.S();
                    longValue = ((Long) obj).longValue();
                } else {
                    if (obj instanceof Float) {
                        S = h2.S();
                        doubleValue = ((Float) obj).doubleValue();
                    } else if (obj instanceof Double) {
                        S = h2.S();
                        doubleValue = ((Double) obj).doubleValue();
                    } else {
                        if (obj instanceof Boolean) {
                            S = h2.S();
                            boolean booleanValue = ((Boolean) obj).booleanValue();
                            S.d();
                            h2.D((h2) S.f671d, booleanValue);
                        } else if (obj instanceof String) {
                            S = h2.S();
                            S.k((String) obj);
                        } else if (obj instanceof Date) {
                            return s(new l1.p((Date) obj));
                        } else {
                            if (obj instanceof l1.p) {
                                return s((l1.p) obj);
                            }
                            if (obj instanceof o0) {
                                o0 o0Var = (o0) obj;
                                S = h2.S();
                                y2.a A = y2.b.A();
                                A.d();
                                y2.b.v((y2.b) A.f671d, o0Var.c);
                                A.d();
                                y2.b.w((y2.b) A.f671d, o0Var.f3077d);
                                S.d();
                                h2.z((h2) S.f671d, (y2.b) A.b());
                            } else if (obj instanceof u1.g) {
                                S = h2.S();
                                S.d();
                                h2.x((h2) S.f671d, ((u1.g) obj).c);
                            } else if (obj instanceof u1.o) {
                                u1.o oVar = (u1.o) obj;
                                FirebaseFirestore firebaseFirestore = oVar.f3076b;
                                if (firebaseFirestore != null) {
                                    a2.f fVar = firebaseFirestore.c;
                                    if (!fVar.equals((a2.f) this.f2161b)) {
                                        a2.f fVar2 = (a2.f) this.f2161b;
                                        throw h0Var.p(String.format("Document reference is for database %s/%s but should be for database %s/%s", fVar.c, fVar.f35d, fVar2.c, fVar2.f35d));
                                    }
                                }
                                g2 S6 = h2.S();
                                a2.f fVar3 = (a2.f) this.f2161b;
                                String format = String.format("projects/%s/databases/%s/documents/%s", fVar3.c, fVar3.f35d, oVar.d());
                                S6.d();
                                h2.y((h2) S6.f671d, format);
                                return (h2) S6.b();
                            } else if (obj instanceof n1) {
                                i0 B3 = k0.B();
                                B3.f(a2.r.f57f, "__type__");
                                double[] dArr = ((n1) obj).f3074a;
                                ArrayList arrayList = new ArrayList(dArr.length);
                                for (int i5 = 0; i5 < dArr.length; i5++) {
                                    arrayList.add(i5, Double.valueOf(dArr[i5]));
                                }
                                B3.f(o(arrayList, h0Var), "value");
                                g2 S7 = h2.S();
                                S7.i(B3);
                                return (h2) S7.b();
                            } else if (!obj.getClass().isArray()) {
                                c cVar2 = e2.s.f1098a;
                                throw h0Var.p("Unsupported type: ".concat(obj.getClass().getName()));
                            } else {
                                throw h0Var.p("Arrays are not supported; use a List instead");
                            }
                        }
                        b6 = S.b();
                    }
                    S.g(doubleValue);
                    b6 = S.b();
                }
                S.h(longValue);
                b6 = S.b();
            }
            return (h2) b6;
        }
    }

    public final s0 p(Map map, b2.f fVar) {
        l0 l0Var = new l0(t0.f3529d);
        a2.o h5 = h(map, l0Var.W());
        if (fVar != null) {
            Set<a2.m> set = fVar.f406a;
            for (a2.m mVar : set) {
                Iterator it = ((Set) l0Var.f281b).iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (mVar.i((a2.m) it.next())) {
                            break;
                        }
                    } else {
                        Iterator it2 = ((ArrayList) l0Var.c).iterator();
                        while (it2.hasNext()) {
                            if (mVar.i(((b2.g) it2.next()).f407a)) {
                                break;
                            }
                        }
                        throw new IllegalArgumentException("Field '" + mVar.c() + "' is specified in your field mask but not in your input data.");
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it3 = ((ArrayList) l0Var.c).iterator();
            while (it3.hasNext()) {
                b2.g gVar = (b2.g) it3.next();
                a2.m mVar2 = gVar.f407a;
                Iterator it4 = set.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        if (((a2.m) it4.next()).i(mVar2)) {
                            arrayList.add(gVar);
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            return new s0(h5, fVar, Collections.unmodifiableList(arrayList), 0);
        }
        return new s0(h5, new b2.f((Set) l0Var.f281b), Collections.unmodifiableList((ArrayList) l0Var.c), 0);
    }

    public final h2 q(Object obj, boolean z5) {
        t0 t0Var;
        boolean z6;
        if (z5) {
            t0Var = t0.f3532g;
        } else {
            t0Var = t0.f3531f;
        }
        l0 l0Var = new l0(t0Var);
        h2 j5 = j(obj, l0Var.W());
        if (j5 != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        z3.d.x("Parsed data should not be null.", z6, new Object[0]);
        z3.d.x("Field transforms should have been disallowed.", ((ArrayList) l0Var.c).isEmpty(), new Object[0]);
        return j5;
    }

    public final s0 r(Map map) {
        l0 l0Var = new l0(t0.c);
        return new s0(h(map, l0Var.W()), null, Collections.unmodifiableList((ArrayList) l0Var.c), 0);
    }

    public final s0 t(Map map) {
        l0 l0Var = new l0(t0.f3530e);
        h0 W = l0Var.W();
        a2.o oVar = new a2.o();
        for (Map.Entry entry : map.entrySet()) {
            u1.t a6 = u1.t.a((String) entry.getKey());
            Object value = entry.getValue();
            boolean z5 = value instanceof u1.w;
            a2.m mVar = a6.f3089a;
            if (z5) {
                W.a(mVar);
            } else {
                h2 j5 = j(value, W.d(mVar));
                if (j5 != null) {
                    W.a(mVar);
                    oVar.g(mVar, j5);
                }
            }
        }
        return new s0(oVar, new b2.f((Set) l0Var.f281b), Collections.unmodifiableList((ArrayList) l0Var.c), 1);
    }

    public final void u(Exception exc) {
        q1.i iVar = (q1.i) this.f2161b;
        int i5 = q1.i.f2535k;
        iVar.getClass();
        if (h.h.f1372h.d(iVar, null, new h.c(exc))) {
            h.h.c(iVar);
        }
    }

    public final void v(j1 j1Var, byte[] bArr) {
        f4.b.d();
        try {
            String str = "/" + ((y3.l) this.f2161b).f4325j.f3234b;
            if (bArr != null) {
                ((y3.l) this.f2161b).f4331q = true;
                str = str + "?" + i1.e.c.c(bArr);
            }
            synchronized (((y3.l) this.f2161b).f4329n.f4321x) {
                y3.k.m(((y3.l) this.f2161b).f4329n, j1Var, str);
            }
            f4.b.f1274a.getClass();
        } catch (Throwable th) {
            try {
                f4.b.f1274a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // z0.e
    public final void z(b1.n nVar) {
        int[] iArr = q2.i.f2568r;
        ((q2.i) this.f2161b).getClass();
    }

    public a0(int i5) {
        this.f2160a = i5;
        if (i5 == 8) {
            this.f2161b = a2.i.f39e;
        } else if (i5 != 19) {
            this.f2161b = new HashMap();
        }
    }

    public /* synthetic */ a0(int i5, Object obj) {
        this.f2160a = i5;
        this.f2161b = obj;
    }

    public a0(ClassLoader classLoader) {
        this.f2160a = 1;
        this.f2161b = classLoader;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a0(f0 f0Var) {
        this(6, f0Var);
        this.f2160a = 6;
    }
}
