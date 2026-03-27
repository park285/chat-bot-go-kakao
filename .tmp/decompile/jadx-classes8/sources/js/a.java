package js;

import com.kakao.talk.bubble.reaction.LogMeta;
import js.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatEmoticonReactionMeta.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0007\u0018\u00002\u00020\u0001BU\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eB\u001b\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0011BO\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\f\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010&\u001a\u0004\b)\u0010(R\u001a\u0010\u0007\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010&\u001a\u0004\b*\u0010(R\"\u0010\t\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010&\u001a\u0004\b+\u0010(\"\u0004\b,\u0010-R\"\u0010\n\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b.\u0010&\u001a\u0004\b\u0019\u0010(\"\u0004\b/\u0010-R\"\u0010\u0012\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u0016\"\u0004\b.\u00103R$\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b/\u00101\u001a\u0004\b%\u0010\u0016\"\u0004\b0\u00103¨\u00064"}, d2 = {"Ljs/a;", "Ljs/h;", "Lorg/json/JSONObject;", "jsonObject", "", "chatRoomId", "chatLogId", "linkId", "extraJsonObject", "revision", "extraRevision", "", "typeValue", "<init>", "(Lorg/json/JSONObject;JJLjava/lang/Long;Lorg/json/JSONObject;JJI)V", "Lcom/kakao/talk/bubble/reaction/LogMeta;", "remoteMeta", "(Lcom/kakao/talk/bubble/reaction/LogMeta;J)V", "content", "extra", "(JJJJJLorg/json/JSONObject;Lorg/json/JSONObject;I)V", "c", "()Lorg/json/JSONObject;", "e", "Ljs/e$b;", "b", "Ljs/e$b;", "getType", "()Ljs/e$b;", "setType", "(Ljs/e$b;)V", "type", "I", "f", "()I", "l", "(I)V", "d", "J", "getChatRoomId", "()J", "getChatLogId", "g", "a", "k", "(J)V", "h", "j", "i", "Lorg/json/JSONObject;", "getContent", "(Lorg/json/JSONObject;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a implements h {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public e.b type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int typeValue;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final long chatRoomId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final long chatLogId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final long linkId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public long revision;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public long extraRevision;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public JSONObject content;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public JSONObject extra;

    /* JADX WARN: Illegal instructions before constructor call */
    public a(JSONObject jSONObject, long j, long j2, Long l, JSONObject jSONObject2, long j3, long j4, int i) {
        Intrinsics.j(jSONObject, "jsonObject");
        long jLongValue = l != null ? l.longValue() : -1L;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("content");
        this(j, j2, jLongValue, j3, j4, jSONObjectOptJSONObject == null ? jSONObject : jSONObjectOptJSONObject, jSONObject2 == null ? jSONObject.optJSONObject("extra") : jSONObject2, i);
    }

    @Override // js.h
    /* JADX INFO: renamed from: a, reason: from getter */
    public long getRevision() {
        return this.revision;
    }

    @Override // js.h
    /* JADX INFO: renamed from: b, reason: from getter */
    public long getExtraRevision() {
        return this.extraRevision;
    }

    @Override // js.h
    public JSONObject c() {
        return getContent();
    }

    @Override // js.h
    /* JADX INFO: renamed from: d, reason: from getter */
    public JSONObject getExtra() {
        return this.extra;
    }

    @Override // js.h
    public JSONObject e() {
        return getExtra();
    }

    @Override // js.h
    /* JADX INFO: renamed from: f, reason: from getter */
    public int getTypeValue() {
        return this.typeValue;
    }

    @Override // js.h
    /* JADX INFO: renamed from: g, reason: from getter */
    public long getLinkId() {
        return this.linkId;
    }

    @Override // js.h
    public long getChatLogId() {
        return this.chatLogId;
    }

    @Override // js.h
    public long getChatRoomId() {
        return this.chatRoomId;
    }

    @Override // js.h
    public JSONObject getContent() {
        return this.content;
    }

    @Override // js.h
    public e.b getType() {
        return this.type;
    }

    public void h(JSONObject jSONObject) {
        Intrinsics.j(jSONObject, "<set-?>");
        this.content = jSONObject;
    }

    public void i(JSONObject jSONObject) {
        this.extra = jSONObject;
    }

    public void j(long j) {
        this.extraRevision = j;
    }

    public void k(long j) {
        this.revision = j;
    }

    public void l(int i) {
        this.typeValue = i;
    }

    public a(LogMeta logMeta, long j) {
        Intrinsics.j(logMeta, "remoteMeta");
        long chatId = logMeta.getChatId();
        long logId = logMeta.getLogId();
        long linkId = logMeta.getLinkId();
        long revision = logMeta.getRevision();
        JSONObject jSONObject = new JSONObject(logMeta.getContent());
        String extra = logMeta.getExtra();
        this(chatId, logId, linkId, revision, j, jSONObject, extra != null ? new JSONObject(extra) : null, logMeta.getType());
    }

    public a(long j, long j2, long j3, long j4, long j5, JSONObject jSONObject, JSONObject jSONObject2, int i) {
        Intrinsics.j(jSONObject, "content");
        this.type = e.b.Emoticon;
        this.chatRoomId = j;
        this.chatLogId = j2;
        this.linkId = j3;
        k(j4);
        j(j5);
        h(jSONObject);
        i(jSONObject2);
        l(i);
    }
}
