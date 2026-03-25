package Bo;

import JM.m;
import JM.n;
import Yq.j;
import com.kakao.talk.chat.emoji.EmojiAttachment;
import com.kakao.talk.chat.emoji.EmojiInfo;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import ry0.EnumC1925a;

/* JADX INFO: compiled from: EmojiAttachment.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/talk/chat/emoji/EmojiAttachment;", "", "message", "LJM/m;", "keyboardType", "", "a", "(Lcom/kakao/talk/chat/emoji/EmojiAttachment;Ljava/lang/String;LJM/m;)V", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a {

    /* JADX INFO: renamed from: Bo.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class C0005a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return px0.c.e(Integer.valueOf(((EmojiInfo) t2).b().size()), Integer.valueOf(((EmojiInfo) t).b().size()));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b<T> implements Comparator {
        public final /* synthetic */ Comparator C;

        public b(Comparator comparator) {
            this.C = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int iCompare = this.C.compare(t, t2);
            return iCompare != 0 ? iCompare : px0.c.e(((EmojiInfo) t).getId(), ((EmojiInfo) t2).getId());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(EmojiAttachment emojiAttachment, String str, m mVar) {
        String str2;
        String strN;
        Intrinsics.j(emojiAttachment, "<this>");
        Intrinsics.j(str, "message");
        Intrinsics.j(mVar, "keyboardType");
        if (emojiAttachment.c().isEmpty()) {
            return;
        }
        Object[] objArr = emojiAttachment.getSumOfEmojiAltTextLen() == str.length();
        String str3 = "3";
        if (objArr != false) {
            if (emojiAttachment.getCountsOfEmoji() == 1) {
                str3 = "1";
            } else if (emojiAttachment.getCountsOfEmoji() <= 6) {
                str3 = "2";
            }
        }
        if (objArr == true) {
            str2 = "n";
        } else {
            int sumOfEmojiAltTextLen = emojiAttachment.getSumOfEmojiAltTextLen();
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (!StringsKt__StringsKt.e0("\n\t ", cCharAt, false, 2, (Object) null)) {
                    sb.append(cCharAt);
                }
            }
            str2 = sumOfEmojiAltTextLen == sb.toString().length() ? "e" : "y";
        }
        List<EmojiInfo> listC = emojiAttachment.c();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listC.iterator();
        while (it.hasNext()) {
            String strM = g.m(((EmojiInfo) it.next()).getId());
            if (strM != null) {
                arrayList.add(strM);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.distinct(arrayList), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        String strValueOf = String.valueOf(emojiAttachment.getCountsOfEmoji());
        String strValueOf2 = String.valueOf(emojiAttachment.c().size());
        List<EmojiInfo> listTake = CollectionsKt.take(CollectionsKt.sortedWith(emojiAttachment.c(), new b(new C0005a())), 75);
        ArrayList arrayList2 = new ArrayList();
        for (EmojiInfo emojiInfo : listTake) {
            String strM2 = g.m(emojiInfo.getId());
            String str4 = (strM2 == null || (strN = g.n(emojiInfo.getId())) == null) ? null : strM2 + "_" + strN + "_" + emojiInfo.b().size();
            if (str4 != null) {
                arrayList2.add(str4);
            }
        }
        EnumC1925a.C015.action(87).e("met", str3).e("txt", str2).e("e", strJoinToString$default).e("c", strValueOf).e("c_u", strValueOf2).e("i_i_c", CollectionsKt.joinToString$default(arrayList2, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)).e("r", n.a(mVar)).e("y", String.valueOf(HU.g.i(j.C.j()) ? 1 : 0)).h();
    }
}
