package ls;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ls.n;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatMoimMetaRevision.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u00128F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0013¨\u0006\u0015"}, d2 = {"Lls/o;", "", "Lorg/json/JSONObject;", "commonReadable", "<init>", "(Lorg/json/JSONObject;)V", "", "revision", "(Ljava/lang/String;)V", "Lls/n$a;", "type", "", "b", "(Lls/n$a;)J", "", "a", "Ljava/util/Map;", "revisionMap", "", "()Ljava/util/List;", "chatMoimMetaTypes", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class o {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Map<n.a, Long> revisionMap;

    public o(JSONObject jSONObject) {
        Intrinsics.j(jSONObject, "commonReadable");
        this.revisionMap = new EnumMap(n.a.class);
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            n.a.Companion companion = n.a.INSTANCE;
            Integer numValueOf = Integer.valueOf(next);
            Intrinsics.i(numValueOf, "valueOf(...)");
            this.revisionMap.put(companion.a(numValueOf.intValue()), Long.valueOf(jSONObject.getLong(next)));
        }
    }

    public final List<n.a> a() {
        return new ArrayList(this.revisionMap.keySet());
    }

    public final long b(n.a type) {
        Intrinsics.j(type, "type");
        Long l = this.revisionMap.get(type);
        Intrinsics.g(l);
        return l.longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o(String str) {
        this(new JSONObject(str));
        Intrinsics.j(str, "revision");
    }
}
