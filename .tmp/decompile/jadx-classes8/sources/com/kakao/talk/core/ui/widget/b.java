package com.kakao.talk.core.ui.widget;

import S2.i;
import S2.p;
import T2.j;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import android.widget.Button;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.B;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.o0;
import androidx.lifecycle.s;
import com.kakao.talk.core.ui.widget.b;
import h3.C3035a;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nr.C3003a;
import ry0.AbstractC3096b;
import ry0.AbstractC3097c;

/* JADX INFO: compiled from: TdTooltip.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u0088\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0006\u0089\u0001\u008a\u0001\u008b\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b \u0010!J'\u0010#\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001bH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b)\u0010(J\r\u0010*\u001a\u00020\u001d¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u001d¢\u0006\u0004\b,\u0010+J\r\u0010-\u001a\u00020\u001d¢\u0006\u0004\b-\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00105\u001a\u0002008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001a\u0010;\u001a\u0002068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R$\u0010C\u001a\u0004\u0018\u00010<8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u0014\u0010F\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010H\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010ER\u0014\u0010I\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010ER\u0014\u0010K\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010ER\u0014\u0010M\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010ER\u0014\u0010O\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010ER\u0014\u0010Q\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010ER\u0014\u0010S\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010ER\u0014\u0010U\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010ER\u0014\u0010W\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010ER\u0014\u0010Y\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010ER\u0014\u0010[\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010ER\u0014\u0010]\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010ER\u0014\u0010_\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010ER\u0016\u0010b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010f\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u001c\u0010j\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010l\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010eR\u001c\u0010n\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010iR\u0014\u0010o\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010ER\u0016\u0010s\u001a\u0004\u0018\u00010p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0014\u0010u\u001a\u00020p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010rR\u0014\u0010w\u001a\u00020p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010rR\u0016\u0010y\u001a\u0004\u0018\u00010p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010rR\u0016\u0010{\u001a\u0004\u0018\u00010p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010rR\u0016\u0010\u007f\u001a\u0004\u0018\u00010|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u001c\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001f\u0010\u0017\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001¨\u0006\u008c\u0001"}, d2 = {"Lcom/kakao/talk/core/ui/widget/b;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lcom/kakao/talk/core/ui/widget/a;", "", "Landroid/view/View;", "anchor", "Lcom/kakao/talk/core/ui/widget/b$c;", "options", "<init>", "(Landroid/view/View;Lcom/kakao/talk/core/ui/widget/b$c;)V", "", "j", "()I", "Landroid/graphics/Rect;", "m", "()Landroid/graphics/Rect;", "windowX", "drawingX", "frameLeft", "frameRight", "g", "(IIII)I", "Lnr/a;", "binding", "Lkotlin/Pair;", "i", "(Lnr/a;)Lkotlin/Pair;", "", "x", "", "p", "(Lnr/a;F)V", "q", "(Lnr/a;)V", "y", "s", "(Lnr/a;FF)V", "Landroidx/lifecycle/B;", "owner", "onPause", "(Landroidx/lifecycle/B;)V", "onDestroy", "u", "()V", "n", "A", "C", "Landroid/view/View;", "Lqr/b;", "D", "Lqr/b;", "getColorModeDelegate", "()Lqr/b;", "colorModeDelegate", "Lqr/c;", "E", "Lqr/c;", "getCustomThemeDelegate", "()Lqr/c;", "customThemeDelegate", "Lor/a;", "F", "Lor/a;", "getTdDebugOverlayDelegator", "()Lor/a;", "t", "(Lor/a;)V", "tdDebugOverlayDelegator", "G", "I", "alignX", "H", "alignY", "bodyResId", "J", "titleResId", "K", "linkResId", "L", "highLightResId", "M", "highLightIndex", "N", "maxWidth", "O", "textGravity", "P", "tailStyle", "Q", "xOffset", "R", "yOffset", "S", "tailXOffset", "T", "tailYOffset", "U", "Ljava/lang/Integer;", "hintDescriptionResId", "", "V", "Z", "focusable", "Lkotlin/Function0;", "W", "Lkotlin/jvm/functions/Function0;", "onDismissListener", "X", "isDismissAfterDuration", "Y", "onClickListener", "inputMethodMode", "", "V0", "Ljava/lang/String;", "titleText", "i1", "bodyText", "x1", "bodyContentDescription", "y1", "highLightText", "A1", "linkText", "Landroid/app/Activity;", "B1", "Landroid/app/Activity;", "activity", "Landroid/widget/PopupWindow;", "C1", "Landroid/widget/PopupWindow;", "popupWindow", "Q1", "Lkotlin/Lazy;", "l", "()Lnr/a;", "V1", "b", "c", "a", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class b implements DefaultLifecycleObserver, com.kakao.talk.core.ui.widget.a {
    public static final int X1 = 8;

    /* JADX INFO: renamed from: A1, reason: from kotlin metadata */
    public final String linkText;

    /* JADX INFO: renamed from: B1, reason: from kotlin metadata */
    public final Activity activity;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final View anchor;

    /* JADX INFO: renamed from: C1, reason: from kotlin metadata */
    public PopupWindow popupWindow;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final AbstractC3096b colorModeDelegate;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final AbstractC3097c customThemeDelegate;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public C3035a tdDebugOverlayDelegator;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final int alignX;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final int alignY;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final int bodyResId;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final int titleResId;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final int linkResId;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final int highLightResId;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final int highLightIndex;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final int maxWidth;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final int textGravity;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public final int tailStyle;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public final int xOffset;

    /* JADX INFO: renamed from: Q1, reason: from kotlin metadata */
    public final Lazy binding;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public final int yOffset;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public final int tailXOffset;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public final int tailYOffset;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public final Integer hintDescriptionResId;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public final boolean focusable;

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    public final String titleText;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public final Function0<Unit> onDismissListener;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public final boolean isDismissAfterDuration;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public final Function0<Unit> onClickListener;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    public final int inputMethodMode;

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    public final String bodyText;

    /* JADX INFO: renamed from: x1, reason: from kotlin metadata */
    public final String bodyContentDescription;

    /* JADX INFO: renamed from: y1, reason: from kotlin metadata */
    public final String highLightText;

    /* JADX INFO: compiled from: TdTooltip.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\r\u001a\u00020\u00002\b\b\u0001\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\tJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\tJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\tJ\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\tJ\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\tJ\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\tJ\u0015\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\tJ\u0015\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\tJ\u0015\u0010\u001c\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\tJ\u001b\u0010 \u001a\u00020\u00002\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0004\b \u0010!J\u001b\u0010#\u001a\u00020\u00002\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0004\b#\u0010!J\u0017\u0010&\u001a\u00020\u00002\b\b\u0002\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0015\u0010*\u001a\u00020\u00002\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\u00002\u0006\u0010,\u001a\u00020$¢\u0006\u0004\b-\u0010'J\u0015\u00100\u001a\u00020\u00002\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\u00020\u00002\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b2\u00101J\u0015\u00103\u001a\u00020\u00002\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b3\u00101J\u0015\u00104\u001a\u00020\u00002\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b4\u00101J\u0015\u00105\u001a\u00020\u00002\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b5\u00101J\u0015\u00107\u001a\u00020\u00002\u0006\u00106\u001a\u00020\u0006¢\u0006\u0004\b7\u0010\tJ\r\u00109\u001a\u000208¢\u0006\u0004\b9\u0010:R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010;\u001a\u0004\b<\u0010=R\u0014\u0010@\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010?¨\u0006A"}, d2 = {"Lcom/kakao/talk/core/ui/widget/b$a;", "", "Landroid/view/View;", "anchor", "<init>", "(Landroid/view/View;)V", "", "alignX", "a", "(I)Lcom/kakao/talk/core/ui/widget/b$a;", "alignY", "b", "resId", "d", "maxWidth", "m", "textGravity", "s", "tailStyle", "p", "xOffset", "u", "yOffset", "v", "tailXOffset", "q", "tailYOffset", "r", "f", "Lkotlin/Function0;", "", "onDismissListener", "o", "(Lkotlin/jvm/functions/Function0;)Lcom/kakao/talk/core/ui/widget/b$a;", "onClickListener", "n", "", "dismiss", "h", "(Z)Lcom/kakao/talk/core/ui/widget/b$a;", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "g", "(Lcom/kakao/talk/core/ui/widget/ColorMode;)Lcom/kakao/talk/core/ui/widget/b$a;", "isFocusable", "i", "", "text", "t", "(Ljava/lang/String;)Lcom/kakao/talk/core/ui/widget/b$a;", "e", "c", "j", "l", "inputMethodMode", "k", "Lcom/kakao/talk/core/ui/widget/b;", "w", "()Lcom/kakao/talk/core/ui/widget/b;", "Landroid/view/View;", "getAnchor", "()Landroid/view/View;", "Lcom/kakao/talk/core/ui/widget/b$c;", "Lcom/kakao/talk/core/ui/widget/b$c;", "options", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final View anchor;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final c options;

        /* JADX INFO: renamed from: com.kakao.talk.core.ui.widget.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: View.kt */
        @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"androidx/core/view/ViewKt$doOnNextLayout$1", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "view", "", "left", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "core-ktx_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class ViewOnLayoutChangeListenerC0285a implements View.OnLayoutChangeListener {
            public final /* synthetic */ b C;

            public ViewOnLayoutChangeListenerC0285a(b bVar) {
                this.C = bVar;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) throws NoWhenBranchMatchedException {
                view.removeOnLayoutChangeListener(this);
                this.C.u();
            }
        }

        public a(View view) {
            Intrinsics.j(view, "anchor");
            this.anchor = view;
            this.options = new c();
        }

        public final a a(int alignX) {
            this.options.A(alignX);
            return this;
        }

        public final a b(int alignY) {
            this.options.B(alignY);
            return this;
        }

        public final a c(String text) {
            Intrinsics.j(text, "text");
            this.options.C(text);
            return this;
        }

        public final a d(int resId) {
            this.options.D(resId);
            return this;
        }

        public final a e(String text) {
            Intrinsics.j(text, "text");
            this.options.E(text);
            return this;
        }

        public final a f(int resId) {
            this.options.J(Integer.valueOf(resId));
            return this;
        }

        public final a g(ColorMode colorMode) {
            Intrinsics.j(colorMode, "colorMode");
            this.options.F(colorMode);
            return this;
        }

        public final a h(boolean dismiss) {
            this.options.G(dismiss);
            return this;
        }

        public final a i(boolean isFocusable) {
            this.options.H(isFocusable);
            return this;
        }

        public final a j(String text) {
            Intrinsics.j(text, "text");
            this.options.I(text);
            return this;
        }

        public final a k(int inputMethodMode) {
            this.options.K(inputMethodMode);
            return this;
        }

        public final a l(String text) {
            Intrinsics.j(text, "text");
            this.options.L(text);
            return this;
        }

        public final a m(int maxWidth) {
            this.options.M(maxWidth);
            return this;
        }

        public final a n(Function0<Unit> onClickListener) {
            Intrinsics.j(onClickListener, "onClickListener");
            this.options.N(onClickListener);
            return this;
        }

        public final a o(Function0<Unit> onDismissListener) {
            Intrinsics.j(onDismissListener, "onDismissListener");
            this.options.O(onDismissListener);
            return this;
        }

        public final a p(int tailStyle) {
            this.options.P(tailStyle);
            return this;
        }

        public final a q(int tailXOffset) {
            this.options.Q(tailXOffset);
            return this;
        }

        public final a r(int tailYOffset) {
            this.options.R(tailYOffset);
            return this;
        }

        public final a s(int textGravity) {
            this.options.S(textGravity);
            return this;
        }

        public final a t(String text) {
            Intrinsics.j(text, "text");
            this.options.T(text);
            return this;
        }

        public final a u(int xOffset) {
            this.options.U(xOffset);
            return this;
        }

        public final a v(int yOffset) {
            this.options.V(yOffset);
            return this;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final b w() throws NoWhenBranchMatchedException {
            b bVar = new b(this.anchor, this.options, null);
            if (this.anchor.isAttachedToWindow()) {
                bVar.u();
                return bVar;
            }
            View view = this.anchor;
            if (!view.isLaidOut() || view.isLayoutRequested()) {
                view.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC0285a(bVar));
                return bVar;
            }
            bVar.u();
            return bVar;
        }
    }

    /* JADX INFO: compiled from: TdTooltip.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b:\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\"\u0010\u0011\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\u0007\"\u0004\b\u0010\u0010\tR\"\u0010\u0014\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\tR\"\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\u0007\"\u0004\b\u0017\u0010\tR\"\u0010\u001c\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\"\u0010\u001f\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\"\u0010\"\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\"\u0010&\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0006\u001a\u0004\b$\u0010\u0007\"\u0004\b%\u0010\tR\"\u0010*\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0006\u001a\u0004\b(\u0010\u0007\"\u0004\b)\u0010\tR\"\u0010.\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0006\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\"\u00101\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\"\u00105\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\u0006\u001a\u0004\b3\u0010\u0007\"\u0004\b4\u0010\tR\"\u00108\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0006\u001a\u0004\b6\u0010\u0007\"\u0004\b7\u0010\tR$\u0010>\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b'\u0010;\"\u0004\b<\u0010=R\"\u0010F\u001a\u00020?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010I\u001a\u00020?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010A\u001a\u0004\bG\u0010C\"\u0004\bH\u0010ER*\u0010P\u001a\n\u0012\u0004\u0012\u00020K\u0018\u00010J8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010L\u001a\u0004\b@\u0010M\"\u0004\bN\u0010OR*\u0010R\u001a\n\u0012\u0004\u0012\u00020K\u0018\u00010J8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010L\u001a\u0004\b9\u0010M\"\u0004\bQ\u0010OR$\u0010X\u001a\u0004\u0018\u00010S8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010T\u001a\u0004\b\u0019\u0010U\"\u0004\bV\u0010WR\"\u0010Z\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b+\u0010\u0007\"\u0004\bY\u0010\tR$\u0010a\u001a\u0004\u0018\u00010[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b\\\u0010^\"\u0004\b_\u0010`R\"\u0010c\u001a\u00020[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010]\u001a\u0004\b\u0015\u0010^\"\u0004\bb\u0010`R\"\u0010e\u001a\u00020[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010]\u001a\u0004\b\u000e\u0010^\"\u0004\bd\u0010`R$\u0010f\u001a\u0004\u0018\u00010[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010]\u001a\u0004\b#\u0010^\"\u0004\b\u0006\u0010`R$\u0010h\u001a\u0004\u0018\u00010[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010]\u001a\u0004\b2\u0010^\"\u0004\bg\u0010`¨\u0006i"}, d2 = {"Lcom/kakao/talk/core/ui/widget/b$c;", "", "<init>", "()V", "", "a", "I", "()I", "A", "(I)V", "alignX", "b", "B", "alignY", "c", "d", "D", "bodyResId", "u", "setTitleResId", "titleResId", "e", "l", "setLinkResId", "linkResId", "f", "h", "setHighLightResId", "highLightResId", "g", "setHighLightIndex", "highLightIndex", "n", "M", "maxWidth", "i", "t", "S", "textGravity", "j", "q", "P", "tailStyle", "k", "w", "U", "xOffset", "x", "V", "yOffset", "m", "r", "Q", "tailXOffset", "s", "R", "tailYOffset", "o", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "J", "(Ljava/lang/Integer;)V", "hintDescriptionResId", "", "p", "Z", "z", "()Z", "H", "(Z)V", "isFocusable", "y", "G", "isDismissAfterDuration", "Lkotlin/Function0;", "", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "O", "(Lkotlin/jvm/functions/Function0;)V", "onDismissListener", "N", "onClickListener", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "()Lcom/kakao/talk/core/ui/widget/ColorMode;", "F", "(Lcom/kakao/talk/core/ui/widget/ColorMode;)V", "colorMode", "K", "inputMethodMode", "", "v", "Ljava/lang/String;", "()Ljava/lang/String;", "T", "(Ljava/lang/String;)V", "titleText", "E", "bodyText", "C", "bodyContentDescription", "highLightText", "L", "linkText", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public int alignX;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public int bodyResId;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public int titleResId;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public int linkResId;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public int highLightResId;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public int maxWidth;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public int xOffset;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public int yOffset;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public int tailXOffset;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public int tailYOffset;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        public Integer hintDescriptionResId;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        public Function0<Unit> onDismissListener;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        public Function0<Unit> onClickListener;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        public ColorMode colorMode;

        /* JADX INFO: renamed from: u, reason: from kotlin metadata */
        public int inputMethodMode;

        /* JADX INFO: renamed from: v, reason: from kotlin metadata */
        public String titleText;

        /* JADX INFO: renamed from: y, reason: from kotlin metadata */
        public String highLightText;

        /* JADX INFO: renamed from: z, reason: from kotlin metadata */
        public String linkText;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public int alignY = 5;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public int highLightIndex = 1;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public int textGravity = 17;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public int tailStyle = 10;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        public boolean isFocusable = true;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        public boolean isDismissAfterDuration = true;

        /* JADX INFO: renamed from: w, reason: from kotlin metadata */
        public String bodyText = "";

        /* JADX INFO: renamed from: x, reason: from kotlin metadata */
        public String bodyContentDescription = "";

        public final void A(int i) {
            this.alignX = i;
        }

        public final void B(int i) {
            this.alignY = i;
        }

        public final void C(String str) {
            Intrinsics.j(str, "<set-?>");
            this.bodyContentDescription = str;
        }

        public final void D(int i) {
            this.bodyResId = i;
        }

        public final void E(String str) {
            Intrinsics.j(str, "<set-?>");
            this.bodyText = str;
        }

        public final void F(ColorMode colorMode) {
            this.colorMode = colorMode;
        }

        public final void G(boolean z) {
            this.isDismissAfterDuration = z;
        }

        public final void H(boolean z) {
            this.isFocusable = z;
        }

        public final void I(String str) {
            this.highLightText = str;
        }

        public final void J(Integer num) {
            this.hintDescriptionResId = num;
        }

        public final void K(int i) {
            this.inputMethodMode = i;
        }

        public final void L(String str) {
            this.linkText = str;
        }

        public final void M(int i) {
            this.maxWidth = i;
        }

        public final void N(Function0<Unit> function0) {
            this.onClickListener = function0;
        }

        public final void O(Function0<Unit> function0) {
            this.onDismissListener = function0;
        }

        public final void P(int i) {
            this.tailStyle = i;
        }

        public final void Q(int i) {
            this.tailXOffset = i;
        }

        public final void R(int i) {
            this.tailYOffset = i;
        }

        public final void S(int i) {
            this.textGravity = i;
        }

        public final void T(String str) {
            this.titleText = str;
        }

        public final void U(int i) {
            this.xOffset = i;
        }

        public final void V(int i) {
            this.yOffset = i;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getAlignX() {
            return this.alignX;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getAlignY() {
            return this.alignY;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getBodyContentDescription() {
            return this.bodyContentDescription;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getBodyResId() {
            return this.bodyResId;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getBodyText() {
            return this.bodyText;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final ColorMode getColorMode() {
            return this.colorMode;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final int getHighLightIndex() {
            return this.highLightIndex;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final int getHighLightResId() {
            return this.highLightResId;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getHighLightText() {
            return this.highLightText;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final Integer getHintDescriptionResId() {
            return this.hintDescriptionResId;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final int getInputMethodMode() {
            return this.inputMethodMode;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final int getLinkResId() {
            return this.linkResId;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final String getLinkText() {
            return this.linkText;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final int getMaxWidth() {
            return this.maxWidth;
        }

        public final Function0<Unit> o() {
            return this.onClickListener;
        }

        public final Function0<Unit> p() {
            return this.onDismissListener;
        }

        /* JADX INFO: renamed from: q, reason: from getter */
        public final int getTailStyle() {
            return this.tailStyle;
        }

        /* JADX INFO: renamed from: r, reason: from getter */
        public final int getTailXOffset() {
            return this.tailXOffset;
        }

        /* JADX INFO: renamed from: s, reason: from getter */
        public final int getTailYOffset() {
            return this.tailYOffset;
        }

        /* JADX INFO: renamed from: t, reason: from getter */
        public final int getTextGravity() {
            return this.textGravity;
        }

        /* JADX INFO: renamed from: u, reason: from getter */
        public final int getTitleResId() {
            return this.titleResId;
        }

        /* JADX INFO: renamed from: v, reason: from getter */
        public final String getTitleText() {
            return this.titleText;
        }

        /* JADX INFO: renamed from: w, reason: from getter */
        public final int getXOffset() {
            return this.xOffset;
        }

        /* JADX INFO: renamed from: x, reason: from getter */
        public final int getYOffset() {
            return this.yOffset;
        }

        /* JADX INFO: renamed from: y, reason: from getter */
        public final boolean getIsDismissAfterDuration() {
            return this.isDismissAfterDuration;
        }

        /* JADX INFO: renamed from: z, reason: from getter */
        public final boolean getIsFocusable() {
            return this.isFocusable;
        }
    }

    /* JADX INFO: compiled from: TdTooltip.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class d {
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

    /* JADX INFO: compiled from: TdTooltip.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/talk/core/ui/widget/b$e", "Lqr/b;", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "", "onColorModeUpdated", "(Lcom/kakao/talk/core/ui/widget/ColorMode;)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e extends AbstractC3096b {
        @Override // ry0.AbstractC3096b
        public void onColorModeUpdated(ColorMode colorMode) {
            Intrinsics.j(colorMode, "colorMode");
        }
    }

    /* JADX INFO: compiled from: TdTooltip.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/kakao/talk/core/ui/widget/b$g", "LS2/a;", "Landroid/view/View;", "host", "LT2/j;", "info", "", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;LT2/j;)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g extends S2.a {
        public final /* synthetic */ TextView a;
        public final /* synthetic */ int b;

        public g(TextView textView, int i) {
            this.a = textView;
            this.b = i;
        }

        public void onInitializeAccessibilityNodeInfo(View host, j info) {
            Intrinsics.j(host, "host");
            Intrinsics.j(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.i0(Button.class.getName());
            info.v0(this.a.getContext().getString(this.b));
        }
    }

    public /* synthetic */ b(View view, c cVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, cVar);
    }

    public static final C3003a h(b bVar) {
        return C3003a.c(LayoutInflater.from(bVar.anchor.getContext()));
    }

    public static final void r(b bVar, View view) {
        bVar.onClickListener.invoke();
    }

    public static final boolean v(PopupWindow popupWindow, View view, MotionEvent motionEvent) {
        if (!popupWindow.isShowing()) {
            return true;
        }
        popupWindow.dismiss();
        return true;
    }

    public static final void w(b bVar, Activity activity) {
        s lifecycle;
        Function0<Unit> function0 = bVar.onDismissListener;
        if (function0 != null) {
            function0.invoke();
        }
        ComponentActivity componentActivity = activity instanceof ComponentActivity ? (ComponentActivity) activity : null;
        if (componentActivity != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.g(bVar);
        }
        bVar.popupWindow = null;
    }

    public static final void x(PopupWindow popupWindow) {
        if (popupWindow.isShowing()) {
            popupWindow.dismiss();
        }
    }

    public final void A() {
        int iJ = j();
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow != null) {
            popupWindow.update(0, iJ, -1, -2);
        }
    }

    public final int g(int windowX, int drawingX, int frameLeft, int frameRight) {
        int i = this.tailStyle;
        if (i == 12 || i == 13) {
            return drawingX;
        }
        int measuredWidth = l().getRoot().getMeasuredWidth();
        int i2 = frameRight - frameLeft;
        if (measuredWidth <= i2) {
            int i3 = drawingX + windowX;
            int i4 = (measuredWidth + i3) - frameRight;
            return i3 < frameLeft ? (frameLeft - windowX) + this.xOffset : i4 > 0 ? drawingX - i4 : drawingX;
        }
        int i5 = this.maxWidth;
        if (i5 == 0 || i5 > i2) {
            l().e.setMaxWidth(i2);
            l().getRoot().measure(0, 0);
        }
        return frameLeft - windowX;
    }

    @Override // com.kakao.talk.core.ui.widget.a
    public AbstractC3096b getColorModeDelegate() {
        return this.colorModeDelegate;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Integer, java.lang.Integer> i(nr.C3003a r8) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.core.ui.widget.b.i(nr.a):kotlin.Pair");
    }

    public final int j() {
        Rect rectM = m();
        int[] iArr = new int[2];
        this.anchor.getRootView().getLocationOnScreen(iArr);
        Pair<Integer, Integer> pairI = i(l());
        int iG = g(iArr[0], ((Number) pairI.g()).intValue() + this.xOffset, rectM.left, rectM.right);
        int iIntValue = ((Number) pairI.h()).intValue() + this.yOffset;
        float f2 = iG;
        p(l(), f2);
        s(l(), f2 + this.tailXOffset, iIntValue + this.tailYOffset);
        return iIntValue;
    }

    public final C3003a l() {
        return (C3003a) this.binding.getValue();
    }

    public final Rect m() {
        Rect rect = new Rect();
        this.anchor.getRootView().getWindowVisibleDisplayFrame(rect);
        return rect;
    }

    public final void n() {
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    public void onDestroy(B owner) {
        Intrinsics.j(owner, "owner");
        owner.getLifecycle().g(this);
    }

    public void onPause(B owner) {
        Intrinsics.j(owner, "owner");
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    public final void p(C3003a binding, float x) {
        binding.d.setTranslationX(x);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Removed duplicated region for block: B:110:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q(nr.C3003a r24) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 802
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.core.ui.widget.b.q(nr.a):void");
    }

    public final void s(C3003a binding, float x, float y) {
        this.anchor.getLocationInWindow(new int[2]);
        WindowInsets rootWindowInsets = this.anchor.getRootWindowInsets();
        int systemWindowInsetLeft = rootWindowInsets != null ? rootWindowInsets.getSystemWindowInsetLeft() : 0;
        int i = this.tailStyle;
        if (i == 10 || i == 11) {
            binding.c.setTranslationX((((r1[0] - systemWindowInsetLeft) + (this.anchor.getWidth() / 2)) - (binding.c.getMeasuredWidth() / 2)) - x);
        } else if (i == 12 || i == 13) {
            binding.c.setTranslationY(((r1[1] + (this.anchor.getHeight() / 2)) - (binding.c.getMeasuredHeight() / 2)) - y);
        }
    }

    public void t(C3035a c3035a) {
        this.tdDebugOverlayDelegator = c3035a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void u() throws NoWhenBranchMatchedException {
        s lifecycle;
        final ComponentActivity componentActivity = this.activity;
        if (componentActivity == null || componentActivity.isFinishing()) {
            return;
        }
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow == null || !popupWindow.isShowing()) {
            t(new C3035a(o0.a(this.anchor)));
            ComponentActivity componentActivity2 = componentActivity instanceof ComponentActivity ? componentActivity : null;
            if (componentActivity2 != null && (lifecycle = componentActivity2.getLifecycle()) != null) {
                lifecycle.c(this);
            }
            final PopupWindow popupWindow2 = new PopupWindow((View) l().getRoot(), -1, -2, true);
            popupWindow2.setBackgroundDrawable(new ColorDrawable(0));
            popupWindow2.setAnimationStyle(p.a);
            popupWindow2.setOutsideTouchable(true);
            popupWindow2.setFocusable(this.focusable);
            View contentView = popupWindow2.getContentView();
            if (contentView != null) {
                contentView.setOnTouchListener(new View.OnTouchListener() { // from class: qr.V
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        return b.v(popupWindow2, view, motionEvent);
                    }
                });
            }
            popupWindow2.setElevation(0.0f);
            popupWindow2.setInputMethodMode(this.inputMethodMode);
            popupWindow2.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: qr.W
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    b.w(this.C, componentActivity);
                }
            });
            this.popupWindow = popupWindow2;
            q(l());
            try {
                popupWindow2.showAtLocation(this.anchor, 0, 0, j());
                if (!this.isDismissAfterDuration || P40.a.a.j()) {
                    return;
                }
                this.anchor.postDelayed(new Runnable() { // from class: qr.X
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.x(popupWindow2);
                    }
                }, 5000L);
            } catch (Exception unused) {
            }
        }
    }

    public b(View view, c cVar) {
        this.anchor = view;
        this.colorModeDelegate = new e();
        this.customThemeDelegate = new f();
        this.alignX = cVar.getAlignX();
        this.alignY = cVar.getAlignY();
        this.bodyResId = cVar.getBodyResId();
        this.titleResId = cVar.getTitleResId();
        this.linkResId = cVar.getLinkResId();
        this.highLightResId = cVar.getHighLightResId();
        this.highLightIndex = cVar.getHighLightIndex();
        this.maxWidth = cVar.getMaxWidth();
        this.textGravity = cVar.getTextGravity();
        this.tailStyle = cVar.getTailStyle();
        this.xOffset = cVar.getXOffset();
        this.yOffset = cVar.getYOffset();
        this.tailXOffset = cVar.getTailXOffset();
        this.tailYOffset = cVar.getTailYOffset();
        this.hintDescriptionResId = cVar.getHintDescriptionResId();
        this.focusable = cVar.getIsFocusable();
        this.onDismissListener = cVar.p();
        this.isDismissAfterDuration = cVar.getIsDismissAfterDuration();
        this.onClickListener = cVar.o();
        this.inputMethodMode = cVar.getInputMethodMode();
        this.titleText = cVar.getTitleText();
        this.bodyText = cVar.getBodyText();
        this.bodyContentDescription = cVar.getBodyContentDescription();
        this.highLightText = cVar.getHighLightText();
        this.linkText = cVar.getLinkText();
        Context context = view.getContext();
        Intrinsics.i(context, "getContext(...)");
        this.activity = W40.d.d(context);
        this.binding = LazyKt__LazyJVMKt.b(new Function0() { // from class: qr.U
            public final Object invoke() {
                return b.h(this.C);
            }
        });
        TypedArray typedArrayObtainStyledAttributes = view.getContext().getTheme().obtainStyledAttributes(new int[]{i.b});
        int i = typedArrayObtainStyledAttributes.getInt(0, ColorMode.DayNight.ordinal());
        typedArrayObtainStyledAttributes.recycle();
        AbstractC3096b colorModeDelegate = getColorModeDelegate();
        ColorMode colorMode = cVar.getColorMode();
        AbstractC3096b.updateColorMode$default(colorModeDelegate, colorMode == null ? ColorMode.INSTANCE.a(i) : colorMode, false, 2, null);
    }

    /* JADX INFO: compiled from: TdTooltip.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/talk/core/ui/widget/b$f", "Lqr/c;", "", "isAllowed", "", "onUpdated", "(Z)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f extends AbstractC3097c {
        @Override // ry0.AbstractC3097c
        public void onUpdated(boolean isAllowed) {
        }
    }
}
