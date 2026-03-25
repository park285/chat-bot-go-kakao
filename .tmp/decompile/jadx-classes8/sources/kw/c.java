package kw;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContentType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0017\u0010\u0007\u001a\u00020\u0004*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lkw/b;", "LOp/c;", "b", "(Lkw/b;)LOp/c;", "Lkw/k;", "a", "(Lkw/b;)Lkw/k;", "toVerticalType", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class c {

    /* JADX INFO: compiled from: ContentType.kt */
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
            try {
                iArr[b.LINK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    public static final k a(b bVar) {
        int i = bVar == null ? -1 : a.a[bVar.ordinal()];
        if (i == 1 || i == 2) {
            return k.MEDIA;
        }
        if (i == 3 || i == 4) {
            return k.FILE;
        }
        if (i == 5) {
            return k.LINK;
        }
        throw new IllegalStateException(("Unknown content type: " + bVar).toString());
    }

    public static final Op.c b(b bVar) {
        Intrinsics.j(bVar, "<this>");
        int i = a.a[bVar.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? Op.c.UNDEFINED : Op.c.Text : Op.c.Audio : Op.c.File : Op.c.Video : Op.c.Photo;
    }
}
