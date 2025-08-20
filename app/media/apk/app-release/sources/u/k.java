package u;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Objects;
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    public final int f2985a;

    /* renamed from: b  reason: collision with root package name */
    public final int f2986b;
    public final long c;

    /* renamed from: d  reason: collision with root package name */
    public final long f2987d;

    public k(int i5, int i6, long j5, long j6) {
        this.f2985a = i5;
        this.f2986b = i6;
        this.c = j5;
        this.f2987d = j6;
    }

    public static k a(File file) {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            k kVar = new k(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return kVar;
        } catch (Throwable th) {
            try {
                dataInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void b(File file) {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f2985a);
            dataOutputStream.writeInt(this.f2986b);
            dataOutputStream.writeLong(this.c);
            dataOutputStream.writeLong(this.f2987d);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f2986b == kVar.f2986b && this.c == kVar.c && this.f2985a == kVar.f2985a && this.f2987d == kVar.f2987d;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f2986b), Long.valueOf(this.c), Integer.valueOf(this.f2985a), Long.valueOf(this.f2987d));
    }
}
