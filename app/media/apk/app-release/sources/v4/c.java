package v4;

import h4.h;
import h4.i;
import h4.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public abstract class c extends h {
    public static List b0(b bVar) {
        Iterator it = bVar.iterator();
        if (!it.hasNext()) {
            return o.c;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return i.q(next);
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            arrayList.add(next);
            if (!it.hasNext()) {
                return arrayList;
            }
            next = it.next();
        }
    }
}
