package com.kakao.talk.core.ui.widget;

import IZ.a2;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import com.kakao.talk.activity.i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ry0.AbstractC3096b;

/* JADX INFO: compiled from: TdComponent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/kakao/talk/core/ui/widget/a;", "", "Lqr/b;", "getColorModeDelegate", "()Lqr/b;", "colorModeDelegate", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: com.kakao.talk.core.ui.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TdComponent.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C0284a {
        public static boolean a(a aVar, Context context, a2 a2Var) {
            Intrinsics.j(context, "context");
            Intrinsics.j(a2Var, "themeManager");
            if (a2Var.X()) {
                while ((context instanceof ContextWrapper) && !(context instanceof i) && !(context instanceof Activity) && !(context instanceof Application)) {
                    context = ((ContextWrapper) context).getBaseContext();
                }
                if ((context instanceof i) && i.a.ALL == ((i) context).t3()) {
                    return true;
                }
            }
            return false;
        }

        public static void b(a aVar, ColorMode colorMode, ColorMode colorMode2, boolean z) {
            Intrinsics.j(colorMode, "themeColorMode");
            Intrinsics.j(colorMode2, "viewColorMode");
            if (colorMode == colorMode2 || colorMode2 != ColorMode.DayNight) {
                colorMode = colorMode2;
            }
            aVar.getColorModeDelegate().updateColorMode(colorMode, z);
        }
    }

    AbstractC3096b getColorModeDelegate();
}
