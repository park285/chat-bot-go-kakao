package ls;

import cq.ChatMeta;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatTvMeta.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0003\u0010\nJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00118\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001e\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lls/A;", "Lls/v;", "chatTvMeta", "<init>", "(Lls/A;)V", "Lorg/json/JSONObject;", "commonObj", "(Lorg/json/JSONObject;)V", "Lcq/e;", "meta", "(Lcq/e;)V", "toJsonObj", "j", "(Lorg/json/JSONObject;)Lorg/json/JSONObject;", "", "m", "()V", "", "value", "g", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "url", "", "h", "Z", "seeTogether", "l", "()Z", "isWatchTogetherOn", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class A extends v {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public String url;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean seeTogether;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(A a) {
        super(a.getMetaType(), a.getRevision(), a.getContent(), a.getAuthorId());
        Intrinsics.j(a, "chatTvMeta");
        this.url = "";
        m();
    }

    @Override // ls.v
    public JSONObject j(JSONObject toJsonObj) {
        Intrinsics.j(toJsonObj, "toJsonObj");
        return toJsonObj;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final boolean l() {
        return !StringsKt__StringsKt.z0(this.url) && this.seeTogether;
    }

    public final void m() {
        if (getContent().length() == 0) {
            this.url = "";
            this.seeTogether = false;
        } else {
            try {
                JSONObject jSONObject = new JSONObject(getContent());
                this.url = jSONObject.optString("url");
                this.seeTogether = jSONObject.optBoolean("seeTogether");
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(JSONObject jSONObject) {
        super(jSONObject);
        Intrinsics.j(jSONObject, "commonObj");
        this.url = "";
        m();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(ChatMeta chatMeta) {
        super(chatMeta);
        Intrinsics.j(chatMeta, "meta");
        this.url = "";
        m();
    }
}
