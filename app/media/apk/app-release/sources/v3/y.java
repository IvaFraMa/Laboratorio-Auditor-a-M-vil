package v3;

import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public final class y implements Comparable {

    /* renamed from: f  reason: collision with root package name */
    public static final v0.j f3308f = new v0.j((Object) null);

    /* renamed from: g  reason: collision with root package name */
    public static final long f3309g;

    /* renamed from: h  reason: collision with root package name */
    public static final long f3310h;

    /* renamed from: i  reason: collision with root package name */
    public static final long f3311i;
    public final v0.j c;

    /* renamed from: d  reason: collision with root package name */
    public final long f3312d;

    /* renamed from: e  reason: collision with root package name */
    public volatile boolean f3313e;

    static {
        long nanos = TimeUnit.DAYS.toNanos(36500L);
        f3309g = nanos;
        f3310h = -nanos;
        f3311i = TimeUnit.SECONDS.toNanos(1L);
    }

    public y(long j5) {
        boolean z5;
        v0.j jVar = f3308f;
        long nanoTime = System.nanoTime();
        this.c = jVar;
        long min = Math.min(f3309g, Math.max(f3310h, j5));
        this.f3312d = nanoTime + min;
        if (min <= 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f3313e = z5;
    }

    public final void a(y yVar) {
        v0.j jVar = yVar.c;
        v0.j jVar2 = this.c;
        if (jVar2 == jVar) {
            return;
        }
        throw new AssertionError("Tickers (" + jVar2 + " and " + yVar.c + ") don't match. Custom Ticker should only be used in tests!");
    }

    public final boolean b() {
        if (!this.f3313e) {
            long j5 = this.f3312d;
            this.c.getClass();
            if (j5 - System.nanoTime() <= 0) {
                this.f3313e = true;
            } else {
                return false;
            }
        }
        return true;
    }

    public final long c(TimeUnit timeUnit) {
        this.c.getClass();
        long nanoTime = System.nanoTime();
        if (!this.f3313e && this.f3312d - nanoTime <= 0) {
            this.f3313e = true;
        }
        return timeUnit.convert(this.f3312d - nanoTime, TimeUnit.NANOSECONDS);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        y yVar = (y) obj;
        a(yVar);
        int i5 = ((this.f3312d - yVar.f3312d) > 0L ? 1 : ((this.f3312d - yVar.f3312d) == 0L ? 0 : -1));
        if (i5 < 0) {
            return -1;
        }
        if (i5 > 0) {
            return 1;
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y) {
            y yVar = (y) obj;
            v0.j jVar = this.c;
            if (jVar != null ? jVar == yVar.c : yVar.c == null) {
                return this.f3312d == yVar.f3312d;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.asList(this.c, Long.valueOf(this.f3312d)).hashCode();
    }

    public final String toString() {
        long c = c(TimeUnit.NANOSECONDS);
        long abs = Math.abs(c);
        long j5 = f3311i;
        long j6 = abs / j5;
        long abs2 = Math.abs(c) % j5;
        StringBuilder sb = new StringBuilder();
        if (c < 0) {
            sb.append('-');
        }
        sb.append(j6);
        if (abs2 > 0) {
            sb.append(String.format(Locale.US, ".%09d", Long.valueOf(abs2)));
        }
        sb.append("s from now");
        v0.j jVar = f3308f;
        v0.j jVar2 = this.c;
        if (jVar2 != jVar) {
            sb.append(" (ticker=" + jVar2 + ")");
        }
        return sb.toString();
    }
}
