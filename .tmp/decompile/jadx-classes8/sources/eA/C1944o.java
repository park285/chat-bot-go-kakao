package eA;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: eA.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EventDecorationEvent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0011R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000f¨\u0006\u0014"}, d2 = {"LeA/o;", "LUp/a;", "LeA/o$a;", "eventType", "", "obj", "<init>", "(LeA/o$a;Ljava/lang/Object;)V", "a", "LeA/o$a;", "c", "()LeA/o$a;", "b", "Ljava/lang/Object;", "getObj", "()Ljava/lang/Object;", "", "()I", "type", "any", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1944o extends Up.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final a eventType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Object obj;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: eA.o$a */
    /* JADX INFO: compiled from: EventDecorationEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"LeA/o$a;", "", "<init>", "(Ljava/lang/String;I)V", "SHOW_EVENT_DECORATION", "CLOSE_EVENT_DECORATION", "EVENT_DECORATION_UPDATED", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a SHOW_EVENT_DECORATION = new a("SHOW_EVENT_DECORATION", 0);
        public static final a CLOSE_EVENT_DECORATION = new a("CLOSE_EVENT_DECORATION", 1);
        public static final a EVENT_DECORATION_UPDATED = new a("EVENT_DECORATION_UPDATED", 2);

        private static final /* synthetic */ a[] $values() {
            return new a[]{SHOW_EVENT_DECORATION, CLOSE_EVENT_DECORATION, EVENT_DECORATION_UPDATED};
        }

        static {
            a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = EnumEntriesKt.a(aVarArr$values);
        }

        private a(String str, int i) {
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    @JvmOverloads
    public C1944o(a aVar, Object obj) {
        Intrinsics.j(aVar, "eventType");
        this.eventType = aVar;
        this.obj = obj;
    }

    @Override // Up.a
    /* JADX INFO: renamed from: a */
    public int getType() {
        return this.eventType.ordinal();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public Object getObj() {
        return this.obj;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final a getEventType() {
        return this.eventType;
    }

    public /* synthetic */ C1944o(a aVar, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, (i & 2) != 0 ? null : obj);
    }
}
