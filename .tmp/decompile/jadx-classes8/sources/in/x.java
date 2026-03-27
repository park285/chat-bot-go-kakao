package in;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PlusTextOptionButton.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lin/x;", "Lin/s;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class x extends s {
    public /* synthetic */ x(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public x(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, null);
        Intrinsics.j(context, "context");
        float f = 10;
        setPadding((int) (11 * Resources.getSystem().getDisplayMetrics().density), (int) (Resources.getSystem().getDisplayMetrics().density * f), (int) (14 * Resources.getSystem().getDisplayMetrics().density), (int) (f * Resources.getSystem().getDisplayMetrics().density));
        ImageView numberView = getNumberView();
        ConstraintLayout.b layoutParams = numberView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.b bVar = layoutParams;
        bVar.t = 0;
        bVar.i = 0;
        bVar.l = 0;
        numberView.setLayoutParams(bVar);
        addView(numberView);
        TextView titleTextView = getTitleTextView();
        ViewGroup.LayoutParams layoutParams2 = titleTextView.getLayoutParams();
        if (layoutParams2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.b bVar2 = (ConstraintLayout.b) layoutParams2;
        bVar2.s = getNumberView().getId();
        bVar2.i = 0;
        bVar2.l = 0;
        bVar2.u = getDescriptionTextView().getId();
        bVar2.setMarginStart((int) (4 * Resources.getSystem().getDisplayMetrics().density));
        bVar2.setMarginEnd((int) (5 * Resources.getSystem().getDisplayMetrics().density));
        titleTextView.setLayoutParams(bVar2);
        addView(titleTextView);
        TextView descriptionTextView = getDescriptionTextView();
        ConstraintLayout.b layoutParams3 = descriptionTextView.getLayoutParams();
        if (layoutParams3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.b bVar3 = layoutParams3;
        bVar3.i = 0;
        bVar3.v = 0;
        bVar3.l = 0;
        descriptionTextView.setLayoutParams(bVar3);
        addView(descriptionTextView);
    }
}
