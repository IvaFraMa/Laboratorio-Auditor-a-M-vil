package x3;

import java.io.Closeable;
import java.net.SocketAddress;
import java.util.Collection;
import java.util.concurrent.ScheduledExecutorService;
/* loaded from: classes.dex */
public interface n0 extends Closeable {
    Collection K();

    ScheduledExecutorService m();

    p0 w(SocketAddress socketAddress, m0 m0Var, k2 k2Var);
}
