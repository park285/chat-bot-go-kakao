package com.kakao.talk.core.ui.widget;

import IZ.a2;
import S2.i0;
import S2.j;
import S2.k;
import S2.l;
import S2.o;
import S2.p;
import S2.q;
import X2.m;
import android.R;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.activity.i;
import com.kakao.talk.core.ui.widget.TdAppBar;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeLinearLayout;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.theme.widget.ThemeToolBar;
import h3.C3035a;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m00.c;
import nr.s;
import s50.h;

/* JADX INFO: compiled from: TdAppBar.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 ¥\u00012\u00020\u00012\u00020\u0002:\u0002¦\u0001B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u000f*\u00020\u00152\b\b\u0001\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0019\u0010\u0011J\u000f\u0010\u001a\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u001a\u0010\u0011J\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001e\u0010\u001dJ\u0015\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u000b¢\u0006\u0004\b \u0010\u0014J9\u0010%\u001a\u00020\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010$\u001a\u00020\u000b¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u000f¢\u0006\u0004\b'\u0010\u0011J\r\u0010(\u001a\u00020\u000f¢\u0006\u0004\b(\u0010\u0011J\u0019\u0010)\u001a\u00020\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b)\u0010*J\u0019\u0010)\u001a\u00020\u000f2\b\b\u0001\u0010+\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010,J\u0017\u0010-\u001a\u00020\u000f2\b\b\u0001\u0010+\u001a\u00020\u0007¢\u0006\u0004\b-\u0010,J\u0019\u0010.\u001a\u00020\u000f2\b\b\u0001\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b.\u0010,J\u0017\u0010.\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020/H\u0016¢\u0006\u0004\b.\u00100J-\u00105\u001a\u00020\u000f2\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u0002012\u0006\u00104\u001a\u0002012\u0006\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u000f2\b\u00107\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b8\u0010*J\u0017\u0010;\u001a\u00020\u000f2\b\u0010:\u001a\u0004\u0018\u000109¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u000f2\b\u0010:\u001a\u0004\u0018\u000109¢\u0006\u0004\b=\u0010<J\u0017\u0010>\u001a\u00020\u000f2\b\b\u0001\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\b>\u0010,J\u0015\u0010@\u001a\u00020\u000f2\u0006\u0010?\u001a\u00020\u0007¢\u0006\u0004\b@\u0010,J\u0019\u0010@\u001a\u00020\u000f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b@\u0010*J\u0017\u0010A\u001a\u00020\u000f2\b\b\u0001\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\bA\u0010,J\u0017\u0010C\u001a\u00020\u000f2\b\u0010B\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\bC\u0010*J\u0015\u0010D\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\bD\u0010\u0014J\u0015\u0010F\u001a\u00020\u000f2\u0006\u0010E\u001a\u00020\u000b¢\u0006\u0004\bF\u0010\u0014J\u0019\u0010G\u001a\u00020\u000f2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\bG\u0010*J\u0015\u0010H\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u0007¢\u0006\u0004\bH\u0010,J\u0015\u0010G\u001a\u00020\u000f2\u0006\u0010?\u001a\u00020\u0007¢\u0006\u0004\bG\u0010,J\u0017\u0010I\u001a\u00020\u000f2\b\b\u0001\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\bI\u0010,J\u0017\u0010J\u001a\u00020\u000f2\b\u0010B\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\bJ\u0010*J\u0019\u0010K\u001a\u00020\u000f2\b\b\u0001\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\bK\u0010,J\u0017\u0010K\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020/H\u0016¢\u0006\u0004\bK\u00100J\u0019\u0010M\u001a\u00020\u000f2\b\u0010L\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\bM\u0010*J\u0019\u0010M\u001a\u00020\u000f2\b\b\u0001\u0010+\u001a\u00020\u0007H\u0016¢\u0006\u0004\bM\u0010,J\u0011\u0010N\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\bN\u0010\u001dJ\u0017\u0010O\u001a\u00020\u000f2\b\u0010:\u001a\u0004\u0018\u000109¢\u0006\u0004\bO\u0010<J\u000f\u0010P\u001a\u0004\u0018\u000109¢\u0006\u0004\bP\u0010QJ\u0017\u0010R\u001a\u00020\u000f2\b\b\u0001\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\bR\u0010,J\u0017\u0010S\u001a\u00020\u000f2\b\b\u0001\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\bS\u0010,J:\u0010\\\u001a\u00020\u000f2\u0006\u0010U\u001a\u00020T2\n\u0010W\u001a\u00020V\"\u0002012\u0017\u0010[\u001a\u0013\u0012\u0004\u0012\u00020Y\u0012\u0004\u0012\u00020\u000f0X¢\u0006\u0002\bZ¢\u0006\u0004\b\\\u0010]J\u0017\u0010^\u001a\u00020\u000f2\b\u0010B\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b^\u0010*J\u0017\u0010a\u001a\u00020\u000f2\b\u0010`\u001a\u0004\u0018\u00010_¢\u0006\u0004\ba\u0010bJ\r\u0010d\u001a\u00020c¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u0004\u0018\u00010c¢\u0006\u0004\bf\u0010eJ\u0015\u0010h\u001a\u00020\u000f2\u0006\u0010g\u001a\u00020c¢\u0006\u0004\bh\u0010iJ\r\u0010j\u001a\u00020\u000f¢\u0006\u0004\bj\u0010\u0011J\u0017\u0010l\u001a\u00020\u000f2\b\u0010k\u001a\u0004\u0018\u00010_¢\u0006\u0004\bl\u0010bJ!\u0010n\u001a\u00020\u000f2\b\u0010k\u001a\u0004\u0018\u00010_2\b\b\u0003\u0010m\u001a\u00020\u0007¢\u0006\u0004\bn\u0010oJ!\u0010q\u001a\u00020\u000f2\b\u0010k\u001a\u0004\u0018\u00010_2\b\u0010p\u001a\u0004\u0018\u000109¢\u0006\u0004\bq\u0010rJ)\u0010v\u001a\u00020\u000f2\u0006\u0010s\u001a\u00020T2\b\b\u0002\u0010t\u001a\u00020\u000b2\b\b\u0002\u0010u\u001a\u00020\u0007¢\u0006\u0004\bv\u0010wJ\r\u0010x\u001a\u00020\u000f¢\u0006\u0004\bx\u0010\u0011J\u0015\u0010y\u001a\u00020\u000f2\u0006\u0010t\u001a\u00020\u000b¢\u0006\u0004\by\u0010\u0014J\u001b\u0010|\u001a\u00020\u000f2\f\u0010{\u001a\b\u0012\u0004\u0012\u00020\u000f0z¢\u0006\u0004\b|\u0010}J\u0015\u0010~\u001a\u00020\u000f2\u0006\u0010s\u001a\u00020T¢\u0006\u0004\b~\u0010\u007fJ\u001c\u0010\u0081\u0001\u001a\u00020\u00072\t\b\u0002\u0010\u0080\u0001\u001a\u00020\u000bH\u0007¢\u0006\u0005\b\u0081\u0001\u0010\u000eJ\u0018\u0010\u0083\u0001\u001a\u00020\u000f2\u0007\u0010\u0082\u0001\u001a\u00020\u000b¢\u0006\u0005\b\u0083\u0001\u0010\u0014J\u0017\u0010\u0084\u0001\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020T¢\u0006\u0005\b\u0084\u0001\u0010\u007fJ\u000f\u0010\u0085\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u0085\u0001\u0010\u0011J\u001a\u0010\u0088\u0001\u001a\u00020\u000f2\b\u0010\u0087\u0001\u001a\u00030\u0086\u0001¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u000f\u0010\u008a\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u008a\u0001\u0010\u0011J\u0017\u0010\u008b\u0001\u001a\u00020\u000f2\u0006\u0010t\u001a\u00020\u000b¢\u0006\u0005\b\u008b\u0001\u0010\u0014J\u001e\u0010\u008e\u0001\u001a\u00020\u000f2\f\u0010\u008d\u0001\u001a\u0007\u0012\u0002\b\u00030\u008c\u0001¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u001a\u0010\u0092\u0001\u001a\u00020\u000f2\b\u0010\u0091\u0001\u001a\u00030\u0090\u0001¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u000f\u0010\u0094\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u0094\u0001\u0010\u0011J\u000f\u0010\u0095\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u0095\u0001\u0010\u0011R\u001a\u0010\u0099\u0001\u001a\u00030\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0019\u0010\u009c\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0019\u0010\u009e\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009d\u0001R \u0010¤\u0001\u001a\u00030\u009f\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001¨\u0006§\u0001"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdAppBar;", "Lcom/kakao/talk/theme/widget/ThemeToolBar;", "", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "themeApplied", "e", "(Z)I", "", "l", "()V", "isVisible", "setDebugViewVisibility", "(Z)V", "Landroid/view/MenuItem;", "color", "q", "(Landroid/view/MenuItem;I)V", "onAttachedToWindow", "onDetachedFromWindow", "", "getToolbarTitle", "()Ljava/lang/CharSequence;", "getToolbarCountTitle", "visibleOrGone", "setToolbarTitleVisibleOrGone", "title", "leftCount", "rightCount", "isSecret", "u", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)V", "g", "w", "setTitle", "(Ljava/lang/CharSequence;)V", "resId", "(I)V", "setTitleWithOutVisible", "setTitleTextColor", "Landroid/content/res/ColorStateList;", "(Landroid/content/res/ColorStateList;)V", "", "radius", "dx", "dy", "r", "(FFFI)V", "contentDescription", "setTitleContentDescription", "Landroid/graphics/drawable/Drawable;", "resource", "setTitleLeftIcon", "(Landroid/graphics/drawable/Drawable;)V", "setTitleRightIcon", "setTitleIconColor", "count", "setTitleLeftCount", "setTitleCountColor", "contentDesc", "setTitleCountContentDescription", "setTitlePickerVisible", "isSelected", "setTitlePickerSelected", "setTitleRightCount", "setTitleRightCountIfPositive", "setTitleRightCountColor", "setTitleRightCountContentDescription", "setSubtitleTextColor", "subtitle", "setSubtitle", "getSubtitle", "setSubtitleIcon", "getSubtitleIcon", "()Landroid/graphics/drawable/Drawable;", "setSubtitleIconColor", "setLabelTextColor", "", "propertyName", "", "values", "Lkotlin/Function1;", "Landroid/animation/ObjectAnimator;", "Lkotlin/ExtensionFunctionType;", "block", "x", "(Ljava/lang/String;[FLkotlin/jvm/functions/Function1;)V", "setSubtitleContentDescription", "Landroid/view/View$OnClickListener;", "listener", "setTitleGroupClickListener", "(Landroid/view/View$OnClickListener;)V", "Landroid/view/View;", "getDefaultTitleGroup", "()Landroid/view/View;", "getCustomTitleView", "titleView", "setTitleWithCustomView", "(Landroid/view/View;)V", "h", "onNavigationClickListener", "setNavigationButton", "navigationIconResId", "n", "(Landroid/view/View$OnClickListener;I)V", "navigationIcon", "o", "(Landroid/view/View$OnClickListener;Landroid/graphics/drawable/Drawable;)V", "text", "isEnabled", "groupId", "c", "(Ljava/lang/String;ZI)V", "j", "setLabelEnabled", "Lkotlin/Function0;", "onClick", "setLabelOnClickListener", "(Lkotlin/jvm/functions/Function0;)V", "setLabelText", "(Ljava/lang/String;)V", "enabled", "f", "isMainTab", "setToolbarMainTab", "setToolbarMainTitle", "t", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "setToolbarMainTitleColor", "(Lcom/kakao/talk/core/ui/widget/ColorMode;)V", "s", "setMainTitleListEnabled", "Landroidx/recyclerview/widget/RecyclerView$h;", "adapter", "setupMainTitleList", "(Landroidx/recyclerview/widget/RecyclerView$h;)V", "LG2/b;", "insets", "applyWindowInsets", "(LG2/b;)V", "k", "i", "Lnr/s;", "G", "Lnr/s;", "binding", "H", "Z", "applyThemeToHeader", "I", "initialPaddingEnd", "Lor/a;", "J", "Lor/a;", "getTdDebugOverlayDelegator", "()Lor/a;", "tdDebugOverlayDelegator", "K", "a", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class TdAppBar extends ThemeToolBar {
    public static final int L = 8;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public s binding;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public boolean applyThemeToHeader;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public int initialPaddingEnd;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final C3035a tdDebugOverlayDelegator;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TdAppBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.j(context, "context");
    }

    public static /* synthetic */ void d(TdAppBar tdAppBar, String str, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        tdAppBar.c(str, z, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int e(boolean themeApplied) {
        Context context = getContext();
        if (!themeApplied) {
            return context.getTheme().obtainStyledAttributes(context.getTheme().obtainStyledAttributes(new int[]{t.a.N}).getResourceId(0, 0), new int[]{R.attr.textColor}).getColor(0, 0);
        }
        a2 a2VarC = a2.m.c();
        Intrinsics.g(context);
        return a2VarC.A(context, m00.b.i, i.a.ONLY_HEADER);
    }

    public static final boolean m(Function0 function0, MenuItem menuItem) {
        Intrinsics.j(menuItem, "it");
        function0.invoke();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void p(TdAppBar tdAppBar, View view) {
        Context context = tdAppBar.getContext();
        Intrinsics.h(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).finish();
    }

    private final void setDebugViewVisibility(boolean isVisible) {
        if (this.binding.b.getChildCount() == 5) {
            View childAt = this.binding.b.getChildAt(3);
            Intrinsics.i(childAt, "getChildAt(...)");
            childAt.setVisibility(isVisible ? 0 : 8);
        }
    }

    public static /* synthetic */ void v(TdAppBar tdAppBar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            charSequence2 = null;
        }
        if ((i & 4) != 0) {
            charSequence3 = null;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        tdAppBar.u(charSequence, charSequence2, charSequence3, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void applyWindowInsets(G2.b insets) {
        Intrinsics.j(insets, "insets");
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = getMinimumHeight() + insets.b;
        setLayoutParams(layoutParams);
        Integer numValueOf = Integer.valueOf(getContentInsetLeft());
        if (getNavigationIcon() != null) {
            numValueOf = null;
        }
        setPadding((numValueOf != null ? numValueOf.intValue() : 0) + insets.a, insets.b, this.initialPaddingEnd + insets.c, getPaddingBottom());
    }

    public final void c(String text, boolean isEnabled, int groupId) {
        Intrinsics.j(text, "text");
        if (getMenu().findItem(0) == null) {
            Intrinsics.g(getMenu().add(groupId, 0, 0, text).setShowAsActionFlags(2));
        } else {
            MenuItem menuItemFindItem = getMenu().findItem(0);
            if (menuItemFindItem != null) {
                menuItemFindItem.setTitle(text);
            }
        }
        setLabelEnabled(isEnabled);
    }

    public final int f(boolean enabled) {
        return c50.b.b(e(this.applyThemeToHeader), enabled ? 100 : 40);
    }

    public final void g() {
        this.binding.b.setVisibility(8);
    }

    public final View getCustomTitleView() {
        return this.binding.c.getChildAt(0);
    }

    public final View getDefaultTitleGroup() {
        LinearLayout linearLayout = this.binding.f;
        Intrinsics.i(linearLayout, "toolbarDefaultTitleGroup");
        return linearLayout;
    }

    public CharSequence getSubtitle() {
        return this.binding.n.getText();
    }

    public final Drawable getSubtitleIcon() {
        return this.binding.m.getDrawable();
    }

    public C3035a getTdDebugOverlayDelegator() {
        return this.tdDebugOverlayDelegator;
    }

    public final CharSequence getToolbarCountTitle() {
        return this.binding.e.getText();
    }

    public final CharSequence getToolbarTitle() {
        return this.binding.i.getText();
    }

    public final void h() {
        FrameLayout frameLayout = this.binding.c;
        frameLayout.removeAllViews();
        Intrinsics.g(frameLayout);
        frameLayout.setVisibility(8);
        ConstraintLayout constraintLayout = this.binding.p;
        Intrinsics.i(constraintLayout, "toolbarTitleGroup");
        constraintLayout.setVisibility(0);
        setDebugViewVisibility(true);
    }

    public final void i() {
        if (this.binding.b.getChildCount() == 5) {
            this.binding.b.removeViewAt(3);
        }
    }

    public final void j() {
        getMenu().removeItem(0);
    }

    public final void k() {
        setTitleLeftIcon(null);
        setTitleRightIcon(null);
        l();
        setSubtitle((CharSequence) null);
        setSubtitleIcon(null);
        setTitleLeftCount((CharSequence) null);
        setTitleRightCount((CharSequence) null);
        setTitleGroupClickListener(null);
        setTitlePickerVisible(false);
    }

    public final void l() {
        int iE = e(this.applyThemeToHeader);
        setTitleTextColor(iE);
        setTitleIconColor(iE);
        setTitleCountColor(iE);
        setSubtitleTextColor(iE);
        setSubtitleIconColor(iE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n(View.OnClickListener onNavigationClickListener, int navigationIconResId) {
        o(onNavigationClickListener, navigationIconResId == 0 ? null : v.a.b(getContext(), navigationIconResId));
    }

    public final void o(View.OnClickListener onNavigationClickListener, Drawable navigationIcon) {
        v(this, this.binding.i.getText(), this.binding.e.getText(), null, false, 12, null);
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
        if (onNavigationClickListener == null) {
            onNavigationClickListener = new View.OnClickListener() { // from class: qr.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TdAppBar.p(this.C, view);
                }
            };
        }
        setNavigationOnClickListener(onNavigationClickListener);
    }

    public void onAttachedToWindow() {
        super/*androidx.appcompat.widget.Toolbar*/.onAttachedToWindow();
    }

    public void onDetachedFromWindow() {
        super/*androidx.appcompat.widget.Toolbar*/.onDetachedFromWindow();
    }

    public final void q(MenuItem menuItem, int i) {
        SpannableString spannableString = new SpannableString(menuItem.getTitle());
        spannableString.setSpan(new ForegroundColorSpan(i), 0, spannableString.length(), 0);
        menuItem.setTitle(spannableString);
    }

    public final void r(float radius, float dx, float dy, int color) {
        this.binding.i.setShadowLayer(radius, dx, dy, color);
    }

    public final void s() {
        this.binding.l.setAccessibilityHeading(true);
    }

    public final void setLabelEnabled(boolean isEnabled) {
        MenuItem menuItemFindItem = getMenu().findItem(0);
        if (menuItemFindItem != null) {
            menuItemFindItem.setEnabled(isEnabled);
            q(menuItemFindItem, f(isEnabled));
        }
    }

    public final void setLabelOnClickListener(final Function0<Unit> onClick) {
        Intrinsics.j(onClick, "onClick");
        MenuItem menuItemFindItem = getMenu().findItem(0);
        if (menuItemFindItem != null) {
            menuItemFindItem.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: qr.f
                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    return TdAppBar.m(onClick, menuItem);
                }
            });
        }
    }

    public final void setLabelText(String text) {
        Intrinsics.j(text, "text");
        MenuItem menuItemFindItem = getMenu().findItem(0);
        if (menuItemFindItem != null) {
            menuItemFindItem.setTitle(text);
        }
    }

    public final void setLabelTextColor(int color) {
        MenuItem menuItemFindItem = getMenu().findItem(0);
        if (menuItemFindItem != null) {
            q(menuItemFindItem, color);
        }
    }

    public final void setMainTitleListEnabled(boolean isEnabled) {
        ThemeTextView themeTextView = this.binding.l;
        Intrinsics.i(themeTextView, "toolbarMainTitleText");
        themeTextView.setVisibility(!isEnabled ? 0 : 8);
        RecyclerView recyclerView = this.binding.k;
        Intrinsics.i(recyclerView, "toolbarMainTitleList");
        recyclerView.setVisibility(isEnabled ? 0 : 8);
    }

    public final void setNavigationButton(View.OnClickListener onNavigationClickListener) {
        n(onNavigationClickListener, 0);
    }

    public void setSubtitle(CharSequence subtitle) {
        float f = (subtitle == null || subtitle.length() <= 0) ? 17.0f : 15.0f;
        ThemeTextView themeTextView = this.binding.n;
        Intrinsics.i(themeTextView, "toolbarSubTitleText");
        themeTextView.setVisibility(subtitle != null && subtitle.length() > 0 ? 0 : 8);
        this.binding.n.setText(subtitle);
        this.binding.i.setTextSize(f);
        this.binding.e.setTextSize(f);
    }

    public final void setSubtitleContentDescription(CharSequence contentDesc) {
        this.binding.n.setContentDescription(contentDesc);
    }

    public final void setSubtitleIcon(Drawable resource) {
        ImageView imageView = this.binding.m;
        Intrinsics.i(imageView, "toolbarSubTitleIcon");
        imageView.setVisibility(resource != null ? 0 : 8);
        this.binding.m.setImageDrawable(resource);
        if (resource != null) {
            P40.a aVar = P40.a.a;
            ThemeTextView themeTextView = this.binding.n;
            Intrinsics.i(themeTextView, "toolbarSubTitleText");
            P40.a.p(aVar, themeTextView, (String) null, 2, (Object) null);
            return;
        }
        P40.a aVar2 = P40.a.a;
        ThemeTextView themeTextView2 = this.binding.n;
        Intrinsics.i(themeTextView2, "toolbarSubTitleText");
        aVar2.h(themeTextView2);
    }

    public final void setSubtitleIconColor(int color) {
        this.binding.m.setImageTintList(ColorStateList.valueOf(color));
    }

    public void setSubtitleTextColor(int color) {
        this.binding.n.setTextColor(color);
    }

    public void setTitle(CharSequence title) {
        LinearLayout linearLayout = this.binding.f;
        Intrinsics.i(linearLayout, "toolbarDefaultTitleGroup");
        linearLayout.setVisibility(title == null || title.length() == 0 ? 8 : 0);
        this.binding.f.requestLayout();
        this.binding.i.setText(title);
        setTitleContentDescription(title);
    }

    public final void setTitleContentDescription(CharSequence contentDescription) {
        this.binding.i.setContentDescription(contentDescription);
    }

    public final void setTitleCountColor(int color) {
        this.binding.e.setTextColor(color);
    }

    public final void setTitleCountContentDescription(CharSequence contentDesc) {
        this.binding.e.setContentDescription(contentDesc);
    }

    public final void setTitleGroupClickListener(View.OnClickListener listener) {
        this.binding.f.setOnClickListener(listener);
        this.binding.f.setClickable(listener != null);
    }

    public final void setTitleIconColor(int color) {
        m.i(this.binding.i, ColorStateList.valueOf(color));
    }

    public final void setTitleLeftCount(int count) {
        setTitleLeftCount(String.valueOf(count));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setTitleLeftIcon(Drawable resource) {
        int dimension = (int) getContext().getResources().getDimension(k.b);
        Drawable[] compoundDrawablesRelative = this.binding.i.getCompoundDrawablesRelative();
        Intrinsics.i(compoundDrawablesRelative, "getCompoundDrawablesRelative(...)");
        if (resource != null) {
            resource.setBounds(0, 0, dimension, dimension);
        }
        this.binding.i.setCompoundDrawablesRelative(resource, (Drawable) null, compoundDrawablesRelative[2], (Drawable) null);
    }

    public final void setTitlePickerSelected(boolean isSelected) {
        this.binding.h.setSelected(isSelected);
    }

    public final void setTitlePickerVisible(boolean isVisible) {
        ThemeImageView themeImageView = this.binding.h;
        Intrinsics.i(themeImageView, "toolbarDefaultTitlePicker");
        themeImageView.setVisibility(isVisible ? 0 : 8);
        if (isVisible) {
            P40.a aVar = P40.a.a;
            ConstraintLayout constraintLayout = this.binding.g;
            Intrinsics.i(constraintLayout, "toolbarDefaultTitleLayout");
            aVar.a(constraintLayout);
            return;
        }
        P40.a aVar2 = P40.a.a;
        ConstraintLayout constraintLayout2 = this.binding.g;
        Intrinsics.i(constraintLayout2, "toolbarDefaultTitleLayout");
        aVar2.d(constraintLayout2);
    }

    public final void setTitleRightCount(CharSequence rightCount) {
        ThemeTextView themeTextView = this.binding.d;
        if (rightCount == null || rightCount.length() == 0) {
            themeTextView.setVisibility(8);
        } else {
            themeTextView.setText(rightCount);
            themeTextView.setVisibility(0);
        }
    }

    public final void setTitleRightCountColor(int color) {
        this.binding.d.setTextColor(color);
    }

    public final void setTitleRightCountContentDescription(CharSequence contentDesc) {
        this.binding.d.setContentDescription(contentDesc);
    }

    public final void setTitleRightCountIfPositive(int rightCount) {
        if (rightCount > 0) {
            setTitleRightCount(String.valueOf(rightCount));
        } else {
            setTitleRightCount((CharSequence) null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setTitleRightIcon(Drawable resource) {
        int dimension = (int) getContext().getResources().getDimension(k.b);
        Drawable[] compoundDrawablesRelative = this.binding.i.getCompoundDrawablesRelative();
        Intrinsics.i(compoundDrawablesRelative, "getCompoundDrawablesRelative(...)");
        if (resource != null) {
            resource.setBounds(0, 0, dimension, dimension);
        }
        this.binding.i.setCompoundDrawablesRelative(compoundDrawablesRelative[0], (Drawable) null, resource, (Drawable) null);
    }

    public void setTitleTextColor(int color) {
        this.binding.i.setTextColor(color);
    }

    public final void setTitleWithCustomView(View titleView) {
        Intrinsics.j(titleView, "titleView");
        setDebugViewVisibility(false);
        ConstraintLayout constraintLayout = this.binding.p;
        Intrinsics.i(constraintLayout, "toolbarTitleGroup");
        constraintLayout.setVisibility(8);
        FrameLayout frameLayout = this.binding.c;
        frameLayout.removeAllViews();
        frameLayout.addView(titleView);
        Intrinsics.g(frameLayout);
        frameLayout.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setTitleWithOutVisible(int resId) {
        this.binding.i.setText(h.c(this, resId));
        setTitleContentDescription(h.c(this, resId));
    }

    public final void setToolbarMainTab(boolean isMainTab) {
        ThemeLinearLayout themeLinearLayout = this.binding.j;
        Intrinsics.i(themeLinearLayout, "toolbarMainTitleGroup");
        themeLinearLayout.setVisibility(isMainTab ? 0 : 8);
        ThemeTextView themeTextView = this.binding.l;
        Intrinsics.i(themeTextView, "toolbarMainTitleText");
        themeTextView.setVisibility(isMainTab ? 0 : 8);
        ConstraintLayout constraintLayout = this.binding.p;
        Intrinsics.i(constraintLayout, "toolbarTitleGroup");
        constraintLayout.setVisibility(!isMainTab ? 0 : 8);
        ThemeLinearLayout themeLinearLayout2 = this.binding.o;
        Intrinsics.i(themeLinearLayout2, "toolbarTailGroup");
        themeLinearLayout2.setVisibility(isMainTab ? 8 : 0);
    }

    public final void setToolbarMainTitle(String title) {
        Intrinsics.j(title, "title");
        this.binding.l.setText(title);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void setToolbarMainTitleColor(ColorMode colorMode) throws NoWhenBranchMatchedException {
        Intrinsics.j(colorMode, "colorMode");
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        Integer numE = S2.b.e(context, p.b, R.attr.textColor, colorMode);
        if (numE != null) {
            this.binding.l.setTextColor(numE.intValue());
        }
    }

    public final void setToolbarTitleVisibleOrGone(boolean visibleOrGone) {
        LinearLayout linearLayout = this.binding.f;
        Intrinsics.i(linearLayout, "toolbarDefaultTitleGroup");
        h.p(linearLayout, visibleOrGone);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setupMainTitleList(RecyclerView.h<?> adapter) {
        Intrinsics.j(adapter, "adapter");
        this.binding.k.setAdapter(adapter);
        this.binding.k.setItemAnimator((RecyclerView.m) null);
        this.binding.k.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
    }

    public final void t() {
        this.binding.l.setTextColor(e(true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u(CharSequence title, CharSequence leftCount, CharSequence rightCount, boolean isSecret) {
        StringBuilder sb = new StringBuilder();
        setTitle(title);
        if (title != null && title.length() != 0) {
            sb.append(title);
        }
        if (isSecret) {
            sb.append(getContext().getResources().getString(o.u));
        }
        setTitleLeftCount(leftCount);
        if (leftCount != null) {
            CharSequence contentDescription = this.binding.e.getContentDescription();
            if (contentDescription == null || contentDescription.length() == 0) {
                sb.append(leftCount);
            } else {
                sb.append(this.binding.e.getContentDescription());
            }
        }
        setTitleRightCount(rightCount);
        this.binding.i.setContentDescription(sb);
    }

    public final void w() {
        this.binding.b.setVisibility(0);
    }

    public final void x(String propertyName, float[] values, Function1<? super ObjectAnimator, Unit> block) {
        Intrinsics.j(propertyName, "propertyName");
        Intrinsics.j(values, "values");
        Intrinsics.j(block, "block");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.binding.m, propertyName, Arrays.copyOf(values, values.length));
        Intrinsics.g(objectAnimatorOfFloat);
        block.invoke(objectAnimatorOfFloat);
        objectAnimatorOfFloat.start();
    }

    public /* synthetic */ TdAppBar(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? t.a.P : i);
    }

    public void setSubtitleTextColor(ColorStateList color) {
        Intrinsics.j(color, "color");
        this.binding.n.setTextColor(color);
    }

    public final void setTitleLeftCount(CharSequence leftCount) {
        ThemeTextView themeTextView = this.binding.e;
        if (leftCount == null || leftCount.length() == 0) {
            themeTextView.setVisibility(8);
            return;
        }
        themeTextView.setText(leftCount);
        themeTextView.setVisibility(0);
        i0.C0(themeTextView, 2);
    }

    public void setTitleTextColor(ColorStateList color) {
        Intrinsics.j(color, "color");
        this.binding.i.setTextColor(color);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public TdAppBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.j(context, "context");
        s sVarB = s.b(LayoutInflater.from(context), this);
        Intrinsics.i(sVarB, "inflate(...)");
        this.binding = sVarB;
        a2.a aVar = a2.m;
        this.applyThemeToHeader = aVar.c().a0(context);
        Drawable drawable = null;
        this.tdDebugOverlayDelegator = new C3035a(null, 1, null);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.y, i, 0);
        if (!typedArrayObtainStyledAttributes.getBoolean(q.z, true)) {
            this.applyThemeToHeader = false;
        }
        typedArrayObtainStyledAttributes.recycle();
        int iE = e(this.applyThemeToHeader);
        setTitleTextColor(iE);
        setSubtitleTextColor(iE);
        setTitleIconColor(iE);
        setSubtitleIconColor(iE);
        int i2 = l.b;
        Drawable drawableB = v.a.b(context, i2);
        if (drawableB != null) {
            drawableB.setTint(iE);
        } else {
            drawableB = null;
        }
        setNavigationIcon(drawableB);
        setNavigationContentDescription(h.c(this, o.v));
        Drawable drawableB2 = v.a.b(context, i2);
        if (drawableB2 != null) {
            drawableB2.setTint(iE);
            drawable = drawableB2;
        }
        setOverflowIcon(drawable);
        if (this.applyThemeToHeader) {
            setBackground(a2.J(aVar.c(), context, c.f, m00.b.h, (i.a) null, false, 24, (Object) null));
        } else {
            setBackgroundResource(j.h1);
        }
        this.initialPaddingEnd = getPaddingEnd();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTitle(int resId) {
        LinearLayout linearLayout = this.binding.f;
        Intrinsics.i(linearLayout, "toolbarDefaultTitleGroup");
        linearLayout.setVisibility(h.c(this, resId).length() > 0 ? 0 : 8);
        this.binding.i.setText(h.c(this, resId));
        setTitleContentDescription(h.c(this, resId));
    }

    public final void setTitleRightCount(int count) {
        setTitleRightCount(String.valueOf(count));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSubtitle(int resId) {
        String strC = h.c(this, resId);
        float f = strC.length() > 0 ? 15.0f : 17.0f;
        ThemeTextView themeTextView = this.binding.n;
        Intrinsics.i(themeTextView, "toolbarSubTitleText");
        themeTextView.setVisibility(strC.length() > 0 ? 0 : 8);
        this.binding.n.setText(strC);
        this.binding.i.setTextSize(f);
        this.binding.e.setTextSize(f);
    }
}
