package s3;

import com.google.android.gms.maps.model.LatLng;
/* loaded from: classes.dex */
public final class s implements u, o2.b {

    /* renamed from: a  reason: collision with root package name */
    public final b1.o f2843a = new b1.o();

    /* renamed from: b  reason: collision with root package name */
    public final String f2844b;
    public final String c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f2845d;

    public s(String str, String str2) {
        this.c = str;
        this.f2844b = str2;
    }

    @Override // s3.u
    public final void a(float f6) {
        this.f2843a.p = f6;
    }

    @Override // s3.u
    public final void b(boolean z5) {
        this.f2843a.f355j = z5;
    }

    @Override // s3.u
    public final void c(boolean z5) {
        this.f2845d = z5;
    }

    @Override // s3.u
    public final void d(float f6, float f7) {
        b1.o oVar = this.f2843a;
        oVar.f352g = f6;
        oVar.f353h = f7;
    }

    @Override // s3.u
    public final void e(float f6) {
        this.f2843a.f360o = f6;
    }

    @Override // s3.u
    public final void f(boolean z5) {
        this.f2843a.f354i = z5;
    }

    @Override // s3.u
    public final void g(boolean z5) {
        this.f2843a.f356k = z5;
    }

    @Override // s3.u
    public final void h(float f6, float f7) {
        b1.o oVar = this.f2843a;
        oVar.f358m = f6;
        oVar.f359n = f7;
    }

    @Override // s3.u
    public final void i(float f6) {
        this.f2843a.f357l = f6;
    }

    @Override // s3.u
    public final void j(LatLng latLng) {
        this.f2843a.a(latLng);
    }

    @Override // s3.u
    public final void k(b1.b bVar) {
        this.f2843a.f351f = bVar;
    }

    @Override // s3.u
    public final void l(String str, String str2) {
        b1.o oVar = this.f2843a;
        oVar.f349d = str;
        oVar.f350e = str2;
    }
}
