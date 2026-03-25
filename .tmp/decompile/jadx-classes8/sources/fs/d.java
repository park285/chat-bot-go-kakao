package fs;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: JSONObjectEx.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\"\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ \u0010\r\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\fH\u0086\u0002¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u0010\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u000fH\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0013\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0012H\u0086\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\"\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0015H\u0086\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0006¨\u0006\u0019"}, d2 = {"Lfs/d;", "Lorg/json/JSONObject;", "<init>", "()V", "", "json", "(Ljava/lang/String;)V", "key", "value", "", "e", "(Ljava/lang/String;Ljava/lang/String;)V", "", "f", "(Ljava/lang/String;Z)V", "", "b", "(Ljava/lang/String;I)V", "", "c", "(Ljava/lang/String;J)V", "", "d", "(Ljava/lang/String;Ljava/lang/Object;)V", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class d extends JSONObject {
    public d() {
    }

    public final void a(String key) {
        Intrinsics.j(key, "key");
        remove(key);
    }

    public final void b(String key, int value) {
        Intrinsics.j(key, "key");
        try {
            put(key, value);
        } catch (JSONException unused) {
        }
    }

    public final void c(String key, long value) {
        Intrinsics.j(key, "key");
        try {
            put(key, value);
        } catch (JSONException unused) {
        }
    }

    public final void d(String key, Object value) {
        Intrinsics.j(key, "key");
        try {
            put(key, value);
        } catch (JSONException unused) {
        }
    }

    public final void e(String key, String value) {
        Intrinsics.j(key, "key");
        try {
            put(key, value);
        } catch (JSONException unused) {
        }
    }

    public final void f(String key, boolean value) {
        Intrinsics.j(key, "key");
        try {
            put(key, value);
        } catch (JSONException unused) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String str) {
        super(str);
        Intrinsics.j(str, "json");
    }
}
