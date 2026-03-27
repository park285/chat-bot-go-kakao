package Eq;

import Kp.f;
import android.os.Handler;
import android.os.Looper;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DragAutoScroller.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000?\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u001f\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0011B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\rJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010 ¨\u0006\""}, d2 = {"LEq/a;", "", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "autoScrollAmount", "Lkotlin/Function0;", "", "preventScroll", "<init>", "(Landroidx/recyclerview/widget/RecyclerView;ILkotlin/jvm/functions/Function0;)V", "", "f", "()V", "h", "g", "i", "a", "Landroidx/recyclerview/widget/RecyclerView;", "b", "I", "c", "Lkotlin/jvm/functions/Function0;", "LEq/a$a;", "d", "LEq/a$a;", "moveArea", "Landroid/os/Handler;", "e", "Landroid/os/Handler;", "scrollHandler", "Eq/a$b", "LEq/a$b;", "scrollRunnable", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final RecyclerView recyclerView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int autoScrollAmount;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function0<Boolean> preventScroll;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public EnumC0017a moveArea;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Handler scrollHandler;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final b scrollRunnable;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Eq.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DragAutoScroller.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"LEq/a$a;", "", "<init>", "(Ljava/lang/String;I)V", "TOP", "BOTTOM", "MIDDLE", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class EnumC0017a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EnumC0017a[] $VALUES;
        public static final EnumC0017a TOP = new EnumC0017a("TOP", 0);
        public static final EnumC0017a BOTTOM = new EnumC0017a("BOTTOM", 1);
        public static final EnumC0017a MIDDLE = new EnumC0017a("MIDDLE", 2);

        private static final /* synthetic */ EnumC0017a[] $values() {
            return new EnumC0017a[]{TOP, BOTTOM, MIDDLE};
        }

        static {
            EnumC0017a[] enumC0017aArr$values = $values();
            $VALUES = enumC0017aArr$values;
            $ENTRIES = EnumEntriesKt.a(enumC0017aArr$values);
        }

        private EnumC0017a(String str, int i) {
        }

        public static EnumEntries<EnumC0017a> getEntries() {
            return $ENTRIES;
        }

        public static EnumC0017a valueOf(String str) {
            return (EnumC0017a) Enum.valueOf(EnumC0017a.class, str);
        }

        public static EnumC0017a[] values() {
            return (EnumC0017a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: DragAutoScroller.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Eq/a$b", "Ljava/lang/Runnable;", "", "run", "()V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((Boolean) a.this.preventScroll.invoke()).booleanValue()) {
                return;
            }
            if (a.this.moveArea == EnumC0017a.TOP) {
                a.this.recyclerView.scrollBy(0, -a.this.autoScrollAmount);
                a.this.scrollHandler.postDelayed(this, 10L);
            } else if (a.this.moveArea == EnumC0017a.BOTTOM) {
                a.this.recyclerView.scrollBy(0, a.this.autoScrollAmount);
                a.this.scrollHandler.postDelayed(this, 10L);
            }
        }
    }

    public a(RecyclerView recyclerView, int i, Function0<Boolean> function0) {
        Intrinsics.j(recyclerView, "recyclerView");
        Intrinsics.j(function0, "preventScroll");
        this.recyclerView = recyclerView;
        this.autoScrollAmount = i;
        this.preventScroll = function0;
        this.moveArea = EnumC0017a.MIDDLE;
        this.scrollHandler = new Handler(Looper.getMainLooper());
        this.scrollRunnable = new b();
    }

    public final void f() {
        this.moveArea = EnumC0017a.BOTTOM;
        this.scrollHandler.removeCallbacks(this.scrollRunnable);
        this.scrollHandler.post(this.scrollRunnable);
    }

    public final void g() {
        this.moveArea = EnumC0017a.MIDDLE;
    }

    public final void h() {
        this.moveArea = EnumC0017a.TOP;
        this.scrollHandler.removeCallbacks(this.scrollRunnable);
        this.scrollHandler.post(this.scrollRunnable);
    }

    public final void i() {
        this.scrollHandler.removeCallbacks(this.scrollRunnable);
        this.moveArea = EnumC0017a.MIDDLE;
        this.recyclerView.stopScroll();
    }

    public /* synthetic */ a(RecyclerView recyclerView, int i, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(recyclerView, (i2 & 2) != 0 ? (int) recyclerView.getResources().getDimension(f.a) : i, function0);
    }
}
