package s3;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Locale;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class h1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2721a;

    /* renamed from: b  reason: collision with root package name */
    public Object f2722b;
    public final Object c;

    public h1(int i5) {
        this.f2721a = i5;
        if (i5 != 9) {
            this.c = new x1.b(1);
            return;
        }
        this.f2722b = new AtomicLong();
        this.c = new AtomicLong();
    }

    public static String l(e5.e eVar) {
        long j5 = eVar.f1197d;
        if (j5 <= 64) {
            return eVar.B().c();
        }
        int min = (int) Math.min(j5, 64L);
        return eVar.O(min).c() + "...";
    }

    public final void a() {
        ((v3.c2) this.f2722b).f3160d = true;
        ((ScheduledFuture) this.c).cancel(false);
    }

    public final void b(String str, String str2) {
        x1.b bVar = (x1.b) this.c;
        bVar.getClass();
        if (!str.isEmpty()) {
            int length = str.length();
            int i5 = 0;
            for (int i6 = 0; i6 < length; i6++) {
                char charAt = str.charAt(i6);
                if (charAt <= 31 || charAt >= 127) {
                    throw new IllegalArgumentException(String.format(Locale.US, "Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i6), str));
                }
            }
            if (str2 != null) {
                int length2 = str2.length();
                for (int i7 = 0; i7 < length2; i7++) {
                    char charAt2 = str2.charAt(i7);
                    if (charAt2 <= 31 || charAt2 >= 127) {
                        throw new IllegalArgumentException(String.format(Locale.US, "Unexpected char %#04x at %d in header value: %s", Integer.valueOf(charAt2), Integer.valueOf(i7), str2));
                    }
                }
                while (true) {
                    ArrayList arrayList = bVar.f3397a;
                    if (i5 < arrayList.size()) {
                        if (str.equalsIgnoreCase((String) arrayList.get(i5))) {
                            arrayList.remove(i5);
                            arrayList.remove(i5);
                            i5 -= 2;
                        }
                        i5 += 2;
                    } else {
                        arrayList.add(str);
                        arrayList.add(str2.trim());
                        return;
                    }
                }
            } else {
                throw new IllegalArgumentException("value == null");
            }
        } else {
            throw new IllegalArgumentException("name is empty");
        }
    }

    public final boolean c() {
        return ((Logger) this.f2722b).isLoggable((Level) this.c);
    }

    public final boolean d() {
        Object obj = this.f2722b;
        return (((v3.c2) obj).f3161e || ((v3.c2) obj).f3160d) ? false : true;
    }

    public final void e(int i5, int i6, e5.e eVar, int i7, boolean z5) {
        if (c()) {
            ((Logger) this.f2722b).log((Level) this.c, o3.e0.t(i5) + " DATA: streamId=" + i6 + " endStream=" + z5 + " length=" + i7 + " bytes=" + l(eVar));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v7, types: [e5.e, java.lang.Object] */
    public final void f(int i5, int i6, a4.a aVar, e5.h hVar) {
        if (c()) {
            StringBuilder sb = new StringBuilder();
            sb.append(o3.e0.t(i5));
            sb.append(" GO_AWAY: lastStreamId=");
            sb.append(i6);
            sb.append(" errorCode=");
            sb.append(aVar);
            sb.append(" length=");
            sb.append(hVar.b());
            sb.append(" bytes=");
            ?? obj = new Object();
            hVar.l(obj, hVar.b());
            sb.append(l(obj));
            ((Logger) this.f2722b).log((Level) this.c, sb.toString());
        }
    }

    public final void g(int i5, long j5) {
        if (c()) {
            ((Logger) this.f2722b).log((Level) this.c, o3.e0.t(i5) + " PING: ack=false bytes=" + j5);
        }
    }

    public final void h(int i5, int i6, a4.a aVar) {
        if (c()) {
            ((Logger) this.f2722b).log((Level) this.c, o3.e0.t(i5) + " RST_STREAM: streamId=" + i6 + " errorCode=" + aVar);
        }
    }

    public final void i(int i5, o.d dVar) {
        y3.p[] values;
        if (c()) {
            Logger logger = (Logger) this.f2722b;
            Level level = (Level) this.c;
            StringBuilder sb = new StringBuilder();
            sb.append(o3.e0.t(i5));
            sb.append(" SETTINGS: ack=false settings=");
            EnumMap enumMap = new EnumMap(y3.p.class);
            for (y3.p pVar : y3.p.values()) {
                if (dVar.b(pVar.c)) {
                    enumMap.put((EnumMap) pVar, (y3.p) Integer.valueOf(((int[]) dVar.f2165d)[pVar.c]));
                }
            }
            sb.append(enumMap.toString());
            logger.log(level, sb.toString());
        }
    }

    public final void j(int i5, int i6, long j5) {
        if (c()) {
            ((Logger) this.f2722b).log((Level) this.c, o3.e0.t(i5) + " WINDOW_UPDATE: streamId=" + i6 + " windowSizeIncrement=" + j5);
        }
    }

    public final void k() {
        ((AtomicLong) this.f2722b).set(0L);
        ((AtomicLong) this.c).set(0L);
    }

    public final String toString() {
        switch (this.f2721a) {
            case 7:
                return "Request{url=" + ((b4.a) this.f2722b) + '}';
            default:
                return super.toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h1(Object obj) {
        this(9);
        this.f2721a = 9;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h1(Level level) {
        this(level, Logger.getLogger(y3.o.class.getName()));
        this.f2721a = 5;
    }

    public h1(Level level, Logger logger) {
        this.f2721a = 5;
        m2.d0.j(level, "level");
        this.c = level;
        m2.d0.j(logger, "logger");
        this.f2722b = logger;
    }

    public h1(h1 h1Var) {
        this.f2721a = 7;
        this.f2722b = (b4.a) h1Var.f2722b;
        x1.b bVar = (x1.b) h1Var.c;
        bVar.getClass();
        this.c = new o.k(bVar, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h1(h1 h1Var, int i5) {
        this(h1Var);
        this.f2721a = 7;
    }

    public h1(v3.y1 y1Var, ArrayList arrayList) {
        this.f2721a = 8;
        this.f2722b = y1Var;
        this.c = arrayList;
    }

    public h1(v3.c2 c2Var, ScheduledFuture scheduledFuture) {
        this.f2721a = 4;
        this.f2722b = c2Var;
        m2.d0.j(scheduledFuture, "future");
        this.c = scheduledFuture;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h1(v3.c2 c2Var, ScheduledFuture scheduledFuture, int i5) {
        this(c2Var, scheduledFuture);
        this.f2721a = 4;
    }
}
