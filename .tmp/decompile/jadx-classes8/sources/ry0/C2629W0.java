package ry0;

import com.kakao.talk.secret.c;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: hp.W0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LastPkTokenWrapper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0013\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\bJ\u001b\u0010\n\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\n\u0010\u0006J\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0013R@\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00152\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00158F@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u000e\u0010\u0017¨\u0006\u0019"}, d2 = {"Lhp/W0;", "", "", "Lcom/kakao/talk/secret/c$d;", "pubKeyInfos", "<init>", "(Ljava/util/List;)V", "", "(Ljava/lang/String;)V", "", "b", "c", "()Ljava/lang/String;", "Lorg/json/JSONObject;", "a", "Lorg/json/JSONObject;", "jsonBasedLastPkToken", "", "", "Ljava/util/Map;", "mapBasedLastPkToken", "", "value", "()Ljava/util/Map;", "mapView", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2629W0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final JSONObject jsonBasedLastPkToken;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Map<Long, Long> mapBasedLastPkToken;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Map<Long, Long> mapView;

    public C2629W0(List<? extends c.d> list) throws JSONException {
        Intrinsics.j(list, "pubKeyInfos");
        this.jsonBasedLastPkToken = new JSONObject();
        this.mapBasedLastPkToken = new ConcurrentHashMap();
        b(list);
    }

    public final Map<Long, Long> a() {
        if (this.mapView == null) {
            this.mapView = Collections.unmodifiableMap(this.mapBasedLastPkToken);
        }
        return this.mapView;
    }

    public final synchronized void b(List<? extends c.d> pubKeyInfos) throws JSONException {
        Intrinsics.j(pubKeyInfos, "pubKeyInfos");
        for (c.d dVar : pubKeyInfos) {
            String strValueOf = String.valueOf(dVar.getUserId());
            long jE = dVar.e();
            long jMax = Math.max(jE, this.jsonBasedLastPkToken.optLong(strValueOf));
            this.jsonBasedLastPkToken.put(strValueOf, jMax);
            this.mapBasedLastPkToken.put(Long.valueOf(dVar.getUserId()), Long.valueOf(Math.max(jE, jMax)));
        }
    }

    public final synchronized String c() {
        String string;
        string = this.jsonBasedLastPkToken.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public C2629W0(String str) {
        JSONObject jSONObject;
        if (str == null) {
            jSONObject = new JSONObject();
        } else {
            jSONObject = new JSONObject(str);
        }
        this.jsonBasedLastPkToken = jSONObject;
        this.mapBasedLastPkToken = new ConcurrentHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.i(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.h(next, "null cannot be cast to non-null type kotlin.String");
            String str2 = next;
            this.mapBasedLastPkToken.put(Long.valueOf(str2), Long.valueOf(this.jsonBasedLastPkToken.getLong(str2)));
        }
    }
}
