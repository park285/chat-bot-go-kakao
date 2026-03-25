package ry0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: gs.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatLogVersion.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R$\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR$\u0010\u0014\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\b\u001a\u0004\b\u0012\u0010\t\"\u0004\b\u0013\u0010\u000bR$\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\b\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u000b¨\u0006\u0019"}, d2 = {"Lgs/a;", "", "Lorg/json/JSONObject;", "json", "<init>", "(Lorg/json/JSONObject;)V", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "setAnd", "(Ljava/lang/String;)V", "and", "b", "getIos", "setIos", "ios", "c", "getMac", "setMac", "mac", "d", "getWin", "setWin", "win", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2540a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public String and;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String ios;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String mac;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public String win;

    public C2540a(JSONObject jSONObject) {
        Intrinsics.j(jSONObject, "json");
        try {
            this.and = jSONObject.getString("and");
            this.ios = jSONObject.getString("ios");
            this.mac = jSONObject.getString("mac");
            this.win = jSONObject.getString("win");
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAnd() {
        return this.and;
    }
}
