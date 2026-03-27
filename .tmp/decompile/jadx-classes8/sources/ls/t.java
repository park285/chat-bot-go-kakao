package ls;

import cq.ChatMeta;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatPrivilegeMeta.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\b¢\u0006\u0004\b\u0003\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0016\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0012¨\u0006\u0017"}, d2 = {"Lls/t;", "Lls/v;", "meta", "<init>", "(Lls/t;)V", "Lorg/json/JSONObject;", "commonObj", "(Lorg/json/JSONObject;)V", "Lcq/e;", "(Lcq/e;)V", "toJsonObj", "j", "(Lorg/json/JSONObject;)Lorg/json/JSONObject;", "", "toString", "()Ljava/lang/String;", "", "l", "()Z", "g", "Z", "k", "isPinnedNotice", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class t extends v {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final boolean isPinnedNotice;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(t tVar) {
        super(tVar.getMetaType(), tVar.getRevision(), tVar.getContent(), 0L, 8, null);
        Intrinsics.j(tVar, "meta");
        this.isPinnedNotice = tVar.isPinnedNotice;
    }

    @Override // ls.v
    public JSONObject j(JSONObject toJsonObj) {
        Intrinsics.j(toJsonObj, "toJsonObj");
        return toJsonObj;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getIsPinnedNotice() {
        return this.isPinnedNotice;
    }

    public final boolean l() {
        String content = getContent();
        if (content == null || content.length() == 0) {
            return false;
        }
        try {
            return new JSONObject(getContent()).getBoolean("pin_notice");
        } catch (JSONException unused) {
            return false;
        }
    }

    @Override // ls.v
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[pinnedNotice : " + this.isPinnedNotice + "]");
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(JSONObject jSONObject) {
        super(jSONObject);
        Intrinsics.j(jSONObject, "commonObj");
        this.isPinnedNotice = l();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(ChatMeta chatMeta) {
        super(chatMeta);
        Intrinsics.j(chatMeta, "meta");
        this.isPinnedNotice = l();
    }
}
