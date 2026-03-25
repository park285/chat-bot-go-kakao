package tr;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import androidx.appcompat.widget.AppCompatTextView;
import java.time.DayOfWeek;
import java.time.format.TextStyle;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TalkWeekDayView.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR*\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ltr/f;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Ljava/time/DayOfWeek;", "dayOfWeek", "<init>", "(Landroid/content/Context;Ljava/time/DayOfWeek;)V", "", "C", "Ljava/lang/String;", "formatter", "value", "D", "Ljava/time/DayOfWeek;", "getDayOfWeek", "()Ljava/time/DayOfWeek;", "setDayOfWeek", "(Ljava/time/DayOfWeek;)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class f extends AppCompatTextView {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final String formatter;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public DayOfWeek dayOfWeek;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public f(Context context, DayOfWeek dayOfWeek) {
        super(context);
        Intrinsics.j(context, "context");
        Intrinsics.j(dayOfWeek, "dayOfWeek");
        String displayName = dayOfWeek.getDisplayName(TextStyle.SHORT, Locale.getDefault());
        Intrinsics.i(displayName, "getDisplayName(...)");
        this.formatter = displayName;
        this.dayOfWeek = DayOfWeek.SUNDAY;
        setGravity(17);
        setTextAlignment(4);
        setTextSize(2, 12.0f);
        setDayOfWeek(dayOfWeek);
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), (int) (4 * Resources.getSystem().getDisplayMetrics().density));
    }

    public final DayOfWeek getDayOfWeek() {
        return this.dayOfWeek;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setDayOfWeek(DayOfWeek dayOfWeek) {
        Intrinsics.j(dayOfWeek, "value");
        this.dayOfWeek = dayOfWeek;
        String str = String.format(this.formatter, Arrays.copyOf(new Object[]{dayOfWeek}, 1));
        Intrinsics.i(str, "format(...)");
        setText(str);
    }
}
