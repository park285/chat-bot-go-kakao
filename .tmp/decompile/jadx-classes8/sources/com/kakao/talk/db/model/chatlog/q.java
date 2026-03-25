package com.kakao.talk.db.model.chatlog;

import Ry0.C2534m;
import cn.EnumC1821a;
import com.kakao.talk.application.App;
import com.kakao.talk.bubble.plusleverage.model.PlusLeverageAttachment;
import com.kakao.talk.bubble.plusleverage.model.PlusLeverageInfo;
import com.kakao.talk.bubble.plusleverage.model.content.calendar.PlusCalendarContent;
import jp.C2844b;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: PlusLeverageChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010#\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d8\u0006@BX\u0086.¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0016\u0010%\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\bR\u0011\u0010'\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010&R\u0011\u0010(\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010&R\u0011\u0010*\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b)\u0010&R\u0014\u0010,\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\bR\u0014\u0010.\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010&R\u0014\u00100\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010&¨\u00061"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/q;", "Lcom/kakao/talk/db/model/chatlog/c;", "<init>", "()V", "", "x0", "", "B", "()Ljava/lang/String;", "", "narrative", "maskSpoiler", "G0", "(ZZ)Ljava/lang/String;", "Ljp/a;", "chatRoomType", "Q1", "(Ljp/a;)Z", "i2", "Ljava/lang/Boolean;", "ignoreGrouping", "", "x2", "I", "v2", "()I", "A2", "(I)V", "lastShowItemIndex", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;", "value", "y2", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;", "w2", "()Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;", "leverageAttachment", "M0", "clipBoardText", "()Z", "isLock", "isAdultMessage", "z2", "isPC", "i1", "notifyReceiveKey", "H1", "isAlimtalk", "J1", "isBrandtalk", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class q extends c {

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public Boolean ignoreGrouping;

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    public int lastShowItemIndex;

    /* JADX INFO: renamed from: y2, reason: from kotlin metadata */
    public PlusLeverageAttachment leverageAttachment;

    public final void A2(int i) {
        this.lastShowItemIndex = i;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String B() {
        String message = super.getMessage();
        PlusLeverageInfo leverageInfo = w2().getLeverageInfo();
        if (message == null || StringsKt__StringsKt.z0(message) || w2().getCal() != null) {
            message = leverageInfo != null ? leverageInfo.getMessage() : null;
        }
        if (leverageInfo != null && leverageInfo.K()) {
            message = App.I.a().getString(2132018054);
        }
        if (HU.f.a.d3() && (leverageInfo == null || !C2534m.f(leverageInfo))) {
            message = App.I.a().getString(2132017857);
        }
        if (H1() && Rm.a.INSTANCE.g(z2(), true)) {
            message = App.I.a().getString(2132017857);
        }
        return message == null ? "" : message;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String G0(boolean narrative, boolean maskSpoiler) {
        PlusCalendarContent cal = w2().getCal();
        return (narrative || cal == null) ? super.G0(narrative, maskSpoiler) : cal.b(narrative);
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public boolean H1() {
        PlusLeverageInfo leverageInfo = w2().getLeverageInfo();
        return leverageInfo != null && leverageInfo.D();
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public boolean J1() {
        PlusLeverageInfo leverageInfo = w2().getLeverageInfo();
        return leverageInfo != null && leverageInfo.F();
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String M0() {
        PlusLeverageAttachment plusLeverageAttachmentW2 = w2();
        PlusLeverageInfo leverageInfo = plusLeverageAttachmentW2.getLeverageInfo();
        if (leverageInfo != null && C2534m.f(leverageInfo)) {
            return leverageInfo.P() ? leverageInfo.getMessage() : EnumC1821a.INSTANCE.c(leverageInfo).getMessage(plusLeverageAttachmentW2);
        }
        return null;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public boolean Q1(EnumC2843a chatRoomType) {
        if (this.ignoreGrouping == null) {
            this.ignoreGrouping = Boolean.FALSE;
            PlusLeverageInfo leverageInfo = w2().getLeverageInfo();
            if (leverageInfo != null) {
                if (leverageInfo.T()) {
                    Boolean bool = this.ignoreGrouping;
                    Intrinsics.g(bool);
                    this.ignoreGrouping = Boolean.valueOf(bool.booleanValue() | leverageInfo.T());
                }
                if (C2844b.s(chatRoomType) && leverageInfo.B()) {
                    Boolean bool2 = this.ignoreGrouping;
                    Intrinsics.g(bool2);
                    this.ignoreGrouping = Boolean.valueOf(bool2.booleanValue() | leverageInfo.B());
                }
                if (C2844b.s(chatRoomType) && leverageInfo.E()) {
                    Boolean bool3 = this.ignoreGrouping;
                    Intrinsics.g(bool3);
                    this.ignoreGrouping = Boolean.valueOf(bool3.booleanValue() | leverageInfo.E());
                }
                if (C2844b.s(chatRoomType) && leverageInfo.F()) {
                    Boolean bool4 = this.ignoreGrouping;
                    Intrinsics.g(bool4);
                    this.ignoreGrouping = Boolean.valueOf(bool4.booleanValue() | leverageInfo.F());
                }
            }
        }
        Boolean bool5 = this.ignoreGrouping;
        Intrinsics.g(bool5);
        return bool5.booleanValue();
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String i1() {
        JSONObject jSONObject = get_attachmentJson();
        String strOptString = jSONObject != null ? jSONObject.optString("ka") : null;
        return strOptString == null ? "" : strOptString;
    }

    /* JADX INFO: renamed from: v2, reason: from getter */
    public final int getLastShowItemIndex() {
        return this.lastShowItemIndex;
    }

    public final PlusLeverageAttachment w2() {
        PlusLeverageAttachment plusLeverageAttachment = this.leverageAttachment;
        if (plusLeverageAttachment != null) {
            return plusLeverageAttachment;
        }
        Intrinsics.B("leverageAttachment");
        return null;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public void x0() {
        this.leverageAttachment = C2534m.l(getAttachment());
    }

    public final boolean x2() {
        PlusLeverageInfo leverageInfo = w2().getLeverageInfo();
        if (leverageInfo != null) {
            return leverageInfo.C();
        }
        return false;
    }

    public final boolean y2() {
        PlusLeverageInfo leverageInfo = w2().getLeverageInfo();
        if (leverageInfo != null) {
            return leverageInfo.K();
        }
        return false;
    }

    public final boolean z2() {
        PlusLeverageInfo leverageInfo = w2().getLeverageInfo();
        if (leverageInfo != null) {
            return leverageInfo.N();
        }
        return true;
    }
}
