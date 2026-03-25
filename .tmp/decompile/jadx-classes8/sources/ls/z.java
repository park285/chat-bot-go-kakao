package ls;

import cq.ChatMeta;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatTvLiveMeta.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0003\u0010\nJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0018\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lls/z;", "Lls/v;", "chatTvLiveMeta", "<init>", "(Lls/z;)V", "Lorg/json/JSONObject;", "commonObj", "(Lorg/json/JSONObject;)V", "Lcq/e;", "meta", "(Lcq/e;)V", "toJsonObj", "j", "(Lorg/json/JSONObject;)Lorg/json/JSONObject;", "", "l", "()V", "", "g", "Ljava/lang/String;", "live", "", "k", "()Z", "isLiveOn", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class z extends v {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public String live;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(z zVar) {
        super(zVar.getMetaType(), zVar.getRevision(), zVar.getContent(), 0L, 8, null);
        Intrinsics.j(zVar, "chatTvLiveMeta");
        l();
    }

    @Override // ls.v
    public JSONObject j(JSONObject toJsonObj) {
        Intrinsics.j(toJsonObj, "toJsonObj");
        return toJsonObj;
    }

    public final boolean k() {
        return iy0.s.J(this.live, "on", true);
    }

    public final void l() {
        String content = getContent();
        if (content == null || content.length() == 0) {
            return;
        }
        try {
            this.live = new JSONObject(getContent()).getString("live");
        } catch (JSONException unused) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(JSONObject jSONObject) {
        super(jSONObject);
        Intrinsics.j(jSONObject, "commonObj");
        l();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(ChatMeta chatMeta) {
        super(chatMeta);
        Intrinsics.j(chatMeta, "meta");
        l();
    }
}
