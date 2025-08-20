package e2;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import u1.b1;
import u1.h1;
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final Class f1078a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f1079b;
    public final HashMap c;

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f1080d;

    /* renamed from: e  reason: collision with root package name */
    public final HashMap f1081e;

    /* renamed from: f  reason: collision with root package name */
    public final HashSet f1082f;

    /* renamed from: g  reason: collision with root package name */
    public final HashSet f1083g;

    /* JADX WARN: Code restructure failed: missing block: B:118:0x028f, code lost:
        if (r5 != r19) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x02b4, code lost:
        throw new java.lang.RuntimeException("Class " + r19.getName() + " has multiple setter overloads with name " + r15.getName());
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x02ed, code lost:
        throw new java.lang.RuntimeException("Found conflicting setters with name: " + r15.getName() + " (conflicts with " + r3.getName() + " defined on " + r3.getDeclaringClass().getName() + ")");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public j(java.lang.Class r19) {
        /*
            Method dump skipped, instructions count: 977
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e2.j.<init>(java.lang.Class):void");
    }

    public static String b(AccessibleObject accessibleObject) {
        if (accessibleObject.isAnnotationPresent(b1.class)) {
            return ((b1) accessibleObject.getAnnotation(b1.class)).value();
        }
        return null;
    }

    public static void d(String str, String str2, Class cls) {
        if (cls == String.class || cls == u1.o.class) {
            return;
        }
        throw new IllegalArgumentException(str + " is annotated with @DocumentId but " + str2 + " " + cls + " instead of String or DocumentReference.");
    }

    public static boolean e(Method method, Method method2) {
        l.a("Expected override from a base class", method.getDeclaringClass().isAssignableFrom(method2.getDeclaringClass()));
        Class<?> returnType = method.getReturnType();
        Class cls = Void.TYPE;
        l.a("Expected void return type", returnType.equals(cls));
        l.a("Expected void return type", method2.getReturnType().equals(cls));
        Class<?>[] parameterTypes = method.getParameterTypes();
        Class<?>[] parameterTypes2 = method2.getParameterTypes();
        l.a("Expected exactly one parameter", parameterTypes.length == 1);
        l.a("Expected exactly one parameter", parameterTypes2.length == 1);
        return method.getName().equals(method2.getName()) && parameterTypes[0].equals(parameterTypes2[0]);
    }

    public static String f(Method method) {
        String b6 = b(method);
        if (b6 == null) {
            String name = method.getName();
            String[] strArr = {"get", "set", "is"};
            String str = null;
            for (int i5 = 0; i5 < 3; i5++) {
                String str2 = strArr[i5];
                if (name.startsWith(str2)) {
                    str = str2;
                }
            }
            if (str != null) {
                char[] charArray = name.substring(str.length()).toCharArray();
                for (int i6 = 0; i6 < charArray.length && Character.isUpperCase(charArray[i6]); i6++) {
                    charArray[i6] = Character.toLowerCase(charArray[i6]);
                }
                return new String(charArray);
            }
            throw new IllegalArgumentException(a2.l.m("Unknown Bean prefix for method: ", name));
        }
        return b6;
    }

    public final void a(String str) {
        Locale locale = Locale.US;
        String str2 = (String) this.f1079b.put(str.toLowerCase(locale), str);
        if (str2 == null || str.equals(str2)) {
            return;
        }
        throw new RuntimeException("Found two getters or fields with conflicting case sensitivity for property: " + str.toLowerCase(locale));
    }

    public final void c(Field field) {
        if (field.isAnnotationPresent(h1.class)) {
            Class<?> type = field.getType();
            if (type != Date.class && type != l1.p.class) {
                throw new IllegalArgumentException("Field " + field.getName() + " is annotated with @ServerTimestamp but is " + type + " instead of Date or Timestamp.");
            }
            String b6 = b(field);
            if (b6 == null) {
                b6 = field.getName();
            }
            this.f1082f.add(b6);
        }
        if (field.isAnnotationPresent(u1.j.class)) {
            d("Field", "is", field.getType());
            String b7 = b(field);
            if (b7 == null) {
                b7 = field.getName();
            }
            this.f1083g.add(b7);
        }
    }
}
