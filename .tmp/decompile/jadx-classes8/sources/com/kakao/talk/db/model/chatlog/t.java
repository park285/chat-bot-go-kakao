package com.kakao.talk.db.model.chatlog;

import com.kakao.talk.application.App;
import com.kakao.talk.bubble.reply.ReplyAttachment;
import com.kakao.talk.chat.emoji.EmojiAttachment;
import com.kakao.talk.log.noncrash.ReplyAttachmentNonCrashException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonObject;
import org.json.JSONObject;
import ry0.C0989d;
import ry0.C1560c;
import ry0.InterfaceC1569i;

/* JADX INFO: compiled from: ReplyChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\bJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0013\u0010\u000eJ\u000f\u0010\u0014\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0014\u0010\u000eR$\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158\u0006@BX\u0086.¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR(\u0010\u001f\u001a\u0004\u0018\u00010\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u000e\"\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u0004\u0018\u00010\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u000e¨\u0006\""}, d2 = {"Lcom/kakao/talk/db/model/chatlog/t;", "Lcom/kakao/talk/db/model/chatlog/c;", "<init>", "()V", "", "x0", "", "y2", "()Z", "x2", "z2", "A2", "", "B", "()Ljava/lang/String;", "narrative", "maskSpoiler", "G0", "(ZZ)Ljava/lang/String;", "h", "w2", "Lcom/kakao/talk/bubble/reply/ReplyAttachment;", "value", "i2", "Lcom/kakao/talk/bubble/reply/ReplyAttachment;", "v2", "()Lcom/kakao/talk/bubble/reply/ReplyAttachment;", "replyAttachment", "h1", "l2", "(Ljava/lang/String;)V", "message", "M0", "clipBoardText", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class t extends c {

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public ReplyAttachment replyAttachment;

    public final void A2() {
        if (v2().A() && v2().getAttachOnly()) {
            v2().F(false);
        }
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    /* JADX INFO: renamed from: B */
    public String getDisplayMessage() {
        String strB = super.getDisplayMessage();
        return (strB.length() == 0 && v2().z()) ? App.I.a().getString(2132020619) : strB;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String G0(boolean narrative, boolean maskSpoiler) {
        if (super.getDisplayMessage().length() != 0) {
            return super.G0(narrative, maskSpoiler);
        }
        if (!narrative) {
            return super.G0(narrative, maskSpoiler);
        }
        String string = App.I.a().getString(2132021160);
        Intrinsics.g(string);
        return string;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String M0() {
        return z2() ? "" : super.M0();
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String h() {
        String strN = v2().n();
        return (strN == null || strN.length() == 0) ? super.h() : strN;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    /* JADX INFO: renamed from: h1 */
    public String getMessage() {
        return (this.replyAttachment != null && v2().A() && v2().getAttachOnly()) ? "" : super.getMessage();
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public void l2(String str) {
        super.l2(str);
    }

    public final ReplyAttachment v2() {
        ReplyAttachment replyAttachment = this.replyAttachment;
        if (replyAttachment != null) {
            return replyAttachment;
        }
        Intrinsics.B("replyAttachment");
        return null;
    }

    public final String w2() {
        String strS;
        String strS2;
        String strH = h();
        if (strH == null || (strS = iy0.s.S(strH, ".webp", ".png", false, 4, (Object) null)) == null || (strS2 = iy0.s.S(strS, ".gif", ".png", false, 4, (Object) null)) == null) {
            return null;
        }
        return v() != Op.c.Spritecon ? iy0.s.S(strS2, "emot_", "thum_", false, 4, (Object) null) : strS2;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public void x0() {
        String attachment = getAttachment();
        if (attachment == null || attachment.length() == 0) {
            this.replyAttachment = new ReplyAttachment(0L, 0L, (String) null, 0, 0L, (List) null, (List) null, 0, false, (JsonObject) null, (EmojiAttachment) null, (List) null, 4095, (DefaultConstructorMarker) null);
            return;
        }
        try {
            try {
                ReplyAttachment.Companion companion = ReplyAttachment.INSTANCE;
                Ry0.b bVarA = companion.a();
                bVarA.a();
                this.replyAttachment = (ReplyAttachment) bVarA.c(companion.serializer(), attachment);
            } catch (Exception unused) {
                this.replyAttachment = new ReplyAttachment(new JSONObject(attachment));
            }
        } catch (Exception e) {
            this.replyAttachment = new ReplyAttachment(0L, 0L, (String) null, 0, 0L, (List) null, (List) null, 0, false, (JsonObject) null, (EmojiAttachment) null, (List) null, 4095, (DefaultConstructorMarker) null);
            InterfaceC1569i.a.a(C1560c.a.j(), new ReplyAttachmentNonCrashException(e), null, 2, null);
        }
    }

    public final boolean x2() {
        return v2().x();
    }

    public final boolean y2() {
        if (!HU.f.a.I2()) {
            return false;
        }
        long userId = C0989d.a(Kp.b.a).getUserId();
        return userId != getUserId() && v2().getSrcUserId() == userId;
    }

    public final boolean z2() {
        return v2().getAttachOnly();
    }
}
