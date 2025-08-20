package a2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public final class p extends e {

    /* renamed from: d  reason: collision with root package name */
    public static final p f51d = new e(Collections.emptyList());

    /* JADX WARN: Type inference failed for: r5v3, types: [a2.e, a2.p] */
    public static p l(String str) {
        if (!str.contains("//")) {
            String[] split = str.split("/");
            ArrayList arrayList = new ArrayList(split.length);
            for (String str2 : split) {
                if (!str2.isEmpty()) {
                    arrayList.add(str2);
                }
            }
            return new e(arrayList);
        }
        throw new IllegalArgumentException(l.n("Invalid path (", str, "). Paths must not contain // in them."));
    }

    @Override // a2.e
    public final String c() {
        StringBuilder sb = new StringBuilder();
        int i5 = 0;
        while (true) {
            List list = this.c;
            if (i5 >= list.size()) {
                return sb.toString();
            }
            if (i5 > 0) {
                sb.append("/");
            }
            sb.append((String) list.get(i5));
            i5++;
        }
    }

    @Override // a2.e
    public final e e(List list) {
        return new e(list);
    }
}
