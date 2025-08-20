package s2;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final double f2636a;

    /* renamed from: b  reason: collision with root package name */
    public final double f2637b;
    public final double c;

    /* renamed from: d  reason: collision with root package name */
    public final double f2638d;

    /* renamed from: e  reason: collision with root package name */
    public final double f2639e;

    /* renamed from: f  reason: collision with root package name */
    public final double f2640f;

    public a(double d6, double d7, double d8, double d9) {
        this.f2636a = d6;
        this.f2637b = d8;
        this.c = d7;
        this.f2638d = d9;
        this.f2639e = (d6 + d7) / 2.0d;
        this.f2640f = (d8 + d9) / 2.0d;
    }

    public final boolean a(double d6, double d7) {
        return this.f2636a <= d6 && d6 <= this.c && this.f2637b <= d7 && d7 <= this.f2638d;
    }
}
