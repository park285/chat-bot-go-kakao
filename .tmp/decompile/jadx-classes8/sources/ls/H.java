package ls;

import com.kakao.talk.openlink.bot.BotCommand;
import cq.ChatMeta;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: OpenChatBotCommandMeta.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\b¢\u0006\u0004\b\u0003\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R0\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR0\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u001dR0\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00110\"2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\"8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b$\u0010\u001dR0\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b&\u0010\u001d¨\u0006("}, d2 = {"Lls/H;", "Lls/v;", "meta", "<init>", "(Lls/H;)V", "Lorg/json/JSONObject;", "commonObj", "(Lorg/json/JSONObject;)V", "Lcq/e;", "(Lcq/e;)V", "toJsonObj", "j", "(Lorg/json/JSONObject;)Lorg/json/JSONObject;", "", "p", "()V", "contentJsonObject", "", "filedName", "", "revision", "", "Lcom/kakao/talk/openlink/bot/BotCommand;", "k", "(Lorg/json/JSONObject;Ljava/lang/String;J)Ljava/util/List;", "value", "g", "Ljava/util/List;", "l", "()Ljava/util/List;", "addBotCommandList", "h", "o", "updateBotCommandList", "", "i", "m", "deleteBotCommandIds", "n", "fullBotCommandIds", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class H extends v {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public List<BotCommand> addBotCommandList;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public List<BotCommand> updateBotCommandList;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public List<String> deleteBotCommandIds;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public List<BotCommand> fullBotCommandIds;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(H h) {
        super(h.getMetaType(), h.getRevision(), h.getContent(), 0L, 8, null);
        Intrinsics.j(h, "meta");
        this.addBotCommandList = new ArrayList();
        this.updateBotCommandList = new ArrayList();
        this.deleteBotCommandIds = new ArrayList();
        this.fullBotCommandIds = new ArrayList();
        p();
    }

    @Override // ls.v
    public JSONObject j(JSONObject toJsonObj) {
        Intrinsics.j(toJsonObj, "toJsonObj");
        return toJsonObj;
    }

    public final List<BotCommand> k(JSONObject contentJsonObject, String filedName, long revision) throws JSONException {
        JSONArray jSONArray = new JSONArray(contentJsonObject.getString(filedName));
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            String string = jSONObject.has("description") ? jSONObject.getString("description") : "";
            String string2 = jSONObject.getString("id");
            Intrinsics.i(string2, "getString(...)");
            String string3 = jSONObject.getString("name");
            Intrinsics.i(string3, "getString(...)");
            arrayList.add(new BotCommand(string2, string3, string, jSONObject.getLong("botId"), revision, jSONObject.getLong("updatedAt")));
        }
        return arrayList;
    }

    public final List<BotCommand> l() {
        return this.addBotCommandList;
    }

    public final List<String> m() {
        return this.deleteBotCommandIds;
    }

    public final List<BotCommand> n() {
        return this.fullBotCommandIds;
    }

    public final List<BotCommand> o() {
        return this.updateBotCommandList;
    }

    public final void p() {
        String content = getContent();
        if (content == null || content.length() == 0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(content);
            if (jSONObject.has("add")) {
                this.addBotCommandList = k(jSONObject, "add", getRevision());
                return;
            }
            if (jSONObject.has("update")) {
                this.updateBotCommandList = k(jSONObject, "update", getRevision());
                return;
            }
            if (jSONObject.has("full")) {
                this.fullBotCommandIds = k(jSONObject, "full", getRevision());
                return;
            }
            if (jSONObject.has("del")) {
                JSONArray jSONArray = new JSONArray(jSONObject.getString("del"));
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    List<String> list = this.deleteBotCommandIds;
                    String string = jSONObject2.getString("id");
                    Intrinsics.i(string, "getString(...)");
                    list.add(string);
                }
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(JSONObject jSONObject) {
        super(jSONObject);
        Intrinsics.j(jSONObject, "commonObj");
        this.addBotCommandList = new ArrayList();
        this.updateBotCommandList = new ArrayList();
        this.deleteBotCommandIds = new ArrayList();
        this.fullBotCommandIds = new ArrayList();
        p();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(ChatMeta chatMeta) {
        super(chatMeta);
        Intrinsics.j(chatMeta, "meta");
        this.addBotCommandList = new ArrayList();
        this.updateBotCommandList = new ArrayList();
        this.deleteBotCommandIds = new ArrayList();
        this.fullBotCommandIds = new ArrayList();
        p();
    }
}
