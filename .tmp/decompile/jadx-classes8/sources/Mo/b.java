package Mo;

import Lo.u;
import Ro.BotCommandLog;
import com.kakao.talk.util.DataBaseResourceCrypto;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ry0.C0989d;

/* JADX INFO: compiled from: BotCommandLogModelMapper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\u0007\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/c;", "LRo/d;", "b", "(Lcom/kakao/talk/db/model/chatlog/c;)LRo/d;", "LLo/u;", "c", "(LRo/d;)LLo/u;", "a", "(LLo/u;)LRo/d;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class b {
    public static final BotCommandLog a(u uVar) {
        Intrinsics.j(uVar, "<this>");
        String message = uVar.getMessage();
        String attachment = uVar.getAttachment();
        try {
            DataBaseResourceCrypto dataBaseResourceCryptoB = DataBaseResourceCrypto.a.b(C0989d.a(Kp.b.a).getUserId(), uVar.getEncType());
            if (message != null) {
                message = dataBaseResourceCryptoB.b(message);
            }
            if (attachment != null) {
                attachment = dataBaseResourceCryptoB.b(attachment);
            }
        } catch (Exception unused) {
            message = uVar.getMessage();
            attachment = uVar.getAttachment();
        }
        return new BotCommandLog(uVar.getId(), message, attachment, uVar.getBookmarkAt());
    }

    public static final BotCommandLog b(com.kakao.talk.db.model.chatlog.c cVar) {
        Intrinsics.j(cVar, "<this>");
        return new BotCommandLog(0L, cVar.h1(), cVar.getAttachment(), 0L, 9, null);
    }

    public static final u c(BotCommandLog botCommandLog) {
        int iD;
        Intrinsics.j(botCommandLog, "<this>");
        String message = botCommandLog.getMessage();
        String attachment = botCommandLog.getAttachment();
        try {
            DataBaseResourceCrypto dataBaseResourceCryptoA = DataBaseResourceCrypto.a.a(C0989d.a(Kp.b.a).getUserId());
            if (message != null) {
                message = dataBaseResourceCryptoA.c(message);
            }
            if (attachment != null) {
                attachment = dataBaseResourceCryptoA.c(attachment);
            }
            iD = dataBaseResourceCryptoA.d();
        } catch (Exception unused) {
            message = botCommandLog.getMessage();
            attachment = botCommandLog.getAttachment();
            iD = 0;
        }
        return new u(botCommandLog.getId(), message, attachment, botCommandLog.getBookmarkAt(), iD);
    }
}
