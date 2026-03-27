package ry0;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: renamed from: Xp.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LocoConfig.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0002\u0005\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"LXp/g;", "", "<init>", "()V", "a", "b", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1301g {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Xp.g$b */
    /* JADX INFO: compiled from: LocoConfig.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"LXp/g$b;", "", "Lkotlin/time/Duration;", "value", "<init>", "(Ljava/lang/String;IJ)V", "J", "getValue-UwyO8pc", "()J", "GENERAL", "OPENCHAT", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b GENERAL;
        public static final b OPENCHAT;
        private final long value;

        private static final /* synthetic */ b[] $values() {
            return new b[]{GENERAL, OPENCHAT};
        }

        static {
            Duration.Companion companion = Duration.D;
            DurationUnit durationUnit = DurationUnit.SECONDS;
            GENERAL = new b("GENERAL", 0, Duration.j(DurationKt.s(1, durationUnit), 20));
            OPENCHAT = new b("OPENCHAT", 1, Duration.j(DurationKt.s(1, durationUnit), 5));
            b[] bVarArr$values = $values();
            $VALUES = bVarArr$values;
            $ENTRIES = EnumEntriesKt.a(bVarArr$values);
        }

        private b(String str, int i, long j) {
            this.value = j;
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

        /* JADX INFO: renamed from: getValue-UwyO8pc, reason: not valid java name and from getter */
        public final long getValue() {
            return this.value;
        }
    }
}
