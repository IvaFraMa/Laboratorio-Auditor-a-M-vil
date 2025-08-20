package q;

import android.view.View;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public abstract class y {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f2509a = 0;

    static {
        try {
            a0 a0Var = (a0) Class.forName("androidx.transition.FragmentTransitionSupport").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
        }
    }

    public static final void a(int i5, List list) {
        h4.i.g(list, "views");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i5);
        }
    }
}
