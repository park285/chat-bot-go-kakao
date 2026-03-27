package v1;

import R1.f;
import S2.k;
import V1.V;
import a1.E0;
import a1.e;
import a2.E;
import a2.p;
import a2.z;
import android.content.Context;
import androidx.compose.foundation.layout.y0;
import androidx.compose.runtime.G0;
import androidx.compose.runtime.S0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.ui.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.kakao.talk.core.ui.widget.ColorMode;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import g2.j;
import iq.EnumC2825b;
import j2.w;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import v1.InterfaceC2983w0;
import v1.J;
import z0.H;

/* JADX INFO: renamed from: mr.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TdEmptyView.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\u001a·\u0001\u0010\u0016\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u00102\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a!\u0010\u0018\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a+\u0010\u001b\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a+\u0010\u001d\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u001d\u0010\u001c\u001a+\u0010\u001e\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u001e\u0010\u001c\u001aY\u0010\u001f\u001a\u00020\r2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u001f\u0010 \u001aA\u0010$\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010\u00062\u0006\u0010\"\u001a\u00020\u00102\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0003¢\u0006\u0004\b$\u0010%\u001aA\u0010&\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010\u00062\u0006\u0010\"\u001a\u00020\u00102\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0003¢\u0006\u0004\b&\u0010%\u001a9\u0010(\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0003¢\u0006\u0004\b(\u0010)¨\u0006*"}, d2 = {"Landroidx/compose/ui/d;", "modifier", "Lcom/kakao/talk/core/ui/widget/emptyview/TdEmptyView$a;", "emptyImageType", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "", "title", "description", "importantDescription", "", "enableRefreshButton", "Lkotlin/Function0;", "", "onClickRefreshButton", "firstButtonText", "Lmr/x0;", "firstButtonStyle", "onClickFirstButton", "secondButtonText", "secondButtonStyle", "onClickSecondButton", "I", "(Landroidx/compose/ui/d;Lcom/kakao/talk/core/ui/widget/emptyview/TdEmptyView$a;Lcom/kakao/talk/core/ui/widget/ColorMode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Lmr/x0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lmr/x0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;III)V", "w", "(Landroidx/compose/ui/d;Lcom/kakao/talk/core/ui/widget/emptyview/TdEmptyView$a;Landroidx/compose/runtime/l;II)V", "text", "G", "(Landroidx/compose/ui/d;Ljava/lang/String;Lcom/kakao/talk/core/ui/widget/ColorMode;Landroidx/compose/runtime/l;II)V", "s", "z", "p", "(Lcom/kakao/talk/core/ui/widget/ColorMode;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lmr/x0;Lmr/x0;Landroidx/compose/runtime/l;II)V", "buttonText", "buttonStyle", "onClick", "u", "(Lcom/kakao/talk/core/ui/widget/ColorMode;Landroidx/compose/ui/d;Ljava/lang/String;Lmr/x0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;II)V", "E", "isEnable", "B", "(Landroidx/compose/ui/d;ZLcom/kakao/talk/core/ui/widget/ColorMode;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;II)V", "ui_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2942b0 {

    /* JADX INFO: renamed from: mr.b0$a */
    /* JADX INFO: compiled from: TdEmptyView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Function2<l, Integer, Unit> {
        public final /* synthetic */ d C;
        public final /* synthetic */ ColorMode D;
        public final /* synthetic */ String E;
        public final /* synthetic */ x0 F;
        public final /* synthetic */ Function0<Unit> G;

        public a(d dVar, ColorMode colorMode, String str, x0 x0Var, Function0<Unit> function0) {
            this.C = dVar;
            this.D = colorMode;
            this.E = str;
            this.F = x0Var;
            this.G = function0;
        }

        public final void a(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(895355118, i, -1, "com.kakao.talk.core.ui.compose.widget.TdEmptyFirstButton.<anonymous>.<anonymous> (TdEmptyView.kt:255)");
            }
            d dVarH = y0.h(y0.b(this.C, f.b(k.k, lVar, 0), 0.0f, 2, (Object) null), 0.0f, 1, (Object) null);
            C2981v0.b(this.D, this.E, InterfaceC2983w0.b.a, this.F, dVarH, false, null, false, this.G, lVar, 384, 224);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: mr.b0$b */
    /* JADX INFO: compiled from: TdEmptyView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Function2<l, Integer, Unit> {
        public final /* synthetic */ d C;
        public final /* synthetic */ ColorMode D;
        public final /* synthetic */ String E;
        public final /* synthetic */ x0 F;
        public final /* synthetic */ Function0<Unit> G;

        public b(d dVar, ColorMode colorMode, String str, x0 x0Var, Function0<Unit> function0) {
            this.C = dVar;
            this.D = colorMode;
            this.E = str;
            this.F = x0Var;
            this.G = function0;
        }

        public final void a(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(-1903214872, i, -1, "com.kakao.talk.core.ui.compose.widget.TdEmptySecondButton.<anonymous>.<anonymous> (TdEmptyView.kt:281)");
            }
            d dVarH = y0.h(this.C, 0.0f, 1, (Object) null);
            C2981v0.b(this.D, this.E, InterfaceC2983w0.b.a, this.F, dVarH, false, null, false, this.G, lVar, 384, 224);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: mr.b0$c */
    /* JADX INFO: compiled from: TdEmptyView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ColorMode.values().length];
            try {
                iArr[ColorMode.DayNight.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ColorMode.DayOnly.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ColorMode.NightOnly.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit A(d dVar, String str, ColorMode colorMode, int i, int i2, l lVar, int i3) throws NoWhenBranchMatchedException {
        z(dVar, str, colorMode, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void B(androidx.compose.ui.d r25, final boolean r26, final com.kakao.talk.core.ui.widget.ColorMode r27, kotlin.jvm.functions.Function0<kotlin.Unit> r28, androidx.compose.runtime.l r29, final int r30, final int r31) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 577
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v1.C2942b0.B(androidx.compose.ui.d, boolean, com.kakao.talk.core.ui.widget.ColorMode, kotlin.jvm.functions.Function0, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit C() {
        return Unit.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit D(d dVar, boolean z, ColorMode colorMode, Function0 function0, int i, int i2, l lVar, int i3) throws NoWhenBranchMatchedException {
        B(dVar, z, colorMode, function0, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void E(final com.kakao.talk.core.ui.widget.ColorMode r12, androidx.compose.ui.d r13, final java.lang.String r14, final v1.x0 r15, final kotlin.jvm.functions.Function0<kotlin.Unit> r16, androidx.compose.runtime.l r17, final int r18, final int r19) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v1.C2942b0.E(com.kakao.talk.core.ui.widget.ColorMode, androidx.compose.ui.d, java.lang.String, mr.x0, kotlin.jvm.functions.Function0, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit F(ColorMode colorMode, d dVar, String str, x0 x0Var, Function0 function0, int i, int i2, l lVar, int i3) {
        E(colorMode, dVar, str, x0Var, function0, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }

    public static final void G(d dVar, final String str, final ColorMode colorMode, l lVar, final int i, final int i2) {
        d dVar2;
        int i3;
        l lVar2;
        final d dVar3;
        l lVarA = lVar.A(-890107704);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            dVar2 = dVar;
        } else if ((i & 6) == 0) {
            dVar2 = dVar;
            i3 = (lVarA.r(dVar2) ? 4 : 2) | i;
        } else {
            dVar2 = dVar;
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= lVarA.r(str) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= lVarA.r(colorMode) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        }
        if ((i3 & 147) == 146 && lVarA.c()) {
            lVarA.m();
            lVar2 = lVarA;
            dVar3 = dVar2;
        } else {
            d dVar4 = i4 != 0 ? d.z0 : dVar2;
            if (o.L()) {
                o.U(-890107704, i3, -1, "com.kakao.talk.core.ui.compose.widget.TdEmptyTitle (TdEmptyView.kt:141)");
            }
            if (str == null) {
                lVar2 = lVarA;
                dVar3 = dVar4;
            } else {
                lVar2 = lVarA;
                dVar3 = dVar4;
                E0.b(str, dVar3, e.a.d(colorMode, lVarA, ((i3 >> 6) & 14) | 48).y(), w.h(16), (z) null, E.D.g(), (p) null, 0L, (g2.k) null, j.h(j.b.a()), 0L, 0, false, 0, 0, (Function1) null, (V) null, lVar2, ((i3 >> 3) & 14) | 199680 | ((i3 << 3) & 112), 0, 130512);
            }
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVar2.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: mr.M
                public final Object invoke(Object obj, Object obj2) {
                    return C2942b0.H(dVar3, str, colorMode, i, i2, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit H(d dVar, String str, ColorMode colorMode, int i, int i2, l lVar, int i3) {
        G(dVar, str, colorMode, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:252:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void I(androidx.compose.ui.d r38, com.kakao.talk.core.ui.widget.emptyview.TdEmptyView.a r39, com.kakao.talk.core.ui.widget.ColorMode r40, java.lang.String r41, java.lang.String r42, java.lang.String r43, boolean r44, kotlin.jvm.functions.Function0<kotlin.Unit> r45, java.lang.String r46, v1.x0 r47, kotlin.jvm.functions.Function0<kotlin.Unit> r48, java.lang.String r49, v1.x0 r50, kotlin.jvm.functions.Function0<kotlin.Unit> r51, androidx.compose.runtime.l r52, final int r53, final int r54, final int r55) {
        /*
            Method dump skipped, instruction units count: 1376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v1.C2942b0.I(androidx.compose.ui.d, com.kakao.talk.core.ui.widget.emptyview.TdEmptyView$a, com.kakao.talk.core.ui.widget.ColorMode, java.lang.String, java.lang.String, java.lang.String, boolean, kotlin.jvm.functions.Function0, java.lang.String, mr.x0, kotlin.jvm.functions.Function0, java.lang.String, mr.x0, kotlin.jvm.functions.Function0, androidx.compose.runtime.l, int, int, int):void");
    }

    public static final Unit J() {
        return Unit.a;
    }

    public static final Unit K() {
        return Unit.a;
    }

    public static final Unit L() {
        return Unit.a;
    }

    public static final Unit M(d dVar, TdEmptyView.a aVar, ColorMode colorMode, String str, String str2, String str3, boolean z, Function0 function0, String str4, x0 x0Var, Function0 function02, String str5, x0 x0Var2, Function0 function03, int i, int i2, int i3, l lVar, int i4) {
        I(dVar, aVar, colorMode, str, str2, str3, z, function0, str4, x0Var, function02, str5, x0Var2, function03, lVar, G0.a(i | 1), G0.a(i2), i3);
        return Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0161  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void p(com.kakao.talk.core.ui.widget.ColorMode r21, final java.lang.String r22, final java.lang.String r23, final kotlin.jvm.functions.Function0<kotlin.Unit> r24, final kotlin.jvm.functions.Function0<kotlin.Unit> r25, final v1.x0 r26, final v1.x0 r27, androidx.compose.runtime.l r28, final int r29, final int r30) {
        /*
            Method dump skipped, instruction units count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v1.C2942b0.p(com.kakao.talk.core.ui.widget.ColorMode, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, mr.x0, mr.x0, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit q(ColorMode colorMode, String str, String str2, Function0 function0, Function0 function02, x0 x0Var, x0 x0Var2, int i, int i2, l lVar, int i3) {
        p(colorMode, str, str2, function0, function02, x0Var, x0Var2, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }

    public static final Unit r(ColorMode colorMode, String str, String str2, Function0 function0, Function0 function02, x0 x0Var, x0 x0Var2, int i, int i2, l lVar, int i3) {
        p(colorMode, str, str2, function0, function02, x0Var, x0Var2, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }

    public static final void s(d dVar, final String str, final ColorMode colorMode, l lVar, final int i, final int i2) {
        d dVar2;
        int i3;
        l lVar2;
        final d dVar3;
        l lVarA = lVar.A(1475041892);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            dVar2 = dVar;
        } else if ((i & 6) == 0) {
            dVar2 = dVar;
            i3 = (lVarA.r(dVar2) ? 4 : 2) | i;
        } else {
            dVar2 = dVar;
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= lVarA.r(str) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= lVarA.r(colorMode) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        }
        if ((i3 & 147) == 146 && lVarA.c()) {
            lVarA.m();
            lVar2 = lVarA;
            dVar3 = dVar2;
        } else {
            d dVar4 = i4 != 0 ? d.z0 : dVar2;
            if (o.L()) {
                o.U(1475041892, i3, -1, "com.kakao.talk.core.ui.compose.widget.TdEmptyDescription (TdEmptyView.kt:159)");
            }
            if (str == null) {
                lVar2 = lVarA;
                dVar3 = dVar4;
            } else {
                int iA = j.b.a();
                lVar2 = lVarA;
                dVar3 = dVar4;
                E0.b(str, dVar3, e.a.d(colorMode, lVarA, ((i3 >> 6) & 14) | 48).v(), w.h(14), (z) null, E.D.f(), (p) null, 0L, (g2.k) null, j.h(iA), 0L, 0, false, 0, 0, (Function1) null, (V) null, lVar2, (14 & (i3 >> 3)) | 199680 | ((i3 << 3) & 112), 0, 130512);
            }
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVar2.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: mr.Z
                public final Object invoke(Object obj, Object obj2) {
                    return C2942b0.t(dVar3, str, colorMode, i, i2, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit t(d dVar, String str, ColorMode colorMode, int i, int i2, l lVar, int i3) {
        s(dVar, str, colorMode, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void u(final com.kakao.talk.core.ui.widget.ColorMode r12, androidx.compose.ui.d r13, final java.lang.String r14, final v1.x0 r15, final kotlin.jvm.functions.Function0<kotlin.Unit> r16, androidx.compose.runtime.l r17, final int r18, final int r19) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v1.C2942b0.u(com.kakao.talk.core.ui.widget.ColorMode, androidx.compose.ui.d, java.lang.String, mr.x0, kotlin.jvm.functions.Function0, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit v(ColorMode colorMode, d dVar, String str, x0 x0Var, Function0 function0, int i, int i2, l lVar, int i3) {
        u(colorMode, dVar, str, x0Var, function0, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }

    public static final void w(final d dVar, final TdEmptyView.a aVar, l lVar, final int i, final int i2) {
        int i3;
        l lVarA = lVar.A(-1022023112);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (lVarA.r(dVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= lVarA.r(aVar) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && lVarA.c()) {
            lVarA.m();
        } else {
            if (i4 != 0) {
                dVar = d.z0;
            }
            final d dVar2 = dVar;
            if (o.L()) {
                o.U(-1022023112, i3, -1, "com.kakao.talk.core.ui.compose.widget.TdEmptyImage (TdEmptyView.kt:121)");
            }
            lVarA.s(1977888470);
            boolean z = aVar == TdEmptyView.a.NONE || W40.d.l((Context) lVarA.F(AndroidCompositionLocals_androidKt.g()));
            lVarA.p();
            if (z) {
                if (o.L()) {
                    o.T();
                }
                S0 s0C = lVarA.C();
                if (s0C != null) {
                    s0C.a(new Function2() { // from class: mr.N
                        public final Object invoke(Object obj, Object obj2) {
                            return C2942b0.y(dVar2, aVar, i, i2, (l) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            H.b(R1.e.c(aVar.getImageRes(), lVarA, 0), (String) null, dVar2, (o1.c) null, (K1.k) null, 0.0f, (J) null, lVarA, ((i3 << 6) & 896) | 48, 120);
            if (o.L()) {
                o.T();
            }
            dVar = dVar2;
        }
        S0 s0C2 = lVarA.C();
        if (s0C2 != null) {
            s0C2.a(new Function2() { // from class: mr.O
                public final Object invoke(Object obj, Object obj2) {
                    return C2942b0.x(dVar, aVar, i, i2, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit x(d dVar, TdEmptyView.a aVar, int i, int i2, l lVar, int i3) {
        w(dVar, aVar, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }

    public static final Unit y(d dVar, TdEmptyView.a aVar, int i, int i2, l lVar, int i3) {
        w(dVar, aVar, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void z(androidx.compose.ui.d r28, final java.lang.String r29, final com.kakao.talk.core.ui.widget.ColorMode r30, androidx.compose.runtime.l r31, final int r32, final int r33) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 549
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v1.C2942b0.z(androidx.compose.ui.d, java.lang.String, com.kakao.talk.core.ui.widget.ColorMode, androidx.compose.runtime.l, int, int):void");
    }
}
