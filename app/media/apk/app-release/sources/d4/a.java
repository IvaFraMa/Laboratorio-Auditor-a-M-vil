package d4;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class a {
    public static final a c;

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ a[] f1000d;
    /* JADX INFO: Fake field, exist only in values array */
    a EF0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Enum, d4.a] */
    static {
        Enum r02 = new Enum("BLOCKING", 0);
        Enum r12 = new Enum("FUTURE", 1);
        ?? r32 = new Enum("ASYNC", 2);
        c = r32;
        f1000d = new a[]{r02, r12, r32};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f1000d.clone();
    }
}
