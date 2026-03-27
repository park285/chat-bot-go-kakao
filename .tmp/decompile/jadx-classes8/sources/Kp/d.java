package Kp;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DeployFlavor.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u001d\b\u0002\u0012\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001f\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"LKp/d;", "", "", "", "phaseName", "<init>", "(Ljava/lang/String;I[Ljava/lang/String;)V", "[Ljava/lang/String;", "getPhaseName", "()[Ljava/lang/String;", "Companion", "a", "Sandbox", "Alpha", "Beta", "Cbt", "Real", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class d {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final d current;
    private final String[] phaseName;
    public static final d Sandbox = new d("Sandbox", 0, "sandbox", "sandboxiap");
    public static final d Alpha = new d("Alpha", 1, "alpha");
    public static final d Beta = new d("Beta", 2, "beta");
    public static final d Cbt = new d("Cbt", 3, "cbt");
    public static final d Real = new d("Real", 4, "real");

    /* JADX INFO: renamed from: Kp.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DeployFlavor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LKp/d$a;", "", "<init>", "()V", "LKp/d;", "current", "LKp/d;", "a", "()LKp/d;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final d a() {
            return d.current;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ d[] $values() {
        return new d[]{Sandbox, Alpha, Beta, Cbt, Real};
    }

    static {
        d[] dVarArr$values = $values();
        $VALUES = dVarArr$values;
        $ENTRIES = EnumEntriesKt.a(dVarArr$values);
        INSTANCE = new Companion(null);
        for (d dVar : getEntries()) {
            for (String str : dVar.phaseName) {
                if (Intrinsics.e(str, "real")) {
                    current = dVar;
                    return;
                }
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    private d(String str, int i, String... strArr) {
        this.phaseName = strArr;
    }

    public static EnumEntries<d> getEntries() {
        return $ENTRIES;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }

    public final String[] getPhaseName() {
        return this.phaseName;
    }
}
