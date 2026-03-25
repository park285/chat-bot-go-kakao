package ls;

import com.kakao.talk.application.App;
import com.kakao.talk.openlink.db.model.OpenLink;
import cq.ChatMeta;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ls.v;
import org.json.JSONObject;

/* JADX INFO: renamed from: ls.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChannelChatNoticeMeta.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u0011\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007B\u0011\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0003\u0010\nB!\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0003\u0010\u0011¨\u0006\u0014"}, d2 = {"Lls/b;", "Lls/q;", "chatNoticeMeta", "<init>", "(Lls/q;)V", "Lorg/json/JSONObject;", "commonObj", "(Lorg/json/JSONObject;)V", "Lcq/e;", "meta", "(Lcq/e;)V", "Lls/v$a;", "type", "", "contents", "Lcom/kakao/talk/openlink/db/model/OpenLink;", "openLink", "(Lls/v$a;Ljava/lang/String;Lcom/kakao/talk/openlink/db/model/OpenLink;)V", "m", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2929b extends q {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ls.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ChannelChatNoticeMeta.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lls/b$a;", "", "<init>", "()V", "Lcom/kakao/talk/openlink/db/model/OpenLink;", "openLink", "Lls/q;", "a", "(Lcom/kakao/talk/openlink/db/model/OpenLink;)Lls/q;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final q a(OpenLink openLink) {
            Intrinsics.j(openLink, "openLink");
            try {
                v.a aVar = v.a.OpenLinkChannelChat;
                App appA = App.I.a();
                String name = openLink.getName();
                if (name == null) {
                    name = "";
                }
                String string = appA.getString(2132021405, name);
                Intrinsics.i(string, "getString(...)");
                return new C2929b(aVar, string, openLink);
            } catch (Exception unused) {
                return null;
            }
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2929b(q qVar) {
        super(qVar);
        Intrinsics.j(qVar, "chatNoticeMeta");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2929b(JSONObject jSONObject) {
        super(jSONObject);
        Intrinsics.j(jSONObject, "commonObj");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2929b(ChatMeta chatMeta) {
        super(chatMeta);
        Intrinsics.j(chatMeta, "meta");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2929b(v.a aVar, String str, OpenLink openLink) {
        super(aVar, str, openLink);
        Intrinsics.j(aVar, "type");
        Intrinsics.j(str, "contents");
        Intrinsics.j(openLink, "openLink");
    }
}
