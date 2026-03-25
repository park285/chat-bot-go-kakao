package ls;

import cq.ChatMeta;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatVoxCountMeta.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u0011\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007B\u0011\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\b¢\u0006\u0004\b\u0003\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lls/D;", "Lls/v;", "meta", "<init>", "(Lls/D;)V", "Lorg/json/JSONObject;", "commonObj", "(Lorg/json/JSONObject;)V", "Lcq/e;", "(Lcq/e;)V", "object", "j", "(Lorg/json/JSONObject;)Lorg/json/JSONObject;", "", "l", "()V", "", "value", "g", "I", "k", "()I", "count", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class D extends v {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int count;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(D d) {
        super(d.getMetaType(), d.getRevision(), d.getContent(), d.getAuthorId());
        Intrinsics.j(d, "meta");
        l();
    }

    @Override // ls.v
    public JSONObject j(JSONObject object) {
        Intrinsics.j(object, "object");
        return object;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    public final void l() {
        if (getContent().length() == 0) {
            return;
        }
        try {
            this.count = new JSONObject(getContent()).getInt("count");
        } catch (JSONException unused) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(JSONObject jSONObject) {
        super(jSONObject);
        Intrinsics.j(jSONObject, "commonObj");
        l();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(ChatMeta chatMeta) {
        super(chatMeta);
        Intrinsics.j(chatMeta, "meta");
        l();
    }
}
