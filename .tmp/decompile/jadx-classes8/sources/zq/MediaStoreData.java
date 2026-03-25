package zq;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: zq.a, reason: from toString */
/* JADX INFO: compiled from: MediaStoreData.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010B\t\b\u0016¢\u0006\u0004\b\u000f\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b!\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001f\u001a\u0004\b\u001a\u0010\u0013R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u0019\u0010\f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\"\u0010'\u001a\u0004\b#\u0010(R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001b\u001a\u0004\b)\u0010\u001dR\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001f\u001a\u0004\b&\u0010\u0013¨\u0006*"}, d2 = {"Lzq/a;", "", "", "id", "", "uri", "path", "displayName", "bucketDisplayName", "", "mediaType", "dateModified", "duration", "size", "mimeType", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJLjava/lang/Integer;JLjava/lang/String;)V", "()V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "e", "()J", "b", "Ljava/lang/String;", "j", "c", "h", "d", "f", "I", "g", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "i", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MediaStoreData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String uri;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String path;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String displayName;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String bucketDisplayName;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final int mediaType;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final long dateModified;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final Integer duration;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final long size;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final String mimeType;

    public MediaStoreData(long j, String str, String str2, String str3, String str4, int i, long j2, Integer num, long j3, String str5) {
        Intrinsics.j(str, "uri");
        Intrinsics.j(str3, "displayName");
        Intrinsics.j(str4, "bucketDisplayName");
        Intrinsics.j(str5, "mimeType");
        this.id = j;
        this.uri = str;
        this.path = str2;
        this.displayName = str3;
        this.bucketDisplayName = str4;
        this.mediaType = i;
        this.dateModified = j2;
        this.duration = num;
        this.size = j3;
        this.mimeType = str5;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBucketDisplayName() {
        return this.bucketDisplayName;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getDateModified() {
        return this.dateModified;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Integer getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getId() {
        return this.id;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaStoreData)) {
            return false;
        }
        MediaStoreData mediaStoreData = (MediaStoreData) other;
        return this.id == mediaStoreData.id && Intrinsics.e(this.uri, mediaStoreData.uri) && Intrinsics.e(this.path, mediaStoreData.path) && Intrinsics.e(this.displayName, mediaStoreData.displayName) && Intrinsics.e(this.bucketDisplayName, mediaStoreData.bucketDisplayName) && this.mediaType == mediaStoreData.mediaType && this.dateModified == mediaStoreData.dateModified && Intrinsics.e(this.duration, mediaStoreData.duration) && this.size == mediaStoreData.size && Intrinsics.e(this.mimeType, mediaStoreData.mimeType);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getMediaType() {
        return this.mediaType;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.id) * 31) + this.uri.hashCode()) * 31;
        String str = this.path;
        int iHashCode2 = (((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.displayName.hashCode()) * 31) + this.bucketDisplayName.hashCode()) * 31) + Integer.hashCode(this.mediaType)) * 31) + Long.hashCode(this.dateModified)) * 31;
        Integer num = this.duration;
        return ((((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + Long.hashCode(this.size)) * 31) + this.mimeType.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getUri() {
        return this.uri;
    }

    public String toString() {
        return "MediaStoreData(id=" + this.id + ", uri=" + this.uri + ", path=" + this.path + ", displayName=" + this.displayName + ", bucketDisplayName=" + this.bucketDisplayName + ", mediaType=" + this.mediaType + ", dateModified=" + this.dateModified + ", duration=" + this.duration + ", size=" + this.size + ", mimeType=" + this.mimeType + ")";
    }

    public MediaStoreData() {
        this(0L, "", null, "", "", 0, 0L, null, 0L, "");
    }
}
