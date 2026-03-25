package sn;

import An.C0521c;
import An.E;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import com.google.android.flexbox.FlexboxLayout;
import com.kakao.talk.bubble.universal.data.model.UniversalLinkData;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.widget.RoundedFrameLayout;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import wn.UniversalContentData;
import wn.UniversalExtraData;
import wn.UniversalLayoutData;
import wn.UniversalStyleData;
import wn.UniversalViewData;

/* JADX INFO: compiled from: UniversalViewLayout.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001wB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ7\u0010!\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0006H\u0014¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\fH\u0002¢\u0006\u0004\b+\u0010,J1\u00102\u001a\u00020\f2\u0006\u0010-\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.2\b\u00101\u001a\u0004\u0018\u0001002\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00107\u001a\u0002062\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\u00020\f2\u0006\u00109\u001a\u00020.2\u0006\u0010#\u001a\u00020\u000fH\u0002¢\u0006\u0004\b:\u0010;J'\u0010=\u001a\u00020\f2\u0006\u0010<\u001a\u0002062\u0006\u00109\u001a\u00020.2\u0006\u0010#\u001a\u00020\u000fH\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\f2\u0006\u00109\u001a\u00020.H\u0002¢\u0006\u0004\b?\u0010@J7\u0010E\u001a\u00020\f2\u0006\u0010<\u001a\u0002062\u0006\u0010A\u001a\u00020\u00062\u0006\u0010B\u001a\u00020$2\u0006\u0010C\u001a\u00020\u00062\u0006\u0010D\u001a\u00020$H\u0002¢\u0006\u0004\bE\u0010FJM\u0010N\u001a\u00020\f2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\f0G2\u0012\u0010I\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\f0G2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\f0J2\u0006\u0010M\u001a\u00020LH\u0002¢\u0006\u0004\bN\u0010OJk\u0010T\u001a\u00020\f2\u0018\u0010H\u001a\u0014\u0012\u0004\u0012\u00020Q\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\f0P2\u0018\u0010I\u001a\u0014\u0012\u0004\u0012\u00020Q\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\f0P2\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u00020Q\u0012\u0004\u0012\u00020\f0G2\u0012\u0010S\u001a\u000e\u0012\u0004\u0012\u00020Q\u0012\u0004\u0012\u00020L0RH\u0002¢\u0006\u0004\bT\u0010UJW\u0010W\u001a\u00020\f2\u0018\u0010H\u001a\u0014\u0012\u0004\u0012\u00020V\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\f0P2\u0018\u0010I\u001a\u0014\u0012\u0004\u0012\u00020V\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\f0P2\u0012\u0010S\u001a\u000e\u0012\u0004\u0012\u00020V\u0012\u0004\u0012\u00020L0RH\u0002¢\u0006\u0004\bW\u0010XJ\u0017\u0010[\u001a\u00020\u00062\u0006\u0010Z\u001a\u00020YH\u0002¢\u0006\u0004\b[\u0010\\R\u0018\u0010_\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u001b\u0010d\u001a\u00020`8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010a\u001a\u0004\bb\u0010cR\u001c\u0010g\u001a\n e*\u0004\u0018\u00010.0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010fR \u0010k\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u0002060h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010n\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0018\u0010p\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010oR\u0018\u0010r\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010qR\u0014\u0010u\u001a\u00020s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010tR\u0014\u0010v\u001a\u00020s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010t¨\u0006x"}, d2 = {"Lsn/o;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lsn/o$a;", "listener", "", "setErrorListener", "(Lsn/o$a;)V", "Lwn/j;", "viewData", "LAn/m;", "clickDelegate", "Lwn/e;", "extra", "J", "(Lwn/j;LAn/m;Lwn/e;)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "", "changed", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "data", "", "A", "(Lwn/j;)F", "Lsn/p;", "state", "K", "(Lwn/j;Lsn/p;)V", "B", "()V", "elementData", "Lcom/facebook/yoga/a;", "parentNode", "Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;", "linkData", "y", "(Lwn/j;Lcom/facebook/yoga/a;Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;Lsn/p;)V", "", "type", "Landroid/view/View;", "E", "(Ljava/lang/String;)Landroid/view/View;", "node", "o", "(Lcom/facebook/yoga/a;Lwn/j;)V", "view", "w", "(Landroid/view/View;Lcom/facebook/yoga/a;Lwn/j;)V", "H", "(Lcom/facebook/yoga/a;)V", "backgroundColor", "borderWidth", "borderColor", "radius", "D", "(Landroid/view/View;IFIF)V", "Lkotlin/Function1;", "point", "percent", "Lkotlin/Function0;", "auto", "LL7/u;", "value", "x", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;LL7/u;)V", "Lkotlin/Function2;", "LL7/i;", "", "edges", "m", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Ljava/util/Map;)V", "LL7/k;", "n", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ljava/util/Map;)V", "LL7/n;", "mode", "I", "(LL7/n;)I", "C", "Lsn/o$a;", "errorListener", "LL7/c;", "Lkotlin/Lazy;", "getConfig", "()LL7/c;", "config", "kotlin.jvm.PlatformType", "Lcom/facebook/yoga/a;", "rootYogaNode", "", "F", "Ljava/util/Map;", "nodeViewMap", "G", "Lwn/j;", "lastViewData", "LAn/m;", "lastClickDelegate", "Lwn/e;", "lastExtra", "LL7/m;", "LL7/m;", "defaultMeasureFunction", "imageMeasureFunction", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class o extends ViewGroup {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public InterfaceC3191a errorListener;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final Lazy config;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final com.facebook.yoga.a rootYogaNode;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final Map<com.facebook.yoga.a, View> nodeViewMap;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public UniversalViewData lastViewData;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public An.m lastClickDelegate;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public UniversalExtraData lastExtra;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final L7.m defaultMeasureFunction;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final L7.m imageMeasureFunction;

    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class A extends FunctionReferenceImpl implements Function2<L7.i, Float, Unit> {
        public A(Object obj) {
            super(2, obj, com.facebook.yoga.a.class, "setPaddingPercent", "setPaddingPercent(Lcom/facebook/yoga/YogaEdge;F)V", 0);
        }

        public final void a(L7.i iVar, float f) {
            ((com.facebook.yoga.a) ((CallableReference) this).receiver).X(iVar, f);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((L7.i) obj, ((Number) obj2).floatValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class B extends FunctionReferenceImpl implements Function2<L7.i, Float, Unit> {
        public B(Object obj) {
            super(2, obj, com.facebook.yoga.a.class, "setBorder", "setBorder(Lcom/facebook/yoga/YogaEdge;F)V", 0);
        }

        public final void a(L7.i iVar, float f) {
            ((com.facebook.yoga.a) ((CallableReference) this).receiver).q(iVar, f);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((L7.i) obj, ((Number) obj2).floatValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class C extends FunctionReferenceImpl implements Function2<L7.k, Float, Unit> {
        public C(Object obj) {
            super(2, obj, com.facebook.yoga.a.class, "setGap", "setGap(Lcom/facebook/yoga/YogaGutter;F)V", 0);
        }

        public final void a(L7.k kVar, float f) {
            ((com.facebook.yoga.a) ((CallableReference) this).receiver).D(kVar, f);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((L7.k) obj, ((Number) obj2).floatValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class D extends FunctionReferenceImpl implements Function2<L7.k, Float, Unit> {
        public D(Object obj) {
            super(2, obj, com.facebook.yoga.a.class, "setGapPercent", "setGapPercent(Lcom/facebook/yoga/YogaGutter;F)V", 0);
        }

        public final void a(L7.k kVar, float f) {
            ((com.facebook.yoga.a) ((CallableReference) this).receiver).E(kVar, f);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((L7.k) obj, ((Number) obj2).floatValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: sn.o$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lsn/o$a;", "", "", "C", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface InterfaceC3191a {
        void C();
    }

    /* JADX INFO: renamed from: sn.o$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class C3192b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[L7.t.values().length];
            try {
                iArr[L7.t.POINT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[L7.t.PERCENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[L7.t.AUTO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
            int[] iArr2 = new int[L7.n.values().length];
            try {
                iArr2[L7.n.EXACTLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[L7.n.AT_MOST.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[L7.n.UNDEFINED.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            b = iArr2;
        }
    }

    /* JADX INFO: renamed from: sn.o$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class C3193c extends FunctionReferenceImpl implements Function1<Float, Unit> {
        public C3193c(Object obj) {
            super(1, obj, com.facebook.yoga.a.class, "setFlexBasis", "setFlexBasis(F)V", 0);
        }

        public final void a(float f) {
            ((com.facebook.yoga.a) ((CallableReference) this).receiver).w(f);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Number) obj).floatValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: sn.o$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class C3194d extends FunctionReferenceImpl implements Function1<Float, Unit> {
        public C3194d(Object obj) {
            super(1, obj, com.facebook.yoga.a.class, "setFlexBasisPercent", "setFlexBasisPercent(F)V", 0);
        }

        public final void a(float f) {
            ((com.facebook.yoga.a) ((CallableReference) this).receiver).y(f);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Number) obj).floatValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function0<Unit> {
        public e(Object obj) {
            super(0, obj, com.facebook.yoga.a.class, "setFlexBasisAuto", "setFlexBasisAuto()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m62invoke();
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m62invoke() {
            ((com.facebook.yoga.a) ((CallableReference) this).receiver).x();
        }
    }

    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function1<Float, Unit> {
        public f(Object obj) {
            super(1, obj, com.facebook.yoga.a.class, "setWidth", "setWidth(F)V", 0);
        }

        public final void a(float f) {
            ((com.facebook.yoga.a) ((CallableReference) this).receiver).d0(f);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Number) obj).floatValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class g extends FunctionReferenceImpl implements Function1<Float, Unit> {
        public g(Object obj) {
            super(1, obj, com.facebook.yoga.a.class, "setWidthPercent", "setWidthPercent(F)V", 0);
        }

        public final void a(float f) {
            ((com.facebook.yoga.a) ((CallableReference) this).receiver).f0(f);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Number) obj).floatValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class h extends FunctionReferenceImpl implements Function0<Unit> {
        public h(Object obj) {
            super(0, obj, com.facebook.yoga.a.class, "setWidthAuto", "setWidthAuto()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m63invoke();
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m63invoke() {
            ((com.facebook.yoga.a) ((CallableReference) this).receiver).e0();
        }
    }

    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class i extends FunctionReferenceImpl implements Function1<Float, Unit> {
        public i(Object obj) {
            super(1, obj, com.facebook.yoga.a.class, "setHeight", "setHeight(F)V", 0);
        }

        public final void a(float f) {
            ((com.facebook.yoga.a) ((CallableReference) this).receiver).F(f);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Number) obj).floatValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class j extends FunctionReferenceImpl implements Function1<Float, Unit> {
        public j(Object obj) {
            super(1, obj, com.facebook.yoga.a.class, "setHeightPercent", "setHeightPercent(F)V", 0);
        }

        public final void a(float f) {
            ((com.facebook.yoga.a) ((CallableReference) this).receiver).H(f);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Number) obj).floatValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class k extends FunctionReferenceImpl implements Function0<Unit> {
        public k(Object obj) {
            super(0, obj, com.facebook.yoga.a.class, "setHeightAuto", "setHeightAuto()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m64invoke();
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m64invoke() {
            ((com.facebook.yoga.a) ((CallableReference) this).receiver).G();
        }
    }

    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class l extends FunctionReferenceImpl implements Function1<Float, Unit> {
        public l(Object obj) {
            super(1, obj, com.facebook.yoga.a.class, "setMinWidth", "setMinWidth(F)V", 0);
        }

        public final void a(float f) {
            ((com.facebook.yoga.a) ((CallableReference) this).receiver).T(f);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Number) obj).floatValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class m extends FunctionReferenceImpl implements Function1<Float, Unit> {
        public m(Object obj) {
            super(1, obj, com.facebook.yoga.a.class, "setMinWidthPercent", "setMinWidthPercent(F)V", 0);
        }

        public final void a(float f) {
            ((com.facebook.yoga.a) ((CallableReference) this).receiver).U(f);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Number) obj).floatValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class n extends FunctionReferenceImpl implements Function1<Float, Unit> {
        public n(Object obj) {
            super(1, obj, com.facebook.yoga.a.class, "setMinHeight", "setMinHeight(F)V", 0);
        }

        public final void a(float f) {
            ((com.facebook.yoga.a) ((CallableReference) this).receiver).R(f);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Number) obj).floatValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: sn.o$o, reason: collision with other inner class name */
    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class C0486o extends FunctionReferenceImpl implements Function1<Float, Unit> {
        public C0486o(Object obj) {
            super(1, obj, com.facebook.yoga.a.class, "setMinHeightPercent", "setMinHeightPercent(F)V", 0);
        }

        public final void a(float f) {
            ((com.facebook.yoga.a) ((CallableReference) this).receiver).S(f);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Number) obj).floatValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class p extends FunctionReferenceImpl implements Function1<Float, Unit> {
        public p(Object obj) {
            super(1, obj, com.facebook.yoga.a.class, "setMaxWidth", "setMaxWidth(F)V", 0);
        }

        public final void a(float f) {
            ((com.facebook.yoga.a) ((CallableReference) this).receiver).O(f);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Number) obj).floatValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class q extends FunctionReferenceImpl implements Function1<Float, Unit> {
        public q(Object obj) {
            super(1, obj, com.facebook.yoga.a.class, "setMaxWidthPercent", "setMaxWidthPercent(F)V", 0);
        }

        public final void a(float f) {
            ((com.facebook.yoga.a) ((CallableReference) this).receiver).P(f);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Number) obj).floatValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class r extends FunctionReferenceImpl implements Function1<Float, Unit> {
        public r(Object obj) {
            super(1, obj, com.facebook.yoga.a.class, "setMaxHeight", "setMaxHeight(F)V", 0);
        }

        public final void a(float f) {
            ((com.facebook.yoga.a) ((CallableReference) this).receiver).M(f);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Number) obj).floatValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class s extends FunctionReferenceImpl implements Function1<Float, Unit> {
        public s(Object obj) {
            super(1, obj, com.facebook.yoga.a.class, "setMaxHeightPercent", "setMaxHeightPercent(F)V", 0);
        }

        public final void a(float f) {
            ((com.facebook.yoga.a) ((CallableReference) this).receiver).N(f);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Number) obj).floatValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class t extends FunctionReferenceImpl implements Function2<L7.i, Float, Unit> {
        public t(Object obj) {
            super(2, obj, com.facebook.yoga.a.class, "setPosition", "setPosition(Lcom/facebook/yoga/YogaEdge;F)V", 0);
        }

        public final void a(L7.i iVar, float f) {
            ((com.facebook.yoga.a) ((CallableReference) this).receiver).Y(iVar, f);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((L7.i) obj, ((Number) obj2).floatValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class u extends FunctionReferenceImpl implements Function2<L7.i, Float, Unit> {
        public u(Object obj) {
            super(2, obj, com.facebook.yoga.a.class, "setPositionPercent", "setPositionPercent(Lcom/facebook/yoga/YogaEdge;F)V", 0);
        }

        public final void a(L7.i iVar, float f) {
            ((com.facebook.yoga.a) ((CallableReference) this).receiver).a0(iVar, f);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((L7.i) obj, ((Number) obj2).floatValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class v extends FunctionReferenceImpl implements Function1<L7.i, Unit> {
        public v(Object obj) {
            super(1, obj, com.facebook.yoga.a.class, "setPositionAuto", "setPositionAuto(Lcom/facebook/yoga/YogaEdge;)V", 0);
        }

        public final void a(L7.i iVar) {
            ((com.facebook.yoga.a) ((CallableReference) this).receiver).Z(iVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((L7.i) obj);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class w extends FunctionReferenceImpl implements Function2<L7.i, Float, Unit> {
        public w(Object obj) {
            super(2, obj, com.facebook.yoga.a.class, "setMargin", "setMargin(Lcom/facebook/yoga/YogaEdge;F)V", 0);
        }

        public final void a(L7.i iVar, float f) {
            ((com.facebook.yoga.a) ((CallableReference) this).receiver).J(iVar, f);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((L7.i) obj, ((Number) obj2).floatValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class x extends FunctionReferenceImpl implements Function2<L7.i, Float, Unit> {
        public x(Object obj) {
            super(2, obj, com.facebook.yoga.a.class, "setMarginPercent", "setMarginPercent(Lcom/facebook/yoga/YogaEdge;F)V", 0);
        }

        public final void a(L7.i iVar, float f) {
            ((com.facebook.yoga.a) ((CallableReference) this).receiver).L(iVar, f);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((L7.i) obj, ((Number) obj2).floatValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class y extends FunctionReferenceImpl implements Function1<L7.i, Unit> {
        public y(Object obj) {
            super(1, obj, com.facebook.yoga.a.class, "setMarginAuto", "setMarginAuto(Lcom/facebook/yoga/YogaEdge;)V", 0);
        }

        public final void a(L7.i iVar) {
            ((com.facebook.yoga.a) ((CallableReference) this).receiver).K(iVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((L7.i) obj);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: UniversalViewLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class z extends FunctionReferenceImpl implements Function2<L7.i, Float, Unit> {
        public z(Object obj) {
            super(2, obj, com.facebook.yoga.a.class, "setPadding", "setPadding(Lcom/facebook/yoga/YogaEdge;F)V", 0);
        }

        public final void a(L7.i iVar, float f) {
            ((com.facebook.yoga.a) ((CallableReference) this).receiver).W(iVar, f);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((L7.i) obj, ((Number) obj2).floatValue());
            return Unit.a;
        }
    }

    public /* synthetic */ o(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    public static final L7.c C(Context context) {
        return b.a.f(context);
    }

    public static final long F(o oVar, com.facebook.yoga.a aVar, float f2, L7.n nVar, float f3, L7.n nVar2) {
        View view = oVar.nodeViewMap.get(aVar);
        if (view == null) {
            return L7.o.a(0.0f, 0.0f);
        }
        Intrinsics.g(nVar);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) f2, oVar.I(nVar));
        Intrinsics.g(nVar2);
        view.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec((int) f3, oVar.I(nVar2)));
        return L7.o.a(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public static final long G(o oVar, com.facebook.yoga.a aVar, float f2, L7.n nVar, float f3, L7.n nVar2) {
        Object objG = aVar.g();
        float fA = oVar.A(objG instanceof UniversalViewData ? (UniversalViewData) objG : null);
        L7.n nVar3 = L7.n.EXACTLY;
        boolean z2 = false;
        boolean z3 = nVar == nVar3 && f2 > 0.0f;
        boolean z4 = nVar2 == nVar3 && f3 > 0.0f;
        L7.n nVar4 = L7.n.AT_MOST;
        boolean z5 = nVar == nVar4 && f2 > 0.0f;
        if (nVar2 == nVar4 && f3 > 0.0f) {
            z2 = true;
        }
        if (z3 && z4) {
            return L7.o.a(f2, f3);
        }
        if (z3) {
            float f4 = f2 / fA;
            return (!z2 || f4 <= f3) ? L7.o.a(f2, f4) : L7.o.a(fA * f3, f3);
        }
        if (z4) {
            float f5 = f3 * fA;
            return (!z5 || f5 <= f2) ? L7.o.a(f5, f3) : L7.o.a(f2, f2 / fA);
        }
        if (!z5 || !z2) {
            return z5 ? L7.o.a(f2, f2 / fA) : z2 ? L7.o.a(fA * f3, f3) : L7.o.a(0.0f, 0.0f);
        }
        float f6 = f3 * fA;
        return f6 <= f2 ? L7.o.a(f6, f3) : L7.o.a(f2, f2 / fA);
    }

    public static final Unit L(UniversalViewRenderState universalViewRenderState, UniversalViewData universalViewData, View view) {
        Intrinsics.j(view, "it");
        An.m clickDelegate = universalViewRenderState.getClickDelegate();
        UniversalContentData contentData = universalViewData.getContentData();
        clickDelegate.a(contentData != null ? contentData.getLink() : null, universalViewData.getValidCid(), universalViewData.getTid());
        return Unit.a;
    }

    private final L7.c getConfig() {
        return (L7.c) this.config.getValue();
    }

    public static final Unit p() {
        return Unit.a;
    }

    public static final Unit q() {
        return Unit.a;
    }

    public static final Unit r() {
        return Unit.a;
    }

    public static final Unit s() {
        return Unit.a;
    }

    public static final Unit t(L7.i iVar) {
        Intrinsics.j(iVar, "it");
        return Unit.a;
    }

    public static final Unit u(L7.i iVar, float f2) {
        Intrinsics.j(iVar, "<unused var>");
        return Unit.a;
    }

    public static final Unit v(L7.i iVar) {
        Intrinsics.j(iVar, "it");
        return Unit.a;
    }

    public static final boolean z(o oVar, View view) {
        return oVar.performLongClick();
    }

    public final float A(UniversalViewData data) {
        UniversalContentData contentData;
        UniversalLayoutData layoutData;
        Float aspectRatio;
        if (data != null && (layoutData = data.getLayoutData()) != null && (aspectRatio = layoutData.getAspectRatio()) != null) {
            if (aspectRatio.floatValue() <= 0.0f) {
                aspectRatio = null;
            }
            if (aspectRatio != null) {
                return aspectRatio.floatValue();
            }
        }
        if (data == null || (contentData = data.getContentData()) == null || contentData.getW() == null || contentData.getH() == null || contentData.getW().floatValue() <= 0.0f || contentData.getH().floatValue() <= 0.0f) {
            return 1.0f;
        }
        return contentData.getW().floatValue() / contentData.getH().floatValue();
    }

    public final void B() {
        Iterator<T> it = this.nodeViewMap.values().iterator();
        while (it.hasNext()) {
            FlexboxLayout flexboxLayout = (View) it.next();
            if (flexboxLayout instanceof An.w) {
                ((An.w) flexboxLayout).i();
            } else if (flexboxLayout instanceof An.f) {
                com.bumptech.glide.b.v(((An.f) flexboxLayout).getContext().getApplicationContext()).n(flexboxLayout);
            }
            flexboxLayout.setBackground(null);
            flexboxLayout.setOnClickListener(null);
            flexboxLayout.setOnLongClickListener(null);
        }
        while (this.rootYogaNode.f() > 0) {
            this.rootYogaNode.l(r0.f() - 1);
        }
        this.nodeViewMap.clear();
        removeAllViews();
    }

    public final void D(View view, int backgroundColor, float borderWidth, int borderColor, float radius) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(backgroundColor);
        gradientDrawable.setCornerRadius(radius * Resources.getSystem().getDisplayMetrics().density);
        int i2 = (int) (borderWidth * Resources.getSystem().getDisplayMetrics().density);
        if (i2 > 0) {
            gradientDrawable.setStroke(i2, borderColor);
        }
        view.setBackground(gradientDrawable);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final View E(String type) {
        String lowerCase = type.toLowerCase(Locale.ROOT);
        Intrinsics.i(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -2027490496:
                if (lowerCase.equals("shortform")) {
                    Context context = getContext();
                    Intrinsics.i(context, "getContext(...)");
                    return new v0(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
                }
                break;
            case -1837625960:
                if (lowerCase.equals("animatedimage")) {
                    Context context2 = getContext();
                    Intrinsics.i(context2, "getContext(...)");
                    return new C0521c(context2, null, 0, 6, null);
                }
                break;
            case -1377687758:
                if (lowerCase.equals("button")) {
                    Context context3 = getContext();
                    Intrinsics.i(context3, "getContext(...)");
                    return new TdSquareButton(context3, null, 0, 0, 14, null);
                }
                break;
            case -1354573786:
                if (lowerCase.equals("coupon")) {
                    Context context4 = getContext();
                    Intrinsics.i(context4, "getContext(...)");
                    return new An.t(context4, null, 0, 6, null);
                }
                break;
            case -1002924213:
                if (lowerCase.equals("textlist")) {
                    Context context5 = getContext();
                    Intrinsics.i(context5, "getContext(...)");
                    return new E(context5, null, 2, null);
                }
                break;
            case 3321844:
                if (lowerCase.equals("line")) {
                    Context context6 = getContext();
                    Intrinsics.i(context6, "getContext(...)");
                    return new An.y(context6);
                }
                break;
            case 3556653:
                if (lowerCase.equals("text")) {
                    Context context7 = getContext();
                    Intrinsics.i(context7, "getContext(...)");
                    return new An.C(context7, null, 0, 6, null);
                }
                break;
            case 3619493:
                if (lowerCase.equals("view")) {
                    Context context8 = getContext();
                    Intrinsics.i(context8, "getContext(...)");
                    return new RoundedFrameLayout(context8, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
                }
                break;
            case 3645340:
                if (lowerCase.equals("webp")) {
                    Context context9 = getContext();
                    Intrinsics.i(context9, "getContext(...)");
                    return new C0521c(context9, null, 0, 6, null);
                }
                break;
            case 100313435:
                if (lowerCase.equals("image")) {
                    Context context10 = getContext();
                    Intrinsics.i(context10, "getContext(...)");
                    return new An.w(context10, null, 0, 6, null);
                }
                break;
            case 178456500:
                if (lowerCase.equals("profilename")) {
                    Context context11 = getContext();
                    Intrinsics.i(context11, "getContext(...)");
                    return new An.C(context11, null, 0, 6, null);
                }
                break;
            case 359263952:
                if (lowerCase.equals("buttonlist")) {
                    Context context12 = getContext();
                    Intrinsics.i(context12, "getContext(...)");
                    return new An.f(context12, null, 0, 6, null);
                }
                break;
            case 1232912722:
                if (lowerCase.equals("profileimage")) {
                    Context context13 = getContext();
                    Intrinsics.i(context13, "getContext(...)");
                    return new An.A(context13, null, 0, 6, null);
                }
                break;
            case 1663450858:
                if (lowerCase.equals("chiplist")) {
                    Context context14 = getContext();
                    Intrinsics.i(context14, "getContext(...)");
                    return new An.l(context14, null, 0, 6, null);
                }
                break;
        }
        return new View(getContext());
    }

    public final void H(com.facebook.yoga.a node) {
        View view = this.nodeViewMap.get(node);
        if (view != null && view != this) {
            view.layout(wx0.b.e(node.j()), wx0.b.e(node.k()), wx0.b.e(node.j() + node.i()), wx0.b.e(node.k() + node.h()));
        }
        int iF = node.f();
        for (int i2 = 0; i2 < iF; i2++) {
            com.facebook.yoga.a aVarE = node.e(i2);
            if (aVarE != null) {
                H(aVarE);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final int I(L7.n mode) throws NoWhenBranchMatchedException {
        int i2 = C3192b.b[mode.ordinal()];
        if (i2 == 1) {
            return 1073741824;
        }
        if (i2 == 2) {
            return Integer.MIN_VALUE;
        }
        if (i2 == 3) {
            return 0;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void J(UniversalViewData viewData, An.m clickDelegate, UniversalExtraData extra) {
        Intrinsics.j(viewData, "viewData");
        Intrinsics.j(clickDelegate, "clickDelegate");
        this.lastViewData = viewData;
        this.lastClickDelegate = clickDelegate;
        this.lastExtra = extra;
        K(viewData, new UniversalViewRenderState(clickDelegate, extra));
    }

    public final void K(final UniversalViewData viewData, final UniversalViewRenderState state) {
        B();
        com.facebook.yoga.a aVar = this.rootYogaNode;
        Intrinsics.i(aVar, "rootYogaNode");
        y(viewData, aVar, null, state);
        requestLayout();
        s50.h.m(this, 0L, new Function1() { // from class: sn.h
            public final Object invoke(Object obj) {
                return o.L(state, viewData, (View) obj);
            }
        }, 1, (Object) null);
    }

    public final void m(Function2<? super L7.i, ? super Float, Unit> point, Function2<? super L7.i, ? super Float, Unit> percent, Function1<? super L7.i, Unit> auto, Map<L7.i, ? extends L7.u> edges) {
        for (Map.Entry<L7.i, ? extends L7.u> entry : edges.entrySet()) {
            L7.i key = entry.getKey();
            L7.u value = entry.getValue();
            L7.t tVar = value.b;
            int i2 = tVar == null ? -1 : C3192b.a[tVar.ordinal()];
            if (i2 == 1) {
                point.invoke(key, Float.valueOf(value.a * Resources.getSystem().getDisplayMetrics().density));
            } else if (i2 == 2) {
                percent.invoke(key, Float.valueOf(value.a));
            } else if (i2 == 3) {
                auto.invoke(key);
            }
        }
    }

    public final void n(Function2<? super L7.k, ? super Float, Unit> point, Function2<? super L7.k, ? super Float, Unit> percent, Map<L7.k, ? extends L7.u> edges) {
        for (Map.Entry<L7.k, ? extends L7.u> entry : edges.entrySet()) {
            L7.k key = entry.getKey();
            L7.u value = entry.getValue();
            L7.t tVar = value.b;
            int i2 = tVar == null ? -1 : C3192b.a[tVar.ordinal()];
            if (i2 == 1) {
                point.invoke(key, Float.valueOf(value.a * Resources.getSystem().getDisplayMetrics().density));
            } else if (i2 == 2) {
                percent.invoke(key, Float.valueOf(value.a));
            }
        }
    }

    public final void o(com.facebook.yoga.a node, UniversalViewData data) {
        UniversalLayoutData layoutData = data.getLayoutData();
        L7.g direction = layoutData.getDirection();
        if (direction != null) {
            node.t(direction);
        }
        L7.j flexDirection = layoutData.getFlexDirection();
        if (flexDirection != null) {
            node.z(flexDirection);
        }
        L7.l justifyContent = layoutData.getJustifyContent();
        if (justifyContent != null) {
            node.I(justifyContent);
        }
        L7.a alignItems = layoutData.getAlignItems();
        if (alignItems != null) {
            node.n(alignItems);
        }
        L7.a alignSelf = layoutData.getAlignSelf();
        if (alignSelf != null) {
            node.o(alignSelf);
        }
        L7.a alignContent = layoutData.getAlignContent();
        if (alignContent != null) {
            node.m(alignContent);
        }
        L7.h display = layoutData.getDisplay();
        if (display != null) {
            node.u(display);
        }
        Float flex = layoutData.getFlex();
        if (flex != null) {
            node.v(flex.floatValue());
        }
        Float flexGrow = layoutData.getFlexGrow();
        if (flexGrow != null) {
            node.B(flexGrow.floatValue());
        }
        Float flexShrink = layoutData.getFlexShrink();
        if (flexShrink != null) {
            node.C(flexShrink.floatValue());
        }
        L7.u flexBasis = layoutData.getFlexBasis();
        if (flexBasis != null) {
            x(new C3193c(node), new C3194d(node), new e(node), flexBasis);
        }
        L7.v flexWrap = layoutData.getFlexWrap();
        if (flexWrap != null) {
            node.g0(flexWrap);
        }
        L7.r overflow = layoutData.getOverflow();
        if (overflow != null) {
            node.V(overflow);
        }
        String width = layoutData.getWidth();
        Float widthPercent = layoutData.getWidthPercent();
        Boolean widthAuto = layoutData.getWidthAuto();
        UniversalStyleData style = layoutData.getStyle();
        L7.u uVarS = vn.c.s(width, widthPercent, widthAuto, style != null ? Float.valueOf(style.getMaxRatio()) : null);
        if (uVarS != null) {
            boolean z2 = true;
            boolean z3 = false;
            boolean z4 = uVarS.b == L7.t.PERCENT && uVarS.a == 100.0f;
            Map<L7.i, L7.u> mapX = layoutData.x();
            if (mapX != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<L7.i, L7.u> entry : mapX.entrySet()) {
                    L7.i key = entry.getKey();
                    if (key == L7.i.LEFT || key == L7.i.RIGHT) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                if (linkedHashMap.isEmpty()) {
                    z2 = false;
                    z3 = z2;
                } else {
                    Iterator it = linkedHashMap.entrySet().iterator();
                    while (it.hasNext()) {
                        L7.u uVar = (L7.u) ((Map.Entry) it.next()).getValue();
                        if (uVar.b == L7.t.POINT && uVar.a > 0.0f) {
                            break;
                        }
                    }
                    z2 = false;
                    z3 = z2;
                }
            }
            if (z4 && z3) {
                node.o(L7.a.STRETCH);
            } else {
                x(new f(node), new g(node), new h(node), uVarS);
            }
        }
        String height = layoutData.getHeight();
        Float heightPercent = layoutData.getHeightPercent();
        Boolean heightAuto = layoutData.getHeightAuto();
        UniversalStyleData style2 = layoutData.getStyle();
        L7.u uVarS2 = vn.c.s(height, heightPercent, heightAuto, style2 != null ? Float.valueOf(style2.getMaxRatio()) : null);
        if (uVarS2 != null) {
            x(new i(node), new j(node), new k(node), uVarS2);
        }
        L7.u minWidth = layoutData.getMinWidth();
        if (minWidth != null) {
            x(new l(node), new m(node), new Function0() { // from class: sn.j
                public final Object invoke() {
                    return o.p();
                }
            }, minWidth);
        }
        L7.u minHeight = layoutData.getMinHeight();
        if (minHeight != null) {
            x(new n(node), new C0486o(node), new Function0() { // from class: sn.k
                public final Object invoke() {
                    return o.q();
                }
            }, minHeight);
        }
        L7.u maxWidth = layoutData.getMaxWidth();
        if (maxWidth != null) {
            x(new p(node), new q(node), new Function0() { // from class: sn.l
                public final Object invoke() {
                    return o.r();
                }
            }, maxWidth);
        }
        L7.u maxHeight = layoutData.getMaxHeight();
        if (maxHeight != null) {
            x(new r(node), new s(node), new Function0() { // from class: sn.m
                public final Object invoke() {
                    return o.s();
                }
            }, maxHeight);
        }
        Float aspectRatio = layoutData.getAspectRatio();
        if (aspectRatio != null) {
            Float f2 = aspectRatio.floatValue() > 0.0f ? aspectRatio : null;
            if (f2 != null) {
                node.p(f2.floatValue());
            }
        }
        L7.s positionType = layoutData.getPositionType();
        if (positionType != null) {
            node.c0(positionType);
        }
        Map<L7.i, L7.u> mapE = layoutData.E();
        if (mapE != null) {
            m(new t(node), new u(node), new v(node), mapE);
        }
        Map<L7.i, L7.u> mapX2 = layoutData.x();
        if (mapX2 != null) {
            m(new w(node), new x(node), new y(node), mapX2);
        }
        Map<L7.i, L7.u> mapD = layoutData.D();
        if (mapD != null) {
            m(new z(node), new A(node), new Function1() { // from class: sn.n
                public final Object invoke(Object obj) {
                    return o.t((L7.i) obj);
                }
            }, mapD);
        }
        Map<L7.i, L7.u> mapG = layoutData.g();
        if (mapG != null) {
            m(new B(node), new Function2() { // from class: sn.d
                public final Object invoke(Object obj, Object obj2) {
                    return o.u((L7.i) obj, ((Float) obj2).floatValue());
                }
            }, new Function1() { // from class: sn.e
                public final Object invoke(Object obj) {
                    return o.v((L7.i) obj);
                }
            }, mapG);
        }
        Map<L7.k, L7.u> mapR = layoutData.r();
        if (mapR != null) {
            n(new C(node), new D(node), mapR);
        }
        L7.b boxSizing = layoutData.getBoxSizing();
        if (boxSizing != null) {
            node.r(boxSizing);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l2, int t2, int r2, int b) {
        com.facebook.yoga.a aVar = this.rootYogaNode;
        Intrinsics.i(aVar, "rootYogaNode");
        H(aVar);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        this.rootYogaNode.c(View.MeasureSpec.getMode(widthMeasureSpec) == 1073741824 ? size : Float.NaN, View.MeasureSpec.getMode(heightMeasureSpec) == 1073741824 ? View.MeasureSpec.getSize(heightMeasureSpec) : Float.NaN);
        for (Map.Entry<com.facebook.yoga.a, View> entry : this.nodeViewMap.entrySet()) {
            com.facebook.yoga.a key = entry.getKey();
            View value = entry.getValue();
            int iE = wx0.b.e(key.i());
            int iE2 = wx0.b.e(key.h());
            if (value instanceof sn.q) {
                value.measure(View.MeasureSpec.makeMeasureSpec(iE, 1073741824), View.MeasureSpec.makeMeasureSpec(iE2, 1073741824));
            }
        }
        int i2 = (int) this.rootYogaNode.i();
        int iH = (int) this.rootYogaNode.h();
        if (i2 > 0 && iH > 0) {
            setMeasuredDimension(i2, iH);
            return;
        }
        InterfaceC3191a interfaceC3191a = this.errorListener;
        if (interfaceC3191a != null) {
            interfaceC3191a.C();
        }
        setMeasuredDimension(0, 0);
    }

    public final void setErrorListener(InterfaceC3191a listener) {
        Intrinsics.j(listener, "listener");
        this.errorListener = listener;
    }

    public final void w(View view, com.facebook.yoga.a node, UniversalViewData data) {
        View view2;
        UniversalStyleData style = data.getLayoutData().getStyle();
        if (style != null) {
            view.setAlpha(kotlin.ranges.b.q(style.getOpacity(), 0.0f, 1.0f));
        }
        float f2 = (style != null ? style.getBorderColor() : null) != null ? 1.0f : 0.0f;
        un.b bVar = un.b.a;
        Float fB = bVar.b(getContext(), style != null ? style.getRadius() : null);
        float fFloatValue = fB != null ? fB.floatValue() : 0.0f;
        if (f2 > 0.0f || fFloatValue > 0.0f) {
            Context context = getContext();
            Intrinsics.i(context, "getContext(...)");
            Integer numA = bVar.a(context, style != null ? style.getBackgroundColor() : null);
            int iIntValue = numA != null ? numA.intValue() : 0;
            Context context2 = getContext();
            Intrinsics.i(context2, "getContext(...)");
            Integer numA2 = bVar.a(context2, style != null ? style.getBorderColor() : null);
            view2 = view;
            D(view2, iIntValue, f2, numA2 != null ? numA2.intValue() : 0, fFloatValue);
        } else {
            Context context3 = getContext();
            Intrinsics.i(context3, "getContext(...)");
            Integer numA3 = bVar.a(context3, style != null ? style.getBackgroundColor() : null);
            if (numA3 != null) {
                view.setBackgroundColor(numA3.intValue());
            } else {
                view.setBackground(null);
            }
            view2 = view;
        }
        if (!(view2 instanceof RoundedFrameLayout)) {
            view2.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
            view2.setClipToOutline(fFloatValue > 0.0f);
        } else {
            if (fFloatValue <= 0.0f) {
                ((RoundedFrameLayout) view2).setRoundEnabled(false);
                return;
            }
            RoundedFrameLayout roundedFrameLayout = (RoundedFrameLayout) view2;
            roundedFrameLayout.setRoundEnabled(true);
            roundedFrameLayout.setRadius((int) (fFloatValue * Resources.getSystem().getDisplayMetrics().density));
        }
    }

    public final void x(Function1<? super Float, Unit> point, Function1<? super Float, Unit> percent, Function0<Unit> auto, L7.u value) {
        L7.t tVar = value.b;
        int i2 = tVar == null ? -1 : C3192b.a[tVar.ordinal()];
        if (i2 == 1) {
            point.invoke(Float.valueOf(value.a * Resources.getSystem().getDisplayMetrics().density));
        } else if (i2 == 2) {
            percent.invoke(Float.valueOf(value.a));
        } else {
            if (i2 != 3) {
                return;
            }
            auto.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0, types: [sn.o] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [android.view.ViewGroup] */
    public final void y(UniversalViewData elementData, com.facebook.yoga.a parentNode, UniversalLinkData linkData, UniversalViewRenderState state) {
        UniversalLinkData link;
        UniversalContentData contentData = elementData.getContentData();
        if (contentData != null && (link = contentData.getLink()) != null) {
            linkData = link;
        }
        com.facebook.yoga.a aVarA = L7.p.a(getConfig());
        aVarA.s(elementData);
        ?? E = E(elementData.getLayoutData().getType());
        this.nodeViewMap.put(aVarA, (View) E);
        parentNode.b(aVarA, parentNode.f());
        View view = this.nodeViewMap.get(parentNode);
        ?? r6 = view instanceof ViewGroup ? (ViewGroup) view : 0;
        if (r6 == 0) {
            r6 = this;
        }
        r6.addView(E, new ViewGroup.LayoutParams(-2, -2));
        Intrinsics.g(aVarA);
        o(aVarA, elementData);
        w(E, aVarA, elementData);
        if (E instanceof sn.q) {
            boolean zE = ((sn.q) E).e(elementData, state, linkData);
            E.setVisibility(!zE ? 8 : 0);
            if (!zE) {
                aVarA.u(L7.h.NONE);
                return;
            }
            E.setOnLongClickListener(new View.OnLongClickListener() { // from class: sn.i
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    return o.z(this.C, view2);
                }
            });
        }
        List<UniversalViewData> listC = elementData.c();
        if (listC == null || listC.isEmpty()) {
            aVarA.Q(E instanceof An.w ? this.imageMeasureFunction : this.defaultMeasureFunction);
            aVarA.d();
        } else {
            Iterator it = elementData.c().iterator();
            while (it.hasNext()) {
                y((UniversalViewData) it.next(), aVarA, linkData, state);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public o(final Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.j(context, "context");
        this.config = LazyKt__LazyJVMKt.b(new Function0() { // from class: sn.c
            public final Object invoke() {
                return o.C(context);
            }
        });
        this.rootYogaNode = L7.p.a(getConfig());
        this.nodeViewMap = new LinkedHashMap();
        this.defaultMeasureFunction = new L7.m() { // from class: sn.f
            public final long a(com.facebook.yoga.a aVar, float f2, L7.n nVar, float f3, L7.n nVar2) {
                return o.F(this.a, aVar, f2, nVar, f3, nVar2);
            }
        };
        this.imageMeasureFunction = new L7.m() { // from class: sn.g
            public final long a(com.facebook.yoga.a aVar, float f2, L7.n nVar, float f3, L7.n nVar2) {
                return o.G(this.a, aVar, f2, nVar, f3, nVar2);
            }
        };
    }
}
