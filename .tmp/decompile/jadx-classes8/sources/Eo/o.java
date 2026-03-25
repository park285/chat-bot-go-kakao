package Eo;

import com.kakao.talk.chat.mention.AllMention;
import com.kakao.talk.chat.mention.Mention;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.EnumC1925a;

/* JADX INFO: compiled from: MentionTracker.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"LEo/o;", "", "<init>", "()V", "", "Lcom/kakao/talk/chat/mention/Mention;", "mentions", "Lcom/kakao/talk/chat/mention/AllMention;", "allMention", "", "isVisibleInThreadDetail", "", "a", "(Ljava/util/List;Lcom/kakao/talk/chat/mention/AllMention;Z)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class o {
    public static final o a = new o();

    public final void a(List<Mention> mentions, AllMention allMention, boolean isVisibleInThreadDetail) {
        Intrinsics.j(mentions, "mentions");
        Iterator<T> it = mentions.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((Mention) it.next()).b().size();
        }
        boolean z = allMention != null;
        if (size > 0 || z) {
            EnumC1925a.C002.action(160).e("nm", String.valueOf(size)).e("am", z ? "y" : "n").e("r", isVisibleInThreadDetail ? "y" : "n").h();
        }
    }
}
