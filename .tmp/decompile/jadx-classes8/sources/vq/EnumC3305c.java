package vq;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: vq.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaStoreColumn.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001Ba\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0018\u0010\u0011R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\u0019\u0010\u0011R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\f\u0010\u0011j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001d"}, d2 = {"Lvq/c;", "", "", "id", "data", "displayName", "bucketDisplayName", "dateModified", "size", "mimeType", "mediaType", "duration", "isFavorite", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getData", "getDisplayName", "getBucketDisplayName", "getDateModified", "getSize", "getMimeType", "getMediaType", "getDuration", "FILE", "IMAGE", "VIDEO", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnumC3305c {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC3305c[] $VALUES;
    public static final EnumC3305c FILE = new EnumC3305c("FILE", 0, "_id", "_data", "_display_name", "bucket_display_name", "date_modified", "_size", "mime_type", "media_type", "duration", "is_favorite");
    public static final EnumC3305c IMAGE = new EnumC3305c("IMAGE", 1, "_id", "_data", "_display_name", "bucket_display_name", "date_modified", "_size", "mime_type", "media_type", null, null, 768, null);
    public static final EnumC3305c VIDEO = new EnumC3305c("VIDEO", 2, "_id", "_data", "_display_name", "bucket_display_name", "date_modified", "_size", "mime_type", "media_type", "duration", null, 512, null);
    private final String bucketDisplayName;
    private final String data;
    private final String dateModified;
    private final String displayName;
    private final String duration;
    private final String id;
    private final String isFavorite;
    private final String mediaType;
    private final String mimeType;
    private final String size;

    private static final /* synthetic */ EnumC3305c[] $values() {
        return new EnumC3305c[]{FILE, IMAGE, VIDEO};
    }

    static {
        EnumC3305c[] enumC3305cArr$values = $values();
        $VALUES = enumC3305cArr$values;
        $ENTRIES = EnumEntriesKt.a(enumC3305cArr$values);
    }

    private EnumC3305c(String str, int i, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.id = str2;
        this.data = str3;
        this.displayName = str4;
        this.bucketDisplayName = str5;
        this.dateModified = str6;
        this.size = str7;
        this.mimeType = str8;
        this.mediaType = str9;
        this.duration = str10;
        this.isFavorite = str11;
    }

    public static EnumEntries<EnumC3305c> getEntries() {
        return $ENTRIES;
    }

    public static EnumC3305c valueOf(String str) {
        return (EnumC3305c) Enum.valueOf(EnumC3305c.class, str);
    }

    public static EnumC3305c[] values() {
        return (EnumC3305c[]) $VALUES.clone();
    }

    public final String getBucketDisplayName() {
        return this.bucketDisplayName;
    }

    public final String getData() {
        return this.data;
    }

    public final String getDateModified() {
        return this.dateModified;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final String getId() {
        return this.id;
    }

    public final String getMediaType() {
        return this.mediaType;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final String getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: isFavorite, reason: from getter */
    public final String getIsFavorite() {
        return this.isFavorite;
    }

    public /* synthetic */ EnumC3305c(String str, int i, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, str3, str4, str5, str6, str7, str8, str9, (i2 & 256) != 0 ? null : str10, (i2 & 512) != 0 ? null : str11);
    }
}
