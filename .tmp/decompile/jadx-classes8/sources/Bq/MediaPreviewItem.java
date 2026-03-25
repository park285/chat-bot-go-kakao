package Bq;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Bq.b, reason: from toString */
/* JADX INFO: compiled from: MediaPreviewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b\u0017\u0010\u001aR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\n\u0010#R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b!\u0010#¨\u0006%"}, d2 = {"LBq/b;", "", "", "id", "LBq/g;", "mediaType", "Landroid/net/Uri;", "uri", "dateModified", "", "isSentMedia", "isGif", "<init>", "(JLBq/g;Landroid/net/Uri;JZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "()J", "LBq/g;", "c", "()LBq/g;", "Landroid/net/Uri;", "d", "()Landroid/net/Uri;", "e", "Z", "()Z", "f", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MediaPreviewItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final g mediaType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final Uri uri;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final long dateModified;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isSentMedia;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean isGif;

    public MediaPreviewItem(long j, g gVar, Uri uri, long j2, boolean z, boolean z2) {
        Intrinsics.j(gVar, "mediaType");
        this.id = j;
        this.mediaType = gVar;
        this.uri = uri;
        this.dateModified = j2;
        this.isSentMedia = z;
        this.isGif = z2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getDateModified() {
        return this.dateModified;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final g getMediaType() {
        return this.mediaType;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Uri getUri() {
        return this.uri;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsGif() {
        return this.isGif;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaPreviewItem)) {
            return false;
        }
        MediaPreviewItem mediaPreviewItem = (MediaPreviewItem) other;
        return this.id == mediaPreviewItem.id && this.mediaType == mediaPreviewItem.mediaType && Intrinsics.e(this.uri, mediaPreviewItem.uri) && this.dateModified == mediaPreviewItem.dateModified && this.isSentMedia == mediaPreviewItem.isSentMedia && this.isGif == mediaPreviewItem.isGif;
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.id) * 31) + this.mediaType.hashCode()) * 31;
        Uri uri = this.uri;
        return ((((((iHashCode + (uri == null ? 0 : uri.hashCode())) * 31) + Long.hashCode(this.dateModified)) * 31) + Boolean.hashCode(this.isSentMedia)) * 31) + Boolean.hashCode(this.isGif);
    }

    public String toString() {
        return "MediaPreviewItem(id=" + this.id + ", mediaType=" + this.mediaType + ", uri=" + this.uri + ", dateModified=" + this.dateModified + ", isSentMedia=" + this.isSentMedia + ", isGif=" + this.isGif + ")";
    }
}
