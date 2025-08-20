package e5;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class p extends d {

    /* renamed from: q  reason: collision with root package name */
    public final Socket f1216q;

    public p(Socket socket) {
        this.f1216q = socket;
    }

    @Override // e5.d
    public final IOException G(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // e5.d
    public final void H() {
        Level level;
        StringBuilder sb;
        Logger logger;
        Exception exc;
        Socket socket = this.f1216q;
        try {
            socket.close();
        } catch (AssertionError e6) {
            if (t0.a.E(e6)) {
                Logger logger2 = i.f1201a;
                level = Level.WARNING;
                sb = new StringBuilder("Failed to close timed out socket ");
                exc = e6;
                logger = logger2;
                sb.append(socket);
                logger.log(level, sb.toString(), (Throwable) exc);
            }
            throw e6;
        } catch (Exception e7) {
            Logger logger3 = i.f1201a;
            level = Level.WARNING;
            sb = new StringBuilder("Failed to close timed out socket ");
            exc = e7;
            logger = logger3;
            sb.append(socket);
            logger.log(level, sb.toString(), (Throwable) exc);
        }
    }
}
