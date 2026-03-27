package ry0;

import android.webkit.MimeTypeMap;
import iy0.s;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: uq.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KMimeType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b-\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\r\u0010\fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3¨\u00064"}, d2 = {"Luq/b;", "", "", "mimeType", "extension", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "", "isTypeOf", "(Ljava/lang/String;)Z", "Ljava/lang/String;", "getMimeType", "()Ljava/lang/String;", "getExtension", "Companion", "a", "UNDEFINED", "PCX", "WBMP", "OGG", "HWP", "HWPX", "HWT", "HWTX", "GIF", "JPEG", "JPG", "MPEG", "PSD", "ZIP", "MP4", "PNM", "MOV", "BMP", "WMV", "MP3", "PNG", "ICO", "AAC", "WAV", "MPG", "SWF", "_3GP", "TXT", "_3GPP", "WEBP", "PDF", "LHS", "RAS", "_3GA", "PINK", "GPX", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnumC3281b {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC3281b[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final String MIMETYPE_APPLICATION = "application/";
    public static final String MIMETYPE_AUDIO = "audio/";
    public static final String MIMETYPE_IMAGE = "image/";
    public static final String MIMETYPE_TEXT = "video/";
    public static final String MIMETYPE_VIDEO = "video/";
    private final String extension;
    private final String mimeType;
    public static final EnumC3281b UNDEFINED = new EnumC3281b("UNDEFINED", 0, "none", "none");
    public static final EnumC3281b PCX = new EnumC3281b("PCX", 1, "image/pcx", "pcx");
    public static final EnumC3281b WBMP = new EnumC3281b("WBMP", 2, "image/vnd.wap.wbmp", "wbmp");
    public static final EnumC3281b OGG = new EnumC3281b("OGG", 3, "application/ogg", "ogg");
    public static final EnumC3281b HWP = new EnumC3281b("HWP", 4, "application/x-hwp", "hwp");
    public static final EnumC3281b HWPX = new EnumC3281b("HWPX", 5, "application/x-hwp", "hwpx");
    public static final EnumC3281b HWT = new EnumC3281b("HWT", 6, "application/x-hwt", "hwt");
    public static final EnumC3281b HWTX = new EnumC3281b("HWTX", 7, "application/vnd.hancom.hwtx", "hwtx");
    public static final EnumC3281b GIF = new EnumC3281b("GIF", 8, "image/gif", "gif");
    public static final EnumC3281b JPEG = new EnumC3281b("JPEG", 9, "image/jpeg", "jpeg");
    public static final EnumC3281b JPG = new EnumC3281b("JPG", 10, "image/jpeg", "jpg");
    public static final EnumC3281b MPEG = new EnumC3281b("MPEG", 11, "video/mpeg", "mpeg");
    public static final EnumC3281b PSD = new EnumC3281b("PSD", 12, "image/x-photoshop", "psd");
    public static final EnumC3281b ZIP = new EnumC3281b("ZIP", 13, "application/zip", "zip");
    public static final EnumC3281b MP4 = new EnumC3281b("MP4", 14, "video/mp4", "mp4");
    public static final EnumC3281b PNM = new EnumC3281b("PNM", 15, "image/x-portable-anymap", "pnm");
    public static final EnumC3281b MOV = new EnumC3281b("MOV", 16, "video/quicktime", "mov");
    public static final EnumC3281b BMP = new EnumC3281b("BMP", 17, "image/x-ms-bmp", "bmp");
    public static final EnumC3281b WMV = new EnumC3281b("WMV", 18, "video/x-ms-wmv", "wmv");
    public static final EnumC3281b MP3 = new EnumC3281b("MP3", 19, "audio/mpeg", "mp3");
    public static final EnumC3281b PNG = new EnumC3281b("PNG", 20, "image/png", "png");
    public static final EnumC3281b ICO = new EnumC3281b("ICO", 21, "image/x-icon", "ico");
    public static final EnumC3281b AAC = new EnumC3281b("AAC", 22, "audio/aac", "aac");
    public static final EnumC3281b WAV = new EnumC3281b("WAV", 23, "audio/x-wav", "wav");
    public static final EnumC3281b MPG = new EnumC3281b("MPG", 24, "video/mpeg", "mpg");
    public static final EnumC3281b SWF = new EnumC3281b("SWF", 25, "application/x-shockwave-flash", "swf");
    public static final EnumC3281b _3GP = new EnumC3281b("_3GP", 26, "video/3gpp", "3gp");
    public static final EnumC3281b TXT = new EnumC3281b("TXT", 27, "text/plain", "txt");
    public static final EnumC3281b _3GPP = new EnumC3281b("_3GPP", 28, "audio/3gpp", "3gpp");
    public static final EnumC3281b WEBP = new EnumC3281b("WEBP", 29, "image/webp", "webp");
    public static final EnumC3281b PDF = new EnumC3281b("PDF", 30, "application/pdf", "pdf");
    public static final EnumC3281b LHS = new EnumC3281b("LHS", 31, "text/x-literate-haskell", "lhs");
    public static final EnumC3281b RAS = new EnumC3281b("RAS", 32, "image/x-cmu-raster", "ras");
    public static final EnumC3281b _3GA = new EnumC3281b("_3GA", 33, "audio/3gpp", "3ga");
    public static final EnumC3281b PINK = new EnumC3281b("PINK", 34, "application/pnk", "pnk");
    public static final EnumC3281b GPX = new EnumC3281b("GPX", 35, "application/gpx+xml", "gpx");

    /* JADX INFO: renamed from: uq.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KMimeType.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000e¨\u0006\u0013"}, d2 = {"Luq/b$a;", "", "<init>", "()V", "", "extension", "c", "(Ljava/lang/String;)Ljava/lang/String;", "Luq/b;", "a", "(Ljava/lang/String;)Luq/b;", "mimeType", "b", "MIMETYPE_APPLICATION", "Ljava/lang/String;", "MIMETYPE_AUDIO", "MIMETYPE_IMAGE", "MIMETYPE_TEXT", "MIMETYPE_VIDEO", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EnumC3281b a(String extension) {
            Object next;
            Intrinsics.j(extension, "extension");
            Iterator it = EnumC3281b.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (s.J(((EnumC3281b) next).getExtension(), extension, true)) {
                    break;
                }
            }
            EnumC3281b enumC3281b = (EnumC3281b) next;
            return enumC3281b == null ? EnumC3281b.UNDEFINED : enumC3281b;
        }

        public final EnumC3281b b(String mimeType) {
            Object next;
            Intrinsics.j(mimeType, "mimeType");
            Iterator it = EnumC3281b.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (s.J(((EnumC3281b) next).getMimeType(), mimeType, true)) {
                    break;
                }
            }
            EnumC3281b enumC3281b = (EnumC3281b) next;
            return enumC3281b == null ? EnumC3281b.UNDEFINED : enumC3281b;
        }

        public final String c(String extension) {
            Intrinsics.j(extension, "extension");
            EnumC3281b enumC3281bA = a(extension);
            if (enumC3281bA != EnumC3281b.UNDEFINED) {
                return enumC3281bA.getMimeType();
            }
            MimeTypeMap singleton = MimeTypeMap.getSingleton();
            Locale locale = Locale.US;
            Intrinsics.i(locale, "US");
            String lowerCase = extension.toLowerCase(locale);
            Intrinsics.i(lowerCase, "toLowerCase(...)");
            return singleton.getMimeTypeFromExtension(lowerCase);
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ EnumC3281b[] $values() {
        return new EnumC3281b[]{UNDEFINED, PCX, WBMP, OGG, HWP, HWPX, HWT, HWTX, GIF, JPEG, JPG, MPEG, PSD, ZIP, MP4, PNM, MOV, BMP, WMV, MP3, PNG, ICO, AAC, WAV, MPG, SWF, _3GP, TXT, _3GPP, WEBP, PDF, LHS, RAS, _3GA, PINK, GPX};
    }

    static {
        EnumC3281b[] enumC3281bArr$values = $values();
        $VALUES = enumC3281bArr$values;
        $ENTRIES = EnumEntriesKt.a(enumC3281bArr$values);
        INSTANCE = new Companion(null);
    }

    private EnumC3281b(String str, int i, String str2, String str3) {
        this.mimeType = str2;
        this.extension = str3;
    }

    public static EnumEntries<EnumC3281b> getEntries() {
        return $ENTRIES;
    }

    public static EnumC3281b valueOf(String str) {
        return (EnumC3281b) Enum.valueOf(EnumC3281b.class, str);
    }

    public static EnumC3281b[] values() {
        return (EnumC3281b[]) $VALUES.clone();
    }

    public final String getExtension() {
        return this.extension;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final boolean isTypeOf(String mimeType) {
        Intrinsics.j(mimeType, "mimeType");
        return s.Y(this.mimeType, mimeType, false, 2, (Object) null);
    }
}
