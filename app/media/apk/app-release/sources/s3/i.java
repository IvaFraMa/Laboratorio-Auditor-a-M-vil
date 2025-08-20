package s3;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Point;
import android.os.Parcel;
import android.os.Process;
import android.os.RemoteException;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.DefaultLifecycleObserver;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
/* loaded from: classes.dex */
public final class i implements DefaultLifecycleObserver, k, l, b0, io.flutter.plugin.platform.g {
    public r2.b A;
    public r2.a B;
    public List C;
    public List D;
    public List E;
    public List F;
    public List G;
    public List H;
    public List I;
    public List J;
    public String K;
    public boolean L;
    public ArrayList M;

    /* renamed from: a  reason: collision with root package name */
    public final int f2728a;

    /* renamed from: b  reason: collision with root package name */
    public final f.e f2729b;
    public final j3.f c;

    /* renamed from: d  reason: collision with root package name */
    public final GoogleMapOptions f2730d;

    /* renamed from: e  reason: collision with root package name */
    public z0.n f2731e;

    /* renamed from: f  reason: collision with root package name */
    public z0.m f2732f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f2733g = false;

    /* renamed from: h  reason: collision with root package name */
    public boolean f2734h = false;

    /* renamed from: i  reason: collision with root package name */
    public boolean f2735i = false;

    /* renamed from: j  reason: collision with root package name */
    public boolean f2736j = true;

    /* renamed from: k  reason: collision with root package name */
    public boolean f2737k = true;

    /* renamed from: l  reason: collision with root package name */
    public boolean f2738l = false;

    /* renamed from: m  reason: collision with root package name */
    public boolean f2739m = true;

    /* renamed from: n  reason: collision with root package name */
    public boolean f2740n = false;

    /* renamed from: o  reason: collision with root package name */
    public final float f2741o;
    public z1 p;

    /* renamed from: q  reason: collision with root package name */
    public final Context f2742q;

    /* renamed from: r  reason: collision with root package name */
    public final o.a0 f2743r;

    /* renamed from: s  reason: collision with root package name */
    public final v f2744s;

    /* renamed from: t  reason: collision with root package name */
    public final f f2745t;

    /* renamed from: u  reason: collision with root package name */
    public final d f2746u;

    /* renamed from: v  reason: collision with root package name */
    public final e2 f2747v;

    /* renamed from: w  reason: collision with root package name */
    public final d f2748w;

    /* renamed from: x  reason: collision with root package name */
    public final f.e f2749x;

    /* renamed from: y  reason: collision with root package name */
    public final androidx.lifecycle.l0 f2750y;

    /* renamed from: z  reason: collision with root package name */
    public final p f2751z;

    /* JADX WARN: Type inference failed for: r11v6, types: [androidx.lifecycle.l0, java.lang.Object] */
    public i(int i5, Context context, j3.f fVar, o.a0 a0Var, GoogleMapOptions googleMapOptions) {
        this.f2728a = i5;
        this.f2742q = context;
        this.f2730d = googleMapOptions;
        this.f2731e = new z0.n(context, googleMapOptions);
        float f6 = context.getResources().getDisplayMetrics().density;
        this.f2741o = f6;
        this.c = fVar;
        f.e eVar = new f.e(fVar, Integer.toString(i5));
        this.f2729b = eVar;
        o3.e0.j(fVar, Integer.toString(i5), this);
        o3.e0.k(fVar, Integer.toString(i5), this);
        AssetManager assets = context.getAssets();
        this.f2743r = a0Var;
        f fVar2 = new f(context, eVar);
        this.f2745t = fVar2;
        this.f2744s = new v(eVar, fVar2, assets, f6, new v0.j(26, 0));
        this.f2746u = new d(eVar, f6, 1);
        this.f2747v = new e2(eVar, assets, f6);
        this.f2748w = new d(eVar, f6, 0);
        this.f2749x = new f.e(28);
        ?? obj = new Object();
        obj.f280a = new HashMap();
        obj.f281b = eVar;
        this.f2750y = obj;
        this.f2751z = new p(eVar, assets, f6);
    }

