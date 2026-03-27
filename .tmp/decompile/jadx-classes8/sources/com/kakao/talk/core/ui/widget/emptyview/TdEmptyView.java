package com.kakao.talk.core.ui.widget.emptyview;

import IZ.a2;
import S2.j;
import S2.k;
import S2.l;
import S2.q;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButton;
import com.kakao.talk.activity.i;
import com.kakao.talk.core.ui.widget.ColorMode;
import com.kakao.talk.core.ui.widget.a;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;
import com.kakao.talk.theme.widget.ThemeImageButton;
import com.kakao.talk.theme.widget.ThemeTextView;
import h3.C3035a;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nr.C;
import ry0.AbstractC3096b;
import ry0.AbstractC3097c;
import s50.h;

/* JADX INFO: compiled from: TdEmptyView.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001UB1\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u000fJ\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u0018\u001a\u00020\r2\b\b\u0001\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\r2\b\b\u0001\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\rH\u0014¢\u0006\u0004\b\u001d\u0010\u000fJ\u000f\u0010\u001e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u001e\u0010\u000fJ\u0019\u0010!\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\r2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\r2\u0006\u0010'\u001a\u00020\u0016¢\u0006\u0004\b(\u0010\u0019J\u0017\u0010(\u001a\u00020\r2\b\b\u0001\u0010)\u001a\u00020\b¢\u0006\u0004\b(\u0010\u001bJ\u0015\u0010+\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u0016¢\u0006\u0004\b+\u0010\u0019J\u0017\u0010+\u001a\u00020\r2\b\b\u0001\u0010,\u001a\u00020\b¢\u0006\u0004\b+\u0010\u001bJ\u0015\u0010.\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u0016¢\u0006\u0004\b.\u0010\u0019J\u0017\u0010.\u001a\u00020\r2\b\b\u0001\u0010/\u001a\u00020\b¢\u0006\u0004\b.\u0010\u001bJ!\u00103\u001a\u00020\r2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\r00¢\u0006\u0004\b3\u00104J!\u00105\u001a\u00020\r2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\r00¢\u0006\u0004\b5\u00104J+\u00106\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00162\u0014\b\u0002\u00102\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\r00¢\u0006\u0004\b6\u00107J-\u00108\u001a\u00020\r2\b\b\u0001\u0010\u001a\u001a\u00020\b2\u0014\b\u0002\u00102\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\r00¢\u0006\u0004\b8\u00109J+\u0010:\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00162\u0014\b\u0002\u00102\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\r00¢\u0006\u0004\b:\u00107J-\u0010;\u001a\u00020\r2\b\b\u0001\u0010\u001a\u001a\u00020\b2\u0014\b\u0002\u00102\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\r00¢\u0006\u0004\b;\u00109J-\u0010>\u001a\u00020\r2\b\b\u0002\u0010=\u001a\u00020<2\u0014\b\u0002\u00102\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\r00¢\u0006\u0004\b>\u0010?J\u0015\u0010@\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b@\u0010\u0013R\u001a\u0010E\u001a\u00020A8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010K\u001a\u00020F8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u001a\u0010Q\u001a\u00020L8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u0014\u0010T\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010S¨\u0006V"}, d2 = {"Lcom/kakao/talk/core/ui/widget/emptyview/TdEmptyView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/kakao/talk/core/ui/widget/a;", "", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "U", "()V", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "V", "(Lcom/kakao/talk/core/ui/widget/ColorMode;)V", "C", "B", "", "buttonText", "setYellowButtonText", "(Ljava/lang/String;)V", "buttonTextRes", "(I)V", "setGrayButtonText", "onAttachedToWindow", "onDetachedFromWindow", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Lcom/kakao/talk/core/ui/widget/emptyview/TdEmptyView$a;", "emptyImageType", "setEmptyImage", "(Lcom/kakao/talk/core/ui/widget/emptyview/TdEmptyView$a;)V", "title", "setTitleText", "titleRes", "description", "setDescriptionText", "descriptionRes", "importantDescription", "setImportantDescriptionText", "importantDescriptionRes", "Lkotlin/Function1;", "Landroid/view/View;", "onClick", "setOnClickYellowButton", "(Lkotlin/jvm/functions/Function1;)V", "setOnClickGrayButton", "R", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "P", "(ILkotlin/jvm/functions/Function1;)V", "G", "F", "", "enable", "J", "(ZLkotlin/jvm/functions/Function1;)V", "setColorMode", "Lqr/b;", "Lqr/b;", "getColorModeDelegate", "()Lqr/b;", "colorModeDelegate", "Lqr/c;", "D", "Lqr/c;", "getCustomThemeDelegate", "()Lqr/c;", "customThemeDelegate", "Lor/a;", "E", "Lor/a;", "getTdDebugOverlayDelegator", "()Lor/a;", "tdDebugOverlayDelegator", "Lnr/C;", "Lnr/C;", "binding", "a", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"CustomViewStyleable"})
public final class TdEmptyView extends ConstraintLayout implements com.kakao.talk.core.ui.widget.a {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final AbstractC3096b colorModeDelegate;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final AbstractC3097c customThemeDelegate;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final C3035a tdDebugOverlayDelegator;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final C binding;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: TdEmptyView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0013\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/kakao/talk/core/ui/widget/emptyview/TdEmptyView$a;", "", "", "imageRes", "<init>", "(Ljava/lang/String;II)V", "I", "getImageRes", "()I", "Companion", "a", "NONE", "COMMON_EMPTY_01", "COMMON_EMPTY_02", "COMMON_EMPTY_03", "COMMON_EMPTY_04", "COMMON_EMPTY_09", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a COMMON_EMPTY_01;
        public static final a COMMON_EMPTY_02;
        public static final a COMMON_EMPTY_03;
        public static final a COMMON_EMPTY_04;
        public static final a COMMON_EMPTY_09;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        public static final a NONE;
        private final int imageRes;

        /* JADX INFO: renamed from: com.kakao.talk.core.ui.widget.emptyview.TdEmptyView$a$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: TdEmptyView.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/talk/core/ui/widget/emptyview/TdEmptyView$a$a;", "", "<init>", "()V", "", "Lcom/kakao/talk/core/ui/widget/emptyview/TdEmptyView$a;", "a", "(I)Lcom/kakao/talk/core/ui/widget/emptyview/TdEmptyView$a;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final a a(int i) {
                Object next;
                Iterator it = a.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((a) next).ordinal() == i) {
                        break;
                    }
                }
                a aVar = (a) next;
                return aVar == null ? a.NONE : aVar;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ a[] $values() {
            return new a[]{NONE, COMMON_EMPTY_01, COMMON_EMPTY_02, COMMON_EMPTY_03, COMMON_EMPTY_04, COMMON_EMPTY_09};
        }

        static {
            int i = l.r;
            NONE = new a("NONE", 0, i);
            COMMON_EMPTY_01 = new a("COMMON_EMPTY_01", 1, i);
            COMMON_EMPTY_02 = new a("COMMON_EMPTY_02", 2, l.o);
            COMMON_EMPTY_03 = new a("COMMON_EMPTY_03", 3, l.q);
            COMMON_EMPTY_04 = new a("COMMON_EMPTY_04", 4, l.p);
            COMMON_EMPTY_09 = new a("COMMON_EMPTY_09", 5, l.s);
            a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = EnumEntriesKt.a(aVarArr$values);
            INSTANCE = new Companion(null);
        }

        private a(String str, int i, int i2) {
            this.imageRes = i2;
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        public final int getImageRes() {
            return this.imageRes;
        }
    }

    /* JADX INFO: compiled from: TdEmptyView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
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

    /* JADX INFO: compiled from: TdEmptyView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/talk/core/ui/widget/emptyview/TdEmptyView$c", "Lqr/b;", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "", "onColorModeUpdated", "(Lcom/kakao/talk/core/ui/widget/ColorMode;)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends AbstractC3096b {
        public c() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // ry0.AbstractC3096b
        public void onColorModeUpdated(ColorMode colorMode) throws NoWhenBranchMatchedException {
            Intrinsics.j(colorMode, "colorMode");
            TdEmptyView.this.V(colorMode);
            TdEmptyView.this.C(colorMode);
        }
    }

    /* JADX INFO: compiled from: TdEmptyView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/talk/core/ui/widget/emptyview/TdEmptyView$d", "Lqr/c;", "", "isAllowed", "", "onUpdated", "(Z)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends AbstractC3097c {
        public d() {
        }

        @Override // ry0.AbstractC3097c
        public void onUpdated(boolean isAllowed) {
            TdEmptyView.this.B();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TdEmptyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void H(TdEmptyView tdEmptyView, String str, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: vr.c
                public final Object invoke(Object obj2) {
                    return TdEmptyView.I((View) obj2);
                }
            };
        }
        tdEmptyView.G(str, function1);
    }

    public static final Unit I(View view) {
        Intrinsics.j(view, "it");
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void L(TdEmptyView tdEmptyView, boolean z, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: vr.a
                public final Object invoke(Object obj2) {
                    return TdEmptyView.M((View) obj2);
                }
            };
        }
        tdEmptyView.J(z, function1);
    }

    public static final Unit M(View view) {
        Intrinsics.j(view, "it");
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void S(TdEmptyView tdEmptyView, String str, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: vr.b
                public final Object invoke(Object obj2) {
                    return TdEmptyView.T((View) obj2);
                }
            };
        }
        tdEmptyView.R(str, function1);
    }

    public static final Unit T(View view) {
        Intrinsics.j(view, "it");
        return Unit.a;
    }

    private final void setGrayButtonText(String buttonText) {
        MaterialButton materialButton = this.binding.b;
        Intrinsics.i(materialButton, "btnGray");
        h.p(materialButton, buttonText.length() > 0);
        this.binding.b.setText(buttonText);
    }

    private final void setYellowButtonText(String buttonText) {
        MaterialButton materialButton = this.binding.d;
        Intrinsics.i(materialButton, "btnYellow");
        h.p(materialButton, buttonText.length() > 0);
        this.binding.d.setText(buttonText);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B() {
        if (getCustomThemeDelegate().getIsCustomThemeAllowed()) {
            Context context = getContext();
            Intrinsics.i(context, "getContext(...)");
            a2.a aVar = a2.m;
            if (E(context, aVar.c())) {
                ThemeTextView themeTextView = this.binding.j;
                a2 a2VarC = aVar.c();
                Context context2 = getContext();
                Intrinsics.i(context2, "getContext(...)");
                int i = m00.b.l;
                themeTextView.setTextColor(a2.B(a2VarC, context2, i, 0, (i.a) null, 12, (Object) null));
                ThemeTextView themeTextView2 = this.binding.h;
                a2 a2VarC2 = aVar.c();
                Context context3 = getContext();
                Intrinsics.i(context3, "getContext(...)");
                int i2 = m00.b.g;
                themeTextView2.setTextColor(a2.B(a2VarC2, context3, i2, 0, (i.a) null, 12, (Object) null));
                ThemeTextView themeTextView3 = this.binding.i;
                a2 a2VarC3 = aVar.c();
                Context context4 = getContext();
                Intrinsics.i(context4, "getContext(...)");
                themeTextView3.setTextColor(a2.B(a2VarC3, context4, i2, 0, (i.a) null, 12, (Object) null));
                a2 a2VarC4 = aVar.c();
                Context context5 = getContext();
                Intrinsics.i(context5, "getContext(...)");
                Drawable drawableJ = a2.J(a2VarC4, context5, l.n, 0, (i.a) null, false, 28, (Object) null);
                if (drawableJ != null) {
                    drawableJ.setAlpha(20);
                }
                this.binding.g.setBackgroundDrawable(drawableJ);
                a2 a2VarC5 = aVar.c();
                Context context6 = getContext();
                Intrinsics.i(context6, "getContext(...)");
                Drawable drawableJ2 = a2.J(a2VarC5, context6, l.R, 0, (i.a) null, false, 28, (Object) null);
                if (drawableJ2 != null) {
                    drawableJ2.setAlpha(31);
                }
                this.binding.c.setBackgroundDrawable(drawableJ2);
                ThemeImageButton themeImageButton = this.binding.c;
                a2 a2VarC6 = aVar.c();
                Context context7 = getContext();
                Intrinsics.i(context7, "getContext(...)");
                themeImageButton.setImageTintList(a2.F(a2VarC6, context7, i, 0, (i.a) null, 12, (Object) null));
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void C(ColorMode colorMode) throws NoWhenBranchMatchedException {
        int i;
        int i2;
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        int i3 = j.l0;
        int iB = S2.b.b(context, i3, colorMode);
        Context context2 = getContext();
        Intrinsics.i(context2, "getContext(...)");
        int iB2 = S2.b.b(context2, j.i0, colorMode);
        this.binding.j.setTextColor(iB);
        this.binding.h.setTextColor(iB2);
        Context context3 = getContext();
        Intrinsics.i(context3, "getContext(...)");
        int iB3 = S2.b.b(context3, j.k0, colorMode);
        int[] iArr = b.a;
        int i4 = iArr[colorMode.ordinal()];
        if (i4 == 1) {
            i = l.k;
        } else if (i4 == 2) {
            i = l.l;
        } else {
            if (i4 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i = l.m;
        }
        this.binding.i.setTextColor(iB3);
        this.binding.g.setBackgroundResource(i);
        int i5 = iArr[colorMode.ordinal()];
        if (i5 == 1) {
            i2 = l.O;
        } else if (i5 == 2) {
            i2 = l.P;
        } else {
            if (i5 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = l.Q;
        }
        Context context4 = getContext();
        Intrinsics.i(context4, "getContext(...)");
        int iB4 = S2.b.b(context4, i3, colorMode);
        this.binding.c.setBackgroundResource(i2);
        this.binding.c.setImageTintList(ColorStateList.valueOf(iB4));
    }

    public boolean E(Context context, a2 a2Var) {
        return a.C0284a.a(this, context, a2Var);
    }

    public final void F(int buttonTextRes, Function1<? super View, Unit> onClick) {
        Intrinsics.j(onClick, "onClick");
        setGrayButtonText(buttonTextRes);
        setOnClickGrayButton(onClick);
    }

    public final void G(String buttonText, Function1<? super View, Unit> onClick) {
        Intrinsics.j(buttonText, "buttonText");
        Intrinsics.j(onClick, "onClick");
        setGrayButtonText(buttonText);
        setOnClickGrayButton(onClick);
    }

    public final void J(boolean enable, Function1<? super View, Unit> onClick) {
        Intrinsics.j(onClick, "onClick");
        ThemeImageButton themeImageButton = this.binding.c;
        Intrinsics.g(themeImageButton);
        h.p(themeImageButton, enable);
        h.m(themeImageButton, 0L, onClick, 1, (Object) null);
    }

    public final void P(int buttonTextRes, Function1<? super View, Unit> onClick) {
        Intrinsics.j(onClick, "onClick");
        setYellowButtonText(buttonTextRes);
        setOnClickYellowButton(onClick);
    }

    public final void R(String buttonText, Function1<? super View, Unit> onClick) {
        Intrinsics.j(buttonText, "buttonText");
        Intrinsics.j(onClick, "onClick");
        setYellowButtonText(buttonText);
        setOnClickYellowButton(onClick);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void U() {
        this.binding.d.setMinWidth(getContext().getResources().getDimensionPixelSize(k.k));
    }

    public final void V(ColorMode colorMode) {
        this.binding.d.setColorMode(colorMode);
        this.binding.b.setColorMode(colorMode);
    }

    @Override // com.kakao.talk.core.ui.widget.a
    public AbstractC3096b getColorModeDelegate() {
        return this.colorModeDelegate;
    }

    public AbstractC3097c getCustomThemeDelegate() {
        return this.customThemeDelegate;
    }

    public C3035a getTdDebugOverlayDelegator() {
        return this.tdDebugOverlayDelegator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onConfigurationChanged(Configuration newConfig) {
        super/*android.view.View*/.onConfigurationChanged(newConfig);
        ImageView imageView = this.binding.e;
        Intrinsics.i(imageView, "ivEmptyImage");
        boolean z = false;
        if (newConfig != null && newConfig.orientation == 2) {
            z = true;
        }
        h.p(imageView, !z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDetachedFromWindow() {
        super/*android.view.View*/.onDetachedFromWindow();
    }

    public final void setColorMode(ColorMode colorMode) {
        Intrinsics.j(colorMode, "colorMode");
        getColorModeDelegate().updateColorMode(colorMode, true);
    }

    public final void setDescriptionText(String description) {
        Intrinsics.j(description, "description");
        ThemeTextView themeTextView = this.binding.h;
        Intrinsics.i(themeTextView, "tvDescription");
        h.p(themeTextView, description.length() > 0);
        this.binding.h.setText(description);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setEmptyImage(a emptyImageType) {
        Intrinsics.j(emptyImageType, "emptyImageType");
        if (emptyImageType == a.NONE || getContext().getResources().getConfiguration().orientation == 2) {
            ImageView imageView = this.binding.e;
            Intrinsics.i(imageView, "ivEmptyImage");
            h.p(imageView, false);
        } else {
            ImageView imageView2 = this.binding.e;
            Intrinsics.i(imageView2, "ivEmptyImage");
            h.p(imageView2, true);
            this.binding.e.setImageResource(emptyImageType.getImageRes());
        }
    }

    public final void setImportantDescriptionText(String importantDescription) {
        Intrinsics.j(importantDescription, "importantDescription");
        boolean z = importantDescription.length() > 0;
        ThemeConstraintLayout themeConstraintLayout = this.binding.g;
        Intrinsics.i(themeConstraintLayout, "layoutImportantDescription");
        h.p(themeConstraintLayout, z);
        ThemeTextView themeTextView = this.binding.i;
        Intrinsics.i(themeTextView, "tvImportantDescription");
        h.p(themeTextView, z);
        this.binding.i.setText(importantDescription);
    }

    public final void setOnClickGrayButton(Function1<? super View, Unit> onClick) {
        Intrinsics.j(onClick, "onClick");
        MaterialButton materialButton = this.binding.b;
        Intrinsics.i(materialButton, "btnGray");
        h.m(materialButton, 0L, onClick, 1, (Object) null);
    }

    public final void setOnClickYellowButton(Function1<? super View, Unit> onClick) {
        Intrinsics.j(onClick, "onClick");
        MaterialButton materialButton = this.binding.d;
        Intrinsics.i(materialButton, "btnYellow");
        h.m(materialButton, 0L, onClick, 1, (Object) null);
    }

    public final void setTitleText(String title) {
        Intrinsics.j(title, "title");
        ThemeTextView themeTextView = this.binding.j;
        Intrinsics.i(themeTextView, "tvTitle");
        h.p(themeTextView, title.length() > 0);
        this.binding.j.setText(title);
    }

    public /* synthetic */ TdEmptyView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public TdEmptyView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.j(context, "context");
        this.colorModeDelegate = new c();
        this.customThemeDelegate = new d();
        this.tdDebugOverlayDelegator = new C3035a(null, 1, null);
        C c2 = C.c(LayoutInflater.from(context), this, true);
        Intrinsics.i(c2, "inflate(...)");
        this.binding = c2;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{S2.i.b});
        int i3 = typedArrayObtainStyledAttributes.getInt(0, ColorMode.DayNight.ordinal());
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, q.v, i, i2);
        ColorMode colorModeA = ColorMode.INSTANCE.a(typedArrayObtainStyledAttributes2.getInt(q.w, i3));
        AbstractC3097c.setCustomThemeAllow$default(getCustomThemeDelegate(), typedArrayObtainStyledAttributes2.getBoolean(q.x, true), false, 2, null);
        typedArrayObtainStyledAttributes2.recycle();
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, q.j0, i, i2);
        a aVarA = a.INSTANCE.a(typedArrayObtainStyledAttributes3.getInt(q.l0, 0));
        String string = typedArrayObtainStyledAttributes3.getString(q.p0);
        string = string == null ? "" : string;
        String string2 = typedArrayObtainStyledAttributes3.getString(q.k0);
        string2 = string2 == null ? "" : string2;
        String string3 = typedArrayObtainStyledAttributes3.getString(q.o0);
        string3 = string3 == null ? "" : string3;
        String string4 = typedArrayObtainStyledAttributes3.getString(q.q0);
        string4 = string4 == null ? "" : string4;
        String string5 = typedArrayObtainStyledAttributes3.getString(q.n0);
        String str = string5 != null ? string5 : "";
        boolean z = typedArrayObtainStyledAttributes3.getBoolean(q.m0, false);
        typedArrayObtainStyledAttributes3.recycle();
        setColorMode(colorModeA);
        U();
        B();
        setEmptyImage(aVarA);
        setTitleText(string);
        setDescriptionText(string2);
        setImportantDescriptionText(string3);
        setYellowButtonText(string4);
        setGrayButtonText(str);
        L(this, z, null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setGrayButtonText(int buttonTextRes) {
        CharSequence text = getResources().getText(buttonTextRes);
        Intrinsics.i(text, "getText(...)");
        MaterialButton materialButton = this.binding.b;
        Intrinsics.i(materialButton, "btnGray");
        h.p(materialButton, text.length() > 0);
        this.binding.b.setText(text);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setYellowButtonText(int buttonTextRes) {
        CharSequence text = getResources().getText(buttonTextRes);
        Intrinsics.i(text, "getText(...)");
        MaterialButton materialButton = this.binding.d;
        Intrinsics.i(materialButton, "btnYellow");
        h.p(materialButton, text.length() > 0);
        this.binding.d.setText(text);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setDescriptionText(int descriptionRes) {
        CharSequence text = getResources().getText(descriptionRes);
        Intrinsics.i(text, "getText(...)");
        ThemeTextView themeTextView = this.binding.h;
        Intrinsics.i(themeTextView, "tvDescription");
        h.p(themeTextView, text.length() > 0);
        this.binding.h.setText(text);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setTitleText(int titleRes) {
        CharSequence text = getResources().getText(titleRes);
        Intrinsics.i(text, "getText(...)");
        ThemeTextView themeTextView = this.binding.j;
        Intrinsics.i(themeTextView, "tvTitle");
        h.p(themeTextView, text.length() > 0);
        this.binding.j.setText(text);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setImportantDescriptionText(int importantDescriptionRes) {
        CharSequence text = getResources().getText(importantDescriptionRes);
        Intrinsics.i(text, "getText(...)");
        boolean z = text.length() > 0;
        ThemeConstraintLayout themeConstraintLayout = this.binding.g;
        Intrinsics.i(themeConstraintLayout, "layoutImportantDescription");
        h.p(themeConstraintLayout, z);
        ThemeTextView themeTextView = this.binding.i;
        Intrinsics.i(themeTextView, "tvImportantDescription");
        h.p(themeTextView, z);
        this.binding.i.setText(text);
    }
}
