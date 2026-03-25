package ry0;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ry0.EnumC3326f;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: yn.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: UniversalClickHelper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lyn/f;", "", "<init>", "(Ljava/lang/String;I)V", "Lyn/j;", "getProcessor", "()Lyn/j;", "processor", "LEVERAGE", "SCRAP", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class EnumC3326f {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC3326f[] $VALUES;
    public static final EnumC3326f LEVERAGE = new a("LEVERAGE", 0);
    public static final EnumC3326f SCRAP = new b("SCRAP", 1);

    /* JADX INFO: renamed from: yn.f$a */
    /* JADX INFO: compiled from: UniversalClickHelper.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001R\u001b\u0010\u0007\u001a\u00020\u00028VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"com/kakao/talk/bubble/universal/utils/UniversalClickType.LEVERAGE", "Lyn/f;", "Lyn/j;", "C", "Lkotlin/Lazy;", "getProcessor", "()Lyn/j;", "processor", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends EnumC3326f {

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public final Lazy processor;

        public a(String str, int i) {
            super(str, i, null);
            this.processor = LazyKt__LazyJVMKt.b(new Function0() { // from class: yn.e
                public final Object invoke() {
                    return EnumC3326f.a.d();
                }
            });
        }

        public static final C3328h d() {
            return new C3328h();
        }

        @Override // ry0.EnumC3326f
        public InterfaceC3330j getProcessor() {
            return (InterfaceC3330j) this.processor.getValue();
        }
    }

    /* JADX INFO: renamed from: yn.f$b */
    /* JADX INFO: compiled from: UniversalClickHelper.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001R\u001b\u0010\u0007\u001a\u00020\u00028VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"com/kakao/talk/bubble/universal/utils/UniversalClickType.SCRAP", "Lyn/f;", "Lyn/j;", "C", "Lkotlin/Lazy;", "getProcessor", "()Lyn/j;", "processor", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends EnumC3326f {

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public final Lazy processor;

        public b(String str, int i) {
            super(str, i, null);
            this.processor = LazyKt__LazyJVMKt.b(new Function0() { // from class: yn.g
                public final Object invoke() {
                    return EnumC3326f.b.d();
                }
            });
        }

        public static final C3335o d() {
            return new C3335o();
        }

        @Override // ry0.EnumC3326f
        public InterfaceC3330j getProcessor() {
            return (InterfaceC3330j) this.processor.getValue();
        }
    }

    private static final /* synthetic */ EnumC3326f[] $values() {
        return new EnumC3326f[]{LEVERAGE, SCRAP};
    }

    static {
        EnumC3326f[] enumC3326fArr$values = $values();
        $VALUES = enumC3326fArr$values;
        $ENTRIES = EnumEntriesKt.a(enumC3326fArr$values);
    }

    public /* synthetic */ EnumC3326f(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i);
    }

    public static EnumEntries<EnumC3326f> getEntries() {
        return $ENTRIES;
    }

    public static EnumC3326f valueOf(String str) {
        return (EnumC3326f) Enum.valueOf(EnumC3326f.class, str);
    }

    public static EnumC3326f[] values() {
        return (EnumC3326f[]) $VALUES.clone();
    }

    public abstract InterfaceC3330j getProcessor();

    private EnumC3326f(String str, int i) {
    }
}
