package x3;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class f1 {
    public static final f1 c;

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ f1[] f3706d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, x3.f1] */
    static {
        ?? r02 = new Enum("INSTANCE", 0);
        c = r02;
        f3706d = new f1[]{r02};
    }

    public static f1 valueOf(String str) {
        return (f1) Enum.valueOf(f1.class, str);
    }

    public static f1[] values() {
        return (f1[]) f3706d.clone();
    }
}
