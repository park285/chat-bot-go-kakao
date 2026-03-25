package Yt;

import Au.H;
import Au.s;
import Rj.t;
import android.net.Uri;
import com.kakao.talk.db.model.chatlog.z;
import com.kakao.talk.drawer.expiring.model.ExpiringMediaItemKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: Yt.k, reason: from toString */
/* JADX INFO: compiled from: ExpiringMediaItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u001d\u0010\u0018R\u0014\u0010)\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010#R\u0011\u0010-\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b,\u0010\u0018R\u0014\u0010/\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0012¨\u00060"}, d2 = {"LYt/k;", "LYt/i;", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "", "expiringLogId", "", "chatLogCreatedAt", "<init>", "(Lcom/kakao/talk/db/model/chatlog/c;JI)V", "LRj/t;", "j", "()LRj/t;", "Lcom/kakao/talk/drawer/expiring/model/ExpiringMediaItemKey;", "f", "()Lcom/kakao/talk/drawer/expiring/model/ExpiringMediaItemKey;", "", "b", "()Z", "d", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakao/talk/db/model/chatlog/c;", "h", "()Lcom/kakao/talk/db/model/chatlog/c;", "J", "i", "()J", "c", "I", "Landroid/net/Uri;", "g", "()Landroid/net/Uri;", "thumbnail", "getSize", "size", "k", "videoDuration", "e", "isMediaExpired", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final /* data */ class ExpiringMediaVideoItem implements i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final com.kakao.talk.db.model.chatlog.c chatLog;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long expiringLogId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int chatLogCreatedAt;

    public ExpiringMediaVideoItem(com.kakao.talk.db.model.chatlog.c cVar, long j, int i) {
        this.chatLog = cVar;
        this.expiringLogId = j;
        this.chatLogCreatedAt = i;
    }

    @Override // Yt.f
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getChatLogCreatedAt() {
        return this.chatLogCreatedAt;
    }

    @Override // Yt.i
    public boolean b() {
        if (getChatLog() instanceof z) {
            return ((z) getChatLog()).V();
        }
        return false;
    }

    @Override // Yt.f
    public boolean d() {
        return fu.j.a.g(getChatLog());
    }

    @Override // Yt.f
    public boolean e() {
        if (getChatLog() instanceof z) {
            return ((z) getChatLog()).isExpired();
        }
        return true;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExpiringMediaVideoItem)) {
            return false;
        }
        ExpiringMediaVideoItem expiringMediaVideoItem = (ExpiringMediaVideoItem) other;
        return Intrinsics.e(this.chatLog, expiringMediaVideoItem.chatLog) && this.expiringLogId == expiringMediaVideoItem.expiringLogId && this.chatLogCreatedAt == expiringMediaVideoItem.chatLogCreatedAt;
    }

    @Override // Yt.i
    public ExpiringMediaItemKey f() {
        t tVarC = c();
        if (tVarC == null) {
            return null;
        }
        return new ExpiringMediaItemKey(getExpiringLogId(), tVarC.i());
    }

    @Override // Yt.i
    public Uri g() {
        if (getChatLog() instanceof z) {
            return ((z) getChatLog()).l();
        }
        Uri uri = Uri.EMPTY;
        Intrinsics.i(uri, "EMPTY");
        return uri;
    }

    @Override // Yt.f
    public long getSize() {
        com.kakao.talk.db.model.chatlog.c chatLog;
        if (d() || (chatLog = getChatLog()) == null) {
            return 0L;
        }
        return chatLog.T0();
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

    /* JADX INFO: renamed from: i, reason: from getter */
    public long getExpiringLogId() {
        return this.expiringLogId;
    }

    @Override // Yt.i
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public t c() {
        Rj.k chatLog = getChatLog();
        s sVar = chatLog instanceof s ? (s) chatLog : null;
        if (sVar != null) {
            return new t(sVar, false, false, 6, (DefaultConstructorMarker) null);
        }
        return null;
    }

    public final int k() {
        Object chatLog = getChatLog();
        H h = chatLog instanceof H ? (H) chatLog : null;
        if (h != null) {
            return h.w();
        }
        return 0;
    }

    public String toString() {
        return "ExpiringMediaVideoItem(chatLog=" + this.chatLog + ", expiringLogId=" + this.expiringLogId + ", chatLogCreatedAt=" + this.chatLogCreatedAt + ")";
    }
}
