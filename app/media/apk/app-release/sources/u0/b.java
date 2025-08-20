package u0;

import android.os.IBinder;
import android.os.IInterface;
import java.lang.reflect.Field;
import q.c0;
/* loaded from: classes.dex */
public final class b extends x0.a implements a {

    /* renamed from: b  reason: collision with root package name */
    public final Object f2992b;

    public b(Object obj) {
        super("com.google.android.gms.dynamic.IObjectWrapper", 0);
        this.f2992b = obj;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [w0.a, u0.a] */
    public static a b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
        if (queryLocalInterface instanceof a) {
            return (a) queryLocalInterface;
        }
        return new w0.a(iBinder, "com.google.android.gms.dynamic.IObjectWrapper", 1);
    }

    public static Object c(a aVar) {
        if (aVar instanceof b) {
            return ((b) aVar).f2992b;
        }
        IBinder asBinder = aVar.asBinder();
        Field[] declaredFields = asBinder.getClass().getDeclaredFields();
        Field field = null;
        int i5 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i5++;
                field = field2;
            }
        }
        if (i5 == 1) {
            t0.a.k(field);
            if (!field.isAccessible()) {
                field.setAccessible(true);
                try {
                    return field.get(asBinder);
                } catch (IllegalAccessException e6) {
                    throw new IllegalArgumentException("Could not access the field in remoteBinder.", e6);
                } catch (NullPointerException e7) {
                    throw new IllegalArgumentException("Binder object is null.", e7);
                }
            }
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        throw new IllegalArgumentException(c0.c("Unexpected number of IObjectWrapper declared fields: ", declaredFields.length));
    }
}
