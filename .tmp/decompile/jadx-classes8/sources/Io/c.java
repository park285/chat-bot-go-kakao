package Io;

import android.text.Spanned;
import android.widget.TextView;
import com.kakao.talk.widget.chip.type.SpoilerGradientSpan;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C2730t;
import ry0.EnumC1925a;

/* JADX INFO: compiled from: SpoilerLoggable.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0003J\r\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0003J%\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u0003J\u001d\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\n¢\u0006\u0004\b!\u0010\u0003R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R$\u0010(\u001a\u00020\b2\u0006\u0010#\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R$\u0010)\u001a\u00020\b2\u0006\u0010#\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b&\u0010%\u001a\u0004\b$\u0010'R$\u0010+\u001a\u00020\b2\u0006\u0010#\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b*\u0010'¨\u0006,"}, d2 = {"LIo/c;", "", "<init>", "()V", "", "chatId", "", "length", "", "isThreadDetail", "", "g", "(JIZ)V", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lhp/t;", "chatRoom", "j", "(Lcom/kakao/talk/db/model/chatlog/c;Lhp/t;)V", "k", "l", "LOp/c;", "chatMessageType", "h", "(ILOp/c;Lhp/t;)V", "i", "chatRoomId", "Landroid/widget/TextView;", "textView", "f", "(JLandroid/widget/TextView;)Z", "a", "(Ljava/lang/Long;)V", "b", "Ljava/lang/Long;", "value", "c", "Z", "d", "()Z", "lsp", "asp", "e", "usp", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class c {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static Long chatId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static boolean lsp;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static boolean asp;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static boolean usp;
    public static final c a = new c();
    public static final int f = 8;

    public final void a(Long chatId2) {
        if (!Intrinsics.e(chatId, chatId2)) {
            b();
        }
        chatId = chatId2;
    }

    public final void b() {
        chatId = null;
        lsp = false;
        asp = false;
        usp = false;
    }

    public final boolean c() {
        return asp;
    }

    public final boolean d() {
        return lsp;
    }

    public final boolean e() {
        return usp;
    }

    public final boolean f(long chatRoomId, TextView textView) {
        Intrinsics.j(textView, "textView");
        chatId = Long.valueOf(chatRoomId);
        CharSequence charSequenceC = s50.c.c(textView);
        Spanned spanned = charSequenceC instanceof Spanned ? (Spanned) charSequenceC : null;
        SpoilerGradientSpan[] spoilerGradientSpanArr = spanned != null ? (SpoilerGradientSpan[]) spanned.getSpans(0, spanned.length(), SpoilerGradientSpan.class) : null;
        boolean z = true ^ (spoilerGradientSpanArr == null || spoilerGradientSpanArr.length == 0);
        lsp = z;
        return z;
    }

    public final void g(long chatId2, int length, boolean isThreadDetail) {
        EnumC1925a.C002.action(341).e("sl", String.valueOf(length)).e("v", isThreadDetail ? "th" : "c").h();
        Long l = chatId;
        if (l != null && l.longValue() == chatId2) {
            asp = true;
        }
    }

    public final void h(int length, Op.c chatMessageType, C2730t chatRoom) {
        Intrinsics.j(chatMessageType, "chatMessageType");
        Intrinsics.j(chatRoom, "chatRoom");
        EnumC1925a.C002.action(345).e("sl", String.valueOf(length)).e("mt", String.valueOf(chatMessageType.getValue())).e("t", EnumC2843a.INSTANCE.d(chatRoom)).h();
        Long l = chatId;
        long id = chatRoom.getId();
        if (l != null && l.longValue() == id) {
            usp = true;
        }
    }

    public final void i() {
        EnumC1925a.C002.action(346).h();
    }

    public final void j(com.kakao.talk.db.model.chatlog.c chatLog, C2730t chatRoom) {
        Intrinsics.j(chatLog, "chatLog");
        Intrinsics.j(chatRoom, "chatRoom");
        int size = chatLog.getSpoilers().size();
        if (size > 0) {
            EnumC1925a.C002.action(342).e("n", String.valueOf(size)).e("mt", String.valueOf(chatLog.v().getValue())).e("t", EnumC2843a.INSTANCE.d(chatRoom)).e("v", Op.b.j(chatLog.getScope()) ? "th" : "c").h();
        }
    }

    public final void k() {
        EnumC1925a.C002.action(343).h();
    }

    public final void l() {
        EnumC1925a.C002.action(344).h();
    }
}
