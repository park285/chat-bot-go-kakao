package ry0;

import K1.I;
import K1.k;
import L0.g;
import M1.g;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.compose.foundation.layout.e0;
import androidx.compose.foundation.layout.i0;
import androidx.compose.foundation.layout.m;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.s;
import androidx.compose.foundation.layout.t;
import androidx.compose.foundation.layout.t0;
import androidx.compose.foundation.layout.v0;
import androidx.compose.foundation.layout.w0;
import androidx.compose.foundation.layout.y0;
import androidx.compose.runtime.G0;
import androidx.compose.runtime.S0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.p0;
import androidx.compose.runtime.x;
import androidx.compose.runtime.z1;
import androidx.compose.ui.d;
import androidx.compose.ui.platform.ComposeView;
import com.kakao.talk.activity.setting.e;
import eu.Preview;
import eu.Text;
import iq.EnumC2825b;
import j2.h;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.i;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.b;
import n2.f;
import ry0.C1818z;
import v1.J;
import z0.H;

/* JADX INFO: renamed from: bu.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExpiringMediaAlarmBubble.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a)\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a)\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a;\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000e2\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001aU\u0010 \u001a\u00020\u00032\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00030\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0019H\u0007¢\u0006\u0004\b \u0010!\u001aU\u0010\"\u001a\u00020\u00032\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00030\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0019H\u0007¢\u0006\u0004\b\"\u0010!\u001am\u0010(\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020%2\b\b\u0002\u0010'\u001a\u00020%2\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0007¢\u0006\u0004\b(\u0010)\u001a#\u0010,\u001a\u00020\u0003*\u00020*2\u0006\u0010+\u001a\u00020%2\u0006\u0010#\u001a\u00020\u0007H\u0003¢\u0006\u0004\b,\u0010-¨\u00060²\u0006\u000e\u0010.\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010/\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, d2 = {"Leu/c;", "text", "Lkotlin/Function0;", "", "onLongClick", "x", "(Leu/c;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;II)V", "", "isFirst", "content", "u", "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/l;II)V", "Landroidx/compose/ui/d;", "modifier", "", "mediaSize", "fileSize", "z", "(Landroidx/compose/ui/d;JJLandroidx/compose/runtime/l;II)V", "", "title", "size", "onOverflow", "E", "(Landroidx/compose/ui/d;Ljava/lang/String;JLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;II)V", "Lkotlin/Function1;", "Leu/a;", "onClick", "onLoadMoreClick", "", "previews", "onDeleteAllMediaInChatRoomForDebug", "V", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/l;I)V", "J", "isABTarget", "preview", "", "totalPreviewSize", "loadMoreCount", "O", "(Landroidx/compose/ui/d;ZLeu/a;IILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;II)V", "Landroidx/compose/foundation/layout/l;", "thumbnailSize", "T", "(Landroidx/compose/foundation/layout/l;IZLandroidx/compose/runtime/l;I)V", "shouldUseVerticalLayout", "hasOverflow", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1818z {

    /* JADX INFO: renamed from: bu.z$a */
    /* JADX INFO: compiled from: ExpiringMediaAlarmBubble.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a implements Function2<l, Integer, Unit> {
        public final /* synthetic */ Function0<Unit> C;
        public final /* synthetic */ Text D;

        /* JADX INFO: renamed from: bu.z$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ExpiringMediaAlarmBubble.kt */
        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"bu/z$a$a", "Landroid/widget/TextView;", "", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class C0219a extends TextView {
            public C0219a(Context context) {
                super(context);
            }

            @Override // android.widget.TextView, android.view.View
            public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
                int lineCount = getLayout().getLineCount();
                if (lineCount <= 1 || View.MeasureSpec.getMode(widthMeasureSpec) == 1073741824) {
                    return;
                }
                IntRange intRangeE = b.E(0, lineCount);
                Layout layout = getLayout();
                IntIterator it = intRangeE.iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
                IntIterator intIterator = it;
                float lineWidth = layout.getLineWidth(intIterator.a());
                while (it.hasNext()) {
                    lineWidth = Math.max(lineWidth, layout.getLineWidth(intIterator.a()));
                }
                int iCeil = ((int) Math.ceil(lineWidth)) + getCompoundPaddingLeft() + getCompoundPaddingRight();
                if (iCeil < getMeasuredWidth()) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(iCeil, Integer.MIN_VALUE), heightMeasureSpec);
                }
            }
        }

        public a(Function0<Unit> function0, Text text) {
            this.C = function0;
            this.D = text;
        }

        public static final C0219a d(Function0 function0, Context context) {
            Intrinsics.j(context, "it");
            C0219a c0219a = new C0219a(context);
            c0219a.setTextSize(e.Companion.a());
            c0219a.setTextColor(D2.b.getColor(context, 2131100113));
            return c0219a;
        }

        public static final Unit i(Text text, C0219a c0219a) {
            Intrinsics.j(c0219a, "it");
            c0219a.setText(text.getText());
            return Unit.a;
        }

        public final void c(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(-678204379, i, -1, "com.kakao.talk.drawer.expiring.ui.compose.ExpiringMediaAlarmTextBubble.<anonymous> (ExpiringMediaAlarmBubble.kt:73)");
            }
            float f = 4;
            d dVarJ = i0.j(d.z0, h.g(f), h.g(f));
            lVar.s(-2041185145);
            boolean zR = lVar.r(this.C);
            final Function0<Unit> function0 = this.C;
            Object objN = lVar.N();
            if (zR || objN == l.a.a()) {
                objN = new Function1() { // from class: bu.x
                    public final Object invoke(Object obj) {
                        return C1818z.a.d(function0, (Context) obj);
                    }
                };
                lVar.H(objN);
            }
            Function1 function1 = (Function1) objN;
            lVar.p();
            lVar.s(-2041142613);
            boolean zR2 = lVar.r(this.D);
            final Text text = this.D;
            Object objN2 = lVar.N();
            if (zR2 || objN2 == l.a.a()) {
                objN2 = new Function1() { // from class: bu.y
                    public final Object invoke(Object obj) {
                        return C1818z.a.i(text, (C1818z.a.C0219a) obj);
                    }
                };
                lVar.H(objN2);
            }
            lVar.p();
            f.a(function1, dVarJ, (Function1) objN2, lVar, 48, 0);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            c((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: bu.z$b, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ExpiringMediaAlarmBubble.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ui.compose.ExpiringMediaAlarmBubbleKt$SummarySizeItem$1$1", f = "ExpiringMediaAlarmBubble.kt", l = {}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ Function0<Unit> D;
        public final /* synthetic */ p0<Boolean> E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(Function0<Unit> function0, p0<Boolean> p0Var, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = function0;
            this.E = p0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Function0<Unit> function0;
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            if (C1818z.F(this.E) && (function0 = this.D) != null) {
                function0.invoke();
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: bu.z$c */
    /* JADX INFO: compiled from: ExpiringMediaAlarmBubble.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[EnumC1744D0.values().length];
            try {
                iArr[EnumC1744D0.LARGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1744D0.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1744D0.SMALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static final boolean A(p0<Boolean> p0Var) {
        return ((Boolean) p0Var.getValue()).booleanValue();
    }

    public static final void B(p0<Boolean> p0Var, boolean z) {
        p0Var.setValue(Boolean.valueOf(z));
    }

    public static final Unit C(p0 p0Var) {
        B(p0Var, true);
        return Unit.a;
    }

    public static final Unit D(d dVar, long j, long j2, int i, int i2, l lVar, int i3) {
        z(dVar, j, j2, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void E(androidx.compose.ui.d r35, final java.lang.String r36, final long r37, kotlin.jvm.functions.Function0<kotlin.Unit> r39, androidx.compose.runtime.l r40, final int r41, final int r42) {
        /*
            Method dump skipped, instruction units count: 613
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1818z.E(androidx.compose.ui.d, java.lang.String, long, kotlin.jvm.functions.Function0, androidx.compose.runtime.l, int, int):void");
    }

    public static final boolean F(p0<Boolean> p0Var) {
        return ((Boolean) p0Var.getValue()).booleanValue();
    }

    public static final void G(p0<Boolean> p0Var, boolean z) {
        p0Var.setValue(Boolean.valueOf(z));
    }

    public static final Unit H(p0 p0Var, V1.M m) {
        Intrinsics.j(m, "textLayoutResult");
        boolean zI = m.i();
        if (zI != F(p0Var)) {
            G(p0Var, zI);
        }
        return Unit.a;
    }

    public static final Unit I(d dVar, String str, long j, Function0 function0, int i, int i2, l lVar, int i3) {
        E(dVar, str, j, function0, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void J(final Function1<? super Preview, Unit> function1, final Function0<Unit> function0, final List<Preview> list, final Function1<? super Preview, Unit> function12, l lVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        final Function1<? super Preview, Unit> function13;
        Iterator it;
        float fG;
        int i3 = 1;
        Intrinsics.j(function1, "onClick");
        Intrinsics.j(function0, "onLoadMoreClick");
        Intrinsics.j(list, "previews");
        l lVarA = lVar.A(796383717);
        int i4 = 6;
        if ((i & 6) == 0) {
            i2 = (lVarA.P(function1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= lVarA.P(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= lVarA.P(list) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        }
        if ((i & 3072) == 0) {
            i2 |= lVarA.P(function12) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && lVarA.c()) {
            lVarA.m();
            function13 = function1;
        } else {
            if (o.L()) {
                o.U(796383717, i2, -1, "com.kakao.talk.drawer.expiring.ui.compose.TallGrid (ExpiringMediaAlarmBubble.kt:395)");
            }
            if (list.isEmpty()) {
                if (o.L()) {
                    o.T();
                }
                S0 s0C = lVarA.C();
                if (s0C != null) {
                    s0C.a(new Function2() { // from class: bu.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C1818z.K(function1, function0, list, function12, i, (l) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            function13 = function1;
            List<Preview> list2 = list;
            final Function1<? super Preview, Unit> function14 = function12;
            int size = list2.size();
            lVarA.s(-684103961);
            boolean zW = lVarA.w(size);
            Object objN = lVarA.N();
            if (zW || objN == l.a.a()) {
                int size2 = list2.size();
                objN = size2 != 1 ? size2 != 2 ? size2 != 3 ? CollectionsKt.listOf(new Integer[]{2, 2}) : CollectionsKt.listOf(new Integer[]{1, 2}) : i.listOf(2) : i.listOf(1);
                lVarA.H(objN);
            }
            List list3 = (List) objN;
            lVarA.p();
            float f = 240;
            float f2 = 14;
            d dVarA = s1.f.a(y0.w(d.z0, 0.0f, 0.0f, h.g(f), h.g(f), 3, (Object) null), g.e(h.g(f2), h.g(f2), 0.0f, 0.0f, 12, (Object) null));
            float f3 = 1;
            I iB = t0.b(androidx.compose.foundation.layout.f.a.o(h.g(f3)), o1.c.a.l(), lVarA, 6);
            int iA = j.a(lVarA, 0);
            x xVarF = lVarA.f();
            d dVarE = androidx.compose.ui.c.e(lVarA, dVarA);
            g.a aVar = M1.g.c0;
            Function0 function0A = aVar.a();
            if (lVarA.B() == null) {
                j.c();
            }
            lVarA.k();
            if (lVarA.z()) {
                lVarA.T(function0A);
            } else {
                lVarA.g();
            }
            l lVarA2 = z1.a(lVarA);
            z1.c(lVarA2, iB, aVar.c());
            z1.c(lVarA2, xVarF, aVar.e());
            Function2 function2B = aVar.b();
            if (lVarA2.z() || !Intrinsics.e(lVarA2.N(), Integer.valueOf(iA))) {
                lVarA2.H(Integer.valueOf(iA));
                lVarA2.d(Integer.valueOf(iA), function2B);
            }
            z1.c(lVarA2, dVarE, aVar.d());
            w0 w0Var = w0.a;
            lVarA.s(2049738968);
            Iterator it2 = list3.iterator();
            int i5 = 0;
            while (it2.hasNext()) {
                int iIntValue = ((Number) it2.next()).intValue();
                d.a aVar2 = d.z0;
                if (list2.size() == i3) {
                    fG = h.g(f);
                    it = it2;
                } else {
                    it = it2;
                    fG = h.g((float) 119.5d);
                }
                d dVarZ = y0.z(aVar2, 0.0f, fG, i3, (Object) null);
                I iA2 = q.a(androidx.compose.foundation.layout.f.a.o(h.g(f3)), o1.c.a.k(), lVarA, i4);
                int iA3 = j.a(lVarA, 0);
                x xVarF2 = lVarA.f();
                d dVarE2 = androidx.compose.ui.c.e(lVarA, dVarZ);
                g.a aVar3 = M1.g.c0;
                Function0 function0A2 = aVar3.a();
                if (lVarA.B() == null) {
                    j.c();
                }
                lVarA.k();
                if (lVarA.z()) {
                    lVarA.T(function0A2);
                } else {
                    lVarA.g();
                }
                l lVarA3 = z1.a(lVarA);
                int i6 = i3;
                z1.c(lVarA3, iA2, aVar3.c());
                z1.c(lVarA3, xVarF2, aVar3.e());
                Function2 function2B2 = aVar3.b();
                if (lVarA3.z() || !Intrinsics.e(lVarA3.N(), Integer.valueOf(iA3))) {
                    lVarA3.H(Integer.valueOf(iA3));
                    lVarA3.d(Integer.valueOf(iA3), function2B2);
                }
                z1.c(lVarA3, dVarE2, aVar3.d());
                t tVar = t.a;
                lVarA.s(1063884902);
                int i7 = 0;
                while (i7 < iIntValue) {
                    int i8 = i5 + i7;
                    final Preview preview = list2.get(i8);
                    lVarA.R(-1908459414, preview);
                    d dVarC = s.c(tVar, d.z0, 1.0f, false, 2, (Object) null);
                    int i9 = iIntValue;
                    int size3 = list2.size();
                    int size4 = i8 == 3 ? list2.size() - (i8 + 1) : 0;
                    lVarA.s(-1908447561);
                    int i10 = ((i2 & 14) == 4 ? i6 : 0) | (lVarA.P(preview) ? 1 : 0);
                    Object objN2 = lVarA.N();
                    if (i10 != 0 || objN2 == l.a.a()) {
                        objN2 = new Function0() { // from class: bu.o
                            public final Object invoke() {
                                return C1818z.L(function13, preview);
                            }
                        };
                        lVarA.H(objN2);
                    }
                    Function0 function02 = (Function0) objN2;
                    lVarA.p();
                    lVarA.s(-1908442692);
                    int i11 = ((i2 & 7168) == 2048 ? i6 : 0) | (lVarA.P(preview) ? 1 : 0);
                    Object objN3 = lVarA.N();
                    if (i11 != 0 || objN3 == l.a.a()) {
                        objN3 = new Function0() { // from class: bu.p
                            public final Object invoke() {
                                return C1818z.M(function14, preview);
                            }
                        };
                        lVarA.H(objN3);
                    }
                    lVarA.p();
                    O(dVarC, true, preview, size3, size4, function02, function0, (Function0) objN3, lVarA, ((i2 << 15) & 3670016) | 48, 0);
                    lVarA.W();
                    i7++;
                    list2 = list;
                    function14 = function12;
                    i2 = i2;
                    f = f;
                    f3 = f3;
                    iIntValue = i9;
                }
                lVarA.p();
                lVarA.i();
                i5 += iIntValue;
                list2 = list;
                function14 = function12;
                it2 = it;
                i3 = i6;
                i4 = 6;
            }
            lVarA.p();
            lVarA.i();
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C2 = lVarA.C();
        if (s0C2 != null) {
            final Function1<? super Preview, Unit> function15 = function13;
            s0C2.a(new Function2() { // from class: bu.q
                public final Object invoke(Object obj, Object obj2) {
                    return C1818z.N(function15, function0, list, function12, i, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit K(Function1 function1, Function0 function0, List list, Function1 function12, int i, l lVar, int i2) throws NoWhenBranchMatchedException {
        J(function1, function0, list, function12, lVar, G0.a(i | 1));
        return Unit.a;
    }

    public static final Unit L(Function1 function1, Preview preview) {
        function1.invoke(preview);
        return Unit.a;
    }

    public static final Unit M(Function1 function1, Preview preview) {
        if (function1 != null) {
            function1.invoke(preview);
        }
        return Unit.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit N(Function1 function1, Function0 function0, List list, Function1 function12, int i, l lVar, int i2) throws NoWhenBranchMatchedException {
        J(function1, function0, list, function12, lVar, G0.a(i | 1));
        return Unit.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void O(androidx.compose.ui.d r38, final boolean r39, final eu.Preview r40, final int r41, int r42, kotlin.jvm.functions.Function0<kotlin.Unit> r43, kotlin.jvm.functions.Function0<kotlin.Unit> r44, kotlin.jvm.functions.Function0<kotlin.Unit> r45, androidx.compose.runtime.l r46, final int r47, final int r48) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 1007
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1818z.O(androidx.compose.ui.d, boolean, eu.a, int, int, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit P() {
        return Unit.a;
    }

    public static final Unit Q() {
        return Unit.a;
    }

    public static final Unit R(boolean z, Function0 function0, Function0 function02) {
        if (z) {
            function0.invoke();
        } else {
            function02.invoke();
        }
        return Unit.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit S(d dVar, boolean z, Preview preview, int i, int i2, Function0 function0, Function0 function02, Function0 function03, int i3, int i4, l lVar, int i5) throws NoWhenBranchMatchedException {
        O(dVar, z, preview, i, i2, function0, function02, function03, lVar, G0.a(i3 | 1), i4);
        return Unit.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void T(final androidx.compose.foundation.layout.l lVar, final int i, final boolean z, l lVar2, final int i2) throws NoWhenBranchMatchedException {
        int i3;
        float fG;
        l lVarA = lVar2.A(1765172836);
        if ((i2 & 6) == 0) {
            i3 = (lVarA.r(lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= lVarA.w(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= lVarA.u(z) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        }
        if ((i3 & 147) == 146 && lVarA.c()) {
            lVarA.m();
        } else {
            if (o.L()) {
                o.U(1765172836, i3, -1, "com.kakao.talk.drawer.expiring.ui.compose.VideoThumbnailPlayIcon (ExpiringMediaAlarmBubble.kt:538)");
            }
            PlayIconConfig playIconConfigB = z ? PlayIconConfig.INSTANCE.b(i) : PlayIconConfig.INSTANCE.a(i);
            int i4 = c.a[playIconConfigB.getSize().ordinal()];
            if (i4 == 1) {
                fG = h.g(40);
            } else if (i4 == 2) {
                fG = h.g(z ? 28 : 26);
            } else {
                if (i4 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                fG = h.g(20);
            }
            d dVarC = androidx.compose.foundation.a.c(y0.s(lVar.i(i0.i(d.z0, h.g(z ? 10 : 8)), playIconConfigB.getPosition()), fG), v1.I.o(a1.e.a.f(lVarA, a1.e.b).z(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), L0.g.f());
            I iH = androidx.compose.foundation.layout.j.h(o1.c.a.e(), false);
            int iA = j.a(lVarA, 0);
            x xVarF = lVarA.f();
            d dVarE = androidx.compose.ui.c.e(lVarA, dVarC);
            g.a aVar = M1.g.c0;
            Function0 function0A = aVar.a();
            if (lVarA.B() == null) {
                j.c();
            }
            lVarA.k();
            if (lVarA.z()) {
                lVarA.T(function0A);
            } else {
                lVarA.g();
            }
            l lVarA2 = z1.a(lVarA);
            z1.c(lVarA2, iH, aVar.c());
            z1.c(lVarA2, xVarF, aVar.e());
            Function2 function2B = aVar.b();
            if (lVarA2.z() || !Intrinsics.e(lVarA2.N(), Integer.valueOf(iA))) {
                lVarA2.H(Integer.valueOf(iA));
                lVarA2.d(Integer.valueOf(iA), function2B);
            }
            z1.c(lVarA2, dVarE, aVar.d());
            m mVar = m.a;
            H.b(R1.e.c(playIconConfigB.getSize().getResId(), lVarA, 0), (String) null, (d) null, (o1.c) null, (k) null, 0.0f, (J) null, lVarA, 48, 124);
            lVarA.i();
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVarA.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: bu.n
                public final Object invoke(Object obj, Object obj2) {
                    return C1818z.U(lVar, i, z, i2, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit U(androidx.compose.foundation.layout.l lVar, int i, boolean z, int i2, l lVar2, int i3) throws NoWhenBranchMatchedException {
        T(lVar, i, z, lVar2, G0.a(i2 | 1));
        return Unit.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void V(final Function1<? super Preview, Unit> function1, final Function0<Unit> function0, final List<Preview> list, final Function1<? super Preview, Unit> function12, l lVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        final Function1<? super Preview, Unit> function13;
        Iterator it;
        float fG;
        int i3 = 1;
        Intrinsics.j(function1, "onClick");
        Intrinsics.j(function0, "onLoadMoreClick");
        Intrinsics.j(list, "previews");
        l lVarA = lVar.A(85229567);
        int i4 = 6;
        if ((i & 6) == 0) {
            i2 = (lVarA.P(function1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= lVarA.P(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= lVarA.P(list) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        }
        if ((i & 3072) == 0) {
            i2 |= lVarA.P(function12) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && lVarA.c()) {
            lVarA.m();
            function13 = function1;
        } else {
            if (o.L()) {
                o.U(85229567, i2, -1, "com.kakao.talk.drawer.expiring.ui.compose.WideGrid (ExpiringMediaAlarmBubble.kt:343)");
            }
            if (list.isEmpty()) {
                if (o.L()) {
                    o.T();
                }
                S0 s0C = lVarA.C();
                if (s0C != null) {
                    s0C.a(new Function2() { // from class: bu.r
                        public final Object invoke(Object obj, Object obj2) {
                            return C1818z.W(function1, function0, list, function12, i, (l) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            function13 = function1;
            List<Preview> list2 = list;
            final Function1<? super Preview, Unit> function14 = function12;
            lVarA.s(-1528614264);
            boolean zR = lVarA.r(list2);
            Object objN = lVarA.N();
            if (zR || objN == l.a.a()) {
                int size = list2.size();
                objN = size != 1 ? size != 2 ? size != 3 ? CollectionsKt.listOf(new Integer[]{2, 2}) : CollectionsKt.listOf(new Integer[]{1, 2}) : i.listOf(2) : i.listOf(1);
                lVarA.H(objN);
            }
            List list3 = (List) objN;
            lVarA.p();
            float f = 240;
            float f2 = 14;
            d dVarA = s1.f.a(y0.w(d.z0, 0.0f, 0.0f, h.g(f), h.g(f), 3, (Object) null), L0.g.e(h.g(f2), h.g(f2), 0.0f, 0.0f, 12, (Object) null));
            float f3 = 1;
            I iA = q.a(androidx.compose.foundation.layout.f.a.o(h.g(f3)), o1.c.a.k(), lVarA, 6);
            int iA2 = j.a(lVarA, 0);
            x xVarF = lVarA.f();
            d dVarE = androidx.compose.ui.c.e(lVarA, dVarA);
            g.a aVar = M1.g.c0;
            Function0 function0A = aVar.a();
            if (lVarA.B() == null) {
                j.c();
            }
            lVarA.k();
            if (lVarA.z()) {
                lVarA.T(function0A);
            } else {
                lVarA.g();
            }
            l lVarA2 = z1.a(lVarA);
            z1.c(lVarA2, iA, aVar.c());
            z1.c(lVarA2, xVarF, aVar.e());
            Function2 function2B = aVar.b();
            if (lVarA2.z() || !Intrinsics.e(lVarA2.N(), Integer.valueOf(iA2))) {
                lVarA2.H(Integer.valueOf(iA2));
                lVarA2.d(Integer.valueOf(iA2), function2B);
            }
            z1.c(lVarA2, dVarE, aVar.d());
            t tVar = t.a;
            lVarA.s(-1781724256);
            Iterator it2 = list3.iterator();
            int i5 = 0;
            while (it2.hasNext()) {
                int iIntValue = ((Number) it2.next()).intValue();
                d.a aVar2 = d.z0;
                if (list2.size() == i3) {
                    fG = h.g(f);
                    it = it2;
                } else {
                    it = it2;
                    fG = h.g((float) 119.5d);
                }
                d dVarK = y0.k(aVar2, 0.0f, fG, i3, (Object) null);
                I iB = t0.b(androidx.compose.foundation.layout.f.a.o(h.g(f3)), o1.c.a.l(), lVarA, i4);
                int iA3 = j.a(lVarA, 0);
                x xVarF2 = lVarA.f();
                d dVarE2 = androidx.compose.ui.c.e(lVarA, dVarK);
                g.a aVar3 = M1.g.c0;
                Function0 function0A2 = aVar3.a();
                if (lVarA.B() == null) {
                    j.c();
                }
                lVarA.k();
                if (lVarA.z()) {
                    lVarA.T(function0A2);
                } else {
                    lVarA.g();
                }
                l lVarA3 = z1.a(lVarA);
                int i6 = i3;
                z1.c(lVarA3, iB, aVar3.c());
                z1.c(lVarA3, xVarF2, aVar3.e());
                Function2 function2B2 = aVar3.b();
                if (lVarA3.z() || !Intrinsics.e(lVarA3.N(), Integer.valueOf(iA3))) {
                    lVarA3.H(Integer.valueOf(iA3));
                    lVarA3.d(Integer.valueOf(iA3), function2B2);
                }
                z1.c(lVarA3, dVarE2, aVar3.d());
                w0 w0Var = w0.a;
                lVarA.s(-458749740);
                int i7 = 0;
                while (i7 < iIntValue) {
                    int i8 = i5 + i7;
                    final Preview preview = list2.get(i8);
                    lVarA.R(916774872, preview);
                    d dVarD = v0.d(w0Var, d.z0, 1.0f, false, 2, (Object) null);
                    int i9 = iIntValue;
                    int size2 = list2.size();
                    int size3 = i8 == 3 ? list2.size() - (i8 + 1) : 0;
                    lVarA.s(916787040);
                    int i10 = ((i2 & 14) == 4 ? i6 : 0) | (lVarA.P(preview) ? 1 : 0);
                    Object objN2 = lVarA.N();
                    if (i10 != 0 || objN2 == l.a.a()) {
                        objN2 = new Function0() { // from class: bu.s
                            public final Object invoke() {
                                return C1818z.X(function13, preview);
                            }
                        };
                        lVarA.H(objN2);
                    }
                    Function0 function02 = (Function0) objN2;
                    lVarA.p();
                    lVarA.s(916791935);
                    int i11 = ((i2 & 7168) == 2048 ? i6 : 0) | (lVarA.P(preview) ? 1 : 0);
                    Object objN3 = lVarA.N();
                    if (i11 != 0 || objN3 == l.a.a()) {
                        objN3 = new Function0() { // from class: bu.t
                            public final Object invoke() {
                                return C1818z.Y(function14, preview);
                            }
                        };
                        lVarA.H(objN3);
                    }
                    lVarA.p();
                    O(dVarD, true, preview, size2, size3, function02, function0, (Function0) objN3, lVarA, ((i2 << 15) & 3670016) | 48, 0);
                    lVarA.W();
                    i7++;
                    list2 = list;
                    function14 = function12;
                    i2 = i2;
                    f = f;
                    f3 = f3;
                    iIntValue = i9;
                }
                lVarA.p();
                lVarA.i();
                i5 += iIntValue;
                list2 = list;
                function14 = function12;
                it2 = it;
                i3 = i6;
                i4 = 6;
            }
            lVarA.p();
            lVarA.i();
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C2 = lVarA.C();
        if (s0C2 != null) {
            final Function1<? super Preview, Unit> function15 = function13;
            s0C2.a(new Function2() { // from class: bu.u
                public final Object invoke(Object obj, Object obj2) {
                    return C1818z.Z(function15, function0, list, function12, i, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit W(Function1 function1, Function0 function0, List list, Function1 function12, int i, l lVar, int i2) throws NoWhenBranchMatchedException {
        V(function1, function0, list, function12, lVar, G0.a(i | 1));
        return Unit.a;
    }

    public static final Unit X(Function1 function1, Preview preview) {
        function1.invoke(preview);
        return Unit.a;
    }

    public static final Unit Y(Function1 function1, Preview preview) {
        if (function1 != null) {
            function1.invoke(preview);
        }
        return Unit.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit Z(Function1 function1, Function0 function0, List list, Function1 function12, int i, l lVar, int i2) throws NoWhenBranchMatchedException {
        V(function1, function0, list, function12, lVar, G0.a(i | 1));
        return Unit.a;
    }

    public static final void u(final boolean z, final Function2<? super l, ? super Integer, Unit> function2, l lVar, final int i, final int i2) {
        int i3;
        Intrinsics.j(function2, "content");
        l lVarA = lVar.A(594779345);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (lVarA.u(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((2 & i2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= lVarA.P(function2) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && lVarA.c()) {
            lVarA.m();
        } else {
            if (i4 != 0) {
                z = false;
            }
            if (o.L()) {
                o.U(594779345, i3, -1, "com.kakao.talk.drawer.expiring.ui.compose.ExpiringMediaAlarmChatBubbleContainer (ExpiringMediaAlarmBubble.kt:113)");
            }
            d dVarZ = y0.z(y0.D(d.z0, (o1.c) null, false, 3, (Object) null), 0.0f, h.g(240), 1, (Object) null);
            if (z) {
                lVarA.s(-2014581932);
                d dVarD = e0.d(dVarZ, h.g(-3), h.g(0));
                lVarA.s(-64982035);
                boolean z2 = (i3 & 112) == 32;
                Object objN = lVarA.N();
                if (z2 || objN == l.a.a()) {
                    objN = new Function1() { // from class: bu.j
                        public final Object invoke(Object obj) {
                            return C1818z.v(function2, (Context) obj);
                        }
                    };
                    lVarA.H(objN);
                }
                lVarA.p();
                f.a((Function1) objN, dVarD, (Function1) null, lVarA, 48, 4);
                lVarA.p();
            } else {
                lVarA.s(-2014214210);
                d dVarC = androidx.compose.foundation.a.c(dVarZ, a1.e.a.c(lVarA, a1.e.b).F(), L0.g.c(h.g(14)));
                I iH = androidx.compose.foundation.layout.j.h(o1.c.a.o(), false);
                int iA = j.a(lVarA, 0);
                x xVarF = lVarA.f();
                d dVarE = androidx.compose.ui.c.e(lVarA, dVarC);
                g.a aVar = M1.g.c0;
                Function0 function0A = aVar.a();
                if (lVarA.B() == null) {
                    j.c();
                }
                lVarA.k();
                if (lVarA.z()) {
                    lVarA.T(function0A);
                } else {
                    lVarA.g();
                }
                l lVarA2 = z1.a(lVarA);
                z1.c(lVarA2, iH, aVar.c());
                z1.c(lVarA2, xVarF, aVar.e());
                Function2 function2B = aVar.b();
                if (lVarA2.z() || !Intrinsics.e(lVarA2.N(), Integer.valueOf(iA))) {
                    lVarA2.H(Integer.valueOf(iA));
                    lVarA2.d(Integer.valueOf(iA), function2B);
                }
                z1.c(lVarA2, dVarE, aVar.d());
                m mVar = m.a;
                function2.invoke(lVarA, Integer.valueOf(14 & (i3 >> 3)));
                lVarA.i();
                lVarA.p();
            }
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVarA.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: bu.k
                public final Object invoke(Object obj, Object obj2) {
                    return C1818z.w(z, function2, i, i2, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final ComposeView v(Function2 function2, Context context) {
        Intrinsics.j(context, "it");
        ComposeView composeView = new ComposeView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        o00.d.l(composeView, 2131236018);
        composeView.setContent(function2);
        return composeView;
    }

    public static final Unit w(boolean z, Function2 function2, int i, int i2, l lVar, int i3) {
        u(z, function2, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }

    public static final void x(final Text text, final Function0<Unit> function0, l lVar, final int i, final int i2) {
        int i3;
        Intrinsics.j(text, "text");
        l lVarA = lVar.A(2146590941);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (lVarA.r(text) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= lVarA.P(function0) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && lVarA.c()) {
            lVarA.m();
        } else {
            if (i4 != 0) {
                function0 = null;
            }
            if (o.L()) {
                o.U(2146590941, i3, -1, "com.kakao.talk.drawer.expiring.ui.compose.ExpiringMediaAlarmTextBubble (ExpiringMediaAlarmBubble.kt:71)");
            }
            u(true, j1.c.e(-678204379, true, new a(function0, text), lVarA, 54), lVarA, 54, 0);
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVarA.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: bu.i
                public final Object invoke(Object obj, Object obj2) {
                    return C1818z.y(text, function0, i, i2, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit y(Text text, Function0 function0, int i, int i2, l lVar, int i3) {
        x(text, function0, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void z(androidx.compose.ui.d r19, final long r20, final long r22, androidx.compose.runtime.l r24, final int r25, final int r26) {
        /*
            Method dump skipped, instruction units count: 649
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1818z.z(androidx.compose.ui.d, long, long, androidx.compose.runtime.l, int, int):void");
    }
}
