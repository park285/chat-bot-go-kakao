package ry0;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: uq.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImageFormat.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Luq/a;", "", "", "extension", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getExtension", "()Ljava/lang/String;", "Companion", "a", "GIF", "PNG", "JPEG", "WEBP", "BMP", "PCX", "IFF", "RAS", "PNM", "PSD", "SWF", "TIFF", "UNKNOWN", "NONE", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnumC3280a {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC3280a[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String extension;
    public static final EnumC3280a GIF = new EnumC3280a("GIF", 0, "gif");
    public static final EnumC3280a PNG = new EnumC3280a("PNG", 1, "png");
    public static final EnumC3280a JPEG = new EnumC3280a("JPEG", 2, "jpg");
    public static final EnumC3280a WEBP = new EnumC3280a("WEBP", 3, "webp");
    public static final EnumC3280a BMP = new EnumC3280a("BMP", 4, "bmp");
    public static final EnumC3280a PCX = new EnumC3280a("PCX", 5, "pcx");
    public static final EnumC3280a IFF = new EnumC3280a("IFF", 6, "iff");
    public static final EnumC3280a RAS = new EnumC3280a("RAS", 7, "ras");
    public static final EnumC3280a PNM = new EnumC3280a("PNM", 8, "pnm");
    public static final EnumC3280a PSD = new EnumC3280a("PSD", 9, "psd");
    public static final EnumC3280a SWF = new EnumC3280a("SWF", 10, "swf");
    public static final EnumC3280a TIFF = new EnumC3280a("TIFF", 11, "tif");
    public static final EnumC3280a UNKNOWN = new EnumC3280a("UNKNOWN", 12, "");
    public static final EnumC3280a NONE = new EnumC3280a("NONE", 13, "none");

    /* JADX INFO: renamed from: uq.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: ImageFormat.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Luq/a$a;", "", "<init>", "()V", "Ljava/io/InputStream;", "inputStream", "Luq/a;", "a", "(Ljava/io/InputStream;)Luq/a;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EnumC3280a a(InputStream inputStream) {
            Intrinsics.j(inputStream, "inputStream");
            try {
                Pair pairA = TuplesKt.a(Integer.valueOf(inputStream.read() & 255), Integer.valueOf(inputStream.read() & 255));
                int iIntValue = ((Number) pairA.c()).intValue();
                int iIntValue2 = ((Number) pairA.d()).intValue();
                if (iIntValue == 71 && iIntValue2 == 73) {
                    return EnumC3280a.GIF;
                }
                if (iIntValue == 137 && iIntValue2 == 80) {
                    return EnumC3280a.PNG;
                }
                if (iIntValue == 255 && iIntValue2 == 216) {
                    return EnumC3280a.JPEG;
                }
                if (iIntValue == 82 && iIntValue2 == 73) {
                    return EnumC3280a.WEBP;
                }
                if (iIntValue == 66 && iIntValue2 == 77) {
                    return EnumC3280a.BMP;
                }
                if (iIntValue == 10 && iIntValue2 < 6) {
                    return EnumC3280a.PCX;
                }
                if (iIntValue == 70 && iIntValue2 == 79) {
                    return EnumC3280a.IFF;
                }
                if (iIntValue == 89 && iIntValue2 == 166) {
                    return EnumC3280a.RAS;
                }
                if (iIntValue == 80 && iIntValue2 >= 49 && iIntValue2 <= 54) {
                    return EnumC3280a.PNM;
                }
                if (iIntValue == 56 && iIntValue2 == 66) {
                    return EnumC3280a.PSD;
                }
                if (iIntValue == 70 && iIntValue2 == 87) {
                    return EnumC3280a.SWF;
                }
                if ((iIntValue != 73 || iIntValue2 != 73) && (iIntValue != 77 || iIntValue2 != 77)) {
                    return EnumC3280a.UNKNOWN;
                }
                byte[] bArr = new byte[2];
                try {
                    if (inputStream.read(bArr) == 2) {
                        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                        byteBufferWrap.order(iIntValue == 73 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN);
                        if (byteBufferWrap.getShort() == 42) {
                            return EnumC3280a.TIFF;
                        }
                    }
                    return EnumC3280a.UNKNOWN;
                } catch (IOException unused) {
                    return EnumC3280a.UNKNOWN;
                }
            } catch (IOException unused2) {
                return EnumC3280a.UNKNOWN;
            }
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ EnumC3280a[] $values() {
        return new EnumC3280a[]{GIF, PNG, JPEG, WEBP, BMP, PCX, IFF, RAS, PNM, PSD, SWF, TIFF, UNKNOWN, NONE};
    }

    static {
        EnumC3280a[] enumC3280aArr$values = $values();
        $VALUES = enumC3280aArr$values;
        $ENTRIES = EnumEntriesKt.a(enumC3280aArr$values);
        INSTANCE = new Companion(null);
    }

    private EnumC3280a(String str, int i, String str2) {
        this.extension = str2;
    }

    public static EnumEntries<EnumC3280a> getEntries() {
        return $ENTRIES;
    }

    public static EnumC3280a valueOf(String str) {
        return (EnumC3280a) Enum.valueOf(EnumC3280a.class, str);
    }

    public static EnumC3280a[] values() {
        return (EnumC3280a[]) $VALUES.clone();
    }

    public final String getExtension() {
        return this.extension;
    }
}
