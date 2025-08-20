package o3;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import m2.h2;
/* loaded from: classes.dex */
public abstract /* synthetic */ class e0 {
    public static /* synthetic */ int a(int i5) {
        if (i5 != 1) {
            if (i5 == 2) {
                return -1;
            }
            throw null;
        }
        return 1;
    }

    public static /* synthetic */ long b(int i5) {
        if (i5 != 1) {
            if (i5 != 2) {
                if (i5 != 3) {
                    if (i5 != 4) {
                        if (i5 == 5) {
                            return 4L;
                        }
                        throw null;
                    }
                    return 3L;
                }
                return 2L;
            }
            return 1L;
        }
        return 0L;
    }

    public static /* synthetic */ String c(int i5) {
        if (i5 != 1) {
            if (i5 == 2) {
                return "or";
            }
            throw null;
        }
        return "and";
    }

    public static /* synthetic */ void d(int i5, String str) {
        if (i5 == 0) {
            throw new NullPointerException(String.valueOf(str));
        }
    }

    public static /* synthetic */ void e(i4.h hVar) {
        if (hVar != null) {
            throw new ClassCastException();
        }
    }

    public static /* synthetic */ void f(m0.a aVar) {
        if (aVar != null) {
            throw new ClassCastException();
        }
    }

    public static void g(final s3.i iVar, final int i5, q.w wVar) {
        wVar.i(new j3.b() { // from class: s3.x
            @Override // j3.b
            public final void m(Object obj, f.e eVar) {
                z0.m mVar;
                z0.m mVar2;
                t tVar;
                t tVar2;
                boolean d6;
                int i6 = i5;
                i iVar2 = iVar;
                switch (i6) {
                    case 0:
                        n3.g gVar = new n3.g(new ArrayList(), eVar, 29);
                        if (iVar2.f2732f == null) {
                            iVar2.p = gVar;
                            return;
                        } else {
                            gVar.d();
                            return;
                        }
                    case 1:
                        ArrayList arrayList = new ArrayList();
                        try {
                            arrayList.add(0, iVar2.S((g1) ((ArrayList) obj).get(0)));
                        } catch (Throwable th) {
                            arrayList = z3.d.Y(th);
                        }
                        eVar.k(arrayList);
                        return;
                    case 2:
                        ArrayList arrayList2 = new ArrayList();
                        try {
                            arrayList2.add(0, iVar2.R((q1) ((ArrayList) obj).get(0)));
                        } catch (Throwable th2) {
                            arrayList2 = z3.d.Y(th2);
                        }
                        eVar.k(arrayList2);
                        return;
                    case 3:
                        ArrayList arrayList3 = new ArrayList();
                        try {
                            mVar = iVar2.f2732f;
                        } catch (Throwable th3) {
                            arrayList3 = z3.d.Y(th3);
                        }
                        if (mVar != null) {
                            arrayList3.add(0, z3.d.K(mVar.c().l().f315g));
                            eVar.k(arrayList3);
                            return;
                        }
                        throw new w("GoogleMap uninitialized", "getVisibleRegion called prior to map initialization", null);
                    case 4:
                        ArrayList arrayList4 = new ArrayList();
                        try {
                            iVar2.Z((m0) ((ArrayList) obj).get(0));
                            arrayList4.add(0, null);
                        } catch (Throwable th4) {
                            arrayList4 = z3.d.Y(th4);
                        }
                        eVar.k(arrayList4);
                        return;
                    case 5:
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = (ArrayList) obj;
                        try {
                            iVar2.G((m0) arrayList6.get(0), (Long) arrayList6.get(1));
                            arrayList5.add(0, null);
                        } catch (Throwable th5) {
                            arrayList5 = z3.d.Y(th5);
                        }
                        eVar.k(arrayList5);
                        return;
                    case 6:
                        ArrayList arrayList7 = new ArrayList();
                        try {
                            mVar2 = iVar2.f2732f;
                        } catch (Throwable th6) {
                            arrayList7 = z3.d.Y(th6);
                        }
                        if (mVar2 != null) {
                            arrayList7.add(0, Double.valueOf(mVar2.b().f626d));
                            eVar.k(arrayList7);
                            return;
                        }
                        throw new w("GoogleMap uninitialized", "getZoomLevel called prior to map initialization", null);
                    case 7:
                        ArrayList arrayList8 = new ArrayList();
                        try {
                            tVar = (t) iVar2.f2744s.f2869b.get((String) ((ArrayList) obj).get(0));
                        } catch (Throwable th7) {
                            arrayList8 = z3.d.Y(th7);
                        }
                        if (tVar != null) {
                            b1.n nVar = (b1.n) tVar.f2858a.get();
                            if (nVar != null) {
                                nVar.j();
                            }
                            arrayList8.add(0, null);
                            eVar.k(arrayList8);
                            return;
                        }
                        throw new w("Invalid markerId", "showInfoWindow called with invalid markerId", null);
                    case 8:
                        ArrayList arrayList9 = new ArrayList();
                        try {
                            iVar2.V((String) ((ArrayList) obj).get(0));
                            arrayList9.add(0, null);
                        } catch (Throwable th8) {
                            arrayList9 = z3.d.Y(th8);
                        }
                        eVar.k(arrayList9);
                        return;
                    case m2.h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        ArrayList arrayList10 = new ArrayList();
                        try {
                            tVar2 = (t) iVar2.f2744s.f2869b.get((String) ((ArrayList) obj).get(0));
                        } catch (Throwable th9) {
                            arrayList10 = z3.d.Y(th9);
                        }
                        if (tVar2 != null) {
                            b1.n nVar2 = (b1.n) tVar2.f2858a.get();
                            if (nVar2 == null) {
                                d6 = false;
                            } else {
                                d6 = nVar2.d();
                            }
                            arrayList10.add(0, Boolean.valueOf(d6));
                            eVar.k(arrayList10);
                            return;
                        }
                        throw new w("Invalid markerId", "isInfoWindowShown called with invalid markerId", null);
                    case m2.h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        ArrayList arrayList11 = new ArrayList();
                        try {
                            arrayList11.add(0, Boolean.valueOf(iVar2.g0((String) ((ArrayList) obj).get(0))));
                        } catch (Throwable th10) {
                            arrayList11 = z3.d.Y(th10);
                        }
                        eVar.k(arrayList11);
                        return;
                    case 11:
                        ArrayList arrayList12 = new ArrayList();
                        k1 k1Var = (k1) ((ArrayList) obj).get(0);
                        try {
                            iVar2.getClass();
                            z3.d.C(k1Var, iVar2);
                            arrayList12.add(0, null);
                        } catch (Throwable th11) {
                            arrayList12 = z3.d.Y(th11);
                        }
                        eVar.k(arrayList12);
                        return;
                    case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                        ArrayList arrayList13 = new ArrayList();
                        try {
                            arrayList13.add(0, Boolean.valueOf(iVar2.L));
                        } catch (Throwable th12) {
                            arrayList13 = z3.d.Y(th12);
                        }
                        eVar.k(arrayList13);
                        return;
                    case 13:
                        ArrayList arrayList14 = new ArrayList();
                        String str = (String) ((ArrayList) obj).get(0);
                        try {
                            androidx.lifecycle.l0 l0Var = iVar2.f2750y;
                            if (str == null) {
                                l0Var.getClass();
                            } else {
                                f2 f2Var = (f2) ((Map) l0Var.f280a).get(str);
                                if (f2Var != null) {
                                    b1.y yVar = f2Var.f2695a;
                                    yVar.getClass();
                                    try {
                                        y0.j jVar = (y0.j) yVar.f397a;
                                        jVar.d(jVar.c(), 2);
                                    } catch (RemoteException e6) {
                                        throw new RuntimeException(e6);
                                    }
                                }
                            }
                            arrayList14.add(0, null);
                        } catch (Throwable th13) {
                            arrayList14 = z3.d.Y(th13);
                        }
                        eVar.k(arrayList14);
                        return;
                    case 14:
                        y yVar2 = new y(new ArrayList(), eVar, 0);
                        z0.m mVar3 = iVar2.f2732f;
                        if (mVar3 == null) {
                            yVar2.a(new w("GoogleMap uninitialized", "takeSnapshot", null));
                            return;
                        }
                        p1.a aVar = new p1.a(13, yVar2);
                        try {
                            a1.o oVar = mVar3.f4398a;
                            z0.c0 c0Var = new z0.c0(aVar);
                            Parcel c = oVar.c();
                            y0.p.d(c, c0Var);
                            y0.p.d(c, null);
                            oVar.d(c, 38);
                            return;
                        } catch (RemoteException e7) {
                            throw new RuntimeException(e7);
                        }
                    case 15:
                        ArrayList arrayList15 = new ArrayList();
                        ArrayList arrayList16 = (ArrayList) obj;
                        try {
                            iVar2.c0((List) arrayList16.get(0), (List) arrayList16.get(1), (List) arrayList16.get(2));
                            arrayList15.add(0, null);
                        } catch (Throwable th14) {
                            arrayList15 = z3.d.Y(th14);
                        }
                        eVar.k(arrayList15);
                        return;
                    case 16:
                        ArrayList arrayList17 = new ArrayList();
                        ArrayList arrayList18 = (ArrayList) obj;
                        try {
                            iVar2.f0((List) arrayList18.get(0), (List) arrayList18.get(1), (List) arrayList18.get(2));
                            arrayList17.add(0, null);
                        } catch (Throwable th15) {
                            arrayList17 = z3.d.Y(th15);
                        }
                        eVar.k(arrayList17);
                        return;
                    case m2.h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        ArrayList arrayList19 = new ArrayList();
                        ArrayList arrayList20 = (ArrayList) obj;
                        try {
                            iVar2.d0((List) arrayList20.get(0), (List) arrayList20.get(1));
                            arrayList19.add(0, null);
                        } catch (Throwable th16) {
                            arrayList19 = z3.d.Y(th16);
                        }
                        eVar.k(arrayList19);
                        return;
                    case m2.h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        ArrayList arrayList21 = new ArrayList();
                        ArrayList arrayList22 = (ArrayList) obj;
                        try {
                            iVar2.h0((List) arrayList22.get(0), (List) arrayList22.get(1), (List) arrayList22.get(2));
                            arrayList21.add(0, null);
                        } catch (Throwable th17) {
                            arrayList21 = z3.d.Y(th17);
                        }
                        eVar.k(arrayList21);
                        return;
                    case 19:
                        ArrayList arrayList23 = new ArrayList();
                        ArrayList arrayList24 = (ArrayList) obj;
                        try {
                            iVar2.j0((List) arrayList24.get(0), (List) arrayList24.get(1), (List) arrayList24.get(2));
                            arrayList23.add(0, null);
                        } catch (Throwable th18) {
                            arrayList23 = z3.d.Y(th18);
                        }
                        eVar.k(arrayList23);
                        return;
                    case 20:
                        ArrayList arrayList25 = new ArrayList();
                        ArrayList arrayList26 = (ArrayList) obj;
                        try {
                            iVar2.k0((List) arrayList26.get(0), (List) arrayList26.get(1), (List) arrayList26.get(2));
                            arrayList25.add(0, null);
                        } catch (Throwable th19) {
                            arrayList25 = z3.d.Y(th19);
                        }
                        eVar.k(arrayList25);
                        return;
                    case 21:
                        ArrayList arrayList27 = new ArrayList();
                        ArrayList arrayList28 = (ArrayList) obj;
                        try {
                            iVar2.l0((List) arrayList28.get(0), (List) arrayList28.get(1), (List) arrayList28.get(2));
                            arrayList27.add(0, null);
                        } catch (Throwable th20) {
                            arrayList27 = z3.d.Y(th20);
                        }
                        eVar.k(arrayList27);
                        return;
                    default:
                        ArrayList arrayList29 = new ArrayList();
                        ArrayList arrayList30 = (ArrayList) obj;
                        try {
                            iVar2.e0((List) arrayList30.get(0), (List) arrayList30.get(1), (List) arrayList30.get(2));
                            arrayList29.add(0, null);
                        } catch (Throwable th21) {
                            arrayList29 = z3.d.Y(th21);
                        }
                        eVar.k(arrayList29);
                        return;
                }
            }
        });
    }

    public static /* synthetic */ String h(int i5) {
        if (i5 != 1) {
            if (i5 == 2) {
                return "LIMIT_TO_LAST";
            }
            throw null;
        }
        return "LIMIT_TO_FIRST";
    }

    public static /* synthetic */ String i(int i5) {
        if (i5 != 1) {
            if (i5 == 2) {
                return "LATEST";
            }
            throw null;
        }
        return "LEGACY";
    }

    public static void j(j3.f fVar, String str, s3.i iVar) {
        String concat;
        if (str.isEmpty()) {
            concat = "";
        } else {
            concat = ".".concat(str);
        }
        String m5 = a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.waitForMap", concat);
        s3.c0 c0Var = s3.c0.f2655d;
        q.w wVar = new q.w(fVar, m5, c0Var, null);
        if (iVar != null) {
            g(iVar, 0, wVar);
        } else {
            wVar.i(null);
        }
        q.w wVar2 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateMapConfiguration", concat), c0Var, null);
        if (iVar != null) {
            g(iVar, 11, wVar2);
        } else {
            wVar2.i(null);
        }
        q.w wVar3 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateCircles", concat), c0Var, null);
        if (iVar != null) {
            g(iVar, 15, wVar3);
        } else {
            wVar3.i(null);
        }
        q.w wVar4 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateHeatmaps", concat), c0Var, null);
        if (iVar != null) {
            g(iVar, 16, wVar4);
        } else {
            wVar4.i(null);
        }
        q.w wVar5 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateClusterManagers", concat), c0Var, null);
        if (iVar != null) {
            g(iVar, 17, wVar5);
        } else {
            wVar5.i(null);
        }
        q.w wVar6 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateMarkers", concat), c0Var, null);
        if (iVar != null) {
            g(iVar, 18, wVar6);
        } else {
            wVar6.i(null);
        }
        q.w wVar7 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updatePolygons", concat), c0Var, null);
        if (iVar != null) {
            g(iVar, 19, wVar7);
        } else {
            wVar7.i(null);
        }
        q.w wVar8 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updatePolylines", concat), c0Var, null);
        if (iVar != null) {
            g(iVar, 20, wVar8);
        } else {
            wVar8.i(null);
        }
        q.w wVar9 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateTileOverlays", concat), c0Var, null);
        if (iVar != null) {
            g(iVar, 21, wVar9);
        } else {
            wVar9.i(null);
        }
        q.w wVar10 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateGroundOverlays", concat), c0Var, null);
        if (iVar != null) {
            g(iVar, 22, wVar10);
        } else {
            wVar10.i(null);
        }
        q.w wVar11 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.getScreenCoordinate", concat), c0Var, null);
        if (iVar != null) {
            g(iVar, 1, wVar11);
        } else {
            wVar11.i(null);
        }
        q.w wVar12 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.getLatLng", concat), c0Var, null);
        if (iVar != null) {
            g(iVar, 2, wVar12);
        } else {
            wVar12.i(null);
        }
        q.w wVar13 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.getVisibleRegion", concat), c0Var, null);
        if (iVar != null) {
            g(iVar, 3, wVar13);
        } else {
            wVar13.i(null);
        }
        q.w wVar14 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.moveCamera", concat), c0Var, null);
        if (iVar != null) {
            g(iVar, 4, wVar14);
        } else {
            wVar14.i(null);
        }
        q.w wVar15 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.animateCamera", concat), c0Var, null);
        if (iVar != null) {
            g(iVar, 5, wVar15);
        } else {
            wVar15.i(null);
        }
        q.w wVar16 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.getZoomLevel", concat), c0Var, null);
        if (iVar != null) {
            g(iVar, 6, wVar16);
        } else {
            wVar16.i(null);
        }
        q.w wVar17 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.showInfoWindow", concat), c0Var, null);
        if (iVar != null) {
            g(iVar, 7, wVar17);
        } else {
            wVar17.i(null);
        }
        q.w wVar18 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.hideInfoWindow", concat), c0Var, null);
        if (iVar != null) {
            g(iVar, 8, wVar18);
        } else {
            wVar18.i(null);
        }
        q.w wVar19 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.isInfoWindowShown", concat), c0Var, null);
        if (iVar != null) {
            g(iVar, 9, wVar19);
        } else {
            wVar19.i(null);
        }
        q.w wVar20 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.setStyle", concat), c0Var, null);
        if (iVar != null) {
            g(iVar, 10, wVar20);
        } else {
            wVar20.i(null);
        }
        q.w wVar21 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.didLastStyleSucceed", concat), c0Var, null);
        if (iVar != null) {
            g(iVar, 12, wVar21);
        } else {
            wVar21.i(null);
        }
        q.w wVar22 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.clearTileCache", concat), c0Var, null);
        if (iVar != null) {
            g(iVar, 13, wVar22);
        } else {
            wVar22.i(null);
        }
        q.w wVar23 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.takeSnapshot", concat), c0Var, null);
        if (iVar != null) {
            g(iVar, 14, wVar23);
        } else {
            wVar23.i(null);
        }
    }

    public static void k(j3.f fVar, String str, final s3.b0 b0Var) {
        String concat;
        if (str.isEmpty()) {
            concat = "";
        } else {
            concat = ".".concat(str);
        }
        String m5 = a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areBuildingsEnabled", concat);
        s3.c0 c0Var = s3.c0.f2655d;
        q.w wVar = new q.w(fVar, m5, c0Var, null);
        if (b0Var != null) {
            wVar.i(new j3.b() { // from class: s3.a0
                @Override // j3.b
                public final void m(Object obj, f.e eVar) {
                    z0.m mVar;
                    int i5 = r2;
                    boolean z5 = true;
                    b0 b0Var2 = b0Var;
                    switch (i5) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                mVar = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar);
                            } catch (Throwable th) {
                                arrayList = z3.d.Y(th);
                            }
                            try {
                                a1.o oVar = mVar.f4398a;
                                Parcel b6 = oVar.b(oVar.c(), 40);
                                int i6 = y0.p.f4252a;
                                if (b6.readInt() == 0) {
                                    z5 = false;
                                }
                                b6.recycle();
                                arrayList.add(0, Boolean.valueOf(z5));
                                eVar.k(arrayList);
                                return;
                            } catch (RemoteException e6) {
                                throw new RuntimeException(e6);
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                z0.m mVar2 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar2);
                                try {
                                    a1.o oVar2 = mVar2.f4398a;
                                    Parcel b7 = oVar2.b(oVar2.c(), 17);
                                    int i7 = y0.p.f4252a;
                                    if (b7.readInt() == 0) {
                                        z5 = false;
                                    }
                                    b7.recycle();
                                    arrayList2.add(0, Boolean.valueOf(z5));
                                } catch (RemoteException e7) {
                                    throw new RuntimeException(e7);
                                }
                            } catch (Throwable th2) {
                                arrayList2 = z3.d.Y(th2);
                            }
                            eVar.k(arrayList2);
                            return;
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, ((i) b0Var2).T((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = z3.d.Y(th3);
                            }
                            eVar.k(arrayList3);
                            return;
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, ((i) b0Var2).Q((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th4) {
                                arrayList4 = z3.d.Y(th4);
                            }
                            eVar.k(arrayList4);
                            return;
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, ((i) b0Var2).U());
                            } catch (Throwable th5) {
                                arrayList5 = z3.d.Y(th5);
                            }
                            eVar.k(arrayList5);
                            return;
                        case 5:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, ((i) b0Var2).P((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th6) {
                                arrayList6 = z3.d.Y(th6);
                            }
                            eVar.k(arrayList6);
                            return;
                        case 6:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                z0.m mVar3 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar3);
                                arrayList7.add(0, z3.d.f(mVar3.b()));
                            } catch (Throwable th7) {
                                arrayList7 = z3.d.Y(th7);
                            }
                            eVar.k(arrayList7);
                            return;
                        case 7:
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, ((i) b0Var2).H());
                            } catch (Throwable th8) {
                                arrayList8 = z3.d.Y(th8);
                            }
                            eVar.k(arrayList8);
                            return;
                        case 8:
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                arrayList9.add(0, ((i) b0Var2).K());
                            } catch (Throwable th9) {
                                arrayList9 = z3.d.Y(th9);
                            }
                            eVar.k(arrayList9);
                            return;
                        case m2.h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, ((i) b0Var2).I());
                            } catch (Throwable th10) {
                                arrayList10 = z3.d.Y(th10);
                            }
                            eVar.k(arrayList10);
                            return;
                        case m2.h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                            ArrayList arrayList11 = new ArrayList();
                            try {
                                arrayList11.add(0, ((i) b0Var2).J());
                            } catch (Throwable th11) {
                                arrayList11 = z3.d.Y(th11);
                            }
                            eVar.k(arrayList11);
                            return;
                        case 11:
                            ArrayList arrayList12 = new ArrayList();
                            try {
                                arrayList12.add(0, ((i) b0Var2).L());
                            } catch (Throwable th12) {
                                arrayList12 = z3.d.Y(th12);
                            }
                            eVar.k(arrayList12);
                            return;
                        case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                            ArrayList arrayList13 = new ArrayList();
                            try {
                                arrayList13.add(0, ((i) b0Var2).W());
                            } catch (Throwable th13) {
                                arrayList13 = z3.d.Y(th13);
                            }
                            eVar.k(arrayList13);
                            return;
                        case 13:
                            ArrayList arrayList14 = new ArrayList();
                            try {
                                arrayList14.add(0, ((i) b0Var2).f2730d.f618m);
                            } catch (Throwable th14) {
                                arrayList14 = z3.d.Y(th14);
                            }
                            eVar.k(arrayList14);
                            return;
                        case 14:
                            ArrayList arrayList15 = new ArrayList();
                            try {
                                arrayList15.add(0, ((i) b0Var2).X());
                            } catch (Throwable th15) {
                                arrayList15 = z3.d.Y(th15);
                            }
                            eVar.k(arrayList15);
                            return;
                        default:
                            ArrayList arrayList16 = new ArrayList();
                            try {
                                arrayList16.add(0, ((i) b0Var2).Y());
                            } catch (Throwable th16) {
                                arrayList16 = z3.d.Y(th16);
                            }
                            eVar.k(arrayList16);
                            return;
                    }
                }
            });
        } else {
            wVar.i(null);
        }
        q.w wVar2 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areRotateGesturesEnabled", concat), c0Var, null);
        if (b0Var != null) {
            wVar2.i(new j3.b() { // from class: s3.a0
                @Override // j3.b
                public final void m(Object obj, f.e eVar) {
                    z0.m mVar;
                    int i5 = r2;
                    boolean z5 = true;
                    b0 b0Var2 = b0Var;
                    switch (i5) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                mVar = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar);
                            } catch (Throwable th) {
                                arrayList = z3.d.Y(th);
                            }
                            try {
                                a1.o oVar = mVar.f4398a;
                                Parcel b6 = oVar.b(oVar.c(), 40);
                                int i6 = y0.p.f4252a;
                                if (b6.readInt() == 0) {
                                    z5 = false;
                                }
                                b6.recycle();
                                arrayList.add(0, Boolean.valueOf(z5));
                                eVar.k(arrayList);
                                return;
                            } catch (RemoteException e6) {
                                throw new RuntimeException(e6);
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                z0.m mVar2 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar2);
                                try {
                                    a1.o oVar2 = mVar2.f4398a;
                                    Parcel b7 = oVar2.b(oVar2.c(), 17);
                                    int i7 = y0.p.f4252a;
                                    if (b7.readInt() == 0) {
                                        z5 = false;
                                    }
                                    b7.recycle();
                                    arrayList2.add(0, Boolean.valueOf(z5));
                                } catch (RemoteException e7) {
                                    throw new RuntimeException(e7);
                                }
                            } catch (Throwable th2) {
                                arrayList2 = z3.d.Y(th2);
                            }
                            eVar.k(arrayList2);
                            return;
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, ((i) b0Var2).T((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = z3.d.Y(th3);
                            }
                            eVar.k(arrayList3);
                            return;
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, ((i) b0Var2).Q((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th4) {
                                arrayList4 = z3.d.Y(th4);
                            }
                            eVar.k(arrayList4);
                            return;
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, ((i) b0Var2).U());
                            } catch (Throwable th5) {
                                arrayList5 = z3.d.Y(th5);
                            }
                            eVar.k(arrayList5);
                            return;
                        case 5:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, ((i) b0Var2).P((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th6) {
                                arrayList6 = z3.d.Y(th6);
                            }
                            eVar.k(arrayList6);
                            return;
                        case 6:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                z0.m mVar3 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar3);
                                arrayList7.add(0, z3.d.f(mVar3.b()));
                            } catch (Throwable th7) {
                                arrayList7 = z3.d.Y(th7);
                            }
                            eVar.k(arrayList7);
                            return;
                        case 7:
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, ((i) b0Var2).H());
                            } catch (Throwable th8) {
                                arrayList8 = z3.d.Y(th8);
                            }
                            eVar.k(arrayList8);
                            return;
                        case 8:
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                arrayList9.add(0, ((i) b0Var2).K());
                            } catch (Throwable th9) {
                                arrayList9 = z3.d.Y(th9);
                            }
                            eVar.k(arrayList9);
                            return;
                        case m2.h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, ((i) b0Var2).I());
                            } catch (Throwable th10) {
                                arrayList10 = z3.d.Y(th10);
                            }
                            eVar.k(arrayList10);
                            return;
                        case m2.h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                            ArrayList arrayList11 = new ArrayList();
                            try {
                                arrayList11.add(0, ((i) b0Var2).J());
                            } catch (Throwable th11) {
                                arrayList11 = z3.d.Y(th11);
                            }
                            eVar.k(arrayList11);
                            return;
                        case 11:
                            ArrayList arrayList12 = new ArrayList();
                            try {
                                arrayList12.add(0, ((i) b0Var2).L());
                            } catch (Throwable th12) {
                                arrayList12 = z3.d.Y(th12);
                            }
                            eVar.k(arrayList12);
                            return;
                        case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                            ArrayList arrayList13 = new ArrayList();
                            try {
                                arrayList13.add(0, ((i) b0Var2).W());
                            } catch (Throwable th13) {
                                arrayList13 = z3.d.Y(th13);
                            }
                            eVar.k(arrayList13);
                            return;
                        case 13:
                            ArrayList arrayList14 = new ArrayList();
                            try {
                                arrayList14.add(0, ((i) b0Var2).f2730d.f618m);
                            } catch (Throwable th14) {
                                arrayList14 = z3.d.Y(th14);
                            }
                            eVar.k(arrayList14);
                            return;
                        case 14:
                            ArrayList arrayList15 = new ArrayList();
                            try {
                                arrayList15.add(0, ((i) b0Var2).X());
                            } catch (Throwable th15) {
                                arrayList15 = z3.d.Y(th15);
                            }
                            eVar.k(arrayList15);
                            return;
                        default:
                            ArrayList arrayList16 = new ArrayList();
                            try {
                                arrayList16.add(0, ((i) b0Var2).Y());
                            } catch (Throwable th16) {
                                arrayList16 = z3.d.Y(th16);
                            }
                            eVar.k(arrayList16);
                            return;
                    }
                }
            });
        } else {
            wVar2.i(null);
        }
        q.w wVar3 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areZoomControlsEnabled", concat), c0Var, null);
        if (b0Var != null) {
            wVar3.i(new j3.b() { // from class: s3.a0
                @Override // j3.b
                public final void m(Object obj, f.e eVar) {
                    z0.m mVar;
                    int i5 = r2;
                    boolean z5 = true;
                    b0 b0Var2 = b0Var;
                    switch (i5) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                mVar = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar);
                            } catch (Throwable th) {
                                arrayList = z3.d.Y(th);
                            }
                            try {
                                a1.o oVar = mVar.f4398a;
                                Parcel b6 = oVar.b(oVar.c(), 40);
                                int i6 = y0.p.f4252a;
                                if (b6.readInt() == 0) {
                                    z5 = false;
                                }
                                b6.recycle();
                                arrayList.add(0, Boolean.valueOf(z5));
                                eVar.k(arrayList);
                                return;
                            } catch (RemoteException e6) {
                                throw new RuntimeException(e6);
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                z0.m mVar2 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar2);
                                try {
                                    a1.o oVar2 = mVar2.f4398a;
                                    Parcel b7 = oVar2.b(oVar2.c(), 17);
                                    int i7 = y0.p.f4252a;
                                    if (b7.readInt() == 0) {
                                        z5 = false;
                                    }
                                    b7.recycle();
                                    arrayList2.add(0, Boolean.valueOf(z5));
                                } catch (RemoteException e7) {
                                    throw new RuntimeException(e7);
                                }
                            } catch (Throwable th2) {
                                arrayList2 = z3.d.Y(th2);
                            }
                            eVar.k(arrayList2);
                            return;
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, ((i) b0Var2).T((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = z3.d.Y(th3);
                            }
                            eVar.k(arrayList3);
                            return;
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, ((i) b0Var2).Q((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th4) {
                                arrayList4 = z3.d.Y(th4);
                            }
                            eVar.k(arrayList4);
                            return;
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, ((i) b0Var2).U());
                            } catch (Throwable th5) {
                                arrayList5 = z3.d.Y(th5);
                            }
                            eVar.k(arrayList5);
                            return;
                        case 5:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, ((i) b0Var2).P((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th6) {
                                arrayList6 = z3.d.Y(th6);
                            }
                            eVar.k(arrayList6);
                            return;
                        case 6:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                z0.m mVar3 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar3);
                                arrayList7.add(0, z3.d.f(mVar3.b()));
                            } catch (Throwable th7) {
                                arrayList7 = z3.d.Y(th7);
                            }
                            eVar.k(arrayList7);
                            return;
                        case 7:
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, ((i) b0Var2).H());
                            } catch (Throwable th8) {
                                arrayList8 = z3.d.Y(th8);
                            }
                            eVar.k(arrayList8);
                            return;
                        case 8:
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                arrayList9.add(0, ((i) b0Var2).K());
                            } catch (Throwable th9) {
                                arrayList9 = z3.d.Y(th9);
                            }
                            eVar.k(arrayList9);
                            return;
                        case m2.h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, ((i) b0Var2).I());
                            } catch (Throwable th10) {
                                arrayList10 = z3.d.Y(th10);
                            }
                            eVar.k(arrayList10);
                            return;
                        case m2.h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                            ArrayList arrayList11 = new ArrayList();
                            try {
                                arrayList11.add(0, ((i) b0Var2).J());
                            } catch (Throwable th11) {
                                arrayList11 = z3.d.Y(th11);
                            }
                            eVar.k(arrayList11);
                            return;
                        case 11:
                            ArrayList arrayList12 = new ArrayList();
                            try {
                                arrayList12.add(0, ((i) b0Var2).L());
                            } catch (Throwable th12) {
                                arrayList12 = z3.d.Y(th12);
                            }
                            eVar.k(arrayList12);
                            return;
                        case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                            ArrayList arrayList13 = new ArrayList();
                            try {
                                arrayList13.add(0, ((i) b0Var2).W());
                            } catch (Throwable th13) {
                                arrayList13 = z3.d.Y(th13);
                            }
                            eVar.k(arrayList13);
                            return;
                        case 13:
                            ArrayList arrayList14 = new ArrayList();
                            try {
                                arrayList14.add(0, ((i) b0Var2).f2730d.f618m);
                            } catch (Throwable th14) {
                                arrayList14 = z3.d.Y(th14);
                            }
                            eVar.k(arrayList14);
                            return;
                        case 14:
                            ArrayList arrayList15 = new ArrayList();
                            try {
                                arrayList15.add(0, ((i) b0Var2).X());
                            } catch (Throwable th15) {
                                arrayList15 = z3.d.Y(th15);
                            }
                            eVar.k(arrayList15);
                            return;
                        default:
                            ArrayList arrayList16 = new ArrayList();
                            try {
                                arrayList16.add(0, ((i) b0Var2).Y());
                            } catch (Throwable th16) {
                                arrayList16 = z3.d.Y(th16);
                            }
                            eVar.k(arrayList16);
                            return;
                    }
                }
            });
        } else {
            wVar3.i(null);
        }
        q.w wVar4 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areScrollGesturesEnabled", concat), c0Var, null);
        if (b0Var != null) {
            wVar4.i(new j3.b() { // from class: s3.a0
                @Override // j3.b
                public final void m(Object obj, f.e eVar) {
                    z0.m mVar;
                    int i5 = r2;
                    boolean z5 = true;
                    b0 b0Var2 = b0Var;
                    switch (i5) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                mVar = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar);
                            } catch (Throwable th) {
                                arrayList = z3.d.Y(th);
                            }
                            try {
                                a1.o oVar = mVar.f4398a;
                                Parcel b6 = oVar.b(oVar.c(), 40);
                                int i6 = y0.p.f4252a;
                                if (b6.readInt() == 0) {
                                    z5 = false;
                                }
                                b6.recycle();
                                arrayList.add(0, Boolean.valueOf(z5));
                                eVar.k(arrayList);
                                return;
                            } catch (RemoteException e6) {
                                throw new RuntimeException(e6);
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                z0.m mVar2 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar2);
                                try {
                                    a1.o oVar2 = mVar2.f4398a;
                                    Parcel b7 = oVar2.b(oVar2.c(), 17);
                                    int i7 = y0.p.f4252a;
                                    if (b7.readInt() == 0) {
                                        z5 = false;
                                    }
                                    b7.recycle();
                                    arrayList2.add(0, Boolean.valueOf(z5));
                                } catch (RemoteException e7) {
                                    throw new RuntimeException(e7);
                                }
                            } catch (Throwable th2) {
                                arrayList2 = z3.d.Y(th2);
                            }
                            eVar.k(arrayList2);
                            return;
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, ((i) b0Var2).T((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = z3.d.Y(th3);
                            }
                            eVar.k(arrayList3);
                            return;
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, ((i) b0Var2).Q((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th4) {
                                arrayList4 = z3.d.Y(th4);
                            }
                            eVar.k(arrayList4);
                            return;
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, ((i) b0Var2).U());
                            } catch (Throwable th5) {
                                arrayList5 = z3.d.Y(th5);
                            }
                            eVar.k(arrayList5);
                            return;
                        case 5:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, ((i) b0Var2).P((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th6) {
                                arrayList6 = z3.d.Y(th6);
                            }
                            eVar.k(arrayList6);
                            return;
                        case 6:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                z0.m mVar3 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar3);
                                arrayList7.add(0, z3.d.f(mVar3.b()));
                            } catch (Throwable th7) {
                                arrayList7 = z3.d.Y(th7);
                            }
                            eVar.k(arrayList7);
                            return;
                        case 7:
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, ((i) b0Var2).H());
                            } catch (Throwable th8) {
                                arrayList8 = z3.d.Y(th8);
                            }
                            eVar.k(arrayList8);
                            return;
                        case 8:
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                arrayList9.add(0, ((i) b0Var2).K());
                            } catch (Throwable th9) {
                                arrayList9 = z3.d.Y(th9);
                            }
                            eVar.k(arrayList9);
                            return;
                        case m2.h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, ((i) b0Var2).I());
                            } catch (Throwable th10) {
                                arrayList10 = z3.d.Y(th10);
                            }
                            eVar.k(arrayList10);
                            return;
                        case m2.h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                            ArrayList arrayList11 = new ArrayList();
                            try {
                                arrayList11.add(0, ((i) b0Var2).J());
                            } catch (Throwable th11) {
                                arrayList11 = z3.d.Y(th11);
                            }
                            eVar.k(arrayList11);
                            return;
                        case 11:
                            ArrayList arrayList12 = new ArrayList();
                            try {
                                arrayList12.add(0, ((i) b0Var2).L());
                            } catch (Throwable th12) {
                                arrayList12 = z3.d.Y(th12);
                            }
                            eVar.k(arrayList12);
                            return;
                        case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                            ArrayList arrayList13 = new ArrayList();
                            try {
                                arrayList13.add(0, ((i) b0Var2).W());
                            } catch (Throwable th13) {
                                arrayList13 = z3.d.Y(th13);
                            }
                            eVar.k(arrayList13);
                            return;
                        case 13:
                            ArrayList arrayList14 = new ArrayList();
                            try {
                                arrayList14.add(0, ((i) b0Var2).f2730d.f618m);
                            } catch (Throwable th14) {
                                arrayList14 = z3.d.Y(th14);
                            }
                            eVar.k(arrayList14);
                            return;
                        case 14:
                            ArrayList arrayList15 = new ArrayList();
                            try {
                                arrayList15.add(0, ((i) b0Var2).X());
                            } catch (Throwable th15) {
                                arrayList15 = z3.d.Y(th15);
                            }
                            eVar.k(arrayList15);
                            return;
                        default:
                            ArrayList arrayList16 = new ArrayList();
                            try {
                                arrayList16.add(0, ((i) b0Var2).Y());
                            } catch (Throwable th16) {
                                arrayList16 = z3.d.Y(th16);
                            }
                            eVar.k(arrayList16);
                            return;
                    }
                }
            });
        } else {
            wVar4.i(null);
        }
        q.w wVar5 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areTiltGesturesEnabled", concat), c0Var, null);
        if (b0Var != null) {
            wVar5.i(new j3.b() { // from class: s3.a0
                @Override // j3.b
                public final void m(Object obj, f.e eVar) {
                    z0.m mVar;
                    int i5 = r2;
                    boolean z5 = true;
                    b0 b0Var2 = b0Var;
                    switch (i5) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                mVar = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar);
                            } catch (Throwable th) {
                                arrayList = z3.d.Y(th);
                            }
                            try {
                                a1.o oVar = mVar.f4398a;
                                Parcel b6 = oVar.b(oVar.c(), 40);
                                int i6 = y0.p.f4252a;
                                if (b6.readInt() == 0) {
                                    z5 = false;
                                }
                                b6.recycle();
                                arrayList.add(0, Boolean.valueOf(z5));
                                eVar.k(arrayList);
                                return;
                            } catch (RemoteException e6) {
                                throw new RuntimeException(e6);
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                z0.m mVar2 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar2);
                                try {
                                    a1.o oVar2 = mVar2.f4398a;
                                    Parcel b7 = oVar2.b(oVar2.c(), 17);
                                    int i7 = y0.p.f4252a;
                                    if (b7.readInt() == 0) {
                                        z5 = false;
                                    }
                                    b7.recycle();
                                    arrayList2.add(0, Boolean.valueOf(z5));
                                } catch (RemoteException e7) {
                                    throw new RuntimeException(e7);
                                }
                            } catch (Throwable th2) {
                                arrayList2 = z3.d.Y(th2);
                            }
                            eVar.k(arrayList2);
                            return;
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, ((i) b0Var2).T((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = z3.d.Y(th3);
                            }
                            eVar.k(arrayList3);
                            return;
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, ((i) b0Var2).Q((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th4) {
                                arrayList4 = z3.d.Y(th4);
                            }
                            eVar.k(arrayList4);
                            return;
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, ((i) b0Var2).U());
                            } catch (Throwable th5) {
                                arrayList5 = z3.d.Y(th5);
                            }
                            eVar.k(arrayList5);
                            return;
                        case 5:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, ((i) b0Var2).P((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th6) {
                                arrayList6 = z3.d.Y(th6);
                            }
                            eVar.k(arrayList6);
                            return;
                        case 6:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                z0.m mVar3 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar3);
                                arrayList7.add(0, z3.d.f(mVar3.b()));
                            } catch (Throwable th7) {
                                arrayList7 = z3.d.Y(th7);
                            }
                            eVar.k(arrayList7);
                            return;
                        case 7:
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, ((i) b0Var2).H());
                            } catch (Throwable th8) {
                                arrayList8 = z3.d.Y(th8);
                            }
                            eVar.k(arrayList8);
                            return;
                        case 8:
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                arrayList9.add(0, ((i) b0Var2).K());
                            } catch (Throwable th9) {
                                arrayList9 = z3.d.Y(th9);
                            }
                            eVar.k(arrayList9);
                            return;
                        case m2.h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, ((i) b0Var2).I());
                            } catch (Throwable th10) {
                                arrayList10 = z3.d.Y(th10);
                            }
                            eVar.k(arrayList10);
                            return;
                        case m2.h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                            ArrayList arrayList11 = new ArrayList();
                            try {
                                arrayList11.add(0, ((i) b0Var2).J());
                            } catch (Throwable th11) {
                                arrayList11 = z3.d.Y(th11);
                            }
                            eVar.k(arrayList11);
                            return;
                        case 11:
                            ArrayList arrayList12 = new ArrayList();
                            try {
                                arrayList12.add(0, ((i) b0Var2).L());
                            } catch (Throwable th12) {
                                arrayList12 = z3.d.Y(th12);
                            }
                            eVar.k(arrayList12);
                            return;
                        case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                            ArrayList arrayList13 = new ArrayList();
                            try {
                                arrayList13.add(0, ((i) b0Var2).W());
                            } catch (Throwable th13) {
                                arrayList13 = z3.d.Y(th13);
                            }
                            eVar.k(arrayList13);
                            return;
                        case 13:
                            ArrayList arrayList14 = new ArrayList();
                            try {
                                arrayList14.add(0, ((i) b0Var2).f2730d.f618m);
                            } catch (Throwable th14) {
                                arrayList14 = z3.d.Y(th14);
                            }
                            eVar.k(arrayList14);
                            return;
                        case 14:
                            ArrayList arrayList15 = new ArrayList();
                            try {
                                arrayList15.add(0, ((i) b0Var2).X());
                            } catch (Throwable th15) {
                                arrayList15 = z3.d.Y(th15);
                            }
                            eVar.k(arrayList15);
                            return;
                        default:
                            ArrayList arrayList16 = new ArrayList();
                            try {
                                arrayList16.add(0, ((i) b0Var2).Y());
                            } catch (Throwable th16) {
                                arrayList16 = z3.d.Y(th16);
                            }
                            eVar.k(arrayList16);
                            return;
                    }
                }
            });
        } else {
            wVar5.i(null);
        }
        q.w wVar6 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areZoomGesturesEnabled", concat), c0Var, null);
        if (b0Var != null) {
            wVar6.i(new j3.b() { // from class: s3.a0
                @Override // j3.b
                public final void m(Object obj, f.e eVar) {
                    z0.m mVar;
                    int i5 = r2;
                    boolean z5 = true;
                    b0 b0Var2 = b0Var;
                    switch (i5) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                mVar = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar);
                            } catch (Throwable th) {
                                arrayList = z3.d.Y(th);
                            }
                            try {
                                a1.o oVar = mVar.f4398a;
                                Parcel b6 = oVar.b(oVar.c(), 40);
                                int i6 = y0.p.f4252a;
                                if (b6.readInt() == 0) {
                                    z5 = false;
                                }
                                b6.recycle();
                                arrayList.add(0, Boolean.valueOf(z5));
                                eVar.k(arrayList);
                                return;
                            } catch (RemoteException e6) {
                                throw new RuntimeException(e6);
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                z0.m mVar2 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar2);
                                try {
                                    a1.o oVar2 = mVar2.f4398a;
                                    Parcel b7 = oVar2.b(oVar2.c(), 17);
                                    int i7 = y0.p.f4252a;
                                    if (b7.readInt() == 0) {
                                        z5 = false;
                                    }
                                    b7.recycle();
                                    arrayList2.add(0, Boolean.valueOf(z5));
                                } catch (RemoteException e7) {
                                    throw new RuntimeException(e7);
                                }
                            } catch (Throwable th2) {
                                arrayList2 = z3.d.Y(th2);
                            }
                            eVar.k(arrayList2);
                            return;
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, ((i) b0Var2).T((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = z3.d.Y(th3);
                            }
                            eVar.k(arrayList3);
                            return;
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, ((i) b0Var2).Q((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th4) {
                                arrayList4 = z3.d.Y(th4);
                            }
                            eVar.k(arrayList4);
                            return;
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, ((i) b0Var2).U());
                            } catch (Throwable th5) {
                                arrayList5 = z3.d.Y(th5);
                            }
                            eVar.k(arrayList5);
                            return;
                        case 5:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, ((i) b0Var2).P((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th6) {
                                arrayList6 = z3.d.Y(th6);
                            }
                            eVar.k(arrayList6);
                            return;
                        case 6:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                z0.m mVar3 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar3);
                                arrayList7.add(0, z3.d.f(mVar3.b()));
                            } catch (Throwable th7) {
                                arrayList7 = z3.d.Y(th7);
                            }
                            eVar.k(arrayList7);
                            return;
                        case 7:
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, ((i) b0Var2).H());
                            } catch (Throwable th8) {
                                arrayList8 = z3.d.Y(th8);
                            }
                            eVar.k(arrayList8);
                            return;
                        case 8:
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                arrayList9.add(0, ((i) b0Var2).K());
                            } catch (Throwable th9) {
                                arrayList9 = z3.d.Y(th9);
                            }
                            eVar.k(arrayList9);
                            return;
                        case m2.h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, ((i) b0Var2).I());
                            } catch (Throwable th10) {
                                arrayList10 = z3.d.Y(th10);
                            }
                            eVar.k(arrayList10);
                            return;
                        case m2.h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                            ArrayList arrayList11 = new ArrayList();
                            try {
                                arrayList11.add(0, ((i) b0Var2).J());
                            } catch (Throwable th11) {
                                arrayList11 = z3.d.Y(th11);
                            }
                            eVar.k(arrayList11);
                            return;
                        case 11:
                            ArrayList arrayList12 = new ArrayList();
                            try {
                                arrayList12.add(0, ((i) b0Var2).L());
                            } catch (Throwable th12) {
                                arrayList12 = z3.d.Y(th12);
                            }
                            eVar.k(arrayList12);
                            return;
                        case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                            ArrayList arrayList13 = new ArrayList();
                            try {
                                arrayList13.add(0, ((i) b0Var2).W());
                            } catch (Throwable th13) {
                                arrayList13 = z3.d.Y(th13);
                            }
                            eVar.k(arrayList13);
                            return;
                        case 13:
                            ArrayList arrayList14 = new ArrayList();
                            try {
                                arrayList14.add(0, ((i) b0Var2).f2730d.f618m);
                            } catch (Throwable th14) {
                                arrayList14 = z3.d.Y(th14);
                            }
                            eVar.k(arrayList14);
                            return;
                        case 14:
                            ArrayList arrayList15 = new ArrayList();
                            try {
                                arrayList15.add(0, ((i) b0Var2).X());
                            } catch (Throwable th15) {
                                arrayList15 = z3.d.Y(th15);
                            }
                            eVar.k(arrayList15);
                            return;
                        default:
                            ArrayList arrayList16 = new ArrayList();
                            try {
                                arrayList16.add(0, ((i) b0Var2).Y());
                            } catch (Throwable th16) {
                                arrayList16 = z3.d.Y(th16);
                            }
                            eVar.k(arrayList16);
                            return;
                    }
                }
            });
        } else {
            wVar6.i(null);
        }
        q.w wVar7 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isCompassEnabled", concat), c0Var, null);
        if (b0Var != null) {
            wVar7.i(new j3.b() { // from class: s3.a0
                @Override // j3.b
                public final void m(Object obj, f.e eVar) {
                    z0.m mVar;
                    int i5 = r2;
                    boolean z5 = true;
                    b0 b0Var2 = b0Var;
                    switch (i5) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                mVar = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar);
                            } catch (Throwable th) {
                                arrayList = z3.d.Y(th);
                            }
                            try {
                                a1.o oVar = mVar.f4398a;
                                Parcel b6 = oVar.b(oVar.c(), 40);
                                int i6 = y0.p.f4252a;
                                if (b6.readInt() == 0) {
                                    z5 = false;
                                }
                                b6.recycle();
                                arrayList.add(0, Boolean.valueOf(z5));
                                eVar.k(arrayList);
                                return;
                            } catch (RemoteException e6) {
                                throw new RuntimeException(e6);
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                z0.m mVar2 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar2);
                                try {
                                    a1.o oVar2 = mVar2.f4398a;
                                    Parcel b7 = oVar2.b(oVar2.c(), 17);
                                    int i7 = y0.p.f4252a;
                                    if (b7.readInt() == 0) {
                                        z5 = false;
                                    }
                                    b7.recycle();
                                    arrayList2.add(0, Boolean.valueOf(z5));
                                } catch (RemoteException e7) {
                                    throw new RuntimeException(e7);
                                }
                            } catch (Throwable th2) {
                                arrayList2 = z3.d.Y(th2);
                            }
                            eVar.k(arrayList2);
                            return;
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, ((i) b0Var2).T((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = z3.d.Y(th3);
                            }
                            eVar.k(arrayList3);
                            return;
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, ((i) b0Var2).Q((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th4) {
                                arrayList4 = z3.d.Y(th4);
                            }
                            eVar.k(arrayList4);
                            return;
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, ((i) b0Var2).U());
                            } catch (Throwable th5) {
                                arrayList5 = z3.d.Y(th5);
                            }
                            eVar.k(arrayList5);
                            return;
                        case 5:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, ((i) b0Var2).P((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th6) {
                                arrayList6 = z3.d.Y(th6);
                            }
                            eVar.k(arrayList6);
                            return;
                        case 6:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                z0.m mVar3 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar3);
                                arrayList7.add(0, z3.d.f(mVar3.b()));
                            } catch (Throwable th7) {
                                arrayList7 = z3.d.Y(th7);
                            }
                            eVar.k(arrayList7);
                            return;
                        case 7:
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, ((i) b0Var2).H());
                            } catch (Throwable th8) {
                                arrayList8 = z3.d.Y(th8);
                            }
                            eVar.k(arrayList8);
                            return;
                        case 8:
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                arrayList9.add(0, ((i) b0Var2).K());
                            } catch (Throwable th9) {
                                arrayList9 = z3.d.Y(th9);
                            }
                            eVar.k(arrayList9);
                            return;
                        case m2.h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, ((i) b0Var2).I());
                            } catch (Throwable th10) {
                                arrayList10 = z3.d.Y(th10);
                            }
                            eVar.k(arrayList10);
                            return;
                        case m2.h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                            ArrayList arrayList11 = new ArrayList();
                            try {
                                arrayList11.add(0, ((i) b0Var2).J());
                            } catch (Throwable th11) {
                                arrayList11 = z3.d.Y(th11);
                            }
                            eVar.k(arrayList11);
                            return;
                        case 11:
                            ArrayList arrayList12 = new ArrayList();
                            try {
                                arrayList12.add(0, ((i) b0Var2).L());
                            } catch (Throwable th12) {
                                arrayList12 = z3.d.Y(th12);
                            }
                            eVar.k(arrayList12);
                            return;
                        case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                            ArrayList arrayList13 = new ArrayList();
                            try {
                                arrayList13.add(0, ((i) b0Var2).W());
                            } catch (Throwable th13) {
                                arrayList13 = z3.d.Y(th13);
                            }
                            eVar.k(arrayList13);
                            return;
                        case 13:
                            ArrayList arrayList14 = new ArrayList();
                            try {
                                arrayList14.add(0, ((i) b0Var2).f2730d.f618m);
                            } catch (Throwable th14) {
                                arrayList14 = z3.d.Y(th14);
                            }
                            eVar.k(arrayList14);
                            return;
                        case 14:
                            ArrayList arrayList15 = new ArrayList();
                            try {
                                arrayList15.add(0, ((i) b0Var2).X());
                            } catch (Throwable th15) {
                                arrayList15 = z3.d.Y(th15);
                            }
                            eVar.k(arrayList15);
                            return;
                        default:
                            ArrayList arrayList16 = new ArrayList();
                            try {
                                arrayList16.add(0, ((i) b0Var2).Y());
                            } catch (Throwable th16) {
                                arrayList16 = z3.d.Y(th16);
                            }
                            eVar.k(arrayList16);
                            return;
                    }
                }
            });
        } else {
            wVar7.i(null);
        }
        q.w wVar8 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isLiteModeEnabled", concat), c0Var, null);
        if (b0Var != null) {
            wVar8.i(new j3.b() { // from class: s3.a0
                @Override // j3.b
                public final void m(Object obj, f.e eVar) {
                    z0.m mVar;
                    int i5 = r2;
                    boolean z5 = true;
                    b0 b0Var2 = b0Var;
                    switch (i5) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                mVar = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar);
                            } catch (Throwable th) {
                                arrayList = z3.d.Y(th);
                            }
                            try {
                                a1.o oVar = mVar.f4398a;
                                Parcel b6 = oVar.b(oVar.c(), 40);
                                int i6 = y0.p.f4252a;
                                if (b6.readInt() == 0) {
                                    z5 = false;
                                }
                                b6.recycle();
                                arrayList.add(0, Boolean.valueOf(z5));
                                eVar.k(arrayList);
                                return;
                            } catch (RemoteException e6) {
                                throw new RuntimeException(e6);
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                z0.m mVar2 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar2);
                                try {
                                    a1.o oVar2 = mVar2.f4398a;
                                    Parcel b7 = oVar2.b(oVar2.c(), 17);
                                    int i7 = y0.p.f4252a;
                                    if (b7.readInt() == 0) {
                                        z5 = false;
                                    }
                                    b7.recycle();
                                    arrayList2.add(0, Boolean.valueOf(z5));
                                } catch (RemoteException e7) {
                                    throw new RuntimeException(e7);
                                }
                            } catch (Throwable th2) {
                                arrayList2 = z3.d.Y(th2);
                            }
                            eVar.k(arrayList2);
                            return;
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, ((i) b0Var2).T((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = z3.d.Y(th3);
                            }
                            eVar.k(arrayList3);
                            return;
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, ((i) b0Var2).Q((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th4) {
                                arrayList4 = z3.d.Y(th4);
                            }
                            eVar.k(arrayList4);
                            return;
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, ((i) b0Var2).U());
                            } catch (Throwable th5) {
                                arrayList5 = z3.d.Y(th5);
                            }
                            eVar.k(arrayList5);
                            return;
                        case 5:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, ((i) b0Var2).P((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th6) {
                                arrayList6 = z3.d.Y(th6);
                            }
                            eVar.k(arrayList6);
                            return;
                        case 6:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                z0.m mVar3 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar3);
                                arrayList7.add(0, z3.d.f(mVar3.b()));
                            } catch (Throwable th7) {
                                arrayList7 = z3.d.Y(th7);
                            }
                            eVar.k(arrayList7);
                            return;
                        case 7:
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, ((i) b0Var2).H());
                            } catch (Throwable th8) {
                                arrayList8 = z3.d.Y(th8);
                            }
                            eVar.k(arrayList8);
                            return;
                        case 8:
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                arrayList9.add(0, ((i) b0Var2).K());
                            } catch (Throwable th9) {
                                arrayList9 = z3.d.Y(th9);
                            }
                            eVar.k(arrayList9);
                            return;
                        case m2.h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, ((i) b0Var2).I());
                            } catch (Throwable th10) {
                                arrayList10 = z3.d.Y(th10);
                            }
                            eVar.k(arrayList10);
                            return;
                        case m2.h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                            ArrayList arrayList11 = new ArrayList();
                            try {
                                arrayList11.add(0, ((i) b0Var2).J());
                            } catch (Throwable th11) {
                                arrayList11 = z3.d.Y(th11);
                            }
                            eVar.k(arrayList11);
                            return;
                        case 11:
                            ArrayList arrayList12 = new ArrayList();
                            try {
                                arrayList12.add(0, ((i) b0Var2).L());
                            } catch (Throwable th12) {
                                arrayList12 = z3.d.Y(th12);
                            }
                            eVar.k(arrayList12);
                            return;
                        case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                            ArrayList arrayList13 = new ArrayList();
                            try {
                                arrayList13.add(0, ((i) b0Var2).W());
                            } catch (Throwable th13) {
                                arrayList13 = z3.d.Y(th13);
                            }
                            eVar.k(arrayList13);
                            return;
                        case 13:
                            ArrayList arrayList14 = new ArrayList();
                            try {
                                arrayList14.add(0, ((i) b0Var2).f2730d.f618m);
                            } catch (Throwable th14) {
                                arrayList14 = z3.d.Y(th14);
                            }
                            eVar.k(arrayList14);
                            return;
                        case 14:
                            ArrayList arrayList15 = new ArrayList();
                            try {
                                arrayList15.add(0, ((i) b0Var2).X());
                            } catch (Throwable th15) {
                                arrayList15 = z3.d.Y(th15);
                            }
                            eVar.k(arrayList15);
                            return;
                        default:
                            ArrayList arrayList16 = new ArrayList();
                            try {
                                arrayList16.add(0, ((i) b0Var2).Y());
                            } catch (Throwable th16) {
                                arrayList16 = z3.d.Y(th16);
                            }
                            eVar.k(arrayList16);
                            return;
                    }
                }
            });
        } else {
            wVar8.i(null);
        }
        q.w wVar9 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isMapToolbarEnabled", concat), c0Var, null);
        if (b0Var != null) {
            wVar9.i(new j3.b() { // from class: s3.a0
                @Override // j3.b
                public final void m(Object obj, f.e eVar) {
                    z0.m mVar;
                    int i5 = r2;
                    boolean z5 = true;
                    b0 b0Var2 = b0Var;
                    switch (i5) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                mVar = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar);
                            } catch (Throwable th) {
                                arrayList = z3.d.Y(th);
                            }
                            try {
                                a1.o oVar = mVar.f4398a;
                                Parcel b6 = oVar.b(oVar.c(), 40);
                                int i6 = y0.p.f4252a;
                                if (b6.readInt() == 0) {
                                    z5 = false;
                                }
                                b6.recycle();
                                arrayList.add(0, Boolean.valueOf(z5));
                                eVar.k(arrayList);
                                return;
                            } catch (RemoteException e6) {
                                throw new RuntimeException(e6);
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                z0.m mVar2 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar2);
                                try {
                                    a1.o oVar2 = mVar2.f4398a;
                                    Parcel b7 = oVar2.b(oVar2.c(), 17);
                                    int i7 = y0.p.f4252a;
                                    if (b7.readInt() == 0) {
                                        z5 = false;
                                    }
                                    b7.recycle();
                                    arrayList2.add(0, Boolean.valueOf(z5));
                                } catch (RemoteException e7) {
                                    throw new RuntimeException(e7);
                                }
                            } catch (Throwable th2) {
                                arrayList2 = z3.d.Y(th2);
                            }
                            eVar.k(arrayList2);
                            return;
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, ((i) b0Var2).T((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = z3.d.Y(th3);
                            }
                            eVar.k(arrayList3);
                            return;
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, ((i) b0Var2).Q((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th4) {
                                arrayList4 = z3.d.Y(th4);
                            }
                            eVar.k(arrayList4);
                            return;
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, ((i) b0Var2).U());
                            } catch (Throwable th5) {
                                arrayList5 = z3.d.Y(th5);
                            }
                            eVar.k(arrayList5);
                            return;
                        case 5:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, ((i) b0Var2).P((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th6) {
                                arrayList6 = z3.d.Y(th6);
                            }
                            eVar.k(arrayList6);
                            return;
                        case 6:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                z0.m mVar3 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar3);
                                arrayList7.add(0, z3.d.f(mVar3.b()));
                            } catch (Throwable th7) {
                                arrayList7 = z3.d.Y(th7);
                            }
                            eVar.k(arrayList7);
                            return;
                        case 7:
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, ((i) b0Var2).H());
                            } catch (Throwable th8) {
                                arrayList8 = z3.d.Y(th8);
                            }
                            eVar.k(arrayList8);
                            return;
                        case 8:
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                arrayList9.add(0, ((i) b0Var2).K());
                            } catch (Throwable th9) {
                                arrayList9 = z3.d.Y(th9);
                            }
                            eVar.k(arrayList9);
                            return;
                        case m2.h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, ((i) b0Var2).I());
                            } catch (Throwable th10) {
                                arrayList10 = z3.d.Y(th10);
                            }
                            eVar.k(arrayList10);
                            return;
                        case m2.h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                            ArrayList arrayList11 = new ArrayList();
                            try {
                                arrayList11.add(0, ((i) b0Var2).J());
                            } catch (Throwable th11) {
                                arrayList11 = z3.d.Y(th11);
                            }
                            eVar.k(arrayList11);
                            return;
                        case 11:
                            ArrayList arrayList12 = new ArrayList();
                            try {
                                arrayList12.add(0, ((i) b0Var2).L());
                            } catch (Throwable th12) {
                                arrayList12 = z3.d.Y(th12);
                            }
                            eVar.k(arrayList12);
                            return;
                        case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                            ArrayList arrayList13 = new ArrayList();
                            try {
                                arrayList13.add(0, ((i) b0Var2).W());
                            } catch (Throwable th13) {
                                arrayList13 = z3.d.Y(th13);
                            }
                            eVar.k(arrayList13);
                            return;
                        case 13:
                            ArrayList arrayList14 = new ArrayList();
                            try {
                                arrayList14.add(0, ((i) b0Var2).f2730d.f618m);
                            } catch (Throwable th14) {
                                arrayList14 = z3.d.Y(th14);
                            }
                            eVar.k(arrayList14);
                            return;
                        case 14:
                            ArrayList arrayList15 = new ArrayList();
                            try {
                                arrayList15.add(0, ((i) b0Var2).X());
                            } catch (Throwable th15) {
                                arrayList15 = z3.d.Y(th15);
                            }
                            eVar.k(arrayList15);
                            return;
                        default:
                            ArrayList arrayList16 = new ArrayList();
                            try {
                                arrayList16.add(0, ((i) b0Var2).Y());
                            } catch (Throwable th16) {
                                arrayList16 = z3.d.Y(th16);
                            }
                            eVar.k(arrayList16);
                            return;
                    }
                }
            });
        } else {
            wVar9.i(null);
        }
        q.w wVar10 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isMyLocationButtonEnabled", concat), c0Var, null);
        if (b0Var != null) {
            wVar10.i(new j3.b() { // from class: s3.a0
                @Override // j3.b
                public final void m(Object obj, f.e eVar) {
                    z0.m mVar;
                    int i5 = r2;
                    boolean z5 = true;
                    b0 b0Var2 = b0Var;
                    switch (i5) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                mVar = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar);
                            } catch (Throwable th) {
                                arrayList = z3.d.Y(th);
                            }
                            try {
                                a1.o oVar = mVar.f4398a;
                                Parcel b6 = oVar.b(oVar.c(), 40);
                                int i6 = y0.p.f4252a;
                                if (b6.readInt() == 0) {
                                    z5 = false;
                                }
                                b6.recycle();
                                arrayList.add(0, Boolean.valueOf(z5));
                                eVar.k(arrayList);
                                return;
                            } catch (RemoteException e6) {
                                throw new RuntimeException(e6);
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                z0.m mVar2 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar2);
                                try {
                                    a1.o oVar2 = mVar2.f4398a;
                                    Parcel b7 = oVar2.b(oVar2.c(), 17);
                                    int i7 = y0.p.f4252a;
                                    if (b7.readInt() == 0) {
                                        z5 = false;
                                    }
                                    b7.recycle();
                                    arrayList2.add(0, Boolean.valueOf(z5));
                                } catch (RemoteException e7) {
                                    throw new RuntimeException(e7);
                                }
                            } catch (Throwable th2) {
                                arrayList2 = z3.d.Y(th2);
                            }
                            eVar.k(arrayList2);
                            return;
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, ((i) b0Var2).T((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = z3.d.Y(th3);
                            }
                            eVar.k(arrayList3);
                            return;
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, ((i) b0Var2).Q((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th4) {
                                arrayList4 = z3.d.Y(th4);
                            }
                            eVar.k(arrayList4);
                            return;
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, ((i) b0Var2).U());
                            } catch (Throwable th5) {
                                arrayList5 = z3.d.Y(th5);
                            }
                            eVar.k(arrayList5);
                            return;
                        case 5:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, ((i) b0Var2).P((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th6) {
                                arrayList6 = z3.d.Y(th6);
                            }
                            eVar.k(arrayList6);
                            return;
                        case 6:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                z0.m mVar3 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar3);
                                arrayList7.add(0, z3.d.f(mVar3.b()));
                            } catch (Throwable th7) {
                                arrayList7 = z3.d.Y(th7);
                            }
                            eVar.k(arrayList7);
                            return;
                        case 7:
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, ((i) b0Var2).H());
                            } catch (Throwable th8) {
                                arrayList8 = z3.d.Y(th8);
                            }
                            eVar.k(arrayList8);
                            return;
                        case 8:
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                arrayList9.add(0, ((i) b0Var2).K());
                            } catch (Throwable th9) {
                                arrayList9 = z3.d.Y(th9);
                            }
                            eVar.k(arrayList9);
                            return;
                        case m2.h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, ((i) b0Var2).I());
                            } catch (Throwable th10) {
                                arrayList10 = z3.d.Y(th10);
                            }
                            eVar.k(arrayList10);
                            return;
                        case m2.h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                            ArrayList arrayList11 = new ArrayList();
                            try {
                                arrayList11.add(0, ((i) b0Var2).J());
                            } catch (Throwable th11) {
                                arrayList11 = z3.d.Y(th11);
                            }
                            eVar.k(arrayList11);
                            return;
                        case 11:
                            ArrayList arrayList12 = new ArrayList();
                            try {
                                arrayList12.add(0, ((i) b0Var2).L());
                            } catch (Throwable th12) {
                                arrayList12 = z3.d.Y(th12);
                            }
                            eVar.k(arrayList12);
                            return;
                        case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                            ArrayList arrayList13 = new ArrayList();
                            try {
                                arrayList13.add(0, ((i) b0Var2).W());
                            } catch (Throwable th13) {
                                arrayList13 = z3.d.Y(th13);
                            }
                            eVar.k(arrayList13);
                            return;
                        case 13:
                            ArrayList arrayList14 = new ArrayList();
                            try {
                                arrayList14.add(0, ((i) b0Var2).f2730d.f618m);
                            } catch (Throwable th14) {
                                arrayList14 = z3.d.Y(th14);
                            }
                            eVar.k(arrayList14);
                            return;
                        case 14:
                            ArrayList arrayList15 = new ArrayList();
                            try {
                                arrayList15.add(0, ((i) b0Var2).X());
                            } catch (Throwable th15) {
                                arrayList15 = z3.d.Y(th15);
                            }
                            eVar.k(arrayList15);
                            return;
                        default:
                            ArrayList arrayList16 = new ArrayList();
                            try {
                                arrayList16.add(0, ((i) b0Var2).Y());
                            } catch (Throwable th16) {
                                arrayList16 = z3.d.Y(th16);
                            }
                            eVar.k(arrayList16);
                            return;
                    }
                }
            });
        } else {
            wVar10.i(null);
        }
        q.w wVar11 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isTrafficEnabled", concat), c0Var, null);
        if (b0Var != null) {
            wVar11.i(new j3.b() { // from class: s3.a0
                @Override // j3.b
                public final void m(Object obj, f.e eVar) {
                    z0.m mVar;
                    int i5 = r2;
                    boolean z5 = true;
                    b0 b0Var2 = b0Var;
                    switch (i5) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                mVar = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar);
                            } catch (Throwable th) {
                                arrayList = z3.d.Y(th);
                            }
                            try {
                                a1.o oVar = mVar.f4398a;
                                Parcel b6 = oVar.b(oVar.c(), 40);
                                int i6 = y0.p.f4252a;
                                if (b6.readInt() == 0) {
                                    z5 = false;
                                }
                                b6.recycle();
                                arrayList.add(0, Boolean.valueOf(z5));
                                eVar.k(arrayList);
                                return;
                            } catch (RemoteException e6) {
                                throw new RuntimeException(e6);
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                z0.m mVar2 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar2);
                                try {
                                    a1.o oVar2 = mVar2.f4398a;
                                    Parcel b7 = oVar2.b(oVar2.c(), 17);
                                    int i7 = y0.p.f4252a;
                                    if (b7.readInt() == 0) {
                                        z5 = false;
                                    }
                                    b7.recycle();
                                    arrayList2.add(0, Boolean.valueOf(z5));
                                } catch (RemoteException e7) {
                                    throw new RuntimeException(e7);
                                }
                            } catch (Throwable th2) {
                                arrayList2 = z3.d.Y(th2);
                            }
                            eVar.k(arrayList2);
                            return;
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, ((i) b0Var2).T((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = z3.d.Y(th3);
                            }
                            eVar.k(arrayList3);
                            return;
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, ((i) b0Var2).Q((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th4) {
                                arrayList4 = z3.d.Y(th4);
                            }
                            eVar.k(arrayList4);
                            return;
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, ((i) b0Var2).U());
                            } catch (Throwable th5) {
                                arrayList5 = z3.d.Y(th5);
                            }
                            eVar.k(arrayList5);
                            return;
                        case 5:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, ((i) b0Var2).P((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th6) {
                                arrayList6 = z3.d.Y(th6);
                            }
                            eVar.k(arrayList6);
                            return;
                        case 6:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                z0.m mVar3 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar3);
                                arrayList7.add(0, z3.d.f(mVar3.b()));
                            } catch (Throwable th7) {
                                arrayList7 = z3.d.Y(th7);
                            }
                            eVar.k(arrayList7);
                            return;
                        case 7:
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, ((i) b0Var2).H());
                            } catch (Throwable th8) {
                                arrayList8 = z3.d.Y(th8);
                            }
                            eVar.k(arrayList8);
                            return;
                        case 8:
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                arrayList9.add(0, ((i) b0Var2).K());
                            } catch (Throwable th9) {
                                arrayList9 = z3.d.Y(th9);
                            }
                            eVar.k(arrayList9);
                            return;
                        case m2.h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, ((i) b0Var2).I());
                            } catch (Throwable th10) {
                                arrayList10 = z3.d.Y(th10);
                            }
                            eVar.k(arrayList10);
                            return;
                        case m2.h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                            ArrayList arrayList11 = new ArrayList();
                            try {
                                arrayList11.add(0, ((i) b0Var2).J());
                            } catch (Throwable th11) {
                                arrayList11 = z3.d.Y(th11);
                            }
                            eVar.k(arrayList11);
                            return;
                        case 11:
                            ArrayList arrayList12 = new ArrayList();
                            try {
                                arrayList12.add(0, ((i) b0Var2).L());
                            } catch (Throwable th12) {
                                arrayList12 = z3.d.Y(th12);
                            }
                            eVar.k(arrayList12);
                            return;
                        case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                            ArrayList arrayList13 = new ArrayList();
                            try {
                                arrayList13.add(0, ((i) b0Var2).W());
                            } catch (Throwable th13) {
                                arrayList13 = z3.d.Y(th13);
                            }
                            eVar.k(arrayList13);
                            return;
                        case 13:
                            ArrayList arrayList14 = new ArrayList();
                            try {
                                arrayList14.add(0, ((i) b0Var2).f2730d.f618m);
                            } catch (Throwable th14) {
                                arrayList14 = z3.d.Y(th14);
                            }
                            eVar.k(arrayList14);
                            return;
                        case 14:
                            ArrayList arrayList15 = new ArrayList();
                            try {
                                arrayList15.add(0, ((i) b0Var2).X());
                            } catch (Throwable th15) {
                                arrayList15 = z3.d.Y(th15);
                            }
                            eVar.k(arrayList15);
                            return;
                        default:
                            ArrayList arrayList16 = new ArrayList();
                            try {
                                arrayList16.add(0, ((i) b0Var2).Y());
                            } catch (Throwable th16) {
                                arrayList16 = z3.d.Y(th16);
                            }
                            eVar.k(arrayList16);
                            return;
                    }
                }
            });
        } else {
            wVar11.i(null);
        }
        q.w wVar12 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getTileOverlayInfo", concat), c0Var, null);
        if (b0Var != null) {
            wVar12.i(new j3.b() { // from class: s3.a0
                @Override // j3.b
                public final void m(Object obj, f.e eVar) {
                    z0.m mVar;
                    int i5 = r2;
                    boolean z5 = true;
                    b0 b0Var2 = b0Var;
                    switch (i5) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                mVar = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar);
                            } catch (Throwable th) {
                                arrayList = z3.d.Y(th);
                            }
                            try {
                                a1.o oVar = mVar.f4398a;
                                Parcel b6 = oVar.b(oVar.c(), 40);
                                int i6 = y0.p.f4252a;
                                if (b6.readInt() == 0) {
                                    z5 = false;
                                }
                                b6.recycle();
                                arrayList.add(0, Boolean.valueOf(z5));
                                eVar.k(arrayList);
                                return;
                            } catch (RemoteException e6) {
                                throw new RuntimeException(e6);
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                z0.m mVar2 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar2);
                                try {
                                    a1.o oVar2 = mVar2.f4398a;
                                    Parcel b7 = oVar2.b(oVar2.c(), 17);
                                    int i7 = y0.p.f4252a;
                                    if (b7.readInt() == 0) {
                                        z5 = false;
                                    }
                                    b7.recycle();
                                    arrayList2.add(0, Boolean.valueOf(z5));
                                } catch (RemoteException e7) {
                                    throw new RuntimeException(e7);
                                }
                            } catch (Throwable th2) {
                                arrayList2 = z3.d.Y(th2);
                            }
                            eVar.k(arrayList2);
                            return;
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, ((i) b0Var2).T((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = z3.d.Y(th3);
                            }
                            eVar.k(arrayList3);
                            return;
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, ((i) b0Var2).Q((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th4) {
                                arrayList4 = z3.d.Y(th4);
                            }
                            eVar.k(arrayList4);
                            return;
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, ((i) b0Var2).U());
                            } catch (Throwable th5) {
                                arrayList5 = z3.d.Y(th5);
                            }
                            eVar.k(arrayList5);
                            return;
                        case 5:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, ((i) b0Var2).P((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th6) {
                                arrayList6 = z3.d.Y(th6);
                            }
                            eVar.k(arrayList6);
                            return;
                        case 6:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                z0.m mVar3 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar3);
                                arrayList7.add(0, z3.d.f(mVar3.b()));
                            } catch (Throwable th7) {
                                arrayList7 = z3.d.Y(th7);
                            }
                            eVar.k(arrayList7);
                            return;
                        case 7:
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, ((i) b0Var2).H());
                            } catch (Throwable th8) {
                                arrayList8 = z3.d.Y(th8);
                            }
                            eVar.k(arrayList8);
                            return;
                        case 8:
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                arrayList9.add(0, ((i) b0Var2).K());
                            } catch (Throwable th9) {
                                arrayList9 = z3.d.Y(th9);
                            }
                            eVar.k(arrayList9);
                            return;
                        case m2.h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, ((i) b0Var2).I());
                            } catch (Throwable th10) {
                                arrayList10 = z3.d.Y(th10);
                            }
                            eVar.k(arrayList10);
                            return;
                        case m2.h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                            ArrayList arrayList11 = new ArrayList();
                            try {
                                arrayList11.add(0, ((i) b0Var2).J());
                            } catch (Throwable th11) {
                                arrayList11 = z3.d.Y(th11);
                            }
                            eVar.k(arrayList11);
                            return;
                        case 11:
                            ArrayList arrayList12 = new ArrayList();
                            try {
                                arrayList12.add(0, ((i) b0Var2).L());
                            } catch (Throwable th12) {
                                arrayList12 = z3.d.Y(th12);
                            }
                            eVar.k(arrayList12);
                            return;
                        case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                            ArrayList arrayList13 = new ArrayList();
                            try {
                                arrayList13.add(0, ((i) b0Var2).W());
                            } catch (Throwable th13) {
                                arrayList13 = z3.d.Y(th13);
                            }
                            eVar.k(arrayList13);
                            return;
                        case 13:
                            ArrayList arrayList14 = new ArrayList();
                            try {
                                arrayList14.add(0, ((i) b0Var2).f2730d.f618m);
                            } catch (Throwable th14) {
                                arrayList14 = z3.d.Y(th14);
                            }
                            eVar.k(arrayList14);
                            return;
                        case 14:
                            ArrayList arrayList15 = new ArrayList();
                            try {
                                arrayList15.add(0, ((i) b0Var2).X());
                            } catch (Throwable th15) {
                                arrayList15 = z3.d.Y(th15);
                            }
                            eVar.k(arrayList15);
                            return;
                        default:
                            ArrayList arrayList16 = new ArrayList();
                            try {
                                arrayList16.add(0, ((i) b0Var2).Y());
                            } catch (Throwable th16) {
                                arrayList16 = z3.d.Y(th16);
                            }
                            eVar.k(arrayList16);
                            return;
                    }
                }
            });
        } else {
            wVar12.i(null);
        }
        q.w wVar13 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getGroundOverlayInfo", concat), c0Var, null);
        if (b0Var != null) {
            wVar13.i(new j3.b() { // from class: s3.a0
                @Override // j3.b
                public final void m(Object obj, f.e eVar) {
                    z0.m mVar;
                    int i5 = r2;
                    boolean z5 = true;
                    b0 b0Var2 = b0Var;
                    switch (i5) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                mVar = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar);
                            } catch (Throwable th) {
                                arrayList = z3.d.Y(th);
                            }
                            try {
                                a1.o oVar = mVar.f4398a;
                                Parcel b6 = oVar.b(oVar.c(), 40);
                                int i6 = y0.p.f4252a;
                                if (b6.readInt() == 0) {
                                    z5 = false;
                                }
                                b6.recycle();
                                arrayList.add(0, Boolean.valueOf(z5));
                                eVar.k(arrayList);
                                return;
                            } catch (RemoteException e6) {
                                throw new RuntimeException(e6);
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                z0.m mVar2 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar2);
                                try {
                                    a1.o oVar2 = mVar2.f4398a;
                                    Parcel b7 = oVar2.b(oVar2.c(), 17);
                                    int i7 = y0.p.f4252a;
                                    if (b7.readInt() == 0) {
                                        z5 = false;
                                    }
                                    b7.recycle();
                                    arrayList2.add(0, Boolean.valueOf(z5));
                                } catch (RemoteException e7) {
                                    throw new RuntimeException(e7);
                                }
                            } catch (Throwable th2) {
                                arrayList2 = z3.d.Y(th2);
                            }
                            eVar.k(arrayList2);
                            return;
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, ((i) b0Var2).T((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = z3.d.Y(th3);
                            }
                            eVar.k(arrayList3);
                            return;
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, ((i) b0Var2).Q((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th4) {
                                arrayList4 = z3.d.Y(th4);
                            }
                            eVar.k(arrayList4);
                            return;
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, ((i) b0Var2).U());
                            } catch (Throwable th5) {
                                arrayList5 = z3.d.Y(th5);
                            }
                            eVar.k(arrayList5);
                            return;
                        case 5:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, ((i) b0Var2).P((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th6) {
                                arrayList6 = z3.d.Y(th6);
                            }
                            eVar.k(arrayList6);
                            return;
                        case 6:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                z0.m mVar3 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar3);
                                arrayList7.add(0, z3.d.f(mVar3.b()));
                            } catch (Throwable th7) {
                                arrayList7 = z3.d.Y(th7);
                            }
                            eVar.k(arrayList7);
                            return;
                        case 7:
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, ((i) b0Var2).H());
                            } catch (Throwable th8) {
                                arrayList8 = z3.d.Y(th8);
                            }
                            eVar.k(arrayList8);
                            return;
                        case 8:
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                arrayList9.add(0, ((i) b0Var2).K());
                            } catch (Throwable th9) {
                                arrayList9 = z3.d.Y(th9);
                            }
                            eVar.k(arrayList9);
                            return;
                        case m2.h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, ((i) b0Var2).I());
                            } catch (Throwable th10) {
                                arrayList10 = z3.d.Y(th10);
                            }
                            eVar.k(arrayList10);
                            return;
                        case m2.h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                            ArrayList arrayList11 = new ArrayList();
                            try {
                                arrayList11.add(0, ((i) b0Var2).J());
                            } catch (Throwable th11) {
                                arrayList11 = z3.d.Y(th11);
                            }
                            eVar.k(arrayList11);
                            return;
                        case 11:
                            ArrayList arrayList12 = new ArrayList();
                            try {
                                arrayList12.add(0, ((i) b0Var2).L());
                            } catch (Throwable th12) {
                                arrayList12 = z3.d.Y(th12);
                            }
                            eVar.k(arrayList12);
                            return;
                        case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                            ArrayList arrayList13 = new ArrayList();
                            try {
                                arrayList13.add(0, ((i) b0Var2).W());
                            } catch (Throwable th13) {
                                arrayList13 = z3.d.Y(th13);
                            }
                            eVar.k(arrayList13);
                            return;
                        case 13:
                            ArrayList arrayList14 = new ArrayList();
                            try {
                                arrayList14.add(0, ((i) b0Var2).f2730d.f618m);
                            } catch (Throwable th14) {
                                arrayList14 = z3.d.Y(th14);
                            }
                            eVar.k(arrayList14);
                            return;
                        case 14:
                            ArrayList arrayList15 = new ArrayList();
                            try {
                                arrayList15.add(0, ((i) b0Var2).X());
                            } catch (Throwable th15) {
                                arrayList15 = z3.d.Y(th15);
                            }
                            eVar.k(arrayList15);
                            return;
                        default:
                            ArrayList arrayList16 = new ArrayList();
                            try {
                                arrayList16.add(0, ((i) b0Var2).Y());
                            } catch (Throwable th16) {
                                arrayList16 = z3.d.Y(th16);
                            }
                            eVar.k(arrayList16);
                            return;
                    }
                }
            });
        } else {
            wVar13.i(null);
        }
        q.w wVar14 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getZoomRange", concat), c0Var, null);
        if (b0Var != null) {
            wVar14.i(new j3.b() { // from class: s3.a0
                @Override // j3.b
                public final void m(Object obj, f.e eVar) {
                    z0.m mVar;
                    int i5 = r2;
                    boolean z5 = true;
                    b0 b0Var2 = b0Var;
                    switch (i5) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                mVar = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar);
                            } catch (Throwable th) {
                                arrayList = z3.d.Y(th);
                            }
                            try {
                                a1.o oVar = mVar.f4398a;
                                Parcel b6 = oVar.b(oVar.c(), 40);
                                int i6 = y0.p.f4252a;
                                if (b6.readInt() == 0) {
                                    z5 = false;
                                }
                                b6.recycle();
                                arrayList.add(0, Boolean.valueOf(z5));
                                eVar.k(arrayList);
                                return;
                            } catch (RemoteException e6) {
                                throw new RuntimeException(e6);
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                z0.m mVar2 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar2);
                                try {
                                    a1.o oVar2 = mVar2.f4398a;
                                    Parcel b7 = oVar2.b(oVar2.c(), 17);
                                    int i7 = y0.p.f4252a;
                                    if (b7.readInt() == 0) {
                                        z5 = false;
                                    }
                                    b7.recycle();
                                    arrayList2.add(0, Boolean.valueOf(z5));
                                } catch (RemoteException e7) {
                                    throw new RuntimeException(e7);
                                }
                            } catch (Throwable th2) {
                                arrayList2 = z3.d.Y(th2);
                            }
                            eVar.k(arrayList2);
                            return;
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, ((i) b0Var2).T((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = z3.d.Y(th3);
                            }
                            eVar.k(arrayList3);
                            return;
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, ((i) b0Var2).Q((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th4) {
                                arrayList4 = z3.d.Y(th4);
                            }
                            eVar.k(arrayList4);
                            return;
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, ((i) b0Var2).U());
                            } catch (Throwable th5) {
                                arrayList5 = z3.d.Y(th5);
                            }
                            eVar.k(arrayList5);
                            return;
                        case 5:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, ((i) b0Var2).P((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th6) {
                                arrayList6 = z3.d.Y(th6);
                            }
                            eVar.k(arrayList6);
                            return;
                        case 6:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                z0.m mVar3 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar3);
                                arrayList7.add(0, z3.d.f(mVar3.b()));
                            } catch (Throwable th7) {
                                arrayList7 = z3.d.Y(th7);
                            }
                            eVar.k(arrayList7);
                            return;
                        case 7:
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, ((i) b0Var2).H());
                            } catch (Throwable th8) {
                                arrayList8 = z3.d.Y(th8);
                            }
                            eVar.k(arrayList8);
                            return;
                        case 8:
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                arrayList9.add(0, ((i) b0Var2).K());
                            } catch (Throwable th9) {
                                arrayList9 = z3.d.Y(th9);
                            }
                            eVar.k(arrayList9);
                            return;
                        case m2.h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, ((i) b0Var2).I());
                            } catch (Throwable th10) {
                                arrayList10 = z3.d.Y(th10);
                            }
                            eVar.k(arrayList10);
                            return;
                        case m2.h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                            ArrayList arrayList11 = new ArrayList();
                            try {
                                arrayList11.add(0, ((i) b0Var2).J());
                            } catch (Throwable th11) {
                                arrayList11 = z3.d.Y(th11);
                            }
                            eVar.k(arrayList11);
                            return;
                        case 11:
                            ArrayList arrayList12 = new ArrayList();
                            try {
                                arrayList12.add(0, ((i) b0Var2).L());
                            } catch (Throwable th12) {
                                arrayList12 = z3.d.Y(th12);
                            }
                            eVar.k(arrayList12);
                            return;
                        case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                            ArrayList arrayList13 = new ArrayList();
                            try {
                                arrayList13.add(0, ((i) b0Var2).W());
                            } catch (Throwable th13) {
                                arrayList13 = z3.d.Y(th13);
                            }
                            eVar.k(arrayList13);
                            return;
                        case 13:
                            ArrayList arrayList14 = new ArrayList();
                            try {
                                arrayList14.add(0, ((i) b0Var2).f2730d.f618m);
                            } catch (Throwable th14) {
                                arrayList14 = z3.d.Y(th14);
                            }
                            eVar.k(arrayList14);
                            return;
                        case 14:
                            ArrayList arrayList15 = new ArrayList();
                            try {
                                arrayList15.add(0, ((i) b0Var2).X());
                            } catch (Throwable th15) {
                                arrayList15 = z3.d.Y(th15);
                            }
                            eVar.k(arrayList15);
                            return;
                        default:
                            ArrayList arrayList16 = new ArrayList();
                            try {
                                arrayList16.add(0, ((i) b0Var2).Y());
                            } catch (Throwable th16) {
                                arrayList16 = z3.d.Y(th16);
                            }
                            eVar.k(arrayList16);
                            return;
                    }
                }
            });
        } else {
            wVar14.i(null);
        }
        q.w wVar15 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getClusters", concat), c0Var, null);
        if (b0Var != null) {
            wVar15.i(new j3.b() { // from class: s3.a0
                @Override // j3.b
                public final void m(Object obj, f.e eVar) {
                    z0.m mVar;
                    int i5 = r2;
                    boolean z5 = true;
                    b0 b0Var2 = b0Var;
                    switch (i5) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                mVar = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar);
                            } catch (Throwable th) {
                                arrayList = z3.d.Y(th);
                            }
                            try {
                                a1.o oVar = mVar.f4398a;
                                Parcel b6 = oVar.b(oVar.c(), 40);
                                int i6 = y0.p.f4252a;
                                if (b6.readInt() == 0) {
                                    z5 = false;
                                }
                                b6.recycle();
                                arrayList.add(0, Boolean.valueOf(z5));
                                eVar.k(arrayList);
                                return;
                            } catch (RemoteException e6) {
                                throw new RuntimeException(e6);
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                z0.m mVar2 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar2);
                                try {
                                    a1.o oVar2 = mVar2.f4398a;
                                    Parcel b7 = oVar2.b(oVar2.c(), 17);
                                    int i7 = y0.p.f4252a;
                                    if (b7.readInt() == 0) {
                                        z5 = false;
                                    }
                                    b7.recycle();
                                    arrayList2.add(0, Boolean.valueOf(z5));
                                } catch (RemoteException e7) {
                                    throw new RuntimeException(e7);
                                }
                            } catch (Throwable th2) {
                                arrayList2 = z3.d.Y(th2);
                            }
                            eVar.k(arrayList2);
                            return;
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, ((i) b0Var2).T((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = z3.d.Y(th3);
                            }
                            eVar.k(arrayList3);
                            return;
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, ((i) b0Var2).Q((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th4) {
                                arrayList4 = z3.d.Y(th4);
                            }
                            eVar.k(arrayList4);
                            return;
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, ((i) b0Var2).U());
                            } catch (Throwable th5) {
                                arrayList5 = z3.d.Y(th5);
                            }
                            eVar.k(arrayList5);
                            return;
                        case 5:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, ((i) b0Var2).P((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th6) {
                                arrayList6 = z3.d.Y(th6);
                            }
                            eVar.k(arrayList6);
                            return;
                        case 6:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                z0.m mVar3 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar3);
                                arrayList7.add(0, z3.d.f(mVar3.b()));
                            } catch (Throwable th7) {
                                arrayList7 = z3.d.Y(th7);
                            }
                            eVar.k(arrayList7);
                            return;
                        case 7:
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, ((i) b0Var2).H());
                            } catch (Throwable th8) {
                                arrayList8 = z3.d.Y(th8);
                            }
                            eVar.k(arrayList8);
                            return;
                        case 8:
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                arrayList9.add(0, ((i) b0Var2).K());
                            } catch (Throwable th9) {
                                arrayList9 = z3.d.Y(th9);
                            }
                            eVar.k(arrayList9);
                            return;
                        case m2.h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, ((i) b0Var2).I());
                            } catch (Throwable th10) {
                                arrayList10 = z3.d.Y(th10);
                            }
                            eVar.k(arrayList10);
                            return;
                        case m2.h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                            ArrayList arrayList11 = new ArrayList();
                            try {
                                arrayList11.add(0, ((i) b0Var2).J());
                            } catch (Throwable th11) {
                                arrayList11 = z3.d.Y(th11);
                            }
                            eVar.k(arrayList11);
                            return;
                        case 11:
                            ArrayList arrayList12 = new ArrayList();
                            try {
                                arrayList12.add(0, ((i) b0Var2).L());
                            } catch (Throwable th12) {
                                arrayList12 = z3.d.Y(th12);
                            }
                            eVar.k(arrayList12);
                            return;
                        case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                            ArrayList arrayList13 = new ArrayList();
                            try {
                                arrayList13.add(0, ((i) b0Var2).W());
                            } catch (Throwable th13) {
                                arrayList13 = z3.d.Y(th13);
                            }
                            eVar.k(arrayList13);
                            return;
                        case 13:
                            ArrayList arrayList14 = new ArrayList();
                            try {
                                arrayList14.add(0, ((i) b0Var2).f2730d.f618m);
                            } catch (Throwable th14) {
                                arrayList14 = z3.d.Y(th14);
                            }
                            eVar.k(arrayList14);
                            return;
                        case 14:
                            ArrayList arrayList15 = new ArrayList();
                            try {
                                arrayList15.add(0, ((i) b0Var2).X());
                            } catch (Throwable th15) {
                                arrayList15 = z3.d.Y(th15);
                            }
                            eVar.k(arrayList15);
                            return;
                        default:
                            ArrayList arrayList16 = new ArrayList();
                            try {
                                arrayList16.add(0, ((i) b0Var2).Y());
                            } catch (Throwable th16) {
                                arrayList16 = z3.d.Y(th16);
                            }
                            eVar.k(arrayList16);
                            return;
                    }
                }
            });
        } else {
            wVar15.i(null);
        }
        q.w wVar16 = new q.w(fVar, a2.l.m("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getCameraPosition", concat), c0Var, null);
        if (b0Var != null) {
            wVar16.i(new j3.b() { // from class: s3.a0
                @Override // j3.b
                public final void m(Object obj, f.e eVar) {
                    z0.m mVar;
                    int i5 = r2;
                    boolean z5 = true;
                    b0 b0Var2 = b0Var;
                    switch (i5) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                mVar = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar);
                            } catch (Throwable th) {
                                arrayList = z3.d.Y(th);
                            }
                            try {
                                a1.o oVar = mVar.f4398a;
                                Parcel b6 = oVar.b(oVar.c(), 40);
                                int i6 = y0.p.f4252a;
                                if (b6.readInt() == 0) {
                                    z5 = false;
                                }
                                b6.recycle();
                                arrayList.add(0, Boolean.valueOf(z5));
                                eVar.k(arrayList);
                                return;
                            } catch (RemoteException e6) {
                                throw new RuntimeException(e6);
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                z0.m mVar2 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar2);
                                try {
                                    a1.o oVar2 = mVar2.f4398a;
                                    Parcel b7 = oVar2.b(oVar2.c(), 17);
                                    int i7 = y0.p.f4252a;
                                    if (b7.readInt() == 0) {
                                        z5 = false;
                                    }
                                    b7.recycle();
                                    arrayList2.add(0, Boolean.valueOf(z5));
                                } catch (RemoteException e7) {
                                    throw new RuntimeException(e7);
                                }
                            } catch (Throwable th2) {
                                arrayList2 = z3.d.Y(th2);
                            }
                            eVar.k(arrayList2);
                            return;
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, ((i) b0Var2).T((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = z3.d.Y(th3);
                            }
                            eVar.k(arrayList3);
                            return;
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, ((i) b0Var2).Q((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th4) {
                                arrayList4 = z3.d.Y(th4);
                            }
                            eVar.k(arrayList4);
                            return;
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, ((i) b0Var2).U());
                            } catch (Throwable th5) {
                                arrayList5 = z3.d.Y(th5);
                            }
                            eVar.k(arrayList5);
                            return;
                        case 5:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, ((i) b0Var2).P((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th6) {
                                arrayList6 = z3.d.Y(th6);
                            }
                            eVar.k(arrayList6);
                            return;
                        case 6:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                z0.m mVar3 = ((i) b0Var2).f2732f;
                                Objects.requireNonNull(mVar3);
                                arrayList7.add(0, z3.d.f(mVar3.b()));
                            } catch (Throwable th7) {
                                arrayList7 = z3.d.Y(th7);
                            }
                            eVar.k(arrayList7);
                            return;
                        case 7:
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, ((i) b0Var2).H());
                            } catch (Throwable th8) {
                                arrayList8 = z3.d.Y(th8);
                            }
                            eVar.k(arrayList8);
                            return;
                        case 8:
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                arrayList9.add(0, ((i) b0Var2).K());
                            } catch (Throwable th9) {
                                arrayList9 = z3.d.Y(th9);
                            }
                            eVar.k(arrayList9);
                            return;
                        case m2.h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, ((i) b0Var2).I());
                            } catch (Throwable th10) {
                                arrayList10 = z3.d.Y(th10);
                            }
                            eVar.k(arrayList10);
                            return;
                        case m2.h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                            ArrayList arrayList11 = new ArrayList();
                            try {
                                arrayList11.add(0, ((i) b0Var2).J());
                            } catch (Throwable th11) {
                                arrayList11 = z3.d.Y(th11);
                            }
                            eVar.k(arrayList11);
                            return;
                        case 11:
                            ArrayList arrayList12 = new ArrayList();
                            try {
                                arrayList12.add(0, ((i) b0Var2).L());
                            } catch (Throwable th12) {
                                arrayList12 = z3.d.Y(th12);
                            }
                            eVar.k(arrayList12);
                            return;
                        case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                            ArrayList arrayList13 = new ArrayList();
                            try {
                                arrayList13.add(0, ((i) b0Var2).W());
                            } catch (Throwable th13) {
                                arrayList13 = z3.d.Y(th13);
                            }
                            eVar.k(arrayList13);
                            return;
                        case 13:
                            ArrayList arrayList14 = new ArrayList();
                            try {
                                arrayList14.add(0, ((i) b0Var2).f2730d.f618m);
                            } catch (Throwable th14) {
                                arrayList14 = z3.d.Y(th14);
                            }
                            eVar.k(arrayList14);
                            return;
                        case 14:
                            ArrayList arrayList15 = new ArrayList();
                            try {
                                arrayList15.add(0, ((i) b0Var2).X());
                            } catch (Throwable th15) {
                                arrayList15 = z3.d.Y(th15);
                            }
                            eVar.k(arrayList15);
                            return;
                        default:
                            ArrayList arrayList16 = new ArrayList();
                            try {
                                arrayList16.add(0, ((i) b0Var2).Y());
                            } catch (Throwable th16) {
                                arrayList16 = z3.d.Y(th16);
                            }
                            eVar.k(arrayList16);
                            return;
                    }
                }
            });
        } else {
            wVar16.i(null);
        }
    }

    public static void l(j3.f fVar, final t3.g gVar) {
        t3.c cVar = t3.c.f2939d;
        q.w wVar = new q.w(fVar, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.canLaunchUrl", cVar, null);
        if (gVar != null) {
            wVar.i(new j3.b() { // from class: t3.d
                @Override // j3.b
                public final void m(Object obj, f.e eVar) {
                    g gVar2;
                    Boolean bool;
                    int i5 = r2;
                    e eVar2 = gVar;
                    switch (i5) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, ((g) eVar2).a((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th) {
                                arrayList = h4.i.D(th);
                            }
                            eVar.k(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            String str = (String) arrayList3.get(0);
                            Map map = (Map) arrayList3.get(1);
                            try {
                                gVar2 = (g) eVar2;
                            } catch (Throwable th2) {
                                arrayList2 = h4.i.D(th2);
                            }
                            if (gVar2.c != null) {
                                try {
                                    gVar2.c.startActivity(new Intent("android.intent.action.VIEW").setData(Uri.parse(str)).putExtra("com.android.browser.headers", g.b(map)));
                                    bool = Boolean.TRUE;
                                } catch (ActivityNotFoundException unused) {
                                    bool = Boolean.FALSE;
                                }
                                arrayList2.add(0, bool);
                                eVar.k(arrayList2);
                                return;
                            }
                            throw new b();
                        case 2:
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, ((g) eVar2).c((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (f) arrayList5.get(2), (a) arrayList5.get(3)));
                            } catch (Throwable th3) {
                                arrayList4 = h4.i.D(th3);
                            }
                            eVar.k(arrayList4);
                            return;
                        case 3:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, ((g) eVar2).d());
                            } catch (Throwable th4) {
                                arrayList6 = h4.i.D(th4);
                            }
                            eVar.k(arrayList6);
                            return;
                        default:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                g gVar3 = (g) eVar2;
                                gVar3.getClass();
                                gVar3.f2944a.sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                            } catch (Throwable th5) {
                                arrayList7 = h4.i.D(th5);
                            }
                            eVar.k(arrayList7);
                            return;
                    }
                }
            });
        } else {
            wVar.i(null);
        }
        q.w wVar2 = new q.w(fVar, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.launchUrl", cVar, null);
        if (gVar != null) {
            wVar2.i(new j3.b() { // from class: t3.d
                @Override // j3.b
                public final void m(Object obj, f.e eVar) {
                    g gVar2;
                    Boolean bool;
                    int i5 = r2;
                    e eVar2 = gVar;
                    switch (i5) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, ((g) eVar2).a((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th) {
                                arrayList = h4.i.D(th);
                            }
                            eVar.k(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            String str = (String) arrayList3.get(0);
                            Map map = (Map) arrayList3.get(1);
                            try {
                                gVar2 = (g) eVar2;
                            } catch (Throwable th2) {
                                arrayList2 = h4.i.D(th2);
                            }
                            if (gVar2.c != null) {
                                try {
                                    gVar2.c.startActivity(new Intent("android.intent.action.VIEW").setData(Uri.parse(str)).putExtra("com.android.browser.headers", g.b(map)));
                                    bool = Boolean.TRUE;
                                } catch (ActivityNotFoundException unused) {
                                    bool = Boolean.FALSE;
                                }
                                arrayList2.add(0, bool);
                                eVar.k(arrayList2);
                                return;
                            }
                            throw new b();
                        case 2:
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, ((g) eVar2).c((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (f) arrayList5.get(2), (a) arrayList5.get(3)));
                            } catch (Throwable th3) {
                                arrayList4 = h4.i.D(th3);
                            }
                            eVar.k(arrayList4);
                            return;
                        case 3:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, ((g) eVar2).d());
                            } catch (Throwable th4) {
                                arrayList6 = h4.i.D(th4);
                            }
                            eVar.k(arrayList6);
                            return;
                        default:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                g gVar3 = (g) eVar2;
                                gVar3.getClass();
                                gVar3.f2944a.sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                            } catch (Throwable th5) {
                                arrayList7 = h4.i.D(th5);
                            }
                            eVar.k(arrayList7);
                            return;
                    }
                }
            });
        } else {
            wVar2.i(null);
        }
        q.w wVar3 = new q.w(fVar, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.openUrlInApp", cVar, null);
        if (gVar != null) {
            wVar3.i(new j3.b() { // from class: t3.d
                @Override // j3.b
                public final void m(Object obj, f.e eVar) {
                    g gVar2;
                    Boolean bool;
                    int i5 = r2;
                    e eVar2 = gVar;
                    switch (i5) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, ((g) eVar2).a((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th) {
                                arrayList = h4.i.D(th);
                            }
                            eVar.k(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            String str = (String) arrayList3.get(0);
                            Map map = (Map) arrayList3.get(1);
                            try {
                                gVar2 = (g) eVar2;
                            } catch (Throwable th2) {
                                arrayList2 = h4.i.D(th2);
                            }
                            if (gVar2.c != null) {
                                try {
                                    gVar2.c.startActivity(new Intent("android.intent.action.VIEW").setData(Uri.parse(str)).putExtra("com.android.browser.headers", g.b(map)));
                                    bool = Boolean.TRUE;
                                } catch (ActivityNotFoundException unused) {
                                    bool = Boolean.FALSE;
                                }
                                arrayList2.add(0, bool);
                                eVar.k(arrayList2);
                                return;
                            }
                            throw new b();
                        case 2:
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, ((g) eVar2).c((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (f) arrayList5.get(2), (a) arrayList5.get(3)));
                            } catch (Throwable th3) {
                                arrayList4 = h4.i.D(th3);
                            }
                            eVar.k(arrayList4);
                            return;
                        case 3:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, ((g) eVar2).d());
                            } catch (Throwable th4) {
                                arrayList6 = h4.i.D(th4);
                            }
                            eVar.k(arrayList6);
                            return;
                        default:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                g gVar3 = (g) eVar2;
                                gVar3.getClass();
                                gVar3.f2944a.sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                            } catch (Throwable th5) {
                                arrayList7 = h4.i.D(th5);
                            }
                            eVar.k(arrayList7);
                            return;
                    }
                }
            });
        } else {
            wVar3.i(null);
        }
        q.w wVar4 = new q.w(fVar, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.supportsCustomTabs", cVar, null);
        if (gVar != null) {
            wVar4.i(new j3.b() { // from class: t3.d
                @Override // j3.b
                public final void m(Object obj, f.e eVar) {
                    g gVar2;
                    Boolean bool;
                    int i5 = r2;
                    e eVar2 = gVar;
                    switch (i5) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, ((g) eVar2).a((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th) {
                                arrayList = h4.i.D(th);
                            }
                            eVar.k(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            String str = (String) arrayList3.get(0);
                            Map map = (Map) arrayList3.get(1);
                            try {
                                gVar2 = (g) eVar2;
                            } catch (Throwable th2) {
                                arrayList2 = h4.i.D(th2);
                            }
                            if (gVar2.c != null) {
                                try {
                                    gVar2.c.startActivity(new Intent("android.intent.action.VIEW").setData(Uri.parse(str)).putExtra("com.android.browser.headers", g.b(map)));
                                    bool = Boolean.TRUE;
                                } catch (ActivityNotFoundException unused) {
                                    bool = Boolean.FALSE;
                                }
                                arrayList2.add(0, bool);
                                eVar.k(arrayList2);
                                return;
                            }
                            throw new b();
                        case 2:
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, ((g) eVar2).c((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (f) arrayList5.get(2), (a) arrayList5.get(3)));
                            } catch (Throwable th3) {
                                arrayList4 = h4.i.D(th3);
                            }
                            eVar.k(arrayList4);
                            return;
                        case 3:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, ((g) eVar2).d());
                            } catch (Throwable th4) {
                                arrayList6 = h4.i.D(th4);
                            }
                            eVar.k(arrayList6);
                            return;
                        default:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                g gVar3 = (g) eVar2;
                                gVar3.getClass();
                                gVar3.f2944a.sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                            } catch (Throwable th5) {
                                arrayList7 = h4.i.D(th5);
                            }
                            eVar.k(arrayList7);
                            return;
                    }
                }
            });
        } else {
            wVar4.i(null);
        }
        q.w wVar5 = new q.w(fVar, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.closeWebView", cVar, null);
        if (gVar != null) {
            wVar5.i(new j3.b() { // from class: t3.d
                @Override // j3.b
                public final void m(Object obj, f.e eVar) {
                    g gVar2;
                    Boolean bool;
                    int i5 = r2;
                    e eVar2 = gVar;
                    switch (i5) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, ((g) eVar2).a((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th) {
                                arrayList = h4.i.D(th);
                            }
                            eVar.k(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            String str = (String) arrayList3.get(0);
                            Map map = (Map) arrayList3.get(1);
                            try {
                                gVar2 = (g) eVar2;
                            } catch (Throwable th2) {
                                arrayList2 = h4.i.D(th2);
                            }
                            if (gVar2.c != null) {
                                try {
                                    gVar2.c.startActivity(new Intent("android.intent.action.VIEW").setData(Uri.parse(str)).putExtra("com.android.browser.headers", g.b(map)));
                                    bool = Boolean.TRUE;
                                } catch (ActivityNotFoundException unused) {
                                    bool = Boolean.FALSE;
                                }
                                arrayList2.add(0, bool);
                                eVar.k(arrayList2);
                                return;
                            }
                            throw new b();
                        case 2:
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, ((g) eVar2).c((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (f) arrayList5.get(2), (a) arrayList5.get(3)));
                            } catch (Throwable th3) {
                                arrayList4 = h4.i.D(th3);
                            }
                            eVar.k(arrayList4);
                            return;
                        case 3:
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, ((g) eVar2).d());
                            } catch (Throwable th4) {
                                arrayList6 = h4.i.D(th4);
                            }
                            eVar.k(arrayList6);
                            return;
                        default:
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                g gVar3 = (g) eVar2;
                                gVar3.getClass();
                                gVar3.f2944a.sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                            } catch (Throwable th5) {
                                arrayList7 = h4.i.D(th5);
                            }
                            eVar.k(arrayList7);
                            return;
                    }
                }
            });
        } else {
            wVar5.i(null);
        }
    }

    public static /* synthetic */ String m(int i5) {
        return i5 != 1 ? i5 != 2 ? i5 != 3 ? "null" : "PREVIOUS" : "ESTIMATE" : "NONE";
    }

    public static /* synthetic */ String n(int i5) {
        return i5 != 1 ? i5 != 2 ? i5 != 3 ? "null" : "CACHE" : "SERVER" : "SERVER_AND_CACHE";
    }

    public static /* synthetic */ String o(int i5) {
        return i5 != 1 ? i5 != 2 ? i5 != 3 ? "null" : "REMOVED" : "MODIFIED" : "ADDED";
    }

    public static /* synthetic */ String p(int i5) {
        return i5 != 1 ? i5 != 2 ? i5 != 3 ? "null" : "SUCCESS" : "RUNNING" : "ERROR";
    }

    public static /* synthetic */ String q(int i5) {
        switch (i5) {
            case 1:
                return "HEADER";
            case 2:
                return "HEADER_EXTRA_LEN";
            case 3:
                return "HEADER_EXTRA";
            case 4:
                return "HEADER_NAME";
            case 5:
                return "HEADER_COMMENT";
            case 6:
                return "HEADER_CRC";
            case 7:
                return "INITIALIZE_INFLATER";
            case 8:
                return "INFLATING";
            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                return "INFLATER_NEEDS_INPUT";
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                return "TRAILER";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String r(int i5) {
        return i5 != 1 ? i5 != 2 ? "null" : "BODY" : "HEADER";
    }

    public static /* synthetic */ String s(int i5) {
        return i5 != 1 ? i5 != 2 ? "null" : "PLAINTEXT" : "TLS";
    }

    public static /* synthetic */ String t(int i5) {
        return i5 != 1 ? i5 != 2 ? "null" : "OUTBOUND" : "INBOUND";
    }

    public static /* synthetic */ String u(int i5) {
        return i5 != 1 ? i5 != 2 ? "null" : "LATEST" : "LEGACY";
    }

    public static /* synthetic */ String v(int i5) {
        return i5 != 1 ? i5 != 2 ? i5 != 3 ? "null" : "DROP_LATEST" : "DROP_OLDEST" : "SUSPEND";
    }
}
