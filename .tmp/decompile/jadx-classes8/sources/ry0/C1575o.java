package ry0;

import android.content.Context;
import h50.a;
import io.sentry.I2;
import io.sentry.Q2;
import io.sentry.W1;
import io.sentry.e;
import io.sentry.protocol.G;
import io.sentry.protocol.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.i;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt___StringsKt;
import ry0.C1560c;

/* JADX INFO: renamed from: Zq.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SentryReporter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0002\u00111B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0010¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0004H\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\"\u0010#J+\u0010'\u001a\u00020!2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0013\u001a\u00020\u00072\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b'\u0010(J?\u0010-\u001a\u00020!2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010,\u001a\u00020)2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010/R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00100¨\u00062"}, d2 = {"LZq/o;", "LZq/c$c;", "LZq/c$a;", "customData", "", "deviceId", "Lkotlin/Function1;", "", "LZq/o$b;", "eventLevel", "<init>", "(LZq/c$a;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Landroid/content/Context;", "context", "", "userId", "", "b", "(Landroid/content/Context;J)V", "throwable", "from", "d", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "screen", "category", "state", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "i", "(Ljava/lang/Throwable;)V", "j", "(J)V", "", "Lio/sentry/I2;", "h", "(Ljava/lang/Throwable;)Ljava/util/List;", "Lio/sentry/Q2;", "level", "message", "g", "(Lio/sentry/Q2;Ljava/lang/Throwable;Ljava/lang/String;)Lio/sentry/I2;", "", "index", "size", "messageHash", "f", "(IILjava/lang/String;ILio/sentry/Q2;Ljava/lang/Throwable;)Lio/sentry/I2;", "Ljava/lang/String;", "Lkotlin/jvm/functions/Function1;", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1575o extends C1560c.AbstractC0200c {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String deviceId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function1<Throwable, b> eventLevel;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Zq.o$b */
    /* JADX INFO: compiled from: SentryReporter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"LZq/o$b;", "", "<init>", "(Ljava/lang/String;I)V", "Info", "Error", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b Info = new b("Info", 0);
        public static final b Error = new b("Error", 1);

        private static final /* synthetic */ b[] $values() {
            return new b[]{Info, Error};
        }

        static {
            b[] bVarArr$values = $values();
            $VALUES = bVarArr$values;
            $ENTRIES = EnumEntriesKt.a(bVarArr$values);
        }

        private b(String str, int i) {
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: Zq.o$c */
    /* JADX INFO: compiled from: SentryReporter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.Info.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.Error.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1575o(C1560c.CustomData customData, String str, Function1<? super Throwable, ? extends b> function1) {
        super(customData);
        Intrinsics.j(customData, "customData");
        Intrinsics.j(str, "deviceId");
        Intrinsics.j(function1, "eventLevel");
        this.deviceId = str;
        this.eventLevel = function1;
    }

    @Override // ry0.C1560c.AbstractC0200c
    public void b(Context context, long userId) {
        Intrinsics.j(context, "context");
        if (W1.B()) {
            j(userId);
        }
    }

    @Override // ry0.C1560c.AbstractC0200c
    public void c(String screen, String category, String state) {
        Intrinsics.j(screen, "screen");
        Intrinsics.j(category, "category");
        Intrinsics.j(state, "state");
        e eVar = new e();
        eVar.o(category);
        eVar.p("screen", screen);
        eVar.p("state", state);
        W1.e(eVar);
    }

    @Override // ry0.C1560c.AbstractC0200c
    public void d(Throwable throwable, String from) {
        Intrinsics.j(throwable, "throwable");
        if (W1.B()) {
            if (from != null) {
                e eVar = new e();
                eVar.o(from);
                W1.e(eVar);
            }
            i(throwable);
        }
    }

    public final I2 f(int index, int size, String message, int messageHash, Q2 level, Throwable throwable) {
        I2 i2G = g(level, throwable, "[" + (index + 1) + "/" + size + "]: " + message);
        i2G.d0("mHash", String.valueOf(messageHash));
        return i2G;
    }

    public final I2 g(Q2 level, Throwable throwable, String message) {
        I2 i2 = new I2(throwable);
        i2.C0(level);
        a aVarA = h50.b.a.a();
        String strName = aVarA != null ? aVarA.name() : null;
        if (strName == null) {
            strName = "";
        }
        i2.d0("networkType", strName);
        i2.d0("deviceId", this.deviceId);
        if (message != null) {
            k kVar = new k();
            kVar.g(message);
            i2.D0(kVar);
        }
        return i2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final List<I2> h(Throwable throwable) throws NoWhenBranchMatchedException {
        Q2 q2;
        int iHashCode;
        C1575o c1575o;
        Throwable th;
        String message = throwable.getMessage();
        List listT1 = message != null ? StringsKt___StringsKt.T1(message, 8182) : null;
        List list = listT1;
        if (list == null || list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        int i = c.a[((b) this.eventLevel.invoke(throwable)).ordinal()];
        if (i == 1) {
            q2 = Q2.INFO;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            q2 = Q2.ERROR;
        }
        Q2 q22 = q2;
        if (listT1.size() == 1) {
            return i.listOf(g(q22, throwable, (String) CollectionsKt.first(listT1)));
        }
        List list2 = listT1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        int i2 = 0;
        for (Object obj : list2) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            int size = listT1.size();
            String message2 = throwable.getMessage();
            if (message2 != null) {
                iHashCode = message2.hashCode();
                th = throwable;
                c1575o = this;
            } else {
                iHashCode = 0;
                c1575o = this;
                th = throwable;
            }
            arrayList.add(c1575o.f(i2, size, str, iHashCode, q22, th));
            this = c1575o;
            throwable = th;
            i2 = i3;
        }
        return arrayList;
    }

    public final void i(Throwable throwable) {
        Iterator<T> it = h(throwable).iterator();
        while (it.hasNext()) {
            W1.h((I2) it.next());
        }
        W1.j();
    }

    public final void j(long userId) {
        if (W1.B()) {
            G g = new G();
            g.m(String.valueOf(userId));
            g.l(a());
            W1.G(g);
        }
    }
}
