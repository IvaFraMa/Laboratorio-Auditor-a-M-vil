package l1;
/* loaded from: classes.dex */
public abstract class j extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(String str) {
        super(str);
        t0.a.i("Detail message must not be empty", str);
    }
}
