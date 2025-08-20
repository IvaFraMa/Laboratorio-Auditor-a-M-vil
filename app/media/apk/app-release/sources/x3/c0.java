package x3;

import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class c0 {
    public static final Logger c = Logger.getLogger(v3.f.class.getName());

    /* renamed from: a  reason: collision with root package name */
    public final Object f3636a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public final v3.n0 f3637b;

    public c0(v3.n0 n0Var, long j5, String str) {
        m2.d0.j(str, "description");
        this.f3637b = n0Var;
        String concat = str.concat(" created");
        v3.i0 i0Var = v3.i0.c;
        Long valueOf = Long.valueOf(j5);
        m2.d0.j(concat, "description");
        m2.d0.j(valueOf, "timestampNanos");
        b(new v3.j0(concat, i0Var, valueOf.longValue(), null, null));
    }

    public static void a(v3.n0 n0Var, Level level, String str) {
        Logger logger = c;
        if (logger.isLoggable(level)) {
            LogRecord logRecord = new LogRecord(level, "[" + n0Var + "] " + str);
            logRecord.setLoggerName(logger.getName());
            logRecord.setSourceClassName(logger.getName());
            logRecord.setSourceMethodName("log");
            logger.log(logRecord);
        }
    }

    public final void b(v3.j0 j0Var) {
        Level level;
        int ordinal = j0Var.f3206b.ordinal();
        if (ordinal != 2) {
            if (ordinal != 3) {
                level = Level.FINEST;
            } else {
                level = Level.FINE;
            }
        } else {
            level = Level.FINER;
        }
        synchronized (this.f3636a) {
        }
        a(this.f3637b, level, j0Var.f3205a);
    }
}
