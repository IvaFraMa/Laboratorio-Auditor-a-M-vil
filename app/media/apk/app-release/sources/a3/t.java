package a3;

import android.view.textservice.SpellCheckerInfo;
import java.util.function.Predicate;
/* loaded from: classes.dex */
public final /* synthetic */ class t implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return ((SpellCheckerInfo) obj).getPackageName().equals("com.google.android.inputmethod.latin");
    }
}
