package h4;

import java.io.Serializable;
import java.util.Collection;
/* loaded from: classes.dex */
public abstract class m extends l {
    public static boolean H(Collection collection, Serializable serializable) {
        i.g(collection, "<this>");
        return collection.contains(serializable);
    }

    public static String I(Iterable iterable, String str, String str2, q.g gVar, int i5) {
        int i6;
        String str3;
        CharSequence charSequence;
        if ((i5 & 2) != 0) {
            str = "";
        }
        if ((i5 & 4) != 0) {
            str2 = "";
        }
        int i7 = 0;
        if ((i5 & 8) != 0) {
            i6 = -1;
        } else {
            i6 = 0;
        }
        if ((i5 & 16) != 0) {
            str3 = "...";
        } else {
            str3 = null;
        }
        if ((i5 & 32) != 0) {
            gVar = null;
        }
        i.g(iterable, "<this>");
        i.g(str, "prefix");
        i.g(str2, "postfix");
        i.g(str3, "truncated");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str);
        for (Object obj : iterable) {
            i7++;
            if (i7 > 1) {
                sb.append((CharSequence) ", ");
            }
            if (i6 >= 0 && i7 > i6) {
                break;
            }
            if (gVar != null) {
                obj = gVar.h(obj);
            } else if (obj != null && !(obj instanceof CharSequence)) {
                if (obj instanceof Character) {
                    sb.append(((Character) obj).charValue());
                } else {
                    charSequence = String.valueOf(obj);
                    sb.append(charSequence);
                }
            }
            charSequence = (CharSequence) obj;
            sb.append(charSequence);
        }
        if (i6 >= 0 && i7 > i6) {
            sb.append((CharSequence) str3);
        }
        sb.append((CharSequence) str2);
        String sb2 = sb.toString();
        i.f(sb2, "toString(...)");
        return sb2;
    }
}
