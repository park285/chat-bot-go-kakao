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

/* JADX INFO: compiled from: TdTextButton.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lmr/C0;", "Lmr/K;", "a", "c", "d", "Lmr/C0$a;", "Lmr/C0$c;", "Lmr/C0$d;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface C0 extends K {

    /* JADX INFO: compiled from: TdTextButton.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lmr/C0$a;", "Lmr/C0;", "<init>", "()V", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "La1/c;", "e", "(Lcom/kakao/talk/core/ui/widget/ColorMode;Landroidx/compose/runtime/l;I)La1/c;", "Landroid/content/Context;", "context", "Lmr/j;", "d", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;)Lmr/j;", "La1/a0;", "b", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;Landroidx/compose/runtime/l;I)La1/a0;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements C0 {
        public static final a a = new a();

        @Override // v1.K
        public k a() {
            return b.b(this);
        }

        @Override // v1.K
        public a0 b(Context context, ColorMode colorMode, l lVar, int i) {
            Intrinsics.j(context, "context");
            Intrinsics.j(colorMode, "colorMode");
            lVar.s(1233964300);
            if (o.L()) {
                o.U(1233964300, i, -1, "com.kakao.talk.core.ui.compose.widget.TdTextButtonStyle.Black.getRippleConfiguration (TdTextButton.kt:93)");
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
            return b.a(this, context, colorMode);
        }

        @Override // v1.K
        public StateColor d(Context context, ColorMode colorMode) {
            Intrinsics.j(context, "context");
            Intrinsics.j(colorMode, "colorMode");
            return new StateColor(j.l0, j.d0, null, null, null, null, 60, null);
        }

        @Override // v1.K
        public a1.c e(ColorMode colorMode, l lVar, int i) {
            Intrinsics.j(colorMode, "colorMode");
            lVar.s(478560421);
            if (o.L()) {
                o.U(478560421, i, -1, "com.kakao.talk.core.ui.compose.widget.TdTextButtonStyle.Black.getButtonColors (TdTextButton.kt:82)");
            }
            a1.d dVar = a1.d.a;
            int i2 = j.B2;
            a1.c cVarB = dVar.b(R1.b.a(i2, lVar, 0), 0L, R1.b.a(i2, lVar, 0), 0L, lVar, a1.d.o << 12, 10);
            if (o.L()) {
                o.T();
            }
            lVar.p();
            return cVarB;
        }
    }

    /* JADX INFO: compiled from: TdTextButton.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        public static TdButtonStroke a(C0 c0, Context context, ColorMode colorMode) {
            Intrinsics.j(context, "context");
            Intrinsics.j(colorMode, "colorMode");
            return K.a.a(c0, context, colorMode);
        }

        public static k b(C0 c0) {
            return K.a.b(c0);
        }
    }

    /* JADX INFO: compiled from: TdTextButton.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lmr/C0$c;", "Lmr/C0;", "<init>", "()V", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "La1/c;", "e", "(Lcom/kakao/talk/core/ui/widget/ColorMode;Landroidx/compose/runtime/l;I)La1/c;", "Landroid/content/Context;", "context", "Lmr/j;", "d", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;)Lmr/j;", "La1/a0;", "b", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;Landroidx/compose/runtime/l;I)La1/a0;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements C0 {
        public static final c a = new c();

        @Override // v1.K
        public k a() {
            return b.b(this);
        }

        @Override // v1.K
        public a0 b(Context context, ColorMode colorMode, l lVar, int i) {
            Intrinsics.j(context, "context");
            Intrinsics.j(colorMode, "colorMode");
            lVar.s(-1900787688);
            if (o.L()) {
                o.U(-1900787688, i, -1, "com.kakao.talk.core.ui.compose.widget.TdTextButtonStyle.Gray.getRippleConfiguration (TdTextButton.kt:109)");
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
            return b.a(this, context, colorMode);
        }

        @Override // v1.K
        public StateColor d(Context context, ColorMode colorMode) {
            Intrinsics.j(context, "context");
            Intrinsics.j(colorMode, "colorMode");
            return new StateColor(j.i0, j.d0, null, null, null, null, 60, null);
        }

        @Override // v1.K
        public a1.c e(ColorMode colorMode, l lVar, int i) {
            Intrinsics.j(colorMode, "colorMode");
            lVar.s(291601759);
            if (o.L()) {
                o.U(291601759, i, -1, "com.kakao.talk.core.ui.compose.widget.TdTextButtonStyle.Gray.getButtonColors (TdTextButton.kt:98)");
            }
            a1.d dVar = a1.d.a;
            int i2 = j.B2;
            a1.c cVarB = dVar.b(R1.b.a(i2, lVar, 0), 0L, R1.b.a(i2, lVar, 0), 0L, lVar, a1.d.o << 12, 10);
            if (o.L()) {
                o.T();
            }
            lVar.p();
            return cVarB;
        }
    }

    /* JADX INFO: compiled from: TdTextButton.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lmr/C0$d;", "Lmr/C0;", "<init>", "()V", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "La1/c;", "e", "(Lcom/kakao/talk/core/ui/widget/ColorMode;Landroidx/compose/runtime/l;I)La1/c;", "Landroid/content/Context;", "context", "Lmr/j;", "d", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;)Lmr/j;", "La1/a0;", "b", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;Landroidx/compose/runtime/l;I)La1/a0;", "Lg2/k;", "Lg2/k;", "a", "()Lg2/k;", "textDecoration", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements C0 {
        public static final d a = new d();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final k textDecoration = k.b.d();

        @Override // v1.K
        public k a() {
            return textDecoration;
        }

        @Override // v1.K
        public a0 b(Context context, ColorMode colorMode, l lVar, int i) {
            Intrinsics.j(context, "context");
            Intrinsics.j(colorMode, "colorMode");
            lVar.s(-1886467550);
            if (o.L()) {
                o.U(-1886467550, i, -1, "com.kakao.talk.core.ui.compose.widget.TdTextButtonStyle.GrayUnderline.getRippleConfiguration (TdTextButton.kt:145)");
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
            return b.a(this, context, colorMode);
        }

        @Override // v1.K
        public StateColor d(Context context, ColorMode colorMode) {
            Intrinsics.j(context, "context");
            Intrinsics.j(colorMode, "colorMode");
            return new StateColor(j.i0, j.d0, null, null, null, null, 60, null);
        }

        @Override // v1.K
        public a1.c e(ColorMode colorMode, l lVar, int i) {
            Intrinsics.j(colorMode, "colorMode");
            lVar.s(-1270115141);
            if (o.L()) {
                o.U(-1270115141, i, -1, "com.kakao.talk.core.ui.compose.widget.TdTextButtonStyle.GrayUnderline.getButtonColors (TdTextButton.kt:132)");
            }
            a1.d dVar = a1.d.a;
            int i2 = j.B2;
            a1.c cVarB = dVar.b(R1.b.a(i2, lVar, 0), 0L, R1.b.a(i2, lVar, 0), 0L, lVar, a1.d.o << 12, 10);
            if (o.L()) {
                o.T();
            }
            lVar.p();
            return cVarB;
        }
    }
}
