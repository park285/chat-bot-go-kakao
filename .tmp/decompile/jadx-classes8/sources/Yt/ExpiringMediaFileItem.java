package Yt;

import com.kakao.talk.db.model.chatlog.C1900b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Yt.e, reason: from toString */
/* JADX INFO: compiled from: ExpiringMediaItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0016\u0010\u0011R\u0014\u0010!\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001dR\u0014\u0010#\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\fR\u0011\u0010%\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b$\u0010\u000fR\u0011\u0010'\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b&\u0010\u001d¨\u0006("}, d2 = {"LYt/e;", "LYt/f;", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "", "expiringLogId", "", "chatLogCreatedAt", "<init>", "(Lcom/kakao/talk/db/model/chatlog/c;JI)V", "", "d", "()Z", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakao/talk/db/model/chatlog/c;", "h", "()Lcom/kakao/talk/db/model/chatlog/c;", "b", "J", "getExpiringLogId", "()J", "c", "I", "getSize", "size", "e", "isMediaExpired", "j", "name", "i", "expiredTime", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ExpiringMediaFileItem implements f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final com.kakao.talk.db.model.chatlog.c chatLog;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long expiringLogId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int chatLogCreatedAt;

    public ExpiringMediaFileItem(com.kakao.talk.db.model.chatlog.c cVar, long j, int i) {
        this.chatLog = cVar;
        this.expiringLogId = j;
        this.chatLogCreatedAt = i;
    }

    @Override // Yt.f
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getChatLogCreatedAt() {
        return this.chatLogCreatedAt;
    }

    @Override // Yt.f
    public boolean d() {
        return fu.j.a.g(getChatLog());
    }

    @Override // Yt.f
    public boolean e() {
        com.kakao.talk.db.model.chatlog.c chatLog = getChatLog();
        if (chatLog instanceof com.kakao.talk.db.model.chatlog.g) {
            return ((com.kakao.talk.db.model.chatlog.g) getChatLog()).isExpired();
        }
        if (chatLog instanceof C1900b) {
            return ((C1900b) getChatLog()).isExpired();
        }
        return false;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExpiringMediaFileItem)) {
            return false;
        }
        ExpiringMediaFileItem expiringMediaFileItem = (ExpiringMediaFileItem) other;
        return Intrinsics.e(this.chatLog, expiringMediaFileItem.chatLog) && this.expiringLogId == expiringMediaFileItem.expiringLogId && this.chatLogCreatedAt == expiringMediaFileItem.chatLogCreatedAt;
    }

    @Override // Yt.f
    public long getSize() {
        if (getChatLog() instanceof com.kakao.talk.drawer.model.b) {
            return ((com.kakao.talk.drawer.model.b) getChatLog()).getSize();
        }
        return 0L;
    }

    @Override // Yt.f
    /* JADX INFO: renamed from: h, reason: from getter */
    public com.kakao.talk.db.model.chatlog.c getChatLog() {
        return this.chatLog;
    }

    public int hashCode() {
        com.kakao.talk.db.model.chatlog.c cVar = this.chatLog;
        return ((((cVar == null ? 0 : cVar.hashCode()) * 31) + Long.hashCode(this.expiringLogId)) * 31) + Integer.hashCode(this.chatLogCreatedAt);
    }

    public final long i() {
        if (getChatLog() instanceof com.kakao.talk.drawer.model.b) {
            return ((com.kakao.talk.drawer.model.b) getChatLog()).D();
        }
        return 0L;
    }

    public final String j() {
        return getChatLog() instanceof com.kakao.talk.drawer.model.b ? ((com.kakao.talk.drawer.model.b) getChatLog()).getName() : "";
    }

    public String toString() {
        return "ExpiringMediaFileItem(chatLog=" + this.chatLog + ", expiringLogId=" + this.expiringLogId + ", chatLogCreatedAt=" + this.chatLogCreatedAt + ")";
    }
}
