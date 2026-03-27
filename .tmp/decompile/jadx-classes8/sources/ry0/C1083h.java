package ry0;

import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.A;
import kotlin.collections.e;

/* JADX INFO: renamed from: Ur.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FileExtension.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u000f\u0010\tR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0007\u001a\u0004\b\u000e\u0010\tR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0007\u001a\u0004\b\u0013\u0010\tR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0012\u0010\tR\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0015\u0010\tR\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0007\u001a\u0004\b\u0018\u0010\tR\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0007\u001a\u0004\b\u0006\u0010\tR\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0007\u001a\u0004\b\u000b\u0010\tR\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\u001e8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b\u001c\u0010 R\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001a\u0010%¨\u0006'"}, d2 = {"LUr/h;", "", "<init>", "()V", "", "", "b", "[Ljava/lang/String;", "e", "()[Ljava/lang/String;", "IMAGE_EXTENSIONS", "c", "l", "VIDEO_EXTENSIONS", "d", "h", "SOUND_EXTENSIONS", "DOCUMENT_EXTENSIONS", "f", "a", "ARCHIVE_EXTENSIONS", "g", "PDF_EXTENSIONS", "SLIDESHOW_EXTENSIONS", "i", "SPREADSHEET_EXTENSIONS", "j", "ARGOS_EXTENSIONS", "k", "CLOUD_SUPPORTED_IMAGE_EXTENSIONS", "", "Ljava/util/List;", "()Ljava/util/List;", "supportedExtensions", "", "m", "Ljava/util/Set;", "()Ljava/util/Set;", "scrapSupportedExtensions", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1083h {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final String[] IMAGE_EXTENSIONS;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final String[] VIDEO_EXTENSIONS;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final String[] SOUND_EXTENSIONS;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final String[] DOCUMENT_EXTENSIONS;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final String[] ARCHIVE_EXTENSIONS;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final String[] PDF_EXTENSIONS;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final String[] SLIDESHOW_EXTENSIONS;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final String[] SPREADSHEET_EXTENSIONS;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final List<String> supportedExtensions;
    public static final C1083h a = new C1083h();

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final String[] ARGOS_EXTENSIONS = {"gif", "webp", "avif", "apng", "mng", "3g2", "3gp", "3gp2", "3gpp", "3gpp2", "asf", "asx", "avi", "dat", "divx", "dmb", "dmskm", "dvr-ms", "fly", "flv", "gom", "ifo", "imp4", "ivf", "k3g", "m2ts", "m1v", "m2v", "m4v", "mkv", "mov", "mp4", "m4v", "mp4v", "mjpeg", "mpe", "mpeg", "mpg", "mpv2", "mqv", "mts", "mwa", "ogm", "ogv", "pgm", "rm", "rmvb", "skm", "swf", "ts", "tp", "vob", "wax", "webm", "wm", "wma", "wmd", "wmp", "wmv", "wmx", "wpl", "wvx", "7z", "ace", "ais", "alz", "arj", "b64", "cab", "egg", "gz", "hgx", "jas", "lzh", "lzma", "pak", "psz", "rar", "sea", "tar.lz", "tgz", "xz", "zip", "zool"};

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final String[] CLOUD_SUPPORTED_IMAGE_EXTENSIONS = {"webp", "jpg", "jpeg", "png", "gif", "bmp", "heic"};

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public static final Set<String> scrapSupportedExtensions = A.j(new String[]{"ai", "md"});
    public static final int n = 8;

    static {
        String[] strArr = {"png", "jpg", "jpeg", "gif", "bmp", "tga", "psd", "tif", "tiff", "ai", "sketch", "webp"};
        IMAGE_EXTENSIONS = strArr;
        String[] strArr2 = {"avi", "wmv", "mpeg", "mpg", "asf", "mkv", "flv", "mp4", "mov", "m4v", "ts", "ogv"};
        VIDEO_EXTENSIONS = strArr2;
        String[] strArr3 = {"mp3", "wav", "m4a", "flac", "tta", "tak", "aac", "wma", "ogg"};
        SOUND_EXTENSIONS = strArr3;
        String[] strArr4 = {"doc", "docx", "hwp", "txt", "rtf", "xml", "wks", "wps", "xps", "md", "odf", "odt", "pages"};
        DOCUMENT_EXTENSIONS = strArr4;
        String[] strArr5 = {"zip", "gz", "bz2", "rar", "7z", "lzh", "alz"};
        ARCHIVE_EXTENSIONS = strArr5;
        String[] strArr6 = {"pdf"};
        PDF_EXTENSIONS = strArr6;
        String[] strArr7 = {"odp", "ppt", "pptx", "key", "keynote", "show"};
        SLIDESHOW_EXTENSIONS = strArr7;
        String[] strArr8 = {"ods", "csv", "tsv", "xls", "xlsx", "numbers", "cell"};
        SPREADSHEET_EXTENSIONS = strArr8;
        supportedExtensions = e.e(new String[][]{strArr, strArr2, strArr3, strArr4, strArr5, strArr6, strArr7, strArr8});
    }

    public final String[] a() {
        return ARCHIVE_EXTENSIONS;
    }

    public final String[] b() {
        return ARGOS_EXTENSIONS;
    }

    public final String[] c() {
        return CLOUD_SUPPORTED_IMAGE_EXTENSIONS;
    }

    public final String[] d() {
        return DOCUMENT_EXTENSIONS;
    }

    public final String[] e() {
        return IMAGE_EXTENSIONS;
    }

    public final String[] f() {
        return PDF_EXTENSIONS;
    }

    public final String[] g() {
        return SLIDESHOW_EXTENSIONS;
    }

    public final String[] h() {
        return SOUND_EXTENSIONS;
    }

    public final String[] i() {
        return SPREADSHEET_EXTENSIONS;
    }

    public final Set<String> j() {
        return scrapSupportedExtensions;
    }

    public final List<String> k() {
        return supportedExtensions;
    }

    public final String[] l() {
        return VIDEO_EXTENSIONS;
    }
}
