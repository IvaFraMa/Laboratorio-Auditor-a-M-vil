package io.flutter.plugin.platform;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Looper;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import androidx.lifecycle.l0;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.CameraPosition;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.PriorityQueue;
import s3.k0;
import s3.k1;
import s3.m1;
import s3.n1;
/* loaded from: classes.dex */
public final class o implements k {

    /* renamed from: w  reason: collision with root package name */
    public static final Class[] f1669w = {SurfaceView.class};

    /* renamed from: b  reason: collision with root package name */
    public a3.b f1671b;
    public Context c;

    /* renamed from: d  reason: collision with root package name */
    public a3.w f1672d;

    /* renamed from: e  reason: collision with root package name */
    public io.flutter.view.r f1673e;

    /* renamed from: f  reason: collision with root package name */
    public io.flutter.plugin.editing.j f1674f;

    /* renamed from: g  reason: collision with root package name */
    public l0 f1675g;

    /* renamed from: t  reason: collision with root package name */
    public final a3.z f1687t;

    /* renamed from: o  reason: collision with root package name */
    public int f1683o = 0;
    public boolean p = false;

    /* renamed from: q  reason: collision with root package name */
    public boolean f1684q = true;

    /* renamed from: u  reason: collision with root package name */
    public boolean f1688u = false;

    /* renamed from: v  reason: collision with root package name */
    public final l0.j f1689v = new l0.j(24, this);

    /* renamed from: a  reason: collision with root package name */
    public final b3.i f1670a = new b3.i(2);

    /* renamed from: i  reason: collision with root package name */
    public final HashMap f1677i = new HashMap();

    /* renamed from: h  reason: collision with root package name */
    public final a f1676h = new Object();

    /* renamed from: j  reason: collision with root package name */
    public final HashMap f1678j = new HashMap();

    /* renamed from: m  reason: collision with root package name */
    public final SparseArray f1681m = new SparseArray();

    /* renamed from: r  reason: collision with root package name */
    public final HashSet f1685r = new HashSet();

    /* renamed from: s  reason: collision with root package name */
    public final HashSet f1686s = new HashSet();

    /* renamed from: n  reason: collision with root package name */
    public final SparseArray f1682n = new SparseArray();

    /* renamed from: k  reason: collision with root package name */
    public final SparseArray f1679k = new SparseArray();

    /* renamed from: l  reason: collision with root package name */
    public final SparseArray f1680l = new SparseArray();

    /* JADX WARN: Type inference failed for: r0v4, types: [io.flutter.plugin.platform.a, java.lang.Object] */
    public o() {
        if (a3.z.c == null) {
            a3.z.c = new a3.z();
        }
        this.f1687t = a3.z.c;
    }

    public static void a(o oVar, i3.g gVar) {
        oVar.getClass();
        int i5 = gVar.f1484g;
        if (i5 != 0 && i5 != 1) {
            throw new IllegalStateException("Trying to create a view with unknown direction value: " + i5 + "(view id: " + gVar.f1479a + ")");
        }
    }

    public static void b(o oVar, z zVar) {
        io.flutter.plugin.editing.j jVar = oVar.f1674f;
        if (jVar != null) {
            if (((io.flutter.plugin.editing.i) jVar.f1627e.c) == io.flutter.plugin.editing.i.f1621e) {
                jVar.f1637o = true;
            }
            SingleViewPresentation singleViewPresentation = zVar.f1710a;
            if (singleViewPresentation != null && singleViewPresentation.getView() != null) {
                zVar.f1710a.getView().getClass();
            }
        }
    }

    public static void c(o oVar, z zVar) {
        io.flutter.plugin.editing.j jVar = oVar.f1674f;
        if (jVar != null) {
            if (((io.flutter.plugin.editing.i) jVar.f1627e.c) == io.flutter.plugin.editing.i.f1621e) {
                jVar.f1637o = false;
            }
            SingleViewPresentation singleViewPresentation = zVar.f1710a;
            if (singleViewPresentation != null && singleViewPresentation.getView() != null) {
                zVar.f1710a.getView().getClass();
            }
        }
    }

