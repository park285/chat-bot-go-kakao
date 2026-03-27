package v1;

import S2.j;
import a1.a0;
import android.content.Context;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import com.kakao.talk.core.ui.widget.ColorMode;
import g2.k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import v1.K;

/* JADX INFO: compiled from: TdSquareButton.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\f"}, d2 = {"Lmr/x0;", "Lmr/K;", "f", "b", "c", "d", "e", "Lmr/x0$b;", "Lmr/x0$c;", "Lmr/x0$d;", "Lmr/x0$e;", "Lmr/x0$f;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface x0 extends K {

    /* JADX INFO: compiled from: TdSquareButton.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static TdButtonStroke a(x0 x0Var, Context context, ColorMode colorMode) {
            Intrinsics.j(context, "context");
            Intrinsics.j(colorMode, "colorMode");
            return K.a.a(x0Var, context, colorMode);
        }

        public static k b(x0 x0Var) {
            return K.a.b(x0Var);
        }
    }

    /* JADX INFO: compiled from: TdSquareButton.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lmr/x0$b;", "Lmr/x0;", "<init>", "()V", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "La1/c;", "e", "(Lcom/kakao/talk/core/ui/widget/ColorMode;Landroidx/compose/runtime/l;I)La1/c;", "Landroid/content/Context;", "context", "Lmr/j;", "d", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;)Lmr/j;", "La1/a0;", "b", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;Landroidx/compose/runtime/l;I)La1/a0;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements x0 {
        public static final b a = new b();

        @Override // v1.K
        public k a() {
            return a.b(this);
        }

        @Override // v1.K
        public a0 b(Context context, ColorMode colorMode, l lVar, int i) {
            Intrinsics.j(context, "context");
            Intrinsics.j(colorMode, "colorMode");
            lVar.s(830289880);
            if (o.L()) {
                o.U(830289880, i, -1, "com.kakao.talk.core.ui.compose.widget.TdSquareButtonStyle.Gray.getRippleConfiguration (TdSquareButton.kt:119)");
            }
            a0 a0VarQ = H.q(S2.b.c(context, j.G0, colorMode), lVar, 0, 0);
            if (o.L()) {
                o.T();
            }
            lVar.p();
            return a0VarQ;
        }

        @Override // v1.K
        public TdButtonStroke c(Context context, ColorMode colorMode) {
            return a.a(this, context, colorMode);
        }

        @Override // v1.K
        public StateColor d(Context context, ColorMode colorMode) {
            Intrinsics.j(context, "context");
            Intrinsics.j(colorMode, "colorMode");
            return new StateColor(S2.b.c(context, j.l0, colorMode), S2.b.c(context, j.d0, colorMode), null, null, null, null, 60, null);
        }

        @Override // v1.K
        public a1.c e(ColorMode colorMode, l lVar, int i) {
            Intrinsics.j(colorMode, "colorMode");
            lVar.s(-2073005665);
            if (o.L()) {
                o.U(-2073005665, i, -1, "com.kakao.talk.core.ui.compose.widget.TdSquareButtonStyle.Gray.getButtonColors (TdSquareButton.kt:103)");
            }
            a1.d dVar = a1.d.a;
            a1.e eVar = a1.e.a;
            int i2 = (i & 14) | 48;
            a1.c cVarB = dVar.b(eVar.d(colorMode, lVar, i2).i(), eVar.d(colorMode, lVar, i2).y(), eVar.d(colorMode, lVar, i2).c(), eVar.d(colorMode, lVar, i2).q(), lVar, a1.d.o << 12, 0);
            if (o.L()) {
                o.T();
            }
            lVar.p();
            return cVarB;
        }
    }

    /* JADX INFO: compiled from: TdSquareButton.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lmr/x0$c;", "Lmr/x0;", "<init>", "()V", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "La1/c;", "e", "(Lcom/kakao/talk/core/ui/widget/ColorMode;Landroidx/compose/runtime/l;I)La1/c;", "Landroid/content/Context;", "context", "Lmr/J;", "c", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;)Lmr/J;", "Lmr/j;", "d", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;)Lmr/j;", "La1/a0;", "b", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;Landroidx/compose/runtime/l;I)La1/a0;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements x0 {
        public static final c a = new c();

        @Override // v1.K
        public k a() {
            return a.b(this);
        }

        @Override // v1.K
        public a0 b(Context context, ColorMode colorMode, l lVar, int i) {
            Intrinsics.j(context, "context");
            Intrinsics.j(colorMode, "colorMode");
            lVar.s(1741367207);
            if (o.L()) {
                o.U(1741367207, i, -1, "com.kakao.talk.core.ui.compose.widget.TdSquareButtonStyle.Line.getRippleConfiguration (TdSquareButton.kt:146)");
            }
            a0 a0VarQ = H.q(0, lVar, 0, 1);
            if (o.L()) {
                o.T();
            }
            lVar.p();
            return a0VarQ;
        }

        @Override // v1.K
        public TdButtonStroke c(Context context, ColorMode colorMode) {
            Intrinsics.j(context, "context");
            Intrinsics.j(colorMode, "colorMode");
            return new TdButtonStroke(new StateColor(S2.b.c(context, j.Z, colorMode), S2.b.c(context, j.Y, colorMode), null, null, null, null, 60, null), 0.0f, 2, null);
        }

        @Override // v1.K
        public StateColor d(Context context, ColorMode colorMode) {
            Intrinsics.j(context, "context");
            Intrinsics.j(colorMode, "colorMode");
            return new StateColor(S2.b.c(context, j.l0, colorMode), S2.b.c(context, j.d0, colorMode), null, null, null, null, 60, null);
        }

        @Override // v1.K
        public a1.c e(ColorMode colorMode, l lVar, int i) {
            Intrinsics.j(colorMode, "colorMode");
            lVar.s(-1161928338);
            if (o.L()) {
                o.U(-1161928338, i, -1, "com.kakao.talk.core.ui.compose.widget.TdSquareButtonStyle.Line.getButtonColors (TdSquareButton.kt:124)");
            }
            a1.d dVar = a1.d.a;
            a1.e eVar = a1.e.a;
            int i2 = (i & 14) | 48;
            a1.c cVarJ = dVar.j(0L, eVar.d(colorMode, lVar, i2).y(), 0L, eVar.d(colorMode, lVar, i2).p(), lVar, a1.d.o << 12, 5);
            if (o.L()) {
                o.T();
            }
            lVar.p();
            return cVarJ;
        }
    }

    /* JADX INFO: compiled from: TdSquareButton.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lmr/x0$d;", "Lmr/x0;", "<init>", "()V", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "La1/c;", "e", "(Lcom/kakao/talk/core/ui/widget/ColorMode;Landroidx/compose/runtime/l;I)La1/c;", "Landroid/content/Context;", "context", "Lmr/j;", "d", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;)Lmr/j;", "La1/a0;", "b", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;Landroidx/compose/runtime/l;I)La1/a0;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements x0 {
        public static final d a = new d();

        @Override // v1.K
        public k a() {
            return a.b(this);
        }

        @Override // v1.K
        public a0 b(Context context, ColorMode colorMode, l lVar, int i) {
            Intrinsics.j(context, "context");
            Intrinsics.j(colorMode, "colorMode");
            lVar.s(-1805434630);
            if (o.L()) {
                o.U(-1805434630, i, -1, "com.kakao.talk.core.ui.compose.widget.TdSquareButtonStyle.Red.getRippleConfiguration (TdSquareButton.kt:167)");
            }
            a0 a0VarQ = H.q(S2.b.c(context, j.G0, colorMode), lVar, 0, 0);
            if (o.L()) {
                o.T();
            }
            lVar.p();
            return a0VarQ;
        }

        @Override // v1.K
        public TdButtonStroke c(Context context, ColorMode colorMode) {
            return a.a(this, context, colorMode);
        }

        @Override // v1.K
        public StateColor d(Context context, ColorMode colorMode) {
            Intrinsics.j(context, "context");
            Intrinsics.j(colorMode, "colorMode");
            return new StateColor(j.h1, S2.b.c(context, j.d0, colorMode), null, null, null, null, 60, null);
        }

        @Override // v1.K
        public a1.c e(ColorMode colorMode, l lVar, int i) {
            Intrinsics.j(colorMode, "colorMode");
            lVar.s(-1899089325);
            if (o.L()) {
                o.U(-1899089325, i, -1, "com.kakao.talk.core.ui.compose.widget.TdSquareButtonStyle.Red.getButtonColors (TdSquareButton.kt:151)");
            }
            a1.d dVar = a1.d.a;
            a1.e eVar = a1.e.a;
            ColorMode colorMode2 = ColorMode.DayOnly;
            int i2 = (i & 14) | 48;
            a1.c cVarB = dVar.b(eVar.d(colorMode2, lVar, 54).B(), eVar.d(colorMode2, lVar, 54).C(), eVar.d(colorMode, lVar, i2).c(), eVar.d(colorMode, lVar, i2).q(), lVar, a1.d.o << 12, 0);
            if (o.L()) {
                o.T();
            }
            lVar.p();
            return cVarB;
        }
    }

    /* JADX INFO: compiled from: TdSquareButton.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lmr/x0$e;", "Lmr/x0;", "<init>", "()V", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "La1/c;", "e", "(Lcom/kakao/talk/core/ui/widget/ColorMode;Landroidx/compose/runtime/l;I)La1/c;", "Landroid/content/Context;", "context", "Lmr/J;", "c", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;)Lmr/J;", "Lmr/j;", "d", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;)Lmr/j;", "La1/a0;", "b", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;Landroidx/compose/runtime/l;I)La1/a0;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e implements x0 {
        public static final e a = new e();

        @Override // v1.K
        public k a() {
            return a.b(this);
        }

        @Override // v1.K
        public a0 b(Context context, ColorMode colorMode, l lVar, int i) {
            Intrinsics.j(context, "context");
            Intrinsics.j(colorMode, "colorMode");
            lVar.s(215672605);
            if (o.L()) {
                o.U(215672605, i, -1, "com.kakao.talk.core.ui.compose.widget.TdSquareButtonStyle.SolidWhite.getRippleConfiguration (TdSquareButton.kt:244)");
            }
            a0 a0VarQ = H.q(0, lVar, 0, 1);
            if (o.L()) {
                o.T();
            }
            lVar.p();
            return a0VarQ;
        }

        @Override // v1.K
        public TdButtonStroke c(Context context, ColorMode colorMode) {
            Intrinsics.j(context, "context");
            Intrinsics.j(colorMode, "colorMode");
            return new TdButtonStroke(new StateColor(S2.b.c(context, j.Y, colorMode), S2.b.c(context, j.V, colorMode), null, null, null, null, 60, null), 0.0f, 2, null);
        }

        @Override // v1.K
        public StateColor d(Context context, ColorMode colorMode) {
            Intrinsics.j(context, "context");
            Intrinsics.j(colorMode, "colorMode");
            return new StateColor(S2.b.c(context, j.l0, colorMode), S2.b.c(context, j.d0, colorMode), null, null, null, null, 60, null);
        }

        @Override // v1.K
        public a1.c e(ColorMode colorMode, l lVar, int i) {
            Intrinsics.j(colorMode, "colorMode");
            lVar.s(2142728100);
            if (o.L()) {
                o.U(2142728100, i, -1, "com.kakao.talk.core.ui.compose.widget.TdSquareButtonStyle.SolidWhite.getButtonColors (TdSquareButton.kt:220)");
            }
            a1.d dVar = a1.d.a;
            a1.e eVar = a1.e.a;
            int i2 = (i & 14) | 48;
            a1.c cVarB = dVar.b(eVar.d(colorMode, lVar, i2).E(), eVar.d(colorMode, lVar, i2).y(), eVar.d(colorMode, lVar, i2).E(), eVar.d(colorMode, lVar, i2).p(), lVar, a1.d.o << 12, 0);
            if (o.L()) {
                o.T();
            }
            lVar.p();
            return cVarB;
        }
    }

    /* JADX INFO: compiled from: TdSquareButton.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lmr/x0$f;", "Lmr/x0;", "<init>", "()V", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "La1/c;", "e", "(Lcom/kakao/talk/core/ui/widget/ColorMode;Landroidx/compose/runtime/l;I)La1/c;", "Landroid/content/Context;", "context", "Lmr/j;", "d", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;)Lmr/j;", "La1/a0;", "b", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;Landroidx/compose/runtime/l;I)La1/a0;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f implements x0 {
        public static final f a = new f();

        @Override // v1.K
        public k a() {
            return a.b(this);
        }

        @Override // v1.K
        public a0 b(Context context, ColorMode colorMode, l lVar, int i) {
            Intrinsics.j(context, "context");
            Intrinsics.j(colorMode, "colorMode");
            lVar.s(170845479);
            if (o.L()) {
                o.U(170845479, i, -1, "com.kakao.talk.core.ui.compose.widget.TdSquareButtonStyle.Yellow.getRippleConfiguration (TdSquareButton.kt:98)");
            }
            a0 a0VarQ = H.q(S2.b.c(context, j.G0, colorMode), lVar, 0, 0);
            if (o.L()) {
                o.T();
            }
            lVar.p();
            return a0VarQ;
        }

        @Override // v1.K
        public TdButtonStroke c(Context context, ColorMode colorMode) {
            return a.a(this, context, colorMode);
        }

        @Override // v1.K
        public StateColor d(Context context, ColorMode colorMode) {
            Intrinsics.j(context, "context");
            Intrinsics.j(colorMode, "colorMode");
            return new StateColor(j.Y0, j.Q0, null, null, null, null, 60, null);
        }

        @Override // v1.K
        public a1.c e(ColorMode colorMode, l lVar, int i) {
            Intrinsics.j(colorMode, "colorMode");
            lVar.s(1832569134);
            if (o.L()) {
                o.U(1832569134, i, -1, "com.kakao.talk.core.ui.compose.widget.TdSquareButtonStyle.Yellow.getButtonColors (TdSquareButton.kt:85)");
            }
            a1.d dVar = a1.d.a;
            a1.e eVar = a1.e.a;
            ColorMode colorMode2 = ColorMode.DayOnly;
            int i2 = (i & 14) | 48;
            a1.c cVarB = dVar.b(eVar.d(colorMode2, lVar, 54).G(), eVar.d(colorMode2, lVar, 54).y(), eVar.d(colorMode, lVar, i2).c(), eVar.d(colorMode, lVar, i2).q(), lVar, a1.d.o << 12, 0);
            if (o.L()) {
                o.T();
            }
            lVar.p();
            return cVarB;
        }
    }
}
