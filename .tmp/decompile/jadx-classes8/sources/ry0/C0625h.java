package ry0;

import IZ.V;
import Kp.b;
import N20.c;
import android.net.Uri;
import android.os.Build;
import com.kakao.talk.db.model.Friend;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.C0710j;
import ry0.C0989d;
import ry0.C1077b;
import yP.d;

/* JADX INFO: renamed from: Ep.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CommerceGiftManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0015\u001a\u00020\u00142\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u0011¢\u0006\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001b\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001d\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u001e\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u001a¨\u0006\u001f"}, d2 = {"LEp/h;", "", "<init>", "()V", "", "e", "()Z", "", "Lcom/kakao/talk/db/model/Friend;", "friends", "Lorg/json/JSONArray;", "i", "(Ljava/util/List;)Lorg/json/JSONArray;", "Landroid/net/Uri;", "uri", "f", "(Landroid/net/Uri;)Z", "", "", "params", "", "g", "(Ljava/util/Map;)[B", "b", "Lkotlin/Lazy;", "d", "()Ljava/lang/String;", "talkBuild", "c", "sessionInfoValue", "agentValue", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0625h {
    public static final C0625h a = new C0625h();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Lazy talkBuild = LazyKt__LazyJVMKt.b(new Function0() { // from class: Ep.g
        public final Object invoke() {
            return C0625h.h();
        }
    });
    public static final int c = 8;

    @JvmStatic
    public static final boolean e() {
        return C0989d.a(b.a).i();
    }

    public static final String h() {
        String str = Build.DISPLAY;
        Intrinsics.i(str, "DISPLAY");
        return new Regex("\\s").l(str, "-");
    }

    @JvmStatic
    public static final JSONArray i(List<? extends Friend> friends) throws JSONException {
        Intrinsics.j(friends, "friends");
        JSONArray jSONArray = new JSONArray();
        for (Friend friend : friends) {
            if (friend != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("user_id", String.valueOf(friend.getId()));
                jSONObject.put("serviceUserId", String.valueOf(friend.getId()));
                jSONObject.put("type", friend.getType().getValue());
                jSONArray.put(jSONObject);
            }
        }
        return jSONArray;
    }

    public final String b() {
        int i = Build.VERSION.SDK_INT;
        String strX = V.a.x();
        String strA = i50.b.a(i50.b.a);
        String strD = d();
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String str = String.format(Locale.US, "android.%s:%s:%s:%s:%s", Arrays.copyOf(new Object[]{Integer.valueOf(i), "26.2.1", strX, strA, strD}, 5));
        Intrinsics.i(str, "format(...)");
        return C1077b.g(str);
    }

    public final String c() {
        return (String) d.a.f().values().iterator().next();
    }

    public final String d() {
        return (String) talkBuild.getValue();
    }

    public final boolean f(Uri uri) {
        Intrinsics.j(uri, "uri");
        return c.g(uri.toString(), new String[]{C0710j.X, C0710j.Y, C0710j.Z, C0710j.a0});
    }

    public final byte[] g(Map<String, String> params) {
        Set<String> setKeySet;
        StringBuilder sb = new StringBuilder();
        if (params != null && (setKeySet = params.keySet()) != null) {
            for (String str : setKeySet) {
                String str2 = params.get(str);
                if (str2 != null) {
                    sb.append("&");
                    sb.append(str);
                    sb.append("=");
                    sb.append(URLEncoder.encode(str2, "UTF-8"));
                }
            }
        }
        String strSubstring = sb.toString().substring(1);
        Intrinsics.i(strSubstring, "substring(...)");
        byte[] bytes = strSubstring.getBytes(Charsets.b);
        Intrinsics.i(bytes, "getBytes(...)");
        return bytes;
    }
}