    public static void f(int i5) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= i5) {
            return;
        }
        throw new IllegalStateException("Trying to use platform views with API " + i6 + ", required API level is: " + i5);
    }

    public static h k(io.flutter.view.r rVar) {
        int i5 = Build.VERSION.SDK_INT;
        io.flutter.embedding.engine.renderer.l lVar = (io.flutter.embedding.engine.renderer.l) rVar;
        return i5 >= 29 ? new o.k(21, lVar.c()) : i5 >= 29 ? new c(lVar.b()) : new v(lVar.d());
    }

    public final s3.i d(i3.g gVar, boolean z5) {
        Object obj;
        Context context;
        HashMap hashMap = this.f1670a.f464a;
        String str = gVar.f1480b;
        s3.j jVar = (s3.j) hashMap.get(str);
        if (jVar != null) {
            ByteBuffer byteBuffer = gVar.f1486i;
            if (byteBuffer != null) {
                obj = jVar.f2760a.a(byteBuffer);
            } else {
                obj = null;
            }
            if (z5) {
                context = new MutableContextWrapper(this.c);
            } else {
                context = this.c;
            }
            Context context2 = context;
            int i5 = gVar.f1479a;
            m1 m1Var = (m1) obj;
            Objects.requireNonNull(m1Var);
            s3.g gVar2 = new s3.g();
            k1 k1Var = m1Var.f2791b;
            z3.d.C(k1Var, gVar2);
            k0 k0Var = m1Var.f2790a;
            float floatValue = k0Var.f2765a.floatValue();
            CameraPosition cameraPosition = new CameraPosition(z3.d.L(k0Var.f2766b), k0Var.f2767d.floatValue(), k0Var.c.floatValue(), floatValue);
            GoogleMapOptions googleMapOptions = gVar2.f2696a;
            googleMapOptions.f611f = cameraPosition;
            gVar2.f2703i = m1Var.f2797i;
            gVar2.f2702h = m1Var.f2792d;
            gVar2.f2704j = m1Var.f2793e;
            gVar2.f2705k = m1Var.f2794f;
            gVar2.f2706l = m1Var.c;
            gVar2.f2707m = m1Var.f2795g;
            gVar2.f2708n = m1Var.f2796h;
            gVar2.f2709o = m1Var.f2798j;
            String str2 = k1Var.f2784s;
            if (str2 != null) {
                googleMapOptions.f625u = str2;
            }
            s3.i iVar = new s3.i(i5, context2, jVar.f2761b, jVar.c, googleMapOptions);
            ((s3.m) iVar.f2743r.f2161b).f2788a.a(iVar);
            z0.n nVar = iVar.f2731e;
            nVar.getClass();
            if (Looper.getMainLooper() == Looper.myLooper()) {
                z0.t tVar = nVar.f4400a;
                z0.s sVar = tVar.f4409a;
                if (sVar != null) {
                    sVar.a(iVar);
                } else {
                    tVar.f4416i.add(iVar);
                }
                iVar.n(gVar2.c);
                iVar.k(gVar2.f2698d);
                iVar.f2737k = gVar2.f2699e;
                iVar.E(gVar2.f2700f);
                iVar.f2739m = gVar2.f2701g;
                iVar.f2733g = gVar2.f2697b;
                List list = gVar2.f2703i;
                iVar.D = list;
                if (iVar.f2732f != null && list != null) {
                    iVar.f2745t.a(list);
                }
                List<n1> list2 = gVar2.f2702h;
                iVar.C = list2;
                if (iVar.f2732f != null && list2 != null) {
                    s3.v vVar = iVar.f2744s;
                    vVar.getClass();
                    for (n1 n1Var : list2) {
                        vVar.a(n1Var);
                    }
                }
                List list3 = gVar2.f2704j;
                iVar.E = list3;
                if (iVar.f2732f != null && list3 != null) {
                    iVar.f2746u.b(list3);
                }
                List list4 = gVar2.f2705k;
                iVar.F = list4;
                if (iVar.f2732f != null && list4 != null) {
                    iVar.f2747v.a(list4);
                }
                List list5 = gVar2.f2706l;
                iVar.G = list5;
                if (iVar.f2732f != null && list5 != null) {
                    iVar.f2748w.a(list5);
                }
                List list6 = gVar2.f2707m;
                iVar.H = list6;
                if (iVar.f2732f != null && list6 != null) {
                    iVar.f2749x.m(list6);
                }
                Rect rect = gVar2.p;
                iVar.b(rect.top, rect.left, rect.bottom, rect.right);
                List list7 = gVar2.f2708n;
                iVar.I = list7;
                if (iVar.f2732f != null && list7 != null) {
                    iVar.f2750y.D(list7);
                }
                List list8 = gVar2.f2709o;
                iVar.J = list8;
                if (iVar.f2732f != null && list8 != null) {
                    iVar.f2751z.a(list8);
                }
                iVar.t(gVar2.f2710q);
                z0.n nVar2 = iVar.f2731e;
                if (nVar2 != null) {
                    nVar2.setLayoutDirection(gVar.f1484g);
                    this.f1679k.put(gVar.f1479a, iVar);
                    return iVar;
                }
                throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
            }
            throw new IllegalStateException("getMapAsync() must be called on the main thread");
        }
        throw new IllegalStateException("Trying to create a platform view of unregistered type: " + str);
    }

    public final void e() {
        int i5 = 0;
        while (true) {
            SparseArray sparseArray = this.f1681m;
            if (i5 < sparseArray.size()) {
                d dVar = (d) sparseArray.valueAt(i5);
                dVar.c();
                dVar.f111a.close();
                i5++;
            } else {
                return;
            }
        }
    }

    public final void g(boolean z5) {
        int i5 = 0;
        while (true) {
            SparseArray sparseArray = this.f1681m;
            if (i5 >= sparseArray.size()) {
                break;
            }
            int keyAt = sparseArray.keyAt(i5);
            d dVar = (d) sparseArray.valueAt(i5);
            if (this.f1685r.contains(Integer.valueOf(keyAt))) {
                b3.c cVar = this.f1672d.f137h;
                if (cVar != null) {
                    dVar.a(cVar.f425b);
                }
                z5 &= dVar.e();
            } else {
                if (!this.p) {
                    dVar.c();
                }
                dVar.setVisibility(8);
                this.f1672d.removeView(dVar);
            }
            i5++;
        }
        int i6 = 0;
        while (true) {
            SparseArray sparseArray2 = this.f1680l;
            if (i6 < sparseArray2.size()) {
                int keyAt2 = sparseArray2.keyAt(i6);
                View view = (View) sparseArray2.get(keyAt2);
                if (this.f1686s.contains(Integer.valueOf(keyAt2)) && (z5 || !this.f1684q)) {
                    view.setVisibility(0);
                } else {
                    view.setVisibility(8);
                }
                i6++;
            } else {
                return;
            }
        }
    }

    public final float h() {
        return this.c.getResources().getDisplayMetrics().density;
    }

    public final z0.n i(int i5) {
        if (o(i5)) {
            return ((z) this.f1677i.get(Integer.valueOf(i5))).b();
        }
        g gVar = (g) this.f1679k.get(i5);
        if (gVar == null) {
            return null;
        }
        return ((s3.i) gVar).f2731e;
    }

    public final void j() {
        if (this.f1684q && !this.p) {
            a3.w wVar = this.f1672d;
            wVar.f133d.b();
            a3.l lVar = wVar.c;
            if (lVar == null) {
                a3.l lVar2 = new a3.l(wVar.getContext(), wVar.getWidth(), wVar.getHeight(), 1);
                wVar.c = lVar2;
                wVar.addView(lVar2);
            } else {
                lVar.g(wVar.getWidth(), wVar.getHeight());
            }
            wVar.f134e = wVar.f133d;
            a3.l lVar3 = wVar.c;
            wVar.f133d = lVar3;
            b3.c cVar = wVar.f137h;
            if (cVar != null) {
                lVar3.a(cVar.f425b);
            }
            this.p = true;
        }
    }

    public final void l() {
        int i5;
        int i6;
        for (z zVar : this.f1677i.values()) {
            h hVar = zVar.f1714f;
            if (hVar != null) {
                i5 = hVar.getWidth();
            } else {
                i5 = 0;
            }
            h hVar2 = zVar.f1714f;
            if (hVar2 != null) {
                i6 = hVar2.getHeight();
            } else {
                i6 = 0;
            }
            boolean isFocused = zVar.b().isFocused();
            t detachState = zVar.f1710a.detachState();
            zVar.f1716h.setSurface(null);
            zVar.f1716h.release();
            zVar.f1716h = ((DisplayManager) zVar.f1711b.getSystemService("display")).createVirtualDisplay("flutter-vd#" + zVar.f1713e, i5, i6, zVar.f1712d, hVar2.getSurface(), 0, z.f1709i, null);
            SingleViewPresentation singleViewPresentation = new SingleViewPresentation(zVar.f1711b, zVar.f1716h.getDisplay(), zVar.c, detachState, zVar.f1715g, isFocused);
            singleViewPresentation.show();
            zVar.f1710a.cancel();
            zVar.f1710a = singleViewPresentation;
        }
    }

    public final MotionEvent m(float f6, i3.i iVar, boolean z5) {
        PriorityQueue priorityQueue;
        long j5;
        Object obj;
        a3.l0 l0Var = new a3.l0(iVar.p);
        while (true) {
            a3.z zVar = this.f1687t;
            priorityQueue = (PriorityQueue) zVar.f154b;
            boolean isEmpty = priorityQueue.isEmpty();
            j5 = l0Var.f117a;
            obj = zVar.f153a;
            if (isEmpty || ((Long) priorityQueue.peek()).longValue() >= j5) {
                break;
            }
            ((LongSparseArray) obj).remove(((Long) priorityQueue.poll()).longValue());
        }
        if (!priorityQueue.isEmpty() && ((Long) priorityQueue.peek()).longValue() == j5) {
            priorityQueue.poll();
        }
        LongSparseArray longSparseArray = (LongSparseArray) obj;
        MotionEvent motionEvent = (MotionEvent) longSparseArray.get(j5);
        longSparseArray.remove(j5);
        ArrayList arrayList = new ArrayList();
        for (List list : (List) iVar.f1494g) {
            MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
            pointerCoords.orientation = (float) ((Double) list.get(0)).doubleValue();
            pointerCoords.pressure = (float) ((Double) list.get(1)).doubleValue();
            pointerCoords.size = (float) ((Double) list.get(2)).doubleValue();
            double d6 = f6;
            pointerCoords.toolMajor = (float) (((Double) list.get(3)).doubleValue() * d6);
            pointerCoords.toolMinor = (float) (((Double) list.get(4)).doubleValue() * d6);
            pointerCoords.touchMajor = (float) (((Double) list.get(5)).doubleValue() * d6);
            pointerCoords.touchMinor = (float) (((Double) list.get(6)).doubleValue() * d6);
            pointerCoords.x = (float) (((Double) list.get(7)).doubleValue() * d6);
            pointerCoords.y = (float) (((Double) list.get(8)).doubleValue() * d6);
            arrayList.add(pointerCoords);
        }
        int i5 = iVar.f1492e;
        MotionEvent.PointerCoords[] pointerCoordsArr = (MotionEvent.PointerCoords[]) arrayList.toArray(new MotionEvent.PointerCoords[i5]);
        if (!z5 && motionEvent != null) {
            if (pointerCoordsArr.length >= 1) {
                motionEvent.offsetLocation(pointerCoordsArr[0].x - motionEvent.getX(), pointerCoordsArr[0].y - motionEvent.getY());
            }
            return motionEvent;
        }
        ArrayList arrayList2 = new ArrayList();
        for (List list2 : (List) iVar.f1493f) {
            MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
            pointerProperties.id = ((Integer) list2.get(0)).intValue();
            pointerProperties.toolType = ((Integer) list2.get(1)).intValue();
            arrayList2.add(pointerProperties);
        }
        return MotionEvent.obtain(iVar.f1490b.longValue(), iVar.c.longValue(), iVar.f1491d, iVar.f1492e, (MotionEvent.PointerProperties[]) arrayList2.toArray(new MotionEvent.PointerProperties[i5]), pointerCoordsArr, iVar.f1495h, iVar.f1496i, iVar.f1497j, iVar.f1498k, iVar.f1499l, iVar.f1500m, iVar.f1501n, iVar.f1502o);
    }

    public final int n(double d6) {
        return (int) Math.round(d6 * h());
    }

    public final boolean o(int i5) {
        return this.f1677i.containsKey(Integer.valueOf(i5));
    }
}
