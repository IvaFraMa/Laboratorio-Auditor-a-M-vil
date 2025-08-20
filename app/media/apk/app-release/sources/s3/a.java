package s3;

import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public final class a implements c, b2, d2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2641a;

    /* renamed from: b  reason: collision with root package name */
    public final float f2642b;
    public boolean c;

    /* renamed from: d  reason: collision with root package name */
    public final p0.a f2643d;

    /* JADX WARN: Type inference failed for: r6v3, types: [p0.a, java.lang.Object, b1.f] */
    public a(float f6, int i5) {
        this.f2641a = i5;
        if (i5 != 1) {
            if (i5 != 2) {
                ?? obj = new Object();
                obj.c = null;
                obj.f321d = 0.0d;
                obj.f322e = 10.0f;
                obj.f323f = -16777216;
                obj.f324g = 0;
                obj.f325h = 0.0f;
                obj.f326i = true;
                obj.f327j = false;
                obj.f328k = null;
                this.f2643d = obj;
                this.f2642b = f6;
                return;
            }
            this.f2643d = new b1.t();
            this.f2642b = f6;
            return;
        }
        this.f2643d = new b1.r();
        this.f2642b = f6;
    }

    @Override // s3.c, s3.b2, s3.d2
    public final void a(float f6) {
        int i5 = this.f2641a;
        p0.a aVar = this.f2643d;
        switch (i5) {
            case 0:
                ((b1.f) aVar).f325h = f6;
                return;
            case 1:
                ((b1.r) aVar).f372h = f6;
                return;
            default:
                ((b1.t) aVar).f381f = f6;
                return;
        }
    }

    @Override // s3.c, s3.b2, s3.d2
    public final void b(boolean z5) {
        int i5 = this.f2641a;
        p0.a aVar = this.f2643d;
        switch (i5) {
            case 0:
                ((b1.f) aVar).f326i = z5;
                return;
            case 1:
                ((b1.r) aVar).f373i = z5;
                return;
            default:
                ((b1.t) aVar).f382g = z5;
                return;
        }
    }

    @Override // s3.c, s3.b2, s3.d2
    public final void c(boolean z5) {
        int i5 = this.f2641a;
        p0.a aVar = this.f2643d;
        switch (i5) {
            case 0:
                this.c = z5;
                ((b1.f) aVar).f327j = z5;
                return;
            case 1:
                this.c = z5;
                ((b1.r) aVar).f375k = z5;
                return;
            default:
                this.c = z5;
                ((b1.t) aVar).f384i = z5;
                return;
        }
    }

    @Override // s3.c, s3.b2
    public final void d(int i5) {
        int i6 = this.f2641a;
        p0.a aVar = this.f2643d;
        switch (i6) {
            case 0:
                ((b1.f) aVar).f323f = i5;
                return;
            default:
                ((b1.r) aVar).f370f = i5;
                return;
        }
    }

    @Override // s3.b2, s3.d2
    public final void e(boolean z5) {
        int i5 = this.f2641a;
        p0.a aVar = this.f2643d;
        switch (i5) {
            case 1:
                ((b1.r) aVar).f374j = z5;
                return;
            default:
                ((b1.t) aVar).f383h = z5;
                return;
        }
    }

    @Override // s3.b2, s3.d2
    public final void f(ArrayList arrayList) {
        int i5 = this.f2641a;
        p0.a aVar = this.f2643d;
        switch (i5) {
            case 1:
                b1.r rVar = (b1.r) aVar;
                rVar.getClass();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    rVar.c.add((LatLng) it.next());
                }
                return;
            default:
                b1.t tVar = (b1.t) aVar;
                tVar.getClass();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    tVar.c.add((LatLng) it2.next());
                }
                return;
        }
    }

    @Override // s3.c, s3.b2
    public final void g(int i5) {
        int i6 = this.f2641a;
        p0.a aVar = this.f2643d;
        switch (i6) {
            case 0:
                ((b1.f) aVar).f324g = i5;
                return;
            default:
                ((b1.r) aVar).f371g = i5;
                return;
        }
    }

    @Override // s3.c, s3.b2
    public final void h(float f6) {
        int i5 = this.f2641a;
        float f7 = this.f2642b;
        p0.a aVar = this.f2643d;
        switch (i5) {
            case 0:
                ((b1.f) aVar).f322e = f6 * f7;
                return;
            default:
                ((b1.r) aVar).f369e = f6 * f7;
                return;
        }
    }

    @Override // s3.d2
    public final void i(ArrayList arrayList) {
        ((b1.t) this.f2643d).f388m = arrayList;
    }

    @Override // s3.d2
    public final void j(b1.d dVar) {
        b1.t tVar = (b1.t) this.f2643d;
        tVar.getClass();
        tVar.f385j = dVar;
    }

    @Override // s3.b2
    public final void k(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            List<LatLng> list = (List) it.next();
            b1.r rVar = (b1.r) this.f2643d;
            rVar.getClass();
            t0.a.j(list, "points must not be null.");
            ArrayList arrayList2 = new ArrayList();
            for (LatLng latLng : list) {
                arrayList2.add(latLng);
            }
            rVar.f368d.add(arrayList2);
        }
    }

    @Override // s3.c
    public final void l(double d6) {
        ((b1.f) this.f2643d).f321d = d6;
    }

    @Override // s3.c
    public final void m(LatLng latLng) {
        b1.f fVar = (b1.f) this.f2643d;
        fVar.getClass();
        fVar.c = latLng;
    }

    @Override // s3.d2
    public final void n(int i5) {
        ((b1.t) this.f2643d).f380e = i5;
    }

    @Override // s3.d2
    public final void o(b1.d dVar) {
        b1.t tVar = (b1.t) this.f2643d;
        tVar.getClass();
        tVar.f386k = dVar;
    }

    @Override // s3.d2
    public final void p(int i5) {
        ((b1.t) this.f2643d).f387l = i5;
    }

    @Override // s3.d2
    public final void q(float f6) {
        ((b1.t) this.f2643d).f379d = f6 * this.f2642b;
    }
}
