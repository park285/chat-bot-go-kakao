package a1;

import T0.M;
import T0.N;
import V1.V;
import a1.E0;
import a1.c0;
import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.runtime.C0;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.G0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.w;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.kakao.talk.core.ui.compose.theme.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TalkTheme.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\u000e\u001a\u00020\u0003*\u00020\f2\u0006\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\"\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\"\u001c\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013\"\u001c\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013\"\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013\"\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0013\"\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/kakao/talk/core/ui/compose/theme/c;", "themeType", "Lkotlin/Function0;", "", "content", "n", "(Lcom/kakao/talk/core/ui/compose/theme/c;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/l;II)V", "", "isDarkTheme", "Landroid/content/Context;", "w", "(ZLandroidx/compose/runtime/l;I)Landroid/content/Context;", "Landroid/content/res/Configuration;", "isNight", "x", "(Landroid/content/res/Configuration;Z)V", "Landroidx/compose/runtime/C0;", "Llr/a;", "a", "Landroidx/compose/runtime/C0;", "LocalTalkColorPalette", "b", "LocalTalkLightColorPalette", "c", "LocalTalkDarkColorPalette", "d", "LocalTalkThemeType", "e", "LocalTalkIsDark", "f", "LocalThemeAwareContext", "ui_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class m {
    public static final C0<a1.a> a = w.f(new Function0() { // from class: lr.g
        public final Object invoke() {
            return m.h();
        }
    });
    public static final C0<a1.a> b = w.f(new Function0() { // from class: lr.h
        public final Object invoke() {
            return m.k();
        }
    });
    public static final C0<a1.a> c = w.f(new Function0() { // from class: lr.i
        public final Object invoke() {
            return m.i();
        }
    });
    public static final C0<c> d = w.f(new Function0() { // from class: lr.j
        public final Object invoke() {
            return m.l();
        }
    });
    public static final C0<Boolean> e = w.f(new Function0() { // from class: lr.k
        public final Object invoke() {
            return Boolean.valueOf(m.j());
        }
    });
    public static final C0<Context> f = w.f(new Function0() { // from class: lr.l
        public final Object invoke() {
            return m.m();
        }
    });

    /* JADX INFO: compiled from: TalkTheme.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Function2<l, Integer, Unit> {
        public final /* synthetic */ a1.a C;
        public final /* synthetic */ a1.a D;
        public final /* synthetic */ a1.a E;
        public final /* synthetic */ c F;
        public final /* synthetic */ boolean G;
        public final /* synthetic */ Context H;
        public final /* synthetic */ V I;
        public final /* synthetic */ M J;
        public final /* synthetic */ Function2<l, Integer, Unit> K;

        public a(a1.a aVar, a1.a aVar2, a1.a aVar3, c cVar, boolean z, Context context, V v, M m, Function2<? super l, ? super Integer, Unit> function2) {
            this.C = aVar;
            this.D = aVar2;
            this.E = aVar3;
            this.F = cVar;
            this.G = z;
            this.H = context;
            this.I = v;
            this.J = m;
            this.K = function2;
        }

        public final void a(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(1312934248, i, -1, "com.kakao.talk.core.ui.compose.theme.TalkTheme.<anonymous> (TalkTheme.kt:61)");
            }
            w.b(new D0[]{m.a.d(this.C), m.b.d(this.D), m.c.d(this.E), m.d.d(this.F), m.e.d(Boolean.valueOf(this.G)), m.f.d(this.H), c0.a().d(a0.a(lVar, 0)), E0.d().d(this.I), N.b().d(this.J)}, this.K, lVar, D0.i);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    public static final a1.a h() {
        return null;
    }

    public static final a1.a i() {
        return null;
    }

    public static final boolean j() {
        return false;
    }

    public static final a1.a k() {
        return null;
    }

    public static final c l() {
        return null;
    }

    public static final Context m() {
        throw new IllegalStateException("No ThemeAwareContext provided");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void n(com.kakao.talk.core.ui.compose.theme.c r91, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.l, ? super java.lang.Integer, kotlin.Unit> r92, androidx.compose.runtime.l r93, final int r94, final int r95) {
        /*
            Method dump skipped, instruction units count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.m.n(com.kakao.talk.core.ui.compose.theme.c, kotlin.jvm.functions.Function2, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit o(c cVar, Function2 function2, int i, int i2, l lVar, int i3) {
        n(cVar, function2, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }

    public static final Context w(boolean z, l lVar, int i) {
        lVar.s(-765712289);
        if (o.L()) {
            o.U(-765712289, i, -1, "com.kakao.talk.core.ui.compose.theme.rememberThemeAwareContext (TalkTheme.kt:78)");
        }
        Context context = (Context) lVar.F(AndroidCompositionLocals_androidKt.g());
        lVar.s(301276973);
        boolean zR = ((((i & 14) ^ 6) > 4 && lVar.u(z)) || (i & 6) == 4) | lVar.r(context);
        Object objN = lVar.N();
        if (zR || objN == l.a.a()) {
            objN = new o(context, z);
            lVar.H(objN);
        }
        o oVar = (o) objN;
        lVar.p();
        if (o.L()) {
            o.T();
        }
        lVar.p();
        return oVar;
    }

    public static final void x(Configuration configuration, boolean z) {
        configuration.uiMode = (z ? 32 : 16) | (configuration.uiMode & (-49));
    }
}
