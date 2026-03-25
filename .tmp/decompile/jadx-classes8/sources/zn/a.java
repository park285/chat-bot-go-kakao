package zn;

import HU.f;
import com.kakao.talk.bubble.universal.validator.UniversalPublicData;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import ry0.C1072I;
import zf.p1;
import zn.b;

/* JADX INFO: compiled from: UniversalDataValidator.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lzn/a;", "", "<init>", "()V", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lzn/b;", "Lcom/kakao/talk/bubble/universal/validator/UniversalPublicData;", "d", "(Lcom/kakao/talk/db/model/chatlog/c;)Lzn/b;", "data", "", "b", "(Lcom/kakao/talk/bubble/universal/validator/UniversalPublicData;)Z", "Lorg/json/JSONObject;", "json", "c", "(Lorg/json/JSONObject;)Lcom/kakao/talk/bubble/universal/validator/UniversalPublicData;", "a", "(Lorg/json/JSONObject;Lcom/kakao/talk/bubble/universal/validator/UniversalPublicData;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a {
    public static final a a = new a();

    public final boolean a(JSONObject json, UniversalPublicData data) {
        try {
            JSONObject jSONObjectOptJSONObject = json.optJSONObject("C");
            JSONObject jSONObjectOptJSONObject2 = json.optJSONObject("L");
            String strOptString = json.optString("TID");
            String me = data != null ? data.getME() : null;
            if (me != null && !StringsKt__StringsKt.z0(me)) {
                String va = data != null ? data.getVA() : null;
                if (va != null && !StringsKt__StringsKt.z0(va)) {
                    String sid = data != null ? data.getSID() : null;
                    if (sid != null && !StringsKt__StringsKt.z0(sid)) {
                        String did = data != null ? data.getDID() : null;
                        if (did != null && !StringsKt__StringsKt.z0(did) && jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() != 0 && strOptString != null && !StringsKt__StringsKt.z0(strOptString)) {
                            return !Intrinsics.e("view", jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("type", "") : null);
                        }
                        return true;
                    }
                    return true;
                }
                return true;
            }
            return true;
        } catch (Exception e) {
            throw new IllegalArgumentException("Error checking unsupported data: " + e.getMessage());
        }
    }

    public final boolean b(UniversalPublicData data) {
        Object objB;
        String va;
        KotlinVersion kotlinVersionA = C1072I.a("26.2.1");
        try {
            Result.Companion companion = Result.D;
            objB = Result.b((data == null || (va = data.getVA()) == null) ? null : C1072I.a(va));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        KotlinVersion kotlinVersion = (KotlinVersion) (Result.g(objB) ? null : objB);
        if (kotlinVersion != null) {
            return kotlinVersionA.a(kotlinVersion) < 0;
        }
        throw new IllegalArgumentException("Invalid version format in public data");
    }

    public final UniversalPublicData c(JSONObject json) {
        return sn.b.a.j(json);
    }

    public final b<UniversalPublicData> d(com.kakao.talk.db.model.chatlog.c chatLog) {
        Object objB;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (chatLog != null) {
            int i = 1;
            if (chatLog.c2()) {
                JSONObject jSONObject = chatLog.get_attachmentJson();
                if (jSONObject == null) {
                    return new b.UnsupportedData(defaultConstructorMarker, i, defaultConstructorMarker);
                }
                UniversalPublicData universalPublicDataC = c(jSONObject);
                if (universalPublicDataC == null) {
                    return new b.UnsupportedData(defaultConstructorMarker, i, defaultConstructorMarker);
                }
                try {
                    Result.Companion companion = Result.D;
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.D;
                    objB = Result.b(ResultKt.a(th));
                }
                if (a(jSONObject, universalPublicDataC)) {
                    return new b.UnsupportedData(universalPublicDataC);
                }
                if (b(universalPublicDataC)) {
                    return new b.UnsupportedVersion(universalPublicDataC);
                }
                if (!f.a.d3() && !HU.c.a.s()) {
                    i = 0;
                }
                if (universalPublicDataC.o() && i != 0) {
                    return new b.MobileOnlyCover(universalPublicDataC);
                }
                if (universalPublicDataC.n() && p1.a.J().isLocked()) {
                    return new b.LockCover(universalPublicDataC);
                }
                if (universalPublicDataC.l() && p1.a.H().isNeedCover()) {
                    return new b.AdultCover(universalPublicDataC);
                }
                objB = Result.b(Unit.a);
                return Result.e(objB) == null ? new b.Success(universalPublicDataC) : new b.UnsupportedData(universalPublicDataC);
            }
        }
        return new b.UnsupportedData(null);
    }
}
