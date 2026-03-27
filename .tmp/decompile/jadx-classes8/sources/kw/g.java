package kw;

import com.kakao.talk.drawer.warehouse.repository.api.data.FileMedia;
import com.kakao.talk.drawer.warehouse.repository.api.data.MediaFile;
import com.kakao.talk.drawer.warehouse.repository.api.data.PhotoMedia;
import com.kakao.talk.drawer.warehouse.repository.api.data.UndefinedMedia;
import com.kakao.talk.drawer.warehouse.repository.api.data.VideoMedia;
import com.kakao.talk.drawer.warehouse.repository.api.data.VoiceMedia;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaFileMapper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\u0000H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/repository/api/data/MediaFile;", "b", "(Lcom/kakao/talk/drawer/warehouse/repository/api/data/MediaFile;)Lcom/kakao/talk/drawer/warehouse/repository/api/data/MediaFile;", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/PhotoMedia;", "c", "(Lcom/kakao/talk/drawer/warehouse/repository/api/data/MediaFile;)Lcom/kakao/talk/drawer/warehouse/repository/api/data/PhotoMedia;", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/VideoMedia;", "e", "(Lcom/kakao/talk/drawer/warehouse/repository/api/data/MediaFile;)Lcom/kakao/talk/drawer/warehouse/repository/api/data/VideoMedia;", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/FileMedia;", "a", "(Lcom/kakao/talk/drawer/warehouse/repository/api/data/MediaFile;)Lcom/kakao/talk/drawer/warehouse/repository/api/data/FileMedia;", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/VoiceMedia;", "f", "(Lcom/kakao/talk/drawer/warehouse/repository/api/data/MediaFile;)Lcom/kakao/talk/drawer/warehouse/repository/api/data/VoiceMedia;", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/UndefinedMedia;", "d", "(Lcom/kakao/talk/drawer/warehouse/repository/api/data/MediaFile;)Lcom/kakao/talk/drawer/warehouse/repository/api/data/UndefinedMedia;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class g {

    /* JADX INFO: compiled from: MediaFileMapper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.FILE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.VOICE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    public static final FileMedia a(MediaFile mediaFile) {
        String str;
        String id = mediaFile.getId();
        long chatId = mediaFile.getChatId();
        long logId = mediaFile.getLogId();
        long authorId = mediaFile.getAuthorId();
        long warehouseId = mediaFile.getWarehouseId();
        String kageToken = mediaFile.getKageToken();
        b bVar = b.FILE;
        String url = mediaFile.getUrl();
        String thumbnailUrl = mediaFile.getThumbnailUrl();
        if (thumbnailUrl == null) {
            thumbnailUrl = "";
            str = thumbnailUrl;
        } else {
            str = "";
        }
        String originalFileName = mediaFile.getOriginalFileName();
        String strMimeType = mediaFile.getStrMimeType();
        if (strMimeType == null) {
            strMimeType = str;
        }
        long size = mediaFile.getSize();
        String str2 = str;
        String str3 = strMimeType;
        int width = mediaFile.getWidth();
        int height = mediaFile.getHeight();
        long duration = mediaFile.getDuration();
        String kageTokenHq = mediaFile.getKageTokenHq();
        if (kageTokenHq == null) {
            kageTokenHq = str2;
        }
        String urlHq = mediaFile.getUrlHq();
        if (urlHq == null) {
            urlHq = str2;
        }
        long sizeHq = mediaFile.getSizeHq();
        String str4 = kageTokenHq;
        String str5 = urlHq;
        int widthHq = mediaFile.getWidthHq();
        int heightHq = mediaFile.getHeightHq();
        long durationHq = mediaFile.getDurationHq();
        Boolean bookmarked = mediaFile.getBookmarked();
        boolean zBooleanValue = bookmarked != null ? bookmarked.booleanValue() : false;
        String comment = mediaFile.getComment();
        if (comment == null) {
            comment = str2;
        }
        return new FileMedia(id, chatId, logId, authorId, warehouseId, kageToken, bVar, url, thumbnailUrl, originalFileName, str3, size, width, height, duration, str4, str5, sizeHq, widthHq, heightHq, durationHq, zBooleanValue, comment, mediaFile.getCreatedAt(), mediaFile.getUpdatedAt());
    }

    public static final MediaFile b(MediaFile mediaFile) {
        Intrinsics.j(mediaFile, "<this>");
        int i = a.a[mediaFile.b0().ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? d(mediaFile) : f(mediaFile) : a(mediaFile) : e(mediaFile) : c(mediaFile);
    }

    public static final PhotoMedia c(MediaFile mediaFile) {
        String str;
        String id = mediaFile.getId();
        long chatId = mediaFile.getChatId();
        long logId = mediaFile.getLogId();
        long authorId = mediaFile.getAuthorId();
        long warehouseId = mediaFile.getWarehouseId();
        String kageToken = mediaFile.getKageToken();
        b bVar = b.IMAGE;
        String url = mediaFile.getUrl();
        String thumbnailUrl = mediaFile.getThumbnailUrl();
        if (thumbnailUrl == null) {
            thumbnailUrl = "";
            str = thumbnailUrl;
        } else {
            str = "";
        }
        String originalFileName = mediaFile.getOriginalFileName();
        String strMimeType = mediaFile.getStrMimeType();
        if (strMimeType == null) {
            strMimeType = str;
        }
        long size = mediaFile.getSize();
        String str2 = str;
        String str3 = strMimeType;
        int width = mediaFile.getWidth();
        int height = mediaFile.getHeight();
        long duration = mediaFile.getDuration();
        String kageTokenHq = mediaFile.getKageTokenHq();
        if (kageTokenHq == null) {
            kageTokenHq = str2;
        }
        String urlHq = mediaFile.getUrlHq();
        if (urlHq == null) {
            urlHq = str2;
        }
        long sizeHq = mediaFile.getSizeHq();
        String str4 = kageTokenHq;
        String str5 = urlHq;
        int widthHq = mediaFile.getWidthHq();
        int heightHq = mediaFile.getHeightHq();
        long durationHq = mediaFile.getDurationHq();
        Boolean bookmarked = mediaFile.getBookmarked();
        boolean zBooleanValue = bookmarked != null ? bookmarked.booleanValue() : false;
        String comment = mediaFile.getComment();
        if (comment == null) {
            comment = str2;
        }
        return new PhotoMedia(id, chatId, logId, authorId, warehouseId, kageToken, bVar, url, thumbnailUrl, originalFileName, str3, size, width, height, duration, str4, str5, sizeHq, widthHq, heightHq, durationHq, zBooleanValue, comment, mediaFile.getCreatedAt(), mediaFile.getUpdatedAt());
    }

    public static final UndefinedMedia d(MediaFile mediaFile) {
        String str;
        String id = mediaFile.getId();
        long chatId = mediaFile.getChatId();
        long logId = mediaFile.getLogId();
        long authorId = mediaFile.getAuthorId();
        long warehouseId = mediaFile.getWarehouseId();
        String kageToken = mediaFile.getKageToken();
        b bVar = b.UNDEFINED;
        String url = mediaFile.getUrl();
        String thumbnailUrl = mediaFile.getThumbnailUrl();
        if (thumbnailUrl == null) {
            thumbnailUrl = "";
            str = thumbnailUrl;
        } else {
            str = "";
        }
        String originalFileName = mediaFile.getOriginalFileName();
        String strMimeType = mediaFile.getStrMimeType();
        if (strMimeType == null) {
            strMimeType = str;
        }
        long size = mediaFile.getSize();
        String str2 = str;
        String str3 = strMimeType;
        int width = mediaFile.getWidth();
        int height = mediaFile.getHeight();
        long duration = mediaFile.getDuration();
        String kageTokenHq = mediaFile.getKageTokenHq();
        if (kageTokenHq == null) {
            kageTokenHq = str2;
        }
        String urlHq = mediaFile.getUrlHq();
        if (urlHq == null) {
            urlHq = str2;
        }
        long sizeHq = mediaFile.getSizeHq();
        String str4 = kageTokenHq;
        String str5 = urlHq;
        int widthHq = mediaFile.getWidthHq();
        int heightHq = mediaFile.getHeightHq();
        long durationHq = mediaFile.getDurationHq();
        Boolean bookmarked = mediaFile.getBookmarked();
        boolean zBooleanValue = bookmarked != null ? bookmarked.booleanValue() : false;
        String comment = mediaFile.getComment();
        if (comment == null) {
            comment = str2;
        }
        return new UndefinedMedia(id, chatId, logId, authorId, warehouseId, kageToken, bVar, url, thumbnailUrl, originalFileName, str3, size, width, height, duration, str4, str5, sizeHq, widthHq, heightHq, durationHq, zBooleanValue, comment, mediaFile.getCreatedAt(), mediaFile.getUpdatedAt());
    }

    public static final VideoMedia e(MediaFile mediaFile) {
        String str;
        String id = mediaFile.getId();
        long chatId = mediaFile.getChatId();
        long logId = mediaFile.getLogId();
        long authorId = mediaFile.getAuthorId();
        long warehouseId = mediaFile.getWarehouseId();
        String kageToken = mediaFile.getKageToken();
        b bVar = b.VIDEO;
        String url = mediaFile.getUrl();
        String thumbnailUrl = mediaFile.getThumbnailUrl();
        if (thumbnailUrl == null) {
            thumbnailUrl = "";
            str = thumbnailUrl;
        } else {
            str = "";
        }
        String originalFileName = mediaFile.getOriginalFileName();
        String strMimeType = mediaFile.getStrMimeType();
        if (strMimeType == null) {
            strMimeType = str;
        }
        long size = mediaFile.getSize();
        String str2 = str;
        String str3 = strMimeType;
        int width = mediaFile.getWidth();
        int height = mediaFile.getHeight();
        long duration = mediaFile.getDuration();
        String kageTokenHq = mediaFile.getKageTokenHq();
        if (kageTokenHq == null) {
            kageTokenHq = str2;
        }
        String urlHq = mediaFile.getUrlHq();
        if (urlHq == null) {
            urlHq = str2;
        }
        long sizeHq = mediaFile.getSizeHq();
        String str4 = kageTokenHq;
        String str5 = urlHq;
        int widthHq = mediaFile.getWidthHq();
        int heightHq = mediaFile.getHeightHq();
        long durationHq = mediaFile.getDurationHq();
        Boolean bookmarked = mediaFile.getBookmarked();
        boolean zBooleanValue = bookmarked != null ? bookmarked.booleanValue() : false;
        String comment = mediaFile.getComment();
        if (comment == null) {
            comment = str2;
        }
        return new VideoMedia(id, chatId, logId, authorId, warehouseId, kageToken, bVar, url, thumbnailUrl, originalFileName, str3, size, width, height, duration, str4, str5, sizeHq, widthHq, heightHq, durationHq, zBooleanValue, comment, mediaFile.getCreatedAt(), mediaFile.getUpdatedAt());
    }

    public static final VoiceMedia f(MediaFile mediaFile) {
        String str;
        String id = mediaFile.getId();
        long chatId = mediaFile.getChatId();
        long logId = mediaFile.getLogId();
        long authorId = mediaFile.getAuthorId();
        long warehouseId = mediaFile.getWarehouseId();
        String kageToken = mediaFile.getKageToken();
        b bVar = b.VOICE;
        String url = mediaFile.getUrl();
        String thumbnailUrl = mediaFile.getThumbnailUrl();
        if (thumbnailUrl == null) {
            thumbnailUrl = "";
            str = thumbnailUrl;
        } else {
            str = "";
        }
        String originalFileName = mediaFile.getOriginalFileName();
        String strMimeType = mediaFile.getStrMimeType();
        if (strMimeType == null) {
            strMimeType = str;
        }
        long size = mediaFile.getSize();
        String str2 = str;
        String str3 = strMimeType;
        int width = mediaFile.getWidth();
        int height = mediaFile.getHeight();
        long duration = mediaFile.getDuration();
        String kageTokenHq = mediaFile.getKageTokenHq();
        if (kageTokenHq == null) {
            kageTokenHq = str2;
        }
        String urlHq = mediaFile.getUrlHq();
        if (urlHq == null) {
            urlHq = str2;
        }
        long sizeHq = mediaFile.getSizeHq();
        String str4 = kageTokenHq;
        String str5 = urlHq;
        int widthHq = mediaFile.getWidthHq();
        int heightHq = mediaFile.getHeightHq();
        long durationHq = mediaFile.getDurationHq();
        Boolean bookmarked = mediaFile.getBookmarked();
        boolean zBooleanValue = bookmarked != null ? bookmarked.booleanValue() : false;
        String comment = mediaFile.getComment();
        if (comment == null) {
            comment = str2;
        }
        return new VoiceMedia(id, chatId, logId, authorId, warehouseId, kageToken, bVar, url, thumbnailUrl, originalFileName, str3, size, width, height, duration, str4, str5, sizeHq, widthHq, heightHq, durationHq, zBooleanValue, comment, mediaFile.getCreatedAt(), mediaFile.getUpdatedAt());
    }
}
