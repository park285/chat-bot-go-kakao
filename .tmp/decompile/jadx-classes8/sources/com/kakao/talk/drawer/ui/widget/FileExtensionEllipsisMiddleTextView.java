package com.kakao.talk.drawer.ui.widget;

import android.content.Context;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.widget.TextView;
import com.kakao.talk.theme.widget.ThemeTextView;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: FileExtensionEllipsisMiddleTextView.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 62\u00020\u0001:\u0001+B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\u00020\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u001b\u0010$\u001a\u0004\u0018\u00010\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b$\u0010%J1\u0010+\u001a\u00020\u00132\b\u0010&\u001a\u0004\u0018\u00010\u00102\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u0006H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\rH\u0002¢\u0006\u0004\b.\u0010/R\u0018\u00102\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00105\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00067"}, d2 = {"Lcom/kakao/talk/drawer/ui/widget/FileExtensionEllipsisMiddleTextView;", "Lcom/kakao/talk/theme/widget/ThemeTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "text", "width", "Landroid/text/StaticLayout;", "g", "(Ljava/lang/String;I)Landroid/text/StaticLayout;", "", "Landroid/widget/TextView$BufferType;", "type", "", "setText", "(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V", "k", "()V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "newText", "", "l", "(Ljava/lang/CharSequence;)Z", "Landroid/text/Spanned;", "oldText", "i", "(Landroid/text/Spanned;Landroid/text/Spanned;)Z", "h", "(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "source", "Landroid/text/SpannableStringBuilder;", "destination", "start", "end", "a", "(Ljava/lang/CharSequence;Landroid/text/SpannableStringBuilder;II)V", "layout", "j", "(Landroid/text/StaticLayout;)Z", "C", "Ljava/lang/CharSequence;", "fullText", "D", "Z", "isEllipsized", "E", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class FileExtensionEllipsisMiddleTextView extends ThemeTextView {
    public static final int F = 8;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public CharSequence fullText;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public boolean isEllipsized;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FileExtensionEllipsisMiddleTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final StaticLayout g(String text, int width) {
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(text, 0, text.length(), getPaint(), Math.max(0, width)).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(false).setMaxLines(getMaxLines()).setBreakStrategy(0).build();
        Intrinsics.i(staticLayoutBuild, "build(...)");
        return staticLayoutBuild;
    }

    public final void a(CharSequence source, SpannableStringBuilder destination, int start, int end) {
        if (source instanceof Spanned) {
            Spanned spanned = (Spanned) source;
            Iterator itA = ArrayIteratorKt.a(spanned.getSpans(start, end, Object.class));
            while (itA.hasNext()) {
                Object next = itA.next();
                int spanStart = spanned.getSpanStart(next);
                int spanEnd = spanned.getSpanEnd(next);
                int i = end - start;
                destination.setSpan(next, Math.max(0, ((spanStart - start) + destination.length()) - i), Math.min(destination.length(), ((spanEnd - start) + destination.length()) - i), spanned.getSpanFlags(next));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final CharSequence h(CharSequence text) {
        if (text == null || text.length() == 0) {
            return text;
        }
        int measuredWidth = (getMeasuredWidth() - getPaddingStart()) - getPaddingEnd();
        if (measuredWidth <= 0) {
            return text;
        }
        TextPaint paint = getPaint();
        int iD0 = StringsKt__StringsKt.D0(text, '.', 0, false, 6, (Object) null);
        String string = iD0 > 0 ? text.subSequence(0, iD0).toString() : text.toString();
        String string2 = iD0 > 0 ? text.subSequence(iD0, text.length()).toString() : "";
        float fMeasureText = (measuredWidth - paint.measureText(string2)) - paint.measureText("…");
        if (fMeasureText <= 0.0f) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "…");
            spannableStringBuilder.append((CharSequence) string2);
            a(text, spannableStringBuilder, iD0, text.length());
            return spannableStringBuilder;
        }
        StaticLayout staticLayoutG = g(string, (int) fMeasureText);
        if (staticLayoutG.getLineCount() <= getMaxLines() || !j(staticLayoutG)) {
            return text;
        }
        int lineEnd = staticLayoutG.getLineEnd(getMaxLines() - 1);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append(text.subSequence(0, lineEnd));
        a(text, spannableStringBuilder2, 0, lineEnd);
        spannableStringBuilder2.append((CharSequence) "…");
        spannableStringBuilder2.append((CharSequence) string2);
        a(text, spannableStringBuilder2, iD0, text.length());
        return spannableStringBuilder2;
    }

    public final boolean i(Spanned newText, Spanned oldText) {
        Object[] spans = newText.getSpans(0, newText.length(), Object.class);
        Object[] spans2 = oldText.getSpans(0, oldText.length(), Object.class);
        if (spans.length != spans2.length) {
            return false;
        }
        Intrinsics.g(spans);
        Collection collectionC0 = ArraysKt___ArraysKt.C0(spans);
        if ((collectionC0 instanceof Collection) && collectionC0.isEmpty()) {
            return true;
        }
        IntIterator it = collectionC0.iterator();
        while (it.hasNext()) {
            int iA = it.a();
            Object obj = spans[iA];
            Object obj2 = spans2[iA];
            if (!Intrinsics.e(obj, obj2) || newText.getSpanStart(obj) != oldText.getSpanStart(obj2) || newText.getSpanEnd(obj) != oldText.getSpanEnd(obj2) || newText.getSpanFlags(obj) != oldText.getSpanFlags(obj2)) {
                return false;
            }
        }
        return true;
    }

    public final boolean j(StaticLayout layout) {
        int lineEnd = layout.getLineEnd(layout.getLineCount() - 1);
        CharSequence charSequence = this.fullText;
        return lineEnd < (charSequence != null ? charSequence.length() : 0);
    }

    public final void k() {
        CharSequence charSequence = this.fullText;
        if (charSequence != null) {
            this.isEllipsized = false;
            super.setText(h(charSequence), TextView.BufferType.NORMAL);
        }
    }

    public final boolean l(CharSequence newText) {
        CharSequence charSequence;
        if (newText == null || (charSequence = this.fullText) == null || !Intrinsics.e(newText, charSequence)) {
            return true;
        }
        if (newText instanceof Spanned) {
            CharSequence charSequence2 = this.fullText;
            if (charSequence2 instanceof Spanned) {
                Intrinsics.h(charSequence2, "null cannot be cast to non-null type android.text.Spanned");
                if (!i((Spanned) newText, (Spanned) charSequence2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super/*androidx.appcompat.widget.AppCompatTextView*/.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (getMeasuredWidth() > 0 && getMeasuredWidth() > 0 && getVisibility() == 0 && !this.isEllipsized) {
            CharSequence charSequenceH = h(this.fullText);
            if (Intrinsics.e(getText(), charSequenceH)) {
                return;
            }
            this.isEllipsized = true;
            super.setText(charSequenceH, TextView.BufferType.NORMAL);
        }
    }

    public void setText(CharSequence text, TextView.BufferType type) {
        if (l(text)) {
            this.fullText = text;
            this.isEllipsized = false;
            super.setText(h(text), type);
        }
    }

    public /* synthetic */ FileExtensionEllipsisMiddleTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FileExtensionEllipsisMiddleTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.j(context, "context");
    }
}
