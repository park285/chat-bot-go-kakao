package com.kakao.talk.db.model.chatlog;

import com.kakao.talk.application.App;
import com.kakao.talk.bubble.universal.validator.UniversalPublicData;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import wn.UniversalViewData;
import zn.b;

/* JADX INFO: compiled from: UniversalChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rR(\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R(\u0010\u001a\u001a\u0004\u0018\u00010\u00152\b\u0010\u000f\u001a\u0004\u0018\u00010\u00158\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\bR\u0011\u0010\u001e\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u001dR\u0016\u0010 \u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\b¨\u0006!"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/y;", "Lcom/kakao/talk/db/model/chatlog/c;", "<init>", "()V", "", "x0", "", "B", "()Ljava/lang/String;", "Ljp/a;", "chatRoomType", "", "Q1", "(Ljp/a;)Z", "Lwn/j;", "value", "i2", "Lwn/j;", "w2", "()Lwn/j;", "universalViewData", "Lcom/kakao/talk/bubble/universal/validator/UniversalPublicData;", "x2", "Lcom/kakao/talk/bubble/universal/validator/UniversalPublicData;", "getUniversalPublicData", "()Lcom/kakao/talk/bubble/universal/validator/UniversalPublicData;", "universalPublicData", "v2", "tid", "()Z", "isForwardable", "M0", "clipBoardText", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class y extends c {

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public UniversalViewData universalViewData;

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    public UniversalPublicData universalPublicData;

    @Override // com.kakao.talk.db.model.chatlog.c
    /* JADX INFO: renamed from: B */
    public String getDisplayMessage() {
        if (HU.f.a.d3() || HU.c.a.s()) {
            try {
                Result.Companion companion = Result.D;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                Result.b(ResultKt.a(th));
            }
            if (zn.a.a.b(this.universalPublicData)) {
                String string = App.I.a().getString(2132017857);
                Intrinsics.i(string, "getString(...)");
                return string;
            }
            Result.b(Unit.a);
            UniversalPublicData universalPublicData = this.universalPublicData;
            if (universalPublicData != null && universalPublicData.o()) {
                String string2 = App.I.a().getString(2132017857);
                Intrinsics.i(string2, "getString(...)");
                return string2;
            }
        }
        UniversalPublicData universalPublicData2 = this.universalPublicData;
        if (universalPublicData2 == null || !universalPublicData2.n()) {
            return super.p();
        }
        String string3 = App.I.a().getString(2132018054);
        Intrinsics.i(string3, "getString(...)");
        return string3;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String M0() {
        UniversalViewData universalViewData = this.universalViewData;
        if (universalViewData != null) {
            return universalViewData.getSearchableTexts();
        }
        return null;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public boolean Q1(EnumC2843a chatRoomType) {
        UniversalPublicData universalPublicData = this.universalPublicData;
        if ((universalPublicData != null ? universalPublicData.getAD() : null) != null) {
            return true;
        }
        return super.Q1(chatRoomType);
    }

    public final String v2() {
        JSONObject jSONObjectZ1 = z1();
        Object objOpt = jSONObjectZ1 != null ? jSONObjectZ1.opt("tid") : null;
        if (objOpt instanceof String) {
            return (String) objOpt;
        }
        return null;
    }

    /* JADX INFO: renamed from: w2, reason: from getter */
    public final UniversalViewData getUniversalViewData() {
        return this.universalViewData;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public void x0() {
        sn.b bVar = sn.b.a;
        this.universalViewData = bVar.h(z1());
        this.universalPublicData = bVar.j(z1());
    }

    public final boolean x2() {
        UniversalPublicData universalPublicData = this.universalPublicData;
        if (universalPublicData == null || !universalPublicData.m()) {
            return false;
        }
        return zn.a.a.d(this) instanceof b.Success;
    }
}
