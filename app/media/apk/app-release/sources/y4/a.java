package y4;

import android.os.Looper;
import c5.q;
import java.util.List;
import x4.z0;
/* loaded from: classes.dex */
public final class a implements q {
    @Override // c5.q
    public int a() {
        return 1073741823;
    }

    @Override // c5.q
    public String b() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // c5.q
    public z0 c(List list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new c(d.a(mainLooper));
        }
        throw new IllegalStateException("The main looper is not available");
    }
}
