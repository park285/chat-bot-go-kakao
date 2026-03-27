package Au;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DrawerType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0001*\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LAu/c;", "LAu/F;", "b", "(LAu/c;)LAu/F;", "LOp/c;", "a", "(LAu/c;)LOp/c;", "c", "(LOp/c;)LAu/F;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class G {

    /* JADX INFO: compiled from: DrawerType.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.FILE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[c.VOICE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[c.LINK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[c.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            a = iArr;
            int[] iArr2 = new int[Op.c.values().length];
            try {
                iArr2[Op.c.Text.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[Op.c.Link.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[Op.c.Photo.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[Op.c.Video.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[Op.c.MultiPhoto.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[Op.c.Audio.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[Op.c.File.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            b = iArr2;
        }
    }

    public static final Op.c a(c cVar) {
        Intrinsics.j(cVar, "<this>");
        switch (a.a[cVar.ordinal()]) {
            case 1:
                return Op.c.Photo;
            case 2:
                return Op.c.Video;
            case 3:
                return Op.c.File;
            case 4:
                return Op.c.Audio;
            case 5:
                return Op.c.Text;
            case 6:
                return Op.c.Text;
            default:
                return Op.c.UNDEFINED;
        }
    }

    public static final F b(c cVar) {
        Intrinsics.j(cVar, "<this>");
        int i = a.a[cVar.ordinal()];
        return (i == 1 || i == 2) ? F.MEDIA : (i == 3 || i == 4) ? F.FILE : i != 5 ? F.MEMO : F.LINK;
    }

    public static final F c(Op.c cVar) {
        Intrinsics.j(cVar, "<this>");
        switch (a.b[cVar.ordinal()]) {
        }
        return F.FILE;
    }
}
