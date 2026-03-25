package com.kakao.talk.core.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import h3.C3035a;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import u9.c;
import u9.l;
import z.d;

/* JADX INFO: compiled from: TdLinearProgressIndicator.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdLinearProgressIndicator;", "Lcom/google/android/material/progressindicator/LinearProgressIndicator;", "", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "onAttachedToWindow", "()V", "onDetachedFromWindow", "Lor/a;", "S", "Lor/a;", "getTdDebugOverlayDelegator", "()Lor/a;", "tdDebugOverlayDelegator", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TdLinearProgressIndicator extends LinearProgressIndicator {

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public final C3035a tdDebugOverlayDelegator;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TdLinearProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.j(context, "context");
    }

    public C3035a getTdDebugOverlayDelegator() {
        return this.tdDebugOverlayDelegator;
    }

    public void onAttachedToWindow() {
        super/*com.google.android.material.progressindicator.a*/.onAttachedToWindow();
    }

    public void onDetachedFromWindow() {
        super/*com.google.android.material.progressindicator.a*/.onDetachedFromWindow();
    }

    public /* synthetic */ TdLinearProgressIndicator(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? c.A : i, (i3 & 8) != 0 ? l.h : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TdLinearProgressIndicator(Context context, AttributeSet attributeSet, int i, int i2) {
        super(new d(context, i2), attributeSet, i);
        Intrinsics.j(context, "context");
        this.tdDebugOverlayDelegator = new C3035a(null, 1, null);
    }
}
