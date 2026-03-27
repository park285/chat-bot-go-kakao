package ls;

import cq.ChatMeta;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatProfileMeta.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\b¢\u0006\u0004\b\u0003\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR(\u0010\u0016\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R(\u0010\u0019\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015¨\u0006\u001a"}, d2 = {"Lls/u;", "Lls/v;", "meta", "<init>", "(Lls/u;)V", "Lorg/json/JSONObject;", "commonObj", "(Lorg/json/JSONObject;)V", "Lcq/e;", "(Lcq/e;)V", "toJsonObj", "j", "(Lorg/json/JSONObject;)Lorg/json/JSONObject;", "", "m", "()V", "", "value", "g", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "fullImageUrl", "h", "l", "thumbnailUrl", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class u extends v {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public String fullImageUrl;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public String thumbnailUrl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(u uVar) {
        super(uVar.getMetaType(), uVar.getRevision(), uVar.getContent(), 0L, 8, null);
        Intrinsics.j(uVar, "meta");
        m();
    }

    @Override // ls.v
    public JSONObject j(JSONObject toJsonObj) {
        Intrinsics.j(toJsonObj, "toJsonObj");
        return toJsonObj;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getFullImageUrl() {
        return this.fullImageUrl;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public final void m() {
        String content = getContent();
        if (content == null || content.length() == 0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(getContent());
            this.fullImageUrl = jSONObject.getString("fullImageUrl");
            this.thumbnailUrl = jSONObject.getString("imageUrl");
        } catch (JSONException unused) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(JSONObject jSONObject) {
        super(jSONObject);
        Intrinsics.j(jSONObject, "commonObj");
        m();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(ChatMeta chatMeta) {
        super(chatMeta);
        Intrinsics.j(chatMeta, "meta");
        m();
    }
}
