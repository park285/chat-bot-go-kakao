package nq;

import cq.ChatLog;
import dA0.g;
import dA0.k;
import java.util.Map;
import jq.LocoBody;
import jq.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import lq.F;
import org.json.JSONObject;

/* JADX INFO: renamed from: nq.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FeedJob.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00138\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00138\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0016R\u001a\u0010\u001e\u001a\u00020\u001b8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\r\u0010\u001c\u001a\u0004\b\u0010\u0010\u001dR\u001c\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0019\u0010 \u001a\u0004\b\u0018\u0010!¨\u0006#"}, d2 = {"Lnq/a;", "T", "Llq/F;", "Ljq/d;", "method", "", "", "", "bodyMap", "<init>", "(Ljq/d;Ljava/util/Map;)V", "a", "Ljq/d;", "e", "()Ljq/d;", "Ljq/a;", "b", "Ljq/a;", "locoBody", "Lcq/d;", "c", "Lcq/d;", "()Lcq/d;", "chatLog", "d", "f", "modifiedChatLog", "", "J", "()J", "chatId", "Lorg/json/JSONObject;", "Lorg/json/JSONObject;", "()Lorg/json/JSONObject;", "message", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class AbstractC3001a<T> implements F<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final d method;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final LocoBody locoBody;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ChatLog chatLog;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ChatLog modifiedChatLog;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final long chatId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final JSONObject message;

    public AbstractC3001a(d dVar, Map<String, ? extends Object> map) {
        Long l;
        long jLongValue;
        Intrinsics.j(dVar, "method");
        Intrinsics.j(map, "bodyMap");
        this.method = dVar;
        k kVar = new k();
        kVar.putAll(map);
        LocoBody locoBody = new LocoBody(kVar);
        this.locoBody = locoBody;
        ChatLog chatLogB = pq.d.b(locoBody, "chatLog");
        this.chatLog = chatLogB;
        this.modifiedChatLog = pq.d.b(locoBody, "modifiedChatLog");
        JSONObject jSONObject = null;
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj = locoBody.getBson().get("c");
            g gVar = obj instanceof g ? (g) obj : null;
            l = (Long) (gVar != null ? new LocoBody(gVar) : null);
        } else {
            Object obj2 = locoBody.getBson().get("c");
            l = (Long) (obj2 instanceof Long ? obj2 : null);
        }
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            Long lValueOf = chatLogB != null ? Long.valueOf(chatLogB.getChatId()) : null;
            jLongValue = lValueOf != null ? lValueOf.longValue() : -1L;
        }
        this.chatId = jLongValue;
        if (chatLogB != null) {
            String message = chatLogB.getMessage();
            if (message == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            jSONObject = new JSONObject(message);
        }
        this.message = jSONObject;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getChatId() {
        return this.chatId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final ChatLog getChatLog() {
        return this.chatLog;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final JSONObject getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final d getMethod() {
        return this.method;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final ChatLog getModifiedChatLog() {
        return this.modifiedChatLog;
    }
}
