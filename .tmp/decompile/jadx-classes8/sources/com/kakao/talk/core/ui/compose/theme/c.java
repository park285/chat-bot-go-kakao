package com.kakao.talk.core.ui.compose.theme;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import com.google.accompanist.drawablepainter.DrawablePainter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import v1.K;

/* JADX INFO: compiled from: TalkThemeType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\rJ)\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/kakao/talk/core/ui/compose/theme/c;", "", "Landroid/content/Context;", "context", "", "c", "(Landroid/content/Context;)Z", "localContext", "themeAwareContext", "", "id", "Lv1/I;", "b", "(Landroid/content/Context;Landroid/content/Context;ILandroidx/compose/runtime/l;I)J", "Lz1/b;", "a", "(Landroid/content/Context;Landroid/content/Context;ILandroidx/compose/runtime/l;I)Lz1/b;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface c {

    /* JADX INFO: compiled from: TalkThemeType.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static long a(c cVar, Context context, Context context2, int i, l lVar, int i2) {
            Intrinsics.j(context, "localContext");
            Intrinsics.j(context2, "themeAwareContext");
            lVar.s(-1438780563);
            if (o.L()) {
                o.U(-1438780563, i2, -1, "com.kakao.talk.core.ui.compose.theme.TalkThemeType.colorResource (TalkThemeType.kt:43)");
            }
            long jB = K.b(context2.getResources().getColor(i, context2.getTheme()));
            if (o.L()) {
                o.T();
            }
            lVar.p();
            return jB;
        }

        public static z1.b b(c cVar, Context context, Context context2, int i, l lVar, int i2) {
            Intrinsics.j(context, "localContext");
            Intrinsics.j(context2, "themeAwareContext");
            lVar.s(-643642531);
            if (o.L()) {
                o.U(-643642531, i2, -1, "com.kakao.talk.core.ui.compose.theme.TalkThemeType.painterResource (TalkThemeType.kt:52)");
            }
            Drawable drawableB = v.a.b(context2, i);
            DrawablePainter drawablePainter = drawableB != null ? new DrawablePainter(drawableB) : new EmptyPainter();
            if (o.L()) {
                o.T();
            }
            lVar.p();
            return drawablePainter;
        }
    }

    z1.b a(Context context, Context context2, int i, l lVar, int i2);

    long b(Context context, Context context2, int i, l lVar, int i2);

    boolean c(Context context);
}
