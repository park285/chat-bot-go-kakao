package Yt;

import Au.s;
import Rj.p;
import android.net.Uri;
import com.kakao.talk.chat.media.ChatMediaUri;
import com.kakao.talk.db.model.chatlog.m;
import com.kakao.talk.db.model.chatlog.o;
import com.kakao.talk.drawer.expiring.model.ExpiringMediaItemKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: Yt.h, reason: from toString */
/* JADX INFO: compiled from: ExpiringMediaItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u001e\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010&\u001a\u0004\b'\u0010\u0019R\u0014\u0010+\u001a\u00020(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010$R\u0014\u0010/\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0013¨\u00060"}, d2 = {"LYt/h;", "LYt/i;", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "", "expiringLogId", "", "chatLogCreatedAt", "positionOfMultiPhoto", "<init>", "(Lcom/kakao/talk/db/model/chatlog/c;JII)V", "LRj/p;", "j", "()LRj/p;", "Lcom/kakao/talk/drawer/expiring/model/ExpiringMediaItemKey;", "f", "()Lcom/kakao/talk/drawer/expiring/model/ExpiringMediaItemKey;", "", "b", "()Z", "d", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakao/talk/db/model/chatlog/c;", "h", "()Lcom/kakao/talk/db/model/chatlog/c;", "J", "i", "()J", "c", "I", "k", "Landroid/net/Uri;", "g", "()Landroid/net/Uri;", "thumbnail", "getSize", "size", "e", "isMediaExpired", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final /* data */ class ExpiringMediaPhotoItem implements i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final com.kakao.talk.db.model.chatlog.c chatLog;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long expiringLogId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int chatLogCreatedAt;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final int positionOfMultiPhoto;

    public ExpiringMediaPhotoItem(com.kakao.talk.db.model.chatlog.c cVar, long j, int i, int i2) {
        this.chatLog = cVar;
        this.expiringLogId = j;
        this.chatLogCreatedAt = i;
        this.positionOfMultiPhoto = i2;
    }

    @Override // Yt.f
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getChatLogCreatedAt() {
        return this.chatLogCreatedAt;
    }

    @Override // Yt.i
    public boolean b() {
        com.kakao.talk.db.model.chatlog.c chatLog = getChatLog();
        if (chatLog instanceof m) {
            return ((m) getChatLog()).I2(this.positionOfMultiPhoto) != null;
        }
        if (chatLog instanceof o) {
            return ((o) getChatLog()).V();
        }
        return false;
    }

    @Override // Yt.f
    public boolean d() {
        return fu.j.a.g(getChatLog());
    }

    @Override // Yt.f
    public boolean e() {
        com.kakao.talk.db.model.chatlog.c chatLog = getChatLog();
        if (chatLog instanceof m) {
            return ((m) getChatLog()).P2(this.positionOfMultiPhoto);
        }
        if (chatLog instanceof o) {
            return ((o) getChatLog()).isExpired();
        }
        return true;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExpiringMediaPhotoItem)) {
            return false;
        }
        ExpiringMediaPhotoItem expiringMediaPhotoItem = (ExpiringMediaPhotoItem) other;
        return Intrinsics.e(this.chatLog, expiringMediaPhotoItem.chatLog) && this.expiringLogId == expiringMediaPhotoItem.expiringLogId && this.chatLogCreatedAt == expiringMediaPhotoItem.chatLogCreatedAt && this.positionOfMultiPhoto == expiringMediaPhotoItem.positionOfMultiPhoto;
    }

    @Override // Yt.i
    public ExpiringMediaItemKey f() {
        p pVarC = c();
        if (pVarC == null) {
            return null;
        }
        return new ExpiringMediaItemKey(getExpiringLogId(), pVarC.i());
    }

    @Override // Yt.i
    public Uri g() {
        com.kakao.talk.db.model.chatlog.c chatLog = getChatLog();
        if (chatLog instanceof m) {
            return ChatMediaUri.INSTANCE.d((m) getChatLog(), this.positionOfMultiPhoto);
        }
        if (chatLog instanceof o) {
            return ((o) getChatLog()).l();
        }
        Uri uri = Uri.EMPTY;
        Intrinsics.i(uri, "EMPTY");
        return uri;
    }

    @Override // Yt.f
    public long getSize() {
        if (d()) {
            return 0L;
        }
        com.kakao.talk.db.model.chatlog.c chatLog = getChatLog();
        if (chatLog instanceof m) {
            return ((m) getChatLog()).A2(this.positionOfMultiPhoto);
        }
        if (chatLog instanceof o) {
            return ((o) getChatLog()).T0();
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
        return ((((((cVar == null ? 0 : cVar.hashCode()) * 31) + Long.hashCode(this.expiringLogId)) * 31) + Integer.hashCode(this.chatLogCreatedAt)) * 31) + Integer.hashCode(this.positionOfMultiPhoto);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public long getExpiringLogId() {
        return this.expiringLogId;
    }

    @Override // Yt.i
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public p c() {
        Rj.k chatLog = getChatLog();
        s sVar = chatLog instanceof s ? (s) chatLog : null;
        if (sVar != null) {
            return new p(sVar, this.positionOfMultiPhoto, false, 4, (DefaultConstructorMarker) null);
        }
        return null;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getPositionOfMultiPhoto() {
        return this.positionOfMultiPhoto;
    }

    public String toString() {
        return "ExpiringMediaPhotoItem(chatLog=" + this.chatLog + ", expiringLogId=" + this.expiringLogId + ", chatLogCreatedAt=" + this.chatLogCreatedAt + ", positionOfMultiPhoto=" + this.positionOfMultiPhoto + ")";
    }

    public /* synthetic */ ExpiringMediaPhotoItem(com.kakao.talk.db.model.chatlog.c cVar, long j, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, j, i, (i3 & 8) != 0 ? 0 : i2);
    }
}
