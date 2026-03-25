package ls;

import cq.ChatMeta;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatVoiceroomMeta.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\b¢\u0006\u0004\b\u0003\u0010\tJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R(\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0014\u001a\u0004\u0018\u00010\u001a8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR$\u0010\"\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u001a8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u001eR$\u0010$\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u001a8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000f\u0010\u001c\u001a\u0004\b#\u0010\u001eR$\u0010*\u001a\u00020%2\u0006\u0010\u0014\u001a\u00020%8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R$\u0010/\u001a\u00020+2\u0006\u0010\u0014\u001a\u00020+8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.R$\u00101\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u001a8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b0\u0010\u001eR$\u00102\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b#\u0010\u0016\u001a\u0004\b&\u0010\u0018¨\u00063"}, d2 = {"Lls/C;", "Lls/v;", "meta", "<init>", "(Lls/C;)V", "Lorg/json/JSONObject;", "commonObj", "(Lorg/json/JSONObject;)V", "Lcq/e;", "(Lcq/e;)V", "", "isOn", "r", "(Z)Lls/C;", "object", "j", "(Lorg/json/JSONObject;)Lorg/json/JSONObject;", "", "s", "()V", "value", "g", "Z", "q", "()Z", "isLiveOn", "", "h", "Ljava/lang/String;", "p", "()Ljava/lang/String;", "title", "i", "m", "csIP", "n", "csIP6", "", "k", "I", "o", "()I", "csPort", "", "l", "J", "()J", "callId", "getUrl", "url", "blind", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C extends v {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean isLiveOn;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public String title;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public String csIP;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public String csIP6;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int csPort;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public long callId;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public String url;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean blind;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(C c) {
        super(c.getMetaType(), c.getRevision(), c.getContent(), c.getAuthorId());
        Intrinsics.j(c, "meta");
        this.csIP = "";
        this.csIP6 = "";
        this.url = "";
        s();
    }

    @Override // ls.v
    public JSONObject j(JSONObject object) throws JSONException {
        Intrinsics.j(object, "object");
        object.put("authorId", getAuthorId());
        return object;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getBlind() {
        return this.blind;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final long getCallId() {
        return this.callId;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getCsIP() {
        return this.csIP;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getCsIP6() {
        return this.csIP6;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final int getCsPort() {
        return this.csPort;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getIsLiveOn() {
        return this.isLiveOn;
    }

    public final C r(boolean isOn) {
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

    public final void s() {
        if (getContent().length() == 0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(getContent());
            this.isLiveOn = jSONObject.getBoolean("liveon");
            this.title = jSONObject.optString("title");
            this.csIP = jSONObject.optString("csIP");
            this.csIP6 = jSONObject.optString("csIP6");
            this.csPort = jSONObject.optInt("csPort");
            this.url = jSONObject.optString("url");
            this.blind = jSONObject.optBoolean("blind");
            String strOptString = jSONObject.optString("callId");
            Intrinsics.g(strOptString);
            if (strOptString.length() <= 0) {
                strOptString = null;
            }
            if (strOptString != null) {
                this.callId = Long.parseLong(strOptString);
            }
        } catch (NumberFormatException | JSONException unused) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(JSONObject jSONObject) {
        super(jSONObject);
        Intrinsics.j(jSONObject, "commonObj");
        this.csIP = "";
        this.csIP6 = "";
        this.url = "";
        s();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(ChatMeta chatMeta) {
        super(chatMeta);
        Intrinsics.j(chatMeta, "meta");
        this.csIP = "";
        this.csIP6 = "";
        this.url = "";
        s();
    }
}
