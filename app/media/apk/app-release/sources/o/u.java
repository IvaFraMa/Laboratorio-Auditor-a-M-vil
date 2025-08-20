package o;

import android.os.Build;
import android.view.View;
import java.util.Objects;
/* loaded from: classes.dex */
public class u {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int f2189b = 0;

    /* renamed from: a  reason: collision with root package name */
    public final v f2190a;

    static {
        o lVar;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 30) {
            lVar = new n();
        } else if (i5 >= 29) {
            lVar = new m();
        } else {
            lVar = new l();
        }
        lVar.b().f2191a.a().f2191a.b().f2191a.c();
    }

    public u(v vVar) {
        this.f2190a = vVar;
    }

    public v a() {
        return this.f2190a;
    }

    public v b() {
        return this.f2190a;
    }

    public v c() {
        return this.f2190a;
    }

    public void d(View view) {
    }

    public a e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        if (i() == uVar.i() && h() == uVar.h() && Objects.equals(g(), uVar.g()) && Objects.equals(f(), uVar.f()) && Objects.equals(e(), uVar.e())) {
            return true;
        }
        return false;
    }

    public k.b f() {
        return k.b.f1852e;
    }

    public k.b g() {
        return k.b.f1852e;
    }

    public boolean h() {
        return false;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(i()), Boolean.valueOf(h()), g(), f(), e());
    }

    public boolean i() {
        return false;
    }

    public void j(k.b[] bVarArr) {
    }

    public void k(v vVar) {
    }

    public void l(k.b bVar) {
    }
}
