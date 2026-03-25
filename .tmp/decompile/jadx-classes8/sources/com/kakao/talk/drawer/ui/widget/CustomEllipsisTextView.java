package com.kakao.talk.drawer.ui.widget;

import Kd.a;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.kakao.talk.profile.ui.view.d;
import com.kakao.talk.theme.widget.ThemeTextView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: CustomEllipsisTextView.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0015¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/kakao/talk/drawer/ui/widget/CustomEllipsisTextView;", "Lcom/kakao/talk/theme/widget/ThemeTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Canvas;", "canvas", "", "onDraw", "(Landroid/graphics/Canvas;)V", "a", "(Landroid/util/AttributeSet;)V", "", "C", "Ljava/lang/Boolean;", "getUseCustomView", "()Ljava/lang/Boolean;", "setUseCustomView", "(Ljava/lang/Boolean;)V", "useCustomView", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomEllipsisTextView extends ThemeTextView {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public Boolean useCustomView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CustomEllipsisTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, a.s);
        Intrinsics.i(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.useCustomView = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    public final Boolean getUseCustomView() {
        return this.useCustomView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"SetTextI18n"})
    public void onDraw(Canvas canvas) {
        String string;
        int iD0;
        Intrinsics.j(canvas, "canvas");
        if (Intrinsics.e(this.useCustomView, Boolean.TRUE) && d.c(this) && (iD0 = StringsKt__StringsKt.D0((string = getText().toString()), '.', 0, false, 6, (Object) null)) != -1) {
            String strSubstring = string.substring(0, iD0);
            Intrinsics.i(strSubstring, "substring(...)");
            String strSubstring2 = string.substring(iD0);
            Intrinsics.i(strSubstring2, "substring(...)");
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            float fMeasureText = getPaint().measureText(strSubstring);
            float fMeasureText2 = getPaint().measureText(strSubstring2);
            float fMeasureText3 = getPaint().measureText("...");
            float f = width;
            if (fMeasureText + fMeasureText2 > f) {
                setText(((Object) TextUtils.ellipsize(strSubstring, getPaint(), (f - fMeasureText2) - fMeasureText3, TextUtils.TruncateAt.END)) + "..." + strSubstring2);
            }
        }
        super/*android.view.View*/.onDraw(canvas);
    }

    public final void setUseCustomView(Boolean bool) {
        this.useCustomView = bool;
    }

    public /* synthetic */ CustomEllipsisTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CustomEllipsisTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.j(context, "context");
        this.useCustomView = Boolean.FALSE;
        a(attributeSet);
    }
}
