package com.kakao.talk.db.model.chatlog;

import Ry0.C0809d;
import com.kakao.talk.application.App;
import com.kakao.talk.bubble.alimtalk.AlimtalkType;
import com.kakao.talk.bubble.alimtalk.model.AlimtalkAttachment;
import com.kakao.talk.bubble.alimtalk.model.AlimtalkInfo;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: renamed from: com.kakao.talk.db.model.chatlog.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AlimtalkChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001c\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001d\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0019R\u0011\u0010\u001f\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0019R\u0016\u0010!\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\bR\u0014\u0010#\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\bR\u0014\u0010%\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u0019¨\u0006&"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/a;", "Lcom/kakao/talk/db/model/chatlog/c;", "<init>", "()V", "", "x0", "", "B", "()Ljava/lang/String;", "Ljp/a;", "chatRoomType", "", "Q1", "(Ljp/a;)Z", "Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;", "i2", "Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;", "v2", "()Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;", "z2", "(Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;)V", "alimtalkAttachment", "x2", "Z", "w2", "()Z", "A2", "(Z)V", "isForceRefresh", "isLock", "y2", "isPC", "M0", "clipBoardText", "i1", "notifyReceiveKey", "H1", "isAlimtalk", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1899a extends c {

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public AlimtalkAttachment alimtalkAttachment;

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    public boolean isForceRefresh;

    public final void A2(boolean z) {
        this.isForceRefresh = z;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    /* JADX INFO: renamed from: B */
    public String getDisplayMessage() {
        String strP = super.p();
        AlimtalkInfo info = v2().getInfo();
        if (StringsKt__StringsKt.z0(strP)) {
            strP = info != null ? info.getMessage() : null;
            if (strP == null) {
                strP = "";
            }
        }
        if (info != null && info.getIsLock()) {
            strP = App.I.a().getString(2132018054);
        }
        if (HU.f.a.d3() && (info == null || !info.o())) {
            strP = App.I.a().getString(2132017857);
        }
        return Rm.a.INSTANCE.g(y2(), true) ? App.I.a().getString(2132017857) : strP;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public boolean H1() {
        return true;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String M0() {
        AlimtalkInfo info = v2().getInfo();
        if (info == null || !info.o()) {
            return null;
        }
        return AlimtalkType.INSTANCE.d(v2().getInfo()).getMessage(v2());
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public boolean Q1(EnumC2843a chatRoomType) {
        return true;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String i1() {
        String ackReceiveKey = v2().getAckReceiveKey();
        return ackReceiveKey == null ? "" : ackReceiveKey;
    }

    public final AlimtalkAttachment v2() {
        AlimtalkAttachment alimtalkAttachment = this.alimtalkAttachment;
        if (alimtalkAttachment != null) {
            return alimtalkAttachment;
        }
        Intrinsics.B("alimtalkAttachment");
        return null;
    }

    /* JADX INFO: renamed from: w2, reason: from getter */
    public final boolean getIsForceRefresh() {
        return this.isForceRefresh;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public void x0() {
        String attachment = getAttachment();
        if (attachment != null) {
            z2(C0809d.c(attachment));
        }
    }

    public final boolean x2() {
        AlimtalkInfo info = v2().getInfo();
        if (info != null) {
            return info.getIsLock();
        }
        return false;
    }

    public final boolean y2() {
        Boolean pc;
        AlimtalkInfo info = v2().getInfo();
        if (info == null || (pc = info.getPc()) == null) {
            return true;
        }
        return pc.booleanValue();
    }

    public final void z2(AlimtalkAttachment alimtalkAttachment) {
        Intrinsics.j(alimtalkAttachment, "<set-?>");
        this.alimtalkAttachment = alimtalkAttachment;
    }
}
