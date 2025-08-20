package x3;

import java.util.Locale;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public final class x1 implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final long f4108d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f4109e;

    public /* synthetic */ x1(int i5, long j5, Object obj) {
        this.c = i5;
        this.f4109e = obj;
        this.f4108d = j5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        double longValue;
        int i5 = this.c;
        Object obj = this.f4109e;
        switch (i5) {
            case 0:
                ((q2) obj).getClass();
                return;
            default:
                w wVar = new w();
                h0 h0Var = (h0) obj;
                h0Var.f3738j.n(wVar);
                long j5 = this.f4108d;
                long abs = Math.abs(j5);
                TimeUnit timeUnit = TimeUnit.SECONDS;
                long nanos = abs / timeUnit.toNanos(1L);
                long abs2 = Math.abs(j5) % timeUnit.toNanos(1L);
                StringBuilder sb = new StringBuilder("deadline exceeded after ");
                if (j5 < 0) {
                    sb.append('-');
                }
                sb.append(nanos);
                Locale locale = Locale.US;
                sb.append(String.format(locale, ".%09d", Long.valueOf(abs2)));
                sb.append("s. ");
                Long l5 = (Long) h0Var.f3737i.a(v3.l.f3224j);
                Object[] objArr = new Object[1];
                if (l5 == null) {
                    longValue = 0.0d;
                } else {
                    longValue = l5.longValue() / h0.f3729v;
                }
                objArr[0] = Double.valueOf(longValue);
                sb.append(String.format(locale, "Name resolution delay %.9f seconds. ", objArr));
                sb.append(wVar);
                h0Var.f3738j.f(v3.y1.f3318h.a(sb.toString()));
                return;
        }
    }
}
