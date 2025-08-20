package x3;

import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class p {
    public static final Logger c = Logger.getLogger(p.class.getName());

    /* renamed from: a  reason: collision with root package name */
    public final String f3946a;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicLong f3947b;

    public p(long j5) {
        AtomicLong atomicLong = new AtomicLong();
        this.f3947b = atomicLong;
        m2.d0.d("value must be positive", j5 > 0);
        this.f3946a = "keepalive time nanos";
        atomicLong.set(j5);
    }
}
