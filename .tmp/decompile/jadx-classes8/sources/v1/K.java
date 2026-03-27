package v1;

import a1.a0;
import a1.c;
import android.content.Context;
import androidx.compose.runtime.l;
import com.kakao.talk.core.ui.widget.ColorMode;
import g2.k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TdButton.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\u0082\u0001\u0003\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Lmr/K;", "", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "La1/c;", "e", "(Lcom/kakao/talk/core/ui/widget/ColorMode;Landroidx/compose/runtime/l;I)La1/c;", "Landroid/content/Context;", "context", "Lmr/J;", "c", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;)Lmr/J;", "Lmr/j;", "d", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;)Lmr/j;", "La1/a0;", "b", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;Landroidx/compose/runtime/l;I)La1/a0;", "Lg2/k;", "a", "()Lg2/k;", "textDecoration", "Lmr/s0;", "Lmr/x0;", "Lmr/C0;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface K {

    /* JADX INFO: compiled from: TdButton.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static TdButtonStroke a(K k, Context context, ColorMode colorMode) {
            Intrinsics.j(context, "context");
            Intrinsics.j(colorMode, "colorMode");
            return null;
        }

        public static k b(K k) {
            return null;
        }
    }

    k a();

    a0 b(Context context, ColorMode colorMode, l lVar, int i);

    TdButtonStroke c(Context context, ColorMode colorMode);

    StateColor d(Context context, ColorMode colorMode);

    c e(ColorMode colorMode, l lVar, int i);
}
