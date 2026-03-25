package Eo;

import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import com.kakao.talk.chat.mention.AllMention;
import com.kakao.talk.widget.chip.type.AllMentionSpanToken;
import kotlin.Metadata;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* JADX INFO: compiled from: AllMentionUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a#\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "Lcom/kakao/talk/chat/mention/AllMention;", "allMention", "", "applySpan", "c", "(Ljava/lang/CharSequence;Lcom/kakao/talk/chat/mention/AllMention;Z)Ljava/lang/CharSequence;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class e {
    public static final CharSequence c(CharSequence charSequence, AllMention allMention, boolean z) {
        Integer num;
        Intrinsics.j(charSequence, "<this>");
        if (allMention == null || (num = (Integer) SequencesKt___SequencesKt.Q(SequencesKt___SequencesKt.e0(SequencesKt___SequencesKt.R(SequencesKt___SequencesKt.x0(StringsKt___StringsKt.S1(charSequence)), new Function1() { // from class: Eo.c
            public final Object invoke(Object obj) {
                return Boolean.valueOf(e.d((IndexedValue) obj));
            }
        }), new Function1() { // from class: Eo.d
            public final Object invoke(Object obj) {
                return Integer.valueOf(e.e((IndexedValue) obj));
            }
        }), allMention.getAt() - 1)) == null) {
            return charSequence;
        }
        int iIntValue = num.intValue();
        if (!StringsKt__StringsKt.q1(charSequence.subSequence(iIntValue, charSequence.length()), "@all", false, 2, (Object) null)) {
            return charSequence;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence.subSequence(0, iIntValue));
        spannableStringBuilder.append((CharSequence) "@all");
        int i = iIntValue + 4;
        spannableStringBuilder.append(charSequence.subSequence(i, charSequence.length()));
        if (z) {
            spannableStringBuilder.setSpan(new AllMentionSpanToken(true), iIntValue, i, 33);
        }
        return new SpannedString(spannableStringBuilder);
    }

    public static final boolean d(IndexedValue indexedValue) {
        Intrinsics.j(indexedValue, "it");
        return ((Character) indexedValue.d()).charValue() == '@';
    }

    public static final int e(IndexedValue indexedValue) {
        Intrinsics.j(indexedValue, "it");
        return indexedValue.c();
    }
}
