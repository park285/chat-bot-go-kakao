package Bo;

import FM.b;
import HM.s;
import L00.Y0;
import android.graphics.Paint;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.widget.TextView;
import com.kakao.talk.chat.ChatMessage;
import com.kakao.talk.chat.emoji.EmojiAttachment;
import com.kakao.talk.chat.emoji.EmojiInfo;
import com.kakao.talk.chat.mention.AllMention;
import com.kakao.talk.chat.mention.Mention;
import com.kakao.talk.chatbot.AiChatBotCommandAttachment;
import com.kakao.talk.widget.chip.type.AnimatedEmojiSpan;
import com.kakao.talk.widget.kspanwidget.EmojiSize;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.k;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import mf.O3;
import ry0.C2730t;
import ry0.EnumC1925a;
import yM.t;

/* JADX INFO: compiled from: EmojiUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\t\u001a\u00020\u0000*\u00020\b¢\u0006\u0004\b\t\u0010\n\u001aT\u0010\u0013\u001a\u00020\u0010*\u00020\b2A\u0010\u0012\u001a=\u0012\u0004\u0012\u00020\b\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000b¢\u0006\u0002\b\u0011¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0017\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u0019\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b\u0019\u0010\u0018\u001a+\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0015*\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00012\b\b\u0002\u0010\u001c\u001a\u00020\u0001¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0011\u0010!\u001a\u00020 *\u00020\u0000¢\u0006\u0004\b!\u0010\"\u001a\u0011\u0010#\u001a\u00020 *\u00020\u001a¢\u0006\u0004\b#\u0010$\u001a\u0019\u0010&\u001a\u00020\u0000*\u00020\u00002\u0006\u0010%\u001a\u00020\u0001¢\u0006\u0004\b&\u0010\u0004\u001a\u0011\u0010'\u001a\u00020\u0001*\u00020\u001a¢\u0006\u0004\b'\u0010(\u001a\u0013\u0010)\u001a\u0004\u0018\u00010\u0005*\u00020\u0005¢\u0006\u0004\b)\u0010*\u001a\u0013\u0010+\u001a\u0004\u0018\u00010\u0005*\u00020\u0005¢\u0006\u0004\b+\u0010*\u001a\u0017\u0010,\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b,\u0010-\u001a+\u00101\u001a\u00020\u00012\u0006\u0010.\u001a\u00020\u00052\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u00100\u001a\u00020\u0001¢\u0006\u0004\b1\u00102\u001a;\u00108\u001a\u0004\u0018\u00010\u001a2\u0006\u00103\u001a\u00020\u00052\f\u00105\u001a\b\u0012\u0004\u0012\u0002040\u00152\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109\u001a=\u0010>\u001a\u00020:2\u0006\u00103\u001a\u00020\u00052\f\u00105\u001a\b\u0012\u0004\u0012\u0002040\u00152\u0006\u0010;\u001a\u00020:2\b\u0010<\u001a\u0004\u0018\u0001062\u0006\u0010=\u001a\u00020 ¢\u0006\u0004\b>\u0010?\u001a'\u0010A\u001a\b\u0012\u0004\u0012\u00020@0\u0015*\u00020\u00052\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\bA\u0010B\u001a\u0017\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015*\u00020\u001a¢\u0006\u0004\bC\u0010D\u001a\u0015\u0010F\u001a\u00020\u00102\u0006\u0010E\u001a\u00020\u0005¢\u0006\u0004\bF\u0010G\u001a!\u0010K\u001a\u00020\u0001*\u00020\b2\u0006\u0010I\u001a\u00020H2\u0006\u0010J\u001a\u00020 ¢\u0006\u0004\bK\u0010L¨\u0006M"}, d2 = {"", "", "cutLength", "d", "(Ljava/lang/CharSequence;I)Ljava/lang/CharSequence;", "", "s", "(Ljava/lang/CharSequence;)Ljava/lang/String;", "Landroid/widget/TextView;", "p", "(Landroid/widget/TextView;)Ljava/lang/CharSequence;", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "selStart", "selEnd", "", "Lkotlin/ExtensionFunctionType;", "callBack", "u", "(Landroid/widget/TextView;Lkotlin/jvm/functions/Function3;)V", "", "Lcom/kakao/talk/chat/emoji/EmojiInfo;", "a", "(Ljava/util/List;)I", "c", "Landroid/text/Spanned;", "start", "end", "Lcom/kakao/talk/widget/chip/type/AnimatedEmojiSpan;", "i", "(Landroid/text/Spanned;II)Ljava/util/List;", "", "r", "(Ljava/lang/CharSequence;)Z", "q", "(Landroid/text/Spanned;)Z", "length", "v", "e", "(Landroid/text/Spanned;)I", "m", "(Ljava/lang/String;)Ljava/lang/String;", "n", "l", "(Ljava/util/List;)Ljava/lang/String;", "str", "emojiInfoList", "maxVisibleLength", "k", "(Ljava/lang/String;Ljava/util/List;I)I", "originMessage", "Lcom/kakao/talk/chat/mention/Mention;", "mentions", "Lhp/t;", "chatRoom", "g", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lhp/t;)Landroid/text/Spanned;", "Lcom/kakao/talk/chat/emoji/EmojiAttachment;", "originEmojiAttachment", "chat", "isOpenChat", "o", "(Ljava/lang/String;Ljava/util/List;Lcom/kakao/talk/chat/emoji/EmojiAttachment;Lhp/t;Z)Lcom/kakao/talk/chat/emoji/EmojiAttachment;", "LBo/f;", "h", "(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "f", "(Landroid/text/Spanned;)Ljava/util/List;", "message", "w", "(Ljava/lang/String;)V", "Lcom/kakao/talk/widget/kspanwidget/EmojiSize;", "emojiSize", "fitEmojiToLineHeightForce", "b", "(Landroid/widget/TextView;Lcom/kakao/talk/widget/kspanwidget/EmojiSize;Z)I", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class g {

    /* JADX INFO: compiled from: EmojiUtils.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[s.e.values().length];
            try {
                iArr[s.e.EMOJI_CAN_ANIMATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[s.e.EMOJI_CANNOT_ANIMATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[s.e.UNDEFINED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return px0.c.e(Integer.valueOf(((SpanAndPositionData) t).getSpanStart()), Integer.valueOf(((SpanAndPositionData) t2).getSpanStart()));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return px0.c.e(Integer.valueOf(((EmojiSpanAnchorPositionInfo) t).getAnchorOrd()), Integer.valueOf(((EmojiSpanAnchorPositionInfo) t2).getAnchorOrd()));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return px0.c.e(Integer.valueOf(((EmojiSpanPositionInfo) t).getSpanStartIndex()), Integer.valueOf(((EmojiSpanPositionInfo) t2).getSpanStartIndex()));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class e<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return px0.c.e(Integer.valueOf(((SpanInfo) t).getStart()), Integer.valueOf(((SpanInfo) t2).getStart()));
        }
    }

    /* JADX INFO: renamed from: Bo.g$f, reason: from toString */
    /* JADX INFO: compiled from: EmojiUtils.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Bo/g$f", "", "", "start", "end", "Lcom/kakao/talk/widget/chip/type/AnimatedEmojiSpan;", "span", "<init>", "(IILcom/kakao/talk/widget/chip/type/AnimatedEmojiSpan;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "c", "b", "Lcom/kakao/talk/widget/chip/type/AnimatedEmojiSpan;", "()Lcom/kakao/talk/widget/chip/type/AnimatedEmojiSpan;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SpanInfo {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int start;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int end;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final AnimatedEmojiSpan span;

        public SpanInfo(int i, int i2, AnimatedEmojiSpan animatedEmojiSpan) {
            Intrinsics.j(animatedEmojiSpan, "span");
            this.start = i;
            this.end = i2;
            this.span = animatedEmojiSpan;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getEnd() {
            return this.end;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final AnimatedEmojiSpan getSpan() {
            return this.span;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getStart() {
            return this.start;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SpanInfo)) {
                return false;
            }
            SpanInfo spanInfo = (SpanInfo) other;
            return this.start == spanInfo.start && this.end == spanInfo.end && Intrinsics.e(this.span, spanInfo.span);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.start) * 31) + Integer.hashCode(this.end)) * 31) + this.span.hashCode();
        }

        public String toString() {
            return "SpanInfo(start=" + this.start + ", end=" + this.end + ", span=" + this.span + ")";
        }
    }

    public static final int a(List<EmojiInfo> list) {
        Intrinsics.j(list, "<this>");
        Iterator<T> it = list.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((EmojiInfo) it.next()).b().size();
        }
        return size;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final int b(TextView textView, EmojiSize emojiSize, boolean z) throws NoWhenBranchMatchedException {
        int ratioForTextSize;
        TextPaint paint;
        Paint.FontMetricsInt fontMetricsInt;
        Intrinsics.j(textView, "<this>");
        Intrinsics.j(emojiSize, "emojiSize");
        if (emojiSize instanceof EmojiSize.Fixed) {
            ratioForTextSize = ((EmojiSize.Fixed) emojiSize).getSize();
        } else {
            if (!(emojiSize instanceof EmojiSize.Ratio)) {
                throw new NoWhenBranchMatchedException();
            }
            ratioForTextSize = (int) (((EmojiSize.Ratio) emojiSize).getRatioForTextSize() * textView.getTextSize());
        }
        int iMax = 0;
        if (ratioForTextSize <= 0) {
            return 0;
        }
        if (z && (paint = textView.getPaint()) != null && (fontMetricsInt = paint.getFontMetricsInt()) != null) {
            int i = fontMetricsInt.descent;
            iMax = Math.max(0, ((i - fontMetricsInt.ascent) + Math.max(fontMetricsInt.bottom, i)) - ratioForTextSize);
        }
        return ratioForTextSize + iMax;
    }

    public static final int c(List<EmojiInfo> list) {
        Intrinsics.j(list, "<this>");
        int len = 0;
        for (EmojiInfo emojiInfo : list) {
            len += emojiInfo.getLen() * emojiInfo.b().size();
        }
        return len;
    }

    public static final CharSequence d(CharSequence charSequence, int i) {
        Intrinsics.j(charSequence, "<this>");
        if (charSequence.length() <= i) {
            return charSequence;
        }
        if (!(charSequence instanceof Spanned)) {
            return Y0.t(charSequence, i);
        }
        Spanned spanned = (Spanned) charSequence;
        int i2 = i + 1;
        Iterator<T> it = i(spanned, i2, i2).iterator();
        while (it.hasNext()) {
            int spanStart = spanned.getSpanStart((AnimatedEmojiSpan) it.next());
            if (spanStart >= 0) {
                i = Math.min(i, spanStart);
            }
        }
        return Y0.t(charSequence, i);
    }

    public static final int e(Spanned spanned) {
        Intrinsics.j(spanned, "<this>");
        int spanEnd = 0;
        List<AnimatedEmojiSpan> listJ = j(spanned, 0, 0, 3, null);
        for (AnimatedEmojiSpan animatedEmojiSpan : listJ) {
            spanEnd += spanned.getSpanEnd(animatedEmojiSpan) - spanned.getSpanStart(animatedEmojiSpan);
        }
        return (spanned.length() - spanEnd) + listJ.size();
    }

    public static final List<EmojiInfo> f(Spanned spanned) {
        String resourceId;
        Object next;
        List<Integer> listB;
        Intrinsics.j(spanned, "<this>");
        int i = 0;
        List<AnimatedEmojiSpan> listJ = j(spanned, 0, 0, 3, null);
        ArrayList arrayList = new ArrayList();
        ArrayList<SpanAndPositionData> arrayList2 = new ArrayList();
        LinkedHashSet<Pair> linkedHashSet = new LinkedHashSet();
        for (AnimatedEmojiSpan animatedEmojiSpan : listJ) {
            int spanStart = spanned.getSpanStart(animatedEmojiSpan);
            int spanEnd = spanned.getSpanEnd(animatedEmojiSpan);
            if (spanStart < spanEnd && spanStart >= 0 && spanStart < spanned.length() && spanEnd >= 0 && spanEnd <= spanned.length()) {
                if (!linkedHashSet.isEmpty()) {
                    for (Pair pair : linkedHashSet) {
                        int iIntValue = ((Number) pair.g()).intValue();
                        if ((spanStart >= ((Number) pair.h()).intValue() || iIntValue > spanStart) && (spanStart >= ((Number) pair.g()).intValue() || ((Number) pair.h()).intValue() > spanEnd)) {
                        }
                    }
                }
                linkedHashSet.add(TuplesKt.a(Integer.valueOf(spanStart), Integer.valueOf(spanEnd)));
                arrayList2.add(new SpanAndPositionData(animatedEmojiSpan, spanStart, spanEnd));
            }
        }
        if (arrayList2.size() > 1) {
            k.sortWith(arrayList2, new b());
        }
        int i2 = 0;
        for (SpanAndPositionData spanAndPositionData : arrayList2) {
            while (i < spanAndPositionData.getSpanStart() && i < spanned.length()) {
                if (spanned.charAt(i) == '(') {
                    i2++;
                }
                i++;
            }
            if (i < spanned.length() && (resourceId = spanAndPositionData.getSpan().getResourceId()) != null) {
                int spanEnd2 = spanAndPositionData.getSpanEnd() - spanAndPositionData.getSpanStart();
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    EmojiInfo emojiInfo = (EmojiInfo) next;
                    if (Intrinsics.e(emojiInfo.getId(), resourceId) && emojiInfo.getLen() == spanEnd2) {
                        break;
                    }
                }
                EmojiInfo emojiInfo2 = (EmojiInfo) next;
                if (emojiInfo2 == null || (listB = emojiInfo2.b()) == null) {
                    arrayList.add(new EmojiInfo(resourceId, spanEnd2, CollectionsKt.mutableListOf(new Integer[]{Integer.valueOf(i2 + 1)})));
                } else {
                    listB.add(Integer.valueOf(i2 + 1));
                }
            }
        }
        return arrayList;
    }

    public static final Spanned g(String str, List<Mention> list, List<EmojiInfo> list2, C2730t c2730t) {
        Intrinsics.j(str, "originMessage");
        Intrinsics.j(list, "mentions");
        Intrinsics.j(list2, "emojiInfoList");
        Intrinsics.j(c2730t, "chatRoom");
        CharSequence charSequenceG = str;
        if (!list2.isEmpty()) {
            charSequenceG = Ao.k.g(str, list2, b.a.d(t.C().getEmojiManager(), (WeakReference) null, (Function1) null, new EmojiDataForLoad(list2, 1, false, null, false, 28, null), false, 8, (Object) null));
        }
        CharSequence charSequenceA = Ao.k.A(new ChatMessage(charSequenceG, list, (List) null, (AiChatBotCommandAttachment.Shortcut) null, (AllMention) null, (List) null, 60, (DefaultConstructorMarker) null), false, O3.q(c2730t), c2730t, false, false, false, 48, null);
        if (charSequenceA instanceof Spanned) {
            return (Spanned) charSequenceA;
        }
        return null;
    }

    public static final List<EmojiSpanPositionInfo> h(String str, List<EmojiInfo> list) {
        if (str.length() == 0) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (EmojiInfo emojiInfo : list) {
            Iterator<T> it = emojiInfo.b().iterator();
            while (it.hasNext()) {
                arrayList2.add(new EmojiSpanAnchorPositionInfo(((Number) it.next()).intValue(), emojiInfo.getLen()));
            }
        }
        if (arrayList2.size() > 1) {
            k.sortWith(arrayList2, new c());
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < str.length() && i < arrayList2.size(); i3++) {
            if (str.charAt(i3) == '(' && (i2 = i2 + 1) == ((EmojiSpanAnchorPositionInfo) arrayList2.get(i)).getAnchorOrd()) {
                arrayList.add(new EmojiSpanPositionInfo(i3, ((EmojiSpanAnchorPositionInfo) arrayList2.get(i)).getSpanLength()));
                i++;
            }
        }
        return CollectionsKt.sortedWith(arrayList, new d());
    }

    public static final List<AnimatedEmojiSpan> i(Spanned spanned, int i, int i2) {
        Intrinsics.j(spanned, "<this>");
        Object[] spans = spanned.getSpans(i, i2, AnimatedEmojiSpan.class);
        Intrinsics.i(spans, "getSpans(...)");
        return ArraysKt___ArraysKt.T1(spans);
    }

    public static /* synthetic */ List j(Spanned spanned, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = spanned.length();
        }
        return i(spanned, i, i2);
    }

    public static final int k(String str, List<EmojiInfo> list, int i) {
        Intrinsics.j(str, "str");
        Intrinsics.j(list, "emojiInfoList");
        if (list.isEmpty()) {
            return Math.min(str.length(), i);
        }
        List<EmojiSpanPositionInfo> listH = h(str, list);
        if (listH.isEmpty() || str.length() <= i) {
            return Math.min(str.length(), i);
        }
        int spanLength = 0;
        int i2 = 0;
        int i3 = 0;
        while (spanLength < str.length() && i2 < i && i3 < listH.size()) {
            int i4 = i3 + 1;
            EmojiSpanPositionInfo emojiSpanPositionInfo = listH.get(i3);
            int spanStartIndex = emojiSpanPositionInfo.getSpanStartIndex() - spanLength;
            if (i2 + spanStartIndex >= i) {
                return (spanLength + i) - i2;
            }
            i2 += spanStartIndex + 1;
            spanLength += spanStartIndex + emojiSpanPositionInfo.getSpanLength();
            i3 = i4;
        }
        if (i3 != listH.size()) {
            return spanLength;
        }
        return spanLength + Math.min(i - i2, str.length() - spanLength);
    }

    public static final String l(List<EmojiInfo> list) {
        Intrinsics.j(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            String strM = m(((EmojiInfo) it.next()).getId());
            if (strM != null) {
                arrayList.add(strM);
            }
        }
        return CollectionsKt.joinToString$default(CollectionsKt.distinct(arrayList), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    public static final String m(String str) {
        int iV0;
        Intrinsics.j(str, "<this>");
        if (!Bo.b.a.c().j(str) || (iV0 = StringsKt__StringsKt.v0(str, '_', 0, false, 6, (Object) null)) < 0) {
            return null;
        }
        String strSubstring = str.substring(0, iV0);
        Intrinsics.i(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final String n(String str) {
        int iV0;
        Intrinsics.j(str, "<this>");
        if (!Bo.b.a.c().j(str) || (iV0 = StringsKt__StringsKt.v0(str, '_', 0, false, 6, (Object) null) + 1) < 0 || iV0 >= str.length()) {
            return null;
        }
        String strSubstring = str.substring(iV0);
        Intrinsics.i(strSubstring, "substring(...)");
        return StringsKt__StringsKt.Q1(strSubstring, new char[]{'0'});
    }

    public static final EmojiAttachment o(String str, List<Mention> list, EmojiAttachment emojiAttachment, C2730t c2730t, boolean z) {
        List<EmojiInfo> listF;
        Intrinsics.j(str, "originMessage");
        Intrinsics.j(list, "mentions");
        Intrinsics.j(emojiAttachment, "originEmojiAttachment");
        if (list.isEmpty()) {
            return emojiAttachment;
        }
        if (emojiAttachment.c().isEmpty()) {
            return new EmojiAttachment(0, 0, (List) null, 7, (DefaultConstructorMarker) null);
        }
        CharSequence charSequenceA = Ao.k.A(new ChatMessage(Ao.k.g(new SpannableString(str), emojiAttachment.c(), b.a.d(t.C().getEmojiManager(), (WeakReference) null, (Function1) null, new EmojiDataForLoad(emojiAttachment.c(), 1, false, null, false, 28, null), false, 8, (Object) null)), list, (List) null, (AiChatBotCommandAttachment.Shortcut) null, (AllMention) null, (List) null, 60, (DefaultConstructorMarker) null), false, z, c2730t, false, false, false, 40, null);
        Spanned spanned = charSequenceA instanceof Spanned ? (Spanned) charSequenceA : null;
        return (spanned == null || (listF = f(spanned)) == null) ? new EmojiAttachment(0, 0, (List) null, 7, (DefaultConstructorMarker) null) : new EmojiAttachment(a(listF), c(listF), listF);
    }

    public static final CharSequence p(TextView textView) {
        Intrinsics.j(textView, "<this>");
        int selectionStart = textView.getSelectionStart();
        int selectionEnd = textView.getSelectionEnd();
        return textView.getText().subSequence(Math.max(0, Math.min(selectionStart, selectionEnd)), Math.max(0, Math.max(selectionStart, selectionEnd)));
    }

    public static final boolean q(Spanned spanned) {
        Intrinsics.j(spanned, "<this>");
        return spanned.nextSpanTransition(-1, spanned.length(), AnimatedEmojiSpan.class) < spanned.length();
    }

    public static final boolean r(CharSequence charSequence) {
        Intrinsics.j(charSequence, "<this>");
        if (charSequence instanceof Spanned) {
            return q((Spanned) charSequence);
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0181 A[Catch: Exception -> 0x01a9, TryCatch #0 {Exception -> 0x01a9, blocks: (B:3:0x0006, B:5:0x000e, B:7:0x0013, B:9:0x0018, B:12:0x001f, B:14:0x0024, B:15:0x003b, B:17:0x0041, B:18:0x005e, B:19:0x0067, B:21:0x006d, B:24:0x0080, B:27:0x008c, B:28:0x0090, B:30:0x009f, B:32:0x00a4, B:33:0x00b2, B:35:0x00b8, B:37:0x00c0, B:38:0x00c3, B:43:0x00f0, B:48:0x0108, B:49:0x010b, B:51:0x0113, B:52:0x012e, B:62:0x014d, B:63:0x0152, B:64:0x0153, B:67:0x0177, B:69:0x0181, B:72:0x0189, B:65:0x0164, B:66:0x0175, B:55:0x013b, B:46:0x0102, B:71:0x0188, B:73:0x0190), top: B:77:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String s(java.lang.CharSequence r13) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Bo.g.s(java.lang.CharSequence):java.lang.String");
    }

    public static final boolean t(List<SpanInfo> list, int i, SpanInfo spanInfo) {
        return i >= 0 && i < list.size() && list.get(i).getStart() == spanInfo.getEnd() && Intrinsics.e(list.get(i).getSpan().getResourceId(), spanInfo.getSpan().getResourceId());
    }

    public static final void u(TextView textView, Function3<? super TextView, ? super Integer, ? super Integer, Unit> function3) {
        Intrinsics.j(textView, "<this>");
        Intrinsics.j(function3, "callBack");
        int selectionStart = textView.getSelectionStart();
        int selectionEnd = textView.getSelectionEnd();
        function3.invoke(textView, Integer.valueOf(Math.max(0, Math.min(selectionStart, selectionEnd))), Integer.valueOf(Math.max(0, Math.max(selectionStart, selectionEnd))));
    }

    public static final CharSequence v(CharSequence charSequence, int i) {
        Intrinsics.j(charSequence, "<this>");
        if (!(charSequence instanceof Spanned)) {
            return Y0.t(charSequence, i);
        }
        Spanned spanned = (Spanned) charSequence;
        if (!q(spanned)) {
            return Y0.t(charSequence, i);
        }
        return Y0.t(charSequence, k(charSequence.toString(), f(spanned), i));
    }

    public static final void w(String str) {
        Intrinsics.j(str, "message");
        if (str.length() != 0 && t.C().getDefaultEmoticonManager().c(str).a() > 0) {
            EnumC1925a.C002.action(373).h();
        }
    }
}
