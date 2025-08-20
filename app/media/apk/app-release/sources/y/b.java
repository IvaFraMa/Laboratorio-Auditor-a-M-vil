package y;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public final g.b f4238a;

    /* renamed from: b  reason: collision with root package name */
    public final g.b f4239b;
    public final g.b c;

    public b(g.b bVar, g.b bVar2, g.b bVar3) {
        this.f4238a = bVar;
        this.f4239b = bVar2;
        this.c = bVar3;
    }

    public abstract c a();

    public final Class b(Class cls) {
        String name = cls.getName();
        g.b bVar = this.c;
        Class cls2 = (Class) bVar.getOrDefault(name, null);
        if (cls2 == null) {
            Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
            bVar.put(cls.getName(), cls3);
            return cls3;
        }
        return cls2;
    }

    public final Method c(String str) {
        g.b bVar = this.f4238a;
        Method method = (Method) bVar.getOrDefault(str, null);
        if (method == null) {
            System.currentTimeMillis();
            Method declaredMethod = Class.forName(str, true, b.class.getClassLoader()).getDeclaredMethod("read", b.class);
            bVar.put(str, declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    public final Method d(Class cls) {
        String name = cls.getName();
        g.b bVar = this.f4239b;
        Method method = (Method) bVar.getOrDefault(name, null);
        if (method == null) {
            Class b6 = b(cls);
            System.currentTimeMillis();
            Method declaredMethod = b6.getDeclaredMethod("write", cls, b.class);
            bVar.put(cls.getName(), declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    public abstract boolean e(int i5);

    public final Parcelable f(Parcelable parcelable, int i5) {
        if (!e(i5)) {
            return parcelable;
        }
        return ((c) this).f4241e.readParcelable(c.class.getClassLoader());
    }

    public final d g() {
        String readString = ((c) this).f4241e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (d) c(readString).invoke(null, a());
        } catch (ClassNotFoundException e6) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e6);
        } catch (IllegalAccessException e7) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e7);
        } catch (NoSuchMethodException e8) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e8);
        } catch (InvocationTargetException e9) {
            if (e9.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e9.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e9);
        }
    }

    public abstract void h(int i5);

    public final void i(d dVar) {
        if (dVar == null) {
            ((c) this).f4241e.writeString(null);
            return;
        }
        try {
            ((c) this).f4241e.writeString(b(dVar.getClass()).getName());
            c a6 = a();
            try {
                d(dVar.getClass()).invoke(null, dVar, a6);
                int i5 = a6.f4245i;
                if (i5 >= 0) {
                    int i6 = a6.f4240d.get(i5);
                    Parcel parcel = a6.f4241e;
                    int dataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i6);
                    parcel.writeInt(dataPosition - i6);
                    parcel.setDataPosition(dataPosition);
                }
            } catch (ClassNotFoundException e6) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e6);
            } catch (IllegalAccessException e7) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e7);
            } catch (NoSuchMethodException e8) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e8);
            } catch (InvocationTargetException e9) {
                if (e9.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e9.getCause());
                }
                throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e9);
            }
        } catch (ClassNotFoundException e10) {
            throw new RuntimeException(dVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e10);
        }
    }
}
