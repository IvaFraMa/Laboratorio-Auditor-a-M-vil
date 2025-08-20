package s3;

import android.graphics.Rect;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.List;
/* loaded from: classes.dex */
public final class g implements l {

    /* renamed from: h  reason: collision with root package name */
    public List f2702h;

    /* renamed from: i  reason: collision with root package name */
    public List f2703i;

    /* renamed from: j  reason: collision with root package name */
    public List f2704j;

    /* renamed from: k  reason: collision with root package name */
    public List f2705k;

    /* renamed from: l  reason: collision with root package name */
    public List f2706l;

    /* renamed from: m  reason: collision with root package name */
    public List f2707m;

    /* renamed from: n  reason: collision with root package name */
    public List f2708n;

    /* renamed from: o  reason: collision with root package name */
    public List f2709o;

    /* renamed from: q  reason: collision with root package name */
    public String f2710q;

    /* renamed from: a  reason: collision with root package name */
    public final GoogleMapOptions f2696a = new GoogleMapOptions();

    /* renamed from: b  reason: collision with root package name */
    public boolean f2697b = false;
    public boolean c = false;

    /* renamed from: d  reason: collision with root package name */
    public boolean f2698d = false;

    /* renamed from: e  reason: collision with root package name */
    public boolean f2699e = true;

    /* renamed from: f  reason: collision with root package name */
    public boolean f2700f = false;

    /* renamed from: g  reason: collision with root package name */
    public boolean f2701g = true;
    public Rect p = new Rect(0, 0, 0, 0);

    @Override // s3.l
    public final void A(boolean z5) {
        this.f2696a.f614i = Boolean.valueOf(z5);
    }

    @Override // s3.l
    public final void B(boolean z5) {
        this.f2696a.f618m = Boolean.valueOf(z5);
    }

    @Override // s3.l
    public final void C(boolean z5) {
        this.f2696a.f612g = Boolean.valueOf(z5);
    }

    @Override // s3.l
    public final void D(Float f6, Float f7) {
        GoogleMapOptions googleMapOptions = this.f2696a;
        if (f6 != null) {
            googleMapOptions.p = Float.valueOf(f6.floatValue());
        }
        if (f7 != null) {
            googleMapOptions.f621q = Float.valueOf(f7.floatValue());
        }
    }

    @Override // s3.l
    public final void E(boolean z5) {
        this.f2700f = z5;
    }

    @Override // s3.l
    public final void F(boolean z5) {
        this.f2696a.f617l = Boolean.valueOf(z5);
    }

    @Override // s3.l
    public final void a(int i5) {
        this.f2696a.f610e = i5;
    }

    @Override // s3.l
    public final void b(float f6, float f7, float f8, float f9) {
        this.p = new Rect((int) f7, (int) f6, (int) f9, (int) f8);
    }

    @Override // s3.l
    public final void c(boolean z5) {
        this.f2701g = z5;
    }

    @Override // s3.l
    public final void i(LatLngBounds latLngBounds) {
        this.f2696a.f622r = latLngBounds;
    }

    @Override // s3.l
    public final void j(boolean z5) {
        this.f2699e = z5;
    }

    @Override // s3.l
    public final void k(boolean z5) {
        this.f2698d = z5;
    }

    @Override // s3.l
    public final void l(boolean z5) {
        this.f2696a.f616k = Boolean.valueOf(z5);
    }

    @Override // s3.l
    public final void n(boolean z5) {
        this.c = z5;
    }

    @Override // s3.l
    public final void o(boolean z5) {
        this.f2696a.f613h = Boolean.valueOf(z5);
    }

    @Override // s3.l
    public final void p(boolean z5) {
        this.f2696a.f615j = Boolean.valueOf(z5);
    }

    @Override // s3.l
    public final void r(boolean z5) {
        this.f2696a.f619n = Boolean.valueOf(z5);
    }

    @Override // s3.l
    public final void t(String str) {
        this.f2710q = str;
    }

    @Override // s3.l
    public final void v(boolean z5) {
        this.f2697b = z5;
    }
}
