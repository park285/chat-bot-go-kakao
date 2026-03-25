package mn;

import Lp.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ProfileAttachment.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001B5\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u001c\u001a\u0004\b\u0016\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001c\u001a\u0004\b\u0011\u0010\u001d\"\u0004\b \u0010\u001f¨\u0006!"}, d2 = {"Lmn/a;", "", "", "accountId", "userId", "", "nickName", "LLp/d;", "userType", "accessPermit", "<init>", "(JJLjava/lang/String;LLp/d;Ljava/lang/String;)V", "Lorg/json/JSONObject;", "obj", "(Lorg/json/JSONObject;)V", "g", "()Lorg/json/JSONObject;", "a", "J", "b", "()J", "d", "c", "LLp/d;", "e", "()LLp/d;", "setUserType", "(LLp/d;)V", "Ljava/lang/String;", "()Ljava/lang/String;", "f", "(Ljava/lang/String;)V", "setAccessPermit", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long accountId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long userId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public d userType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public String nickName;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public String accessPermit;

    public a(long j, long j2, String str, d dVar, String str2) {
        Intrinsics.j(dVar, "userType");
        this.accountId = j;
        this.userId = j2;
        this.nickName = str;
        this.userType = dVar;
        this.accessPermit = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAccessPermit() {
        return this.accessPermit;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getAccountId() {
        return this.accountId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getNickName() {
        return this.nickName;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final d getUserType() {
        return this.userType;
    }

    public final void f(String str) {
        this.nickName = str;
    }

    public final JSONObject g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("accountId", this.accountId);
            jSONObject.put("userId", this.userId);
            jSONObject.put("nickName", this.nickName);
            jSONObject.put("userType", this.userType.getValue());
            jSONObject.put("accessPermit", this.accessPermit);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public a(JSONObject jSONObject) {
        Intrinsics.j(jSONObject, "obj");
        this.accountId = jSONObject.optLong("accountId");
        this.userId = jSONObject.optLong("userId");
        this.nickName = jSONObject.optString("nickName");
        this.userType = d.INSTANCE.a(jSONObject.optInt("userType"));
        this.accessPermit = jSONObject.optString("accessPermit");
    }
}
