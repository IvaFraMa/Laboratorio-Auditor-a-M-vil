package d4;

import j3.m;
import java.util.logging.Logger;
import x4.x;
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public static final m f1001a;

    static {
        Logger.getLogger(b.class.getName());
        if (!x.s(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE"))) {
            Boolean.parseBoolean(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE"));
        }
        f1001a = m.a("internal-stub-type");
    }
}
