package o3;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public final class q extends c {

    /* renamed from: e  reason: collision with root package name */
    public static final q f2353e = new Object();

    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object, o3.i] */
    /* JADX WARN: Type inference failed for: r10v12, types: [java.lang.Object, o3.y] */
    /* JADX WARN: Type inference failed for: r10v15, types: [o3.z, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v16, types: [java.lang.Object, o3.a0] */
    /* JADX WARN: Type inference failed for: r10v2, types: [o3.j, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v20, types: [o3.c0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v3, types: [o3.n, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Object, o3.r] */
    /* JADX WARN: Type inference failed for: r10v8, types: [o3.u, java.lang.Object] */
    @Override // o3.c, j3.r
    public final Object f(byte b6, ByteBuffer byteBuffer) {
        int i5;
        w a6;
        long longValue;
        Long valueOf;
        long longValue2;
        long longValue3;
        Long valueOf2;
        long longValue4;
        int i6 = 0;
        v vVar = null;
        v vVar2 = null;
        b0 b0Var = null;
        Long l5 = null;
        Long l6 = null;
        x xVar = null;
        switch (b6) {
            case Byte.MIN_VALUE:
                ArrayList arrayList = (ArrayList) e(byteBuffer);
                ?? obj = new Object();
                l lVar = l.values()[((Integer) arrayList.get(0)).intValue()];
                if (lVar != null) {
                    obj.f2335a = lVar;
                    obj.f2336b = (String) arrayList.get(1);
                    return obj;
                }
                throw new IllegalStateException("Nonnull field \"type\" is null.");
            case -127:
                ArrayList arrayList2 = (ArrayList) e(byteBuffer);
                ?? obj2 = new Object();
                obj2.a(l.values()[((Integer) arrayList2.get(0)).intValue()]);
                obj2.f2338b = (String) arrayList2.get(1);
                obj2.c = (Double) arrayList2.get(2);
                return obj2;
            case -126:
                ArrayList arrayList3 = (ArrayList) e(byteBuffer);
                ?? obj3 = new Object();
                String str = (String) arrayList3.get(0);
                if (str != null) {
                    obj3.f2347a = str;
                    obj3.f2348b = (Map) arrayList3.get(1);
                    Object obj4 = arrayList3.get(2);
                    if (obj4 != null) {
                        vVar = v.a((ArrayList) obj4);
                    }
                    obj3.c = vVar;
                    Object obj5 = arrayList3.get(3);
                    if (obj5 == null) {
                        i5 = 0;
                    } else {
                        i5 = q.c0.e(3)[((Integer) obj5).intValue()];
                    }
                    obj3.f2349d = i5;
                    Object obj6 = arrayList3.get(4);
                    if (obj6 != null) {
                        i6 = q.c0.e(3)[((Integer) obj6).intValue()];
                    }
                    obj3.f2350e = i6;
                    return obj3;
                }
                throw new IllegalStateException("Nonnull field \"path\" is null.");
            case -125:
                ArrayList arrayList4 = (ArrayList) e(byteBuffer);
                ?? obj7 = new Object();
                String str2 = (String) arrayList4.get(0);
                if (str2 != null) {
                    obj7.f2354a = str2;
                    Object obj8 = arrayList4.get(1);
                    if (obj8 != null) {
                        xVar = x.a((ArrayList) obj8);
                    }
                    if (xVar != null) {
                        obj7.f2355b = xVar;
                        String str3 = (String) arrayList4.get(2);
                        if (str3 != null) {
                            obj7.c = str3;
                            return obj7;
                        }
                        throw new IllegalStateException("Nonnull field \"databaseURL\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"settings\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"appName\" is null.");
            case -124:
                ArrayList arrayList5 = (ArrayList) e(byteBuffer);
                ?? obj9 = new Object();
                m mVar = m.values()[((Integer) arrayList5.get(0)).intValue()];
                if (mVar != null) {
                    obj9.f2357a = mVar;
                    Object obj10 = arrayList5.get(1);
                    if (obj10 == null) {
                        a6 = null;
                    } else {
                        a6 = w.a((ArrayList) obj10);
                    }
                    if (a6 != null) {
                        obj9.f2358b = a6;
                        Object obj11 = arrayList5.get(2);
                        if (obj11 == null) {
                            valueOf = null;
                        } else {
                            if (obj11 instanceof Integer) {
                                longValue = ((Integer) obj11).intValue();
                            } else {
                                longValue = ((Long) obj11).longValue();
                            }
                            valueOf = Long.valueOf(longValue);
                        }
                        if (valueOf != null) {
                            obj9.c = valueOf;
                            Object obj12 = arrayList5.get(3);
                            if (obj12 != null) {
                                if (obj12 instanceof Integer) {
                                    longValue2 = ((Integer) obj12).intValue();
                                } else {
                                    longValue2 = ((Long) obj12).longValue();
                                }
                                l6 = Long.valueOf(longValue2);
                            }
                            if (l6 != null) {
                                obj9.f2359d = l6;
                                return obj9;
                            }
                            throw new IllegalStateException("Nonnull field \"newIndex\" is null.");
                        }
                        throw new IllegalStateException("Nonnull field \"oldIndex\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"document\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"type\" is null.");
            case -123:
                return v.a((ArrayList) e(byteBuffer));
            case -122:
                return w.a((ArrayList) e(byteBuffer));
            case -121:
                return x.a((ArrayList) e(byteBuffer));
            case -120:
                ArrayList arrayList6 = (ArrayList) e(byteBuffer);
                ?? obj13 = new Object();
                int i7 = q.c0.e(3)[((Integer) arrayList6.get(0)).intValue()];
                if (i7 != 0) {
                    obj13.f2368a = i7;
                    int i8 = q.c0.e(3)[((Integer) arrayList6.get(1)).intValue()];
                    if (i8 != 0) {
                        obj13.f2369b = i8;
                        return obj13;
                    }
                    throw new IllegalStateException("Nonnull field \"serverTimestampBehavior\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"source\" is null.");
            case -119:
                ArrayList arrayList7 = (ArrayList) e(byteBuffer);
                ?? obj14 = new Object();
                obj14.f2370a = (List) arrayList7.get(0);
                obj14.f2371b = (List) arrayList7.get(1);
                Object obj15 = arrayList7.get(2);
                if (obj15 == null) {
                    valueOf2 = null;
                } else {
                    if (obj15 instanceof Integer) {
                        longValue3 = ((Integer) obj15).intValue();
                    } else {
                        longValue3 = ((Long) obj15).longValue();
                    }
                    valueOf2 = Long.valueOf(longValue3);
                }
                obj14.c = valueOf2;
                Object obj16 = arrayList7.get(3);
                if (obj16 != null) {
                    if (obj16 instanceof Integer) {
                        longValue4 = ((Integer) obj16).intValue();
                    } else {
                        longValue4 = ((Long) obj16).longValue();
                    }
                    l5 = Long.valueOf(longValue4);
                }
                obj14.f2372d = l5;
                obj14.f2373e = (List) arrayList7.get(4);
                obj14.f2374f = (List) arrayList7.get(5);
                obj14.f2375g = (List) arrayList7.get(6);
                obj14.f2376h = (List) arrayList7.get(7);
                obj14.f2377i = (Map) arrayList7.get(8);
                return obj14;
            case -118:
                ArrayList arrayList8 = (ArrayList) e(byteBuffer);
                ?? obj17 = new Object();
                List list = (List) arrayList8.get(0);
                if (list != null) {
                    obj17.f2306a = list;
                    List list2 = (List) arrayList8.get(1);
                    if (list2 != null) {
                        obj17.f2307b = list2;
                        Object obj18 = arrayList8.get(2);
                        if (obj18 != null) {
                            b0Var = b0.a((ArrayList) obj18);
                        }
                        if (b0Var != null) {
                            obj17.c = b0Var;
                            return obj17;
                        }
                        throw new IllegalStateException("Nonnull field \"metadata\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"documentChanges\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"documents\" is null.");
            case -117:
                return b0.a((ArrayList) e(byteBuffer));
            case -116:
                ArrayList arrayList9 = (ArrayList) e(byteBuffer);
                ?? obj19 = new Object();
                int i9 = q.c0.e(4)[((Integer) arrayList9.get(0)).intValue()];
                if (i9 != 0) {
                    obj19.f2313a = i9;
                    String str4 = (String) arrayList9.get(1);
                    if (str4 != null) {
                        obj19.f2314b = str4;
                        obj19.c = (Map) arrayList9.get(2);
                        Object obj20 = arrayList9.get(3);
                        if (obj20 != null) {
                            vVar2 = v.a((ArrayList) obj20);
                        }
                        obj19.f2315d = vVar2;
                        return obj19;
                    }
                    throw new IllegalStateException("Nonnull field \"path\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"type\" is null.");
            default:
                return super.f(b6, byteBuffer);
        }
    }

    @Override // o3.c, j3.r
    public final void k(j3.q qVar, Object obj) {
        Integer valueOf;
        Object b6;
        ArrayList arrayList;
        Integer valueOf2;
        ArrayList b7;
        Integer valueOf3;
        Object obj2 = null;
        if (obj instanceof i) {
            qVar.write(128);
            i iVar = (i) obj;
            iVar.getClass();
            arrayList = new ArrayList(2);
            l lVar = iVar.f2335a;
            if (lVar != null) {
                obj2 = Integer.valueOf(lVar.c);
            }
            arrayList.add(obj2);
            arrayList.add(iVar.f2336b);
        } else if (obj instanceof j) {
            qVar.write(129);
            j jVar = (j) obj;
            jVar.getClass();
            arrayList = new ArrayList(3);
            l lVar2 = jVar.f2337a;
            if (lVar2 != null) {
                obj2 = Integer.valueOf(lVar2.c);
            }
            arrayList.add(obj2);
            arrayList.add(jVar.f2338b);
            arrayList.add(jVar.c);
        } else if (obj instanceof n) {
            qVar.write(130);
            n nVar = (n) obj;
            nVar.getClass();
            arrayList = new ArrayList(5);
            arrayList.add(nVar.f2347a);
            arrayList.add(nVar.f2348b);
            v vVar = nVar.c;
            if (vVar == null) {
                b7 = null;
            } else {
                b7 = vVar.b();
            }
            arrayList.add(b7);
            int i5 = nVar.f2349d;
            if (i5 == 0) {
                valueOf3 = null;
            } else {
                valueOf3 = Integer.valueOf(q.c0.d(i5));
            }
            arrayList.add(valueOf3);
            int i6 = nVar.f2350e;
            if (i6 != 0) {
                obj2 = Integer.valueOf(q.c0.d(i6));
            }
            arrayList.add(obj2);
        } else if (obj instanceof r) {
            qVar.write(131);
            r rVar = (r) obj;
            rVar.getClass();
            arrayList = new ArrayList(3);
            arrayList.add(rVar.f2354a);
            x xVar = rVar.f2355b;
            if (xVar != null) {
                obj2 = xVar.b();
            }
            arrayList.add(obj2);
            arrayList.add(rVar.c);
        } else {
            if (obj instanceof u) {
                qVar.write(132);
                b6 = ((u) obj).a();
            } else if (obj instanceof v) {
                qVar.write(133);
                b6 = ((v) obj).b();
            } else if (obj instanceof w) {
                qVar.write(134);
                b6 = ((w) obj).b();
            } else if (obj instanceof x) {
                qVar.write(135);
                b6 = ((x) obj).b();
            } else if (obj instanceof y) {
                qVar.write(136);
                y yVar = (y) obj;
                yVar.getClass();
                arrayList = new ArrayList(2);
                int i7 = yVar.f2368a;
                if (i7 == 0) {
                    valueOf2 = null;
                } else {
                    valueOf2 = Integer.valueOf(q.c0.d(i7));
                }
                arrayList.add(valueOf2);
                int i8 = yVar.f2369b;
                if (i8 != 0) {
                    obj2 = Integer.valueOf(q.c0.d(i8));
                }
                arrayList.add(obj2);
            } else if (obj instanceof z) {
                qVar.write(137);
                z zVar = (z) obj;
                zVar.getClass();
                arrayList = new ArrayList(9);
                arrayList.add(zVar.f2370a);
                arrayList.add(zVar.f2371b);
                arrayList.add(zVar.c);
                arrayList.add(zVar.f2372d);
                arrayList.add(zVar.f2373e);
                arrayList.add(zVar.f2374f);
                arrayList.add(zVar.f2375g);
                arrayList.add(zVar.f2376h);
                arrayList.add(zVar.f2377i);
            } else if (obj instanceof a0) {
                qVar.write(138);
                a0 a0Var = (a0) obj;
                a0Var.getClass();
                arrayList = new ArrayList(3);
                arrayList.add(a0Var.f2306a);
                arrayList.add(a0Var.f2307b);
                b0 b0Var = a0Var.c;
                if (b0Var != null) {
                    obj2 = b0Var.b();
                }
                arrayList.add(obj2);
            } else if (obj instanceof b0) {
                qVar.write(139);
                b6 = ((b0) obj).b();
            } else if (obj instanceof c0) {
                qVar.write(140);
                c0 c0Var = (c0) obj;
                c0Var.getClass();
                ArrayList arrayList2 = new ArrayList(4);
                int i9 = c0Var.f2313a;
                if (i9 == 0) {
                    valueOf = null;
                } else {
                    valueOf = Integer.valueOf(q.c0.d(i9));
                }
                arrayList2.add(valueOf);
                arrayList2.add(c0Var.f2314b);
                arrayList2.add(c0Var.c);
                v vVar2 = c0Var.f2315d;
                if (vVar2 != null) {
                    obj2 = vVar2.b();
                }
                arrayList2.add(obj2);
                k(qVar, arrayList2);
                return;
            } else {
                super.k(qVar, obj);
                return;
            }
            k(qVar, b6);
            return;
        }
        k(qVar, arrayList);
    }
}
