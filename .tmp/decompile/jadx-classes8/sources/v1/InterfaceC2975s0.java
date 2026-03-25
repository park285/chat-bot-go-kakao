package v1;

import S2.j;
import a1.a0;
import a1.e;
import android.content.Context;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import com.kakao.talk.core.ui.widget.ColorMode;
import g2.k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import v1.K;

/* JADX INFO: renamed from: mr.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TdRoundButton.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lmr/s0;", "Lmr/K;", "d", "b", "c", "Lmr/s0$b;", "Lmr/s0$c;", "Lmr/s0$d;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC2975s0 extends K {

    /* JADX INFO: renamed from: mr.s0$a */
    /* JADX INFO: compiled from: TdRoundButton.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static TdButtonStroke a(InterfaceC2975s0 interfaceC2975s0, Context context, ColorMode colorMode) {
            Intrinsics.j(context, "context");
            Intrinsics.j(colorMode, "colorMode");
            return K.a.a(interfaceC2975s0, context, colorMode);
        }

        public static k b(InterfaceC2975s0 interfaceC2975s0) {
            return K.a.b(interfaceC2975s0);
        }
    }

    /* JADX INFO: renamed from: mr.s0$b */
    /* JADX INFO: compiled from: TdRoundButton.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lmr/s0$b;", "Lmr/s0;", "<init>", "()V", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "La1/c;", "e", "(Lcom/kakao/talk/core/ui/widget/ColorMode;Landroidx/compose/runtime/l;I)La1/c;", "Landroid/content/Context;", "context", "Lmr/j;", "d", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;)Lmr/j;", "La1/a0;", "b", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;Landroidx/compose/runtime/l;I)La1/a0;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements InterfaceC2975s0 {
        public static final b a = new b();

        @Override // v1.K
        public k a() {
            return a.b(this);
        }

        @Override // v1.K
        public a0 b(Context context, ColorMode colorMode, l lVar, int i) {
            Intrinsics.j(context, "context");
            Intrinsics.j(colorMode, "colorMode");
            lVar.s(-1790514104);
            if (o.L()) {
                o.U(-1790514104, i, -1, "com.kakao.talk.core.ui.compose.widget.TdRoundButtonStyle.Gray.getRippleConfiguration (TdRoundButton.kt:121)");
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
            lVar.s(561769423);
            if (o.L()) {
                o.U(561769423, i, -1, "com.kakao.talk.core.ui.compose.widget.TdRoundButtonStyle.Gray.getButtonColors (TdRoundButton.kt:104)");
            }
            a1.d dVar = a1.d.a;
            e eVar = e.a;
            int i2 = (i & 14) | 48;
            a1.c cVarB = dVar.b(eVar.d(colorMode, lVar, i2).i(), eVar.d(colorMode, lVar, i2).y(), eVar.d(colorMode, lVar, i2).c(), eVar.d(colorMode, lVar, i2).q(), lVar, a1.d.o << 12, 0);
            if (o.L()) {
                o.T();
            }
            lVar.p();
            return cVarB;
        }
    }

    /* JADX INFO: renamed from: mr.s0$c */
    /* JADX INFO: compiled from: TdRoundButton.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lmr/s0$c;", "Lmr/s0;", "<init>", "()V", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "La1/c;", "e", "(Lcom/kakao/talk/core/ui/widget/ColorMode;Landroidx/compose/runtime/l;I)La1/c;", "Landroid/content/Context;", "context", "Lmr/J;", "c", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;)Lmr/J;", "Lmr/j;", "d", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;)Lmr/j;", "La1/a0;", "b", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;Landroidx/compose/runtime/l;I)La1/a0;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements InterfaceC2975s0 {
        public static final c a = new c();

        @Override // v1.K
        public k a() {
            return a.b(this);
        }

        @Override // v1.K
        public a0 b(Context context, ColorMode colorMode, l lVar, int i) {
            Intrinsics.j(context, "context");
            Intrinsics.j(colorMode, "colorMode");
            lVar.s(-625105868);
            if (o.L()) {
                o.U(-625105868, i, -1, "com.kakao.talk.core.ui.compose.widget.TdRoundButtonStyle.GrayLine.getRippleConfiguration (TdRoundButton.kt:149)");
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
            return new TdButtonStroke(new StateColor(S2.b.c(context, j.a0, colorMode), S2.b.c(context, j.Y, colorMode), null, null, null, null, 60, null), 0.0f, 2, null);
        }

        @Override // v1.K
        public StateColor d(Context context, ColorMode colorMode) {
            Intrinsics.j(context, "context");
            Intrinsics.j(colorMode, "colorMode");
            return new StateColor(S2.b.c(context, j.l0, colorMode), S2.b.c(context, j.c0, colorMode), null, null, null, null, 60, null);
        }

        @Override // v1.K
        public a1.c e(ColorMode colorMode, l lVar, int i) {
            Intrinsics.j(colorMode, "colorMode");
            lVar.s(1036617787);
            if (o.L()) {
                o.U(1036617787, i, -1, "com.kakao.talk.core.ui.compose.widget.TdRoundButtonStyle.GrayLine.getButtonColors (TdRoundButton.kt:127)");
            }
            a1.d dVar = a1.d.a;
            e eVar = e.a;
            int i2 = (i & 14) | 48;
            a1.c cVarJ = dVar.j(0L, eVar.d(colorMode, lVar, i2).y(), 0L, eVar.d(colorMode, lVar, i2).p(), lVar, a1.d.o << 12, 5);
            if (o.L()) {
                o.T();
            }
            lVar.p();
            return cVarJ;
        }
    }

    /* JADX INFO: renamed from: mr.s0$d */
    /* JADX INFO: compiled from: TdRoundButton.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lmr/s0$d;", "Lmr/s0;", "<init>", "()V", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "La1/c;", "e", "(Lcom/kakao/talk/core/ui/widget/ColorMode;Landroidx/compose/runtime/l;I)La1/c;", "Landroid/content/Context;", "context", "La1/a0;", "b", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;Landroidx/compose/runtime/l;I)La1/a0;", "Lmr/j;", "d", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;)Lmr/j;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements InterfaceC2975s0 {
        public static final d a = new d();

        @Override // v1.K
        public k a() {
            return a.b(this);
        }

        @Override // v1.K
        public a0 b(Context context, ColorMode colorMode, l lVar, int i) {
            Intrinsics.j(context, "context");
            Intrinsics.j(colorMode, "colorMode");
            lVar.s(1708237143);
            if (o.L()) {
                o.U(1708237143, i, -1, "com.kakao.talk.core.ui.compose.widget.TdRoundButtonStyle.Yellow.getRippleConfiguration (TdRoundButton.kt:96)");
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
            lVar.s(-1195058402);
            if (o.L()) {
                o.U(-1195058402, i, -1, "com.kakao.talk.core.ui.compose.widget.TdRoundButtonStyle.Yellow.getButtonColors (TdRoundButton.kt:85)");
            }
            a1.d dVar = a1.d.a;
            e eVar = e.a;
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
