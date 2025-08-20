package v3;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class f2 {
    public static final f2 c;

    /* renamed from: d  reason: collision with root package name */
    public static final f2 f3191d;

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ f2[] f3192e;
    /* JADX INFO: Fake field, exist only in values array */
    f2 EF0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, v3.f2] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Enum, v3.f2] */
    static {
        Enum r02 = new Enum("FAKE", 0);
        ?? r12 = new Enum("MTLS", 1);
        c = r12;
        ?? r32 = new Enum("CUSTOM_MANAGERS", 2);
        f3191d = r32;
        f3192e = new f2[]{r02, r12, r32};
    }

    public static f2 valueOf(String str) {
        return (f2) Enum.valueOf(f2.class, str);
    }

    public static f2[] values() {
        return (f2[]) f3192e.clone();
    }
}
