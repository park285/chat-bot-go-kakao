package ls;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.C1560c;
import ry0.InterfaceC1569i;

/* JADX INFO: renamed from: ls.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatInviteInfoSet.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0016B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0017\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0011\u0010\u001b\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001c"}, d2 = {"Lls/g;", "", "<init>", "()V", "Lorg/json/JSONArray;", "commonReadableArray", "(Lorg/json/JSONArray;)V", "Lls/f;", "inviteInfo", "c", "(Lls/f;)Lls/f;", "", "userId", "d", "(J)Lls/f;", "ChatInviteInfoSet", "", "b", "(Lls/g;)V", "e", "()Lorg/json/JSONArray;", "", "a", "Ljava/util/Map;", "inviteMap", "", "()I", "size", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2934g {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int c = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Map<Long, C2933f> inviteMap;

    /* JADX INFO: renamed from: ls.g$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ChatInviteInfoSet.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lls/g$a;", "", "<init>", "()V", "", "inviteInfoString", "Lls/g;", "a", "(Ljava/lang/String;)Lls/g;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final C2934g a(String inviteInfoString) {
            if (inviteInfoString != null && !StringsKt__StringsKt.z0(inviteInfoString)) {
                try {
                    return new C2934g(new JSONArray(inviteInfoString));
                } catch (JSONException e) {
                    InterfaceC1569i.a.a(C1560c.a.j(), e, null, 2, null);
                }
            }
            return null;
        }

        public Companion() {
        }
    }

    public C2934g() {
        this.inviteMap = new HashMap();
    }

    public final int a() {
        return this.inviteMap.size();
    }

    public final void b(C2934g ChatInviteInfoSet) {
        Intrinsics.j(ChatInviteInfoSet, "ChatInviteInfoSet");
        Iterator<Long> it = ChatInviteInfoSet.inviteMap.keySet().iterator();
        while (it.hasNext()) {
            long jLongValue = it.next().longValue();
            C2933f c2933f = ChatInviteInfoSet.inviteMap.get(Long.valueOf(jLongValue));
            Intrinsics.g(c2933f);
            C2933f c2933f2 = new C2933f(jLongValue, c2933f.getTime());
            this.inviteMap.put(Long.valueOf(jLongValue), c2933f2);
        }
    }

    public final C2933f c(C2933f inviteInfo) {
        Intrinsics.j(inviteInfo, "inviteInfo");
        C2933f c2933f = new C2933f(inviteInfo.getUserId(), inviteInfo.getTime());
        return this.inviteMap.put(Long.valueOf(c2933f.getUserId()), c2933f);
    }

    public final C2933f d(long userId) {
        return this.inviteMap.remove(Long.valueOf(userId));
    }

    public final JSONArray e() {
        JSONArray jSONArray = new JSONArray();
        Iterator<C2933f> it = this.inviteMap.values().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().c());
        }
        return jSONArray;
    }

    public C2934g(JSONArray jSONArray) {
        Intrinsics.j(jSONArray, "commonReadableArray");
        this.inviteMap = new HashMap();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            C2933f c2933fB = jSONObjectOptJSONObject != null ? C2933f.INSTANCE.b(jSONObjectOptJSONObject) : null;
            if (c2933fB != null) {
                this.inviteMap.put(Long.valueOf(c2933fB.getUserId()), c2933fB);
            }
        }
    }
}
