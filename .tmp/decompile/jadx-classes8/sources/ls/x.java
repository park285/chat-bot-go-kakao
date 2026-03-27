package ls;

import com.kakao.talk.core.exception.NonCrashLogException;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import ls.v;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.C1560c;
import ry0.InterfaceC1569i;

/* JADX INFO: compiled from: ChatSharedMetaSet.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001eB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0017\b\u0016\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0002\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0002\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\b\u001e\u0010\u0003R \u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010 ¨\u0006\""}, d2 = {"Lls/x;", "", "<init>", "()V", "", "Lls/v;", "metaList", "(Ljava/util/List;)V", "Lorg/json/JSONArray;", "commonReadableArray", "(Lorg/json/JSONArray;)V", "meta", "f", "(Lls/v;)Lls/v;", "Lls/v$a;", "metaType", "c", "(Lls/v$a;)Lls/v;", "chatSharedMetaSet", "", "e", "(Lls/x;)V", "g", "()Lorg/json/JSONArray;", "", "d", "()I", "", "b", "()J", "a", "", "Ljava/util/Map;", "metaMap", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class x {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int c = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Map<v.a, v> metaMap;

    /* JADX INFO: renamed from: ls.x$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ChatSharedMetaSet.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lls/x$a;", "", "<init>", "()V", "", "chatSharedMetaString", "Lls/x;", "b", "(Ljava/lang/String;)Lls/x;", "Lls/v;", "chatSharedMeta", "d", "(Lls/v;)Lls/v;", "meta", "c", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final x b(String chatSharedMetaString) {
            if (chatSharedMetaString != null && !StringsKt__StringsKt.z0(chatSharedMetaString)) {
                try {
                    return new x(new JSONArray(chatSharedMetaString));
                } catch (JSONException e) {
                    InterfaceC1569i.a.a(C1560c.a.j(), new NonCrashLogException("chatRoomOf fail shared meta : " + chatSharedMetaString, e), null, 2, null);
                }
            }
            return null;
        }

        public final v c(v meta) {
            if (meta instanceof C2929b) {
                return new C2929b((q) meta);
            }
            Intrinsics.h(meta, "null cannot be cast to non-null type com.kakao.talk.db.model.chatroom.ChatNoticeMeta");
            return new q((q) meta);
        }

        public final v d(v chatSharedMeta) {
            if (chatSharedMeta instanceof q) {
                return c(chatSharedMeta);
            }
            if (!(chatSharedMeta instanceof C2935h)) {
                return chatSharedMeta instanceof u ? new u((u) chatSharedMeta) : chatSharedMeta instanceof y ? new y((y) chatSharedMeta) : chatSharedMeta instanceof t ? new t((t) chatSharedMeta) : chatSharedMeta instanceof A ? new A((A) chatSharedMeta) : chatSharedMeta instanceof z ? new z((z) chatSharedMeta) : chatSharedMeta instanceof r ? new r((r) chatSharedMeta) : chatSharedMeta instanceof H ? new H((H) chatSharedMeta) : chatSharedMeta instanceof E ? new E((E) chatSharedMeta) : chatSharedMeta instanceof C ? new C((C) chatSharedMeta) : chatSharedMeta instanceof B ? new B((B) chatSharedMeta) : chatSharedMeta instanceof C2932e ? new C2932e((C2932e) chatSharedMeta) : chatSharedMeta instanceof C2931d ? new C2931d((C2931d) chatSharedMeta) : chatSharedMeta instanceof G ? new G((G) chatSharedMeta) : chatSharedMeta instanceof C2930c ? new C2930c((C2930c) chatSharedMeta) : chatSharedMeta;
            }
            Intrinsics.h(chatSharedMeta, "null cannot be cast to non-null type com.kakao.talk.db.model.chatroom.ChatKakaoGroupMeta");
            return new C2935h((C2935h) chatSharedMeta);
        }

        public Companion() {
        }
    }

    public x() {
        this.metaMap = new EnumMap(v.a.class);
    }

    public final void a() {
        this.metaMap.clear();
    }

    public final long b() {
        Iterator<Map.Entry<v.a, v>> it = this.metaMap.entrySet().iterator();
        long jMax = 0;
        while (it.hasNext()) {
            jMax = Math.max(jMax, it.next().getValue().getRevision());
        }
        return jMax;
    }

    public final v c(v.a metaType) {
        Intrinsics.j(metaType, "metaType");
        return this.metaMap.get(metaType);
    }

    public final int d() {
        return this.metaMap.size();
    }

    public final void e(x chatSharedMetaSet) {
        Intrinsics.j(chatSharedMetaSet, "chatSharedMetaSet");
        Iterator<v.a> it = chatSharedMetaSet.metaMap.keySet().iterator();
        while (it.hasNext()) {
            v vVarD = INSTANCE.d(chatSharedMetaSet.metaMap.get(it.next()));
            Map<v.a, v> map = this.metaMap;
            Intrinsics.g(vVarD);
            map.put(vVarD.getMetaType(), vVarD);
        }
    }

    public final v f(v meta) {
        v vVarD = INSTANCE.d(meta);
        Map<v.a, v> map = this.metaMap;
        Intrinsics.g(vVarD);
        return map.put(vVarD.getMetaType(), vVarD);
    }

    public final JSONArray g() {
        JSONArray jSONArray = new JSONArray();
        Iterator<v> it = this.metaMap.values().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().i());
        }
        return jSONArray;
    }

    public x(List<? extends v> list) {
        Intrinsics.j(list, "metaList");
        this.metaMap = new EnumMap(v.a.class);
        for (v vVar : list) {
            this.metaMap.put(vVar.getMetaType(), vVar);
        }
    }

    public x(JSONArray jSONArray) {
        Intrinsics.j(jSONArray, "commonReadableArray");
        this.metaMap = new EnumMap(v.a.class);
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            v vVarB = jSONObjectOptJSONObject != null ? v.INSTANCE.b(jSONObjectOptJSONObject) : null;
            if (vVarB != null) {
                this.metaMap.put(vVarB.getMetaType(), vVarB);
            }
        }
    }
}
