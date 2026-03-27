package ls;

import cq.MoimMeta;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatMoimFloatingNoticeMeta.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\b¢\u0006\u0004\b\u0003\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0017\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\"\u0010\u001a\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013¨\u0006\u001b"}, d2 = {"Lls/m;", "Lls/n;", "meta", "<init>", "(Lls/m;)V", "Lorg/json/JSONObject;", "commonObj", "(Lorg/json/JSONObject;)V", "Lcq/k;", "(Lcq/k;)V", "toJsonObj", "g", "(Lorg/json/JSONObject;)Lorg/json/JSONObject;", "", "f", "Z", "i", "()Z", "l", "(Z)V", "isNeverShowAgain", "h", "k", "isIconMode", "j", "m", "isNew", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class m extends n {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean isNeverShowAgain;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean isIconMode;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean isNew;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(m mVar) {
        super(mVar.getMetaType(), mVar.getUpdateRevision(), mVar.getBadgeRevision(), mVar.getContent());
        Intrinsics.j(mVar, "meta");
        this.isNeverShowAgain = mVar.isNeverShowAgain;
        this.isIconMode = mVar.isIconMode;
        this.isNew = mVar.isNew;
    }

    @Override // ls.n
    public JSONObject g(JSONObject toJsonObj) {
        Intrinsics.j(toJsonObj, "toJsonObj");
        try {
            toJsonObj.put("neverShowAgain", this.isNeverShowAgain);
            toJsonObj.put("iconMode", this.isIconMode);
            toJsonObj.put("isNew", this.isNew);
            return toJsonObj;
        } catch (JSONException unused) {
            throw new IllegalStateException("Default properties are wrong.");
        }
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsIconMode() {
        return this.isIconMode;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getIsNeverShowAgain() {
        return this.isNeverShowAgain;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getIsNew() {
        return this.isNew;
    }

    public final void k(boolean z) {
        this.isIconMode = z;
    }

    public final void l(boolean z) {
        this.isNeverShowAgain = z;
    }

    public final void m(boolean z) {
        this.isNew = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(JSONObject jSONObject) {
        super(jSONObject);
        Intrinsics.j(jSONObject, "commonObj");
        this.isNeverShowAgain = jSONObject.optBoolean("neverShowAgain", false);
        this.isIconMode = jSONObject.optBoolean("iconMode", false);
        this.isNew = jSONObject.optBoolean("isNew", false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(MoimMeta moimMeta) {
        super(moimMeta);
        Intrinsics.j(moimMeta, "meta");
        this.isNew = true;
    }
}
