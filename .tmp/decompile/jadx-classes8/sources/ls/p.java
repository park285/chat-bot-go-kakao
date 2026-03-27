package ls;

import com.kakao.talk.core.exception.NonCrashLogException;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import ls.n;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.C1560c;
import ry0.InterfaceC1569i;

/* JADX INFO: compiled from: ChatMoimMetaSet.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\rB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0017\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016¨\u0006\u0018"}, d2 = {"Lls/p;", "", "<init>", "()V", "Lorg/json/JSONArray;", "commonReadableArray", "(Lorg/json/JSONArray;)V", "Lls/n;", "meta", "c", "(Lls/n;)Lls/n;", "Lls/n$a;", "metaType", "a", "(Lls/n$a;)Lls/n;", "chatMoimMetaSet", "", "b", "(Lls/p;)V", "d", "()Lorg/json/JSONArray;", "", "Ljava/util/Map;", "metaMap", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class p {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int c = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Map<n.a, n> metaMap;

    /* JADX INFO: renamed from: ls.p$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ChatMoimMetaSet.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lls/p$a;", "", "<init>", "()V", "", "raw", "Lls/p;", "b", "(Ljava/lang/String;)Lls/p;", "Lls/n;", "meta", "c", "(Lls/n;)Lls/n;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final p b(String raw) {
            if (raw != null && !StringsKt__StringsKt.z0(raw)) {
                try {
                    return new p(new JSONArray(raw));
                } catch (JSONException e) {
                    InterfaceC1569i.a.a(C1560c.a.j(), new NonCrashLogException("chatRoomOf fail moim meta : " + raw, e), null, 2, null);
                }
            }
            return null;
        }

        public final n c(n meta) {
            return meta instanceof m ? new m((m) meta) : meta;
        }

        public Companion() {
        }
    }

    public p() {
        this.metaMap = new EnumMap(n.a.class);
    }

    public final n a(n.a metaType) {
        Intrinsics.j(metaType, "metaType");
        return this.metaMap.get(metaType);
    }

    public final void b(p chatMoimMetaSet) {
        Intrinsics.j(chatMoimMetaSet, "chatMoimMetaSet");
        Iterator<n.a> it = chatMoimMetaSet.metaMap.keySet().iterator();
        while (it.hasNext()) {
            n nVarC = INSTANCE.c(chatMoimMetaSet.metaMap.get(it.next()));
            Map<n.a, n> map = this.metaMap;
            Intrinsics.g(nVarC);
            map.put(nVarC.getMetaType(), nVarC);
        }
    }

    public final n c(n meta) {
        Intrinsics.j(meta, "meta");
        n nVarC = INSTANCE.c(meta);
        Map<n.a, n> map = this.metaMap;
        Intrinsics.g(nVarC);
        return map.put(nVarC.getMetaType(), nVarC);
    }

    public final JSONArray d() {
        JSONArray jSONArray = new JSONArray();
        Iterator<n> it = this.metaMap.values().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().f());
        }
        return jSONArray;
    }

    public p(JSONArray jSONArray) {
        Intrinsics.j(jSONArray, "commonReadableArray");
        this.metaMap = new EnumMap(n.a.class);
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            n nVarB = jSONObjectOptJSONObject != null ? n.INSTANCE.b(jSONObjectOptJSONObject) : null;
            if (nVarB != null) {
                this.metaMap.put(nVarB.getMetaType(), nVarB);
            }
        }
    }
}
