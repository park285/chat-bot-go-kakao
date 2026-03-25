package com.kakao.talk.core.ui.widget;

import IZ.a2;
import S2.j;
import android.content.Context;
import android.util.AttributeSet;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.kakao.talk.core.ui.widget.TdSwipeRefreshLayout;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TdSwipeRefreshLayout.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\rJ\u000f\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u000fR\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001cR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdSwipeRefreshLayout;", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "hapticFeedbackEnabled", "", "setSwipeHapticFeedback", "(Z)V", "onRefresh", "()V", "listener", "setOnRefreshListener", "(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;)V", "enabled", "setEnabled", "onDetachedFromWindow", "LIZ/a2;", "themeManager$delegate", "Lkotlin/Lazy;", "getThemeManager", "()LIZ/a2;", "themeManager", "Z", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class TdSwipeRefreshLayout extends SwipeRefreshLayout implements SwipeRefreshLayout.j {
    public static final int $stable = 8;
    private boolean hapticFeedbackEnabled;
    private SwipeRefreshLayout.j listener;

    /* JADX INFO: renamed from: themeManager$delegate, reason: from kotlin metadata */
    private final Lazy themeManager;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public TdSwipeRefreshLayout(Context context) {
        Intrinsics.j(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    private final a2 getThemeManager() {
        return (a2) this.themeManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a2 themeManager_delegate$lambda$0() {
        return a2.m.c();
    }

    public void onDetachedFromWindow() {
        try {
            super.onDetachedFromWindow();
        } catch (NullPointerException e) {
            e.toString();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRefresh() {
        if (this.hapticFeedbackEnabled) {
            performHapticFeedback(6);
        }
        SwipeRefreshLayout.j jVar = this.listener;
        if (jVar != null) {
            jVar.onRefresh();
        }
    }

    public void setEnabled(boolean enabled) {
        try {
            super.setEnabled(enabled);
        } catch (NullPointerException e) {
            e.toString();
        }
    }

    public void setOnRefreshListener(SwipeRefreshLayout.j listener) {
        this.listener = listener;
    }

    public final void setSwipeHapticFeedback(boolean hapticFeedbackEnabled) {
        this.hapticFeedbackEnabled = hapticFeedbackEnabled;
    }

    public /* synthetic */ TdSwipeRefreshLayout(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public TdSwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.j(context, "context");
        this.themeManager = LazyKt__LazyJVMKt.b(new Function0() { // from class: qr.A
            public final Object invoke() {
                return TdSwipeRefreshLayout.themeManager_delegate$lambda$0();
            }
        });
        this.hapticFeedbackEnabled = true;
        if (!isInEditMode()) {
            setColorSchemeColors(new int[]{getThemeManager().G(context, m00.b.l, j.l0)});
            setProgressBackgroundColorSchemeColor(getThemeManager().G(context, m00.b.c, j.w0));
        }
        super.setOnRefreshListener(this);
    }
}
