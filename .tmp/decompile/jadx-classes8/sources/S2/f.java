package S2;

import java.text.DecimalFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PopupMenuItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0013\b'\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u001d\b\u0016\u0012\b\b\u0001\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001c\u001a\u00020\n8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u001b\u0010\f¨\u0006\u001d"}, d2 = {"Ljr/f;", "Ljr/d;", "", "name", "", "drawableResId", "<init>", "(Ljava/lang/String;I)V", "titleRes", "(II)V", "", "g", "()Z", "d", "()Ljava/lang/String;", "a", "I", "e", "()I", "setDrawableResId", "(I)V", "b", "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "count", "Z", "f", "singleLine", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class f extends d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public int drawableResId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Integer count;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean singleLine;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str, int i) {
        super(str);
        Intrinsics.j(str, "name");
        this.drawableResId = i;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public Integer getCount() {
        return this.count;
    }

    public final String d() {
        Integer count = getCount();
        if (count == null) {
            return null;
        }
        int iIntValue = count.intValue();
        if (String.valueOf(getCount()).length() > 6) {
            String strSubstring = String.valueOf(iIntValue).substring(0, 6);
            Intrinsics.i(strSubstring, "substring(...)");
            iIntValue = Integer.parseInt(strSubstring);
        }
        return new DecimalFormat("###,###").format(Integer.valueOf(iIntValue));
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getDrawableResId() {
        return this.drawableResId;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public boolean getSingleLine() {
        return this.singleLine;
    }

    public final boolean g() {
        return this.drawableResId != -1;
    }

    public /* synthetic */ f(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? -1 : i);
    }

    public f(int i, int i2) {
        super(i);
        this.drawableResId = i2;
    }

    public /* synthetic */ f(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i3 & 2) != 0 ? -1 : i2);
    }
}
