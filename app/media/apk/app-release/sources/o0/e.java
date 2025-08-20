package o0;

import android.accounts.Account;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final Account f2210a;

    /* renamed from: b  reason: collision with root package name */
    public final Set f2211b;
    public final Set c;

    /* renamed from: d  reason: collision with root package name */
    public final String f2212d;

    /* renamed from: e  reason: collision with root package name */
    public final String f2213e;

    /* renamed from: f  reason: collision with root package name */
    public final d1.a f2214f;

    /* renamed from: g  reason: collision with root package name */
    public Integer f2215g;

    public e(Account account, g.c cVar, String str, String str2, d1.a aVar) {
        this.f2210a = account;
        Set emptySet = cVar == null ? Collections.emptySet() : Collections.unmodifiableSet(cVar);
        this.f2211b = emptySet;
        Map emptyMap = Collections.emptyMap();
        this.f2212d = str;
        this.f2213e = str2;
        this.f2214f = aVar == null ? d1.a.f863a : aVar;
        HashSet hashSet = new HashSet(emptySet);
        Iterator it = emptyMap.values().iterator();
        if (it.hasNext()) {
            a2.l.u(it.next());
            throw null;
        } else {
            this.c = Collections.unmodifiableSet(hashSet);
        }
    }
}
