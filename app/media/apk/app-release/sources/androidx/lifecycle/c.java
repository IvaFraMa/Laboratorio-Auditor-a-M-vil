package androidx.lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public final class c {
    public static final c c = new c();

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f261a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f262b = new HashMap();

    public static void c(HashMap hashMap, b bVar, k kVar, Class cls) {
        k kVar2 = (k) hashMap.get(bVar);
        if (kVar2 == null || kVar == kVar2) {
            if (kVar2 == null) {
                hashMap.put(bVar, kVar);
                return;
            }
            return;
        }
        Method method = bVar.f252b;
        throw new IllegalArgumentException("Method " + method.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + kVar2 + ", new value " + kVar);
    }

    public final a a(Class cls, Method[] methodArr) {
        int i5;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        if (superclass != null) {
            hashMap.putAll(b(superclass).f249b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry entry : b(cls2).f249b.entrySet()) {
                c(hashMap, (b) entry.getKey(), (k) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e6) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e6);
            }
        }
        boolean z5 = false;
        for (Method method : methodArr) {
            w wVar = (w) method.getAnnotation(w.class);
            if (wVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length > 0) {
                    if (r.class.isAssignableFrom(parameterTypes[0])) {
                        i5 = 1;
                    } else {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                } else {
                    i5 = 0;
                }
                k value = wVar.value();
                if (parameterTypes.length > 1) {
                    if (k.class.isAssignableFrom(parameterTypes[1])) {
                        if (value == k.ON_ANY) {
                            i5 = 2;
                        } else {
                            throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                        }
                    } else {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                }
                if (parameterTypes.length <= 2) {
                    c(hashMap, new b(i5, method), value, cls);
                    z5 = true;
                } else {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
            }
        }
        a aVar = new a(hashMap);
        this.f261a.put(cls, aVar);
        this.f262b.put(cls, Boolean.valueOf(z5));
        return aVar;
    }

    public final a b(Class cls) {
        a aVar = (a) this.f261a.get(cls);
        return aVar != null ? aVar : a(cls, null);
    }
}
