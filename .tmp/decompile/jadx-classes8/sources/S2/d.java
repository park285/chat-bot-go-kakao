package S2;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: MenuItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0013\b\u0016\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB\u001d\b\u0016\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\rR\"\u0010\u0013\u001a\u00020\u00068\u0014@\u0014X\u0095\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0014@\u0014X\u0094\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u0005R\u001a\u0010\u001c\u001a\u00020\u00068\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001d\u0010\u0016R\u001a\u0010\u001f\u001a\u00020\u001e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!¨\u0006\""}, d2 = {"Ljr/d;", "", "", "name", "<init>", "(Ljava/lang/String;)V", "", "titleRes", "(I)V", "title", "(ILjava/lang/String;)V", "", "onClick", "()V", "Landroid/content/Context;", "context", "getName", "(Landroid/content/Context;)Ljava/lang/String;", "performClick", "titleResId", "I", "getTitleResId", "()I", "setTitleResId", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "textColor", "getTextColor", "", "isSingleLine", "Z", "()Z", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class d {
    public static final int $stable = 8;
    private final boolean isSingleLine;
    private final int textColor;
    private String title;
    private int titleResId;

    public d(String str) {
        Intrinsics.j(str, "name");
        this.textColor = j.l0;
        setTitle(str);
    }

    public String getName(Context context) {
        Intrinsics.j(context, "context");
        String title = getTitle();
        return (title == null || StringsKt__StringsKt.z0(title)) ? context.getString(getTitleResId()) : getTitle();
    }

    public int getTextColor() {
        return this.textColor;
    }

    public String getTitle() {
        return this.title;
    }

    public int getTitleResId() {
        return this.titleResId;
    }

    /* JADX INFO: renamed from: isSingleLine, reason: from getter */
    public boolean getIsSingleLine() {
        return this.isSingleLine;
    }

    public abstract void onClick();

    public final void performClick() {
        onClick();
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTitleResId(int i) {
        this.titleResId = i;
    }

    public d(int i) {
        this.textColor = j.l0;
        setTitleResId(i);
    }

    public d(int i, String str) {
        this.textColor = j.l0;
        setTitle(str);
        setTitleResId(i);
    }
}
