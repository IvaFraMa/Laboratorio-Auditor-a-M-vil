package a2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public final class m extends e {

    /* renamed from: d  reason: collision with root package name */
    public static final m f43d = new e(Collections.singletonList("__name__"));

    /* renamed from: e  reason: collision with root package name */
    public static final m f44e = new e(Collections.emptyList());

    /* JADX WARN: Type inference failed for: r8v2, types: [a2.e, a2.m] */
    public static m l(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int i5 = 0;
        boolean z5 = false;
        while (i5 < str.length()) {
            char charAt = str.charAt(i5);
            if (charAt == '\\') {
                i5++;
                if (i5 != str.length()) {
                    sb.append(str.charAt(i5));
                } else {
                    throw new IllegalArgumentException("Trailing escape character is not allowed");
                }
            } else if (charAt == '.') {
                if (!z5) {
                    String sb2 = sb.toString();
                    if (!sb2.isEmpty()) {
                        StringBuilder sb3 = new StringBuilder();
                        arrayList.add(sb2);
                        sb = sb3;
                    } else {
                        throw new IllegalArgumentException(l.n("Invalid field path (", str, "). Paths must not be empty, begin with '.', end with '.', or contain '..'"));
                    }
                }
                sb.append(charAt);
            } else {
                if (charAt == '`') {
                    z5 = !z5;
                }
                sb.append(charAt);
            }
            i5++;
        }
        String sb4 = sb.toString();
        if (!sb4.isEmpty()) {
            arrayList.add(sb4);
            return new e(arrayList);
        }
        throw new IllegalArgumentException(l.n("Invalid field path (", str, "). Paths must not be empty, begin with '.', end with '.', or contain '..'"));
    }

    @Override // a2.e
    public final String c() {
        char charAt;
        StringBuilder sb = new StringBuilder();
        int i5 = 0;
        while (true) {
            List list = this.c;
            if (i5 < list.size()) {
                if (i5 > 0) {
                    sb.append(".");
                }
                String replace = ((String) list.get(i5)).replace("\\", "\\\\").replace("`", "\\`");
                if (!replace.isEmpty() && ((charAt = replace.charAt(0)) == '_' || ((charAt >= 'a' && charAt <= 'z') || (charAt >= 'A' && charAt <= 'Z')))) {
                    for (int i6 = 1; i6 < replace.length(); i6++) {
                        char charAt2 = replace.charAt(i6);
                        if (charAt2 == '_' || ((charAt2 >= 'a' && charAt2 <= 'z') || ((charAt2 >= 'A' && charAt2 <= 'Z') || (charAt2 >= '0' && charAt2 <= '9')))) {
                        }
                    }
                    sb.append(replace);
                    i5++;
                }
                replace = "`" + replace + '`';
                sb.append(replace);
                i5++;
            } else {
                return sb.toString();
            }
        }
    }

    @Override // a2.e
    public final e e(List list) {
        return new e(list);
    }
}
