package ls;

import cq.InviteInfo;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: ls.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatInviteInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\nB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\n\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000e¨\u0006\u0011"}, d2 = {"Lls/f;", "", "", "userId", "time", "<init>", "(JJ)V", "Lorg/json/JSONObject;", "c", "()Lorg/json/JSONObject;", "a", "J", "b", "()J", "Lorg/json/JSONObject;", "toJsonObj", "d", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2933f {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int e = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long userId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long time;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final JSONObject toJsonObj = new JSONObject();

    /* JADX INFO: renamed from: ls.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ChatInviteInfo.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lls/f$a;", "", "<init>", "()V", "Lorg/json/JSONObject;", "commonObj", "Lls/f;", "b", "(Lorg/json/JSONObject;)Lls/f;", "Lcq/h;", "inviteInfo", "a", "(Lcq/h;)Lls/f;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final C2933f a(InviteInfo inviteInfo) {
            Intrinsics.j(inviteInfo, "inviteInfo");
            try {
                return new C2933f(inviteInfo.getUserId(), inviteInfo.getTime());
            } catch (Exception unused) {
                return null;
            }
        }

        public final C2933f b(JSONObject commonObj) {
            Intrinsics.j(commonObj, "commonObj");
            try {
                return new C2933f(commonObj.getLong("userId"), commonObj.getLong("time"));
            } catch (Exception unused) {
                return null;
            }
        }

        public Companion() {
        }
    }

    public C2933f(long j, long j2) {
        this.userId = j;
        this.time = j2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getUserId() {
        return this.userId;
    }

    public final JSONObject c() {
        try {
            this.toJsonObj.put("userId", this.userId);
            this.toJsonObj.put("time", this.time);
            return this.toJsonObj;
        } catch (JSONException unused) {
            throw new IllegalStateException("Default properties are wrong.");
        }
    }
}
