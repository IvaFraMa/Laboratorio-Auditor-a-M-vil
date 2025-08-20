package z3;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final class j implements InvocationHandler {

    /* renamed from: a  reason: collision with root package name */
    public final List f4636a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f4637b;
    public String c;

    public j(ArrayList arrayList) {
        this.f4636a = arrayList;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        Object obj2;
        String name = method.getName();
        Class<?> returnType = method.getReturnType();
        if (objArr == null) {
            objArr = n.f4652a;
        }
        if (name.equals("supports") && Boolean.TYPE == returnType) {
            return Boolean.TRUE;
        }
        if (name.equals("unsupported") && Void.TYPE == returnType) {
            this.f4637b = true;
            return null;
        }
        boolean equals = name.equals("protocols");
        List list = this.f4636a;
        if (equals && objArr.length == 0) {
            return list;
        }
        if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1) {
            Object obj3 = objArr[0];
            if (obj3 instanceof List) {
                List list2 = (List) obj3;
                int size = list2.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size) {
                        obj2 = list.get(0);
                        break;
                    } else if (list.contains(list2.get(i5))) {
                        obj2 = list2.get(i5);
                        break;
                    } else {
                        i5++;
                    }
                }
                String str = (String) obj2;
                this.c = str;
                return str;
            }
        }
        if ((name.equals("protocolSelected") || name.equals("selected")) && objArr.length == 1) {
            this.c = (String) objArr[0];
            return null;
        }
        return method.invoke(this, objArr);
    }
}
