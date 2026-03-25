package An;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import androidx.appcompat.widget.AppCompatTextView;
import com.kakao.talk.core.ui.widget.ColorMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.AbstractC3096b;
import ry0.AbstractC3097c;

/* JADX INFO: compiled from: UniversalViewChip.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\tJ/\u0010\u0010\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\r\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\tR\u001a\u0010\u001e\u001a\u00020\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010$\u001a\u00020\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"LAn/g;", "Landroidx/appcompat/widget/AppCompatTextView;", "Lcom/kakao/talk/core/ui/widget/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "i", "()V", "j", "", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/drawable/Drawable;", "icon", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", "styleResId", "(I)V", "g", "Lqr/b;", "C", "Lqr/b;", "getColorModeDelegate", "()Lqr/b;", "colorModeDelegate", "Lqr/c;", "D", "Lqr/c;", "getCustomThemeDelegate", "()Lqr/c;", "customThemeDelegate", "E", "Landroid/graphics/drawable/Drawable;", "chipIcon", "Landroid/graphics/drawable/GradientDrawable;", "F", "Landroid/graphics/drawable/GradientDrawable;", "borderDrawable", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class g extends AppCompatTextView implements com.kakao.talk.core.ui.widget.a {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final AbstractC3096b colorModeDelegate;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final AbstractC3097c customThemeDelegate;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public Drawable chipIcon;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final GradientDrawable borderDrawable;

    /* JADX INFO: compiled from: UniversalViewChip.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"An/g$a", "Lqr/b;", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "", "onColorModeUpdated", "(Lcom/kakao/talk/core/ui/widget/ColorMode;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends AbstractC3096b {
        public a() {
        }

        @Override // ry0.AbstractC3096b
        public void onColorModeUpdated(ColorMode colorMode) {
            Intrinsics.j(colorMode, "colorMode");
            g.this.g();
        }
    }

    /* JADX INFO: compiled from: UniversalViewChip.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"An/g$b", "Lqr/c;", "", "isAllowed", "", "onUpdated", "(Z)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends AbstractC3097c {
        public b() {
        }

        @Override // ry0.AbstractC3097c
        public void onUpdated(boolean isAllowed) {
            g.this.g();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public g(Context context) {
        super(new z.d(context, 2132084017));
        Intrinsics.j(context, "context");
        this.colorModeDelegate = new a();
        this.customThemeDelegate = new b();
        this.borderDrawable = new GradientDrawable();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, S2.q.F, 0, 2132084017);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(10, 0);
        if (resourceId != 0) {
            Drawable drawable = D2.b.getDrawable(context, resourceId);
            this.chipIcon = drawable != null ? drawable.mutate() : null;
        }
        typedArrayObtainStyledAttributes.recycle();
        h(2132084017);
        i();
        g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void i() {
        setGravity(17);
        setClickable(true);
        setFocusable(true);
        setBackground(this.borderDrawable);
        j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void j() {
        Drawable drawable = this.chipIcon;
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            setCompoundDrawablesRelative(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
            setCompoundDrawablePadding((int) (4 * Resources.getSystem().getDisplayMetrics().density));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g() {
        int color = D2.b.getColor(getContext(), 2131100101);
        setTextColor(D2.b.getColorStateList(getContext(), 2131100113));
        GradientDrawable gradientDrawable = this.borderDrawable;
        gradientDrawable.setColor(0);
        gradientDrawable.setStroke((int) (1 * Resources.getSystem().getDisplayMetrics().density), color);
        gradientDrawable.setCornerRadius(Math.max(getHeight() / 2.0f, Resources.getSystem().getDisplayMetrics().density * 14.0f));
        Drawable drawable = this.chipIcon;
        if (drawable != null) {
            H2.a.o(drawable, (ColorStateList) null);
        }
    }

    @Override // com.kakao.talk.core.ui.widget.a
    public AbstractC3096b getColorModeDelegate() {
        return this.colorModeDelegate;
    }

    public AbstractC3097c getCustomThemeDelegate() {
        return this.customThemeDelegate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ResourceType"})
    public final void h(int styleResId) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, new int[]{R.attr.textSize, R.attr.paddingStart, R.attr.paddingEnd, R.attr.paddingTop, R.attr.paddingBottom}, 0, styleResId);
        float f = 10;
        float f2 = 6;
        setPaddingRelative(typedArrayObtainStyledAttributes.getDimensionPixelSize(1, (int) (Resources.getSystem().getDisplayMetrics().density * f)), typedArrayObtainStyledAttributes.getDimensionPixelSize(3, (int) (Resources.getSystem().getDisplayMetrics().density * f2)), typedArrayObtainStyledAttributes.getDimensionPixelSize(2, (int) (f * Resources.getSystem().getDisplayMetrics().density)), typedArrayObtainStyledAttributes.getDimensionPixelSize(4, (int) (f2 * Resources.getSystem().getDisplayMetrics().density)));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super/*android.view.View*/.onSizeChanged(w, h, oldw, oldh);
        if (h <= 0 || h == oldh) {
            return;
        }
        this.borderDrawable.setCornerRadius(h / 2.0f);
    }

    public final void setIcon(Drawable icon) {
        Intrinsics.j(icon, "icon");
        this.chipIcon = icon;
        j();
        g();
    }
}
