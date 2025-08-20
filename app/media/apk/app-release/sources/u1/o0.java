package u1;
/* loaded from: classes.dex */
public final class o0 implements Comparable {
    public final double c;

    /* renamed from: d  reason: collision with root package name */
    public final double f3077d;

    public o0(double d6, double d7) {
        if (Double.isNaN(d6) || d6 < -90.0d || d6 > 90.0d) {
            throw new IllegalArgumentException("Latitude must be in the range of [-90, 90]");
        }
        if (Double.isNaN(d7) || d7 < -180.0d || d7 > 180.0d) {
            throw new IllegalArgumentException("Longitude must be in the range of [-180, 180]");
        }
        this.c = d6;
        this.f3077d = d7;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        o0 o0Var = (o0) obj;
        double d6 = o0Var.c;
        o.c cVar = e2.s.f1098a;
        int o5 = m2.d0.o(this.c, d6);
        if (o5 == 0) {
            return m2.d0.o(this.f3077d, o0Var.f3077d);
        }
        return o5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o0) {
            o0 o0Var = (o0) obj;
            return this.c == o0Var.c && this.f3077d == o0Var.f3077d;
        }
        return false;
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.c);
        long doubleToLongBits2 = Double.doubleToLongBits(this.f3077d);
        return (((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)));
    }

    public final String toString() {
        return "GeoPoint { latitude=" + this.c + ", longitude=" + this.f3077d + " }";
    }
}
