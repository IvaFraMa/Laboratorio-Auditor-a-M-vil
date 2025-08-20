package i3;
/* loaded from: classes.dex */
public enum d {
    /* JADX INFO: Fake field, exist only in values array */
    EF7("Brightness.light"),
    /* JADX INFO: Fake field, exist only in values array */
    EF17("Brightness.dark");
    
    public final String c;

    d(String str) {
        this.c = str;
    }

    public static d a(String str) {
        d[] values;
        for (d dVar : values()) {
            if (dVar.c.equals(str)) {
                return dVar;
            }
        }
        throw new NoSuchFieldException(a2.l.m("No such Brightness: ", str));
    }
}
