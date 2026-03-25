package ls;

import com.kakao.talk.application.App;
import com.kakao.talk.openlink.db.model.OpenLink;
import cq.ChatMeta;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ls.v;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.C0989d;

/* JADX INFO: compiled from: ChatNoticeMeta.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0017\u0018\u0000 %2\u00020\u0001:\u0001+B\u0011\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007B\u0011\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\b¢\u0006\u0004\b\u0003\u0010\tB!\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0003\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001b\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010'\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001e\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R\"\u0010*\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u001e\u001a\u0004\b(\u0010 \"\u0004\b)\u0010\"¨\u0006,"}, d2 = {"Lls/q;", "Lls/v;", "meta", "<init>", "(Lls/q;)V", "Lorg/json/JSONObject;", "commonObj", "(Lorg/json/JSONObject;)V", "Lcq/e;", "(Lcq/e;)V", "Lls/v$a;", "type", "", "contents", "Lcom/kakao/talk/openlink/db/model/OpenLink;", "openLink", "(Lls/v$a;Ljava/lang/String;Lcom/kakao/talk/openlink/db/model/OpenLink;)V", "toJsonObj", "j", "(Lorg/json/JSONObject;)Lorg/json/JSONObject;", "toString", "()Ljava/lang/String;", "", "g", "I", "getUpdatedAt", "()I", "updatedAt", "", "h", "Z", "l", "()Z", "o", "(Z)V", "isNeverShowAgain", "i", "k", "n", "isIconMode", "m", "p", "isNew", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class q extends v {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int l = 8;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final int updatedAt;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean isNeverShowAgain;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean isIconMode;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean isNew;

    /* JADX INFO: renamed from: ls.q$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ChatNoticeMeta.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lls/q$a;", "", "<init>", "()V", "Lcom/kakao/talk/openlink/db/model/OpenLink;", "openLink", "Lls/q;", "a", "(Lcom/kakao/talk/openlink/db/model/OpenLink;)Lls/q;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final q a(OpenLink openLink) {
            Intrinsics.j(openLink, "openLink");
            try {
                v.a aVar = v.a.Notice;
                App appA = App.I.a();
                int i = openLink.T() ? 2132021406 : 2132021405;
                String name = openLink.getName();
                if (name == null) {
                    name = "";
                }
                String string = appA.getString(i, name);
                Intrinsics.i(string, "getString(...)");
                return new q(aVar, string, openLink);
            } catch (Exception unused) {
                return null;
            }
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(q qVar) {
        super(qVar.getMetaType(), qVar.getRevision(), qVar.getContent(), 0L, 8, null);
        Intrinsics.j(qVar, "meta");
        g(qVar.getAuthorId());
        this.updatedAt = qVar.updatedAt;
        this.isNeverShowAgain = qVar.isNeverShowAgain;
        this.isIconMode = qVar.isIconMode;
        this.isNew = qVar.isNew;
    }

    @Override // ls.v
    public JSONObject j(JSONObject toJsonObj) {
        Intrinsics.j(toJsonObj, "toJsonObj");
        try {
            toJsonObj.put("authorId", getAuthorId());
            toJsonObj.put("updatedAt", this.updatedAt);
            toJsonObj.put("neverShowAgain", this.isNeverShowAgain);
            toJsonObj.put("iconMode", this.isIconMode);
            return toJsonObj;
        } catch (JSONException unused) {
            throw new IllegalStateException("Default properties are wrong.");
        }
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getIsIconMode() {
        return this.isIconMode;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getIsNeverShowAgain() {
        return this.isNeverShowAgain;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getIsNew() {
        return this.isNew;
    }

    public final void n(boolean z) {
        this.isIconMode = z;
    }

    public final void o(boolean z) {
        this.isNeverShowAgain = z;
    }

    public final void p(boolean z) {
        this.isNew = z;
    }

    @Override // ls.v
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[authorId: " + getAuthorId() + "], ");
        sb.append("[createdAt: " + this.updatedAt + "], ");
        sb.append("[neverShowAgain: [" + this.isNeverShowAgain + "], ");
        sb.append("[isIconMode: " + this.isIconMode + "], ");
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(JSONObject jSONObject) {
        super(jSONObject);
        Intrinsics.j(jSONObject, "commonObj");
        g(jSONObject.getLong("authorId"));
        this.updatedAt = jSONObject.getInt("updatedAt");
        this.isNeverShowAgain = jSONObject.optBoolean("neverShowAgain", false);
        this.isIconMode = jSONObject.optBoolean("iconMode", false);
        this.isNew = jSONObject.optBoolean("isNew", false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(ChatMeta chatMeta) {
        super(chatMeta);
        Intrinsics.j(chatMeta, "meta");
        g(chatMeta.getAuthorId());
        this.updatedAt = chatMeta.getUpdatedAt();
        Boolean neverShowAgain = chatMeta.getNeverShowAgain();
        this.isNeverShowAgain = neverShowAgain != null ? neverShowAgain.booleanValue() : false;
        Boolean iconMode = chatMeta.getIconMode();
        this.isIconMode = iconMode != null ? iconMode.booleanValue() : false;
        this.isNew = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(v.a aVar, String str, OpenLink openLink) {
        long jL;
        super(aVar, 0L, str, 0L, 8, null);
        Intrinsics.j(aVar, "type");
        Intrinsics.j(str, "contents");
        Intrinsics.j(openLink, "openLink");
        if (hN.q.y().o(openLink)) {
            jL = C0989d.a(Kp.b.a).getUserId();
        } else {
            jL = openLink.L();
        }
        g(jL);
        this.updatedAt = openLink.q();
        this.isNeverShowAgain = false;
        this.isIconMode = false;
    }
}
