package Bq;

import Bq.d;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Bq.e, reason: from toString */
/* JADX INFO: compiled from: MediaStoreVideoItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0013R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u0010 \u001a\u0004\b#\u0010\u0013\"\u0004\b$\u0010%R\u001a\u0010\u0007\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010 \u001a\u0004\b\u001f\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\u0013R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010\u000b\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010\u001c\u001a\u0004\b.\u0010\u001eR\u001a\u0010\f\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u0010\u001c\u001a\u0004\b0\u0010\u001eR\u001a\u0010\r\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u0010 \u001a\u0004\b/\u0010\u0013R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b\"\u0010\u0015R\"\u00108\u001a\u00020\u00188\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b1\u00106\"\u0004\b'\u00107R\"\u0010:\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001c\u001a\u0004\b\u001b\u0010\u001e\"\u0004\b&\u00109¨\u0006;"}, d2 = {"LBq/e;", "LBq/d;", "", "id", "", "uri", "path", "displayName", "bucketDisplayName", "LBq/g;", "mediaType", "dateModified", "size", "mimeType", "", "duration", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LBq/g;JJLjava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "b", "Ljava/lang/String;", "getUri", "c", "getPath", "l", "(Ljava/lang/String;)V", "d", "e", "n", "f", "LBq/g;", "getMediaType", "()LBq/g;", "g", "o", "h", "getSize", "i", "j", "I", "k", "Z", "()Z", "(Z)V", "isEditedState", "(J)V", "bitrate", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MediaStoreVideoItem implements d {
    public static final int m = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String uri;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public String path;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String displayName;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String bucketDisplayName;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final g mediaType;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final long dateModified;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final long size;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final String mimeType;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final int duration;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean isEditedState;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public long bitrate;

    public MediaStoreVideoItem(long j, String str, String str2, String str3, String str4, g gVar, long j2, long j3, String str5, int i) {
        Intrinsics.j(str, "uri");
        Intrinsics.j(str3, "displayName");
        Intrinsics.j(str4, "bucketDisplayName");
        Intrinsics.j(gVar, "mediaType");
        Intrinsics.j(str5, "mimeType");
        this.id = j;
        this.uri = str;
        this.path = str2;
        this.displayName = str3;
        this.bucketDisplayName = str4;
        this.mediaType = gVar;
        this.dateModified = j2;
        this.size = j3;
        this.mimeType = str5;
        this.duration = i;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getBitrate() {
        return this.bitrate;
    }

    @Override // Bq.d
    /* JADX INFO: renamed from: b, reason: from getter */
    public String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getDuration() {
        return this.duration;
    }

    public final void d(long j) {
        this.bitrate = j;
    }

    public void e(boolean z) {
        this.isEditedState = z;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaStoreVideoItem)) {
            return false;
        }
        MediaStoreVideoItem mediaStoreVideoItem = (MediaStoreVideoItem) other;
        return this.id == mediaStoreVideoItem.id && Intrinsics.e(this.uri, mediaStoreVideoItem.uri) && Intrinsics.e(this.path, mediaStoreVideoItem.path) && Intrinsics.e(this.displayName, mediaStoreVideoItem.displayName) && Intrinsics.e(this.bucketDisplayName, mediaStoreVideoItem.bucketDisplayName) && this.mediaType == mediaStoreVideoItem.mediaType && this.dateModified == mediaStoreVideoItem.dateModified && this.size == mediaStoreVideoItem.size && Intrinsics.e(this.mimeType, mediaStoreVideoItem.mimeType) && this.duration == mediaStoreVideoItem.duration;
    }

    @Override // Bq.d
    public long getId() {
        return this.id;
    }

    @Override // Bq.d
    public g getMediaType() {
        return this.mediaType;
    }

    @Override // Bq.d
    public String getPath() {
        return this.path;
    }

    @Override // Bq.d
    public long getSize() {
        return this.size;
    }

    @Override // Bq.d
    public String getUri() {
        return this.uri;
    }

    @Override // Bq.d
    /* JADX INFO: renamed from: h, reason: from getter */
    public String getMimeType() {
        return this.mimeType;
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.id) * 31) + this.uri.hashCode()) * 31;
        String str = this.path;
        return ((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.displayName.hashCode()) * 31) + this.bucketDisplayName.hashCode()) * 31) + this.mediaType.hashCode()) * 31) + Long.hashCode(this.dateModified)) * 31) + Long.hashCode(this.size)) * 31) + this.mimeType.hashCode()) * 31) + Integer.hashCode(this.duration);
    }

    @Override // Bq.d
    /* JADX INFO: renamed from: i, reason: from getter */
    public boolean getIsEditedState() {
        return this.isEditedState;
    }

    @Override // Bq.d
    public Uri j() {
        return d.a.c(this);
    }

    @Override // Bq.d
    public Uri k() {
        return d.a.a(this);
    }

    @Override // Bq.d
    public void l(String str) {
        this.path = str;
    }

    @Override // Bq.d
    public String m() {
        return d.a.b(this);
    }

    @Override // Bq.d
    /* JADX INFO: renamed from: n, reason: from getter */
    public String getBucketDisplayName() {
        return this.bucketDisplayName;
    }

    @Override // Bq.d
    /* JADX INFO: renamed from: o, reason: from getter */
    public long getDateModified() {
        return this.dateModified;
    }

    public String toString() {
        return "MediaStoreVideoItem(id=" + this.id + ", uri=" + this.uri + ", path=" + this.path + ", displayName=" + this.displayName + ", bucketDisplayName=" + this.bucketDisplayName + ", mediaType=" + this.mediaType + ", dateModified=" + this.dateModified + ", size=" + this.size + ", mimeType=" + this.mimeType + ", duration=" + this.duration + ")";
    }
}
