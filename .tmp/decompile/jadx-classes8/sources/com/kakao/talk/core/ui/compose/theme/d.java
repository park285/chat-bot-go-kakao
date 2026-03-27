package com.kakao.talk.core.ui.compose.theme;

import IZ.a2;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import com.google.accompanist.drawablepainter.DrawablePainter;
import com.kakao.talk.activity.i;
import com.kakao.talk.core.ui.compose.theme.d;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import v1.K;
import z0.r;

/* JADX INFO: compiled from: TalkThemeType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\"\u001b\u0010\u0007\u001a\u00020\u00008@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/kakao/talk/core/ui/compose/theme/c;", "d", "(Landroidx/compose/runtime/l;I)Lcom/kakao/talk/core/ui/compose/theme/c;", "a", "Lkotlin/Lazy;", "c", "()Lcom/kakao/talk/core/ui/compose/theme/c;", "CustomTheme", "ui_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class d {
    public static final Lazy a = LazyKt__LazyJVMKt.b(new Function0() { // from class: lr.n
        public final Object invoke() {
            return d.b();
        }
    });

    /* JADX INFO: compiled from: TalkThemeType.kt */
    @Metadata(d1 = {"\u0000=\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\rJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0014\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u0019\u001a\u00020\u00182\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"com/kakao/talk/core/ui/compose/theme/d$a", "Lcom/kakao/talk/core/ui/compose/theme/c;", "Landroid/content/Context;", "context", "", "c", "(Landroid/content/Context;)Z", "localContext", "themeAwareContext", "", "id", "Lv1/I;", "b", "(Landroid/content/Context;Landroid/content/Context;ILandroidx/compose/runtime/l;I)J", "Lz1/b;", "a", "(Landroid/content/Context;Landroid/content/Context;ILandroidx/compose/runtime/l;I)Lz1/b;", "Landroid/graphics/drawable/Drawable;", "drawable", "copy", "e", "(Landroid/graphics/drawable/Drawable;Z)Ljava/lang/Integer;", "width", "height", "Landroid/graphics/Bitmap;", "d", "(Landroid/graphics/drawable/Drawable;IIZ)Landroid/graphics/Bitmap;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements c {
        public static /* synthetic */ Integer f(a aVar, Drawable drawable, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            return aVar.e(drawable, z);
        }

        @Override // com.kakao.talk.core.ui.compose.theme.c
        public z1.b a(Context context, Context context2, int i, l lVar, int i2) {
            Intrinsics.j(context, "localContext");
            Intrinsics.j(context2, "themeAwareContext");
            lVar.s(1908531254);
            if (o.L()) {
                o.U(1908531254, i2, -1, "com.kakao.talk.core.ui.compose.theme.CustomTheme$delegate.<anonymous>.<no name provided>.painterResource (TalkThemeType.kt:139)");
            }
            Drawable drawableK = a2.m.c().K(context, i);
            DrawablePainter drawablePainter = drawableK != null ? new DrawablePainter(drawableK) : new EmptyPainter();
            if (o.L()) {
                o.T();
            }
            lVar.p();
            return drawablePainter;
        }

        @Override // com.kakao.talk.core.ui.compose.theme.c
        public long b(Context context, Context context2, int i, l lVar, int i2) {
            Intrinsics.j(context, "localContext");
            Intrinsics.j(context2, "themeAwareContext");
            lVar.s(-981251546);
            if (o.L()) {
                o.U(-981251546, i2, -1, "com.kakao.talk.core.ui.compose.theme.CustomTheme$delegate.<anonymous>.<no name provided>.colorResource (TalkThemeType.kt:132)");
            }
            long jB = K.b(a2.B(a2.m.c(), context, i, 0, (i.a) null, 12, (Object) null));
            if (o.L()) {
                o.T();
            }
            lVar.p();
            return jB;
        }

        @Override // com.kakao.talk.core.ui.compose.theme.c
        public boolean c(Context context) {
            Integer numF;
            Intrinsics.j(context, "context");
            a2.a aVar = a2.m;
            a2 a2VarC = aVar.c();
            int i = m00.b.d;
            if (a2VarC.Q(context, i)) {
                numF = Integer.valueOf(a2.B(aVar.c(), context, i, 0, (i.a) null, 12, (Object) null));
            } else {
                Drawable drawableJ = a2.J(aVar.c(), context, m00.c.r, 0, (i.a) null, false, 28, (Object) null);
                numF = drawableJ != null ? f(this, drawableJ, false, 2, null) : null;
            }
            return numF != null && c50.b.d(numF.intValue(), (c50.c) null, 1, (Object) null) <= 0.55d;
        }

        public final Bitmap d(Drawable drawable, int width, int height, boolean copy) {
            if (drawable instanceof BitmapDrawable) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                if (copy) {
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap.copy(Bitmap.Config.ARGB_8888, true), width, height, true);
                    Intrinsics.g(bitmapCreateScaledBitmap);
                    return bitmapCreateScaledBitmap;
                }
                Bitmap bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmap, width, height, true);
                Intrinsics.g(bitmapCreateScaledBitmap2);
                return bitmapCreateScaledBitmap2;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_4444);
            Intrinsics.i(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Drawable.ConstantState constantState = drawable != null ? drawable.getConstantState() : null;
            if (constantState != null) {
                Drawable drawableNewDrawable = constantState.newDrawable();
                Intrinsics.i(drawableNewDrawable, "newDrawable(...)");
                drawableNewDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                drawableNewDrawable.draw(canvas);
                return bitmapCreateBitmap;
            }
            if (drawable != null) {
                drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            }
            if (drawable != null) {
                drawable.draw(canvas);
            }
            return bitmapCreateBitmap;
        }

        public final Integer e(Drawable drawable, boolean copy) {
            if (drawable != null) {
                try {
                    if (drawable instanceof StateListDrawable) {
                        drawable = ((StateListDrawable) drawable).getCurrent();
                    }
                } catch (Throwable unused) {
                    return null;
                }
            }
            Integer numValueOf = (drawable == null || !(drawable instanceof ColorDrawable)) ? null : Integer.valueOf(((ColorDrawable) drawable).getColor());
            return numValueOf == null ? Integer.valueOf(c50.a.a(d(drawable, 1, 1, copy))) : numValueOf;
        }
    }

    public static final a b() {
        return new a();
    }

    public static final c c() {
        return (c) a.getValue();
    }

    public static final c d(l lVar, int i) {
        c cVarC;
        if (o.L()) {
            o.U(-1195424220, i, -1, "com.kakao.talk.core.ui.compose.theme.getThemeForAllTheme (TalkThemeType.kt:68)");
        }
        if (a2.m.c().X()) {
            cVarC = c();
        } else {
            lVar.s(981260029);
            boolean zA = r.a(lVar, 0);
            lVar.p();
            cVarC = zA ? com.kakao.talk.core.ui.compose.theme.a.a : b.a;
        }
        if (o.L()) {
            o.T();
        }
        return cVarC;
    }
}
