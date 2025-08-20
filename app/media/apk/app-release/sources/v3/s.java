package v3;

import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public final class s {

    /* renamed from: b  reason: collision with root package name */
    public static final s f3264b = new s(new Object(), n.f3229a);

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap f3265a = new ConcurrentHashMap();

    public s(o... oVarArr) {
        for (o oVar : oVarArr) {
            this.f3265a.put(oVar.a(), oVar);
        }
    }
}
