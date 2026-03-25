package com.kakao.talk.core.ui.widget;

import S2.q;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import pr.AbstractC3063b;

/* JADX INFO: compiled from: TdBadgeView.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0017\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdBadgeView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "", "text", "count", "a", "(Ljava/lang/String;I)V", "Lpr/b;", "C", "Lpr/b;", "badgeDrawable", "D", "I", "badgeMaxCount", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TdBadgeView extends View {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public AbstractC3063b badgeDrawable;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public int badgeMaxCount;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TdBadgeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.j(context, "context");
    }

    public static /* synthetic */ void b(TdBadgeView tdBadgeView, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "";
        }
        if ((i2 & 2) != 0) {
            i = -1;
        }
        tdBadgeView.a(str, i);
    }

    public final void a(String text, int count) {
        Intrinsics.j(text, "text");
        if (count >= 0) {
            int i = this.badgeMaxCount;
            if (i <= 0 || count <= i) {
                text = String.valueOf(count);
            } else {
                text = i + "+";
            }
        }
        AbstractC3063b abstractC3063b = this.badgeDrawable;
        if (abstractC3063b != null) {
            abstractC3063b.c(text);
        }
        requestLayout();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.j(canvas, "canvas");
        AbstractC3063b abstractC3063b = this.badgeDrawable;
        if (abstractC3063b != null) {
            abstractC3063b.draw(canvas);
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        AbstractC3063b abstractC3063b = this.badgeDrawable;
        if (abstractC3063b != null) {
            setMeasuredDimension(abstractC3063b.getIntrinsicWidth(), abstractC3063b.getIntrinsicHeight());
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TdBadgeView(Context context, AttributeSet attributeSet, int i) {
        AbstractC3063b aVar;
        AbstractC3063b dVar;
        super(context, attributeSet, i);
        Intrinsics.j(context, "context");
        this.badgeMaxCount = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.A, i, 0);
        TypedValue typedValue = new TypedValue();
        typedArrayObtainStyledAttributes.getValue(q.D, typedValue);
        float fComplexToFloat = TypedValue.complexToFloat(typedValue.data);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(q.B, 0);
        this.badgeMaxCount = typedArrayObtainStyledAttributes.getInt(q.C, -1);
        if (resourceId > 0) {
            aVar = new AbstractC3063b.c(context, resourceId);
        } else {
            int i2 = typedArrayObtainStyledAttributes.getInt(q.E, 0);
            if (i2 != 0) {
                if (i2 == 1) {
                    dVar = new AbstractC3063b.d(context, fComplexToFloat);
                } else {
                    if (i2 != 2) {
                        throw new IllegalArgumentException("Unknown attribute : 'badgeStyle' and 'badgeDrawable'");
                    }
                    dVar = new AbstractC3063b.C0463b(context, fComplexToFloat);
                }
                aVar = dVar;
            } else {
                aVar = new AbstractC3063b.a(context, 0, 2, null);
            }
        }
        this.badgeDrawable = aVar;
        typedArrayObtainStyledAttributes.recycle();
    }
}
