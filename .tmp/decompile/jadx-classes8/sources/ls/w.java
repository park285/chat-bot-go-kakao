package ls;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ls.v;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatSharedMetaRevision.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u00158F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0018"}, d2 = {"Lls/w;", "", "Lorg/json/JSONObject;", "commonReadable", "<init>", "(Lorg/json/JSONObject;)V", "", "metaRevision", "(Ljava/lang/String;)V", "Lls/v$a;", "type", "", "b", "(Lls/v$a;)J", "", "c", "(Lls/v$a;)Z", "", "a", "Ljava/util/Map;", "revisionMap", "", "()Ljava/util/List;", "chatSharedMetaTypes", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class w {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Map<v.a, Long> revisionMap;

    public w(JSONObject jSONObject) {
        Intrinsics.j(jSONObject, "commonReadable");
        this.revisionMap = new EnumMap(v.a.class);
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            v.a.Companion companion = v.a.INSTANCE;
            Integer numValueOf = Integer.valueOf(next);
            Intrinsics.i(numValueOf, "valueOf(...)");
            this.revisionMap.put(companion.a(numValueOf.intValue()), Long.valueOf(jSONObject.getLong(next)));
        }
    }

    public final List<v.a> a() {
        return new ArrayList(this.revisionMap.keySet());
    }

    public final long b(v.a type) {
        Intrinsics.j(type, "type");
        Long l = this.revisionMap.get(type);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final boolean c(v.a type) {
        Intrinsics.j(type, "type");
        return this.revisionMap.containsKey(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w(String str) {
        this(new JSONObject(str));
        Intrinsics.j(str, "metaRevision");
    }
}
