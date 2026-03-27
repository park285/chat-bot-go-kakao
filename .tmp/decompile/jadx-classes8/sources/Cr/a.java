package Cr;

import android.text.InputFilter;
import android.text.Spanned;
import java.text.BreakIterator;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: GraphemeLengthFilter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JE\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, d2 = {"LCr/a;", "Landroid/text/InputFilter$LengthFilter;", "", "maxLength", "<init>", "(I)V", "", "source", "start", "end", "Landroid/text/Spanned;", "dest", "dstart", "dend", "filter", "(Ljava/lang/CharSequence;IILandroid/text/Spanned;II)Ljava/lang/CharSequence;", "text", "availableLength", "Lkotlin/Pair;", "a", "(Ljava/lang/CharSequence;I)Lkotlin/Pair;", "I", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a extends InputFilter.LengthFilter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int maxLength;

    public a(int i) {
        super(i);
        this.maxLength = i;
    }

    public final Pair<Integer, Integer> a(CharSequence text, int availableLength) {
        int iCurrent;
        int i = 0;
        if (text != null) {
            BreakIterator characterInstance = BreakIterator.getCharacterInstance();
            characterInstance.setText(text.toString());
            iCurrent = 0;
            while (characterInstance.next() != -1) {
                i++;
                if (i == availableLength) {
                    iCurrent = characterInstance.current();
                }
            }
        } else {
            iCurrent = 0;
        }
        return new Pair<>(Integer.valueOf(i), Integer.valueOf(iCurrent));
    }

    @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
    public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
        int iE = this.maxLength - ((dest != null ? n50.b.e(dest) : 0) - (dend - dstart));
        Pair<Integer, Integer> pairA = a(source, iE);
        int iIntValue = ((Number) pairA.g()).intValue();
        if (iE <= 0) {
            return "";
        }
        if (iE >= iIntValue) {
            return null;
        }
        int iIntValue2 = ((Number) pairA.h()).intValue();
        if (source != null) {
            return source.subSequence(start, iIntValue2);
        }
        return null;
    }
}
