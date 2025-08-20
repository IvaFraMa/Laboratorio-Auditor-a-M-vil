package a0;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import p4.l;
import q4.n;
/* loaded from: classes.dex */
public final class c implements InvocationHandler {

    /* renamed from: a  reason: collision with root package name */
    public final u4.b f5a;

    /* renamed from: b  reason: collision with root package name */
    public final l f6b;

    public c(q4.d dVar, f0.b bVar) {
        this.f5a = dVar;
        this.f6b = bVar;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        Class cls;
        boolean isInstance;
        String str;
        h4.i.g(obj, "obj");
        h4.i.g(method, "method");
        boolean b6 = h4.i.b(method.getName(), "accept");
        l lVar = this.f6b;
        boolean z5 = false;
        if (b6 && objArr != null && objArr.length == 1) {
            Object obj2 = objArr[0];
            u4.b bVar = this.f5a;
            h4.i.g(bVar, "<this>");
            Class cls2 = ((q4.d) bVar).f2592a;
            h4.i.g(cls2, "jClass");
            Map map = q4.d.f2590b;
            h4.i.e(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
            Integer num = (Integer) map.get(cls2);
            if (num != null) {
                isInstance = z3.d.J(num.intValue(), obj2);
            } else {
                if (cls2.isPrimitive()) {
                    cls = h4.i.m(n.a(cls2));
                } else {
                    cls = cls2;
                }
                isInstance = cls.isInstance(obj2);
            }
            if (!isInstance) {
                StringBuilder sb = new StringBuilder("Value cannot be cast to ");
                String str2 = null;
                if (!cls2.isAnonymousClass() && !cls2.isLocalClass()) {
                    boolean isArray = cls2.isArray();
                    HashMap hashMap = q4.d.c;
                    if (isArray) {
                        Class<?> componentType = cls2.getComponentType();
                        if (componentType.isPrimitive() && (str = (String) hashMap.get(componentType.getName())) != null) {
                            str2 = str.concat("Array");
                        }
                        if (str2 == null) {
                            str2 = "kotlin.Array";
                        }
                    } else {
                        str2 = (String) hashMap.get(cls2.getName());
                        if (str2 == null) {
                            str2 = cls2.getCanonicalName();
                        }
                    }
                }
                sb.append(str2);
                throw new ClassCastException(sb.toString());
            }
            h4.i.e(obj2, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
            lVar.h(obj2);
            return g4.i.f1357a;
        } else if (h4.i.b(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1) {
            if (obj == objArr[0]) {
                z5 = true;
            }
            return Boolean.valueOf(z5);
        } else if (h4.i.b(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null) {
            return Integer.valueOf(lVar.hashCode());
        } else {
            if (h4.i.b(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null) {
                return lVar.toString();
            }
            throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
        }
    }
}
