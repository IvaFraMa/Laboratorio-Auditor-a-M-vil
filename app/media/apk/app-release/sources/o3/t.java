package o3;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class t {
    public static final /* synthetic */ t[] c = {new Enum("ENABLE_INDEX_AUTO_CREATION", 0), new Enum("DISABLE_INDEX_AUTO_CREATION", 1), new Enum("DELETE_ALL_INDEXES", 2)};
    /* JADX INFO: Fake field, exist only in values array */
    t EF5;

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) c.clone();
    }
}
