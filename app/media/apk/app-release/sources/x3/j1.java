package x3;

import java.util.Random;
/* loaded from: classes.dex */
public final class j1 {

    /* renamed from: a  reason: collision with root package name */
    public Random f3792a;

    /* renamed from: b  reason: collision with root package name */
    public long f3793b;
    public double c;

    /* renamed from: d  reason: collision with root package name */
    public double f3794d;

    /* renamed from: e  reason: collision with root package name */
    public long f3795e;

    public final long a() {
        boolean z5;
        long j5 = this.f3795e;
        double d6 = j5;
        this.f3795e = Math.min((long) (this.c * d6), this.f3793b);
        double d7 = this.f3794d;
        double d8 = (-d7) * d6;
        double d9 = d7 * d6;
        if (d9 >= d8) {
            z5 = true;
        } else {
            z5 = false;
        }
        m2.d0.e(z5);
        return j5 + ((long) ((this.f3792a.nextDouble() * (d9 - d8)) + d8));
    }
}
