package w0;

import android.os.Handler;
import android.os.Looper;
/* loaded from: classes.dex */
public class e extends Handler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(Looper looper, int i5) {
        super(looper);
        if (i5 != 1) {
            Looper.getMainLooper();
            return;
        }
        super(looper);
        Looper.getMainLooper();
    }
}
