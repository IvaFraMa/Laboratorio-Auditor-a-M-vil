package a4;

import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import v3.x0;
/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a  reason: collision with root package name */
    public static final e5.h f185a;

    /* renamed from: b  reason: collision with root package name */
    public static final c[] f186b;
    public static final Map c;

    static {
        e5.h hVar = e5.h.f1198f;
        f185a = x0.f(":");
        c cVar = new c(c.f171h, "");
        e5.h hVar2 = c.f168e;
        e5.h hVar3 = c.f169f;
        e5.h hVar4 = c.f170g;
        e5.h hVar5 = c.f167d;
        c[] cVarArr = {cVar, new c(hVar2, "GET"), new c(hVar2, "POST"), new c(hVar3, "/"), new c(hVar3, "/index.html"), new c(hVar4, "http"), new c(hVar4, "https"), new c(hVar5, "200"), new c(hVar5, "204"), new c(hVar5, "206"), new c(hVar5, "304"), new c(hVar5, "400"), new c(hVar5, "404"), new c(hVar5, "500"), new c("accept-charset", ""), new c("accept-encoding", "gzip, deflate"), new c("accept-language", ""), new c("accept-ranges", ""), new c("accept", ""), new c("access-control-allow-origin", ""), new c("age", ""), new c("allow", ""), new c("authorization", ""), new c("cache-control", ""), new c("content-disposition", ""), new c("content-encoding", ""), new c("content-language", ""), new c("content-length", ""), new c("content-location", ""), new c("content-range", ""), new c("content-type", ""), new c("cookie", ""), new c("date", ""), new c("etag", ""), new c("expect", ""), new c("expires", ""), new c("from", ""), new c("host", ""), new c("if-match", ""), new c("if-modified-since", ""), new c("if-none-match", ""), new c("if-range", ""), new c("if-unmodified-since", ""), new c("last-modified", ""), new c("link", ""), new c("location", ""), new c("max-forwards", ""), new c("proxy-authenticate", ""), new c("proxy-authorization", ""), new c("range", ""), new c("referer", ""), new c("refresh", ""), new c("retry-after", ""), new c("server", ""), new c("set-cookie", ""), new c("strict-transport-security", ""), new c("transfer-encoding", ""), new c("user-agent", ""), new c("vary", ""), new c("via", ""), new c("www-authenticate", "")};
        f186b = cVarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i5 = 0; i5 < 61; i5++) {
            if (!linkedHashMap.containsKey(cVarArr[i5].f172a)) {
                linkedHashMap.put(cVarArr[i5].f172a, Integer.valueOf(i5));
            }
        }
        c = Collections.unmodifiableMap(linkedHashMap);
    }

    public static void a(e5.h hVar) {
        int b6 = hVar.b();
        for (int i5 = 0; i5 < b6; i5++) {
            byte e6 = hVar.e(i5);
            if (e6 >= 65 && e6 <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(hVar.k()));
            }
        }
    }
}
