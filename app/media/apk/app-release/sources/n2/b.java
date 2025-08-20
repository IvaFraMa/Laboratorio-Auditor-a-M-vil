package n2;

import a2.l;
import java.io.IOException;
/* loaded from: classes.dex */
public final class b extends IOException {
    public b(IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
    }

    public b(String str, IndexOutOfBoundsException indexOutOfBoundsException) {
        super(l.m("CodedOutputStream was writing to a flat byte array and ran out of space.: ", str), indexOutOfBoundsException);
    }
}
