package z3;
/* loaded from: classes.dex */
public enum l {
    f4641d("http/1.0"),
    f4642e("http/1.1"),
    f4643f("spdy/3.1"),
    f4644g("h2");
    
    public final String c;

    l(String str) {
        this.c = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.c;
    }
}
