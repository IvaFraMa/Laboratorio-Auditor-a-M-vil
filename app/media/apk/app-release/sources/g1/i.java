package g1;

import java.util.Locale;
import java.util.concurrent.TimeUnit;
import m2.d0;
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public boolean f1349a;

    /* renamed from: b  reason: collision with root package name */
    public long f1350b;

    public final long a(TimeUnit timeUnit) {
        long j5;
        if (this.f1349a) {
            j5 = System.nanoTime() - this.f1350b;
        } else {
            j5 = 0;
        }
        return timeUnit.convert(j5, TimeUnit.NANOSECONDS);
    }

    public final void b() {
        d0.n("This stopwatch is already running.", !this.f1349a);
        this.f1349a = true;
        this.f1350b = System.nanoTime();
    }

    public final String toString() {
        long j5;
        String str;
        if (this.f1349a) {
            j5 = System.nanoTime() - this.f1350b;
        } else {
            j5 = 0;
        }
        TimeUnit timeUnit = TimeUnit.DAYS;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (timeUnit.convert(j5, timeUnit2) <= 0) {
            timeUnit = TimeUnit.HOURS;
            if (timeUnit.convert(j5, timeUnit2) <= 0) {
                timeUnit = TimeUnit.MINUTES;
                if (timeUnit.convert(j5, timeUnit2) <= 0) {
                    timeUnit = TimeUnit.SECONDS;
                    if (timeUnit.convert(j5, timeUnit2) <= 0) {
                        timeUnit = TimeUnit.MILLISECONDS;
                        if (timeUnit.convert(j5, timeUnit2) <= 0) {
                            timeUnit = TimeUnit.MICROSECONDS;
                            if (timeUnit.convert(j5, timeUnit2) <= 0) {
                                timeUnit = timeUnit2;
                            }
                        }
                    }
                }
            }
        }
        double convert = j5 / timeUnit2.convert(1L, timeUnit);
        StringBuilder sb = new StringBuilder();
        int i5 = g.f1347a;
        sb.append(String.format(Locale.ROOT, "%.4g", Double.valueOf(convert)));
        sb.append(" ");
        switch (h.f1348a[timeUnit.ordinal()]) {
            case 1:
                str = "ns";
                break;
            case 2:
                str = "μs";
                break;
            case 3:
                str = "ms";
                break;
            case 4:
                str = "s";
                break;
            case 5:
                str = "min";
                break;
            case 6:
                str = "h";
                break;
            case 7:
                str = "d";
                break;
            default:
                throw new AssertionError();
        }
        sb.append(str);
        return sb.toString();
    }
}
