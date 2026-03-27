package ry0;

import S2.d;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.ColorMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: sr.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogListItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0017B\u001f\b\u0004\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\u0082\u0001\u0004\u0018\u0019\u001a\u001b¨\u0006\u001c"}, d2 = {"Lsr/f;", "Ljr/d;", "", "titleRes", "", "title", "<init>", "(ILjava/lang/String;)V", "Landroid/graphics/drawable/Drawable;", "icon", "Landroid/graphics/drawable/Drawable;", "getIcon", "()Landroid/graphics/drawable/Drawable;", "iconResId", "Ljava/lang/Integer;", "getIconResId", "()Ljava/lang/Integer;", "getViewType", "()I", "viewType", "", "isChecked", "()Ljava/lang/Boolean;", "a", "Lsr/i;", "Lsr/k;", "Lsr/m;", "Lsr/o;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC3242f extends d {
    public static final int $stable = 8;
    private final Drawable icon;
    private final Integer iconResId;

    /* JADX INFO: renamed from: sr.f$a */
    /* JADX INFO: compiled from: DialogListItem.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJM\u0010\u0016\u001a\u00020\u00142\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H$¢\u0006\u0004\b\u0016\u0010\u0017JM\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, d2 = {"Lsr/f$a;", "Lsr/f;", "T", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/content/Context;", "context", "Landroid/view/View;", "itemView", "<init>", "(Landroid/content/Context;Landroid/view/View;)V", "s", "", "position", "", "isSelected", "Lsr/p;", "selectionType", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "Lkotlin/Function1;", "", "onClickListener", "n0", "(Lsr/f;IZLsr/p;Lcom/kakao/talk/core/ui/widget/ColorMode;Lkotlin/jvm/functions/Function1;)V", "item", "p0", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class a<T extends AbstractC3242f> extends RecyclerView.F {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, View view) {
            super(view);
            Intrinsics.j(context, "context");
            Intrinsics.j(view, "itemView");
        }

        public abstract void n0(T s, int position, boolean isSelected, EnumC3252p selectionType, ColorMode colorMode, Function1<? super Integer, Unit> onClickListener);

        public final void p0(AbstractC3242f item, int position, boolean isSelected, EnumC3252p selectionType, ColorMode colorMode, Function1<? super Integer, Unit> onClickListener) {
            Intrinsics.j(item, "item");
            Intrinsics.j(selectionType, "selectionType");
            Intrinsics.j(colorMode, "colorMode");
            n0(item, position, isSelected, selectionType, colorMode, onClickListener);
        }
    }

    public /* synthetic */ AbstractC3242f(int i, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str);
    }

    public Drawable getIcon() {
        return this.icon;
    }

    public Integer getIconResId() {
        return this.iconResId;
    }

    public abstract int getViewType();

    public abstract Boolean isChecked();

    public /* synthetic */ AbstractC3242f(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : str, null);
    }

    private AbstractC3242f(int i, String str) {
        super(i, str);
    }
}
