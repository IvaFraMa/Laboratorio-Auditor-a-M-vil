package s3;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public final class c0 extends j3.r {

    /* renamed from: d  reason: collision with root package name */
    public static final c0 f2655d = new Object();

    /* JADX WARN: Type inference failed for: r2v102, types: [s3.g1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v105, types: [java.lang.Object, s3.i1] */
    /* JADX WARN: Type inference failed for: r2v108, types: [s3.y0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object, s3.m0] */
    /* JADX WARN: Type inference failed for: r2v111, types: [s3.c1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v115, types: [java.lang.Object, s3.l0] */
    /* JADX WARN: Type inference failed for: r2v116, types: [java.lang.Object, s3.m1] */
    /* JADX WARN: Type inference failed for: r2v127, types: [s3.k1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v128, types: [s3.q1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v129, types: [s3.v1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object, s3.n0] */
    /* JADX WARN: Type inference failed for: r2v130, types: [java.lang.Object, s3.x1] */
    /* JADX WARN: Type inference failed for: r2v131, types: [s3.d0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v133, types: [s3.j0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v135, types: [s3.e0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v136, types: [s3.f0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v138, types: [java.lang.Object, s3.g0] */
    /* JADX WARN: Type inference failed for: r2v16, types: [s3.p0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v20, types: [s3.r0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v23, types: [s3.t0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v25, types: [s3.s0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v27, types: [s3.u0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v43, types: [s3.d1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v45, types: [s3.z0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v47, types: [s3.a1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v49, types: [java.lang.Object, s3.n1] */
    /* JADX WARN: Type inference failed for: r2v89, types: [java.lang.Object, s3.o1] */
    /* JADX WARN: Type inference failed for: r2v91, types: [s3.u1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v94, types: [s3.w1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v97, types: [s3.b1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v211, types: [java.lang.Object, s3.h0] */
    /* JADX WARN: Type inference failed for: r3v233, types: [s3.i0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v25, types: [s3.e1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, s3.k0] */
    /* JADX WARN: Type inference failed for: r3v4, types: [s3.o0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v67, types: [s3.s1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v69, types: [s3.v0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v8, types: [s3.q0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v3, types: [s3.r1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object, s3.x0] */
    @Override // j3.r
    public final Object f(byte b6, ByteBuffer byteBuffer) {
        switch (b6) {
            case -127:
                Object e6 = e(byteBuffer);
                if (e6 == null) {
                    return null;
                }
                return l1.values()[((Long) e6).intValue()];
            case -126:
                Object e7 = e(byteBuffer);
                if (e7 == null) {
                    return null;
                }
                return t1.values()[((Long) e7).intValue()];
            case -125:
                Object e8 = e(byteBuffer);
                if (e8 == null) {
                    return null;
                }
                return f1.values()[((Long) e8).intValue()];
            case -124:
                Object e9 = e(byteBuffer);
                if (e9 == null) {
                    return null;
                }
                return w0.values()[((Long) e9).intValue()];
            case -123:
                Object e10 = e(byteBuffer);
                if (e10 == null) {
                    return null;
                }
                return p1.values()[((Long) e10).intValue()];
            case -122:
                Object e11 = e(byteBuffer);
                if (e11 == null) {
                    return null;
                }
                return j1.values()[((Long) e11).intValue()];
            case -121:
                ArrayList arrayList = (ArrayList) e(byteBuffer);
                ?? obj = new Object();
                Double d6 = (Double) arrayList.get(0);
                if (d6 != null) {
                    obj.f2765a = d6;
                    g1 g1Var = (g1) arrayList.get(1);
                    if (g1Var != null) {
                        obj.f2766b = g1Var;
                        Double d7 = (Double) arrayList.get(2);
                        if (d7 != null) {
                            obj.c = d7;
                            Double d8 = (Double) arrayList.get(3);
                            if (d8 != null) {
                                obj.f2767d = d8;
                                return obj;
                            }
                            throw new IllegalStateException("Nonnull field \"zoom\" is null.");
                        }
                        throw new IllegalStateException("Nonnull field \"tilt\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"target\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"bearing\" is null.");
            case -120:
                ?? obj2 = new Object();
                Object obj3 = ((ArrayList) e(byteBuffer)).get(0);
                if (obj3 != null) {
                    obj2.f2789a = obj3;
                    return obj2;
                }
                throw new IllegalStateException("Nonnull field \"cameraUpdate\" is null.");
            case -119:
                ?? obj4 = new Object();
                k0 k0Var = (k0) ((ArrayList) e(byteBuffer)).get(0);
                if (k0Var != null) {
                    obj4.f2801a = k0Var;
                    return obj4;
                }
                throw new IllegalStateException("Nonnull field \"cameraPosition\" is null.");
            case -118:
                ?? obj5 = new Object();
                g1 g1Var2 = (g1) ((ArrayList) e(byteBuffer)).get(0);
                if (g1Var2 != null) {
                    obj5.f2814a = g1Var2;
                    return obj5;
                }
                throw new IllegalStateException("Nonnull field \"latLng\" is null.");
            case -117:
                ArrayList arrayList2 = (ArrayList) e(byteBuffer);
                ?? obj6 = new Object();
                i1 i1Var = (i1) arrayList2.get(0);
                if (i1Var != null) {
                    obj6.f2823a = i1Var;
                    Double d9 = (Double) arrayList2.get(1);
                    if (d9 != null) {
                        obj6.f2824b = d9;
                        return obj6;
                    }
                    throw new IllegalStateException("Nonnull field \"padding\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"bounds\" is null.");
            case -116:
                ArrayList arrayList3 = (ArrayList) e(byteBuffer);
                ?? obj7 = new Object();
                g1 g1Var3 = (g1) arrayList3.get(0);
                if (g1Var3 != null) {
                    obj7.f2828a = g1Var3;
                    Double d10 = (Double) arrayList3.get(1);
                    if (d10 != null) {
                        obj7.f2829b = d10;
                        return obj7;
                    }
                    throw new IllegalStateException("Nonnull field \"zoom\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"latLng\" is null.");
            case -115:
                ArrayList arrayList4 = (ArrayList) e(byteBuffer);
                ?? obj8 = new Object();
                Double d11 = (Double) arrayList4.get(0);
                if (d11 != null) {
                    obj8.f2832a = d11;
                    Double d12 = (Double) arrayList4.get(1);
                    if (d12 != null) {
                        obj8.f2833b = d12;
                        return obj8;
                    }
                    throw new IllegalStateException("Nonnull field \"dy\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"dx\" is null.");
            case -114:
                ArrayList arrayList5 = (ArrayList) e(byteBuffer);
                ?? obj9 = new Object();
                Double d13 = (Double) arrayList5.get(0);
                if (d13 != null) {
                    obj9.f2860a = d13;
                    obj9.f2861b = (a1) arrayList5.get(1);
                    return obj9;
                }
                throw new IllegalStateException("Nonnull field \"amount\" is null.");
            case -113:
                ?? obj10 = new Object();
                Boolean bool = (Boolean) ((ArrayList) e(byteBuffer)).get(0);
                if (bool != null) {
                    obj10.f2846a = bool;
                    return obj10;
                }
                throw new IllegalStateException("Nonnull field \"out\" is null.");
            case -112:
                ?? obj11 = new Object();
                Double d14 = (Double) ((ArrayList) e(byteBuffer)).get(0);
                if (d14 != null) {
                    obj11.f2865a = d14;
                    return obj11;
                }
                throw new IllegalStateException("Nonnull field \"zoom\" is null.");
            case -111:
                ArrayList arrayList6 = (ArrayList) e(byteBuffer);
                ?? obj12 = new Object();
                Boolean bool2 = (Boolean) arrayList6.get(0);
                if (bool2 != null) {
                    obj12.f2890a = bool2;
                    Long l5 = (Long) arrayList6.get(1);
                    if (l5 != null) {
                        obj12.f2891b = l5;
                        Long l6 = (Long) arrayList6.get(2);
                        if (l6 != null) {
                            obj12.c = l6;
                            Boolean bool3 = (Boolean) arrayList6.get(3);
                            if (bool3 != null) {
                                obj12.f2892d = bool3;
                                Long l7 = (Long) arrayList6.get(4);
                                if (l7 != null) {
                                    obj12.f2893e = l7;
                                    Double d15 = (Double) arrayList6.get(5);
                                    if (d15 != null) {
                                        obj12.f2894f = d15;
                                        g1 g1Var4 = (g1) arrayList6.get(6);
                                        if (g1Var4 != null) {
                                            obj12.f2895g = g1Var4;
                                            Double d16 = (Double) arrayList6.get(7);
                                            if (d16 != null) {
                                                obj12.f2896h = d16;
                                                String str = (String) arrayList6.get(8);
                                                if (str != null) {
                                                    obj12.f2897i = str;
                                                    return obj12;
                                                }
                                                throw new IllegalStateException("Nonnull field \"circleId\" is null.");
                                            }
                                            throw new IllegalStateException("Nonnull field \"radius\" is null.");
                                        }
                                        throw new IllegalStateException("Nonnull field \"center\" is null.");
                                    }
                                    throw new IllegalStateException("Nonnull field \"zIndex\" is null.");
                                }
                                throw new IllegalStateException("Nonnull field \"strokeWidth\" is null.");
                            }
                            throw new IllegalStateException("Nonnull field \"visible\" is null.");
                        }
                        throw new IllegalStateException("Nonnull field \"strokeColor\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"fillColor\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"consumeTapEvents\" is null.");
            case -110:
                ?? obj13 = new Object();
                Map map = (Map) ((ArrayList) e(byteBuffer)).get(0);
                if (map != null) {
                    obj13.f2675a = map;
                    return obj13;
                }
                throw new IllegalStateException("Nonnull field \"json\" is null.");
            case -109:
                ?? obj14 = new Object();
                String str2 = (String) ((ArrayList) e(byteBuffer)).get(0);
                if (str2 != null) {
                    obj14.f2907a = str2;
                    return obj14;
                }
                throw new IllegalStateException("Nonnull field \"identifier\" is null.");
            case -108:
                ArrayList arrayList7 = (ArrayList) e(byteBuffer);
                ?? obj15 = new Object();
                Double d17 = (Double) arrayList7.get(0);
                if (d17 != null) {
                    obj15.f2646a = d17;
                    Double d18 = (Double) arrayList7.get(1);
                    if (d18 != null) {
                        obj15.f2647b = d18;
                        return obj15;
                    }
                    throw new IllegalStateException("Nonnull field \"y\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"x\" is null.");
            case -107:
                ArrayList arrayList8 = (ArrayList) e(byteBuffer);
                ?? obj16 = new Object();
                obj16.f2679a = (String) arrayList8.get(0);
                obj16.f2680b = (String) arrayList8.get(1);
                a1 a1Var = (a1) arrayList8.get(2);
                if (a1Var != null) {
                    obj16.c = a1Var;
                    return obj16;
                }
                throw new IllegalStateException("Nonnull field \"anchor\" is null.");
            case -106:
                ArrayList arrayList9 = (ArrayList) e(byteBuffer);
                ?? obj17 = new Object();
                Double d19 = (Double) arrayList9.get(0);
                if (d19 != null) {
                    obj17.f2802a = d19;
                    a1 a1Var2 = (a1) arrayList9.get(1);
                    if (a1Var2 != null) {
                        obj17.f2803b = a1Var2;
                        Boolean bool4 = (Boolean) arrayList9.get(2);
                        if (bool4 != null) {
                            obj17.c = bool4;
                            Boolean bool5 = (Boolean) arrayList9.get(3);
                            if (bool5 != null) {
                                obj17.f2804d = bool5;
                                Boolean bool6 = (Boolean) arrayList9.get(4);
                                if (bool6 != null) {
                                    obj17.f2805e = bool6;
                                    d0 d0Var = (d0) arrayList9.get(5);
                                    if (d0Var != null) {
                                        obj17.f2806f = d0Var;
                                        e1 e1Var = (e1) arrayList9.get(6);
                                        if (e1Var != null) {
                                            obj17.f2807g = e1Var;
                                            g1 g1Var5 = (g1) arrayList9.get(7);
                                            if (g1Var5 != null) {
                                                obj17.f2808h = g1Var5;
                                                Double d20 = (Double) arrayList9.get(8);
                                                if (d20 != null) {
                                                    obj17.f2809i = d20;
                                                    Boolean bool7 = (Boolean) arrayList9.get(9);
                                                    if (bool7 != null) {
                                                        obj17.f2810j = bool7;
                                                        Double d21 = (Double) arrayList9.get(10);
                                                        if (d21 != null) {
                                                            obj17.f2811k = d21;
                                                            String str3 = (String) arrayList9.get(11);
                                                            if (str3 != null) {
                                                                obj17.f2812l = str3;
                                                                obj17.f2813m = (String) arrayList9.get(12);
                                                                return obj17;
                                                            }
                                                            throw new IllegalStateException("Nonnull field \"markerId\" is null.");
                                                        }
                                                        throw new IllegalStateException("Nonnull field \"zIndex\" is null.");
                                                    }
                                                    throw new IllegalStateException("Nonnull field \"visible\" is null.");
                                                }
                                                throw new IllegalStateException("Nonnull field \"rotation\" is null.");
                                            }
                                            throw new IllegalStateException("Nonnull field \"position\" is null.");
                                        }
                                        throw new IllegalStateException("Nonnull field \"infoWindow\" is null.");
                                    }
                                    throw new IllegalStateException("Nonnull field \"icon\" is null.");
                                }
                                throw new IllegalStateException("Nonnull field \"flat\" is null.");
                            }
                            throw new IllegalStateException("Nonnull field \"draggable\" is null.");
                        }
                        throw new IllegalStateException("Nonnull field \"consumeTapEvents\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"anchor\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"alpha\" is null.");
            case -105:
                ArrayList arrayList10 = (ArrayList) e(byteBuffer);
                ?? obj18 = new Object();
                String str4 = (String) arrayList10.get(0);
                if (str4 != null) {
                    obj18.f2834a = str4;
                    Boolean bool8 = (Boolean) arrayList10.get(1);
                    if (bool8 != null) {
                        obj18.f2835b = bool8;
                        Long l8 = (Long) arrayList10.get(2);
                        if (l8 != null) {
                            obj18.c = l8;
                            Boolean bool9 = (Boolean) arrayList10.get(3);
                            if (bool9 != null) {
                                obj18.f2836d = bool9;
                                List list = (List) arrayList10.get(4);
                                if (list != null) {
                                    obj18.f2837e = list;
                                    List list2 = (List) arrayList10.get(5);
                                    if (list2 != null) {
                                        obj18.f2838f = list2;
                                        Boolean bool10 = (Boolean) arrayList10.get(6);
                                        if (bool10 != null) {
                                            obj18.f2839g = bool10;
                                            Long l9 = (Long) arrayList10.get(7);
                                            if (l9 != null) {
                                                obj18.f2840h = l9;
                                                Long l10 = (Long) arrayList10.get(8);
                                                if (l10 != null) {
                                                    obj18.f2841i = l10;
                                                    Long l11 = (Long) arrayList10.get(9);
                                                    if (l11 != null) {
                                                        obj18.f2842j = l11;
                                                        return obj18;
                                                    }
                                                    throw new IllegalStateException("Nonnull field \"zIndex\" is null.");
                                                }
                                                throw new IllegalStateException("Nonnull field \"strokeWidth\" is null.");
                                            }
                                            throw new IllegalStateException("Nonnull field \"strokeColor\" is null.");
                                        }
                                        throw new IllegalStateException("Nonnull field \"visible\" is null.");
                                    }
                                    throw new IllegalStateException("Nonnull field \"holes\" is null.");
                                }
                                throw new IllegalStateException("Nonnull field \"points\" is null.");
                            }
                            throw new IllegalStateException("Nonnull field \"geodesic\" is null.");
                        }
                        throw new IllegalStateException("Nonnull field \"fillColor\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"consumesTapEvents\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"polygonId\" is null.");
            case -104:
                ArrayList arrayList11 = (ArrayList) e(byteBuffer);
                ?? obj19 = new Object();
                String str5 = (String) arrayList11.get(0);
                if (str5 != null) {
                    obj19.f2847a = str5;
                    Boolean bool11 = (Boolean) arrayList11.get(1);
                    if (bool11 != null) {
                        obj19.f2848b = bool11;
                        Long l12 = (Long) arrayList11.get(2);
                        if (l12 != null) {
                            obj19.c = l12;
                            Boolean bool12 = (Boolean) arrayList11.get(3);
                            if (bool12 != null) {
                                obj19.f2849d = bool12;
                                f1 f1Var = (f1) arrayList11.get(4);
                                if (f1Var != null) {
                                    obj19.f2850e = f1Var;
                                    List list3 = (List) arrayList11.get(5);
                                    if (list3 != null) {
                                        obj19.f2851f = list3;
                                        List list4 = (List) arrayList11.get(6);
                                        if (list4 != null) {
                                            obj19.f2852g = list4;
                                            v0 v0Var = (v0) arrayList11.get(7);
                                            if (v0Var != null) {
                                                obj19.f2853h = v0Var;
                                                v0 v0Var2 = (v0) arrayList11.get(8);
                                                if (v0Var2 != null) {
                                                    obj19.f2854i = v0Var2;
                                                    Boolean bool13 = (Boolean) arrayList11.get(9);
                                                    if (bool13 != null) {
                                                        obj19.f2855j = bool13;
                                                        Long l13 = (Long) arrayList11.get(10);
                                                        if (l13 != null) {
                                                            obj19.f2856k = l13;
                                                            Long l14 = (Long) arrayList11.get(11);
                                                            if (l14 != null) {
                                                                obj19.f2857l = l14;
                                                                return obj19;
                                                            }
                                                            throw new IllegalStateException("Nonnull field \"zIndex\" is null.");
                                                        }
                                                        throw new IllegalStateException("Nonnull field \"width\" is null.");
                                                    }
                                                    throw new IllegalStateException("Nonnull field \"visible\" is null.");
                                                }
                                                throw new IllegalStateException("Nonnull field \"endCap\" is null.");
                                            }
                                            throw new IllegalStateException("Nonnull field \"startCap\" is null.");
                                        }
                                        throw new IllegalStateException("Nonnull field \"points\" is null.");
                                    }
                                    throw new IllegalStateException("Nonnull field \"patterns\" is null.");
                                }
                                throw new IllegalStateException("Nonnull field \"jointType\" is null.");
                            }
                            throw new IllegalStateException("Nonnull field \"geodesic\" is null.");
                        }
                        throw new IllegalStateException("Nonnull field \"color\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"consumesTapEvents\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"polylineId\" is null.");
            case -103:
                ArrayList arrayList12 = (ArrayList) e(byteBuffer);
                ?? obj20 = new Object();
                w0 w0Var = (w0) arrayList12.get(0);
                if (w0Var != null) {
                    obj20.f2876a = w0Var;
                    obj20.f2877b = (d0) arrayList12.get(1);
                    obj20.c = (Double) arrayList12.get(2);
                    return obj20;
                }
                throw new IllegalStateException("Nonnull field \"type\" is null.");
            case -102:
                ArrayList arrayList13 = (ArrayList) e(byteBuffer);
                ?? obj21 = new Object();
                p1 p1Var = (p1) arrayList13.get(0);
                if (p1Var != null) {
                    obj21.f2815a = p1Var;
                    obj21.f2816b = (Double) arrayList13.get(1);
                    return obj21;
                }
                throw new IllegalStateException("Nonnull field \"type\" is null.");
            case -101:
                ArrayList arrayList14 = (ArrayList) e(byteBuffer);
                ?? obj22 = new Object();
                Long l15 = (Long) arrayList14.get(0);
                if (l15 != null) {
                    obj22.f2866a = l15;
                    Long l16 = (Long) arrayList14.get(1);
                    if (l16 != null) {
                        obj22.f2867b = l16;
                        obj22.c = (byte[]) arrayList14.get(2);
                        return obj22;
                    }
                    throw new IllegalStateException("Nonnull field \"height\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"width\" is null.");
            case -100:
                ArrayList arrayList15 = (ArrayList) e(byteBuffer);
                ?? obj23 = new Object();
                String str6 = (String) arrayList15.get(0);
                if (str6 != null) {
                    obj23.f2883a = str6;
                    Boolean bool14 = (Boolean) arrayList15.get(1);
                    if (bool14 != null) {
                        obj23.f2884b = bool14;
                        Double d22 = (Double) arrayList15.get(2);
                        if (d22 != null) {
                            obj23.c = d22;
                            Long l17 = (Long) arrayList15.get(3);
                            if (l17 != null) {
                                obj23.f2885d = l17;
                                Boolean bool15 = (Boolean) arrayList15.get(4);
                                if (bool15 != null) {
                                    obj23.f2886e = bool15;
                                    Long l18 = (Long) arrayList15.get(5);
                                    if (l18 != null) {
                                        obj23.f2887f = l18;
                                        return obj23;
                                    }
                                    throw new IllegalStateException("Nonnull field \"tileSize\" is null.");
                                }
                                throw new IllegalStateException("Nonnull field \"visible\" is null.");
                            }
                            throw new IllegalStateException("Nonnull field \"zIndex\" is null.");
                        }
                        throw new IllegalStateException("Nonnull field \"transparency\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"fadeIn\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"tileOverlayId\" is null.");
            case -99:
                ArrayList arrayList16 = (ArrayList) e(byteBuffer);
                ?? obj24 = new Object();
                Double d23 = (Double) arrayList16.get(0);
                if (d23 != null) {
                    obj24.f2652a = d23;
                    Double d24 = (Double) arrayList16.get(1);
                    if (d24 != null) {
                        obj24.f2653b = d24;
                        Double d25 = (Double) arrayList16.get(2);
                        if (d25 != null) {
                            obj24.c = d25;
                            Double d26 = (Double) arrayList16.get(3);
                            if (d26 != null) {
                                obj24.f2654d = d26;
                                return obj24;
                            }
                            throw new IllegalStateException("Nonnull field \"right\" is null.");
                        }
                        throw new IllegalStateException("Nonnull field \"left\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"bottom\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"top\" is null.");
            case -98:
                ArrayList arrayList17 = (ArrayList) e(byteBuffer);
                ?? obj25 = new Object();
                Double d27 = (Double) arrayList17.get(0);
                if (d27 != null) {
                    obj25.f2715a = d27;
                    Double d28 = (Double) arrayList17.get(1);
                    if (d28 != null) {
                        obj25.f2716b = d28;
                        return obj25;
                    }
                    throw new IllegalStateException("Nonnull field \"longitude\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"latitude\" is null.");
            case -97:
                ArrayList arrayList18 = (ArrayList) e(byteBuffer);
                ?? obj26 = new Object();
                g1 g1Var6 = (g1) arrayList18.get(0);
                if (g1Var6 != null) {
                    obj26.f2756a = g1Var6;
                    g1 g1Var7 = (g1) arrayList18.get(1);
                    if (g1Var7 != null) {
                        obj26.f2757b = g1Var7;
                        return obj26;
                    }
                    throw new IllegalStateException("Nonnull field \"southwest\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"northeast\" is null.");
            case -96:
                ArrayList arrayList19 = (ArrayList) e(byteBuffer);
                ?? obj27 = new Object();
                String str7 = (String) arrayList19.get(0);
                if (str7 != null) {
                    obj27.f2902a = str7;
                    g1 g1Var8 = (g1) arrayList19.get(1);
                    if (g1Var8 != null) {
                        obj27.f2903b = g1Var8;
                        i1 i1Var2 = (i1) arrayList19.get(2);
                        if (i1Var2 != null) {
                            obj27.c = i1Var2;
                            List list5 = (List) arrayList19.get(3);
                            if (list5 != null) {
                                obj27.f2904d = list5;
                                return obj27;
                            }
                            throw new IllegalStateException("Nonnull field \"markerIds\" is null.");
                        }
                        throw new IllegalStateException("Nonnull field \"bounds\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"position\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"clusterManagerId\" is null.");
            case -95:
                ArrayList arrayList20 = (ArrayList) e(byteBuffer);
                ?? obj28 = new Object();
                String str8 = (String) arrayList20.get(0);
                if (str8 != null) {
                    obj28.f2656a = str8;
                    d0 d0Var2 = (d0) arrayList20.get(1);
                    if (d0Var2 != null) {
                        obj28.f2657b = d0Var2;
                        obj28.c = (g1) arrayList20.get(2);
                        obj28.f2658d = (i1) arrayList20.get(3);
                        obj28.f2659e = (Double) arrayList20.get(4);
                        obj28.f2660f = (Double) arrayList20.get(5);
                        obj28.f2661g = (a1) arrayList20.get(6);
                        Double d29 = (Double) arrayList20.get(7);
                        if (d29 != null) {
                            obj28.f2662h = d29;
                            Double d30 = (Double) arrayList20.get(8);
                            if (d30 != null) {
                                obj28.f2663i = d30;
                                Long l19 = (Long) arrayList20.get(9);
                                if (l19 != null) {
                                    obj28.f2664j = l19;
                                    Boolean bool16 = (Boolean) arrayList20.get(10);
                                    if (bool16 != null) {
                                        obj28.f2665k = bool16;
                                        Boolean bool17 = (Boolean) arrayList20.get(11);
                                        if (bool17 != null) {
                                            obj28.f2666l = bool17;
                                            return obj28;
                                        }
                                        throw new IllegalStateException("Nonnull field \"clickable\" is null.");
                                    }
                                    throw new IllegalStateException("Nonnull field \"visible\" is null.");
                                }
                                throw new IllegalStateException("Nonnull field \"zIndex\" is null.");
                            }
                            throw new IllegalStateException("Nonnull field \"bearing\" is null.");
                        }
                        throw new IllegalStateException("Nonnull field \"transparency\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"image\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"groundOverlayId\" is null.");
            case -94:
                ?? obj29 = new Object();
                obj29.f2786a = (i1) ((ArrayList) e(byteBuffer)).get(0);
                return obj29;
            case -93:
                ArrayList arrayList21 = (ArrayList) e(byteBuffer);
                ?? obj30 = new Object();
                k0 k0Var2 = (k0) arrayList21.get(0);
                if (k0Var2 != null) {
                    obj30.f2790a = k0Var2;
                    k1 k1Var = (k1) arrayList21.get(1);
                    if (k1Var != null) {
                        obj30.f2791b = k1Var;
                        List list6 = (List) arrayList21.get(2);
                        if (list6 != null) {
                            obj30.c = list6;
                            List list7 = (List) arrayList21.get(3);
                            if (list7 != null) {
                                obj30.f2792d = list7;
                                List list8 = (List) arrayList21.get(4);
                                if (list8 != null) {
                                    obj30.f2793e = list8;
                                    List list9 = (List) arrayList21.get(5);
                                    if (list9 != null) {
                                        obj30.f2794f = list9;
                                        List list10 = (List) arrayList21.get(6);
                                        if (list10 != null) {
                                            obj30.f2795g = list10;
                                            List list11 = (List) arrayList21.get(7);
                                            if (list11 != null) {
                                                obj30.f2796h = list11;
                                                List list12 = (List) arrayList21.get(8);
                                                if (list12 != null) {
                                                    obj30.f2797i = list12;
                                                    List list13 = (List) arrayList21.get(9);
                                                    if (list13 != null) {
                                                        obj30.f2798j = list13;
                                                        return obj30;
                                                    }
                                                    throw new IllegalStateException("Nonnull field \"initialGroundOverlays\" is null.");
                                                }
                                                throw new IllegalStateException("Nonnull field \"initialClusterManagers\" is null.");
                                            }
                                            throw new IllegalStateException("Nonnull field \"initialTileOverlays\" is null.");
                                        }
                                        throw new IllegalStateException("Nonnull field \"initialHeatmaps\" is null.");
                                    }
                                    throw new IllegalStateException("Nonnull field \"initialPolylines\" is null.");
                                }
                                throw new IllegalStateException("Nonnull field \"initialPolygons\" is null.");
                            }
                            throw new IllegalStateException("Nonnull field \"initialMarkers\" is null.");
                        }
                        throw new IllegalStateException("Nonnull field \"initialCircles\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"mapConfiguration\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"initialCameraPosition\" is null.");
            case -92:
                ArrayList arrayList22 = (ArrayList) e(byteBuffer);
                ?? obj31 = new Object();
                obj31.f2768a = (Boolean) arrayList22.get(0);
                obj31.f2769b = (l0) arrayList22.get(1);
                obj31.c = (l1) arrayList22.get(2);
                obj31.f2770d = (x1) arrayList22.get(3);
                obj31.f2771e = (Boolean) arrayList22.get(4);
                obj31.f2772f = (Boolean) arrayList22.get(5);
                obj31.f2773g = (Boolean) arrayList22.get(6);
                obj31.f2774h = (Boolean) arrayList22.get(7);
                obj31.f2775i = (Boolean) arrayList22.get(8);
                obj31.f2776j = (Boolean) arrayList22.get(9);
                obj31.f2777k = (Boolean) arrayList22.get(10);
                obj31.f2778l = (Boolean) arrayList22.get(11);
                obj31.f2779m = (Boolean) arrayList22.get(12);
                obj31.f2780n = (b1) arrayList22.get(13);
                obj31.f2781o = (Boolean) arrayList22.get(14);
                obj31.p = (Boolean) arrayList22.get(15);
                obj31.f2782q = (Boolean) arrayList22.get(16);
                obj31.f2783r = (Boolean) arrayList22.get(17);
                obj31.f2784s = (String) arrayList22.get(18);
                obj31.f2785t = (String) arrayList22.get(19);
                return obj31;
            case -91:
                ArrayList arrayList23 = (ArrayList) e(byteBuffer);
                ?? obj32 = new Object();
                Long l20 = (Long) arrayList23.get(0);
                if (l20 != null) {
                    obj32.f2830a = l20;
                    Long l21 = (Long) arrayList23.get(1);
                    if (l21 != null) {
                        obj32.f2831b = l21;
                        return obj32;
                    }
                    throw new IllegalStateException("Nonnull field \"y\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"x\" is null.");
            case -90:
                ArrayList arrayList24 = (ArrayList) e(byteBuffer);
                ?? obj33 = new Object();
                Boolean bool18 = (Boolean) arrayList24.get(0);
                if (bool18 != null) {
                    obj33.f2878a = bool18;
                    Boolean bool19 = (Boolean) arrayList24.get(1);
                    if (bool19 != null) {
                        obj33.f2879b = bool19;
                        Double d31 = (Double) arrayList24.get(2);
                        if (d31 != null) {
                            obj33.c = d31;
                            Double d32 = (Double) arrayList24.get(3);
                            if (d32 != null) {
                                obj33.f2880d = d32;
                                return obj33;
                            }
                            throw new IllegalStateException("Nonnull field \"zIndex\" is null.");
                        }
                        throw new IllegalStateException("Nonnull field \"transparency\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"fadeIn\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"visible\" is null.");
            case -89:
                ArrayList arrayList25 = (ArrayList) e(byteBuffer);
                ?? obj34 = new Object();
                obj34.f2898a = (Double) arrayList25.get(0);
                obj34.f2899b = (Double) arrayList25.get(1);
                return obj34;
            case -88:
                ?? obj35 = new Object();
                Object obj36 = ((ArrayList) e(byteBuffer)).get(0);
                if (obj36 != null) {
                    obj35.f2674a = obj36;
                    return obj35;
                }
                throw new IllegalStateException("Nonnull field \"bitmap\" is null.");
            case -87:
                ?? obj37 = new Object();
                obj37.f2762a = (Double) ((ArrayList) e(byteBuffer)).get(0);
                return obj37;
            case -86:
                ArrayList arrayList26 = (ArrayList) e(byteBuffer);
                ?? obj38 = new Object();
                byte[] bArr = (byte[]) arrayList26.get(0);
                if (bArr != null) {
                    obj38.f2719a = bArr;
                    obj38.f2720b = (a1) arrayList26.get(1);
                    return obj38;
                }
                throw new IllegalStateException("Nonnull field \"byteData\" is null.");
            case -85:
                ArrayList arrayList27 = (ArrayList) e(byteBuffer);
                ?? obj39 = new Object();
                String str9 = (String) arrayList27.get(0);
                if (str9 != null) {
                    obj39.f2677a = str9;
                    obj39.f2678b = (String) arrayList27.get(1);
                    return obj39;
                }
                throw new IllegalStateException("Nonnull field \"name\" is null.");
            case -84:
                ArrayList arrayList28 = (ArrayList) e(byteBuffer);
                ?? obj40 = new Object();
                String str10 = (String) arrayList28.get(0);
                if (str10 != null) {
                    obj40.f2692a = str10;
                    Double d33 = (Double) arrayList28.get(1);
                    if (d33 != null) {
                        obj40.f2693b = d33;
                        obj40.c = (a1) arrayList28.get(2);
                        return obj40;
                    }
                    throw new IllegalStateException("Nonnull field \"scale\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"name\" is null.");
            case -83:
                ArrayList arrayList29 = (ArrayList) e(byteBuffer);
                ?? obj41 = new Object();
                String str11 = (String) arrayList29.get(0);
                if (str11 != null) {
                    obj41.f2711a = str11;
                    j1 j1Var = (j1) arrayList29.get(1);
                    if (j1Var != null) {
                        obj41.f2712b = j1Var;
                        Double d34 = (Double) arrayList29.get(2);
                        if (d34 != null) {
                            obj41.c = d34;
                            obj41.f2713d = (Double) arrayList29.get(3);
                            obj41.f2714e = (Double) arrayList29.get(4);
                            return obj41;
                        }
                        throw new IllegalStateException("Nonnull field \"imagePixelRatio\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"bitmapScaling\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"assetName\" is null.");
            case -82:
                ArrayList arrayList30 = (ArrayList) e(byteBuffer);
                ?? obj42 = new Object();
                byte[] bArr2 = (byte[]) arrayList30.get(0);
                if (bArr2 != null) {
                    obj42.f2752a = bArr2;
                    j1 j1Var2 = (j1) arrayList30.get(1);
                    if (j1Var2 != null) {
                        obj42.f2753b = j1Var2;
                        Double d35 = (Double) arrayList30.get(2);
                        if (d35 != null) {
                            obj42.c = d35;
                            obj42.f2754d = (Double) arrayList30.get(3);
                            obj42.f2755e = (Double) arrayList30.get(4);
                            return obj42;
                        }
                        throw new IllegalStateException("Nonnull field \"imagePixelRatio\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"bitmapScaling\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"byteData\" is null.");
            default:
                return super.f(b6, byteBuffer);
        }
    }

    @Override // j3.r
    public final void k(j3.q qVar, Object obj) {
        ArrayList arrayList;
        int i5;
        Object obj2 = null;
        if (obj instanceof l1) {
            qVar.write(129);
            if (obj != null) {
                i5 = ((l1) obj).c;
                obj2 = Integer.valueOf(i5);
            }
            k(qVar, obj2);
        } else if (obj instanceof t1) {
            qVar.write(130);
            if (obj != null) {
                i5 = ((t1) obj).c;
                obj2 = Integer.valueOf(i5);
            }
            k(qVar, obj2);
        } else if (obj instanceof f1) {
            qVar.write(131);
            if (obj != null) {
                i5 = ((f1) obj).c;
                obj2 = Integer.valueOf(i5);
            }
            k(qVar, obj2);
        } else if (obj instanceof w0) {
            qVar.write(132);
            if (obj != null) {
                i5 = ((w0) obj).c;
                obj2 = Integer.valueOf(i5);
            }
            k(qVar, obj2);
        } else if (obj instanceof p1) {
            qVar.write(133);
            if (obj != null) {
                i5 = ((p1) obj).c;
                obj2 = Integer.valueOf(i5);
            }
            k(qVar, obj2);
        } else if (obj instanceof j1) {
            qVar.write(134);
            if (obj != null) {
                i5 = ((j1) obj).c;
                obj2 = Integer.valueOf(i5);
            }
            k(qVar, obj2);
        } else {
            if (obj instanceof k0) {
                qVar.write(135);
                k0 k0Var = (k0) obj;
                k0Var.getClass();
                arrayList = new ArrayList(4);
                arrayList.add(k0Var.f2765a);
                arrayList.add(k0Var.f2766b);
                arrayList.add(k0Var.c);
                arrayList.add(k0Var.f2767d);
            } else if (obj instanceof m0) {
                qVar.write(136);
                m0 m0Var = (m0) obj;
                m0Var.getClass();
                arrayList = new ArrayList(1);
                arrayList.add(m0Var.f2789a);
            } else if (obj instanceof n0) {
                qVar.write(137);
                n0 n0Var = (n0) obj;
                n0Var.getClass();
                arrayList = new ArrayList(1);
                arrayList.add(n0Var.f2801a);
            } else if (obj instanceof o0) {
                qVar.write(138);
                o0 o0Var = (o0) obj;
                o0Var.getClass();
                arrayList = new ArrayList(1);
                arrayList.add(o0Var.f2814a);
            } else if (obj instanceof p0) {
                qVar.write(139);
                p0 p0Var = (p0) obj;
                p0Var.getClass();
                arrayList = new ArrayList(2);
                arrayList.add(p0Var.f2823a);
                arrayList.add(p0Var.f2824b);
            } else if (obj instanceof q0) {
                qVar.write(140);
                q0 q0Var = (q0) obj;
                q0Var.getClass();
                arrayList = new ArrayList(2);
                arrayList.add(q0Var.f2828a);
                arrayList.add(q0Var.f2829b);
            } else if (obj instanceof r0) {
                qVar.write(141);
                r0 r0Var = (r0) obj;
                r0Var.getClass();
                arrayList = new ArrayList(2);
                arrayList.add(r0Var.f2832a);
                arrayList.add(r0Var.f2833b);
            } else if (obj instanceof t0) {
                qVar.write(142);
                t0 t0Var = (t0) obj;
                t0Var.getClass();
                arrayList = new ArrayList(2);
                arrayList.add(t0Var.f2860a);
                arrayList.add(t0Var.f2861b);
            } else if (obj instanceof s0) {
                qVar.write(143);
                s0 s0Var = (s0) obj;
                s0Var.getClass();
                arrayList = new ArrayList(1);
                arrayList.add(s0Var.f2846a);
            } else if (obj instanceof u0) {
                qVar.write(144);
                u0 u0Var = (u0) obj;
                u0Var.getClass();
                arrayList = new ArrayList(1);
                arrayList.add(u0Var.f2865a);
            } else if (obj instanceof x0) {
                qVar.write(145);
                x0 x0Var = (x0) obj;
                x0Var.getClass();
                arrayList = new ArrayList(9);
                arrayList.add(x0Var.f2890a);
                arrayList.add(x0Var.f2891b);
                arrayList.add(x0Var.c);
                arrayList.add(x0Var.f2892d);
                arrayList.add(x0Var.f2893e);
                arrayList.add(x0Var.f2894f);
                arrayList.add(x0Var.f2895g);
                arrayList.add(x0Var.f2896h);
                arrayList.add(x0Var.f2897i);
            } else if (obj instanceof d1) {
                qVar.write(146);
                d1 d1Var = (d1) obj;
                d1Var.getClass();
                arrayList = new ArrayList(1);
                arrayList.add(d1Var.f2675a);
            } else if (obj instanceof z0) {
                qVar.write(147);
                z0 z0Var = (z0) obj;
                z0Var.getClass();
                arrayList = new ArrayList(1);
                arrayList.add(z0Var.f2907a);
            } else if (obj instanceof a1) {
                qVar.write(148);
                a1 a1Var = (a1) obj;
                a1Var.getClass();
                arrayList = new ArrayList(2);
                arrayList.add(a1Var.f2646a);
                arrayList.add(a1Var.f2647b);
            } else if (obj instanceof e1) {
                qVar.write(149);
                e1 e1Var = (e1) obj;
                e1Var.getClass();
                arrayList = new ArrayList(3);
                arrayList.add(e1Var.f2679a);
                arrayList.add(e1Var.f2680b);
                arrayList.add(e1Var.c);
            } else if (obj instanceof n1) {
                qVar.write(150);
                n1 n1Var = (n1) obj;
                n1Var.getClass();
                arrayList = new ArrayList(13);
                arrayList.add(n1Var.f2802a);
                arrayList.add(n1Var.f2803b);
                arrayList.add(n1Var.c);
                arrayList.add(n1Var.f2804d);
                arrayList.add(n1Var.f2805e);
                arrayList.add(n1Var.f2806f);
                arrayList.add(n1Var.f2807g);
                arrayList.add(n1Var.f2808h);
                arrayList.add(n1Var.f2809i);
                arrayList.add(n1Var.f2810j);
                arrayList.add(n1Var.f2811k);
                arrayList.add(n1Var.f2812l);
                arrayList.add(n1Var.f2813m);
            } else if (obj instanceof r1) {
                qVar.write(151);
                r1 r1Var = (r1) obj;
                r1Var.getClass();
                arrayList = new ArrayList(10);
                arrayList.add(r1Var.f2834a);
                arrayList.add(r1Var.f2835b);
                arrayList.add(r1Var.c);
                arrayList.add(r1Var.f2836d);
                arrayList.add(r1Var.f2837e);
                arrayList.add(r1Var.f2838f);
                arrayList.add(r1Var.f2839g);
                arrayList.add(r1Var.f2840h);
                arrayList.add(r1Var.f2841i);
                arrayList.add(r1Var.f2842j);
            } else if (obj instanceof s1) {
                qVar.write(152);
                s1 s1Var = (s1) obj;
                s1Var.getClass();
                arrayList = new ArrayList(12);
                arrayList.add(s1Var.f2847a);
                arrayList.add(s1Var.f2848b);
                arrayList.add(s1Var.c);
                arrayList.add(s1Var.f2849d);
                arrayList.add(s1Var.f2850e);
                arrayList.add(s1Var.f2851f);
                arrayList.add(s1Var.f2852g);
                arrayList.add(s1Var.f2853h);
                arrayList.add(s1Var.f2854i);
                arrayList.add(s1Var.f2855j);
                arrayList.add(s1Var.f2856k);
                arrayList.add(s1Var.f2857l);
            } else if (obj instanceof v0) {
                qVar.write(153);
                v0 v0Var = (v0) obj;
                v0Var.getClass();
                arrayList = new ArrayList(3);
                arrayList.add(v0Var.f2876a);
                arrayList.add(v0Var.f2877b);
                arrayList.add(v0Var.c);
            } else if (obj instanceof o1) {
                qVar.write(154);
                o1 o1Var = (o1) obj;
                o1Var.getClass();
                arrayList = new ArrayList(2);
                arrayList.add(o1Var.f2815a);
                arrayList.add(o1Var.f2816b);
            } else if (obj instanceof u1) {
                qVar.write(155);
                u1 u1Var = (u1) obj;
                u1Var.getClass();
                arrayList = new ArrayList(3);
                arrayList.add(u1Var.f2866a);
                arrayList.add(u1Var.f2867b);
                arrayList.add(u1Var.c);
            } else if (obj instanceof w1) {
                qVar.write(156);
                w1 w1Var = (w1) obj;
                w1Var.getClass();
                arrayList = new ArrayList(6);
                arrayList.add(w1Var.f2883a);
                arrayList.add(w1Var.f2884b);
                arrayList.add(w1Var.c);
                arrayList.add(w1Var.f2885d);
                arrayList.add(w1Var.f2886e);
                arrayList.add(w1Var.f2887f);
            } else if (obj instanceof b1) {
                qVar.write(157);
                b1 b1Var = (b1) obj;
                b1Var.getClass();
                arrayList = new ArrayList(4);
                arrayList.add(b1Var.f2652a);
                arrayList.add(b1Var.f2653b);
                arrayList.add(b1Var.c);
                arrayList.add(b1Var.f2654d);
            } else if (obj instanceof g1) {
                qVar.write(158);
                k(qVar, ((g1) obj).a());
                return;
            } else if (obj instanceof i1) {
                qVar.write(159);
                i1 i1Var = (i1) obj;
                i1Var.getClass();
                arrayList = new ArrayList(2);
                arrayList.add(i1Var.f2756a);
                arrayList.add(i1Var.f2757b);
            } else if (obj instanceof y0) {
                qVar.write(160);
                y0 y0Var = (y0) obj;
                y0Var.getClass();
                arrayList = new ArrayList(4);
                arrayList.add(y0Var.f2902a);
                arrayList.add(y0Var.f2903b);
                arrayList.add(y0Var.c);
                arrayList.add(y0Var.f2904d);
            } else if (obj instanceof c1) {
                qVar.write(161);
                c1 c1Var = (c1) obj;
                c1Var.getClass();
                arrayList = new ArrayList(12);
                arrayList.add(c1Var.f2656a);
                arrayList.add(c1Var.f2657b);
                arrayList.add(c1Var.c);
                arrayList.add(c1Var.f2658d);
                arrayList.add(c1Var.f2659e);
                arrayList.add(c1Var.f2660f);
                arrayList.add(c1Var.f2661g);
                arrayList.add(c1Var.f2662h);
                arrayList.add(c1Var.f2663i);
                arrayList.add(c1Var.f2664j);
                arrayList.add(c1Var.f2665k);
                arrayList.add(c1Var.f2666l);
            } else if (obj instanceof l0) {
                qVar.write(162);
                l0 l0Var = (l0) obj;
                l0Var.getClass();
                arrayList = new ArrayList(1);
                arrayList.add(l0Var.f2786a);
            } else if (obj instanceof m1) {
                qVar.write(163);
                m1 m1Var = (m1) obj;
                m1Var.getClass();
                arrayList = new ArrayList(10);
                arrayList.add(m1Var.f2790a);
                arrayList.add(m1Var.f2791b);
                arrayList.add(m1Var.c);
                arrayList.add(m1Var.f2792d);
                arrayList.add(m1Var.f2793e);
                arrayList.add(m1Var.f2794f);
                arrayList.add(m1Var.f2795g);
                arrayList.add(m1Var.f2796h);
                arrayList.add(m1Var.f2797i);
                arrayList.add(m1Var.f2798j);
            } else if (obj instanceof k1) {
                qVar.write(164);
                k1 k1Var = (k1) obj;
                k1Var.getClass();
                arrayList = new ArrayList(20);
                arrayList.add(k1Var.f2768a);
                arrayList.add(k1Var.f2769b);
                arrayList.add(k1Var.c);
                arrayList.add(k1Var.f2770d);
                arrayList.add(k1Var.f2771e);
                arrayList.add(k1Var.f2772f);
                arrayList.add(k1Var.f2773g);
                arrayList.add(k1Var.f2774h);
                arrayList.add(k1Var.f2775i);
                arrayList.add(k1Var.f2776j);
                arrayList.add(k1Var.f2777k);
                arrayList.add(k1Var.f2778l);
                arrayList.add(k1Var.f2779m);
                arrayList.add(k1Var.f2780n);
                arrayList.add(k1Var.f2781o);
                arrayList.add(k1Var.p);
                arrayList.add(k1Var.f2782q);
                arrayList.add(k1Var.f2783r);
                arrayList.add(k1Var.f2784s);
                arrayList.add(k1Var.f2785t);
            } else if (obj instanceof q1) {
                qVar.write(165);
                q1 q1Var = (q1) obj;
                q1Var.getClass();
                arrayList = new ArrayList(2);
                arrayList.add(q1Var.f2830a);
                arrayList.add(q1Var.f2831b);
            } else if (obj instanceof v1) {
                qVar.write(166);
                v1 v1Var = (v1) obj;
                v1Var.getClass();
                arrayList = new ArrayList(4);
                arrayList.add(v1Var.f2878a);
                arrayList.add(v1Var.f2879b);
                arrayList.add(v1Var.c);
                arrayList.add(v1Var.f2880d);
            } else if (obj instanceof x1) {
                qVar.write(167);
                x1 x1Var = (x1) obj;
                x1Var.getClass();
                arrayList = new ArrayList(2);
                arrayList.add(x1Var.f2898a);
                arrayList.add(x1Var.f2899b);
            } else if (obj instanceof d0) {
                qVar.write(168);
                d0 d0Var = (d0) obj;
                d0Var.getClass();
                arrayList = new ArrayList(1);
                arrayList.add(d0Var.f2674a);
            } else if (obj instanceof j0) {
                qVar.write(169);
                j0 j0Var = (j0) obj;
                j0Var.getClass();
                arrayList = new ArrayList(1);
                arrayList.add(j0Var.f2762a);
            } else if (obj instanceof h0) {
                qVar.write(170);
                h0 h0Var = (h0) obj;
                h0Var.getClass();
                arrayList = new ArrayList(2);
                arrayList.add(h0Var.f2719a);
                arrayList.add(h0Var.f2720b);
            } else if (obj instanceof e0) {
                qVar.write(171);
                e0 e0Var = (e0) obj;
                e0Var.getClass();
                arrayList = new ArrayList(2);
                arrayList.add(e0Var.f2677a);
                arrayList.add(e0Var.f2678b);
            } else if (obj instanceof f0) {
                qVar.write(172);
                f0 f0Var = (f0) obj;
                f0Var.getClass();
                arrayList = new ArrayList(3);
                arrayList.add(f0Var.f2692a);
                arrayList.add(f0Var.f2693b);
                arrayList.add(f0Var.c);
            } else if (obj instanceof g0) {
                qVar.write(173);
                g0 g0Var = (g0) obj;
                g0Var.getClass();
                arrayList = new ArrayList(5);
                arrayList.add(g0Var.f2711a);
                arrayList.add(g0Var.f2712b);
                arrayList.add(g0Var.c);
                arrayList.add(g0Var.f2713d);
                arrayList.add(g0Var.f2714e);
            } else if (obj instanceof i0) {
                qVar.write(174);
                i0 i0Var = (i0) obj;
                i0Var.getClass();
                ArrayList arrayList2 = new ArrayList(5);
                arrayList2.add(i0Var.f2752a);
                arrayList2.add(i0Var.f2753b);
                arrayList2.add(i0Var.c);
                arrayList2.add(i0Var.f2754d);
                arrayList2.add(i0Var.f2755e);
                k(qVar, arrayList2);
                return;
            } else {
                super.k(qVar, obj);
                return;
            }
            k(qVar, arrayList);
        }
    }
}
