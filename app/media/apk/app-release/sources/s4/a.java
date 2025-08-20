package s4;

import h4.i;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
/* loaded from: classes.dex */
public final class a extends r4.a {
    @Override // r4.a
    public final Random a() {
        ThreadLocalRandom current = ThreadLocalRandom.current();
        i.f(current, "current(...)");
        return current;
    }
}
