package eu;

import android.net.Uri;
import com.kakao.talk.drawer.expiring.model.ExpiringMediaItemKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExpiringMediaUiState.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Leu/h;", "", "b", "a", "Leu/h$a;", "Leu/h$b;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface h {

    /* JADX INFO: renamed from: eu.h$a, reason: from toString */
    /* JADX INFO: compiled from: ExpiringMediaUiState.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\"R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010#\u001a\u0004\b\u001e\u0010\u0010R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010!\u001a\u0004\b \u0010\"R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010$\u001a\u0004\b\u0018\u0010%¨\u0006&"}, d2 = {"Leu/h$a;", "Leu/h;", "", "isExpired", "isDeleted", "isLocalFileExists", "", "expireAt", "", "name", "size", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "<init>", "(ZZZJLjava/lang/String;JLcom/kakao/talk/db/model/chatlog/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "f", "()Z", "b", "e", "c", "g", "d", "J", "()J", "Ljava/lang/String;", "Lcom/kakao/talk/db/model/chatlog/c;", "()Lcom/kakao/talk/db/model/chatlog/c;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class File implements h {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean isExpired;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isDeleted;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean isLocalFileExists;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final long expireAt;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String name;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final long size;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final com.kakao.talk.db.model.chatlog.c chatLog;

        public File(boolean z, boolean z2, boolean z3, long j, String str, long j2, com.kakao.talk.db.model.chatlog.c cVar) {
            Intrinsics.j(str, "name");
            this.isExpired = z;
            this.isDeleted = z2;
            this.isLocalFileExists = z3;
            this.expireAt = j;
            this.name = str;
            this.size = j2;
            this.chatLog = cVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final com.kakao.talk.db.model.chatlog.c getChatLog() {
            return this.chatLog;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getExpireAt() {
            return this.expireAt;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final long getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getIsDeleted() {
            return this.isDeleted;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof File)) {
                return false;
            }
            File file = (File) other;
            return this.isExpired == file.isExpired && this.isDeleted == file.isDeleted && this.isLocalFileExists == file.isLocalFileExists && this.expireAt == file.expireAt && Intrinsics.e(this.name, file.name) && this.size == file.size && Intrinsics.e(this.chatLog, file.chatLog);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getIsExpired() {
            return this.isExpired;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getIsLocalFileExists() {
            return this.isLocalFileExists;
        }

        public int hashCode() {
            int iHashCode = ((((((((((Boolean.hashCode(this.isExpired) * 31) + Boolean.hashCode(this.isDeleted)) * 31) + Boolean.hashCode(this.isLocalFileExists)) * 31) + Long.hashCode(this.expireAt)) * 31) + this.name.hashCode()) * 31) + Long.hashCode(this.size)) * 31;
            com.kakao.talk.db.model.chatlog.c cVar = this.chatLog;
            return iHashCode + (cVar == null ? 0 : cVar.hashCode());
        }

        public String toString() {
            return "File(isExpired=" + this.isExpired + ", isDeleted=" + this.isDeleted + ", isLocalFileExists=" + this.isLocalFileExists + ", expireAt=" + this.expireAt + ", name=" + this.name + ", size=" + this.size + ", chatLog=" + this.chatLog + ")";
        }
    }

    /* JADX INFO: renamed from: eu.h$b, reason: from toString */
    /* JADX INFO: compiled from: ExpiringMediaUiState.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b \u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b\u0018\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b \u0010#\u001a\u0004\b!\u0010\u0013R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010$\u001a\u0004\b\u001c\u0010%¨\u0006&"}, d2 = {"Leu/h$b;", "Leu/h;", "Landroid/net/Uri;", "thumbnailUri", "", "isVideo", "isExpired", "isDeleted", "hasThumbnailFile", "", "videoDuration", "Lcom/kakao/talk/drawer/expiring/model/ExpiringMediaItemKey;", "key", "<init>", "(Landroid/net/Uri;ZZZZILcom/kakao/talk/drawer/expiring/model/ExpiringMediaItemKey;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/net/Uri;", "c", "()Landroid/net/Uri;", "b", "Z", "g", "()Z", "f", "d", "e", "I", "Lcom/kakao/talk/drawer/expiring/model/ExpiringMediaItemKey;", "()Lcom/kakao/talk/drawer/expiring/model/ExpiringMediaItemKey;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Thumbnail implements h {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Uri thumbnailUri;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isVideo;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean isExpired;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean isDeleted;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean hasThumbnailFile;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final int videoDuration;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final ExpiringMediaItemKey key;

        public Thumbnail(Uri uri, boolean z, boolean z2, boolean z3, boolean z4, int i, ExpiringMediaItemKey expiringMediaItemKey) {
            Intrinsics.j(uri, "thumbnailUri");
            this.thumbnailUri = uri;
            this.isVideo = z;
            this.isExpired = z2;
            this.isDeleted = z3;
            this.hasThumbnailFile = z4;
            this.videoDuration = i;
            this.key = expiringMediaItemKey;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getHasThumbnailFile() {
            return this.hasThumbnailFile;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final ExpiringMediaItemKey getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Uri getThumbnailUri() {
            return this.thumbnailUri;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getVideoDuration() {
            return this.videoDuration;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getIsDeleted() {
            return this.isDeleted;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Thumbnail)) {
                return false;
            }
            Thumbnail thumbnail = (Thumbnail) other;
            return Intrinsics.e(this.thumbnailUri, thumbnail.thumbnailUri) && this.isVideo == thumbnail.isVideo && this.isExpired == thumbnail.isExpired && this.isDeleted == thumbnail.isDeleted && this.hasThumbnailFile == thumbnail.hasThumbnailFile && this.videoDuration == thumbnail.videoDuration && Intrinsics.e(this.key, thumbnail.key);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getIsExpired() {
            return this.isExpired;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getIsVideo() {
            return this.isVideo;
        }

        public int hashCode() {
            int iHashCode = ((((((((((this.thumbnailUri.hashCode() * 31) + Boolean.hashCode(this.isVideo)) * 31) + Boolean.hashCode(this.isExpired)) * 31) + Boolean.hashCode(this.isDeleted)) * 31) + Boolean.hashCode(this.hasThumbnailFile)) * 31) + Integer.hashCode(this.videoDuration)) * 31;
            ExpiringMediaItemKey expiringMediaItemKey = this.key;
            return iHashCode + (expiringMediaItemKey == null ? 0 : expiringMediaItemKey.hashCode());
        }

        public String toString() {
            return "Thumbnail(thumbnailUri=" + this.thumbnailUri + ", isVideo=" + this.isVideo + ", isExpired=" + this.isExpired + ", isDeleted=" + this.isDeleted + ", hasThumbnailFile=" + this.hasThumbnailFile + ", videoDuration=" + this.videoDuration + ", key=" + this.key + ")";
        }
    }
}
