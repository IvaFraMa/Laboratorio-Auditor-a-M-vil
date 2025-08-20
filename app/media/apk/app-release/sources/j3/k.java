package j3;

import java.nio.ByteBuffer;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
/* loaded from: classes.dex */
public final class k implements l, p {

    /* renamed from: a  reason: collision with root package name */
    public static final k f1841a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final k f1842b = new Object();

    @Override // j3.l
    public Object a(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        try {
            t.f1850b.getClass();
            JSONTokener jSONTokener = new JSONTokener(t.b(byteBuffer));
            Object nextValue = jSONTokener.nextValue();
            if (jSONTokener.more()) {
                throw new IllegalArgumentException("Invalid JSON");
            }
            return nextValue;
        } catch (JSONException e6) {
            throw new IllegalArgumentException("Invalid JSON", e6);
        }
    }

    @Override // j3.p
    public ByteBuffer b(m mVar) {
        String obj;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", mVar.f1844b);
            jSONObject.put("args", h4.i.B(mVar.c));
            Object B = h4.i.B(jSONObject);
            if (B instanceof String) {
                t tVar = t.f1850b;
                obj = JSONObject.quote((String) B);
                tVar.getClass();
            } else {
                t tVar2 = t.f1850b;
                obj = B.toString();
                tVar2.getClass();
            }
            return t.d(obj);
        } catch (JSONException e6) {
            throw new IllegalArgumentException("Invalid JSON", e6);
        }
    }

    @Override // j3.l
    public ByteBuffer c(Object obj) {
        t tVar;
        String obj2;
        if (obj == null) {
            return null;
        }
        Object B = h4.i.B(obj);
        if (B instanceof String) {
            tVar = t.f1850b;
            obj2 = JSONObject.quote((String) B);
        } else {
            tVar = t.f1850b;
            obj2 = B.toString();
        }
        tVar.getClass();
        return t.d(obj2);
    }

    @Override // j3.p
    public ByteBuffer d(Object obj) {
        t tVar;
        String obj2;
        JSONArray put = new JSONArray().put(h4.i.B(obj));
        if (put == null) {
            return null;
        }
        Object B = h4.i.B(put);
        if (B instanceof String) {
            tVar = t.f1850b;
            obj2 = JSONObject.quote((String) B);
        } else {
            tVar = t.f1850b;
            obj2 = B.toString();
        }
        tVar.getClass();
        return t.d(obj2);
    }

    @Override // j3.p
    public m e(ByteBuffer byteBuffer) {
        Object nextValue;
        Object obj = null;
        if (byteBuffer == null) {
            nextValue = null;
        } else {
            try {
                try {
                    t.f1850b.getClass();
                    JSONTokener jSONTokener = new JSONTokener(t.b(byteBuffer));
                    nextValue = jSONTokener.nextValue();
                    if (jSONTokener.more()) {
                        throw new IllegalArgumentException("Invalid JSON");
                    }
                } catch (JSONException e6) {
                    throw new IllegalArgumentException("Invalid JSON", e6);
                }
            } catch (JSONException e7) {
                throw new IllegalArgumentException("Invalid JSON", e7);
            }
        }
        if (nextValue instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) nextValue;
            Object obj2 = jSONObject.get("method");
            Object opt = jSONObject.opt("args");
            if (opt != JSONObject.NULL) {
                obj = opt;
            }
            if (obj2 instanceof String) {
                return new m(0, obj, (String) obj2);
            }
        }
        throw new IllegalArgumentException("Invalid method call: " + nextValue);
    }

    @Override // j3.p
    public Object f(ByteBuffer byteBuffer) {
        Object nextValue;
        Object obj = null;
        if (byteBuffer == null) {
            nextValue = null;
        } else {
            try {
                try {
                    t.f1850b.getClass();
                    JSONTokener jSONTokener = new JSONTokener(t.b(byteBuffer));
                    nextValue = jSONTokener.nextValue();
                    if (jSONTokener.more()) {
                        throw new IllegalArgumentException("Invalid JSON");
                    }
                } catch (JSONException e6) {
                    throw new IllegalArgumentException("Invalid JSON", e6);
                }
            } catch (JSONException e7) {
                throw new IllegalArgumentException("Invalid JSON", e7);
            }
        }
        if (nextValue instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) nextValue;
            if (jSONArray.length() == 1) {
                Object opt = jSONArray.opt(0);
                if (opt == JSONObject.NULL) {
                    return null;
                }
                return opt;
            } else if (jSONArray.length() == 3) {
                Object obj2 = jSONArray.get(0);
                Object opt2 = jSONArray.opt(1);
                Object obj3 = JSONObject.NULL;
                if (opt2 == obj3) {
                    opt2 = null;
                }
                Object opt3 = jSONArray.opt(2);
                if (opt3 != obj3) {
                    obj = opt3;
                }
                if ((obj2 instanceof String) && (opt2 == null || (opt2 instanceof String))) {
                    throw new j((String) obj2, (String) opt2, obj);
                }
            }
        }
        throw new IllegalArgumentException("Invalid envelope: " + nextValue);
    }

    @Override // j3.p
    public ByteBuffer g(String str, String str2) {
        t tVar;
        String obj;
        JSONArray put = new JSONArray().put("error").put(h4.i.B(str)).put(h4.i.B(null)).put(h4.i.B(str2));
        if (put == null) {
            return null;
        }
        Object B = h4.i.B(put);
        if (B instanceof String) {
            tVar = t.f1850b;
            obj = JSONObject.quote((String) B);
        } else {
            tVar = t.f1850b;
            obj = B.toString();
        }
        tVar.getClass();
        return t.d(obj);
    }

    @Override // j3.p
    public ByteBuffer h(String str, String str2, Object obj) {
        t tVar;
        String obj2;
        JSONArray put = new JSONArray().put(str).put(h4.i.B(str2)).put(h4.i.B(obj));
        if (put == null) {
            return null;
        }
        Object B = h4.i.B(put);
        if (B instanceof String) {
            tVar = t.f1850b;
            obj2 = JSONObject.quote((String) B);
        } else {
            tVar = t.f1850b;
            obj2 = B.toString();
        }
        tVar.getClass();
        return t.d(obj2);
    }
}
