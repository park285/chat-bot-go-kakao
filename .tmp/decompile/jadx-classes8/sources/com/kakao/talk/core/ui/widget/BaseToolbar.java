package com.kakao.talk.core.ui.widget;

import IZ.a2;
import Kp.e;
import S2.i0;
import S2.l;
import S2.o;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.kakao.talk.activity.i;
import com.kakao.talk.core.ui.widget.BaseToolbar;
import com.kakao.talk.theme.widget.ThemeLinearLayout;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.theme.widget.ThemeToolBar;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m00.c;
import s50.h;

/* JADX INFO: compiled from: BaseToolBar.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Deprecated
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J9\u0010\u0019\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0018\u001a\u00020\u0010¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00122\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00122\b\b\u0001\u0010#\u001a\u00020\u0006¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00122\b\b\u0001\u0010#\u001a\u00020\u0006¢\u0006\u0004\b&\u0010%J\u0017\u0010(\u001a\u00020\u00122\b\u0010'\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00122\b\u0010'\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b*\u0010)J\u0017\u0010,\u001a\u00020\u00122\b\u0010+\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b,\u0010)J\u000f\u0010-\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u00122\b\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b1\u00102J!\u00104\u001a\u00020\u00122\b\u00100\u001a\u0004\u0018\u00010/2\b\b\u0002\u00103\u001a\u00020\u0006¢\u0006\u0004\b4\u00105J!\u00107\u001a\u00020\u00122\b\u00100\u001a\u0004\u0018\u00010/2\b\u00106\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u0010H\u0003¢\u0006\u0004\b:\u0010;R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006@"}, d2 = {"Lcom/kakao/talk/core/ui/widget/BaseToolbar;", "Lcom/kakao/talk/theme/widget/ThemeToolBar;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getDefaultTitleCountColor", "()I", "", "getToolbarTitle", "()Ljava/lang/CharSequence;", "getToolbarCountTitle", "", "visibleOrGone", "", "setToolbarTitleVisibleOrGone", "(Z)V", "title", "leftCount", "rightCount", "isSecret", "f", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)V", "Landroid/view/View;", "titleView", "setTitleWithCustomView", "(Landroid/view/View;)V", "Landroid/graphics/drawable/Drawable;", "resource", "setTitleIcon", "(Landroid/graphics/drawable/Drawable;)V", "color", "setTitleColor", "(I)V", "setTitleCountColor", "contentDesc", "setTitleCountContentDescription", "(Ljava/lang/CharSequence;)V", "setTitleRightCountContentDescription", "contentDescription", "setTitleContentDescription", "getTopCustomTitleView", "()Landroid/view/View;", "Landroid/view/View$OnClickListener;", "onBackClickListener", "setBackButton", "(Landroid/view/View$OnClickListener;)V", "backImageResId", "c", "(Landroid/view/View$OnClickListener;I)V", "backImage", "d", "(Landroid/view/View$OnClickListener;Landroid/graphics/drawable/Drawable;)V", "themeApplied", "b", "(Z)I", "LQp/a;", "G", "LQp/a;", "binding", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BaseToolbar extends ThemeToolBar {

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public Qp.a binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BaseToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void e(BaseToolbar baseToolbar, View view) {
        Context context = baseToolbar.getContext();
        Intrinsics.h(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).finish();
    }

    public static /* synthetic */ void g(BaseToolbar baseToolbar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            charSequence2 = null;
        }
        if ((i & 4) != 0) {
            charSequence3 = null;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        baseToolbar.f(charSequence, charSequence2, charSequence3, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int getDefaultTitleCountColor() {
        a2.a aVar = a2.m;
        return aVar.c().V() ? aVar.c().O(b(true)) : D2.b.getColor(getContext(), e.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int b(boolean themeApplied) {
        Context context = getContext();
        if (!themeApplied) {
            return context.getTheme().obtainStyledAttributes(context.getTheme().obtainStyledAttributes(new int[]{t.a.N}).getResourceId(0, 0), new int[]{R.attr.textColor}).getColor(0, 0);
        }
        a2 a2VarC = a2.m.c();
        Intrinsics.g(context);
        return a2VarC.A(context, m00.b.m, i.a.ONLY_HEADER);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(View.OnClickListener onBackClickListener, int backImageResId) {
        d(onBackClickListener, backImageResId == 0 ? null : v.a.b(getContext(), backImageResId));
    }

    public final void d(View.OnClickListener onBackClickListener, Drawable backImage) {
        g(this, this.binding.f.getText(), this.binding.d.getText(), null, false, 12, null);
        if (backImage != null) {
            setNavigationIcon(backImage);
        }
        if (onBackClickListener == null) {
            onBackClickListener = new View.OnClickListener() { // from class: qr.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseToolbar.e(this.C, view);
                }
            };
        }
        setNavigationOnClickListener(onBackClickListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(CharSequence title, CharSequence leftCount, CharSequence rightCount, boolean isSecret) {
        StringBuilder sb = new StringBuilder();
        ThemeTextView themeTextView = this.binding.f;
        if (title == null || title.length() == 0) {
            themeTextView.setText("");
        } else {
            themeTextView.setText(title);
            sb.append(title);
        }
        if (isSecret) {
            sb.append(getContext().getResources().getString(o.u));
        }
        ThemeTextView themeTextView2 = this.binding.d;
        if (leftCount == null || leftCount.length() == 0) {
            themeTextView2.setVisibility(8);
        } else {
            themeTextView2.setText(leftCount);
            themeTextView2.setVisibility(0);
            CharSequence contentDescription = themeTextView2.getContentDescription();
            if (contentDescription == null || contentDescription.length() == 0) {
                sb.append(leftCount);
            } else {
                sb.append(themeTextView2.getContentDescription());
            }
            i0.C0(themeTextView2, 2);
        }
        ThemeTextView themeTextView3 = this.binding.c;
        if (rightCount == null || rightCount.length() == 0) {
            themeTextView3.setVisibility(8);
        } else {
            themeTextView3.setText(rightCount);
            themeTextView3.setVisibility(0);
        }
        this.binding.f.setContentDescription(sb);
    }

    public final CharSequence getToolbarCountTitle() {
        return this.binding.d.getText();
    }

    public final CharSequence getToolbarTitle() {
        return this.binding.f.getText();
    }

    public final View getTopCustomTitleView() {
        return this.binding.b.getChildAt(0);
    }

    public final void setBackButton(View.OnClickListener onBackClickListener) {
        c(onBackClickListener, 0);
    }

    public final void setTitleColor(int color) {
        this.binding.f.setTextColor(color);
    }

    public final void setTitleContentDescription(CharSequence contentDescription) {
        this.binding.f.setContentDescription(contentDescription);
    }

    public final void setTitleCountColor(int color) {
        this.binding.d.setTextColor(color);
    }

    public final void setTitleCountContentDescription(CharSequence contentDesc) {
        this.binding.d.setContentDescription(contentDesc);
    }

    public final void setTitleIcon(Drawable resource) {
        this.binding.f.setCompoundDrawablesRelativeWithIntrinsicBounds(resource, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public final void setTitleRightCountContentDescription(CharSequence contentDesc) {
        this.binding.c.setContentDescription(contentDesc);
    }

    public final void setTitleWithCustomView(View titleView) {
        ThemeLinearLayout themeLinearLayout = this.binding.b;
        int childCount = themeLinearLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = themeLinearLayout.getChildAt(i);
            if (childAt != null) {
                childAt.setVisibility(8);
            }
        }
        themeLinearLayout.addView(titleView, 0);
    }

    public final void setToolbarTitleVisibleOrGone(boolean visibleOrGone) {
        ThemeTextView themeTextView = this.binding.f;
        Intrinsics.i(themeTextView, "toolbarDefaultTitleText");
        h.p(themeTextView, visibleOrGone);
    }

    public /* synthetic */ BaseToolbar(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? t.a.P : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public BaseToolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.j(context, "context");
        Qp.a aVarB = Qp.a.b(LayoutInflater.from(context), this);
        Intrinsics.i(aVarB, "inflate(...)");
        this.binding = aVarB;
        a2.a aVar = a2.m;
        boolean zA0 = aVar.c().a0(context);
        int iB = b(zA0);
        this.binding.f.setTextColor(iB);
        this.binding.d.setTextColor(getDefaultTitleCountColor());
        int i2 = l.b;
        Drawable drawableB = v.a.b(context, i2);
        Drawable drawable = null;
        if (drawableB != null) {
            drawableB.setTint(iB);
        } else {
            drawableB = null;
        }
        setNavigationIcon(drawableB);
        setNavigationContentDescription(h.c(this, o.v));
        Drawable drawableB2 = v.a.b(context, i2);
        if (drawableB2 != null) {
            drawableB2.setTint(iB);
            drawable = drawableB2;
        }
        setOverflowIcon(drawable);
        if (zA0) {
            setBackground(a2.J(aVar.c(), context, c.f, m00.b.h, (i.a) null, false, 24, (Object) null));
        } else {
            setBackgroundResource(e.b);
        }
    }
}
