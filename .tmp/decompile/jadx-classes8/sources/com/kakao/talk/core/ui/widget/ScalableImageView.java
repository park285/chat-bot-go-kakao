package com.kakao.talk.core.ui.widget;

import S2.q;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScalableImageView.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0001\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0016\u0010\u001d\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/kakao/talk/core/ui/widget/ScalableImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "Landroid/content/res/TypedArray;", "typedArray", "index", "defValue", "k", "(Landroid/content/res/TypedArray;II)I", "", "C", "F", "maxScale", "D", "minScale", "E", "I", "baseWidth", "baseHeight", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScalableImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final float maxScale;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final float minScale;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public int baseWidth;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public int baseHeight;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ScalableImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int k(TypedArray typedArray, int index, int defValue) {
        TypedValue typedValuePeekValue = typedArray.peekValue(index);
        return (typedValuePeekValue != null && typedValuePeekValue.type == 5) ? wx0.b.e(TypedValue.applyDimension(1, TypedValue.complexToFloat(typedValuePeekValue.data), getResources().getDisplayMetrics())) : defValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super/*android.view.View*/.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        if (mode == 1073741824 || mode2 == 1073741824) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth == 0 || measuredHeight == 0) {
            return;
        }
        if (this.baseWidth == 0 && this.baseHeight == 0) {
            this.baseWidth = measuredWidth;
            this.baseHeight = measuredHeight;
        }
        float fQ = kotlin.ranges.b.q(getResources().getConfiguration().fontScale, this.minScale, this.maxScale);
        setMeasuredDimension(wx0.b.e(this.baseWidth * fQ), wx0.b.e(this.baseHeight * fQ));
    }

    public /* synthetic */ ScalableImageView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ScalableImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.j(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.f);
        Intrinsics.i(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        float fG = kotlin.ranges.b.g(typedArrayObtainStyledAttributes.getFloat(q.i, 1.0f), 1.0f);
        this.maxScale = fG;
        this.minScale = kotlin.ranges.b.l(typedArrayObtainStyledAttributes.getFloat(q.j, 1.0f), fG);
        this.baseWidth = k(typedArrayObtainStyledAttributes, q.h, 0);
        this.baseHeight = k(typedArrayObtainStyledAttributes, q.g, 0);
        typedArrayObtainStyledAttributes.recycle();
    }
}
