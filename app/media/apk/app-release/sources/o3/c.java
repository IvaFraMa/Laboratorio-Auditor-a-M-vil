package o3;

import android.util.Log;
import com.google.firebase.firestore.FirebaseFirestore;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import u1.a1;
import u1.d1;
import u1.e1;
import u1.g1;
import u1.j1;
import u1.k0;
import u1.l0;
import u1.n1;
import u1.o0;
import u1.u0;
import x1.i0;
/* loaded from: classes.dex */
public class c extends j3.r {

    /* renamed from: d  reason: collision with root package name */
    public static final c f2312d = new Object();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0085, code lost:
        if (r1.equals(">") == false) goto L5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static u1.c0 l(java.util.Map r8) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o3.c.l(java.util.Map):u1.c0");
    }

    public static Object[] m(Object obj) {
        if (obj instanceof List) {
            return ((List) obj).toArray();
        }
        if (obj == null) {
            return new ArrayList().toArray();
        }
        throw new IllegalArgumentException(String.format("java.util.List was expected, unable to convert '%s' to an object array", obj.getClass().getCanonicalName()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v46, types: [java.lang.Object, u1.v0, u1.w0] */
    @Override // j3.r
    public Object f(byte b6, ByteBuffer byteBuffer) {
        FirebaseFirestore j5;
        d1 b7;
        int i5;
        switch (b6) {
            case -76:
                return new Date(byteBuffer.getLong());
            case -75:
                j3.r.b(8, byteBuffer);
                return new o0(byteBuffer.getDouble(), byteBuffer.getDouble());
            case -74:
                return ((FirebaseFirestore) e(byteBuffer)).d((String) e(byteBuffer));
            case -73:
                int d6 = j3.r.d(byteBuffer);
                byte[] bArr = new byte[d6];
                byteBuffer.get(bArr);
                return new u1.g(com.google.protobuf.n.k(bArr, 0, d6));
            case -72:
                return new u1.v(Arrays.asList(m(e(byteBuffer))));
            case -71:
                return new u1.u(Arrays.asList(m(e(byteBuffer))));
            case -70:
                return u1.z.f3103a;
            case -69:
                return u1.z.f3104b;
            case -68:
                return new l1.p(byteBuffer.getLong(), byteBuffer.getInt());
            case -67:
                return new u1.x(Double.valueOf(((Number) e(byteBuffer)).doubleValue()));
            case -66:
                return new u1.x(Long.valueOf(((Number) e(byteBuffer)).intValue()));
            case -65:
                return u1.t.c;
            case -64:
                int d7 = j3.r.d(byteBuffer);
                ArrayList arrayList = new ArrayList(d7);
                for (int i6 = 0; i6 < d7; i6++) {
                    arrayList.add(e(byteBuffer));
                }
                return u1.t.b((String[]) arrayList.toArray(new String[0]));
            case -63:
                return Double.valueOf(Double.NaN);
            case -62:
                return Double.valueOf(Double.POSITIVE_INFINITY);
            case -61:
                return Double.valueOf(Double.NEGATIVE_INFINITY);
            case -60:
                String str = (String) e(byteBuffer);
                String str2 = (String) e(byteBuffer);
                l0 l0Var = (l0) e(byteBuffer);
                synchronized (g.f2326h) {
                    try {
                        j5 = g.j(str, str2);
                        if (j5 == null) {
                            j5 = FirebaseFirestore.e(l1.h.e(str), str2);
                            j5.g(l0Var);
                            g.o(j5, str2);
                        }
                    } finally {
                    }
                }
                return j5;
            case -59:
                try {
                    Map map = (Map) e(byteBuffer);
                    Object obj = map.get("firestore");
                    Objects.requireNonNull(obj);
                    FirebaseFirestore firebaseFirestore = (FirebaseFirestore) obj;
                    Object obj2 = map.get("path");
                    Objects.requireNonNull(obj2);
                    String str3 = (String) obj2;
                    boolean booleanValue = ((Boolean) map.get("isCollectionGroup")).booleanValue();
                    Map map2 = (Map) map.get("parameters");
                    if (booleanValue) {
                        b7 = firebaseFirestore.c(str3);
                    } else {
                        b7 = firebaseFirestore.b(str3);
                    }
                    if (map2 != null) {
                        if (map2.containsKey("filters")) {
                            Object obj3 = map2.get("filters");
                            Objects.requireNonNull(obj3);
                            b7 = b7.j(l((Map) obj3));
                        }
                        Object obj4 = map2.get("where");
                        Objects.requireNonNull(obj4);
                        for (List list : (List) obj4) {
                            u1.t tVar = (u1.t) list.get(0);
                            String str4 = (String) list.get(1);
                            Object obj5 = list.get(2);
                            if ("==".equals(str4)) {
                                b7.getClass();
                                b7 = b7.j(new u1.b0(tVar, x1.o.f3486f, obj5));
                            } else if ("!=".equals(str4)) {
                                b7.getClass();
                                b7 = b7.j(new u1.b0(tVar, x1.o.f3487g, obj5));
                            } else if ("<".equals(str4)) {
                                b7.getClass();
                                b7 = b7.j(new u1.b0(tVar, x1.o.f3484d, obj5));
                            } else if ("<=".equals(str4)) {
                                b7.getClass();
                                b7 = b7.j(new u1.b0(tVar, x1.o.f3485e, obj5));
                            } else if (">".equals(str4)) {
                                b7.getClass();
                                b7 = b7.j(new u1.b0(tVar, x1.o.f3488h, obj5));
                            } else if (">=".equals(str4)) {
                                b7.getClass();
                                b7 = b7.j(new u1.b0(tVar, x1.o.f3489i, obj5));
                            } else if ("array-contains".equals(str4)) {
                                b7.getClass();
                                b7 = b7.j(new u1.b0(tVar, x1.o.f3490j, obj5));
                            } else if ("array-contains-any".equals(str4)) {
                                b7.getClass();
                                b7 = b7.j(new u1.b0(tVar, x1.o.f3491k, (List) obj5));
                            } else if ("in".equals(str4)) {
                                b7.getClass();
                                b7 = b7.j(new u1.b0(tVar, x1.o.f3492l, (List) obj5));
                            } else if ("not-in".equals(str4)) {
                                b7.getClass();
                                b7 = b7.j(new u1.b0(tVar, x1.o.f3493m, (List) obj5));
                            } else {
                                Log.w("FLTFirestoreMsgCodec", "An invalid query operator " + str4 + " was received but not handled.");
                            }
                        }
                        Number number = (Number) map2.get("limit");
                        if (number != null) {
                            b7 = b7.d(number.longValue());
                        }
                        Number number2 = (Number) map2.get("limitToLast");
                        if (number2 != null) {
                            b7 = b7.e(number2.longValue());
                        }
                        List<List> list2 = (List) map2.get("orderBy");
                        if (list2 != null) {
                            for (List list3 : list2) {
                                u1.t tVar2 = (u1.t) list3.get(0);
                                if (((Boolean) list3.get(1)).booleanValue()) {
                                    i5 = 2;
                                } else {
                                    i5 = 1;
                                }
                                b7 = b7.f(tVar2, i5);
                            }
                            List list4 = (List) map2.get("startAt");
                            if (list4 != null) {
                                Object[] array = list4.toArray();
                                Objects.requireNonNull(array);
                                x1.f b8 = b7.b("startAt", true, array);
                                i0 i0Var = b7.f3008a;
                                b7 = new d1(new i0(i0Var.f3442f, i0Var.f3443g, i0Var.f3441e, i0Var.f3438a, i0Var.f3444h, i0Var.f3445i, b8, i0Var.f3447k), b7.f3009b);
                            }
                            List list5 = (List) map2.get("startAfter");
                            if (list5 != null) {
                                Object[] array2 = list5.toArray();
                                Objects.requireNonNull(array2);
                                x1.f b9 = b7.b("startAfter", false, array2);
                                i0 i0Var2 = b7.f3008a;
                                b7 = new d1(new i0(i0Var2.f3442f, i0Var2.f3443g, i0Var2.f3441e, i0Var2.f3438a, i0Var2.f3444h, i0Var2.f3445i, b9, i0Var2.f3447k), b7.f3009b);
                            }
                            List list6 = (List) map2.get("endAt");
                            if (list6 != null) {
                                Object[] array3 = list6.toArray();
                                Objects.requireNonNull(array3);
                                x1.f b10 = b7.b("endAt", true, array3);
                                i0 i0Var3 = b7.f3008a;
                                b7 = new d1(new i0(i0Var3.f3442f, i0Var3.f3443g, i0Var3.f3441e, i0Var3.f3438a, i0Var3.f3444h, i0Var3.f3445i, i0Var3.f3446j, b10), b7.f3009b);
                            }
                            List list7 = (List) map2.get("endBefore");
                            if (list7 != null) {
                                Object[] array4 = list7.toArray();
                                Objects.requireNonNull(array4);
                                x1.f b11 = b7.b("endBefore", false, array4);
                                i0 i0Var4 = b7.f3008a;
                                return new d1(new i0(i0Var4.f3442f, i0Var4.f3443g, i0Var4.f3441e, i0Var4.f3438a, i0Var4.f3444h, i0Var4.f3445i, i0Var4.f3446j, b11), b7.f3009b);
                            }
                            return b7;
                        }
                        return b7;
                    }
                    return b7;
                } catch (Exception e6) {
                    Log.e("FLTFirestoreMsgCodec", "An error occurred while parsing query arguments, this is most likely an error with this SDK.", e6);
                    return null;
                }
            case -58:
                Map map3 = (Map) e(byteBuffer);
                k0 k0Var = new k0();
                if (map3.get("persistenceEnabled") != null) {
                    if (Boolean.TRUE.equals((Boolean) map3.get("persistenceEnabled"))) {
                        long j6 = 104857600;
                        if (map3.get("cacheSizeBytes") != null) {
                            Long l5 = 104857600L;
                            Object obj6 = map3.get("cacheSizeBytes");
                            if (obj6 instanceof Long) {
                                l5 = (Long) obj6;
                            } else if (obj6 instanceof Integer) {
                                l5 = Long.valueOf(((Integer) obj6).intValue());
                            }
                            if (l5.longValue() == -1) {
                                j6 = -1;
                            } else {
                                j6 = l5.longValue();
                            }
                        }
                        k0Var.b(new a1(j6));
                    } else {
                        ?? obj7 = new Object();
                        obj7.f3100a = new v0.j(10);
                        k0Var.b(obj7);
                    }
                }
                if (map3.get("host") != null) {
                    Object obj8 = map3.get("host");
                    Objects.requireNonNull(obj8);
                    k0Var.f3050a = (String) obj8;
                    if (map3.get("sslEnabled") != null) {
                        Object obj9 = map3.get("sslEnabled");
                        Objects.requireNonNull(obj9);
                        k0Var.f3051b = ((Boolean) obj9).booleanValue();
                    }
                }
                return k0Var.a();
            case -57:
                ArrayList arrayList2 = (ArrayList) e(byteBuffer);
                double[] dArr = new double[arrayList2.size()];
                for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                    Double d8 = (Double) arrayList2.get(i7);
                    Objects.requireNonNull(d8, "Null value at index " + i7);
                    dArr[i7] = d8.doubleValue();
                }
                return new n1(dArr);
            default:
                return super.f(b6, byteBuffer);
        }
    }

    @Override // j3.r
    public void k(j3.q qVar, Object obj) {
        int i5;
        String str;
        Map b6;
        Map b7;
        Object obj2;
        if (obj instanceof Date) {
            qVar.write(-76);
            j3.r.i(qVar, ((Date) obj).getTime());
        } else if (obj instanceof l1.p) {
            qVar.write(-68);
            l1.p pVar = (l1.p) obj;
            j3.r.i(qVar, pVar.c);
            j3.r.h(qVar, pVar.f1943d);
        } else if (obj instanceof o0) {
            qVar.write(-75);
            j3.r.g(qVar, 8);
            o0 o0Var = (o0) obj;
            j3.r.i(qVar, Double.doubleToLongBits(o0Var.c));
            j3.r.i(qVar, Double.doubleToLongBits(o0Var.f3077d));
        } else {
            if (obj instanceof n1) {
                qVar.write(-57);
                obj2 = (double[]) ((n1) obj).f3074a.clone();
            } else if (obj instanceof u1.o) {
                qVar.write(-74);
                u1.o oVar = (u1.o) obj;
                FirebaseFirestore firebaseFirestore = oVar.f3076b;
                l1.h hVar = firebaseFirestore.f639g;
                hVar.a();
                k(qVar, hVar.f1917b);
                k(qVar, oVar.d());
                synchronized (g.f2326h) {
                    obj2 = g.h(firebaseFirestore).f2309b;
                }
            } else {
                boolean z5 = false;
                String str2 = null;
                if (obj instanceof u1.q) {
                    u1.q qVar2 = (u1.q) obj;
                    HashMap hashMap = new HashMap();
                    a2.i iVar = qVar2.f3082b;
                    iVar.getClass();
                    hashMap.put("path", iVar.c.c());
                    if (qVar2.c != null) {
                        z5 = true;
                    }
                    if (z5) {
                        u1.p pVar2 = (u1.p) g.f2327i.get(Integer.valueOf(qVar2.hashCode()));
                        if (pVar2 != null) {
                            b7 = qVar2.a(pVar2);
                        } else {
                            b7 = qVar2.b();
                        }
                        hashMap.put("data", b7);
                    } else {
                        hashMap.put("data", null);
                    }
                    hashMap.put("metadata", qVar2.f3083d);
                    g.f2327i.remove(Integer.valueOf(qVar2.hashCode()));
                    k(qVar, hashMap);
                    return;
                } else if (obj instanceof g1) {
                    g1 g1Var = (g1) obj;
                    ArrayList arrayList = new ArrayList();
                    HashMap hashMap2 = new HashMap();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    u1.p pVar3 = (u1.p) g.f2327i.get(Integer.valueOf(g1Var.hashCode()));
                    Iterator it = g1Var.g().iterator();
                    while (it.hasNext()) {
                        u1.q qVar3 = (u1.q) it.next();
                        a2.i iVar2 = qVar3.f3082b;
                        iVar2.getClass();
                        arrayList.add(iVar2.c.c());
                        if (pVar3 != null) {
                            b6 = qVar3.a(pVar3);
                        } else {
                            b6 = qVar3.b();
                        }
                        arrayList2.add(b6);
                        arrayList3.add(qVar3.f3083d);
                    }
                    hashMap2.put("paths", arrayList);
                    hashMap2.put("documents", arrayList2);
                    hashMap2.put("metadatas", arrayList3);
                    hashMap2.put("documentChanges", g1Var.f());
                    hashMap2.put("metadata", g1Var.f3025h);
                    g.f2327i.remove(Integer.valueOf(g1Var.hashCode()));
                    k(qVar, hashMap2);
                    return;
                } else if (obj instanceof u1.i) {
                    u1.i iVar3 = (u1.i) obj;
                    HashMap hashMap3 = new HashMap();
                    int d6 = q.c0.d(iVar3.f3028a);
                    if (d6 != 0) {
                        if (d6 != 1) {
                            if (d6 == 2) {
                                str2 = "DocumentChangeType.removed";
                            }
                        } else {
                            str2 = "DocumentChangeType.modified";
                        }
                    } else {
                        str2 = "DocumentChangeType.added";
                    }
                    hashMap3.put("type", str2);
                    e1 e1Var = iVar3.f3029b;
                    hashMap3.put("data", e1Var.b());
                    a2.i iVar4 = e1Var.f3082b;
                    iVar4.getClass();
                    hashMap3.put("path", iVar4.c.c());
                    hashMap3.put("oldIndex", Integer.valueOf(iVar3.c));
                    hashMap3.put("newIndex", Integer.valueOf(iVar3.f3030d));
                    hashMap3.put("metadata", e1Var.f3083d);
                    k(qVar, hashMap3);
                    return;
                } else if (obj instanceof u0) {
                    u0 u0Var = (u0) obj;
                    HashMap hashMap4 = new HashMap();
                    hashMap4.put("bytesLoaded", Long.valueOf(u0Var.c));
                    hashMap4.put("documentsLoaded", Integer.valueOf(u0Var.f3095a));
                    hashMap4.put("totalBytes", Long.valueOf(u0Var.f3097d));
                    hashMap4.put("totalDocuments", Integer.valueOf(u0Var.f3096b));
                    int d7 = q.c0.d(u0Var.f3098e);
                    if (d7 != 0) {
                        str = "running";
                        if (d7 != 1 && d7 == 2) {
                            str = "success";
                        }
                    } else {
                        str = "error";
                    }
                    hashMap4.put("taskState", str);
                    k(qVar, hashMap4);
                    return;
                } else if (obj instanceof j1) {
                    j1 j1Var = (j1) obj;
                    HashMap hashMap5 = new HashMap();
                    hashMap5.put("hasPendingWrites", Boolean.valueOf(j1Var.f3046a));
                    hashMap5.put("isFromCache", Boolean.valueOf(j1Var.f3047b));
                    k(qVar, hashMap5);
                    return;
                } else if (obj instanceof u1.g) {
                    qVar.write(-73);
                    byte[] u5 = ((u1.g) obj).c.u();
                    j3.r.j(qVar, u5.length);
                    qVar.write(u5, 0, u5.length);
                    return;
                } else {
                    if (obj instanceof Double) {
                        Double d8 = (Double) obj;
                        if (Double.isNaN(d8.doubleValue())) {
                            i5 = -63;
                        } else if (d8.equals(Double.valueOf(Double.NEGATIVE_INFINITY))) {
                            i5 = -61;
                        } else if (d8.equals(Double.valueOf(Double.POSITIVE_INFINITY))) {
                            i5 = -62;
                        }
                        qVar.write(i5);
                        return;
                    }
                    super.k(qVar, obj);
                    return;
                }
            }
            k(qVar, obj2);
        }
    }
}
