package ry0;

import com.kakao.talk.plusfriend.model.PlusChatStatus;
import com.kakao.talk.plusfriend.model.PlusFriendProfile;
import com.kakao.talk.plusfriend.model.PlusFriendUrls;
import com.kakao.talk.plusfriend.model.ProfileHomeInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.json.JsonObject;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: gs.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendVField.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0013B\u001d\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R.\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00188F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\tR(\u0010 \u001a\u0004\u0018\u00010\u00022\b\u0010 \u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\t\"\u0004\b!\u0010\"R$\u0010#\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010(\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010%\"\u0004\b)\u0010'¨\u0006*"}, d2 = {"Lgs/d;", "", "", "jsonString", "", "isPlusFriend", "<init>", "(Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "Lcom/kakao/talk/plusfriend/model/PlusChatStatus;", "plusChatStatus", "", "j", "(Lcom/kakao/talk/plusfriend/model/PlusChatStatus;)V", "fromJsonObject", "d", "(Z)Lcom/kakao/talk/plusfriend/model/PlusChatStatus;", "Lorg/json/JSONObject;", "a", "Lorg/json/JSONObject;", "jsonObject", "b", "Lcom/kakao/talk/plusfriend/model/PlusChatStatus;", "Lcom/kakao/talk/plusfriend/model/PlusFriendProfile;", "plusFriendProfile", "c", "Lcom/kakao/talk/plusfriend/model/PlusFriendProfile;", "e", "()Lcom/kakao/talk/plusfriend/model/PlusFriendProfile;", "k", "(Lcom/kakao/talk/plusfriend/model/PlusFriendProfile;)V", "countryIso", "h", "(Ljava/lang/String;)V", "isBlockedNonCertifiedTMS", "f", "()Z", "g", "(Z)V", "memorial", "i", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2543d {
    public static final int e = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final JSONObject jsonObject;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public PlusChatStatus plusChatStatus;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public PlusFriendProfile plusFriendProfile;

    @JvmOverloads
    public C2543d(String str, boolean z) {
        Object objB;
        Object objB2;
        try {
            Result.Companion companion = Result.D;
            objB = Result.b((str == null || StringsKt__StringsKt.z0(str)) ? new JSONObject() : new JSONObject(str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        Result.e(objB);
        this.jsonObject = (JSONObject) (Result.g(objB) ? new JSONObject() : objB);
        if (z) {
            try {
                PlusFriendProfile plusFriendProfileE = e();
                k(plusFriendProfileE == null ? new PlusFriendProfile(0L, false, (String) null, false, (ProfileHomeInfo) null, 0L, (List) null, (String) null, (PlusFriendUrls) null, false, false, 2047, (DefaultConstructorMarker) null) : plusFriendProfileE);
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.D;
                objB2 = Result.b(ResultKt.a(th2));
            }
        }
        objB2 = Result.b(Unit.a);
        Result.e(objB2);
    }

    public final String a() {
        return this.jsonObject.optString("countryIso", null);
    }

    public final String b() {
        String string = this.jsonObject.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public final boolean c() {
        return this.jsonObject.optBoolean("memorial", false);
    }

    public final PlusChatStatus d(boolean fromJsonObject) {
        PlusChatStatus plusChatStatus = this.plusChatStatus;
        if (plusChatStatus != null && !fromJsonObject) {
            return plusChatStatus;
        }
        Object objOpt = this.jsonObject.opt("plusChatStatus");
        JsonObject jsonObject = objOpt instanceof JsonObject ? (JsonObject) objOpt : null;
        if (jsonObject != null) {
            this.plusChatStatus = PlusChatStatus.Companion.create(jsonObject.toString(), (Long) null, (Long) null);
        }
        return this.plusChatStatus;
    }

    public final PlusFriendProfile e() {
        PlusFriendProfile plusFriendProfile = this.plusFriendProfile;
        if (plusFriendProfile != null) {
            return plusFriendProfile;
        }
        Object objOpt = this.jsonObject.opt("plusFriendProfile");
        JSONObject jSONObject = objOpt instanceof JSONObject ? (JSONObject) objOpt : null;
        if (jSONObject != null) {
            PlusFriendProfile.Companion companion = PlusFriendProfile.Companion;
            String string = jSONObject.toString();
            Intrinsics.i(string, "toString(...)");
            this.plusFriendProfile = companion.createPlusFriendProfile(string);
        }
        return this.plusFriendProfile;
    }

    public final boolean f() {
        return this.jsonObject.optBoolean("isBlockedNonCertifiedTMS", false);
    }

    public final void g(boolean z) {
        Object objB;
        try {
            Result.Companion companion = Result.D;
            objB = Result.b(this.jsonObject.put("isBlockedNonCertifiedTMS", z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        Result.e(objB);
    }

    public final void h(String str) {
        Object objB;
        try {
            Result.Companion companion = Result.D;
            objB = Result.b(this.jsonObject.put("countryIso", str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        Result.e(objB);
    }

    public final void i(boolean z) {
        Object objB;
        try {
            Result.Companion companion = Result.D;
            objB = Result.b(this.jsonObject.put("memorial", z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        Result.e(objB);
    }

    public final void j(PlusChatStatus plusChatStatus) throws JSONException {
        Intrinsics.j(plusChatStatus, "plusChatStatus");
        this.plusChatStatus = plusChatStatus;
        this.jsonObject.put("plusChatStatus", plusChatStatus.createJsonObject());
    }

    public final void k(PlusFriendProfile plusFriendProfile) throws JSONException {
        this.plusFriendProfile = plusFriendProfile;
        this.jsonObject.put("plusFriendProfile", plusFriendProfile != null ? PlusFriendProfile.Companion.createJSONObject(plusFriendProfile) : null);
    }

    public String toString() {
        return "VField : " + b();
    }

    public /* synthetic */ C2543d(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z);
    }
}
