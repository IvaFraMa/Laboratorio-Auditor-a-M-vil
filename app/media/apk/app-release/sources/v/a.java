package v;

import a2.l;
import android.os.Bundle;
import androidx.lifecycle.k;
import androidx.lifecycle.p;
import androidx.lifecycle.r;
import h4.i;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class a implements p {

    /* renamed from: a  reason: collision with root package name */
    public final g f3109a;

    public a(g gVar) {
        i.g(gVar, "owner");
        this.f3109a = gVar;
    }

    @Override // androidx.lifecycle.p
    public final void m(r rVar, k kVar) {
        if (kVar == k.ON_CREATE) {
            rVar.e().b(this);
            Bundle a6 = this.f3109a.b().a("androidx.savedstate.Restarter");
            if (a6 == null) {
                return;
            }
            ArrayList<String> stringArrayList = a6.getStringArrayList("classes_to_restore");
            if (stringArrayList != null) {
                Iterator<String> it = stringArrayList.iterator();
                if (!it.hasNext()) {
                    return;
                }
                String next = it.next();
                try {
                    Class<? extends U> asSubclass = Class.forName(next, false, a.class.getClassLoader()).asSubclass(c.class);
                    i.f(asSubclass, "{\n                Class.…class.java)\n            }");
                    try {
                        Constructor declaredConstructor = asSubclass.getDeclaredConstructor(new Class[0]);
                        declaredConstructor.setAccessible(true);
                        try {
                            Object newInstance = declaredConstructor.newInstance(new Object[0]);
                            i.f(newInstance, "{\n                constr…wInstance()\n            }");
                            l.s(newInstance);
                            throw null;
                        } catch (Exception e6) {
                            throw new RuntimeException(l.m("Failed to instantiate ", next), e6);
                        }
                    } catch (NoSuchMethodException e7) {
                        throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e7);
                    }
                } catch (ClassNotFoundException e8) {
                    throw new RuntimeException(l.n("Class ", next, " wasn't found"), e8);
                }
            }
            throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        throw new AssertionError("Next event must be ON_CREATE");
    }
}
