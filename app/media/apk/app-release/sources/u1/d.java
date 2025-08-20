package u1;

import java.util.Objects;
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    public final t f3004a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3005b;
    public final String c;

    public d(t tVar, String str) {
        String str2;
        this.f3004a = tVar;
        this.f3005b = str;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        if (tVar == null) {
            str2 = "";
        } else {
            str2 = "_" + tVar;
        }
        sb.append(str2);
        this.c = sb.toString();
    }

    public final String a() {
        t tVar = this.f3004a;
        if (tVar == null) {
            return "";
        }
        return tVar.f3089a.c();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            t tVar = this.f3004a;
            return (tVar == null || dVar.f3004a == null) ? tVar == null && dVar.f3004a == null : this.f3005b.equals(dVar.f3005b) && a().equals(dVar.a());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f3005b, a());
    }
}
