package v3;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
/* loaded from: classes.dex */
public abstract class v {

    /* renamed from: a  reason: collision with root package name */
    public static final w f3281a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v3, types: [v3.w] */
    static {
        w wVar;
        AtomicReference atomicReference = new AtomicReference();
        try {
            wVar = (w) Class.forName("io.grpc.override.ContextStorageOverride").asSubclass(w.class).getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (ClassNotFoundException e6) {
            atomicReference.set(e6);
            wVar = new Object();
        } catch (Exception e7) {
            throw new RuntimeException("Storage override failed to initialize", e7);
        }
        f3281a = wVar;
        Throwable th = (Throwable) atomicReference.get();
        if (th != null) {
            x.f3304a.log(Level.FINE, "Storage override doesn't exist. Using default", th);
        }
    }
}
