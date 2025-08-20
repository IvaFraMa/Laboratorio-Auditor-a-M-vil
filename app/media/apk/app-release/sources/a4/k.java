package a4;

import java.io.IOException;
import java.util.Locale;
import java.util.logging.Logger;
import v3.x0;
/* loaded from: classes.dex */
public final class k implements m {

    /* renamed from: a  reason: collision with root package name */
    public static final Logger f201a = Logger.getLogger(h.class.getName());

    /* renamed from: b  reason: collision with root package name */
    public static final e5.h f202b;

    static {
        e5.h hVar = e5.h.f1198f;
        f202b = x0.f("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
    }

    public static int a(e5.g gVar) {
        return (gVar.M() & 255) | ((gVar.M() & 255) << 16) | ((gVar.M() & 255) << 8);
    }

    public static int b(int i5, byte b6, short s5) {
        if ((b6 & 8) != 0) {
            i5--;
        }
        if (s5 <= i5) {
            return (short) (i5 - s5);
        }
        c("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s5), Integer.valueOf(i5));
        throw null;
    }

    public static void c(String str, Object... objArr) {
        throw new IOException(String.format(Locale.US, str, objArr));
    }
}
