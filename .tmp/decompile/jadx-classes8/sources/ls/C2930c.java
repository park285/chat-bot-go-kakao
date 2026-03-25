package ls;

import cq.ChatMeta;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: ls.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatBotMeta.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007B\u0011\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\b¢\u0006\u0004\b\u0003\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011*\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u0012*\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R0\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lls/c;", "Lls/v;", "meta", "<init>", "(Lls/c;)V", "Lorg/json/JSONObject;", "commonObj", "(Lorg/json/JSONObject;)V", "Lcq/e;", "(Lcq/e;)V", "object", "j", "(Lorg/json/JSONObject;)Lorg/json/JSONObject;", "", "l", "()V", "Lorg/json/JSONArray;", "", "Lls/F;", "n", "(Lorg/json/JSONArray;)Ljava/util/List;", "m", "(Lorg/json/JSONObject;)Lls/F;", "value", "g", "Ljava/util/List;", "k", "()Ljava/util/List;", "invitedChatBots", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2930c extends v {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public List<InvitedChatBot> invitedChatBots;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2930c(C2930c c2930c) {
        super(c2930c.getMetaType(), c2930c.getRevision(), c2930c.getContent(), 0L, 8, null);
        Intrinsics.j(c2930c, "meta");
        this.invitedChatBots = CollectionsKt.emptyList();
        l();
    }

    @Override // ls.v
    public JSONObject j(JSONObject object) {
        Intrinsics.j(object, "object");
        return object;
    }

    public final List<InvitedChatBot> k() {
        return this.invitedChatBots;
    }

    public final void l() {
        if (getContent().length() == 0) {
            return;
        }
        try {
            Result.Companion companion = Result.D;
            JSONArray jSONArray = new JSONObject(getContent()).getJSONArray("bots");
            Intrinsics.g(jSONArray);
            this.invitedChatBots = n(jSONArray);
            Result.b(Unit.a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            Result.b(ResultKt.a(th));
        }
    }

    public final InvitedChatBot m(JSONObject jSONObject) {
        return new InvitedChatBot(jSONObject.getLong("pid"), jSONObject.getLong("uid"));
    }

    public final List<InvitedChatBot> n(JSONArray jSONArray) throws JSONException {
        int length = jSONArray.length();
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            Intrinsics.i(jSONObject, "getJSONObject(...)");
            arrayList.add(m(jSONObject));
        }
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2930c(JSONObject jSONObject) {
        super(jSONObject);
        Intrinsics.j(jSONObject, "commonObj");
        this.invitedChatBots = CollectionsKt.emptyList();
        l();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2930c(ChatMeta chatMeta) {
        super(chatMeta);
        Intrinsics.j(chatMeta, "meta");
        this.invitedChatBots = CollectionsKt.emptyList();
        l();
    }
}
