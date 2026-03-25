package Io;

import Io.h;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.SpannedString;
import com.kakao.talk.chat.spoiler.Spoiler;
import com.kakao.talk.widget.chip.type.SpoilerBackgroundSpan;
import com.kakao.talk.widget.chip.type.SpoilerGradientSpan;
import com.kakao.talk.widget.chip.type.SpoilerSpan;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.k;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* JADX INFO: compiled from: SpoilerUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a!\u0010\t\u001a\u00020\u0006*\u00020\u00002\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001¢\u0006\u0004\b\t\u0010\n\u001a/\u0010\u000f\u001a\u00020\u000b*\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a)\u0010\u0011\u001a\u00020\u000b*\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0001H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a+\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u00012\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0001H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0011\u0010\u0019\u001a\u00020\r*\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001d\u0010\u001d\u001a\u0004\u0018\u00010\u000b*\u0004\u0018\u00010\u000b2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Landroid/text/SpannableStringBuilder;", "", "Lcom/kakao/talk/chat/spoiler/Spoiler;", "spoilers", "LIo/e;", "spoilerSpanOptions", "", "i", "(Landroid/text/SpannableStringBuilder;Ljava/util/List;LIo/e;)V", "h", "(Landroid/text/SpannableStringBuilder;Ljava/util/List;)V", "", "text", "", "mentionAt", "g", "(Ljava/util/List;Ljava/lang/CharSequence;Ljava/util/List;)Ljava/lang/CharSequence;", "f", "(Lcom/kakao/talk/chat/spoiler/Spoiler;Ljava/lang/CharSequence;Ljava/util/List;)Ljava/lang/CharSequence;", "c", "(Ljava/lang/CharSequence;Ljava/util/List;)Ljava/util/List;", "length", "", "d", "(I)Ljava/lang/String;", "e", "(Ljava/lang/CharSequence;)I", "Landroid/content/Context;", "context", "k", "(Ljava/lang/CharSequence;Landroid/content/Context;)Ljava/lang/CharSequence;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class h {

    /* JADX INFO: renamed from: Io.h$a, reason: from toString */
    /* JADX INFO: compiled from: SpoilerUtils.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\n¨\u0006\u0016"}, d2 = {"Io/h$a", "", "", "index", "key", "", "label", "<init>", "(IILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "c", "Ljava/lang/String;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Marker {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int index;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int key;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String label;

        public Marker(int i, int i2, String str) {
            Intrinsics.j(str, "label");
            this.index = i;
            this.key = i2;
            this.label = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Marker)) {
                return false;
            }
            Marker marker = (Marker) other;
            return this.index == marker.index && this.key == marker.key && Intrinsics.e(this.label, marker.label);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.index) * 31) + Integer.hashCode(this.key)) * 31) + this.label.hashCode();
        }

        public String toString() {
            return "Marker(index=" + this.index + ", key=" + this.key + ", label=" + this.label + ")";
        }
    }

    public static final List<Integer> c(CharSequence charSequence, List<Integer> list) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= charSequence.length()) {
                break;
            }
            int i4 = i3 + 1;
            Integer numValueOf = charSequence.charAt(i2) == '@' ? Integer.valueOf(i3) : null;
            if (numValueOf != null) {
                arrayList.add(numValueOf);
            }
            i2++;
            i3 = i4;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            int i5 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Integer numValueOf2 = list.contains(Integer.valueOf(i5)) ? Integer.valueOf(((Number) obj).intValue()) : null;
            if (numValueOf2 != null) {
                arrayList2.add(numValueOf2);
            }
            i = i5;
        }
        return arrayList2;
    }

    public static final String d(int i) {
        StringBuilder sb = new StringBuilder();
        int i2 = i / 7;
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append("▛▞▟▚▛▞▙");
        }
        sb.append(StringsKt___StringsKt.f2("▛▞▟▚▛▞▙", i % 7));
        return sb.toString();
    }

    public static final int e(CharSequence charSequence) {
        Intrinsics.j(charSequence, "<this>");
        if (charSequence instanceof Spanned) {
            return ((Spanned) charSequence).getSpans(0, charSequence.length(), SpoilerSpan.class).length;
        }
        return 0;
    }

    public static final CharSequence f(Spoiler spoiler, CharSequence charSequence, List<Integer> list) {
        List<Integer> listC = c(charSequence, list);
        String strD = d(spoiler.getLength());
        Pair pairA = TuplesKt.a(Integer.valueOf(spoiler.getLoc()), Integer.valueOf(Math.min(spoiler.getLoc() + spoiler.getLength(), charSequence.length())));
        int iIntValue = ((Number) pairA.c()).intValue();
        int iIntValue2 = ((Number) pairA.d()).intValue();
        if (iIntValue > iIntValue2) {
            return charSequence;
        }
        CharSequence charSequenceB1 = StringsKt__StringsKt.b1(charSequence, iIntValue, iIntValue2, strD);
        ArrayList arrayList = new ArrayList(charSequenceB1.length());
        int i = 0;
        int i2 = 0;
        while (i < charSequenceB1.length()) {
            char cCharAt = charSequenceB1.charAt(i);
            int i3 = i2 + 1;
            if (listC.contains(Integer.valueOf(i2))) {
                cCharAt = '@';
            }
            arrayList.add(Character.valueOf(cCharAt));
            i++;
            i2 = i3;
        }
        return CollectionsKt.joinToString$default(arrayList, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    public static final CharSequence g(List<Spoiler> list, CharSequence charSequence, List<Integer> list2) {
        Intrinsics.j(charSequence, "text");
        Intrinsics.j(list2, "mentionAt");
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                charSequence = f((Spoiler) it.next(), charSequence, list2);
            }
        }
        return charSequence;
    }

    public static final void h(SpannableStringBuilder spannableStringBuilder, List<Spoiler> list) {
        Intrinsics.j(spannableStringBuilder, "<this>");
        List<Spoiler> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        for (Spoiler spoiler : list) {
            Pair pairA = TuplesKt.a(Integer.valueOf(spoiler.getLoc()), Integer.valueOf(Math.min(spoiler.getLoc() + spoiler.getLength(), spannableStringBuilder.length())));
            int iIntValue = ((Number) pairA.c()).intValue();
            int iIntValue2 = ((Number) pairA.d()).intValue();
            if (iIntValue > iIntValue2) {
                return;
            }
            CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(iIntValue, iIntValue2);
            Intrinsics.i(charSequenceSubSequence, "subSequence(...)");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append(charSequenceSubSequence);
            spannableStringBuilder2.setSpan(new SpoilerBackgroundSpan(0, 1, (DefaultConstructorMarker) null), 0, spannableStringBuilder2.length(), 33);
            spannableStringBuilder.replace(iIntValue, iIntValue2, (CharSequence) new SpannedString(spannableStringBuilder2));
        }
    }

    public static final void i(SpannableStringBuilder spannableStringBuilder, List<Spoiler> list, SpoilerSpanOptions spoilerSpanOptions) {
        Map<Integer, Boolean> mapD;
        Boolean bool;
        Intrinsics.j(spannableStringBuilder, "<this>");
        List<Spoiler> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        for (Spoiler spoiler : list) {
            Pair pairA = TuplesKt.a(Integer.valueOf(spoiler.getLoc()), Integer.valueOf(Math.min(spoiler.getLoc() + spoiler.getLength(), spannableStringBuilder.length())));
            int iIntValue = ((Number) pairA.c()).intValue();
            int iIntValue2 = ((Number) pairA.d()).intValue();
            if (iIntValue > iIntValue2) {
                return;
            }
            if (!((spoilerSpanOptions == null || (mapD = spoilerSpanOptions.d()) == null || (bool = mapD.get(Integer.valueOf(spoiler.getLoc()))) == null) ? false : bool.booleanValue())) {
                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(iIntValue, iIntValue2);
                Intrinsics.i(charSequenceSubSequence, "subSequence(...)");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append(charSequenceSubSequence);
                spannableStringBuilder2.setSpan(new SpoilerGradientSpan(spoilerSpanOptions), 0, spannableStringBuilder2.length(), 33);
                spannableStringBuilder.replace(iIntValue, iIntValue2, (CharSequence) new SpannedString(spannableStringBuilder2));
            }
        }
    }

    public static /* synthetic */ void j(SpannableStringBuilder spannableStringBuilder, List list, SpoilerSpanOptions spoilerSpanOptions, int i, Object obj) {
        if ((i & 2) != 0) {
            spoilerSpanOptions = null;
        }
        i(spannableStringBuilder, list, spoilerSpanOptions);
    }

    public static final CharSequence k(CharSequence charSequence, Context context) {
        int index = 0;
        Intrinsics.j(context, "context");
        if (charSequence == null || !(charSequence instanceof Spanned)) {
            return charSequence;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<Marker> arrayList2 = new ArrayList();
        Spanned spanned = (Spanned) charSequence;
        SpoilerGradientSpan[] spoilerGradientSpanArr = (SpoilerGradientSpan[]) spanned.getSpans(0, spanned.length(), SpoilerGradientSpan.class);
        if (!(spoilerGradientSpanArr.length == 0)) {
            String str = context.getString(2132020776) + " ";
            for (SpoilerGradientSpan spoilerGradientSpan : spoilerGradientSpanArr) {
                int spanStart = spanned.getSpanStart(spoilerGradientSpan);
                if (spanStart >= 0) {
                    arrayList.add(new Pair(Integer.valueOf(spanStart), str));
                }
                if (spanStart >= 0) {
                    arrayList2.add(new Marker(spanStart, spanStart, str));
                }
            }
        }
        SpoilerBackgroundSpan[] spoilerBackgroundSpanArr = (SpoilerBackgroundSpan[]) spanned.getSpans(0, spanned.length(), SpoilerBackgroundSpan.class);
        if (!(spoilerBackgroundSpanArr.length == 0)) {
            String str2 = context.getString(2132017236) + " ";
            String str3 = " " + context.getString(2132017235) + " ";
            for (SpoilerBackgroundSpan spoilerBackgroundSpan : spoilerBackgroundSpanArr) {
                int spanStart2 = spanned.getSpanStart(spoilerBackgroundSpan);
                int spanEnd = spanned.getSpanEnd(spoilerBackgroundSpan);
                if (spanStart2 < spanEnd) {
                    if (spanStart2 >= 0) {
                        arrayList2.add(new Marker(spanStart2, spanStart2, str2));
                    }
                    if (spanEnd >= 0) {
                        arrayList2.add(new Marker(spanEnd, -spanStart2, str3));
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return charSequence;
        }
        k.sortWith(arrayList2, px0.c.c(new Function1[]{new Function1() { // from class: Io.f
            public final Object invoke(Object obj) {
                return h.l((h.Marker) obj);
            }
        }, new Function1() { // from class: Io.g
            public final Object invoke(Object obj) {
                return h.m((h.Marker) obj);
            }
        }}));
        int length = spanned.length();
        Iterator it = arrayList2.iterator();
        int length2 = 0;
        while (it.hasNext()) {
            length2 += ((Marker) it.next()).getLabel().length();
        }
        StringBuilder sb = new StringBuilder(length + length2);
        for (Marker marker : arrayList2) {
            if (marker.getIndex() > index) {
                sb.append(charSequence, index, marker.getIndex());
            }
            sb.append(marker.getLabel());
            index = marker.getIndex();
        }
        if (index < spanned.length()) {
            sb.append(charSequence, index, spanned.length());
        }
        return sb.toString();
    }

    public static final Comparable l(Marker marker) {
        Intrinsics.j(marker, "it");
        return Integer.valueOf(marker.getIndex());
    }

    public static final Comparable m(Marker marker) {
        Intrinsics.j(marker, "it");
        return Integer.valueOf(marker.getKey());
    }
}
