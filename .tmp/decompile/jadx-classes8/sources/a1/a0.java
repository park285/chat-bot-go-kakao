package a1;

import R1.b;
import S2.j;
import Z0.e;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import v1.I;

/* JADX INFO: renamed from: lr.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: TalkRippleConfiguration.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"La1/a0;", "a", "(Landroidx/compose/runtime/l;I)La1/a0;", "ui_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a0 {
    public static final a1.a0 a(l lVar, int i) {
        lVar.s(-1101202647);
        if (o.L()) {
            o.U(-1101202647, i, -1, "com.kakao.talk.core.ui.compose.theme.provideTalkRippleConfiguration (TalkRippleConfiguration.kt:15)");
        }
        long jA = b.a(j.p2, lVar, 0);
        float fR = I.r(jA);
        lVar.s(1818402348);
        boolean zV = lVar.v(fR);
        Object objN = lVar.N();
        if (zV || objN == l.a.a()) {
            objN = new e(fR, fR, fR, fR);
            lVar.H(objN);
        }
        lVar.p();
        a1.a0 a0Var = new a1.a0(jA, (e) objN, (DefaultConstructorMarker) null);
        if (o.L()) {
            o.T();
        }
        lVar.p();
        return a0Var;
    }
}
