package v3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class d1 {
    public static final Logger c = Logger.getLogger(d1.class.getName());

    /* renamed from: d  reason: collision with root package name */
    public static d1 f3171d;

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashSet f3172a = new LinkedHashSet();

    /* renamed from: b  reason: collision with root package name */
    public List f3173b = Collections.emptyList();

    public static List b() {
        Logger logger = c;
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.add(y3.j.class);
        } catch (ClassNotFoundException e6) {
            logger.log(Level.FINE, "Unable to find OkHttpChannelProvider", (Throwable) e6);
        }
        try {
            arrayList.add(Class.forName("io.grpc.netty.NettyChannelProvider"));
        } catch (ClassNotFoundException e7) {
            logger.log(Level.FINE, "Unable to find NettyChannelProvider", (Throwable) e7);
        }
        try {
            arrayList.add(Class.forName("io.grpc.netty.UdsNettyChannelProvider"));
        } catch (ClassNotFoundException e8) {
            logger.log(Level.FINE, "Unable to find UdsNettyChannelProvider", (Throwable) e8);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final synchronized void a(c1 c1Var) {
        m2.d0.d("isAvailable() returned false", c1Var.b());
        this.f3172a.add(c1Var);
    }

    public final c1 c() {
        List list;
        synchronized (this) {
            list = this.f3173b;
        }
        if (list.isEmpty()) {
            return null;
        }
        return (c1) list.get(0);
    }

    public final synchronized void d() {
        ArrayList arrayList = new ArrayList(this.f3172a);
        Collections.sort(arrayList, Collections.reverseOrder(new x1.h0(1, this)));
        this.f3173b = Collections.unmodifiableList(arrayList);
    }
}
