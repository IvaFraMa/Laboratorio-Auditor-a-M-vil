package e2;

import android.net.Uri;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import u1.n1;
import u1.o0;
import u1.z;
/* loaded from: classes.dex */
public abstract class l {

    /* renamed from: a  reason: collision with root package name */
    public static final ConcurrentHashMap f1087a = new ConcurrentHashMap();

    public static void a(String str, boolean z5) {
        if (z5) {
            return;
        }
        throw new RuntimeException("Hard assert failed: ".concat(str));
    }

    public static Object b(Object obj, k kVar) {
        Object obj2;
        Object b6;
        int i5 = kVar.f1085a;
        if (i5 <= 500) {
            if (obj == null) {
                return null;
            }
            if (obj instanceof Number) {
                if (!(obj instanceof Long) && !(obj instanceof Integer) && !(obj instanceof Double) && !(obj instanceof Float)) {
                    throw c(kVar, String.format("Numbers of type %s are not supported, please use an int, long, float or double", obj.getClass().getSimpleName()));
                }
                return obj;
            } else if (obj instanceof String) {
                return obj;
            } else {
                if (obj instanceof Boolean) {
                    return obj;
                }
                if (!(obj instanceof Character)) {
                    if (obj instanceof Map) {
                        HashMap hashMap = new HashMap();
                        for (Map.Entry entry : ((Map) obj).entrySet()) {
                            Object key = entry.getKey();
                            if (key instanceof String) {
                                String str = (String) key;
                                hashMap.put(str, b(entry.getValue(), new k(kVar, str, i5 + 1)));
                            } else {
                                throw c(kVar, "Maps with non-string keys are not supported");
                            }
                        }
                        return hashMap;
                    } else if (obj instanceof Collection) {
                        if (obj instanceof List) {
                            List list = (List) obj;
                            ArrayList arrayList = new ArrayList(list.size());
                            for (int i6 = 0; i6 < list.size(); i6++) {
                                Object obj3 = list.get(i6);
                                arrayList.add(b(obj3, new k(kVar, "[" + i6 + "]", i5 + 1)));
                            }
                            return arrayList;
                        }
                        throw c(kVar, "Serializing Collections is not supported, please use Lists instead");
                    } else if (!obj.getClass().isArray()) {
                        if (obj instanceof Enum) {
                            String name = ((Enum) obj).name();
                            try {
                                Field field = obj.getClass().getField(name);
                                String b7 = j.b(field);
                                if (b7 == null) {
                                    return field.getName();
                                }
                                return b7;
                            } catch (NoSuchFieldException unused) {
                                return name;
                            }
                        } else if (!(obj instanceof Date) && !(obj instanceof l1.p) && !(obj instanceof o0) && !(obj instanceof u1.g) && !(obj instanceof u1.o) && !(obj instanceof z) && !(obj instanceof n1)) {
                            if (!(obj instanceof Uri) && !(obj instanceof URI) && !(obj instanceof URL)) {
                                Class<?> cls = obj.getClass();
                                ConcurrentHashMap concurrentHashMap = f1087a;
                                j jVar = (j) concurrentHashMap.get(cls);
                                if (jVar == null) {
                                    jVar = new j(cls);
                                    concurrentHashMap.put(cls, jVar);
                                }
                                Class<?> cls2 = obj.getClass();
                                Class cls3 = jVar.f1078a;
                                if (cls3.isAssignableFrom(cls2)) {
                                    HashMap hashMap2 = new HashMap();
                                    for (String str2 : jVar.f1079b.values()) {
                                        if (!jVar.f1083g.contains(str2)) {
                                            HashMap hashMap3 = jVar.c;
                                            if (hashMap3.containsKey(str2)) {
                                                try {
                                                    obj2 = ((Method) hashMap3.get(str2)).invoke(obj, new Object[0]);
                                                } catch (IllegalAccessException e6) {
                                                    throw new RuntimeException(e6);
                                                } catch (InvocationTargetException e7) {
                                                    throw new RuntimeException(e7);
                                                }
                                            } else {
                                                Field field2 = (Field) jVar.f1081e.get(str2);
                                                if (field2 != null) {
                                                    try {
                                                        obj2 = field2.get(obj);
                                                    } catch (IllegalAccessException e8) {
                                                        throw new RuntimeException(e8);
                                                    }
                                                } else {
                                                    throw new IllegalStateException(a2.l.m("Bean property without field or getter: ", str2));
                                                }
                                            }
                                            if (jVar.f1082f.contains(str2) && obj2 == null) {
                                                b6 = z.f3104b;
                                            } else {
                                                b6 = b(obj2, new k(kVar, str2, i5 + 1));
                                            }
                                            hashMap2.put(str2, b6);
                                        }
                                    }
                                    return hashMap2;
                                }
                                throw new IllegalArgumentException("Can't serialize object of class " + obj.getClass() + " with BeanMapper for class " + cls3);
                            }
                            return obj.toString();
                        } else {
                            return obj;
                        }
                    } else {
                        throw c(kVar, "Serializing Arrays is not supported, please use Lists instead");
                    }
                }
                throw c(kVar, "Characters are not supported, please use Strings");
            }
        }
        throw c(kVar, "Exceeded maximum depth of 500, which likely indicates there's an object cycle");
    }

    public static IllegalArgumentException c(k kVar, String str) {
        String m5 = a2.l.m("Could not serialize object. ", str);
        if (kVar.f1085a > 0) {
            m5 = m5 + " (found in field '" + kVar.toString() + "')";
        }
        return new IllegalArgumentException(m5);
    }
}
