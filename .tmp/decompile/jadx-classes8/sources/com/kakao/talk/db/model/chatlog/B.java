package com.kakao.talk.db.model.chatlog;

import com.kakao.talk.application.App;
import com.kakao.talk.db.model.chatlog.B;
import com.kakao.talk.module.vox.domain.model.VoiceroomCallInfo;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import nN.b;
import nN.d;
import nN.f;
import org.json.JSONObject;
import ry0.C1079d;

/* JADX INFO: compiled from: VoxRoomChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0006R\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00138FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001c\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/B;", "Lcom/kakao/talk/db/model/chatlog/c;", "<init>", "()V", "", "B", "()Ljava/lang/String;", "", "narrative", "maskSpoiler", "G0", "(ZZ)Ljava/lang/String;", "Lcom/kakao/talk/module/vox/domain/model/VoiceroomCallInfo;", "D2", "()Lcom/kakao/talk/module/vox/domain/model/VoiceroomCallInfo;", "A2", "()Z", "B2", "x2", "Lorg/json/JSONObject;", "i2", "Lkotlin/Lazy;", "y2", "()Lorg/json/JSONObject;", "jsonObject", "LnN/f;", "z2", "()LnN/f;", "voxRoomMessageType", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class B extends c {

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public final Lazy jsonObject = LazyKt__LazyJVMKt.b(new Function0() { // from class: hs.p0
        public final Object invoke() {
            return B.C2(this.C);
        }
    });

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    public final Lazy voxRoomMessageType = LazyKt__LazyJVMKt.b(new Function0() { // from class: hs.q0
        public final Object invoke() {
            return B.E2(this.C);
        }
    });

    public static final JSONObject C2(B b) {
        try {
            return b.get_attachmentJson();
        } catch (Exception unused) {
            return null;
        }
    }

    public static final nN.f E2(B b) {
        JSONObject jSONObjectY2 = b.y2();
        if (jSONObjectY2 != null) {
            f.a aVar = nN.f.a;
            String strOptString = jSONObjectY2.optString("type");
            Intrinsics.i(strOptString, "optString(...)");
            nN.f fVarA = aVar.a(strOptString);
            if (fVarA != null) {
                return fVarA;
            }
        }
        return f.b.b;
    }

    public final boolean A2() {
        if (lN.b.C.d()) {
            return Intrinsics.e(z2(), d.b.b);
        }
        return false;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String B() {
        nN.f fVarZ2 = z2();
        if (Intrinsics.e(fVarZ2, b.b.b)) {
            String string = App.I.a().getString(2132020884);
            Intrinsics.g(string);
            return string;
        }
        if (Intrinsics.e(fVarZ2, d.b.b)) {
            String string2 = App.I.a().getString(2132020802);
            Intrinsics.g(string2);
            return string2;
        }
        if (Intrinsics.e(fVarZ2, b.a.b) || Intrinsics.e(fVarZ2, d.a.b)) {
            return x2();
        }
        String string3 = App.I.a().getString(2132021384);
        Intrinsics.g(string3);
        return string3;
    }

    public final boolean B2() {
        return Intrinsics.e(z2(), f.b.b);
    }

    public final VoiceroomCallInfo D2() {
        Object objB;
        VoiceroomCallInfo voiceroomCallInfo;
        try {
            Result.Companion companion = Result.D;
            JSONObject jSONObjectY2 = y2();
            if (jSONObjectY2 != null) {
                long chatRoomId = getChatRoomId();
                long userId = getUserId();
                long jD = r50.j.d(jSONObjectY2.getString("callId"), 0L);
                String string = jSONObjectY2.getString("csIP");
                Intrinsics.i(string, "getString(...)");
                String string2 = jSONObjectY2.getString("csIP6");
                Intrinsics.i(string2, "getString(...)");
                voiceroomCallInfo = new VoiceroomCallInfo(chatRoomId, userId, jD, string, string2, jSONObjectY2.getInt("csPort"));
            } else {
                voiceroomCallInfo = null;
            }
            objB = Result.b(voiceroomCallInfo);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        return (VoiceroomCallInfo) (Result.g(objB) ? null : objB);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.kakao.talk.db.model.chatlog.c
    public String G0(boolean narrative, boolean maskSpoiler) throws NoWhenBranchMatchedException {
        nN.f fVarZ2 = z2();
        if (Intrinsics.e(fVarZ2, b.b.b)) {
            String string = App.I.a().getString(2132020855);
            Intrinsics.g(string);
            return string;
        }
        if (Intrinsics.e(fVarZ2, b.a.b)) {
            String string2 = App.I.a().getString(2132020883);
            Intrinsics.i(string2, "getString(...)");
            if (!narrative) {
                return string2;
            }
            return string2 + " " + x2();
        }
        if (Intrinsics.e(fVarZ2, d.b.b)) {
            String string3 = App.I.a().getString(2132020858);
            Intrinsics.g(string3);
            return string3;
        }
        if (!Intrinsics.e(fVarZ2, d.a.b)) {
            if (!Intrinsics.e(fVarZ2, f.b.b)) {
                throw new NoWhenBranchMatchedException();
            }
            String string4 = App.I.a().getString(2132021384);
            Intrinsics.g(string4);
            return string4;
        }
        String string5 = App.I.a().getString(2132026509);
        Intrinsics.i(string5, "getString(...)");
        if (!narrative) {
            return string5;
        }
        return string5 + " " + x2();
    }

    public final String x2() {
        JSONObject jSONObjectY2 = y2();
        long jD = r50.j.d(jSONObjectY2 != null ? jSONObjectY2.optString("duration") : null, 0L);
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String str = String.format(Locale.US, "%s", Arrays.copyOf(new Object[]{C1079d.b(jD * ((long) 1000), false, 2, null)}, 1));
        Intrinsics.i(str, "format(...)");
        return str;
    }

    public final JSONObject y2() {
        return (JSONObject) this.jsonObject.getValue();
    }

    public final nN.f z2() {
        return (nN.f) this.voxRoomMessageType.getValue();
    }
}
