package Wm;

import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.widget.TextView;
import com.kakao.talk.bubble.leverage.model.component.TextAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextAttributeUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\n\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\t\u001a\u001b\u0010\u000b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\t\u001a\u001b\u0010\f\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Landroid/widget/TextView;", "Lcom/kakao/talk/bubble/leverage/model/component/TextAttribute;", "attribute", "", "d", "(Landroid/widget/TextView;Lcom/kakao/talk/bubble/leverage/model/component/TextAttribute;)V", "", "flag", "a", "(Landroid/widget/TextView;Z)V", "b", "e", "c", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class b {
    public static final void a(TextView textView, boolean z) {
        Intrinsics.j(textView, "<this>");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            StyleSpan styleSpan = new StyleSpan(1);
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append(textView.getText());
            spannableStringBuilder.setSpan(styleSpan, length, spannableStringBuilder.length(), 17);
        } else {
            Typeface typeface = textView.getTypeface();
            textView.setTypeface(null, (typeface == null || !typeface.isItalic()) ? 0 : 2);
            for (Object obj : spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), StyleSpan.class)) {
                StyleSpan styleSpan2 = (StyleSpan) obj;
                if (styleSpan2.getStyle() == 1) {
                    spannableStringBuilder.removeSpan(styleSpan2);
                }
            }
            spannableStringBuilder.append(textView.getText());
        }
        textView.setText(new SpannedString(spannableStringBuilder));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(android.widget.TextView r6, boolean r7) {
        /*
            android.text.SpannableStringBuilder r0 = new android.text.SpannableStringBuilder
            r0.<init>()
            r1 = 2
            if (r7 == 0) goto L22
            android.text.style.StyleSpan r7 = new android.text.style.StyleSpan
            r7.<init>(r1)
            int r1 = r0.length()
            java.lang.CharSequence r2 = r6.getText()
            r0.append(r2)
            int r2 = r0.length()
            r3 = 17
            r0.setSpan(r7, r1, r2, r3)
            goto L5a
        L22:
            android.graphics.Typeface r7 = r6.getTypeface()
            r2 = 0
            if (r7 == 0) goto L31
            boolean r7 = r7.isBold()
            r3 = 1
            if (r7 != r3) goto L31
            goto L32
        L31:
            r3 = r2
        L32:
            r7 = 0
            r6.setTypeface(r7, r3)
            int r7 = r0.length()
            java.lang.Class<android.text.style.StyleSpan> r3 = android.text.style.StyleSpan.class
            java.lang.Object[] r7 = r0.getSpans(r2, r7, r3)
            int r3 = r7.length
        L41:
            if (r2 >= r3) goto L53
            r4 = r7[r2]
            android.text.style.StyleSpan r4 = (android.text.style.StyleSpan) r4
            int r5 = r4.getStyle()
            if (r5 != r1) goto L50
            r0.removeSpan(r4)
        L50:
            int r2 = r2 + 1
            goto L41
        L53:
            java.lang.CharSequence r7 = r6.getText()
            r0.append(r7)
        L5a:
            android.text.SpannedString r7 = new android.text.SpannedString
            r7.<init>(r0)
            r6.setText(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Wm.b.b(android.widget.TextView, boolean):void");
    }

    public static final void c(TextView textView, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            StrikethroughSpan strikethroughSpan = new StrikethroughSpan();
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append(textView.getText());
            spannableStringBuilder.setSpan(strikethroughSpan, length, spannableStringBuilder.length(), 17);
        } else {
            textView.setPaintFlags(textView.getPaintFlags() & (-17));
            for (Object obj : spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), StrikethroughSpan.class)) {
                spannableStringBuilder.removeSpan((StrikethroughSpan) obj);
            }
            spannableStringBuilder.append(textView.getText());
        }
        textView.setText(new SpannedString(spannableStringBuilder));
    }

    public static final void d(TextView textView, TextAttribute textAttribute) {
        Intrinsics.j(textView, "<this>");
        if (textAttribute != null) {
            Boolean bold = textAttribute.getBold();
            if (bold != null) {
                a(textView, bold.booleanValue());
            }
            Boolean italic = textAttribute.getItalic();
            if (italic != null) {
                b(textView, italic.booleanValue());
            }
            Boolean underline = textAttribute.getUnderline();
            if (underline != null) {
                e(textView, underline.booleanValue());
            }
            Boolean strikeThrough = textAttribute.getStrikeThrough();
            if (strikeThrough != null) {
                c(textView, strikeThrough.booleanValue());
            }
        }
    }

    public static final void e(TextView textView, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            UnderlineSpan underlineSpan = new UnderlineSpan();
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append(textView.getText());
            spannableStringBuilder.setSpan(underlineSpan, length, spannableStringBuilder.length(), 17);
        } else {
            textView.setPaintFlags(textView.getPaintFlags() & (-9));
            for (Object obj : spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), UnderlineSpan.class)) {
                spannableStringBuilder.removeSpan((UnderlineSpan) obj);
            }
            spannableStringBuilder.append(textView.getText());
        }
        textView.setText(new SpannedString(spannableStringBuilder));
    }
}
