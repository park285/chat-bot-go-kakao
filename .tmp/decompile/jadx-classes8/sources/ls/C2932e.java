package ls;

import cq.ChatMeta;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: ls.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatCecallMeta.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007B\u0011\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\b¢\u0006\u0004\b\u0003\u0010\tJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010 \u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR$\u0010&\u001a\u00020!2\u0006\u0010\u001b\u001a\u00020!8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R$\u0010)\u001a\u00020!2\u0006\u0010\u001b\u001a\u00020!8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010%R$\u0010,\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00158\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000f\u0010*\u001a\u0004\b+\u0010\u0017R0\u00102\u001a\b\u0012\u0004\u0012\u00020\u00150-2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00150-8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R$\u00108\u001a\u0002032\u0006\u0010\u001b\u001a\u0002038\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R$\u0010;\u001a\u00020!2\u0006\u0010\u001b\u001a\u00020!8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b9\u0010#\u001a\u0004\b:\u0010%R$\u0010<\u001a\u0002032\u0006\u0010\u001b\u001a\u0002038\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b$\u00105\u001a\u0004\b.\u00107R$\u0010@\u001a\u00020=2\u0006\u0010\u001b\u001a\u00020=8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b(\u0010>\u001a\u0004\b4\u0010?R$\u0010A\u001a\u0002032\u0006\u0010\u001b\u001a\u0002038\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b+\u00105\u001a\u0004\b9\u00107R$\u0010C\u001a\u0002032\u0006\u0010\u001b\u001a\u0002038\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001e\u00105\u001a\u0004\bB\u00107R$\u0010E\u001a\u0002032\u0006\u0010\u001b\u001a\u0002038\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0019\u00105\u001a\u0004\bD\u00107¨\u0006F"}, d2 = {"Lls/e;", "Lls/v;", "meta", "<init>", "(Lls/e;)V", "Lorg/json/JSONObject;", "commonObj", "(Lorg/json/JSONObject;)V", "Lcq/e;", "(Lcq/e;)V", "", "isOn", "s", "(Z)Lls/e;", "object", "j", "(Lorg/json/JSONObject;)Lorg/json/JSONObject;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "r", "()V", "value", "g", "Z", "q", "()Z", "isLiveOn", "", "h", "Ljava/lang/String;", "n", "()Ljava/lang/String;", "csIP", "i", "o", "csIP6", "I", "p", "csPort", "", "k", "Ljava/util/List;", "getMultiPort", "()Ljava/util/List;", "multiPort", "", "l", "J", "getCdrInfo", "()J", "cdrInfo", "m", "getCdrToken", "cdrToken", "callId", "LnN/a;", "LnN/a;", "()LnN/a;", "callType", "callerId", "getStartTimeSec", "startTimeSec", "getUpdateTimeSec", "updateTimeSec", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2932e extends v {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean isLiveOn;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public String csIP;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public String csIP6;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int csPort;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public List<Integer> multiPort;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public long cdrInfo;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public String cdrToken;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public long callId;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public nN.a callType;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public long callerId;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public long startTimeSec;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public long updateTimeSec;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2932e(C2932e c2932e) {
        super(c2932e.getMetaType(), c2932e.getRevision(), c2932e.getContent(), 0L, 8, null);
        Intrinsics.j(c2932e, "meta");
        this.csIP = "";
        this.csIP6 = "";
        this.multiPort = CollectionsKt.emptyList();
        this.cdrToken = "";
        this.callType = nN.a.VOICETALK;
        r();
    }

    public boolean equals(Object other) {
        if (!(other instanceof C2932e)) {
            return false;
        }
        C2932e c2932e = (C2932e) other;
        return this.callId == c2932e.callId && getRevision() == c2932e.getRevision();
    }

    public int hashCode() {
        long revision = getRevision();
        long j = this.callId;
        return ((527 + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (revision ^ (revision >>> 32)));
    }

    @Override // ls.v
    public JSONObject j(JSONObject object) {
        Intrinsics.j(object, "object");
        return object;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final long getCallId() {
        return this.callId;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final nN.a getCallType() {
        return this.callType;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final long getCallerId() {
        return this.callerId;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getCsIP() {
        return this.csIP;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getCsIP6() {
        return this.csIP6;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final int getCsPort() {
        return this.csPort;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getIsLiveOn() {
        return this.isLiveOn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List<java.lang.Integer>] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.ArrayList] */
    public final void r() {
        ?? EmptyList;
        if (getContent().length() == 0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(getContent());
            this.isLiveOn = jSONObject.getBoolean("liveon");
            this.csIP = jSONObject.optString("csIP");
            this.csIP6 = jSONObject.optString("csIP6");
            this.csPort = jSONObject.optInt("csPort");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("multiPort");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                EmptyList = new ArrayList(length);
                for (int i = 0; i < length; i++) {
                    EmptyList.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i)));
                }
            } else {
                EmptyList = CollectionsKt.emptyList();
            }
            this.multiPort = EmptyList;
            this.cdrInfo = jSONObject.optLong("cdrInfo");
            this.cdrToken = jSONObject.optString("cdrToken");
            String strOptString = jSONObject.optString("callId");
            Intrinsics.g(strOptString);
            if (strOptString.length() <= 0) {
                strOptString = null;
            }
            if (strOptString != null) {
                this.callId = Long.parseLong(strOptString);
            }
            int iOptInt = jSONObject.optInt("callType");
            this.callType = (iOptInt == 2 || iOptInt == 4) ? nN.a.FACETALK : nN.a.VOICETALK;
            String strOptString2 = jSONObject.optString("callerId");
            Intrinsics.g(strOptString2);
            String str = strOptString2.length() > 0 ? strOptString2 : null;
            if (str != null) {
                this.callerId = Long.parseLong(str);
            }
            this.startTimeSec = jSONObject.optLong("startTime");
            this.updateTimeSec = jSONObject.optLong("updateTime");
        } catch (NumberFormatException | JSONException unused) {
        }
    }

    public final C2932e s(boolean isOn) {
        String content;
        this.isLiveOn = isOn;
        try {
            JSONObject jSONObject = new JSONObject(getContent());
            jSONObject.put("liveon", isOn);
            content = jSONObject.toString();
            Intrinsics.g(content);
        } catch (JSONException unused) {
            content = getContent();
        }
        h(content);
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2932e(JSONObject jSONObject) {
        super(jSONObject);
        Intrinsics.j(jSONObject, "commonObj");
        this.csIP = "";
        this.csIP6 = "";
        this.multiPort = CollectionsKt.emptyList();
        this.cdrToken = "";
        this.callType = nN.a.VOICETALK;
        r();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2932e(ChatMeta chatMeta) {
        super(chatMeta);
        Intrinsics.j(chatMeta, "meta");
        this.csIP = "";
        this.csIP6 = "";
        this.multiPort = CollectionsKt.emptyList();
        this.cdrToken = "";
        this.callType = nN.a.VOICETALK;
        r();
    }
}