    public static TextureView O(ViewGroup viewGroup) {
        TextureView O;
        int childCount = viewGroup.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = viewGroup.getChildAt(i5);
            if (childAt instanceof TextureView) {
                return (TextureView) childAt;
            }
            if ((childAt instanceof ViewGroup) && (O = O((ViewGroup) childAt)) != null) {
                return O;
            }
        }
        return null;
    }

    @Override // s3.l
    public final void A(boolean z5) {
        l0.j d6 = this.f2732f.d();
        d6.getClass();
        try {
            a1.m mVar = (a1.m) d6.f1897b;
            Parcel c = mVar.c();
            int i5 = y0.p.f4252a;
            c.writeInt(z5 ? 1 : 0);
            mVar.d(c, 4);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.l
    public final void B(boolean z5) {
        this.f2730d.f618m = Boolean.valueOf(z5);
    }

    @Override // s3.l
    public final void C(boolean z5) {
        if (this.f2736j == z5) {
            return;
        }
        this.f2736j = z5;
        z0.m mVar = this.f2732f;
        if (mVar != null) {
            l0.j d6 = mVar.d();
            d6.getClass();
            try {
                a1.m mVar2 = (a1.m) d6.f1897b;
                Parcel c = mVar2.c();
                int i5 = y0.p.f4252a;
                c.writeInt(z5 ? 1 : 0);
                mVar2.d(c, 1);
            } catch (RemoteException e6) {
                throw new RuntimeException(e6);
            }
        }
    }

    @Override // s3.l
    public final void D(Float f6, Float f7) {
        z0.m mVar = this.f2732f;
        mVar.getClass();
        try {
            a1.o oVar = mVar.f4398a;
            oVar.d(oVar.c(), 94);
            if (f6 != null) {
                z0.m mVar2 = this.f2732f;
                float floatValue = f6.floatValue();
                mVar2.getClass();
                try {
                    a1.o oVar2 = mVar2.f4398a;
                    Parcel c = oVar2.c();
                    c.writeFloat(floatValue);
                    oVar2.d(c, 92);
                } catch (RemoteException e6) {
                    throw new RuntimeException(e6);
                }
            }
            if (f7 != null) {
                z0.m mVar3 = this.f2732f;
                float floatValue2 = f7.floatValue();
                mVar3.getClass();
                try {
                    a1.o oVar3 = mVar3.f4398a;
                    Parcel c6 = oVar3.c();
                    c6.writeFloat(floatValue2);
                    oVar3.d(c6, 93);
                } catch (RemoteException e7) {
                    throw new RuntimeException(e7);
                }
            }
        } catch (RemoteException e8) {
            throw new RuntimeException(e8);
        }
    }

    @Override // s3.l
    public final void E(boolean z5) {
        this.f2738l = z5;
        z0.m mVar = this.f2732f;
        if (mVar == null) {
            return;
        }
        mVar.e(z5);
    }

    @Override // s3.l
    public final void F(boolean z5) {
        l0.j d6 = this.f2732f.d();
        d6.getClass();
        try {
            a1.m mVar = (a1.m) d6.f1897b;
            Parcel c = mVar.c();
            int i5 = y0.p.f4252a;
            c.writeInt(z5 ? 1 : 0);
            mVar.d(c, 7);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final void G(m0 m0Var, Long l5) {
        if (this.f2732f != null) {
            o.k g5 = z3.d.g(m0Var, this.f2741o);
            if (l5 != null) {
                z0.m mVar = this.f2732f;
                int intValue = l5.intValue();
                mVar.getClass();
                try {
                    a1.o oVar = mVar.f4398a;
                    Parcel c = oVar.c();
                    y0.p.d(c, (u0.a) g5.f2173b);
                    c.writeInt(intValue);
                    y0.p.d(c, null);
                    oVar.d(c, 7);
                    return;
                } catch (RemoteException e6) {
                    throw new RuntimeException(e6);
                }
            }
            z0.m mVar2 = this.f2732f;
            mVar2.getClass();
            try {
                a1.o oVar2 = mVar2.f4398a;
                Parcel c6 = oVar2.c();
                y0.p.d(c6, (u0.a) g5.f2173b);
                oVar2.d(c6, 5);
                return;
            } catch (RemoteException e7) {
                throw new RuntimeException(e7);
            }
        }
        throw new w("GoogleMap uninitialized", "animateCamera called prior to map initialization", null);
    }

    public final Boolean H() {
        boolean z5;
        z0.m mVar = this.f2732f;
        Objects.requireNonNull(mVar);
        l0.j d6 = mVar.d();
        d6.getClass();
        try {
            a1.m mVar2 = (a1.m) d6.f1897b;
            Parcel b6 = mVar2.b(mVar2.c(), 15);
            int i5 = y0.p.f4252a;
            if (b6.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            b6.recycle();
            return Boolean.valueOf(z5);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final Boolean I() {
        boolean z5;
        z0.m mVar = this.f2732f;
        Objects.requireNonNull(mVar);
        l0.j d6 = mVar.d();
        d6.getClass();
        try {
            a1.m mVar2 = (a1.m) d6.f1897b;
            Parcel b6 = mVar2.b(mVar2.c(), 12);
            int i5 = y0.p.f4252a;
            if (b6.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            b6.recycle();
            return Boolean.valueOf(z5);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final Boolean J() {
        boolean z5;
        z0.m mVar = this.f2732f;
        Objects.requireNonNull(mVar);
        l0.j d6 = mVar.d();
        d6.getClass();
        try {
            a1.m mVar2 = (a1.m) d6.f1897b;
            Parcel b6 = mVar2.b(mVar2.c(), 14);
            int i5 = y0.p.f4252a;
            if (b6.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            b6.recycle();
            return Boolean.valueOf(z5);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final Boolean K() {
        boolean z5;
        z0.m mVar = this.f2732f;
        Objects.requireNonNull(mVar);
        l0.j d6 = mVar.d();
        d6.getClass();
        try {
            a1.m mVar2 = (a1.m) d6.f1897b;
            Parcel b6 = mVar2.b(mVar2.c(), 9);
            int i5 = y0.p.f4252a;
            if (b6.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            b6.recycle();
            return Boolean.valueOf(z5);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final Boolean L() {
        boolean z5;
        z0.m mVar = this.f2732f;
        Objects.requireNonNull(mVar);
        l0.j d6 = mVar.d();
        d6.getClass();
        try {
            a1.m mVar2 = (a1.m) d6.f1897b;
            Parcel b6 = mVar2.b(mVar2.c(), 13);
            int i5 = y0.p.f4252a;
            if (b6.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            b6.recycle();
            return Boolean.valueOf(z5);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final void M() {
        z0.n nVar = this.f2731e;
        if (nVar == null) {
            return;
        }
        z0.t tVar = nVar.f4400a;
        z0.s sVar = tVar.f4409a;
        if (sVar != null) {
            try {
                a1.q qVar = sVar.f4408b;
                qVar.d(qVar.c(), 5);
            } catch (RemoteException e6) {
                throw new RuntimeException(e6);
            }
        } else {
            while (!tVar.c.isEmpty() && ((u0.f) tVar.c.getLast()).b() >= 1) {
                tVar.c.removeLast();
            }
        }
        this.f2731e = null;
    }

    public final void N() {
        if (this.f2740n) {
            return;
        }
        this.f2740n = true;
        int i5 = this.f2728a;
        String num = Integer.toString(i5);
        j3.f fVar = this.c;
        o3.e0.j(fVar, num, null);
        o3.e0.k(fVar, Integer.toString(i5), null);
        b0(null);
        if (this.f2732f == null) {
            Log.v("GoogleMapController", "Controller was disposed before GoogleMap was ready.");
        } else {
            r2.a aVar = this.B;
            aVar.f2628e = null;
            aVar.f2629f = null;
            aVar.c = null;
        }
        a0(null);
        if (this.f2732f == null) {
            Log.v("GoogleMapController", "Controller was disposed before GoogleMap was ready.");
        } else {
            this.f2745t.f2691g = null;
        }
        M();
        androidx.lifecycle.m mVar = ((m) this.f2743r.f2161b).f2788a;
        if (mVar != null) {
            mVar.b(this);
        }
    }

    public final ArrayList P(String str) {
        f fVar = this.f2745t;
        o2.d dVar = (o2.d) fVar.f2687b.get(str);
        if (dVar != null) {
            Set<o2.a> d6 = dVar.f2297d.f2431b.d(fVar.f2689e.b().f626d);
            ArrayList arrayList = new ArrayList(d6.size());
            for (o2.a aVar : d6) {
                arrayList.add(z3.d.k(str, aVar));
            }
            return arrayList;
        }
        throw new w("Invalid clusterManagerId", a2.l.m("getClusters called with invalid clusterManagerId:", str), null);
    }

    /* JADX WARN: Type inference failed for: r12v0, types: [s3.i0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13, types: [s3.c1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v7, types: [s3.a1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [s3.d0, java.lang.Object] */
    public final c1 Q(String str) {
        b1.j jVar;
        boolean z5;
        boolean z6;
        boolean z7;
        g1 M;
        i1 i1Var;
        double d6;
        p pVar = this.f2751z;
        n nVar = (n) pVar.f2817a.get(str);
        if (nVar == null) {
            jVar = null;
        } else {
            jVar = nVar.f2799a;
        }
        if (jVar == null) {
            return null;
        }
        n nVar2 = (n) pVar.f2817a.get(str);
        if (nVar2 == null) {
            z5 = false;
        } else {
            z5 = nVar2.c;
        }
        Double valueOf = Double.valueOf(1.0d);
        j1 j1Var = j1.f2763d;
        ?? obj = new Object();
        obj.f2752a = new byte[]{0};
        obj.f2753b = j1Var;
        if (valueOf != null) {
            obj.c = valueOf;
            obj.f2754d = null;
            obj.f2755e = null;
            ?? obj2 = new Object();
            obj2.f2674a = obj;
            y0.y yVar = jVar.f333a;
            try {
                y0.w wVar = (y0.w) yVar;
                Parcel b6 = wVar.b(wVar.c(), 7);
                float readFloat = b6.readFloat();
                b6.recycle();
                Double valueOf2 = Double.valueOf(readFloat);
                try {
                    y0.w wVar2 = (y0.w) yVar;
                    Parcel b7 = wVar2.b(wVar2.c(), 8);
                    float readFloat2 = b7.readFloat();
                    b7.recycle();
                    Double valueOf3 = Double.valueOf(readFloat2);
                    try {
                        y0.w wVar3 = (y0.w) yVar;
                        Parcel b8 = wVar3.b(wVar3.c(), 12);
                        float readFloat3 = b8.readFloat();
                        b8.recycle();
                        Double valueOf4 = Double.valueOf(readFloat3);
                        try {
                            y0.w wVar4 = (y0.w) yVar;
                            Parcel b9 = wVar4.b(wVar4.c(), 18);
                            float readFloat4 = b9.readFloat();
                            b9.recycle();
                            Double valueOf5 = Double.valueOf(readFloat4);
                            try {
                                y0.w wVar5 = (y0.w) yVar;
                                Parcel b10 = wVar5.b(wVar5.c(), 14);
                                float readFloat5 = b10.readFloat();
                                b10.recycle();
                                Long valueOf6 = Long.valueOf(readFloat5);
                                try {
                                    y0.w wVar6 = (y0.w) yVar;
                                    Parcel b11 = wVar6.b(wVar6.c(), 16);
                                    int i5 = y0.p.f4252a;
                                    if (b11.readInt() != 0) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    b11.recycle();
                                    Boolean valueOf7 = Boolean.valueOf(z6);
                                    try {
                                        y0.w wVar7 = (y0.w) yVar;
                                        Parcel b12 = wVar7.b(wVar7.c(), 23);
                                        if (b12.readInt() != 0) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        b12.recycle();
                                        Boolean valueOf8 = Boolean.valueOf(z7);
                                        if (z5) {
                                            i1Var = z3.d.K(jVar.a());
                                            M = null;
                                        } else {
                                            M = z3.d.M(jVar.c());
                                            i1Var = null;
                                        }
                                        LatLng c = jVar.c();
                                        LatLngBounds a6 = jVar.a();
                                        LatLng latLng = a6.f630d;
                                        double d7 = latLng.c;
                                        LatLng latLng2 = a6.c;
                                        double d8 = latLng2.c;
                                        double d9 = 1.0d - ((c.c - d8) / (d7 - d8));
                                        double d10 = latLng2.f629d;
                                        double d11 = latLng.f629d;
                                        if (d10 <= d11) {
                                            d6 = d11 - d10;
                                        } else {
                                            d6 = 360.0d - (d10 - d11);
                                        }
                                        double d12 = c.f629d;
                                        if (d12 < d10) {
                                            d12 += 360.0d;
                                        }
                                        Double valueOf9 = Double.valueOf((d12 - d10) / d6);
                                        Double valueOf10 = Double.valueOf(d9);
                                        ?? obj3 = new Object();
                                        if (valueOf9 != null) {
                                            obj3.f2646a = valueOf9;
                                            if (valueOf10 != null) {
                                                obj3.f2647b = valueOf10;
                                                ?? obj4 = new Object();
                                                if (str != null) {
                                                    obj4.f2656a = str;
                                                    obj4.f2657b = obj2;
                                                    obj4.c = M;
                                                    obj4.f2658d = i1Var;
                                                    obj4.f2659e = valueOf2;
                                                    obj4.f2660f = valueOf3;
                                                    obj4.f2661g = obj3;
                                                    if (valueOf5 != null) {
                                                        obj4.f2662h = valueOf5;
                                                        if (valueOf4 != null) {
                                                            obj4.f2663i = valueOf4;
                                                            if (valueOf6 != null) {
                                                                obj4.f2664j = valueOf6;
                                                                if (valueOf7 != null) {
                                                                    obj4.f2665k = valueOf7;
                                                                    if (valueOf8 != null) {
                                                                        obj4.f2666l = valueOf8;
                                                                        return obj4;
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
                                                throw new IllegalStateException("Nonnull field \"groundOverlayId\" is null.");
                                            }
                                            throw new IllegalStateException("Nonnull field \"y\" is null.");
                                        }
                                        throw new IllegalStateException("Nonnull field \"x\" is null.");
                                    } catch (RemoteException e6) {
                                        throw new RuntimeException(e6);
                                    }
                                } catch (RemoteException e7) {
                                    throw new RuntimeException(e7);
                                }
                            } catch (RemoteException e8) {
                                throw new RuntimeException(e8);
                            }
                        } catch (RemoteException e9) {
                            throw new RuntimeException(e9);
                        }
                    } catch (RemoteException e10) {
                        throw new RuntimeException(e10);
                    }
                } catch (RemoteException e11) {
                    throw new RuntimeException(e11);
                }
            } catch (RemoteException e12) {
                throw new RuntimeException(e12);
            }
        }
        throw new IllegalStateException("Nonnull field \"imagePixelRatio\" is null.");
    }

    public final g1 R(q1 q1Var) {
        z0.m mVar = this.f2732f;
        if (mVar != null) {
            o.a0 c = mVar.c();
            Point point = new Point(q1Var.f2830a.intValue(), q1Var.f2831b.intValue());
            try {
                a1.k kVar = (a1.k) c.f2161b;
                u0.b bVar = new u0.b(point);
                Parcel c6 = kVar.c();
                y0.p.d(c6, bVar);
                Parcel b6 = kVar.b(c6, 1);
                LatLng latLng = (LatLng) y0.p.a(b6, LatLng.CREATOR);
                b6.recycle();
                return z3.d.M(latLng);
            } catch (RemoteException e6) {
                throw new RuntimeException(e6);
            }
        }
        throw new w("GoogleMap uninitialized", "getLatLng called prior to map initialization", null);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [s3.q1, java.lang.Object] */
    public final q1 S(g1 g1Var) {
        z0.m mVar = this.f2732f;
        if (mVar != null) {
            o.a0 c = mVar.c();
            LatLng L = z3.d.L(g1Var);
            try {
                a1.k kVar = (a1.k) c.f2161b;
                Parcel c6 = kVar.c();
                y0.p.c(c6, L);
                Parcel b6 = kVar.b(c6, 2);
                u0.a b7 = u0.b.b(b6.readStrongBinder());
                b6.recycle();
                Point point = (Point) u0.b.c(b7);
                Long valueOf = Long.valueOf(point.x);
                Long valueOf2 = Long.valueOf(point.y);
                ?? obj = new Object();
                if (valueOf != null) {
                    obj.f2830a = valueOf;
                    if (valueOf2 != null) {
                        obj.f2831b = valueOf2;
                        return obj;
                    }
                    throw new IllegalStateException("Nonnull field \"y\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"x\" is null.");
            } catch (RemoteException e6) {
                throw new RuntimeException(e6);
            }
        }
        throw new w("GoogleMap uninitialized", "getScreenCoordinate called prior to map initialization", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
    /* JADX WARN: Type inference failed for: r2v3, types: [s3.v1, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final s3.v1 T(java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s3.i.T(java.lang.String):s3.v1");
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, s3.x1] */
    public final x1 U() {
        z0.m mVar = this.f2732f;
        Objects.requireNonNull(mVar);
        try {
            a1.o oVar = mVar.f4398a;
            Parcel b6 = oVar.b(oVar.c(), 3);
            float readFloat = b6.readFloat();
            b6.recycle();
            Double valueOf = Double.valueOf(readFloat);
            z0.m mVar2 = this.f2732f;
            Objects.requireNonNull(mVar2);
            try {
                a1.o oVar2 = mVar2.f4398a;
                Parcel b7 = oVar2.b(oVar2.c(), 2);
                float readFloat2 = b7.readFloat();
                b7.recycle();
                Double valueOf2 = Double.valueOf(readFloat2);
                ?? obj = new Object();
                obj.f2898a = valueOf;
                obj.f2899b = valueOf2;
                return obj;
            } catch (RemoteException e6) {
                throw new RuntimeException(e6);
            }
        } catch (RemoteException e7) {
            throw new RuntimeException(e7);
        }
    }

    public final void V(String str) {
        t tVar = (t) this.f2744s.f2869b.get(str);
        if (tVar != null) {
            b1.n nVar = (b1.n) tVar.f2858a.get();
            if (nVar != null) {
                try {
                    y0.a aVar = (y0.a) nVar.f348a;
                    aVar.d(aVar.c(), 12);
                    return;
                } catch (RemoteException e6) {
                    throw new RuntimeException(e6);
                }
            }
            return;
        }
        throw new w("Invalid markerId", "hideInfoWindow called with invalid markerId", null);
    }

    public final Boolean W() {
        boolean z5;
        z0.m mVar = this.f2732f;
        Objects.requireNonNull(mVar);
        l0.j d6 = mVar.d();
        d6.getClass();
        try {
            a1.m mVar2 = (a1.m) d6.f1897b;
            Parcel b6 = mVar2.b(mVar2.c(), 10);
            int i5 = y0.p.f4252a;
            if (b6.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            b6.recycle();
            return Boolean.valueOf(z5);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final Boolean X() {
        boolean z5;
        z0.m mVar = this.f2732f;
        Objects.requireNonNull(mVar);
        l0.j d6 = mVar.d();
        d6.getClass();
        try {
            a1.m mVar2 = (a1.m) d6.f1897b;
            Parcel b6 = mVar2.b(mVar2.c(), 19);
            int i5 = y0.p.f4252a;
            if (b6.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            b6.recycle();
            return Boolean.valueOf(z5);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final Boolean Y() {
        boolean z5;
        z0.m mVar = this.f2732f;
        Objects.requireNonNull(mVar);
        l0.j d6 = mVar.d();
        d6.getClass();
        try {
            a1.m mVar2 = (a1.m) d6.f1897b;
            Parcel b6 = mVar2.b(mVar2.c(), 11);
            int i5 = y0.p.f4252a;
            if (b6.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            b6.recycle();
            return Boolean.valueOf(z5);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final void Z(m0 m0Var) {
        z0.m mVar = this.f2732f;
        if (mVar != null) {
            o.k g5 = z3.d.g(m0Var, this.f2741o);
            mVar.getClass();
            try {
                a1.o oVar = mVar.f4398a;
                Parcel c = oVar.c();
                y0.p.d(c, (u0.a) g5.f2173b);
                oVar.d(c, 4);
                return;
            } catch (RemoteException e6) {
                throw new RuntimeException(e6);
            }
        }
        throw new w("GoogleMap uninitialized", "moveCamera called prior to map initialization", null);
    }

    @Override // s3.l
    public final void a(int i5) {
        z0.m mVar = this.f2732f;
        mVar.getClass();
        try {
            a1.o oVar = mVar.f4398a;
            Parcel c = oVar.c();
            c.writeInt(i5);
            oVar.d(c, 16);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final void a0(i iVar) {
        if (this.f2732f == null) {
            Log.v("GoogleMapController", "Controller was disposed before GoogleMap was ready.");
            return;
        }
        f fVar = this.f2745t;
        fVar.f2690f = iVar;
        for (Map.Entry entry : fVar.f2687b.entrySet()) {
            o2.d dVar = (o2.d) entry.getValue();
            i iVar2 = fVar.f2690f;
            dVar.f2304k = fVar;
            q2.i iVar3 = (q2.i) dVar.f2298e;
            iVar3.p = fVar;
            dVar.f2303j = iVar2;
            iVar3.f2584q = iVar2;
        }
    }

    @Override // s3.l
    public final void b(float f6, float f7, float f8, float f9) {
        z0.m mVar = this.f2732f;
        if (mVar != null) {
            float f10 = this.f2741o;
            int i5 = (int) (f7 * f10);
            int i6 = (int) (f6 * f10);
            int i7 = (int) (f9 * f10);
            int i8 = (int) (f8 * f10);
            try {
                a1.o oVar = mVar.f4398a;
                Parcel c = oVar.c();
                c.writeInt(i5);
                c.writeInt(i6);
                c.writeInt(i7);
                c.writeInt(i8);
                oVar.d(c, 39);
                return;
            } catch (RemoteException e6) {
                throw new RuntimeException(e6);
            }
        }
        ArrayList arrayList = this.M;
        if (arrayList == null) {
            this.M = new ArrayList();
        } else {
            arrayList.clear();
        }
        this.M.add(Float.valueOf(f6));
        this.M.add(Float.valueOf(f7));
        this.M.add(Float.valueOf(f8));
        this.M.add(Float.valueOf(f9));
    }

    public final void b0(i iVar) {
        Parcel c;
        z0.m mVar = this.f2732f;
        if (mVar == null) {
            Log.v("GoogleMapController", "Controller was disposed before GoogleMap was ready.");
            return;
        }
        a1.o oVar = mVar.f4398a;
        try {
            if (iVar == null) {
                Parcel c6 = oVar.c();
                y0.p.d(c6, null);
                oVar.d(c6, 96);
            } else {
                z0.d0 d0Var = new z0.d0(iVar);
                Parcel c7 = oVar.c();
                y0.p.d(c7, d0Var);
                oVar.d(c7, 96);
            }
            a1.o oVar2 = this.f2732f.f4398a;
            try {
                if (iVar == null) {
                    Parcel c8 = oVar2.c();
                    y0.p.d(c8, null);
                    oVar2.d(c8, 97);
                } else {
                    z0.e0 e0Var = new z0.e0(iVar);
                    Parcel c9 = oVar2.c();
                    y0.p.d(c9, e0Var);
                    oVar2.d(c9, 97);
                }
                a1.o oVar3 = this.f2732f.f4398a;
                try {
                    if (iVar == null) {
                        Parcel c10 = oVar3.c();
                        y0.p.d(c10, null);
                        oVar3.d(c10, 99);
                    } else {
                        z0.f0 f0Var = new z0.f0(iVar);
                        Parcel c11 = oVar3.c();
                        y0.p.d(c11, f0Var);
                        oVar3.d(c11, 99);
                    }
                    a1.o oVar4 = this.f2732f.f4398a;
                    try {
                        if (iVar == null) {
                            Parcel c12 = oVar4.c();
                            y0.p.d(c12, null);
                            oVar4.d(c12, 85);
                        } else {
                            z0.a0 a0Var = new z0.a0(iVar);
                            Parcel c13 = oVar4.c();
                            y0.p.d(c13, a0Var);
                            oVar4.d(c13, 85);
                        }
                        a1.o oVar5 = this.f2732f.f4398a;
                        try {
                            if (iVar == null) {
                                Parcel c14 = oVar5.c();
                                y0.p.d(c14, null);
                                oVar5.d(c14, 87);
                            } else {
                                z0.b0 b0Var = new z0.b0(iVar);
                                Parcel c15 = oVar5.c();
                                y0.p.d(c15, b0Var);
                                oVar5.d(c15, 87);
                            }
                            a1.o oVar6 = this.f2732f.f4398a;
                            try {
                                if (iVar == null) {
                                    Parcel c16 = oVar6.c();
                                    y0.p.d(c16, null);
                                    oVar6.d(c16, 89);
                                } else {
                                    z0.z zVar = new z0.z(iVar);
                                    Parcel c17 = oVar6.c();
                                    y0.p.d(c17, zVar);
                                    oVar6.d(c17, 89);
                                }
                                a1.o oVar7 = this.f2732f.f4398a;
                                try {
                                    if (iVar == null) {
                                        Parcel c18 = oVar7.c();
                                        y0.p.d(c18, null);
                                        oVar7.d(c18, 28);
                                    } else {
                                        z0.g0 g0Var = new z0.g0(iVar);
                                        Parcel c19 = oVar7.c();
                                        y0.p.d(c19, g0Var);
                                        oVar7.d(c19, 28);
                                    }
                                    a1.o oVar8 = this.f2732f.f4398a;
                                    try {
                                        if (iVar == null) {
                                            Parcel c20 = oVar8.c();
                                            y0.p.d(c20, null);
                                            oVar8.d(c20, 29);
                                        } else {
                                            z0.q qVar = new z0.q(iVar);
                                            Parcel c21 = oVar8.c();
                                            y0.p.d(c21, qVar);
                                            oVar8.d(c21, 29);
                                        }
                                        a1.o oVar9 = this.f2732f.f4398a;
                                        try {
                                            if (iVar == null) {
                                                c = oVar9.c();
                                                y0.p.d(c, null);
                                            } else {
                                                z0.y yVar = new z0.y(iVar);
                                                c = oVar9.c();
                                                y0.p.d(c, yVar);
                                            }
                                            oVar9.d(c, 83);
                                        } catch (RemoteException e6) {
                                            throw new RuntimeException(e6);
                                        }
                                    } catch (RemoteException e7) {
                                        throw new RuntimeException(e7);
                                    }
                                } catch (RemoteException e8) {
                                    throw new RuntimeException(e8);
                                }
                            } catch (RemoteException e9) {
                                throw new RuntimeException(e9);
                            }
                        } catch (RemoteException e10) {
                            throw new RuntimeException(e10);
                        }
                    } catch (RemoteException e11) {
                        throw new RuntimeException(e11);
                    }
                } catch (RemoteException e12) {
                    throw new RuntimeException(e12);
                }
            } catch (RemoteException e13) {
                throw new RuntimeException(e13);
            }
        } catch (RemoteException e14) {
            throw new RuntimeException(e14);
        }
    }

    @Override // s3.l
    public final void c(boolean z5) {
        this.f2739m = z5;
    }

    public final void c0(List list, List list2, List list3) {
        HashMap hashMap;
        d dVar = this.f2748w;
        dVar.a(list);
        Iterator it = list2.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            hashMap = dVar.f2670b;
            if (!hasNext) {
                break;
            }
            x0 x0Var = (x0) it.next();
            b bVar = (b) hashMap.get(x0Var.f2897i);
            if (bVar != null) {
                z3.d.z(x0Var, bVar);
            }
        }
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            b bVar2 = (b) hashMap.remove((String) it2.next());
            if (bVar2 != null) {
                b1.e eVar = bVar2.f2650a;
                eVar.getClass();
                try {
                    y0.t tVar = (y0.t) eVar.f320a;
                    tVar.d(tVar.c(), 1);
                    dVar.c.remove(bVar2.f2651b);
                } catch (RemoteException e6) {
                    throw new RuntimeException(e6);
                }
            }
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void d() {
        if (this.f2740n) {
            return;
        }
        z0.t tVar = this.f2731e.f4400a;
        tVar.getClass();
        tVar.b(null, new u0.e(tVar, 1));
    }

    public final void d0(List list, List list2) {
        f fVar = this.f2745t;
        fVar.a(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            o2.d dVar = (o2.d) fVar.f2687b.remove((String) it.next());
            if (dVar != null) {
                dVar.f2304k = null;
                q2.i iVar = (q2.i) dVar.f2298e;
                iVar.p = null;
                dVar.f2303j = null;
                iVar.f2584q = null;
                p2.e eVar = dVar.f2297d;
                ((ReadWriteLock) eVar.f2465a).writeLock().lock();
                try {
                    eVar.c();
                    eVar.h();
                    dVar.a();
                } catch (Throwable th) {
                    eVar.h();
                    throw th;
                }
            }
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void e(androidx.lifecycle.r rVar) {
        rVar.e().b(this);
        if (this.f2740n) {
            return;
        }
        M();
    }

    public final void e0(List list, List list2, List list3) {
        HashMap hashMap;
        p pVar = this.f2751z;
        pVar.a(list);
        Iterator it = list2.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            hashMap = pVar.f2817a;
            if (!hasNext) {
                break;
            }
            c1 c1Var = (c1) it.next();
            n nVar = (n) hashMap.get(c1Var.f2656a);
            if (nVar != null) {
                z3.d.A(c1Var, nVar, pVar.f2820e, pVar.f2821f, pVar.f2822g);
            }
        }
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            n nVar2 = (n) hashMap.get(str);
            if (nVar2 != null) {
                b1.j jVar = nVar2.f2799a;
                jVar.getClass();
                try {
                    y0.w wVar = (y0.w) jVar.f333a;
                    wVar.d(wVar.c(), 1);
                    hashMap.remove(str);
                    pVar.f2818b.remove(nVar2.f2800b);
                } catch (RemoteException e6) {
                    throw new RuntimeException(e6);
                }
            }
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void f(androidx.lifecycle.r rVar) {
        if (this.f2740n) {
            return;
        }
        this.f2731e.a(null);
    }

    public final void f0(List list, List list2, List list3) {
        f.e eVar = this.f2749x;
        eVar.m(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Map map = ((d1) it.next()).f2675a;
            if (map != null) {
                q qVar = (q) ((Map) eVar.f1222b).get((String) map.get("heatmapId"));
                if (qVar != null) {
                    z3.d.B(map, qVar);
                    b1.y yVar = qVar.f2827b;
                    yVar.getClass();
                    try {
                        y0.j jVar = (y0.j) yVar.f397a;
                        jVar.d(jVar.c(), 2);
                    } catch (RemoteException e6) {
                        throw new RuntimeException(e6);
                    }
                } else {
                    continue;
                }
            }
        }
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            q qVar2 = (q) ((Map) eVar.f1222b).remove(str);
            if (qVar2 != null) {
                b1.y yVar2 = qVar2.f2827b;
                yVar2.getClass();
                try {
                    y0.j jVar2 = (y0.j) yVar2.f397a;
                    jVar2.d(jVar2.c(), 1);
                    ((Map) eVar.f1222b).remove(str);
                } catch (RemoteException e7) {
                    throw new RuntimeException(e7);
                }
            }
        }
    }

    @Override // z0.j
    public final void g(b1.n nVar) {
        String a6 = nVar.a();
        LatLng b6 = nVar.b();
        v vVar = this.f2744s;
        String str = (String) vVar.c.get(a6);
        if (str != null) {
            g1 M = z3.d.M(b6);
            v0.j jVar = new v0.j(28, 0);
            StringBuilder sb = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onMarkerDrag");
            f.e eVar = vVar.f2870d;
            sb.append((String) eVar.c);
            String sb2 = sb.toString();
            new q.w((j3.f) eVar.f1222b, sb2, c0.f2655d, null).h(new ArrayList(Arrays.asList(str, M)), new z(jVar, sb2, 1));
        }
    }

    public final boolean g0(String str) {
        b1.m mVar;
        boolean z5;
        if (str != null && !str.isEmpty()) {
            mVar = new b1.m(str);
        } else {
            mVar = null;
        }
        z0.m mVar2 = this.f2732f;
        Objects.requireNonNull(mVar2);
        try {
            a1.o oVar = mVar2.f4398a;
            Parcel c = oVar.c();
            y0.p.c(c, mVar);
            Parcel b6 = oVar.b(c, 91);
            if (b6.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            b6.recycle();
            this.L = z5;
            return z5;
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // z0.j
    public final void h(b1.n nVar) {
        String a6 = nVar.a();
        LatLng b6 = nVar.b();
        v vVar = this.f2744s;
        String str = (String) vVar.c.get(a6);
        if (str != null) {
            g1 M = z3.d.M(b6);
            v0.j jVar = new v0.j(28, 0);
            StringBuilder sb = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onMarkerDragEnd");
            f.e eVar = vVar.f2870d;
            sb.append((String) eVar.c);
            String sb2 = sb.toString();
            new q.w((j3.f) eVar.f1222b, sb2, c0.f2655d, null).h(new ArrayList(Arrays.asList(str, M)), new z(jVar, sb2, 9));
        }
    }

    public final void h0(List list, List list2, List list3) {
        v vVar = this.f2744s;
        vVar.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            vVar.a((n1) it.next());
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            n1 n1Var = (n1) it2.next();
            String str = n1Var.f2812l;
            s sVar = (s) vVar.f2868a.get(str);
            if (sVar != null) {
                if (!Objects.equals(n1Var.f2813m, sVar.f2844b)) {
                    vVar.c(str);
                    vVar.a(n1Var);
                } else {
                    AssetManager assetManager = vVar.f2873g;
                    float f6 = vVar.f2874h;
                    v0.j jVar = vVar.f2875i;
                    z3.d.D(n1Var, sVar, assetManager, f6, jVar);
                    t tVar = (t) vVar.f2869b.get(str);
                    if (tVar != null) {
                        z3.d.D(n1Var, tVar, assetManager, f6, jVar);
                    }
                }
            }
        }
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            vVar.c((String) it3.next());
        }
    }

    @Override // s3.l
    public final void i(LatLngBounds latLngBounds) {
        z0.m mVar = this.f2732f;
        mVar.getClass();
        try {
            a1.o oVar = mVar.f4398a;
            Parcel c = oVar.c();
            y0.p.c(c, latLngBounds);
            oVar.d(c, 95);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final void i0() {
        int myPid = Process.myPid();
        int myUid = Process.myUid();
        Context context = this.f2742q;
        if (context.checkPermission("android.permission.ACCESS_FINE_LOCATION", myPid, myUid) != 0 && context.checkPermission("android.permission.ACCESS_COARSE_LOCATION", Process.myPid(), Process.myUid()) != 0) {
            Log.e("GoogleMapController", "Cannot enable MyLocation layer as location permissions are not granted");
            return;
        }
        z0.m mVar = this.f2732f;
        boolean z5 = this.f2734h;
        mVar.getClass();
        try {
            a1.o oVar = mVar.f4398a;
            Parcel c = oVar.c();
            int i5 = y0.p.f4252a;
            c.writeInt(z5 ? 1 : 0);
            oVar.d(c, 22);
            l0.j d6 = this.f2732f.d();
            boolean z6 = this.f2735i;
            d6.getClass();
            try {
                a1.m mVar2 = (a1.m) d6.f1897b;
                Parcel c6 = mVar2.c();
                c6.writeInt(z6 ? 1 : 0);
                mVar2.d(c6, 3);
            } catch (RemoteException e6) {
                throw new RuntimeException(e6);
            }
        } catch (RemoteException e7) {
            throw new RuntimeException(e7);
        }
    }

    @Override // s3.l
    public final void j(boolean z5) {
        this.f2737k = z5;
    }

    public final void j0(List list, List list2, List list3) {
        HashMap hashMap;
        d dVar = this.f2746u;
        dVar.b(list);
        Iterator it = list2.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            hashMap = dVar.f2670b;
            if (!hasNext) {
                break;
            }
            r1 r1Var = (r1) it.next();
            a2 a2Var = (a2) hashMap.get(r1Var.f2834a);
            if (a2Var != null) {
                z3.d.E(r1Var, a2Var);
            }
        }
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            a2 a2Var2 = (a2) hashMap.remove((String) it2.next());
            if (a2Var2 != null) {
                b1.q qVar = a2Var2.f2648a;
                qVar.getClass();
                try {
                    y0.d dVar2 = (y0.d) qVar.f367a;
                    dVar2.d(dVar2.c(), 1);
                    dVar.c.remove(a2Var2.f2649b);
                } catch (RemoteException e6) {
                    throw new RuntimeException(e6);
                }
            }
        }
    }

    @Override // s3.l
    public final void k(boolean z5) {
        if (this.f2735i == z5) {
            return;
        }
        this.f2735i = z5;
        if (this.f2732f != null) {
            i0();
        }
    }

    public final void k0(List list, List list2, List list3) {
        HashMap hashMap;
        e2 e2Var = this.f2747v;
        e2Var.a(list);
        Iterator it = list2.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            hashMap = e2Var.f2681a;
            if (!hasNext) {
                break;
            }
            s1 s1Var = (s1) it.next();
            c2 c2Var = (c2) hashMap.get(s1Var.f2847a);
            if (c2Var != null) {
                z3.d.F(s1Var, c2Var, e2Var.f2685f, e2Var.f2684e);
            }
        }
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            c2 c2Var2 = (c2) hashMap.remove((String) it2.next());
            if (c2Var2 != null) {
                b1.s sVar = c2Var2.f2667a;
                sVar.getClass();
                try {
                    y0.g gVar = (y0.g) sVar.f378a;
                    gVar.d(gVar.c(), 1);
                    e2Var.f2682b.remove(c2Var2.f2668b);
                } catch (RemoteException e6) {
                    throw new RuntimeException(e6);
                }
            }
        }
    }

    @Override // s3.l
    public final void l(boolean z5) {
        l0.j d6 = this.f2732f.d();
        d6.getClass();
        try {
            a1.m mVar = (a1.m) d6.f1897b;
            Parcel c = mVar.c();
            int i5 = y0.p.f4252a;
            c.writeInt(z5 ? 1 : 0);
            mVar.d(c, 6);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final void l0(List list, List list2, List list3) {
        f2 f2Var;
        androidx.lifecycle.l0 l0Var = this.f2750y;
        l0Var.D(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            w1 w1Var = (w1) it.next();
            f2 f2Var2 = (f2) ((Map) l0Var.f280a).get(w1Var.f2883a);
            if (f2Var2 != null) {
                z3.d.G(w1Var, f2Var2);
            }
        }
        if (list3 != null) {
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                if (str != null && (f2Var = (f2) ((Map) l0Var.f280a).get(str)) != null) {
                    b1.y yVar = f2Var.f2695a;
                    yVar.getClass();
                    try {
                        y0.j jVar = (y0.j) yVar.f397a;
                        jVar.d(jVar.c(), 1);
                        ((Map) l0Var.f280a).remove(str);
                    } catch (RemoteException e6) {
                        throw new RuntimeException(e6);
                    }
                }
            }
        }
    }

    @Override // s3.l
    public final void n(boolean z5) {
        if (this.f2734h == z5) {
            return;
        }
        this.f2734h = z5;
        if (this.f2732f != null) {
            i0();
        }
    }

    @Override // s3.l
    public final void o(boolean z5) {
        l0.j d6 = this.f2732f.d();
        d6.getClass();
        try {
            a1.m mVar = (a1.m) d6.f1897b;
            Parcel c = mVar.c();
            int i5 = y0.p.f4252a;
            c.writeInt(z5 ? 1 : 0);
            mVar.d(c, 2);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // s3.l
    public final void p(boolean z5) {
        l0.j d6 = this.f2732f.d();
        d6.getClass();
        try {
            a1.m mVar = (a1.m) d6.f1897b;
            Parcel c = mVar.c();
            int i5 = y0.p.f4252a;
            c.writeInt(z5 ? 1 : 0);
            mVar.d(c, 5);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // z0.j
    public final void q(b1.n nVar) {
        String a6 = nVar.a();
        LatLng b6 = nVar.b();
        v vVar = this.f2744s;
        String str = (String) vVar.c.get(a6);
        if (str != null) {
            g1 M = z3.d.M(b6);
            v0.j jVar = new v0.j(28, 0);
            StringBuilder sb = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onMarkerDragStart");
            f.e eVar = vVar.f2870d;
            sb.append((String) eVar.c);
            String sb2 = sb.toString();
            new q.w((j3.f) eVar.f1222b, sb2, c0.f2655d, null).h(new ArrayList(Arrays.asList(str, M)), new z(jVar, sb2, 3));
        }
    }

    @Override // s3.l
    public final void r(boolean z5) {
        l0.j d6 = this.f2732f.d();
        d6.getClass();
        try {
            a1.m mVar = (a1.m) d6.f1897b;
            Parcel c = mVar.c();
            int i5 = y0.p.f4252a;
            c.writeInt(z5 ? 1 : 0);
            mVar.d(c, 18);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // z0.i
    public final boolean s(b1.n nVar) {
        String a6 = nVar.a();
        v vVar = this.f2744s;
        String str = (String) vVar.c.get(a6);
        if (str == null) {
            return false;
        }
        return vVar.b(str);
    }

    @Override // s3.l
    public final void t(String str) {
        if (this.f2732f == null) {
            this.K = str;
        } else {
            g0(str);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void u(androidx.lifecycle.r rVar) {
        if (this.f2740n) {
            return;
        }
        z0.t tVar = this.f2731e.f4400a;
        tVar.getClass();
        tVar.b(null, new u0.e(tVar, 1));
    }

    @Override // s3.l
    public final void v(boolean z5) {
        this.f2733g = z5;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void w(androidx.lifecycle.r rVar) {
        if (this.f2740n) {
            return;
        }
        z0.t tVar = this.f2731e.f4400a;
        z0.s sVar = tVar.f4409a;
        if (sVar != null) {
            try {
                a1.q qVar = sVar.f4408b;
                qVar.d(qVar.c(), 13);
                return;
            } catch (RemoteException e6) {
                throw new RuntimeException(e6);
            }
        }
        while (!tVar.c.isEmpty() && ((u0.f) tVar.c.getLast()).b() >= 4) {
            tVar.c.removeLast();
        }
    }

    @Override // z0.a
    public final void x() {
        this.f2745t.x();
        v0.j jVar = new v0.j(28, 0);
        StringBuilder sb = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onCameraIdle");
        f.e eVar = this.f2729b;
        sb.append((String) eVar.c);
        String sb2 = sb.toString();
        new q.w((j3.f) eVar.f1222b, sb2, c0.f2655d, null).h(null, new z(jVar, sb2, 0));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void y(androidx.lifecycle.r rVar) {
        if (this.f2740n) {
            return;
        }
        z0.t tVar = this.f2731e.f4400a;
        tVar.getClass();
        tVar.b(null, new u0.e(tVar, 0));
    }

    @Override // z0.e
    public final void z(b1.n nVar) {
        String a6 = nVar.a();
        v vVar = this.f2744s;
        String str = (String) vVar.c.get(a6);
        if (str != null) {
            v0.j jVar = new v0.j(28, 0);
            StringBuilder sb = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onInfoWindowTap");
            f.e eVar = vVar.f2870d;
            sb.append((String) eVar.c);
            String sb2 = sb.toString();
            new q.w((j3.f) eVar.f1222b, sb2, c0.f2655d, null).h(new ArrayList(Collections.singletonList(str)), new z(jVar, sb2, 2));
        }
    }
}
