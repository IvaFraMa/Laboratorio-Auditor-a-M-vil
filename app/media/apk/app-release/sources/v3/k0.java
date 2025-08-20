package v3;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class k0 {

    /* renamed from: d  reason: collision with root package name */
    public static final Logger f3216d = Logger.getLogger(k0.class.getName());

    /* renamed from: e  reason: collision with root package name */
    public static final k0 f3217e = new k0();

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentSkipListMap f3218a;

    /* renamed from: b  reason: collision with root package name */
    public final ConcurrentHashMap f3219b;
    public final ConcurrentHashMap c;

    public k0() {
        new ConcurrentSkipListMap();
        this.f3218a = new ConcurrentSkipListMap();
        this.f3219b = new ConcurrentHashMap();
        this.c = new ConcurrentHashMap();
        new ConcurrentHashMap();
    }
}
