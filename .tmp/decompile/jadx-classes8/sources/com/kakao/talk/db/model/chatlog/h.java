package com.kakao.talk.db.model.chatlog;

import Ry0.C1118q;
import com.kakao.talk.application.App;
import com.kakao.talk.bubble.leverage.model.LeverageAttachment;
import com.kakao.talk.bubble.leverage.model.LeverageInfo;
import com.kakao.talk.bubble.leverage.model.content.calendar.CalendarContent;
import jp.C2844b;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: LeverageChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t8F@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010(\u001a\u00020#2\u0006\u0010\u0012\u001a\u00020#8\u0006@BX\u0086.¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0016\u0010*\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\bR\u0011\u0010+\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b$\u0010\u0016R\u0011\u0010-\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b,\u0010\u0016R\u0011\u0010.\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010/\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0016R\u0011\u00101\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b0\u0010\u0016R\u0014\u00103\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\bR\u0014\u00105\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\u0016R\u0014\u00107\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\u0016¨\u00068"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/h;", "Lcom/kakao/talk/db/model/chatlog/c;", "<init>", "()V", "", "x0", "", "B", "()Ljava/lang/String;", "", "narrative", "maskSpoiler", "G0", "(ZZ)Ljava/lang/String;", "Ljp/a;", "chatRoomType", "Q1", "(Ljp/a;)Z", "value", "i2", "Z", "z2", "()Z", "isForwardable", "x2", "Ljava/lang/Boolean;", "ignoreGrouping", "", "y2", "I", "v2", "()I", "D2", "(I)V", "lastShowItemIndex", "Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;", "A2", "Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;", "w2", "()Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;", "leverageAttachment", "M0", "clipBoardText", "isKakaoMoment", "B2", "isLock", "isAdultMessage", "isCarousel", "C2", "isPC", "i1", "notifyReceiveKey", "H1", "isAlimtalk", "J1", "isBrandtalk", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class h extends c {

    /* JADX INFO: renamed from: A2, reason: from kotlin metadata */
    public LeverageAttachment leverageAttachment;

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public boolean isForwardable;

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    public Boolean ignoreGrouping;

    /* JADX INFO: renamed from: y2, reason: from kotlin metadata */
    public int lastShowItemIndex;

    public final boolean A2() {
        LeverageInfo leverageInfo = w2().getLeverageInfo();
        if (leverageInfo != null) {
            return leverageInfo.K();
        }
        return false;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    /* JADX INFO: renamed from: B */
    public String getDisplayMessage() {
        String strH1 = super.getMessage();
        LeverageInfo leverageInfo = w2().getLeverageInfo();
        if (strH1 == null || StringsKt__StringsKt.z0(strH1) || w2().getCal() != null) {
            CalendarContent cal = w2().getCal();
            strH1 = cal != null ? cal.l() : null;
        }
        if (leverageInfo != null && leverageInfo.M()) {
            strH1 = App.I.a().getString(2132018054);
        }
        if (HU.f.a.d3() && (leverageInfo == null || !C1118q.k(leverageInfo))) {
            strH1 = App.I.a().getString(2132017857);
        }
        if (Rm.a.INSTANCE.g(C2(), H1())) {
            strH1 = App.I.a().getString(2132017857);
        }
        return strH1 == null ? "" : strH1;
    }

    public final boolean B2() {
        LeverageInfo leverageInfo = w2().getLeverageInfo();
        if (leverageInfo != null) {
            return leverageInfo.M();
        }
        return false;
    }

    public final boolean C2() {
        LeverageInfo leverageInfo = w2().getLeverageInfo();
        if (leverageInfo != null) {
            return leverageInfo.Q();
        }
        return true;
    }

    public final void D2(int i) {
        this.lastShowItemIndex = i;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String G0(boolean narrative, boolean maskSpoiler) {
        CalendarContent cal = w2().getCal();
        return (narrative || cal == null) ? super.G0(narrative, maskSpoiler) : cal.j(narrative);
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public boolean H1() {
        LeverageInfo leverageInfo = w2().getLeverageInfo();
        return leverageInfo != null && leverageInfo.A();
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public boolean J1() {
        LeverageInfo leverageInfo = w2().getLeverageInfo();
        return leverageInfo != null && leverageInfo.B();
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String M0() {
        LeverageAttachment leverageAttachmentW2 = w2();
        LeverageInfo leverageInfo = leverageAttachmentW2.getLeverageInfo();
        if (leverageInfo == null || leverageInfo.P() || !C1118q.k(leverageInfo)) {
            return null;
        }
        return leverageInfo.R() ? leverageInfo.getMessage() : Rm.a.INSTANCE.d(leverageInfo).getMessage(leverageAttachmentW2);
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public boolean Q1(EnumC2843a chatRoomType) {
        if (this.ignoreGrouping == null) {
            this.ignoreGrouping = Boolean.FALSE;
            LeverageInfo leverageInfo = w2().getLeverageInfo();
            if (leverageInfo != null) {
                if (leverageInfo.V()) {
                    Boolean bool = this.ignoreGrouping;
                    Intrinsics.g(bool);
                    this.ignoreGrouping = Boolean.valueOf(bool.booleanValue() | leverageInfo.V());
                }
                if (C2844b.s(chatRoomType) && leverageInfo.x()) {
                    Boolean bool2 = this.ignoreGrouping;
                    Intrinsics.g(bool2);
                    this.ignoreGrouping = Boolean.valueOf(bool2.booleanValue() | leverageInfo.x());
                }
                if (C2844b.s(chatRoomType) && leverageInfo.W()) {
                    Boolean bool3 = this.ignoreGrouping;
                    Intrinsics.g(bool3);
                    this.ignoreGrouping = Boolean.valueOf(bool3.booleanValue() | leverageInfo.W());
                }
                if (C2844b.s(chatRoomType) && leverageInfo.B()) {
                    Boolean bool4 = this.ignoreGrouping;
                    Intrinsics.g(bool4);
                    this.ignoreGrouping = Boolean.valueOf(bool4.booleanValue() | leverageInfo.B());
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

    public final LeverageAttachment w2() {
        LeverageAttachment leverageAttachment = this.leverageAttachment;
        if (leverageAttachment != null) {
            return leverageAttachment;
        }
        Intrinsics.B("leverageAttachment");
        return null;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public void x0() {
        this.leverageAttachment = C1118q.p(getAttachment());
    }

    public final boolean x2() {
        LeverageInfo leverageInfo = w2().getLeverageInfo();
        if (leverageInfo != null) {
            return leverageInfo.y();
        }
        return false;
    }

    public final boolean y2() {
        LeverageInfo leverageInfo = w2().getLeverageInfo();
        return leverageInfo != null && leverageInfo.C();
    }

    public final boolean z2() {
        LeverageAttachment leverageAttachmentW2 = w2();
        LeverageInfo leverageInfo = leverageAttachmentW2.getLeverageInfo();
        boolean z = false;
        if (leverageInfo == null) {
            return false;
        }
        if (C1118q.k(leverageInfo) && Rm.a.INSTANCE.d(leverageInfo).isValidItem(leverageAttachmentW2) && leverageInfo.I() && !leverageInfo.C() && !leverageInfo.M() && !leverageInfo.y() && !leverageInfo.W()) {
            z = true;
        }
        this.isForwardable = z;
        return z;
    }
}
