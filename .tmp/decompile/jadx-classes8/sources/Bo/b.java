package Bo;

import android.content.res.Resources;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;

/* JADX INFO: compiled from: EmojiConst.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\f\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b¨\u0006\u000f"}, d2 = {"LBo/b;", "", "<init>", "()V", "Lkotlin/text/Regex;", "b", "Lkotlin/text/Regex;", "c", "()Lkotlin/text/Regex;", "EMOJI_RESOURCE_ID_REGEX", "", "()F", "CHATROOM_LAST_MESSAGE_EMOJI_SIZE", "a", "BOOK_MARK_EMOJI_SIZE", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class b {
    public static final b a = new b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Regex EMOJI_RESOURCE_ID_REGEX = new Regex("\\d+_\\d+");
    public static final int c = 8;

    public final float a() {
        return 15 * Resources.getSystem().getDisplayMetrics().scaledDensity * 1.384f;
    }

    public final float b() {
        return 13 * Resources.getSystem().getDisplayMetrics().scaledDensity * 1.4f;
    }

    public final Regex c() {
        return EMOJI_RESOURCE_ID_REGEX;
    }
}
