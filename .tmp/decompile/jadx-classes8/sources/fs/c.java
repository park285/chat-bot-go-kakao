package fs;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: JSONColumnMapper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Deprecated
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u000bJ\u000f\u0010\u001d\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000bR\u0018\u0010$\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010#R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010 R\u0016\u0010&\u001a\u0004\u0018\u00010\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010%¨\u0006'"}, d2 = {"Lfs/c;", "", "", "columnName", "<init>", "(Ljava/lang/String;)V", "key", "", "g", "(Ljava/lang/String;)Z", "b", "()Ljava/lang/String;", "v", "", "i", "f", "(Ljava/lang/String;)Ljava/lang/String;", "defaultValue", "c", "(Ljava/lang/String;Z)Z", "", "d", "(Ljava/lang/String;)I", "e", "(Ljava/lang/String;I)I", "value", "j", "(Ljava/lang/String;I)V", "toString", "h", "()V", "a", "Ljava/lang/String;", "getColumnName", "Lorg/json/JSONObject;", "Lorg/json/JSONObject;", "jv", "()Lorg/json/JSONObject;", "jV", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String columnName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public JSONObject jv;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String v;

    public c(String str) {
        Intrinsics.j(str, "columnName");
        this.columnName = str;
    }

    public final JSONObject a() {
        JSONObject jSONObject = this.jv;
        if (jSONObject != null) {
            return jSONObject;
        }
        synchronized (this) {
            h();
            Unit unit = Unit.a;
        }
        return this.jv;
    }

    public final String b() {
        return String.valueOf(a());
    }

    public final boolean c(String key, boolean defaultValue) {
        Intrinsics.j(key, "key");
        JSONObject jSONObjectA = a();
        if (jSONObjectA != null && jSONObjectA.has(key)) {
            try {
                return jSONObjectA.getBoolean(key);
            } catch (JSONException unused) {
            }
        }
        return defaultValue;
    }

    public final int d(String key) {
        Intrinsics.j(key, "key");
        return e(key, 0);
    }

    public final int e(String key, int defaultValue) {
        Intrinsics.j(key, "key");
        JSONObject jSONObjectA = a();
        if (jSONObjectA != null && jSONObjectA.has(key)) {
            try {
                return jSONObjectA.getInt(key);
            } catch (JSONException unused) {
            }
        }
        return defaultValue;
    }

    public final String f(String key) {
        Intrinsics.j(key, "key");
        JSONObject jSONObjectA = a();
        if (jSONObjectA == null || !jSONObjectA.has(key)) {
            return null;
        }
        try {
            return jSONObjectA.getString(key);
        } catch (JSONException unused) {
            return null;
        }
    }

    public final boolean g(String key) {
        JSONObject jSONObjectA = a();
        if (jSONObjectA != null) {
            return jSONObjectA.has(key);
        }
        return false;
    }

    public final void h() {
        JSONObject jSONObject;
        String str = this.v;
        if (str == null || str.length() == 0) {
            jSONObject = new JSONObject();
        } else {
            try {
                String str2 = this.v;
                if (str2 == null) {
                    str2 = "";
                }
                jSONObject = new JSONObject(str2);
            } catch (JSONException unused) {
                jSONObject = new JSONObject();
            }
        }
        this.jv = jSONObject;
    }

    public final synchronized void i(String v) {
        this.v = v;
        this.jv = null;
    }

    public final void j(String key, int value) {
        Intrinsics.j(key, "key");
        try {
            JSONObject jSONObjectA = a();
            if (jSONObjectA != null) {
                jSONObjectA.put(key, value);
            }
        } catch (JSONException unused) {
        }
    }

    public String toString() {
        return "JSONColumnMapper : " + b();
    }
}
